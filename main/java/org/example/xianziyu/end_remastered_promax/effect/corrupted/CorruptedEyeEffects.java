package org.example.xianziyu.end_remastered_promax.effect.corrupted;

import net.minecraft.resources.ResourceLocation;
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
public class CorruptedEyeEffects {
    private static final ResourceLocation CORRUPTED_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "corrupted_eye");

    @SubscribeEvent
    public static void onPlayerAttackEntity(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingCorruptedEye(player)) return;

        LivingEntity target = event.getEntity();

        // 目标额外伤害
        float targetExtraDamage = target.getMaxHealth() * Config.corruptedEyeTargetDamageRatio;
        event.setAmount(event.getAmount() + targetExtraDamage);

        // 自身伤害
        float selfDamage = player.getMaxHealth() * Config.corruptedEyeSelfDamageRatio;
        if (player.getHealth() > selfDamage) {
            player.hurt(player.damageSources().magic(), selfDamage);
        }
    }

    private static boolean isWearingCorruptedEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(CORRUPTED_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}