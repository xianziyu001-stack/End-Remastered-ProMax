package org.example.xianziyu.end_remastered_promax.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.example.xianziyu.end_remastered_promax.End_remastered_promax;
import org.example.xianziyu.end_remastered_promax.item.CustomEnderEyeItem;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, End_remastered_promax.MODID);

    public static final RegistryObject<Item> ENVIRONMENT_EYE = ITEMS.register("environment_eye",
            () -> new CustomEnderEyeItem(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));

    public static final RegistryObject<Item> ENHANCE_EYE = ITEMS.register("enhance_eye",
            () -> new CustomEnderEyeItem(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));

    public static final RegistryObject<Item> WEIRD_EYE = ITEMS.register("weird_eye",
            () -> new CustomEnderEyeItem(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));

    public static final RegistryObject<Item> ARCANE_EYE = ITEMS.register("arcane_eye",
            () -> new CustomEnderEyeItem(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));

    public static final RegistryObject<Item> ANCIENT_EYE = ITEMS.register("ancient_eye",
            () -> new CustomEnderEyeItem(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));

    public static final RegistryObject<Item> VAULT_EYE = ITEMS.register("vault_eye",
            () -> new CustomEnderEyeItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, End_remastered_promax.MODID);

    public static final RegistryObject<CreativeModeTab> ENVIRONMENT_EYE_TAB = TABS.register("environment_eye_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.end_remastered_promax.environment_eye_tab"))
                    .icon(() -> new ItemStack(ENVIRONMENT_EYE.get()))
                    .displayItems((params, output) -> {
                        output.accept(ENVIRONMENT_EYE.get());
                        output.accept(ENHANCE_EYE.get());
                        output.accept(WEIRD_EYE.get());
                        output.accept(ARCANE_EYE.get());
                        output.accept(ANCIENT_EYE.get());
                        output.accept(VAULT_EYE.get());
                    })
                    .build());
}