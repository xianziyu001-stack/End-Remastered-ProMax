package org.example.xianziyu.end_remastered_promax.curios;

import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class LostEyeCurios implements ICurio {
    private static final UUID UUID_ATTACK_DAMAGE = UUID.fromString("9f2d4a6b-7c8e-4f3a-9b1d-2e5c8a7d9f0b");
    private final ItemStack stack;
    private int tickCounter = 0;

    public LostEyeCurios(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public ItemStack getStack() {
        return stack;
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack) {
        if (!(slotContext.entity() instanceof Player player)) return;
        player.getAttribute(Attributes.ATTACK_DAMAGE).addTransientModifier(
                new AttributeModifier(
                        UUID_ATTACK_DAMAGE,
                        "lost_eye_attack_bonus",
                        Config.lostEyeAttackDamageBonus,
                        AttributeModifier.Operation.ADDITION
                )
        );
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack) {
        if (!(slotContext.entity() instanceof Player player)) return;
        player.getAttribute(Attributes.ATTACK_DAMAGE).removeModifier(UUID_ATTACK_DAMAGE);
    }

    @Override
    public void curioTick(SlotContext slotContext) {
        if (!(slotContext.entity() instanceof Player player)) return;

        tickCounter++;
        if (tickCounter < Config.lostEyeRepairInterval) return;
        tickCounter = 0;

        List<ItemStack> repairableItems = new ArrayList<>();
        for (ItemStack armorStack : player.getInventory().armor) {
            if (isValidRepairableItem(armorStack)) {
                repairableItems.add(armorStack);
            }
        }
        ItemStack mainHand = player.getMainHandItem();
        if (isValidRepairableItem(mainHand)) {
            repairableItems.add(mainHand);
        }
        ItemStack offHand = player.getOffhandItem();
        if (isValidRepairableItem(offHand)) {
            repairableItems.add(offHand);
        }

        if (repairableItems.isEmpty()) return;

        int maxItems = Config.lostEyeMaxRepairItems;
        for (int i = 0; i < Math.min(maxItems, repairableItems.size()); i++) {
            ItemStack targetStack = repairableItems.get(i);
            int maxDurability = targetStack.getMaxDamage();
            int repairAmount = Math.max(1, (int) (maxDurability * Config.lostEyeRepairPercent));
            targetStack.setDamageValue(Math.max(0, targetStack.getDamageValue() - repairAmount));
        }
    }

    private boolean isValidRepairableItem(ItemStack stack) {
        return stack.getMaxDamage() > 0 && stack.getDamageValue() > 0;
    }
}