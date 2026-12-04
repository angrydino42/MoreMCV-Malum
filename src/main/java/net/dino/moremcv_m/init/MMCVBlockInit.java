package net.dino.moremcv_m.init;
import net.dino.moremcv_m.DinoMoreMCV;
import net.dino.moremcv_m.block.MoreMoreChestBlock;
import net.dino.moremcv_m.block.MoreMoreTrappedChestBlock;
import net.dino.moremcv_m.block.entity.MoreMoreChestBlockEntity;
import net.dino.moremcv_m.block.entity.MoreMoreTrappedChestBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

//class_2378.method_10230 = Registry.register
//class_7923.field_41175 = Registries.BLOCK
//class_7923.field_41181 = Registries.BLOCK_ENTITY_TYPE
//class_2591 = BlockEntityType
//class_2378.method_10226 = registry.Registry
//class_2592.method_20528 = BlockEntityType.Builder.create
//class_2248 = block.Block
//method_11034 = BlockEntityType$Builder
//class_3620 = MapColor

public class MMCVBlockInit {
    public static BlockEntityType<MoreMoreChestBlockEntity> MORE_MORE_CHEST_BLOCK_ENTITY;
    public static BlockEntityType<MoreMoreTrappedChestBlockEntity> MORE_MORE_TRAPPED_CHEST_BLOCK_ENTITY;
    public static final List<Block> more_more_chest = new ArrayList<>();
    public static final List<Block> more_more_trapped_chest = new ArrayList<>();

    public static  MoreMoreChestBlock SOULWOOD_CHEST;
    public static  MoreMoreChestBlock RUNEWOOD_CHEST;

    public static  MoreMoreTrappedChestBlock SOULWOOD_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock RUNEWOOD_TRAPPED_CHEST;
    public MMCVBlockInit() {

    }
    private static MoreMoreChestBlock registerBlock(MapColor color, String name) {
        MoreMoreChestBlock chest = new MoreMoreChestBlock(color, name);
        Identifier id = Identifier.of(DinoMoreMCV.MOD_ID, chest.chestType +"_chest");
        Registry.register(Registries.BLOCK, id, chest);
        more_more_chest.add(chest);
        return chest;
    }
    private static MoreMoreTrappedChestBlock registerTrappedBlock(MapColor color, String name) {
        MoreMoreTrappedChestBlock chest = new MoreMoreTrappedChestBlock(color, name);
        Identifier id = Identifier.of(DinoMoreMCV.MOD_ID, chest.chestType + "_trapped_chest");
        Registry.register(Registries.BLOCK, id, chest);
        more_more_trapped_chest.add(chest);
        return chest;

    }
    public static void registerBlocks() {
        SOULWOOD_CHEST = registerBlock(MapColor.DARK_DULL_PINK, "soulwood");
        RUNEWOOD_CHEST = registerBlock(MapColor.DARK_CRIMSON, "runewood");

        SOULWOOD_TRAPPED_CHEST = registerTrappedBlock(MapColor.DARK_DULL_PINK, "soulwood");
        RUNEWOOD_TRAPPED_CHEST = registerTrappedBlock(MapColor.DARK_CRIMSON, "runewood");
        //unlike more chest variants, I register the MapColor and String name at the same time.
        //in MCV, the MapColor and String names are registered separately. I am lazy though
        //and decided to do them at the same time. It also makes less code bloat in general

        MORE_MORE_CHEST_BLOCK_ENTITY = Registry.register(
                Registries.BLOCK_ENTITY_TYPE,
                Identifier.of(DinoMoreMCV.MOD_ID, "more_more_chest_entity"),
                BlockEntityType.Builder.create(
                        MoreMoreChestBlockEntity::new,
                        more_more_chest.toArray(new Block[0])
                ).build(null)
        );
        MORE_MORE_TRAPPED_CHEST_BLOCK_ENTITY = Registry.register(
                Registries.BLOCK_ENTITY_TYPE,
                Identifier.of(DinoMoreMCV.MOD_ID, "more_more_trapped_chest_entity"),
                BlockEntityType.Builder.create(
                        MoreMoreTrappedChestBlockEntity::new,
                        more_more_trapped_chest.toArray(new Block[0])
                ).build(null)
        );
    }
}
