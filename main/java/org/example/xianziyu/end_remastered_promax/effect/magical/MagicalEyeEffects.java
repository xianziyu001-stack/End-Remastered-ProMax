package org.example.xianziyu.end_remastered_promax.effect.magical;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MagicalEyeEffects {
    private static final ResourceLocation MAGICAL_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "magical_eye");
    private static final TagKey<EntityType<?>> ILLAGERS_TAG = TagKey.create(Registries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "illagers"));

    // 判断目标生物是否受魔力之眼效果影响（灾厄村民标签 + 配置中的额外生物）
    private static boolean isAffectedEntity(LivingEntity entity) {
        if (entity.getType().is(ILLAGERS_TAG)) return true;
        return Config.magicalEyeExtraEntities.contains(entity.getType());
    }

    // 攻击时伤害加成
    @SubscribeEvent
    public static void onPlayerAttack(LivingHurtEvent event) {
        DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (!isWearingMagicalEye(player)) return;

        LivingEntity target = event.getEntity();
        if (isAffectedEntity(target)) {
            event.setAmount(event.getAmount() * Config.magicalEyeDamageMultiplier);
        }
    }

    // 受伤时伤害减免
    @SubscribeEvent
    public static void onPlayerHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingMagicalEye(player)) return;

        DamageSource source = event.getSource();
        if (source.getEntity() instanceof LivingEntity attacker) {
            if (isAffectedEntity(attacker)) {
                event.setAmount(event.getAmount() * Config.magicalEyeDamageReduction);
            }
        }
    }

    // 击杀时概率掉落不死图腾
    @SubscribeEvent
    public static void onKillIllager(LivingDeathEvent event) {
        DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (!isWearingMagicalEye(player)) return;

        LivingEntity target = event.getEntity();
        if (isAffectedEntity(target)) {
            if (player.getRandom().nextDouble() < Config.magicalEyeTotemDropChance) {
                ItemEntity totem = new ItemEntity(
                        target.level(),
                        target.getX(), target.getY(), target.getZ(),
                        new ItemStack(Items.TOTEM_OF_UNDYING)
                );
                target.level().addFreshEntity(totem);
            }
        }
    }

    private static boolean isWearingMagicalEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(MAGICAL_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}