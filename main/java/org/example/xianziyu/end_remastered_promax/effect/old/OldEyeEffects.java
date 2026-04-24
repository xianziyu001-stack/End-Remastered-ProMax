package org.example.xianziyu.end_remastered_promax.effect.old;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class OldEyeEffects {
    private static final ResourceLocation OLD_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "old_eye");

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide) return;
        if (!isWearingOldEye(player)) return;
        if (!player.hasEffect(MobEffects.HUNGER)) return;

        if (player.tickCount % Config.oldEyeHealInterval == 0) {
            float maxHealth = player.getMaxHealth();
            float currentHealth = player.getHealth();
            float healAmount = maxHealth * Config.oldEyeHealPercent + Config.oldEyeHealFlat;
            if (currentHealth < maxHealth) {
                player.heal(healAmount);
            }
        }
    }

    private static boolean isWearingOldEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(OLD_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}