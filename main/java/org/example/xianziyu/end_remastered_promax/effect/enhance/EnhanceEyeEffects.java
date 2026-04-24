package org.example.xianziyu.end_remastered_promax.effect.enhance;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EnhanceEyeEffects {
    private static final ResourceLocation ENHANCE_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "enhance_eye");
    private static final Random RANDOM = new Random();

    @SubscribeEvent
    public static void onPlayerTakeDamage(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingEnhanceEye(player)) return;

        int brightness = player.level().getMaxLocalRawBrightness(player.blockPosition());
        if (brightness >= Config.enhanceEyeBrightnessThreshold) return;

        int levelDiff = Config.enhanceEyeBrightnessThreshold - brightness;
        float reductionMultiplier = 1.0F - (levelDiff * Config.enhanceEyeDamageReductionPerLevel);
        event.setAmount(Math.max(0.0F, event.getAmount() * reductionMultiplier));
    }

    @SubscribeEvent
    public static void onPlayerAttack(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingEnhanceEye(player)) return;

        int brightness = player.level().getMaxLocalRawBrightness(player.blockPosition());
        if (brightness >= Config.enhanceEyeBrightnessThreshold) return;

        int levelDiff = Config.enhanceEyeBrightnessThreshold - brightness;
        float bonusMultiplier = 1.0F + (levelDiff * Config.enhanceEyeDamageBonusPerLevel);
        event.setAmount(event.getAmount() * bonusMultiplier);
    }

    @SubscribeEvent
    public static void onPlayerAttackCorrupted(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingEnhanceEye(player)) return;

        LivingEntity target = event.getEntity();
        float targetExtraDamage = target.getMaxHealth() * Config.enhanceEyeTargetDamageRatio;
        event.setAmount(event.getAmount() + targetExtraDamage);

        float selfDamage = player.getMaxHealth() * Config.enhanceEyeSelfDamageRatio;
        if (player.getHealth() > selfDamage) {
            player.hurt(player.damageSources().magic(), selfDamage);
        }
    }

    @SubscribeEvent
    public static void onAttackEntity(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingEnhanceEye(player)) return;

        LivingEntity target = event.getEntity();

        if (target.getType() == net.minecraft.world.entity.EntityType.WARDEN) {
            if (RANDOM.nextDouble() < Config.enhanceEyeWardenDropChance) {
                if (!Config.enhanceEyeWardenDrops.isEmpty()) {
                    ItemStack drop = Config.enhanceEyeWardenDrops.get(RANDOM.nextInt(Config.enhanceEyeWardenDrops.size()));
                    spawnDrop(target, drop.copy());
                }
            }
            return;
        }

        ItemStack drop = Config.enhanceEyeEntityDropMap.get(target.getType());
        if (drop != null) {
            if (RANDOM.nextDouble() < Config.enhanceEyeDropChance) {
                spawnDrop(target, drop.copy());
            }
        }
    }

    private static void spawnDrop(LivingEntity target, ItemStack stack) {
        net.minecraft.world.entity.item.ItemEntity itemEntity = new net.minecraft.world.entity.item.ItemEntity(
                target.level(), target.getX(), target.getY(), target.getZ(), stack
        );
        target.level().addFreshEntity(itemEntity);
    }

    private static boolean isWearingEnhanceEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(ENHANCE_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}