package org.example.xianziyu.end_remastered_promax;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.Item;

import net.minecraft.world.entity.EntityType;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.HashMap;

import net.minecraft.world.item.ItemStack;
import java.util.Map;
import java.util.ArrayList;

import net.minecraft.world.effect.MobEffect;


@Mod.EventBusSubscriber(modid = End_remastered_promax.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.IntValue BLACK_EYE_BRIGHTNESS_THRESHOLD;
    public static final ForgeConfigSpec.DoubleValue BLACK_EYE_DAMAGE_REDUCTION_PER_LEVEL;
    public static final ForgeConfigSpec.DoubleValue BLACK_EYE_DAMAGE_BONUS_PER_LEVEL;

    public static final ForgeConfigSpec.IntValue COLD_EYE_SLOWNESS_DURATION;
    public static final ForgeConfigSpec.IntValue COLD_EYE_SLOWNESS_AMPLIFIER;
    public static final ForgeConfigSpec.IntValue COLD_EYE_WEAKNESS_DURATION;
    public static final ForgeConfigSpec.IntValue COLD_EYE_WEAKNESS_AMPLIFIER;
    public static final ForgeConfigSpec.BooleanValue COLD_EYE_IMMUNE_TO_FREEZING;

    public static final ForgeConfigSpec.DoubleValue CORRUPTED_EYE_SELF_DAMAGE_RATIO;
    public static final ForgeConfigSpec.DoubleValue CORRUPTED_EYE_TARGET_DAMAGE_RATIO;

    public static final ForgeConfigSpec.DoubleValue CRYPTIC_EYE_DAMAGE_PER_LEVEL;

    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> CURSED_EYE_EFFECTS;

    public static final ForgeConfigSpec.DoubleValue EVIL_EYE_DAMAGE_REDUCTION;

    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> EXOTIC_EYE_AFFECTED_ATTRIBUTES;
    public static final ForgeConfigSpec.DoubleValue EXOTIC_EYE_BONUS_PERCENT;

    public static final ForgeConfigSpec.IntValue GUARDIAN_EYE_EFFECT_RADIUS;
    public static final ForgeConfigSpec.IntValue GUARDIAN_EYE_DAMAGE_INTERVAL;
    public static final ForgeConfigSpec.IntValue GUARDIAN_EYE_DIG_SLOWDOWN_AMPLIFIER;
    public static final ForgeConfigSpec.IntValue GUARDIAN_EYE_MOVEMENT_SLOWDOWN_AMPLIFIER;
    public static final ForgeConfigSpec.DoubleValue GUARDIAN_EYE_DAMAGE_PERCENT;
    public static final ForgeConfigSpec.BooleanValue GUARDIAN_EYE_WATER_BREATHING_ENABLED;
    public static final ForgeConfigSpec.BooleanValue GUARDIAN_EYE_REMOVE_DIG_SLOWDOWN_ENABLED;

    public static final ForgeConfigSpec.DoubleValue LOST_EYE_ATTACK_DAMAGE_BONUS;
    public static final ForgeConfigSpec.IntValue LOST_EYE_REPAIR_INTERVAL;
    public static final ForgeConfigSpec.DoubleValue LOST_EYE_REPAIR_PERCENT;
    public static final ForgeConfigSpec.IntValue LOST_EYE_MAX_REPAIR_ITEMS;

    public static final ForgeConfigSpec.DoubleValue MAGICAL_EYE_DAMAGE_MULTIPLIER;
    public static final ForgeConfigSpec.DoubleValue MAGICAL_EYE_DAMAGE_REDUCTION;
    public static final ForgeConfigSpec.DoubleValue MAGICAL_EYE_TOTEM_DROP_CHANCE;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> MAGICAL_EYE_EXTRA_ENTITIES;

    public static final ForgeConfigSpec.BooleanValue NETHER_EYE_IMMUNE_TO_FIRE;
    public static final ForgeConfigSpec.DoubleValue NETHER_EYE_DAMAGE_MULTIPLIER_OVERWORLD;
    public static final ForgeConfigSpec.DoubleValue NETHER_EYE_DAMAGE_MULTIPLIER_NETHER;

    public static final ForgeConfigSpec.IntValue OLD_EYE_HEAL_INTERVAL;
    public static final ForgeConfigSpec.DoubleValue OLD_EYE_HEAL_PERCENT;
    public static final ForgeConfigSpec.DoubleValue OLD_EYE_HEAL_FLAT;

    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ROGUE_EYE_ENTITY_DROPS;
    public static final ForgeConfigSpec.DoubleValue ROGUE_EYE_DROP_CHANCE;
    public static final ForgeConfigSpec.DoubleValue ROGUE_EYE_WARDEN_DROP_CHANCE;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ROGUE_EYE_WARDEN_DROPS;

    public static final ForgeConfigSpec.IntValue UNDEAD_EYE_COOLDOWN_SECONDS;
    public static final ForgeConfigSpec.IntValue UNDEAD_EYE_INVULNERABLE_TICKS;

    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> WITCH_EYE_BENEFICIAL_EFFECTS;
    public static final ForgeConfigSpec.IntValue WITCH_EYE_EFFECT_DURATION;
    public static final ForgeConfigSpec.DoubleValue WITCH_EYE_TRIGGER_CHANCE;

    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> WITHER_EYE_UNDEAD_ENTITIES;
    public static final ForgeConfigSpec.IntValue WITHER_EYE_RETALIATION_RADIUS;

    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ENVIRONMENT_EYE_AFFECTED_ATTRIBUTES;
    public static final ForgeConfigSpec.DoubleValue ENVIRONMENT_EYE_BONUS_PERCENT;
    public static final ForgeConfigSpec.BooleanValue ENVIRONMENT_EYE_IMMUNE_TO_FIRE;
    public static final ForgeConfigSpec.DoubleValue ENVIRONMENT_EYE_DAMAGE_MULTIPLIER_OVERWORLD;
    public static final ForgeConfigSpec.DoubleValue ENVIRONMENT_EYE_DAMAGE_MULTIPLIER_NETHER;
    public static final ForgeConfigSpec.IntValue ENVIRONMENT_EYE_SLOWNESS_DURATION;
    public static final ForgeConfigSpec.IntValue ENVIRONMENT_EYE_SLOWNESS_AMPLIFIER;
    public static final ForgeConfigSpec.IntValue ENVIRONMENT_EYE_WEAKNESS_DURATION;
    public static final ForgeConfigSpec.IntValue ENVIRONMENT_EYE_WEAKNESS_AMPLIFIER;
    public static final ForgeConfigSpec.BooleanValue ENVIRONMENT_EYE_IMMUNE_TO_FREEZING;
    public static final ForgeConfigSpec.DoubleValue ENVIRONMENT_EYE_ARMOR_PENETRATION;

    public static final ForgeConfigSpec.IntValue ENHANCE_EYE_BRIGHTNESS_THRESHOLD;
    public static final ForgeConfigSpec.DoubleValue ENHANCE_EYE_DAMAGE_REDUCTION_PER_LEVEL;
    public static final ForgeConfigSpec.DoubleValue ENHANCE_EYE_DAMAGE_BONUS_PER_LEVEL;
    public static final ForgeConfigSpec.DoubleValue ENHANCE_EYE_SELF_DAMAGE_RATIO;
    public static final ForgeConfigSpec.DoubleValue ENHANCE_EYE_TARGET_DAMAGE_RATIO;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ENHANCE_EYE_ENTITY_DROPS;
    public static final ForgeConfigSpec.DoubleValue ENHANCE_EYE_DROP_CHANCE;
    public static final ForgeConfigSpec.DoubleValue ENHANCE_EYE_WARDEN_DROP_CHANCE;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ENHANCE_EYE_WARDEN_DROPS;
    public static final ForgeConfigSpec.DoubleValue ENHANCE_EYE_MAX_HEALTH_BONUS;


    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> WEIRD_EYE_CURSED_EFFECTS;
    public static final ForgeConfigSpec.IntValue WEIRD_EYE_EFFECT_RADIUS;
    public static final ForgeConfigSpec.IntValue WEIRD_EYE_DAMAGE_INTERVAL;
    public static final ForgeConfigSpec.IntValue WEIRD_EYE_DIG_SLOWDOWN_AMPLIFIER;
    public static final ForgeConfigSpec.IntValue WEIRD_EYE_MOVEMENT_SLOWDOWN_AMPLIFIER;
    public static final ForgeConfigSpec.DoubleValue WEIRD_EYE_DAMAGE_PERCENT;
    public static final ForgeConfigSpec.BooleanValue WEIRD_EYE_WATER_BREATHING_ENABLED;
    public static final ForgeConfigSpec.BooleanValue WEIRD_EYE_REMOVE_DIG_SLOWDOWN_ENABLED;
    public static final ForgeConfigSpec.IntValue WEIRD_EYE_COOLDOWN_SECONDS;
    public static final ForgeConfigSpec.IntValue WEIRD_EYE_INVULNERABLE_TICKS;
    public static final ForgeConfigSpec.DoubleValue WEIRD_EYE_DAMAGE_CAP_PERCENT;
    public static final ForgeConfigSpec.DoubleValue WEIRD_EYE_DAMAGE_CAP_FLAT;
    public static final ForgeConfigSpec.BooleanValue WEIRD_EYE_DAMAGE_CAP_ENABLED;

    public static final ForgeConfigSpec.DoubleValue ARCANE_EYE_DAMAGE_PER_LEVEL;
    public static final ForgeConfigSpec.DoubleValue ARCANE_EYE_DAMAGE_REDUCTION;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ARCANE_EYE_BENEFICIAL_EFFECTS;
    public static final ForgeConfigSpec.IntValue ARCANE_EYE_EFFECT_DURATION;
    public static final ForgeConfigSpec.DoubleValue ARCANE_EYE_TRIGGER_CHANCE;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ARCANE_EYE_IMMUNITY_EFFECTS;

    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_ATTACK_DAMAGE_BONUS;
    public static final ForgeConfigSpec.IntValue ANCIENT_EYE_REPAIR_INTERVAL;
    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_REPAIR_PERCENT;
    public static final ForgeConfigSpec.IntValue ANCIENT_EYE_MAX_REPAIR_ITEMS;
    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_MAGICAL_DAMAGE_MULTIPLIER;
    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_MAGICAL_DAMAGE_REDUCTION;
    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_MAGICAL_TOTEM_DROP_CHANCE;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ANCIENT_EYE_MAGICAL_EXTRA_ENTITIES;
    public static final ForgeConfigSpec.IntValue ANCIENT_EYE_HEAL_INTERVAL;
    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_HEAL_PERCENT;
    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_HEAL_FLAT;
    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_DAMAGE_THRESHOLD;
    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_DAMAGE_ABOVE_BONUS;
    public static final ForgeConfigSpec.BooleanValue ANCIENT_EYE_DAMAGE_ABOVE_IS_PERCENT;
    public static final ForgeConfigSpec.DoubleValue ANCIENT_EYE_DAMAGE_BELOW_FIXED;
    public static final ForgeConfigSpec.BooleanValue ANCIENT_EYE_DAMAGE_BELOW_IS_PERCENT;

    static {

        BUILDER.push("black_eye");
        BLACK_EYE_BRIGHTNESS_THRESHOLD = BUILDER
                .comment("亮度阈值，低于此值时效果生效。默认：10")
                .defineInRange("brightness_threshold", 10, 0, 15);
        BLACK_EYE_DAMAGE_REDUCTION_PER_LEVEL = BUILDER
                .comment("每低于阈值一级增加的伤害减免比例。默认：0.03 (3%)")
                .defineInRange("damage_reduction_per_level", 0.03, 0.0, 1.0);
        BLACK_EYE_DAMAGE_BONUS_PER_LEVEL = BUILDER
                .comment("每低于阈值一级增加的伤害加成比例。默认：0.05 (5%)")
                .defineInRange("damage_bonus_per_level", 0.05, 0.0, Double.MAX_VALUE);
        BUILDER.pop();

        BUILDER.push("cold_eye");
        COLD_EYE_SLOWNESS_DURATION = BUILDER
                .comment("攻击时施加缓慢效果的持续时间（tick）。默认：60（3秒）")
                .defineInRange("slowness_duration", 60, 0, Integer.MAX_VALUE);
        COLD_EYE_SLOWNESS_AMPLIFIER = BUILDER
                .comment("攻击时施加缓慢效果的等级（0=I级，1=II级）。默认：1（II级）")
                .defineInRange("slowness_amplifier", 1, 0, 255);
        COLD_EYE_WEAKNESS_DURATION = BUILDER
                .comment("攻击时施加虚弱效果的持续时间（tick）。默认：60（3秒）")
                .defineInRange("weakness_duration", 60, 0, Integer.MAX_VALUE);
        COLD_EYE_WEAKNESS_AMPLIFIER = BUILDER
                .comment("攻击时施加虚弱效果的等级（0=I级）。默认：0（I级）")
                .defineInRange("weakness_amplifier", 0, 0, 255);
        COLD_EYE_IMMUNE_TO_FREEZING = BUILDER
                .comment("是否免疫冰冻（细雪冻伤）。默认：true")
                .define("immune_to_freezing", true);
        BUILDER.pop();

        BUILDER.push("corrupted_eye");
        CORRUPTED_EYE_SELF_DAMAGE_RATIO = BUILDER
                .comment("攻击时自身受到的额外伤害比例（基于自身最大生命值）。默认：0.05 (5%)")
                .defineInRange("self_damage_ratio", 0.05, 0.0, 1.0);
        CORRUPTED_EYE_TARGET_DAMAGE_RATIO = BUILDER
                .comment("攻击时目标受到的额外伤害比例（基于目标最大生命值）。默认：0.05 (5%)")
                .defineInRange("target_damage_ratio", 0.05, 0.0, Double.MAX_VALUE);
        BUILDER.pop();

        BUILDER.push("cryptic_eye");
        CRYPTIC_EYE_DAMAGE_PER_LEVEL = BUILDER
                .comment("每级附魔增加的伤害比例。默认：0.02 (2%)")
                .defineInRange("damage_per_level", 0.02, 0.0, Double.MAX_VALUE);
        BUILDER.pop();

        BUILDER.push("cursed_eye");
        CURSED_EYE_EFFECTS = BUILDER
                .comment("攻击者将受到的负面效果列表。格式：\"效果ID,持续时间(tick),等级\"。等级：0=I级，1=II级，以此类推。默认：凋零II(1200tick)、剧毒II(1200tick)、缓慢II(1200tick)")
                .defineList("effects",
                        List.of("minecraft:wither,1200,1", "minecraft:poison,1200,1", "minecraft:slowness,1200,1"),
                        obj -> obj instanceof String str && str.split(",").length == 3);
        BUILDER.pop();

        BUILDER.push("evil_eye");
        EVIL_EYE_DAMAGE_REDUCTION = BUILDER
                .comment("魔法伤害减免比例（即实际承受伤害的比例）。默认：0.4（减免60%）")
                .defineInRange("damage_reduction", 0.4, 0.0, 1.0);
        BUILDER.pop();

        BUILDER.push("exotic_eye");
        EXOTIC_EYE_AFFECTED_ATTRIBUTES = BUILDER
                .comment("获得加成的属性列表。格式：属性注册名（例如 minecraft:generic.max_health）。默认：最大生命、攻击伤害、护甲、盔甲韧性、移动速度、攻击速度、幸运、击退抗性、跟随范围")
                .defineList("affected_attributes",
                        List.of(
                                "minecraft:generic.max_health",
                                "minecraft:generic.attack_damage",
                                "minecraft:generic.armor",
                                "minecraft:generic.armor_toughness",
                                "minecraft:generic.movement_speed",
                                "minecraft:generic.attack_speed",
                                "minecraft:generic.luck",
                                "minecraft:generic.knockback_resistance",
                                "minecraft:generic.follow_range"
                        ),
                        obj -> obj instanceof String);
        EXOTIC_EYE_BONUS_PERCENT = BUILDER
                .comment("属性加成比例（基于基础值）。默认：0.10（10%）")
                .defineInRange("bonus_percent", 0.10, 0.0, Double.MAX_VALUE);
        BUILDER.pop();

        BUILDER.push("guardian_eye");
        GUARDIAN_EYE_EFFECT_RADIUS = BUILDER
                .comment("范围光环的半径（格）。默认：12")
                .defineInRange("effect_radius", 12, 1, 64);
        GUARDIAN_EYE_DAMAGE_INTERVAL = BUILDER
                .comment("光环触发间隔（tick）。默认：40（2秒）")
                .defineInRange("damage_interval", 40, 1, Integer.MAX_VALUE);
        GUARDIAN_EYE_DIG_SLOWDOWN_AMPLIFIER = BUILDER
                .comment("施加挖掘疲劳的等级（0=I级，1=II级）。默认：1（II级）")
                .defineInRange("dig_slowdown_amplifier", 1, 0, 255);
        GUARDIAN_EYE_MOVEMENT_SLOWDOWN_AMPLIFIER = BUILDER
                .comment("施加缓慢的等级（0=I级，1=II级）。默认：0（I级）")
                .defineInRange("movement_slowdown_amplifier", 0, 0, 255);
        GUARDIAN_EYE_DAMAGE_PERCENT = BUILDER
                .comment("每次造成的魔法伤害比例（基于玩家最大生命值）。默认：0.1（10%）")
                .defineInRange("damage_percent", 0.1, 0.0, Double.MAX_VALUE);
        GUARDIAN_EYE_WATER_BREATHING_ENABLED = BUILDER
                .comment("在水中时是否获得水下呼吸效果。默认：true")
                .define("water_breathing_enabled", true);
        GUARDIAN_EYE_REMOVE_DIG_SLOWDOWN_ENABLED = BUILDER
                .comment("在水中时是否移除挖掘疲劳效果。默认：true")
                .define("remove_dig_slowdown_enabled", true);
        BUILDER.pop();

        BUILDER.push("lost_eye");
        LOST_EYE_ATTACK_DAMAGE_BONUS = BUILDER
                .comment("近战伤害加成值（直接加算）。默认：2.0")
                .defineInRange("attack_damage_bonus", 2.0, 0.0, Double.MAX_VALUE);
        LOST_EYE_REPAIR_INTERVAL = BUILDER
                .comment("耐久修复间隔（tick）。默认：20（每秒一次）")
                .defineInRange("repair_interval", 20, 1, Integer.MAX_VALUE);
        LOST_EYE_REPAIR_PERCENT = BUILDER
                .comment("每次修复的比例（基于物品最大耐久）。默认：0.01（1%）")
                .defineInRange("repair_percent", 0.01, 0.0, 1.0);
        LOST_EYE_MAX_REPAIR_ITEMS = BUILDER
                .comment("每次最多修复的物品数量。默认：1")
                .defineInRange("max_repair_items", 1, 1, Integer.MAX_VALUE);
        BUILDER.pop();

        BUILDER.push("magical_eye");
        MAGICAL_EYE_DAMAGE_MULTIPLIER = BUILDER
                .comment("对灾厄村民（及额外生物）的伤害倍率。默认：2.0（+100% 伤害）")
                .defineInRange("damage_multiplier", 2.0, 0.0, Double.MAX_VALUE);
        MAGICAL_EYE_DAMAGE_REDUCTION = BUILDER
                .comment("受到灾厄村民（及额外生物）攻击时的伤害减免比例（即实际承受伤害的比例）。默认：0.5（减免50%）")
                .defineInRange("damage_reduction", 0.5, 0.0, 1.0);
        MAGICAL_EYE_TOTEM_DROP_CHANCE = BUILDER
                .comment("击杀灾厄村民（及额外生物）时掉落不死图腾的概率。默认：0.3（30%）")
                .defineInRange("totem_drop_chance", 0.3, 0.0, 1.0);
        MAGICAL_EYE_EXTRA_ENTITIES = BUILDER
                .comment("额外享受上述效果的生物列表。格式：实体注册名（例如 minecraft:pillager）。默认：空列表")
                .defineList("extra_entities", List.of(), obj -> obj instanceof String);
        BUILDER.pop();

        BUILDER.push("nether_eye");
        NETHER_EYE_IMMUNE_TO_FIRE = BUILDER
                .comment("是否免疫火焰伤害。默认：true")
                .define("immune_to_fire", true);
        NETHER_EYE_DAMAGE_MULTIPLIER_OVERWORLD = BUILDER
                .comment("在主世界（及其他非下界维度）对燃烧目标的伤害倍率。默认：1.5（+50%）")
                .defineInRange("damage_multiplier_overworld", 1.5, 1.0, Double.MAX_VALUE);
        NETHER_EYE_DAMAGE_MULTIPLIER_NETHER = BUILDER
                .comment("在下界维度对燃烧目标的伤害倍率。默认：2.0（+100%）")
                .defineInRange("damage_multiplier_nether", 2.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();

        BUILDER.push("old_eye");
        OLD_EYE_HEAL_INTERVAL = BUILDER
                .comment("回复间隔（tick）。默认：10（每秒2次）")
                .defineInRange("heal_interval", 10, 1, Integer.MAX_VALUE);
        OLD_EYE_HEAL_PERCENT = BUILDER
                .comment("每次回复最大生命值的比例。默认：0.01（1%）")
                .defineInRange("heal_percent", 0.01, 0.0, 1.0);
        OLD_EYE_HEAL_FLAT = BUILDER
                .comment("每次回复的固定额外生命值。默认：1.0")
                .defineInRange("heal_flat", 1.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();

        BUILDER.push("rogue_eye");
        ROGUE_EYE_ENTITY_DROPS = BUILDER
                .comment("实体额外掉落映射表。格式：\"实体注册名,物品注册名,数量\"。默认包含村民、铁傀儡、末影人、猪灵、猪灵蛮兵、凋灵骷髅、美西螈、猪、牛、羊、僵尸、骷髅、苦力怕等")
                .defineList("entity_drops",
                        List.of(
                                "minecraft:villager,minecraft:emerald,1",
                                "minecraft:iron_golem,minecraft:iron_ingot,1",
                                "minecraft:enderman,minecraft:ender_pearl,1",
                                "minecraft:piglin,minecraft:gold_ingot,1",
                                "minecraft:piglin_brute,minecraft:netherite_scrap,1",
                                "minecraft:wither_skeleton,minecraft:wither_skeleton_skull,1",
                                "minecraft:axolotl,minecraft:diamond,1",
                                "minecraft:pig,minecraft:golden_carrot,1",
                                "minecraft:cow,minecraft:milk_bucket,1",
                                "minecraft:sheep,minecraft:white_wool,1",
                                "minecraft:zombie,minecraft:iron_ingot,1",
                                "minecraft:skeleton,minecraft:arrow,1",
                                "minecraft:creeper,minecraft:tnt,1"
                        ),
                        obj -> obj instanceof String str && str.split(",").length == 3);
        ROGUE_EYE_DROP_CHANCE = BUILDER
                .comment("普通实体掉落概率。默认：0.25（25%）")
                .defineInRange("drop_chance", 0.25, 0.0, 1.0);
        ROGUE_EYE_WARDEN_DROP_CHANCE = BUILDER
                .comment("监守者掉落触发概率。默认：0.20（20%）")
                .defineInRange("warden_drop_chance", 0.20, 0.0, 1.0);
        ROGUE_EYE_WARDEN_DROPS = BUILDER
                .comment("监守者额外掉落物列表。格式：\"物品注册名,数量,权重\"。默认：附魔金苹果权重10（10%），金苹果权重90（90%）")
                .defineList("warden_drops",
                        List.of(
                                "minecraft:enchanted_golden_apple,1,10",
                                "minecraft:golden_apple,1,90"
                        ),
                        obj -> obj instanceof String str && str.split(",").length == 3);
        BUILDER.pop();

        BUILDER.push("undead_eye");
        UNDEAD_EYE_COOLDOWN_SECONDS = BUILDER
                .comment("触发后的冷却时间（秒）。默认：60")
                .defineInRange("cooldown_seconds", 60, 0, Integer.MAX_VALUE);
        UNDEAD_EYE_INVULNERABLE_TICKS = BUILDER
                .comment("触发后获得的无敌时间（tick）。默认：20（1秒）")
                .defineInRange("invulnerable_ticks", 20, 0, Integer.MAX_VALUE);
        BUILDER.pop();

        BUILDER.push("witch_eye");
        WITCH_EYE_BENEFICIAL_EFFECTS = BUILDER
                .comment("受伤时可获得的正面效果列表。格式：效果注册名（例如 minecraft:speed）。默认：速度、急迫、力量、跳跃提升、生命恢复、抗性提升、防火、水下呼吸、隐身、夜视、生命提升、伤害吸收、饱和、幸运")
                .defineList("beneficial_effects",
                        List.of(
                                "minecraft:speed",
                                "minecraft:haste",
                                "minecraft:strength",
                                "minecraft:jump_boost",
                                "minecraft:regeneration",
                                "minecraft:resistance",
                                "minecraft:fire_resistance",
                                "minecraft:water_breathing",
                                "minecraft:invisibility",
                                "minecraft:night_vision",
                                "minecraft:health_boost",
                                "minecraft:absorption",
                                "minecraft:saturation",
                                "minecraft:luck"
                        ),
                        obj -> obj instanceof String);
        WITCH_EYE_EFFECT_DURATION = BUILDER
                .comment("获得效果的持续时间（tick）。默认：200（10秒）")
                .defineInRange("effect_duration", 200, 1, Integer.MAX_VALUE);
        WITCH_EYE_TRIGGER_CHANCE = BUILDER
                .comment("受伤时触发效果的概率。默认：1.0（100%）")
                .defineInRange("trigger_chance", 1.0, 0.0, 1.0);
        BUILDER.pop();

        BUILDER.push("wither_eye");
        WITHER_EYE_UNDEAD_ENTITIES = BUILDER
                .comment("被视为亡灵生物的实体列表。格式：实体注册名（例如 minecraft:zombie）。默认：僵尸、尸壳、溺尸、僵尸村民、僵尸猪灵、骷髅、流浪者、凋灵骷髅、幻翼、凋灵、骷髅马、僵尸马、僵尸疣猪兽")
                .defineList("undead_entities",
                        List.of(
                                "minecraft:zombie",
                                "minecraft:husk",
                                "minecraft:drowned",
                                "minecraft:zombie_villager",
                                "minecraft:zombified_piglin",
                                "minecraft:skeleton",
                                "minecraft:stray",
                                "minecraft:wither_skeleton",
                                "minecraft:phantom",
                                "minecraft:wither",
                                "minecraft:skeleton_horse",
                                "minecraft:zombie_horse",
                                "minecraft:zoglin"
                        ),
                        obj -> obj instanceof String);
        WITHER_EYE_RETALIATION_RADIUS = BUILDER
                .comment("反击光环的半径（格）。默认：32")
                .defineInRange("retaliation_radius", 32, 1, 128);
        BUILDER.pop();

        BUILDER.push("environment_eye");
        ENVIRONMENT_EYE_AFFECTED_ATTRIBUTES = BUILDER
                .comment("（异国之眼）获得加成的属性列表。默认：最大生命、攻击伤害、护甲、盔甲韧性、移动速度、攻击速度、幸运、击退抗性、跟随范围")
                .defineList("affected_attributes",
                        List.of(
                                "minecraft:generic.max_health",
                                "minecraft:generic.attack_damage",
                                "minecraft:generic.armor",
                                "minecraft:generic.armor_toughness",
                                "minecraft:generic.movement_speed",
                                "minecraft:generic.attack_speed",
                                "minecraft:generic.luck",
                                "minecraft:generic.knockback_resistance",
                                "minecraft:generic.follow_range"
                        ),
                        obj -> obj instanceof String);
        ENVIRONMENT_EYE_BONUS_PERCENT = BUILDER
                .comment("（异国之眼）属性加成比例。默认：0.15（15%）")
                .defineInRange("bonus_percent", 0.15, 0.0, Double.MAX_VALUE);
        ENVIRONMENT_EYE_IMMUNE_TO_FIRE = BUILDER
                .comment("（下界之眼）是否免疫火焰伤害。默认：true")
                .define("immune_to_fire", true);
        ENVIRONMENT_EYE_DAMAGE_MULTIPLIER_OVERWORLD = BUILDER
                .comment("（下界之眼）在主世界对燃烧目标的伤害倍率。默认：2.0（2倍）")
                .defineInRange("damage_multiplier_overworld", 2.0, 1.0, Double.MAX_VALUE);
        ENVIRONMENT_EYE_DAMAGE_MULTIPLIER_NETHER = BUILDER
                .comment("（下界之眼）在下界对燃烧目标的伤害倍率。默认：3.0（3倍）")
                .defineInRange("damage_multiplier_nether", 3.0, 1.0, Double.MAX_VALUE);
        ENVIRONMENT_EYE_SLOWNESS_DURATION = BUILDER
                .comment("（寒冰之眼）攻击时施加缓慢效果的持续时间（tick）。默认：60")
                .defineInRange("slowness_duration", 60, 0, Integer.MAX_VALUE);
        ENVIRONMENT_EYE_SLOWNESS_AMPLIFIER = BUILDER
                .comment("（寒冰之眼）攻击时施加缓慢效果的等级。默认：1（II级）")
                .defineInRange("slowness_amplifier", 1, 0, 255);
        ENVIRONMENT_EYE_WEAKNESS_DURATION = BUILDER
                .comment("（寒冰之眼）攻击时施加虚弱效果的持续时间（tick）。默认：60")
                .defineInRange("weakness_duration", 60, 0, Integer.MAX_VALUE);
        ENVIRONMENT_EYE_WEAKNESS_AMPLIFIER = BUILDER
                .comment("（寒冰之眼）攻击时施加虚弱效果的等级。默认：1（II级）")
                .defineInRange("weakness_amplifier", 1, 0, 255);
        ENVIRONMENT_EYE_IMMUNE_TO_FREEZING = BUILDER
                .comment("（寒冰之眼）是否免疫冰冻。默认：true")
                .define("immune_to_freezing", true);
        ENVIRONMENT_EYE_ARMOR_PENETRATION = BUILDER
                .comment("攻击时无视目标护甲的比例。默认：0.2（20%）")
                .defineInRange("armor_penetration", 0.2, 0.0, 1.0);
        BUILDER.pop();

        BUILDER.push("enhance_eye");
        ENHANCE_EYE_BRIGHTNESS_THRESHOLD = BUILDER
                .comment("（漆黑之眼）亮度阈值，低于此值时效果生效。默认：10")
                .defineInRange("brightness_threshold", 10, 0, 15);
        ENHANCE_EYE_DAMAGE_REDUCTION_PER_LEVEL = BUILDER
                .comment("（漆黑之眼）每低于阈值一级增加的伤害减免比例。默认：0.03 (3%)")
                .defineInRange("damage_reduction_per_level", 0.03, 0.0, 1.0);
        ENHANCE_EYE_DAMAGE_BONUS_PER_LEVEL = BUILDER
                .comment("（漆黑之眼）每低于阈值一级增加的伤害加成比例。默认：0.05 (5%)")
                .defineInRange("damage_bonus_per_level", 0.05, 0.0, Double.MAX_VALUE);
        ENHANCE_EYE_SELF_DAMAGE_RATIO = BUILDER
                .comment("（腐化之眼）攻击时自身受到的额外伤害比例。默认：0.05 (5%)")
                .defineInRange("self_damage_ratio", 0.05, 0.0, 1.0);
        ENHANCE_EYE_TARGET_DAMAGE_RATIO = BUILDER
                .comment("（腐化之眼）攻击时目标受到的额外伤害比例。默认：0.05 (5%)")
                .defineInRange("target_damage_ratio", 0.05, 0.0, Double.MAX_VALUE);
        ENHANCE_EYE_ENTITY_DROPS = BUILDER
                .comment("（无赖之眼）实体额外掉落映射表。格式同无赖之眼。默认与无赖之眼相同")
                .defineList("entity_drops",
                        List.of(
                                "minecraft:villager,minecraft:emerald,1",
                                "minecraft:iron_golem,minecraft:iron_ingot,1",
                                "minecraft:enderman,minecraft:ender_pearl,1",
                                "minecraft:piglin,minecraft:gold_ingot,1",
                                "minecraft:piglin_brute,minecraft:netherite_scrap,1",
                                "minecraft:wither_skeleton,minecraft:wither_skeleton_skull,1",
                                "minecraft:axolotl,minecraft:diamond,1",
                                "minecraft:pig,minecraft:golden_carrot,1",
                                "minecraft:cow,minecraft:milk_bucket,1",
                                "minecraft:sheep,minecraft:white_wool,1",
                                "minecraft:zombie,minecraft:iron_ingot,1",
                                "minecraft:skeleton,minecraft:arrow,1",
                                "minecraft:creeper,minecraft:tnt,1"
                        ),
                        obj -> obj instanceof String str && str.split(",").length == 3);
        ENHANCE_EYE_DROP_CHANCE = BUILDER
                .comment("（无赖之眼）普通实体掉落概率。默认：0.25 (25%)")
                .defineInRange("drop_chance", 0.25, 0.0, 1.0);
        ENHANCE_EYE_WARDEN_DROP_CHANCE = BUILDER
                .comment("（无赖之眼）监守者掉落触发概率。默认：0.20 (20%)")
                .defineInRange("warden_drop_chance", 0.20, 0.0, 1.0);
        ENHANCE_EYE_WARDEN_DROPS = BUILDER
                .comment("（无赖之眼）监守者额外掉落物列表。默认：附魔金苹果权重10，金苹果权重90")
                .defineList("warden_drops",
                        List.of(
                                "minecraft:enchanted_golden_apple,1,10",
                                "minecraft:golden_apple,1,90"
                        ),
                        obj -> obj instanceof String str && str.split(",").length == 3);
        ENHANCE_EYE_MAX_HEALTH_BONUS = BUILDER
                .comment("额外增加的最大生命值。默认：20.0")
                .defineInRange("max_health_bonus", 20.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();

        BUILDER.push("weird_eye");
        WEIRD_EYE_CURSED_EFFECTS = BUILDER
                .comment("（诅咒之眼）攻击者将受到的负面效果列表。默认：凋零II、剧毒II、缓慢II（各60秒）")
                .defineList("cursed_effects",
                        List.of("minecraft:wither,1200,1", "minecraft:poison,1200,1", "minecraft:slowness,1200,1"),
                        obj -> obj instanceof String str && str.split(",").length == 3);
        WEIRD_EYE_EFFECT_RADIUS = BUILDER
                .comment("（守卫者之眼）范围光环的半径（格）。默认：12")
                .defineInRange("effect_radius", 12, 1, 64);
        WEIRD_EYE_DAMAGE_INTERVAL = BUILDER
                .comment("（守卫者之眼）光环触发间隔（tick）。默认：40（2秒）")
                .defineInRange("damage_interval", 40, 1, Integer.MAX_VALUE);
        WEIRD_EYE_DIG_SLOWDOWN_AMPLIFIER = BUILDER
                .comment("（守卫者之眼）施加挖掘疲劳的等级。默认：1（II级）")
                .defineInRange("dig_slowdown_amplifier", 1, 0, 255);
        WEIRD_EYE_MOVEMENT_SLOWDOWN_AMPLIFIER = BUILDER
                .comment("（守卫者之眼）施加缓慢的等级。默认：0（I级）")
                .defineInRange("movement_slowdown_amplifier", 0, 0, 255);
        WEIRD_EYE_DAMAGE_PERCENT = BUILDER
                .comment("（守卫者之眼）每次造成的魔法伤害比例。默认：0.1（10%）")
                .defineInRange("damage_percent", 0.1, 0.0, Double.MAX_VALUE);
        WEIRD_EYE_WATER_BREATHING_ENABLED = BUILDER
                .comment("（守卫者之眼）是否获得水下呼吸。默认：true")
                .define("water_breathing_enabled", true);
        WEIRD_EYE_REMOVE_DIG_SLOWDOWN_ENABLED = BUILDER
                .comment("（守卫者之眼）是否移除挖掘疲劳。默认：true")
                .define("remove_dig_slowdown_enabled", true);
        WEIRD_EYE_COOLDOWN_SECONDS = BUILDER
                .comment("（不死之眼）免死冷却时间（秒）。默认：60")
                .defineInRange("cooldown_seconds", 60, 0, Integer.MAX_VALUE);
        WEIRD_EYE_INVULNERABLE_TICKS = BUILDER
                .comment("（不死之眼）触发后无敌时间（tick）。默认：20（1秒）")
                .defineInRange("invulnerable_ticks", 20, 0, Integer.MAX_VALUE);
        WEIRD_EYE_DAMAGE_CAP_ENABLED = BUILDER
                .comment("限伤：是否启用限伤机制。默认：true （百分比限伤与固定数值限伤可以共存，但不建议这么做，因为会取最低值导致其中一项无效）")
                .define("damage_cap_enabled", true);
        WEIRD_EYE_DAMAGE_CAP_PERCENT = BUILDER
                .comment("百分比限伤：单次伤害上限比例（基于玩家最大生命值）。0表示不限。默认：0.5（50%）")
                .defineInRange("damage_cap_percent", 0.5, 0.0, 1.0);
        WEIRD_EYE_DAMAGE_CAP_FLAT = BUILDER
                .comment("固定数值限伤：单次伤害固定上限值。0表示不限。默认：0.0")
                .defineInRange("damage_cap_flat", 0.0, 0.0, Double.MAX_VALUE);

        BUILDER.pop();

        BUILDER.push("arcane_eye");
        ARCANE_EYE_DAMAGE_PER_LEVEL = BUILDER
                .comment("（神秘之眼）每级附魔增加的伤害比例。默认：0.02 (2%)")
                .defineInRange("damage_per_level", 0.02, 0.0, Double.MAX_VALUE);
        ARCANE_EYE_DAMAGE_REDUCTION = BUILDER
                .comment("（恶魔之眼）魔法伤害减免比例（即实际承受伤害的比例）。默认：0.4（减免60%）")
                .defineInRange("damage_reduction", 0.4, 0.0, 1.0);
        ARCANE_EYE_BENEFICIAL_EFFECTS = BUILDER
                .comment("（巫师之眼）受伤时可获得的正面效果列表。默认：速度、急迫、力量、跳跃提升、生命恢复、抗性提升、防火、水下呼吸、隐身、夜视、生命提升、伤害吸收、饱和、幸运")
                .defineList("beneficial_effects",
                        List.of(
                                "minecraft:speed",
                                "minecraft:haste",
                                "minecraft:strength",
                                "minecraft:jump_boost",
                                "minecraft:regeneration",
                                "minecraft:resistance",
                                "minecraft:fire_resistance",
                                "minecraft:water_breathing",
                                "minecraft:invisibility",
                                "minecraft:night_vision",
                                "minecraft:health_boost",
                                "minecraft:absorption",
                                "minecraft:saturation",
                                "minecraft:luck"
                        ),
                        obj -> obj instanceof String);
        ARCANE_EYE_EFFECT_DURATION = BUILDER
                .comment("（巫师之眼）获得效果的持续时间（tick）。默认：200（10秒）")
                .defineInRange("effect_duration", 200, 1, Integer.MAX_VALUE);
        ARCANE_EYE_TRIGGER_CHANCE = BUILDER
                .comment("（巫师之眼）受伤时触发效果的概率。默认：1.0（100%）")
                .defineInRange("trigger_chance", 1.0, 0.0, 1.0);
        ARCANE_EYE_IMMUNITY_EFFECTS = BUILDER
                .comment("免疫的负面效果列表。格式：效果注册名（例如 minecraft:poison）。默认：中毒、凋零、缓慢、虚弱、挖掘疲劳、黑暗、反胃、失明、饥饿、漂浮、不祥之兆")
                .defineList("immunity_effects",
                        List.of(
                                "minecraft:poison",
                                "minecraft:wither",
                                "minecraft:slowness",
                                "minecraft:weakness",
                                "minecraft:mining_fatigue",
                                "minecraft:darkness",
                                "minecraft:nausea",
                                "minecraft:blindness",
                                "minecraft:hunger",
                                "minecraft:levitation",
                                "minecraft:bad_omen"
                        ),
                        obj -> obj instanceof String);
        BUILDER.pop();

        BUILDER.push("ancient_eye");
        ANCIENT_EYE_ATTACK_DAMAGE_BONUS = BUILDER
                .comment("（失落之眼）近战伤害加成值（直接加算）。默认：2.0")
                .defineInRange("attack_damage_bonus", 2.0, 0.0, Double.MAX_VALUE);
        ANCIENT_EYE_REPAIR_INTERVAL = BUILDER
                .comment("（失落之眼）耐久修复间隔（tick）。默认：20（每秒一次）")
                .defineInRange("repair_interval", 20, 1, Integer.MAX_VALUE);
        ANCIENT_EYE_REPAIR_PERCENT = BUILDER
                .comment("（失落之眼）每次修复的比例（基于物品最大耐久）。默认：0.01（1%）")
                .defineInRange("repair_percent", 0.01, 0.0, 1.0);
        ANCIENT_EYE_MAX_REPAIR_ITEMS = BUILDER
                .comment("（失落之眼）每次最多修复的物品数量。默认：1")
                .defineInRange("max_repair_items", 1, 1, Integer.MAX_VALUE);
        ANCIENT_EYE_MAGICAL_DAMAGE_MULTIPLIER = BUILDER
                .comment("（魔力之眼）对灾厄村民（及额外生物）的伤害倍率。默认：2.0（+100% 伤害）")
                .defineInRange("magical_damage_multiplier", 2.0, 0.0, Double.MAX_VALUE);
        ANCIENT_EYE_MAGICAL_DAMAGE_REDUCTION = BUILDER
                .comment("（魔力之眼）受到灾厄村民（及额外生物）攻击时的伤害减免比例（即实际承受伤害的比例）。默认：0.5（减免50%）")
                .defineInRange("magical_damage_reduction", 0.5, 0.0, 1.0);
        ANCIENT_EYE_MAGICAL_TOTEM_DROP_CHANCE = BUILDER
                .comment("（魔力之眼）击杀灾厄村民（及额外生物）时掉落不死图腾的概率。默认：0.3（30%）")
                .defineInRange("magical_totem_drop_chance", 0.3, 0.0, 1.0);
        ANCIENT_EYE_MAGICAL_EXTRA_ENTITIES = BUILDER
                .comment("（魔力之眼）额外享受上述效果的生物列表。格式：实体注册名（例如 minecraft:pillager）。默认：空列表")
                .defineList("magical_extra_entities", List.of(), obj -> obj instanceof String);
        ANCIENT_EYE_HEAL_INTERVAL = BUILDER
                .comment("（远古之眼）回复间隔（tick）。默认：10（每秒2次）")
                .defineInRange("heal_interval", 10, 1, Integer.MAX_VALUE);
        ANCIENT_EYE_HEAL_PERCENT = BUILDER
                .comment("（远古之眼）每次回复最大生命值的比例。默认：0.01（1%）")
                .defineInRange("heal_percent", 0.01, 0.0, 1.0);
        ANCIENT_EYE_HEAL_FLAT = BUILDER
                .comment("（远古之眼）每次回复的固定额外生命值。默认：1.0")
                .defineInRange("heal_flat", 1.0, 0.0, Double.MAX_VALUE);
        ANCIENT_EYE_DAMAGE_THRESHOLD = BUILDER
                .comment("攻击力修正阈值。当玩家攻击力大于此值时，应用上方加成；小于等于时，应用下方固定值。默认：10.0")
                .defineInRange("damage_threshold", 10.0, 0.0, Double.MAX_VALUE);
        ANCIENT_EYE_DAMAGE_ABOVE_BONUS = BUILDER
                .comment("攻击力高于阈值时的加成数值。默认：10.0")
                .defineInRange("damage_above_bonus", 10.0, 0.0, Double.MAX_VALUE);
        ANCIENT_EYE_DAMAGE_ABOVE_IS_PERCENT = BUILDER
                .comment("高于阈值时的加成是否为百分比（true=百分比，false=固定值）。默认：false")
                .define("damage_above_is_percent", false);
        ANCIENT_EYE_DAMAGE_BELOW_FIXED = BUILDER
                .comment("攻击力低于或等于阈值时的固定数值。默认：10.0")
                .defineInRange("damage_below_fixed", 10.0, 0.0, Double.MAX_VALUE);
        ANCIENT_EYE_DAMAGE_BELOW_IS_PERCENT = BUILDER
                .comment("低于阈值时的数值是否为百分比（true=百分比，false=固定值）。默认：false")
                .define("damage_below_is_percent", false);
        BUILDER.pop();
    }

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    public static int blackEyeBrightnessThreshold;
    public static float blackEyeDamageReductionPerLevel;
    public static float blackEyeDamageBonusPerLevel;

    public static int coldEyeSlownessDuration;
    public static int coldEyeSlownessAmplifier;
    public static int coldEyeWeaknessDuration;
    public static int coldEyeWeaknessAmplifier;
    public static boolean coldEyeImmuneToFreezing;

    public static float corruptedEyeSelfDamageRatio;
    public static float corruptedEyeTargetDamageRatio;

    public static float crypticEyeDamagePerLevel;

    public static List<CursedEffectData> cursedEyeEffects;

    public record CursedEffectData(String effectId, int duration, int amplifier) {}

    public static float evilEyeDamageReduction;

    public static List<Attribute> exoticEyeAffectedAttributes;
    public static float exoticEyeBonusPercent;

    public static int guardianEyeEffectRadius;
    public static int guardianEyeDamageInterval;
    public static int guardianEyeDigSlowdownAmplifier;
    public static int guardianEyeMovementSlowdownAmplifier;
    public static float guardianEyeDamagePercent;
    public static boolean guardianEyeWaterBreathingEnabled;
    public static boolean guardianEyeRemoveDigSlowdownEnabled;

    public static double lostEyeAttackDamageBonus;
    public static int lostEyeRepairInterval;
    public static float lostEyeRepairPercent;
    public static int lostEyeMaxRepairItems;

    public static float magicalEyeDamageMultiplier;
    public static float magicalEyeDamageReduction;
    public static float magicalEyeTotemDropChance;
    public static List<EntityType<?>> magicalEyeExtraEntities;

    public static boolean netherEyeImmuneToFire;
    public static float netherEyeDamageMultiplierOverworld;
    public static float netherEyeDamageMultiplierNether;

    public static int oldEyeHealInterval;
    public static float oldEyeHealPercent;
    public static float oldEyeHealFlat;

    public static Map<EntityType<?>, ItemStack> rogueEyeEntityDropMap = new HashMap<>();
    public static float rogueEyeDropChance;
    public static float rogueEyeWardenDropChance;
    public static List<ItemStack> rogueEyeWardenDrops = new ArrayList<>();

    public static int undeadEyeCooldownSeconds;
    public static int undeadEyeInvulnerableTicks;

    public static List<MobEffect> witchEyeBeneficialEffects = new ArrayList<>();
    public static int witchEyeEffectDuration;
    public static float witchEyeTriggerChance;

    public static List<EntityType<?>> witherEyeUndeadEntities = new ArrayList<>();
    public static int witherEyeRetaliationRadius;

    public static List<Attribute> environmentEyeAffectedAttributes = new ArrayList<>();
    public static float environmentEyeBonusPercent;
    public static boolean environmentEyeImmuneToFire;
    public static float environmentEyeDamageMultiplierOverworld;
    public static float environmentEyeDamageMultiplierNether;
    public static int environmentEyeSlownessDuration;
    public static int environmentEyeSlownessAmplifier;
    public static int environmentEyeWeaknessDuration;
    public static int environmentEyeWeaknessAmplifier;
    public static boolean environmentEyeImmuneToFreezing;
    public static float environmentEyeArmorPenetration;

    public static int enhanceEyeBrightnessThreshold;
    public static float enhanceEyeDamageReductionPerLevel;
    public static float enhanceEyeDamageBonusPerLevel;
    public static float enhanceEyeSelfDamageRatio;
    public static float enhanceEyeTargetDamageRatio;
    public static Map<EntityType<?>, ItemStack> enhanceEyeEntityDropMap = new HashMap<>();
    public static float enhanceEyeDropChance;
    public static float enhanceEyeWardenDropChance;
    public static List<ItemStack> enhanceEyeWardenDrops = new ArrayList<>();
    public static float enhanceEyeMaxHealthBonus;

    public static boolean ironSpellsManaBonusEnabled;
    public static int ironSpellsManaBonusAmount;

    public static List<CursedEffectData> weirdEyeCursedEffects;
    public static int weirdEyeEffectRadius;
    public static int weirdEyeDamageInterval;
    public static int weirdEyeDigSlowdownAmplifier;
    public static int weirdEyeMovementSlowdownAmplifier;
    public static float weirdEyeDamagePercent;
    public static boolean weirdEyeWaterBreathingEnabled;
    public static boolean weirdEyeRemoveDigSlowdownEnabled;
    public static int weirdEyeCooldownSeconds;
    public static int weirdEyeInvulnerableTicks;
    public static float weirdEyeDamageCapPercent;
    public static float weirdEyeDamageCapFlat;
    public static boolean weirdEyeDamageCapEnabled;

    public static float arcaneEyeDamagePerLevel;
    public static float arcaneEyeDamageReduction;
    public static List<MobEffect> arcaneEyeBeneficialEffects;
    public static int arcaneEyeEffectDuration;
    public static float arcaneEyeTriggerChance;
    public static List<MobEffect> arcaneEyeImmunityEffects;

    public static double ancientEyeAttackDamageBonus;
    public static int ancientEyeRepairInterval;
    public static float ancientEyeRepairPercent;
    public static int ancientEyeMaxRepairItems;
    public static float ancientEyeMagicalDamageMultiplier;
    public static float ancientEyeMagicalDamageReduction;
    public static float ancientEyeMagicalTotemDropChance;
    public static List<EntityType<?>> ancientEyeMagicalExtraEntities;
    public static int ancientEyeHealInterval;
    public static float ancientEyeHealPercent;
    public static float ancientEyeHealFlat;
    public static float ancientEyeDamageThreshold;
    public static float ancientEyeDamageAboveBonus;
    public static boolean ancientEyeDamageAboveIsPercent;
    public static float ancientEyeDamageBelowFixed;
    public static boolean ancientEyeDamageBelowIsPercent;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        blackEyeBrightnessThreshold = BLACK_EYE_BRIGHTNESS_THRESHOLD.get();
        blackEyeDamageReductionPerLevel = BLACK_EYE_DAMAGE_REDUCTION_PER_LEVEL.get().floatValue();
        blackEyeDamageBonusPerLevel = BLACK_EYE_DAMAGE_BONUS_PER_LEVEL.get().floatValue();

        coldEyeSlownessDuration = COLD_EYE_SLOWNESS_DURATION.get();
        coldEyeSlownessAmplifier = COLD_EYE_SLOWNESS_AMPLIFIER.get();
        coldEyeWeaknessDuration = COLD_EYE_WEAKNESS_DURATION.get();
        coldEyeWeaknessAmplifier = COLD_EYE_WEAKNESS_AMPLIFIER.get();
        coldEyeImmuneToFreezing = COLD_EYE_IMMUNE_TO_FREEZING.get();

        corruptedEyeSelfDamageRatio = CORRUPTED_EYE_SELF_DAMAGE_RATIO.get().floatValue();
        corruptedEyeTargetDamageRatio = CORRUPTED_EYE_TARGET_DAMAGE_RATIO.get().floatValue();

        crypticEyeDamagePerLevel = CRYPTIC_EYE_DAMAGE_PER_LEVEL.get().floatValue();

        cursedEyeEffects = CURSED_EYE_EFFECTS.get().stream()
                .map(Config::parseCursedEffect)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        evilEyeDamageReduction = EVIL_EYE_DAMAGE_REDUCTION.get().floatValue();

        exoticEyeAffectedAttributes = EXOTIC_EYE_AFFECTED_ATTRIBUTES.get().stream()
                .map(id -> BuiltInRegistries.ATTRIBUTE.get(ResourceLocation.tryParse(id)))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        exoticEyeBonusPercent = EXOTIC_EYE_BONUS_PERCENT.get().floatValue();

        guardianEyeEffectRadius = GUARDIAN_EYE_EFFECT_RADIUS.get();
        guardianEyeDamageInterval = GUARDIAN_EYE_DAMAGE_INTERVAL.get();
        guardianEyeDigSlowdownAmplifier = GUARDIAN_EYE_DIG_SLOWDOWN_AMPLIFIER.get();
        guardianEyeMovementSlowdownAmplifier = GUARDIAN_EYE_MOVEMENT_SLOWDOWN_AMPLIFIER.get();
        guardianEyeDamagePercent = GUARDIAN_EYE_DAMAGE_PERCENT.get().floatValue();
        guardianEyeWaterBreathingEnabled = GUARDIAN_EYE_WATER_BREATHING_ENABLED.get();
        guardianEyeRemoveDigSlowdownEnabled = GUARDIAN_EYE_REMOVE_DIG_SLOWDOWN_ENABLED.get();

        lostEyeAttackDamageBonus = LOST_EYE_ATTACK_DAMAGE_BONUS.get();
        lostEyeRepairInterval = LOST_EYE_REPAIR_INTERVAL.get();
        lostEyeRepairPercent = LOST_EYE_REPAIR_PERCENT.get().floatValue();
        lostEyeMaxRepairItems = LOST_EYE_MAX_REPAIR_ITEMS.get();

        magicalEyeDamageMultiplier = MAGICAL_EYE_DAMAGE_MULTIPLIER.get().floatValue();
        magicalEyeDamageReduction = MAGICAL_EYE_DAMAGE_REDUCTION.get().floatValue();
        magicalEyeTotemDropChance = MAGICAL_EYE_TOTEM_DROP_CHANCE.get().floatValue();
        magicalEyeExtraEntities = MAGICAL_EYE_EXTRA_ENTITIES.get().stream()
                .map(id -> BuiltInRegistries.ENTITY_TYPE.get(ResourceLocation.tryParse(id)))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        netherEyeImmuneToFire = NETHER_EYE_IMMUNE_TO_FIRE.get();
        netherEyeDamageMultiplierOverworld = NETHER_EYE_DAMAGE_MULTIPLIER_OVERWORLD.get().floatValue();
        netherEyeDamageMultiplierNether = NETHER_EYE_DAMAGE_MULTIPLIER_NETHER.get().floatValue();

        oldEyeHealInterval = OLD_EYE_HEAL_INTERVAL.get();
        oldEyeHealPercent = OLD_EYE_HEAL_PERCENT.get().floatValue();
        oldEyeHealFlat = OLD_EYE_HEAL_FLAT.get().floatValue();

        rogueEyeEntityDropMap.clear();
        for (String entry : ROGUE_EYE_ENTITY_DROPS.get()) {
            String[] parts = entry.split(",");
            if (parts.length != 3) continue;
            EntityType<?> entityType = BuiltInRegistries.ENTITY_TYPE.get(ResourceLocation.tryParse(parts[0].trim()));
            Item item = BuiltInRegistries.ITEM.get(ResourceLocation.tryParse(parts[1].trim()));
            if (entityType == null || item == null) continue;
            try {
                int count = Integer.parseInt(parts[2].trim());
                rogueEyeEntityDropMap.put(entityType, new ItemStack(item, count));
            } catch (NumberFormatException ignored) {}
        }
        rogueEyeDropChance = ROGUE_EYE_DROP_CHANCE.get().floatValue();
        rogueEyeWardenDropChance = ROGUE_EYE_WARDEN_DROP_CHANCE.get().floatValue();

        rogueEyeWardenDrops.clear();
        int totalWeight = 0;
        Map<ItemStack, Integer> weightedDrops = new HashMap<>();
        for (String entry : ROGUE_EYE_WARDEN_DROPS.get()) {
            String[] parts = entry.split(",");
            if (parts.length != 3) continue;
            Item item = BuiltInRegistries.ITEM.get(ResourceLocation.tryParse(parts[0].trim()));
            if (item == null) continue;
            try {
                int count = Integer.parseInt(parts[1].trim());
                int weight = Integer.parseInt(parts[2].trim());
                weightedDrops.put(new ItemStack(item, count), weight);
                totalWeight += weight;
            } catch (NumberFormatException ignored) {}
        }
        for (Map.Entry<ItemStack, Integer> entry : weightedDrops.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                rogueEyeWardenDrops.add(entry.getKey().copy());
            }
        }

        undeadEyeCooldownSeconds = UNDEAD_EYE_COOLDOWN_SECONDS.get();
        undeadEyeInvulnerableTicks = UNDEAD_EYE_INVULNERABLE_TICKS.get();

        witchEyeBeneficialEffects = WITCH_EYE_BENEFICIAL_EFFECTS.get().stream()
                .map(id -> BuiltInRegistries.MOB_EFFECT.get(ResourceLocation.tryParse(id)))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        witchEyeEffectDuration = WITCH_EYE_EFFECT_DURATION.get();
        witchEyeTriggerChance = WITCH_EYE_TRIGGER_CHANCE.get().floatValue();

        witherEyeUndeadEntities = WITHER_EYE_UNDEAD_ENTITIES.get().stream()
                .map(id -> BuiltInRegistries.ENTITY_TYPE.get(ResourceLocation.tryParse(id)))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        witherEyeRetaliationRadius = WITHER_EYE_RETALIATION_RADIUS.get();


        environmentEyeAffectedAttributes = ENVIRONMENT_EYE_AFFECTED_ATTRIBUTES.get().stream()
                .map(id -> BuiltInRegistries.ATTRIBUTE.get(ResourceLocation.tryParse(id)))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        environmentEyeBonusPercent = ENVIRONMENT_EYE_BONUS_PERCENT.get().floatValue();
        environmentEyeImmuneToFire = ENVIRONMENT_EYE_IMMUNE_TO_FIRE.get();
        environmentEyeDamageMultiplierOverworld = ENVIRONMENT_EYE_DAMAGE_MULTIPLIER_OVERWORLD.get().floatValue();
        environmentEyeDamageMultiplierNether = ENVIRONMENT_EYE_DAMAGE_MULTIPLIER_NETHER.get().floatValue();
        environmentEyeSlownessDuration = ENVIRONMENT_EYE_SLOWNESS_DURATION.get();
        environmentEyeSlownessAmplifier = ENVIRONMENT_EYE_SLOWNESS_AMPLIFIER.get();
        environmentEyeWeaknessDuration = ENVIRONMENT_EYE_WEAKNESS_DURATION.get();
        environmentEyeWeaknessAmplifier = ENVIRONMENT_EYE_WEAKNESS_AMPLIFIER.get();
        environmentEyeImmuneToFreezing = ENVIRONMENT_EYE_IMMUNE_TO_FREEZING.get();
        environmentEyeArmorPenetration = ENVIRONMENT_EYE_ARMOR_PENETRATION.get().floatValue();

        enhanceEyeBrightnessThreshold = ENHANCE_EYE_BRIGHTNESS_THRESHOLD.get();
        enhanceEyeDamageReductionPerLevel = ENHANCE_EYE_DAMAGE_REDUCTION_PER_LEVEL.get().floatValue();
        enhanceEyeDamageBonusPerLevel = ENHANCE_EYE_DAMAGE_BONUS_PER_LEVEL.get().floatValue();
        enhanceEyeSelfDamageRatio = ENHANCE_EYE_SELF_DAMAGE_RATIO.get().floatValue();
        enhanceEyeTargetDamageRatio = ENHANCE_EYE_TARGET_DAMAGE_RATIO.get().floatValue();

        enhanceEyeEntityDropMap.clear();
        for (String entry : ENHANCE_EYE_ENTITY_DROPS.get()) {
            String[] parts = entry.split(",");
            if (parts.length != 3) continue;
            EntityType<?> entityType = BuiltInRegistries.ENTITY_TYPE.get(ResourceLocation.tryParse(parts[0].trim()));
            Item item = BuiltInRegistries.ITEM.get(ResourceLocation.tryParse(parts[1].trim()));
            if (entityType == null || item == null) continue;
            try {
                int count = Integer.parseInt(parts[2].trim());
                enhanceEyeEntityDropMap.put(entityType, new ItemStack(item, count));
            } catch (NumberFormatException ignored) {}
        }
        enhanceEyeDropChance = ENHANCE_EYE_DROP_CHANCE.get().floatValue();
        enhanceEyeWardenDropChance = ENHANCE_EYE_WARDEN_DROP_CHANCE.get().floatValue();

        enhanceEyeWardenDrops.clear();
        int enhanceTotalWeight = 0;
        Map<ItemStack, Integer> enhanceWeightedDrops = new HashMap<>();
        for (String entry : ENHANCE_EYE_WARDEN_DROPS.get()) {
            String[] parts = entry.split(",");
            if (parts.length != 3) continue;
            Item item = BuiltInRegistries.ITEM.get(ResourceLocation.tryParse(parts[0].trim()));
            if (item == null) continue;
            try {
                int count = Integer.parseInt(parts[1].trim());
                int weight = Integer.parseInt(parts[2].trim());
                enhanceWeightedDrops.put(new ItemStack(item, count), weight);
                enhanceTotalWeight += weight;
            } catch (NumberFormatException ignored) {}
        }
        for (Map.Entry<ItemStack, Integer> entry : enhanceWeightedDrops.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                enhanceEyeWardenDrops.add(entry.getKey().copy());
            }
        }

        enhanceEyeMaxHealthBonus = ENHANCE_EYE_MAX_HEALTH_BONUS.get().floatValue();


        weirdEyeCursedEffects = WEIRD_EYE_CURSED_EFFECTS.get().stream()
                .map(Config::parseCursedEffect)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        weirdEyeEffectRadius = WEIRD_EYE_EFFECT_RADIUS.get();
        weirdEyeDamageInterval = WEIRD_EYE_DAMAGE_INTERVAL.get();
        weirdEyeDigSlowdownAmplifier = WEIRD_EYE_DIG_SLOWDOWN_AMPLIFIER.get();
        weirdEyeMovementSlowdownAmplifier = WEIRD_EYE_MOVEMENT_SLOWDOWN_AMPLIFIER.get();
        weirdEyeDamagePercent = WEIRD_EYE_DAMAGE_PERCENT.get().floatValue();
        weirdEyeWaterBreathingEnabled = WEIRD_EYE_WATER_BREATHING_ENABLED.get();
        weirdEyeRemoveDigSlowdownEnabled = WEIRD_EYE_REMOVE_DIG_SLOWDOWN_ENABLED.get();
        weirdEyeCooldownSeconds = WEIRD_EYE_COOLDOWN_SECONDS.get();
        weirdEyeInvulnerableTicks = WEIRD_EYE_INVULNERABLE_TICKS.get();
        weirdEyeDamageCapPercent = WEIRD_EYE_DAMAGE_CAP_PERCENT.get().floatValue();
        weirdEyeDamageCapFlat = WEIRD_EYE_DAMAGE_CAP_FLAT.get().floatValue();
        weirdEyeDamageCapEnabled = WEIRD_EYE_DAMAGE_CAP_ENABLED.get();

        arcaneEyeDamagePerLevel = ARCANE_EYE_DAMAGE_PER_LEVEL.get().floatValue();
        arcaneEyeDamageReduction = ARCANE_EYE_DAMAGE_REDUCTION.get().floatValue();
        arcaneEyeBeneficialEffects = ARCANE_EYE_BENEFICIAL_EFFECTS.get().stream()
                .map(id -> BuiltInRegistries.MOB_EFFECT.get(ResourceLocation.tryParse(id)))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        arcaneEyeEffectDuration = ARCANE_EYE_EFFECT_DURATION.get();
        arcaneEyeTriggerChance = ARCANE_EYE_TRIGGER_CHANCE.get().floatValue();
        arcaneEyeImmunityEffects = ARCANE_EYE_IMMUNITY_EFFECTS.get().stream()
                .map(id -> BuiltInRegistries.MOB_EFFECT.get(ResourceLocation.tryParse(id)))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        ancientEyeAttackDamageBonus = ANCIENT_EYE_ATTACK_DAMAGE_BONUS.get();
        ancientEyeRepairInterval = ANCIENT_EYE_REPAIR_INTERVAL.get();
        ancientEyeRepairPercent = ANCIENT_EYE_REPAIR_PERCENT.get().floatValue();
        ancientEyeMaxRepairItems = ANCIENT_EYE_MAX_REPAIR_ITEMS.get();
        ancientEyeMagicalDamageMultiplier = ANCIENT_EYE_MAGICAL_DAMAGE_MULTIPLIER.get().floatValue();
        ancientEyeMagicalDamageReduction = ANCIENT_EYE_MAGICAL_DAMAGE_REDUCTION.get().floatValue();
        ancientEyeMagicalTotemDropChance = ANCIENT_EYE_MAGICAL_TOTEM_DROP_CHANCE.get().floatValue();
        ancientEyeMagicalExtraEntities = ANCIENT_EYE_MAGICAL_EXTRA_ENTITIES.get().stream()
                .map(id -> BuiltInRegistries.ENTITY_TYPE.get(ResourceLocation.tryParse(id)))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        ancientEyeHealInterval = ANCIENT_EYE_HEAL_INTERVAL.get();
        ancientEyeHealPercent = ANCIENT_EYE_HEAL_PERCENT.get().floatValue();
        ancientEyeHealFlat = ANCIENT_EYE_HEAL_FLAT.get().floatValue();
        ancientEyeDamageThreshold = ANCIENT_EYE_DAMAGE_THRESHOLD.get().floatValue();
        ancientEyeDamageAboveBonus = ANCIENT_EYE_DAMAGE_ABOVE_BONUS.get().floatValue();
        ancientEyeDamageAboveIsPercent = ANCIENT_EYE_DAMAGE_ABOVE_IS_PERCENT.get();
        ancientEyeDamageBelowFixed = ANCIENT_EYE_DAMAGE_BELOW_FIXED.get().floatValue();
        ancientEyeDamageBelowIsPercent = ANCIENT_EYE_DAMAGE_BELOW_IS_PERCENT.get();

    }

    private static CursedEffectData parseCursedEffect(String entry) {
        String[] parts = entry.split(",");
        if (parts.length != 3) return null;
        try {
            String id = parts[0].trim();
            int duration = Integer.parseInt(parts[1].trim());
            int amplifier = Integer.parseInt(parts[2].trim());
            return new CursedEffectData(id, duration, amplifier);
        } catch (NumberFormatException e) {
            return null;
        }
    }


}