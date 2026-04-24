package org.example.xianziyu.end_remastered_promax.effect.cursed;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CursedEyeEffects {
    private static final ResourceLocation CURSED_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "cursed_eye");

    @SubscribeEvent
    public static void onPlayerAttacked(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingCursedEye(player)) return;
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) return;

        for (Config.CursedEffectData data : Config.cursedEyeEffects) {
            MobEffect effect = BuiltInRegistries.MOB_EFFECT.get(ResourceLocation.tryParse(data.effectId()));
            if (effect != null) {
                attacker.addEffect(new MobEffectInstance(effect, data.duration(), data.amplifier()));
            }
        }
    }

    private static boolean isWearingCursedEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(CURSED_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}