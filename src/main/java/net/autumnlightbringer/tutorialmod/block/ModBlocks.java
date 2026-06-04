package net.autumnlightbringer.tutorialmod.block;

import net.autumnlightbringer.tutorialmod.TutorialMod;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

import javax.tools.Tool;

public class ModBlocks {
    public static final Block SILVER_BLOCK = registerBlock("silver_block",
        new Block(AbstractBlock.Settings.create().strength(4f)
            .requiresTool().sounds(BlockSoundGroup.METAL))
    );

    public static final Block RAW_SILVER_BLOCK = registerBlock("raw_silver_block",
        new Block(AbstractBlock.Settings.create().strength(1f)
            .requiresTool().sounds(BlockSoundGroup.STONE)));

    public static final Block RAW_DEEPSLATE_SILVER_block = registerBlock("raw_deepslate_silver_block",
            new Block(AbstractBlock.Settings.create().strength(1.5f)
                    .requiresTool().sounds(BlockSoundGroup.DEEPSLATE)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(TutorialMod.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(TutorialMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        TutorialMod.LOGGER.info("Registering Mod Blocks for" + TutorialMod.MOD_ID);
    }
}
