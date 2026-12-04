package net.dino.moremcv_m.client;

import net.dino.moremcv_m.client.renderer.MMChestRenderer;
import net.dino.moremcv_m.client.renderer.MMTrappedChestRenderer;
import net.dino.moremcv_m.init.MMCVBlockInit;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

public class DinoMMCVClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
      BlockEntityRendererFactories.register(
        MMCVBlockInit.MORE_MORE_CHEST_BLOCK_ENTITY, MMChestRenderer::new
       );
        BlockEntityRendererFactories.register(
                MMCVBlockInit.MORE_MORE_TRAPPED_CHEST_BLOCK_ENTITY, MMTrappedChestRenderer::new
        );
        //when the client initialises, it registers MORE_MORE_CHEST_BLOCK_ENTITY and
        // starts a new instance of the rendering class.
        // Generally I've been told to let the client itself handle rendering,
        // that way a whole server crash doesn't occur if one person can't correctly render something.
    }
}
