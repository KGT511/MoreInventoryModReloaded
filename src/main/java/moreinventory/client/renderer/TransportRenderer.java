package moreinventory.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import moreinventory.block.TransportBlock;
import moreinventory.blockentity.BaseTransportBlockEntity;
import moreinventory.blockentity.ImporterBlockEntity;
import moreinventory.client.model.ModelLayers;
import moreinventory.core.MoreInventoryMOD;
import moreinventory.util.MIMUtils;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.joml.Quaternionf;

public class TransportRenderer implements BlockEntityRenderer<BaseTransportBlockEntity, TransportRenderer.RenderState> {
    private static Identifier IMPORTER_LIGHT_TEXTURE = Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "textures/block/importer.png");
    private static Identifier IMPORTER_DARK_TEXTURE = Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "textures/block/importer_black.png");
    private static Identifier EXPORTER_LIGHT_TEXTURE = Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "textures/block/exporter.png");
    private static Identifier EXPORTER_DARK_TEXTURE = Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "textures/block/exporter_black.png");

    private final ModelPart in1;
    private final ModelPart in2;
    private final ModelPart center;
    private final ModelPart out;
    private static final String in1Str = "in1";
    private static final String in2Str = "in2";
    private static final String centerStr = "center";
    private static final String outStr = "out";

    public TransportRenderer(Context context) {
        ModelPart modelpart = context.bakeLayer(ModelLayers.TRANSPORTER);
        this.in1 = modelpart.getChild(in1Str);
        this.in2 = modelpart.getChild(in2Str);
        this.center = modelpart.getChild(centerStr);
        this.out = modelpart.getChild(outStr);
    }

    public static LayerDefinition createBodyLayer() {
        var meshDefinition = new MeshDefinition();
        var partDefinition = meshDefinition.getRoot();
        partDefinition.addOrReplaceChild(in1Str, CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -5.0F, -3.0F, 6.0F, 1.0F, 6.F), PartPose.offset(8.0F, 8.0F, 8.0F));
        partDefinition.addOrReplaceChild(in2Str, CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 1.0F, 4.F), PartPose.offset(8.0F, 8.0F, 8.0F));
        partDefinition.addOrReplaceChild(centerStr, CubeListBuilder.create().texOffs(0, 0).addBox(7.0F, 7.0F, 7.0F, 2.0F, 2.0F, 2.0F), PartPose.ZERO);
        partDefinition.addOrReplaceChild(outStr, CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 1.0F, 4.F), PartPose.offset(8.0F, 8.0F, 8.0F));
        return LayerDefinition.create(meshDefinition, 64, 64);
    }

    private float degToRad(float deg) {
        return (float) (deg * Math.PI / 180.);
    }

    @Override
    public RenderState createRenderState() {
        return new RenderState();
    }

    @Override
    public void extractRenderState(BaseTransportBlockEntity blockEntity, RenderState state, float partialTicks,
                                   Vec3 cameraPos, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPos, crumblingOverlay);
        state.importer = blockEntity instanceof ImporterBlockEntity;
        state.inD = blockEntity.getBlockState().getValue(TransportBlock.FACING_IN);
        state.outD = blockEntity.getBlockState().getValue(TransportBlock.FACING_OUT);
        state.emitLevel = (int) (blockEntity.getLevel().getGameTime() % 40 / 10);
    }

    @Override
    public void submit(RenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        poseStack.pushPose();
        var lightTexture = state.importer ? IMPORTER_LIGHT_TEXTURE : EXPORTER_LIGHT_TEXTURE;
        var darkTexture = state.importer ? IMPORTER_DARK_TEXTURE : EXPORTER_DARK_TEXTURE;
        ModelPart[] models = {in1, in2, center, out};
        Direction[] sides = {state.inD, state.inD, null, state.outD.getOpposite()};
        submitPart(models[state.emitLevel], sides[state.emitLevel], poseStack, collector,
                RenderTypes.entitySolid(lightTexture), state.lightCoords);
        for (int i = 0; i < 3; ++i) {
            int index = MIMUtils.normalIndex(state.emitLevel + i + 1, 4);
            submitPart(models[index], sides[index], poseStack, collector,
                    RenderTypes.entitySolid(darkTexture), state.lightCoords);
        }
        poseStack.popPose();
    }

    public static class RenderState extends BlockEntityRenderState {
        boolean importer;
        Direction inD;
        Direction outD;
        int emitLevel;
    }

    private void submitPart(ModelPart model, @Nullable Direction side, PoseStack poseStack,
                            SubmitNodeCollector collector, RenderType renderType, int lightCoords) {
        poseStack.pushPose();
        if (side != null) {
            float xRot = switch (side) {
                case UP -> 180;
                case NORTH -> 90;
                case SOUTH -> 270;
                default -> 0;
            };
            float zRot = switch (side) {
                case WEST -> 270;
                case EAST -> 90;
                default -> 0;
            };
            poseStack.translate(model.x / 16.0F, model.y / 16.0F, model.z / 16.0F);
            poseStack.mulPose(new Quaternionf().rotationZYX(degToRad(zRot), 0.0F, degToRad(xRot)));
            poseStack.translate(-model.x / 16.0F, -model.y / 16.0F, -model.z / 16.0F);
        }
        collector.submitModelPart(model, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null);
        poseStack.popPose();
    }

}
