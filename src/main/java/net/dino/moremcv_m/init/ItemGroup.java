package net.dino.moremcv_m.init;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;

public class ItemGroup {
    public static void addItemsToTabGroup(FabricItemGroupEntries entries) {
        entries.add(MMCVItemInit.RUNEWOOD_CHEST_I);
        entries.add(MMCVItemInit.SOULWOOD_CHEST_I);
    }
    public static void addItemsToTabGroupTwo(FabricItemGroupEntries entries) {
        entries.add(MMCVItemInit.RUNEWOOD_CHEST_I);
        entries.add(MMCVItemInit.SOULWOOD_CHEST_I);

        entries.add(MMCVItemInit.RUNEWOOD_TRAPPED_CHEST_I);
        entries.add(MMCVItemInit.SOULWOOD_TRAPPED_CHEST_I);
    }
}
