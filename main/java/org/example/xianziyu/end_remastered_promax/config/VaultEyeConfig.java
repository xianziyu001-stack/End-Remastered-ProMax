package org.example.xianziyu.end_remastered_promax.config;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import org.apache.commons.lang3.tuple.Pair;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.MOD)
public class VaultEyeConfig {
    public static final ForgeConfigSpec SPEC;
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static ForgeConfigSpec.BooleanValue TELEPORT_ENABLED;
    public static ForgeConfigSpec.EnumValue<TeleportTrigger> TELEPORT_TRIGGER;
    public static ForgeConfigSpec.ConfigValue<List<? extends String>> TELEPORT_DIMENSION_BLACKLIST;
    public static ForgeConfigSpec.ConfigValue<List<? extends String>> TELEPORT_DIMENSION_WHITELIST;
    public static ForgeConfigSpec.BooleanValue USE_WHITELIST;

    public static ForgeConfigSpec.BooleanValue ENABLE_ENVIRONMENT_EFFECTS;
    public static ForgeConfigSpec.BooleanValue ENABLE_ENHANCE_EFFECTS;
    public static ForgeConfigSpec.BooleanValue ENABLE_WEIRD_EFFECTS;
    public static ForgeConfigSpec.BooleanValue ENABLE_ARCANE_EFFECTS;
    public static ForgeConfigSpec.BooleanValue ENABLE_ANCIENT_EFFECTS;
    public static ForgeConfigSpec.BooleanValue ENABLE_WITHER_EFFECTS;

    public enum TeleportTrigger {
        KEY_PRESS,
        UNDEAD_PROCS,
        BOTH
    }

    static {
        BUILDER.push("teleport");
        TELEPORT_ENABLED = BUILDER
                .comment("是否启用传送功能。默认：true")
                .define("enabled", true);
        TELEPORT_TRIGGER = BUILDER
                .comment("触发传送的方式：KEY_PRESS=按下绑定键，UNDEAD_PROCS=触发不死之眼效果时，BOTH=两者均可。默认：BOTH")
                .defineEnum("trigger", TeleportTrigger.BOTH);
        TELEPORT_DIMENSION_BLACKLIST = BUILDER
                .comment("传送黑名单，这些维度不会被随机选中。格式：\"namespace:path\"。仅在 use_whitelist = false 时生效。默认：空")
                .defineList("dimension_blacklist", List.of(), obj -> obj instanceof String);
        TELEPORT_DIMENSION_WHITELIST = BUILDER
                .comment("传送白名单，仅这些维度会被选中。格式：\"namespace:path\"。仅在 use_whitelist = true 时生效。默认：空")
                .defineList("dimension_whitelist", List.of(), obj -> obj instanceof String);
        USE_WHITELIST = BUILDER
                .comment("是否使用白名单模式。false 表示使用黑名单模式。默认：false")
                .define("use_whitelist", false);
        BUILDER.pop();

        BUILDER.push("effects");
        ENABLE_ENVIRONMENT_EFFECTS = BUILDER.comment("启用环境之眼效果").define("environment", true);
        ENABLE_ENHANCE_EFFECTS = BUILDER.comment("启用提升之眼效果").define("enhance", true);
        ENABLE_WEIRD_EFFECTS = BUILDER.comment("启用怪异之眼效果").define("weird", true);
        ENABLE_ARCANE_EFFECTS = BUILDER.comment("启用魔能之眼效果").define("arcane", true);
        ENABLE_ANCIENT_EFFECTS = BUILDER.comment("启用古迹之眼效果").define("ancient", true);
        ENABLE_WITHER_EFFECTS = BUILDER.comment("启用凋零之眼效果").define("wither", true);
        BUILDER.pop();

        SPEC = BUILDER.build();
    }

    public static boolean teleportEnabled;
    public static TeleportTrigger teleportTrigger;
    public static Set<ResourceLocation> dimensionBlacklist;
    public static Set<ResourceLocation> dimensionWhitelist;
    public static boolean useWhitelist;

    public static boolean enableEnvironmentEffects;
    public static boolean enableEnhanceEffects;
    public static boolean enableWeirdEffects;
    public static boolean enableArcaneEffects;
    public static boolean enableAncientEffects;
    public static boolean enableWitherEffects;

    @SubscribeEvent
    static void onLoad(ModConfigEvent event) {
        if (event.getConfig().getSpec() != SPEC) return;
        teleportEnabled = TELEPORT_ENABLED.get();
        teleportTrigger = TELEPORT_TRIGGER.get();
        dimensionBlacklist = TELEPORT_DIMENSION_BLACKLIST.get().stream()
                .map(ResourceLocation::tryParse).collect(Collectors.toSet());
        dimensionWhitelist = TELEPORT_DIMENSION_WHITELIST.get().stream()
                .map(ResourceLocation::tryParse).collect(Collectors.toSet());
        useWhitelist = USE_WHITELIST.get();

        enableEnvironmentEffects = ENABLE_ENVIRONMENT_EFFECTS.get();
        enableEnhanceEffects = ENABLE_ENHANCE_EFFECTS.get();
        enableWeirdEffects = ENABLE_WEIRD_EFFECTS.get();
        enableArcaneEffects = ENABLE_ARCANE_EFFECTS.get();
        enableAncientEffects = ENABLE_ANCIENT_EFFECTS.get();
        enableWitherEffects = ENABLE_WITHER_EFFECTS.get();
    }
}