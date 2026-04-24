package org.example.xianziyu.end_remastered_promax.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.example.xianziyu.end_remastered_promax.End_remastered_promax;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = End_remastered_promax.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModKeyBindings {
    public static final KeyMapping VAULT_EYE_TELEPORT = new KeyMapping(
            "key.end_remastered_promax.vault_eye_teleport",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_V,
            "key.categories.end_remastered_promax"
    );

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(VAULT_EYE_TELEPORT);
    }
}