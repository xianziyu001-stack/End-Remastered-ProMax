package org.example.xianziyu.end_remastered_promax.effect.wither;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.concurrent.atomic.AtomicBoolean;

public class WitherEyeHelper {
    public static final ResourceLocation WITHER_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "wither_eye");

    public static boolean isWearingWitherEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(WITHER_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }

    public static boolean isUndead(LivingEntity entity) {
        return Config.witherEyeUndeadEntities.contains(entity.getType());
    }
}