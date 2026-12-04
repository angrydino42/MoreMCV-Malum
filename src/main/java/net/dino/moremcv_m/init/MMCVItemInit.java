package net.dino.moremcv_m.init;

import net.dino.moremcv_m.DinoMoreMCV;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class MMCVItemInit {
    public static  BlockItem SOULWOOD_CHEST_I;
    public static  BlockItem RUNEWOOD_CHEST_I;
    public static  BlockItem SOULWOOD_TRAPPED_CHEST_I;
    public static  BlockItem RUNEWOOD_TRAPPED_CHEST_I;
    public MMCVItemInit() {


    }
    private static BlockItem registerItem(String path, Block baseBlock) {
        BlockItem item = new BlockItem(baseBlock, new Item.Settings());
        return Registry.register(
                Registries.ITEM,
                new Identifier(DinoMoreMCV.MOD_ID, path),
                item
        );
    }
    public static void registerItems() {
        SOULWOOD_CHEST_I = registerItem("soulwood_chest", MMCVBlockInit.SOULWOOD_CHEST);
        RUNEWOOD_CHEST_I = registerItem("runewood_chest", MMCVBlockInit.RUNEWOOD_CHEST);

        SOULWOOD_TRAPPED_CHEST_I = registerItem("soulwood_trapped_chest", MMCVBlockInit.SOULWOOD_TRAPPED_CHEST);
        RUNEWOOD_TRAPPED_CHEST_I = registerItem("runewood_trapped_chest", MMCVBlockInit.RUNEWOOD_TRAPPED_CHEST);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(ItemGroup::addItemsToTabGroup);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(ItemGroup::addItemsToTabGroupTwo);
    }
}
