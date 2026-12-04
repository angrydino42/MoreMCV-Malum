package net.dino.moremcv_m;

import net.dino.moremcv_m.init.MMCVBlockInit;
import net.dino.moremcv_m.init.MMCVItemInit;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//hihi. I am very new to mod development.
//so I'm writing down what some of these small
//code snippets mean in case someone wants to
//optimise or modify my code
//a lot of this code is ripped directly from "MoreChestVariants" and "MoreChestVariants Biomes o' Plenty"
public class DinoMoreMCV implements ModInitializer {
	public static final String MOD_ID = "moremcv_m";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public DinoMoreMCV(){}
	@Override
	public void onInitialize() {
		MMCVBlockInit.registerBlocks();
		MMCVItemInit.registerItems();
		LOGGER.info("They call me 007. 0 projects finished, 0 money earned, 7 new projects started.");
		//The block and item inits MMCVBlockInit and MMCVItemInit contain all the items added to the mod.
		//Minecraft registers blocks and their item versions separately, so you have to tell the game
		//"Hey, there is an item associated with this block. This is which block it is and
		// what the item's icon looks like."
		//I also copied More Chest Variants with my item and block register functions, so they're immediately registered
		//when the game initialises
	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
	//this just tells the game to register the mod id (moremcv_m) for the mod's additions. e.g. "moremcv_m:white_oak_chest"
}
//............................##
//...........................$##$
//..........................#%@@%#
//.........................#%@@@@%#
//........................#%@@@@@@%#
//.......................#%@@@$$@@@%#
//......................#%@@@$%%$@@@%#
//.....................#$@@@$%..%$@@@$#
//....................#$$$$$#....#$$$$$#
//...................*******......*******
//..................#$$$$$$$#....#$$$$$$$#
//.................#$@@@@@@@$%..%$@@@@@@@$#
//................#%@@@@@@@@$@%%$@@@@@@@@@%#
//...............#%@@@@@@%%#@@$$@@#%%@@@@@@%#
//..............#%@@@@@@%#..#%@@%#..#%@@@@@@%#
//.............#%@@@@@@%#....$##$....#%@@@@@@%#
//............#%@@@@@@%#......**......#%@@@@@@%#
//...........#$%%%%%%$#................#$%%%%%%$#