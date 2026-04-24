package org.example.xianziyu.end_remastered_promax.effect.evil;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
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
public class EvilEyeEffects {
    private static final ResourceLocation EVIL_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "evil_eye");

    @SubscribeEvent
    public static void onPlayerHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingEvilEye(player)) return;

        DamageSource source = event.getSource();
        if (source.is(DamageTypeTags.WITCH_RESISTANT_TO)) {
            event.setAmount(event.getAmount() * Config.evilEyeDamageReduction);
        }
    }

    private static boolean isWearingEvilEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(EVIL_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}