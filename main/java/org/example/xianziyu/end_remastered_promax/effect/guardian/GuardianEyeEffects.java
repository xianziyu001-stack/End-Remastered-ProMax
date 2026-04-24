package org.example.xianziyu.end_remastered_promax.effect.guardian;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class GuardianEyeEffects {
    private static final ResourceLocation GUARDIAN_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "guardian_eye");

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (!isWearingGuardianEye(player)) return;

        // 水下效果
        if (player.isInWater()) {
            if (Config.guardianEyeRemoveDigSlowdownEnabled) {
                player.removeEffect(MobEffects.DIG_SLOWDOWN);
            }
            if (Config.guardianEyeWaterBreathingEnabled) {
                player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 200, 0, false, false, true));
            }
        }

        // 范围光环
        if (!player.level().isClientSide && player.tickCount % Config.guardianEyeDamageInterval == 0) {
            applyAuraEffect(player);
        }
    }

    private static void applyAuraEffect(Player player) {
        AABB area = new AABB(player.blockPosition()).inflate(Config.guardianEyeEffectRadius);
        List<LivingEntity> entities = player.level().getEntitiesOfClass(LivingEntity.class, area,
                e -> e != player && e.isAlive() && !e.isInvulnerable() && isValidTarget(e));

        for (LivingEntity target : entities) {
            target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 100, Config.guardianEyeDigSlowdownAmplifier, false, true));
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, Config.guardianEyeMovementSlowdownAmplifier, false, true));

            float damageAmount = player.getMaxHealth() * Config.guardianEyeDamagePercent;
            target.hurt(target.damageSources().magic(), damageAmount);
        }
    }

    private static boolean isValidTarget(LivingEntity entity) {
        if (entity.getType().getCategory() != MobCategory.MONSTER) {
            return false;
        }
        if (entity instanceof TamableAnimal tamable && tamable.isTame()) {
            return false;
        }
        return true;
    }

    private static boolean isWearingGuardianEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(GUARDIAN_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}