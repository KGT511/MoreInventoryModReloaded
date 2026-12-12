package moreinventory.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.List;
import moreinventory.block.CatchallBlock;
import moreinventory.blockentity.CatchallBlockEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class CatchallRenderer implements BlockEntityRenderer<CatchallBlockEntity, CatchallRenderer.RenderState> {
    public final int width = 9;
    public final int height = CatchallBlockEntity.inventorySize / width;
    private final ItemModelResolver itemModelResolver;

    public CatchallRenderer(Context context) {
        itemModelResolver = context.itemModelResolver();
    }

    @Override
    public RenderState createRenderState() {
        return new RenderState();
    }

    @Override
    public void extractRenderState(CatchallBlockEntity blockEntity, RenderState state, float partialTicks,
                                   Vec3 cameraPos, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPos, crumblingOverlay);
        state.angle = blockEntity.getBlockState().getValue(CatchallBlock.FACING).toYRot();
        state.items = new ArrayList<>();
        int seed = blockEntity.getBlockPos().asLong() == 0 ? 0 : (int) blockEntity.getBlockPos().asLong();
        for (int i = 0; i < blockEntity.getItems().size(); i++) {
            var itemState = new ItemStackRenderState();
            itemModelResolver.updateForTopItem(itemState, blockEntity.getItems().get(i), ItemDisplayContext.FIXED,
                    blockEntity.getLevel(), null, seed + i);
            state.items.add(itemState);
        }
    }

    @Override
    public void submit(RenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        poseStack.pushPose();
        poseStack.translate(0.5D, 0.5D, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(-state.angle));
        poseStack.translate(-0.5D, -0.5D, -0.5D);
        final int slotWidth = 3;
        final double scale = 16.D;
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width / slotWidth; ++j) {
                for (int k = 0; k < slotWidth; ++k) {
                    int val = i * width + (width / slotWidth - j - 1) * slotWidth + k;
                    var itemState = state.items.get(val);
                    if (itemState.isEmpty()) continue;
                    poseStack.pushPose();
                    int x = (k + 1) * 3 + k * 2;
                    int y = (height - i) * 3;
                    int z = (j + 1) * 3 + j * 2;
                    poseStack.translate(x / scale, y / scale, z / scale);
                    poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
                    poseStack.mulPose(Axis.ZP.rotationDegrees(180.F));
                    poseStack.scale(0.25F, 0.25F, 0.25F);
                    itemState.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
                    poseStack.popPose();
                }
            }
        }
        poseStack.popPose();
    }

    public static class RenderState extends BlockEntityRenderState {
        float angle;
        List<ItemStackRenderState> items = List.of();
    }
}
