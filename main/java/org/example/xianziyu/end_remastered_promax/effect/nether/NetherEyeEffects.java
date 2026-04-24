package org.example.xianziyu.end_remastered_promax.effect.nether;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class NetherEyeEffects {
    private static final ResourceLocation NETHER_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "nether_eye");

    @SubscribeEvent
    public static void onPlayerTakeFireDamage(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingNetherEye(player)) return;
        if (!Config.netherEyeImmuneToFire) return;

        DamageSource source = event.getSource();
        if (source.is(net.minecraft.tags.DamageTypeTags.IS_FIRE)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onPlayerAttackFireEntity(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingNetherEye(player)) return;

        LivingEntity target = event.getEntity();
        if (!target.isOnFire()) return;

        float multiplier = player.level().dimension() == Level.NETHER
                ? Config.netherEyeDamageMultiplierNether
                : Config.netherEyeDamageMultiplierOverworld;
        event.setAmount(event.getAmount() * multiplier);
    }

    private static boolean isWearingNetherEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(NETHER_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}