package net.autumnlightbringer.tutorialmod.datagen;

import net.autumnlightbringer.tutorialmod.block.ModBlocks;
import net.autumnlightbringer.tutorialmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.item.ArmorItem;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SILVER_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAW_SILVER_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAW_DEEPSLATE_SILVER_block);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.RAW_SILVER, Models.GENERATED);
        itemModelGenerator.register(ModItems.SILVER_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.SILVER_SWORD, Models.GENERATED);
        itemModelGenerator.register(ModItems.SILVER_PICKAXE, Models.GENERATED);
        itemModelGenerator.register(ModItems.SILVER_AXE, Models.GENERATED);
        itemModelGenerator.register(ModItems.SILVER_SHOVEL, Models.GENERATED);
        itemModelGenerator.register(ModItems.SILVER_HOE, Models.GENERATED);


        itemModelGenerator.registerArmor((ArmorItem) ModItems.SILVER_HELMET);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.SILVER_CHESTPLATE);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.SILVER_LEGGINGS);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.SILVER_BOOTS);

    }
}
