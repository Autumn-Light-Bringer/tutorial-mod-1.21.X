package net.autumnlightbringer.tutorialmod.datagen;

import net.autumnlightbringer.tutorialmod.block.ModBlocks;
import net.autumnlightbringer.tutorialmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.RAW_SILVER_BLOCK);
        addDrop(ModBlocks.SILVER_BLOCK);
        addDrop(ModBlocks.RAW_DEEPSLATE_SILVER_block);

        addDrop(ModBlocks.RAW_SILVER_BLOCK, oreDrops(ModBlocks.RAW_SILVER_BLOCK, ModItems.RAW_SILVER));
    }
}
