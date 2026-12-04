package net.dino.moremcv_m.block.entity;

import io.github.lieonlion.mcv.block.MoreChestBlock;
import net.dino.moremcv_m.block.MoreMoreTrappedChestBlock;
import net.dino.moremcv_m.init.MMCVBlockInit;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class MoreMoreTrappedChestBlockEntity extends ChestBlockEntity {
    public MoreMoreTrappedChestBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(MMCVBlockInit.MORE_MORE_TRAPPED_CHEST_BLOCK_ENTITY, blockPos, blockState);
    }

    @Override
    protected Text getContainerName() {
        if (this.getCachedState().getBlock() instanceof MoreMoreTrappedChestBlock customBlock) {
            return Text.translatable("container.moremcv_m." + customBlock.chestType + "_chest");
        }
        return Text.translatable("container.lolmcv.oak_chest");
        //That way, if it cannot find a specific chest tied to the planks type, it will fall back to an oak chest.
    }
    public MoreChestBlock getBlock() {
        return (MoreChestBlock)this.getCachedState().getBlock();
        //lets other classes grab the block without having to manually recreate it every time
    }
}