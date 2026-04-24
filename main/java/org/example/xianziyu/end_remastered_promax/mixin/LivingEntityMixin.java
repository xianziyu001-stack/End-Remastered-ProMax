package org.example.xianziyu.end_remastered_promax.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import org.example.xianziyu.end_remastered_promax.Config;
import org.example.xianziyu.end_remastered_promax.effect.wither.WitherEyeHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Inject(method = "hurt", at = @At("RETURN"))
    private void onHurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (!(self instanceof Player player)) return;
        if (!cir.getReturnValue()) return;
        if (player.level().isClientSide) return;
        if (!WitherEyeHelper.isWearingWitherEye(player)) return;

        LivingEntity attacker = source.getEntity() instanceof LivingEntity ? (LivingEntity) source.getEntity() : null;
        if (attacker == null || attacker == player || WitherEyeHelper.isUndead(attacker)) return;

        AABB area = new AABB(player.blockPosition()).inflate(Config.witherEyeRetaliationRadius);
        List<Mob> undeadMobs = player.level().getEntitiesOfClass(Mob.class, area,
                mob -> WitherEyeHelper.isUndead(mob) && mob.isAlive());

        for (Mob undead : undeadMobs) {
            if (undead.getTarget() == null || !(undead.getTarget() instanceof Player)) {
                undead.setTarget(attacker);
            }
        }
    }
}