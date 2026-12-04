package net.dino.moremcv_m.block;

import io.github.lieonlion.mcv.block.MoreChestBlock;
import net.dino.moremcv_m.block.entity.MoreMoreTrappedChestBlockEntity;
import net.dino.moremcv_m.init.MMCVBlockInit;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

//class_3620 = MapColor
//class_2251.method_9630 = AbstractBlock.Settings.copy
//class_2246.field_10034 = Blocks.CHEST
//method_31710 = mapColor
//class_2498 = BlockSoundGroup
//method_9626 = sounds
//class_2586 = BlockEntity
//method_10123 = createBlockEntity
//class_2338 = BlockPos
//class_2680 = BlockState

public class MoreMoreTrappedChestBlock extends MoreChestBlock{
    public final String chestType;
    public MoreMoreTrappedChestBlock(MapColor color, String chestType) {
        super(Settings.copy(Blocks.CHEST).mapColor(color), () -> MMCVBlockInit.MORE_MORE_TRAPPED_CHEST_BLOCK_ENTITY, chestType);
        this.chestType = chestType;
        this.registerMaterialNameRetriever();
    }
    public MoreMoreTrappedChestBlock(MapColor color, BlockSoundGroup sound, String chestType) {
        super(Settings.copy(Blocks.CHEST).mapColor(color).sounds(sound), () -> MMCVBlockInit.MORE_MORE_TRAPPED_CHEST_BLOCK_ENTITY, chestType);
        this.chestType = chestType;
        this.registerMaterialNameRetriever();
    }
    @Override
    @Nullable
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { //what the fuck
        return new MoreMoreTrappedChestBlockEntity(pos, state);
    }
} //IDEs when there's a comma missing: 😭😭😭😭😭😭😭
