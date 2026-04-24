package org.example.xianziyu.end_remastered_promax.curios;

import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.UUID;

public class OldEyeCurios implements ICurio {
    private final ItemStack stack;

    public OldEyeCurios(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public ItemStack getStack() {
        return stack;
    }


}