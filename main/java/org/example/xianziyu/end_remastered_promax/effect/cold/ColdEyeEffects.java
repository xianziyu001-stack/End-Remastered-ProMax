package org.example.xianziyu.end_remastered_promax.effect.cold;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ColdEyeEffects {
    private static final ResourceLocation COLD_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "cold_eye");

    @SubscribeEvent
    public static void onAttackEntity(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingColdEye(player)) return;

        LivingEntity target = event.getEntity();
        target.addEffect(new MobEffectInstance(
                MobEffects.MOVEMENT_SLOWDOWN,
                Config.coldEyeSlownessDuration,
                Config.coldEyeSlownessAmplifier,
                false, true
        ));
        target.addEffect(new MobEffectInstance(
                MobEffects.WEAKNESS,
                Config.coldEyeWeaknessDuration,
                Config.coldEyeWeaknessAmplifier,
                false, true
        ));
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingColdEye(player)) return;
        if (!Config.coldEyeImmuneToFreezing) return;

        player.setTicksFrozen(0);
    }

    private static boolean isWearingColdEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(COLD_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}