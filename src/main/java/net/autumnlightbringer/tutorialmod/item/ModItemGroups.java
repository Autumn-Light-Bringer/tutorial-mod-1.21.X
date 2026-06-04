package net.autumnlightbringer.tutorialmod.item;

import net.autumnlightbringer.tutorialmod.TutorialMod;
import net.autumnlightbringer.tutorialmod.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup HVV_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(TutorialMod.MOD_ID, "hvv_items"),
            FabricItemGroup.builder().icon(()-> new ItemStack(ModItems.DEMONIC_BOOK))
                    .displayName(Text.translatable("itemgroup.tutorialmod.hvv_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.DEMONIC_BOOK);
                        entries.add(ModItems.DIVINE_BOOK);
                        entries.add(ModItems.RAW_SILVER);
                        entries.add(ModItems.SILVER_INGOT);
                        entries.add(ModItems.SILVER_SWORD);
                        entries.add(ModItems.SILVER_PICKAXE);
                        entries.add(ModItems.SILVER_AXE);
                        entries.add(ModItems.SILVER_SHOVEL);
                        entries.add(ModItems.SILVER_HOE);

                        entries.add(ModItems.SILVER_HELMET);
                        entries.add(ModItems.SILVER_CHESTPLATE);
                        entries.add(ModItems.SILVER_LEGGINGS);
                        entries.add(ModItems.SILVER_BOOTS);
                    }).build());
    public static final ItemGroup HVV_BLOCKS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(TutorialMod.MOD_ID, "hvv_blocks"),
            FabricItemGroup.builder().icon(()-> new ItemStack(ModBlocks.SILVER_BLOCK))
                    .displayName(Text.translatable("itemgroup.tutorialmod.hvv_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.RAW_SILVER_BLOCK);
                        entries.add(ModBlocks.RAW_DEEPSLATE_SILVER_block);
                        entries.add(ModBlocks.SILVER_BLOCK);
                    }).build());

    public static void registerItemGroups() {
        TutorialMod.LOGGER.info("Register Item Groups for" + TutorialMod.MOD_ID);
    }
}
