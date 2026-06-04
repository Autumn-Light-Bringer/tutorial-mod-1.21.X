package net.autumnlightbringer.tutorialmod.world;

import net.autumnlightbringer.tutorialmod.TutorialMod;
import net.autumnlightbringer.tutorialmod.block.ModBlocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureConfig;
import net.minecraft.world.gen.feature.OreFeatureConfig;

import java.util.List;

public class ModConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> RAW_SILVER_BLOCK_KEY = registerKey("raw_silver_block");
    public static final RegistryKey<ConfiguredFeature<?, ?>> RAW_DEEPSLATE_SILVER_BLOCK_KEY = registerKey("raw_deepslate_silver_block");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchRuleTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        List<OreFeatureConfig.Target> overworldRAW_Silver_block_ore =
                List.of(OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.RAW_SILVER_BLOCK.getDefaultState()),
                    OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.RAW_SILVER_BLOCK.getDefaultState()));

        register(context, RAW_SILVER_BLOCK_KEY, Feature.ORE, new OreFeatureConfig(overworldRAW_Silver_block_ore, 12));
        List<OreFeatureConfig.Target> overworldRAW_DSilver_block_ore =
                List.of(OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.RAW_DEEPSLATE_SILVER_block.getDefaultState()),
                        OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.RAW_DEEPSLATE_SILVER_block.getDefaultState()));

        register(context, RAW_DEEPSLATE_SILVER_BLOCK_KEY, Feature.ORE, new OreFeatureConfig(overworldRAW_DSilver_block_ore, 12));
    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(TutorialMod.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
