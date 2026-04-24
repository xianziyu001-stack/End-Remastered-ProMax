package org.example.xianziyu.end_remastered_promax.effect.witch;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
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
public class WitchEyeEffects {
    private static final ResourceLocation WITCH_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "witch_eye");
    private static final Random RANDOM = new Random();

    @SubscribeEvent
    public static void onPlayerHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide) return;
        if (!isWearingWitchEye(player)) return;

        if (Config.witchEyeBeneficialEffects.isEmpty()) return;
        if (RANDOM.nextDouble() >= Config.witchEyeTriggerChance) return;

        MobEffect randomEffect = Config.witchEyeBeneficialEffects.get(
                RANDOM.nextInt(Config.witchEyeBeneficialEffects.size())
        );
        player.addEffect(new MobEffectInstance(
                randomEffect,
                Config.witchEyeEffectDuration,
                0,
                false,
                true
        ));
    }

    private static boolean isWearingWitchEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(WITCH_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}