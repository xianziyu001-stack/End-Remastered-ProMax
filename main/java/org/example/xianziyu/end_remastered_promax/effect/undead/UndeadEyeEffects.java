package org.example.xianziyu.end_remastered_promax.effect.undead;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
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

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class UndeadEyeEffects {
    private static final ResourceLocation UNDEAD_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "undead_eye");
    private static final Map<UUID, Long> cooldownMap = new HashMap<>();

    @SubscribeEvent
    public static void onPlayerHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide) return;
        if (!isWearingUndeadEye(player)) return;

        long currentTime = System.currentTimeMillis();
        long lastUsed = cooldownMap.getOrDefault(player.getUUID(), 0L);
        if (currentTime < lastUsed) return;

        float damage = event.getAmount();
        float currentHealth = player.getHealth();
        DamageSource source = event.getSource();

        if (damage >= currentHealth && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            event.setCanceled(true);
            player.invulnerableTime = Config.undeadEyeInvulnerableTicks;
            player.setHealth(player.getMaxHealth());
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.TOTEM_USE, player.getSoundSource(), 1.0F, 1.0F);
            cooldownMap.put(player.getUUID(), currentTime + Config.undeadEyeCooldownSeconds * 1000L);
        }
    }

    private static boolean isWearingUndeadEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(UNDEAD_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}