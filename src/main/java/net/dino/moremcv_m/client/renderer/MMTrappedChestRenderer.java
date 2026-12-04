package net.dino.moremcv_m.client.renderer;

import net.dino.moremcv_m.DinoMoreMCV;
import net.dino.moremcv_m.block.entity.MoreMoreTrappedChestBlockEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.block.entity.ChestBlockEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;

@Environment(EnvType.CLIENT)
public class MMTrappedChestRenderer extends ChestBlockEntityRenderer<MoreMoreTrappedChestBlockEntity> {
    private final ModelPart lid;
    private final ModelPart bottom;
    private final ModelPart lock;
    private final ModelPart doubleLeftLid;
    private final ModelPart doubleLeftBottom;
    private final ModelPart doubleLeftLock;
    private final ModelPart doubleRightLid;
    private final ModelPart doubleRightBottom;
    private final ModelPart doubleRightLock;
    //minecraft only really registers a single block. the outlined box when hovering over a block will tell you as much.
    //Double block flowers are an example. they're registered as a single block with another block connected to them, but
    //both parts are rendered individually. it's why you can spawn in the top half of
    //these tall flowers alone using commands.
    //because of this, chests have the same mechanic, except the whole chest doesn't break if you destroy one side.
    //they are, in the literal sense, two different blocks that act as one.
    //this means that the left and right sides of a double chest are also rendered individually.
    //so you have to register both the lid, bottom and lock of a single chest,
    //but also those same parts for each side of a double chest.

    public MMTrappedChestRenderer(BlockEntityRendererFactory.Context context) {
        super(context);
        ModelPart modelPart = context.getLayerModelPart(EntityModelLayers.CHEST);
        this.bottom = modelPart.getChild("bottom");
        this.lid =modelPart.getChild("lid");
        this.lock = modelPart.getChild("lock");
        ModelPart modelPart2 = context.getLayerModelPart(EntityModelLayers.DOUBLE_CHEST_LEFT);
        this.doubleLeftBottom = modelPart2.getChild("bottom");
        this.doubleLeftLid = modelPart2.getChild("lid");
        this.doubleLeftLock = modelPart2.getChild("lock");
        ModelPart modelPart3 = context.getLayerModelPart(EntityModelLayers.DOUBLE_CHEST_RIGHT);
        this.doubleRightBottom = modelPart3.getChild("bottom");
        this.doubleRightLid = modelPart3.getChild("lid");
        this.doubleRightLock = modelPart3.getChild("lock");
    }

    @Override
    public void render(MoreMoreTrappedChestBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        //tells the game, "this method is defined as the process between game ticks,
        //how the matrices are modified, the multiple layers needing to be rendered,
        //and how light and overlay affect the block entity's appearance."

        BlockState state = entity.getCachedState();
        //tells the game to use "state" to grab and store the block entity's chest type (single, double) and direction.

        ChestType chestType = state.contains(ChestBlock.CHEST_TYPE) ? state.get(ChestBlock.CHEST_TYPE) : ChestType.SINGLE;
        Direction direction = state.contains(ChestBlock.FACING) ? state.get(ChestBlock.FACING) : Direction.NORTH;
        matrices.push();
        try {
            float rotation = direction.asRotation();
            matrices.translate(0.5D, 0.5D, 0.5D);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-rotation));
            matrices.translate(-0.5D, -0.5D, -0.5D);
            ModelPart currentLid;
            ModelPart currentBottom;
            ModelPart currentLock;
            //translation stuff for Minecraft's math system
            //I hate math (c-ptsd) as much as I hate programming most of the time (c-ptsd)
            //that is: due to my father. so. I stole this. Cannot remember where.

            if (chestType == ChestType.LEFT) {
                currentLid = this.doubleLeftLid;
                currentBottom = this.doubleLeftBottom;
                currentLock = this.doubleLeftLock;
            } else if (chestType == ChestType.RIGHT) {
                currentLid = this.doubleRightLid;
                currentBottom = this.doubleRightBottom;
                currentLock = this.doubleRightLock;
            } else {
                currentLid = this.lid;
                currentBottom = this.bottom;
                currentLock = this.lock;
            }

            float lidProgress = entity.getAnimationProgress(tickDelta);
            lidProgress = 1.0F - lidProgress;
            lidProgress = 1.0F - lidProgress * lidProgress * lidProgress;
            currentLid.pitch = -(lidProgress * ((float) Math.PI / 2F));
            currentLock.pitch = currentLid.pitch;
            //I just use the standard Minecraft chest lid opening animation and assigned it to the
            //variables I used to define the lock and lid objects

            Identifier blockId = Registries.BLOCK.getId(entity.getBlock());
            String baseName = blockId.getPath();
            if (baseName.endsWith("_trapped_chest"))  {
                baseName = baseName.substring(0, baseName.length() - 14);
            }
            SpriteIdentifier textureId = getChestPath(baseName, chestType);
            //tells the game to grab the textures for each chest in the files.
            //the if condition here is because, otherwise, the game looks for
            //files with "_chest" in their file names.
            //and while I want the item strings to have "_chest" attached to the end of them,
            //I don't want the game to look for textures with those same names, because they don't exist.
            VertexConsumer vertexConsumer = textureId.getVertexConsumer(vertexConsumers, RenderLayer::getEntityCutout);
            currentBottom.render(matrices, vertexConsumer, light, overlay);
            currentLid.render(matrices, vertexConsumer, light, overlay);
            currentLock.render(matrices, vertexConsumer, light, overlay);
        } finally {
            matrices.pop();
        }
    }
    public static SpriteIdentifier getChestPath(String baseName, ChestType type) {
        String suffix = "";
        if (type == ChestType.LEFT) {
            suffix = "_left";
        } else if (type == ChestType.RIGHT) {
            suffix = "_right";
        }
        //just tells the game which texture to use for either single or double chest blocks.
        return new SpriteIdentifier(
                TexturedRenderLayers.CHEST_ATLAS_TEXTURE,
                DinoMoreMCV.id("entity/chest/" + baseName + suffix)
                //textures are in resources/assets/lolmcv/textures/entity/chest because I'm using the
                //more chests mod as a base, so I don't have to completely write new code for this
                //18/10/26 -> moved to my own files because of more chests biomes o plenty incompatibility
        );
    }
}


