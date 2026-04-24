package org.example.xianziyu.end_remastered_promax.effect.cryptic;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CrypticEyeEffects {
    private static final ResourceLocation CRYPTIC_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "cryptic_eye");

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player.level().isClientSide) return;
        if (!isWearingCrypticEye(player)) return;

        int totalLevels = getTotalEnchantmentLevels(player);
        if (totalLevels == 0) return;

        float multiplier = 1.0F + (totalLevels * Config.crypticEyeDamagePerLevel);
        event.setAmount(event.getAmount() * multiplier);
    }

    private static int getTotalEnchantmentLevels(Player player) {
        AtomicInteger total = new AtomicInteger(0);

        for (ItemStack armor : player.getArmorSlots()) {
            total.addAndGet(EnchantmentHelper.getEnchantments(armor).values().stream().mapToInt(Integer::intValue).sum());
        }

        total.addAndGet(EnchantmentHelper.getEnchantments(player.getMainHandItem()).values().stream().mapToInt(Integer::intValue).sum());
        total.addAndGet(EnchantmentHelper.getEnchantments(player.getOffhandItem()).values().stream().mapToInt(Integer::intValue).sum());

        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            for (int slot = 0; slot < inv.getSlots(); slot++) {
                ItemStack stack = inv.getEquippedCurios().getStackInSlot(slot);
                if (!stack.isEmpty()) {
                    total.addAndGet(EnchantmentHelper.getEnchantments(stack).values().stream().mapToInt(Integer::intValue).sum());
                }
            }
        });

        return total.get();
    }

    private static boolean isWearingCrypticEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(CRYPTIC_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}