package org.example.xianziyu.end_remastered_promax.effect.black;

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
public class BlackEyeEffects {
    private static final ResourceLocation BLACK_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "black_eye");

    @SubscribeEvent
    public static void onPlayerTakeDamage(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingBlackEye(player)) return;

        int brightness = player.level().getMaxLocalRawBrightness(player.blockPosition());
        if (brightness >= Config.blackEyeBrightnessThreshold) return;

        int levelDiff = Config.blackEyeBrightnessThreshold - brightness;
        float reductionMultiplier = 1.0F - (levelDiff * Config.blackEyeDamageReductionPerLevel);
        event.setAmount(Math.max(0.0F, event.getAmount() * reductionMultiplier));
    }

    @SubscribeEvent
    public static void onPlayerAttack(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingBlackEye(player)) return;

        int brightness = player.level().getMaxLocalRawBrightness(player.blockPosition());
        if (brightness >= Config.blackEyeBrightnessThreshold) return;

        int levelDiff = Config.blackEyeBrightnessThreshold - brightness;
        float bonusMultiplier = 1.0F + (levelDiff * Config.blackEyeDamageBonusPerLevel);
        event.setAmount(event.getAmount() * bonusMultiplier);
    }

    private static boolean isWearingBlackEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(BLACK_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}