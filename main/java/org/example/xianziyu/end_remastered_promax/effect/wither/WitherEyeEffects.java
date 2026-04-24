package org.example.xianziyu.end_remastered_promax.effect.wither;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class WitherEyeEffects {

    @SubscribeEvent
    public static void onLivingChangeTarget(LivingChangeTargetEvent event) {
        if (event.getOriginalTarget() instanceof Player player &&
                WitherEyeHelper.isWearingWitherEye(player) &&
                WitherEyeHelper.isUndead(event.getEntity())) {
            event.setCanceled(true);
        }
    }
}