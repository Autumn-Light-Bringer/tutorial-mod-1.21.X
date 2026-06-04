package net.autumnlightbringer.tutorialmod;

import net.autumnlightbringer.tutorialmod.block.ModBlocks;
import net.autumnlightbringer.tutorialmod.item.ModItemGroups;
import net.autumnlightbringer.tutorialmod.item.ModItems;
import net.autumnlightbringer.tutorialmod.world.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TutorialMod implements ModInitializer {
	public static final String MOD_ID = "tutorialmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModItemGroups.registerItemGroups();

		ModWorldGeneration.generateModWorldGen();
    }
}