package org.example.xianziyu.end_remastered_promax.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.curios.*;
import top.theillusivec4.curios.api.CuriosCapability;
import top.theillusivec4.curios.api.type.capability.ICurio;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CuriosCompat {
    private static final ResourceLocation COLD_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "cold_eye");
    private static final ResourceLocation NETHER_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "nether_eye");
    private static final ResourceLocation LOST_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "lost_eye");
    private static final ResourceLocation BLACK_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "black_eye");
    private static final ResourceLocation CORRUPTED_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "corrupted_eye");
    private static final ResourceLocation OLD_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "old_eye");
    private static final ResourceLocation ROGUE_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "rogue_eye");
    private static final ResourceLocation CURSED_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "cursed_eye");
    private static final ResourceLocation EVIL_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "evil_eye");
    private static final ResourceLocation GUARDIAN_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "guardian_eye");
    private static final ResourceLocation MAGICAL_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "magical_eye");
    private static final ResourceLocation WITHER_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "wither_eye");
    private static final ResourceLocation WITCH_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "witch_eye");
    private static final ResourceLocation UNDEAD_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "undead_eye");
    private static final ResourceLocation EXOTIC_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "exotic_eye");
    private static final ResourceLocation CRYPTIC_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "cryptic_eye");
    private static final ResourceLocation ENVIRONMENT_EYE_ID = ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "environment_eye");
    private static final ResourceLocation ENHANCE_EYE_ID = ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "enhance_eye");
    private static final ResourceLocation ARCANE_EYE_ID = ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "arcane_eye");
    private static final ResourceLocation ANCIENT_EYE_ID = ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "ancient_eye");
    private static final ResourceLocation VAULT_EYE_ID = ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "vault_eye");

    @SubscribeEvent
    public static void attachCuriosCapabilities(AttachCapabilitiesEvent<ItemStack> event) {
        ItemStack stack = event.getObject();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (itemId == null) return;

        if (itemId.equals(COLD_EYE_ID)) {
            attachCapability(event, stack, COLD_EYE_ID.getPath(), new ColdEyeCurios(stack));
            return;
        }
        if (itemId.equals(NETHER_EYE_ID)) {
            attachCapability(event, stack, NETHER_EYE_ID.getPath(), new NetherEyeCurios(stack));
            return;
        }
        if (itemId.equals(LOST_EYE_ID)) {
            attachCapability(event, stack, LOST_EYE_ID.getPath(), new LostEyeCurios(stack));
            return;
        }
        if (itemId.equals(BLACK_EYE_ID)) {
            attachCapability(event, stack, BLACK_EYE_ID.getPath(), new BlackEyeCurios(stack));
            return;
        }
        if (itemId.equals(CORRUPTED_EYE_ID)) {
            attachCapability(event, stack, CORRUPTED_EYE_ID.getPath(), new CorruptedEyeCurios(stack));
            return;
        }
        if (itemId.equals(OLD_EYE_ID)) {
            attachCapability(event, stack, OLD_EYE_ID.getPath(), new OldEyeCurios(stack));
            return;
        }
        if (itemId.equals(ROGUE_EYE_ID)) {
            attachCapability(event, stack, ROGUE_EYE_ID.getPath(), new RogueEyeCurios(stack));
            return;
        }
        if (itemId.equals(CURSED_EYE_ID)) {
            attachCapability(event, stack, CURSED_EYE_ID.getPath(), new CursedEyeCurios(stack));
            return;
        }
        if (itemId.equals(EVIL_EYE_ID)) {
            attachCapability(event, stack, EVIL_EYE_ID.getPath(), new EvilEyeCurios(stack));
            return;
        }
        if (itemId.equals(GUARDIAN_EYE_ID)) {
            attachCapability(event, stack, GUARDIAN_EYE_ID.getPath(), new GuardianEyeCurios(stack));
            return;
        }
        if (itemId.equals(MAGICAL_EYE_ID)) {
            attachCapability(event, stack, MAGICAL_EYE_ID.getPath(), new MagicalEyeCurios(stack));
            return;
        }
        if (itemId.equals(WITHER_EYE_ID)) {
            attachCapability(event, stack, WITHER_EYE_ID.getPath(), new WitherEyeCurios(stack));
            return;
        }
        if (itemId.equals(WITCH_EYE_ID)) {
            attachCapability(event, stack, WITCH_EYE_ID.getPath(), new WitchEyeCurios(stack));
            return;
        }
        if (itemId.equals(UNDEAD_EYE_ID)) {
            attachCapability(event, stack, UNDEAD_EYE_ID.getPath(), new UndeadEyeCurios(stack));
            return;
        }
        if (itemId.equals(EXOTIC_EYE_ID)) {
            attachCapability(event, stack, EXOTIC_EYE_ID.getPath(), new ExoticEyeCurios(stack));
            return;
        }
        if (itemId.equals(CRYPTIC_EYE_ID)) {
            attachCapability(event, stack, CRYPTIC_EYE_ID.getPath(), new CrypticEyeCurios(stack));
            return;
        }
        if (itemId.equals(ENVIRONMENT_EYE_ID)) {
            attachCapability(event, stack, ENVIRONMENT_EYE_ID.getPath(), new EnvironmentEyeCurios(stack));
            return;
        }
        if (itemId.equals(ENHANCE_EYE_ID)) {
            attachCapability(event, stack, ENHANCE_EYE_ID.getPath(), new EnhanceEyeCurios(stack));
            return;
        }
        if (itemId.equals(ARCANE_EYE_ID)) {
            attachCapability(event, stack, "arcane_eye", new ArcaneEyeCurios(stack));
            return;
        }
        if (itemId.equals(ANCIENT_EYE_ID)) {
            attachCapability(event, stack, "ancient_eye", new AncientEyeCurios(stack));
            return;
        }
        if (itemId.equals(VAULT_EYE_ID)) {
            attachCapability(event, stack, "vault_eye", new VaultEyeCurios(stack));
            return;
        }


    }

    private static void attachCapability(AttachCapabilitiesEvent<ItemStack> event, ItemStack stack, String name, ICurio curio) {
        LazyOptional<ICurio> curioLazy = LazyOptional.of(() -> curio);
        ICapabilityProvider provider = new ICapabilityProvider() {
            @Nonnull
            @Override
            public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable net.minecraft.core.Direction side) {
                return CuriosCapability.ITEM.orEmpty(cap, curioLazy);
            }
        };

        event.addCapability(
                ResourceLocation.fromNamespaceAndPath("end_remastered_promax", name + "_curio"),
                provider
        );
        event.addListener(curioLazy::invalidate);
    }
}