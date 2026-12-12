package moreinventory.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import moreinventory.block.StorageBoxBlock;
import moreinventory.blockentity.BaseStorageBoxBlockEntity;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class StorageBoxRenderer implements BlockEntityRenderer<BaseStorageBoxBlockEntity, StorageBoxRenderer.RenderState> {
    private final ItemModelResolver itemModelResolver;

    public StorageBoxRenderer(Context context) {
        itemModelResolver = context.itemModelResolver();
    }

    @Override
    public RenderState createRenderState() {
        return new RenderState();
    }

    @Override
    public void extractRenderState(BaseStorageBoxBlockEntity blockEntity, RenderState state, float partialTicks,
                                   Vec3 cameraPos, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPos, crumblingOverlay);
        var contents = blockEntity.getContents();
        state.angle = blockEntity.getBlockState().getValue(StorageBoxBlock.FACING).toYRot();
        state.item = new ItemStackRenderState();
        itemModelResolver.updateForTopItem(state.item, contents, ItemDisplayContext.FIXED, blockEntity.getLevel(), null,
                (int) blockEntity.getBlockPos().asLong());
        int amount = blockEntity.getAmount();
        int stackSize = amount / contents.getMaxStackSize();
        int surplus = amount % contents.getMaxStackSize();
        String text = "";
        if (0 < stackSize) text += "[" + stackSize + "]";
        if (0 < stackSize && 0 < surplus) text += "+";
        if (0 < surplus) text += surplus;
        state.text = text;
    }

    @Override
    public void submit(RenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        if (state.item.isEmpty()) return;
        poseStack.pushPose();
        poseStack.translate(0.5D, 0.5D, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(-state.angle));
        poseStack.translate(0.D, 1.D / 16.D * 2.D, 0.5D);
        poseStack.scale(0.75F, 0.75F, 0.75F);
        poseStack.mulPose(Axis.XP.rotationDegrees(180.F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(180.F));
        state.item.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        poseStack.popPose();

        poseStack.pushPose();
        poseStack.translate(0.5D, 0.5D, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(-state.angle + 180));
        poseStack.mulPose(Axis.ZP.rotationDegrees(180));
        poseStack.translate(-state.text.length() / 2.D * 2. * (5. + (state.text.length() % 2 == 0 ? 0.5 : 0)) / 7. / 16.,
                0.5 - 1.D / 16.D * 3.5D, -0.5001D);
        poseStack.scale(0.0175F, 0.0175F, 0.0175F);
        collector.submitText(poseStack, 0.F, 0.F, Component.literal(state.text).getVisualOrderText(), false,
                Font.DisplayMode.NORMAL, state.lightCoords, 0xFFF0F0F0, 0, 0);
        poseStack.popPose();
    }

    public static class RenderState extends BlockEntityRenderState {
        float angle;
        ItemStackRenderState item = new ItemStackRenderState();
        String text = "";
    }
}
