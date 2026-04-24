package org.example.xianziyu.end_remastered_promax.effect.environment;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EnvironmentEyeEffects {
    private static final ResourceLocation ENVIRONMENT_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "environment_eye");

    @SubscribeEvent
    public static void onPlayerTakeFireDamage(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingEnvironmentEye(player)) return;
        if (!Config.environmentEyeImmuneToFire) return;

        DamageSource source = event.getSource();
        if (source.is(DamageTypeTags.IS_FIRE)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onPlayerAttackFireEntity(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingEnvironmentEye(player)) return;

        LivingEntity target = event.getEntity();
        if (!target.isOnFire()) return;

        float multiplier = player.level().dimension() == Level.NETHER
                ? Config.environmentEyeDamageMultiplierNether
                : Config.environmentEyeDamageMultiplierOverworld;
        event.setAmount(event.getAmount() * multiplier);
    }

    @SubscribeEvent
    public static void onPlayerAttackCold(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingEnvironmentEye(player)) return;

        LivingEntity target = event.getEntity();
        target.addEffect(new MobEffectInstance(
                MobEffects.MOVEMENT_SLOWDOWN,
                Config.environmentEyeSlownessDuration,
                Config.environmentEyeSlownessAmplifier,
                false, true
        ));
        target.addEffect(new MobEffectInstance(
                MobEffects.WEAKNESS,
                Config.environmentEyeWeaknessDuration,
                Config.environmentEyeWeaknessAmplifier,
                false, true
        ));
    }

    @SubscribeEvent
    public static void onPlayerTickFreeze(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (!isWearingEnvironmentEye(player)) return;
        if (!Config.environmentEyeImmuneToFreezing) return;

        player.setTicksFrozen(0);
    }

    private static boolean isWearingEnvironmentEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(ENVIRONMENT_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }

    @SubscribeEvent
    public static void onPlayerAttackArmorPenetration(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingEnvironmentEye(player)) return;

        LivingEntity target = event.getEntity();
        float armor = target.getArmorValue();
        if (armor <= 0) return;

        float toughness = (float) target.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
        float damage = event.getAmount();
        float penetration = Config.environmentEyeArmorPenetration;

        float f = 2.0F + toughness / 4.0F;
        float f1 = Math.min(20.0F, Math.max(armor / 5.0F, armor - damage / f));
        float reduction = f1 / 25.0F;

        float newReduction = reduction * (1.0F - penetration);
        float newDamage = damage * (1.0F - newReduction) / (1.0F - reduction);
        event.setAmount(newDamage);
    }

}