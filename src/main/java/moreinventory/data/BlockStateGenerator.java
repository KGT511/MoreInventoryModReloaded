package moreinventory.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.math.Quadrant;
import java.util.stream.Stream;
import moreinventory.block.Blocks;
import moreinventory.block.CatchallBlock;
import moreinventory.block.TransportBlock;
import moreinventory.core.MoreInventoryMOD;
import moreinventory.storagebox.StorageBox;
import moreinventory.storagebox.StorageBoxType;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.renderer.block.model.Variant;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class BlockStateGenerator extends ModelProvider {
    public BlockStateGenerator(PackOutput output) {
        super(output, MoreInventoryMOD.MOD_ID);
    }

    @Override
    public String getName() {
        return "MoreInventoryMOD blockstates and block models";
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {
        return Stream.empty();
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        registerCatchallBlock(blockModels);
        registerStorageBoxBlocks(blockModels);
        registerTransportBlocks(blockModels);
    }

    public static String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    private static Identifier model(String path) {
        return Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "block/" + path);
    }

    private static String texture(String path) {
        return MoreInventoryMOD.MOD_ID + ":block/" + path;
    }

    private static JsonObject baseModel(String parent, String... textures) {
        var root = new JsonObject();
        root.addProperty("parent", parent);
        var values = new JsonObject();
        for (int i = 0; i < textures.length; i += 2) {
            values.addProperty(textures[i], textures[i + 1]);
        }
        root.add("textures", values);
        return root;
    }

    private static JsonArray coords(int[] values) {
        var result = new JsonArray();
        for (int value : values) result.add(value);
        return result;
    }

    private static void addElement(JsonArray elements, int[][] fromTo, String faceTexture, boolean upsideDown) {
        var element = new JsonObject();
        element.add("from", coords(fromTo[0]));
        element.add("to", coords(fromTo[1]));
        var faces = new JsonObject();
        for (var direction : Direction.values()) {
            var face = new JsonObject();
            face.addProperty("texture", "#" + faceTexture);
            if (upsideDown) face.addProperty("rotation", 180);
            faces.add(direction.getSerializedName(), face);
        }
        element.add("faces", faces);
        elements.add(element);
    }

    private void registerCatchallBlock(BlockModelGenerators blockModels) {
        var block = Blocks.CATCHALL.get();
        var root = baseModel("minecraft:block/cube_all", "all", "minecraft:block/oak_planks");
        var elements = new JsonArray();
        int[][][] fromToArr = {
                {{0, 0, 0}, {1, 12, 16}},
                {{1, 0, 0}, {15, 12, 1}},
                {{15, 0, 0}, {16, 12, 16}},
                {{1, 0, 15}, {15, 12, 16}},
                {{1, 0, 1}, {15, 0, 15}},
        };
        for (var fromTo : fromToArr) addElement(elements, fromTo, "all", true);
        root.add("elements", elements);
        blockModels.modelOutput.accept(model(name(block)), () -> root);
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block,
                BlockModelGenerators.plainVariant(model(name(block)))).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    private void registerStorageBoxBlocks(BlockModelGenerators blockModels) {
        for (var val : StorageBox.storageBoxMap.values()) {
            var block = val.block;
            var blockName = name(block);
            JsonObject root;
            if (block == StorageBox.storageBoxMap.get(StorageBoxType.GLASS).block) {
                root = baseModel("minecraft:block/cube_all", "all", texture(blockName + "_0"));
            } else {
                root = baseModel("minecraft:block/orientable",
                        "side", texture(blockName + "_side"),
                        "front", texture(blockName + "_front"),
                        "top", texture(blockName + "_top"));
            }
            blockModels.modelOutput.accept(model(blockName), () -> root);
            blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block,
                    BlockModelGenerators.plainVariant(model(blockName))).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        }
    }

    private void registerTransportBlocks(BlockModelGenerators blockModels) {
        int[][][] fromToArrBlackCommon = {
                {{2, 0, 2}, {14, 1, 14}},
                {{4, 1, 4}, {12, 2, 12}}};
        int[][][][] fromToArrBlack = {
                {{{5, 11, 5}, {11, 12, 11}}, {{4, 12, 4}, {12, 13, 12}}, {{6, 13, 6}, {10, 14, 10}}},
                {{{11, 5, 5}, {12, 11, 11}}, {{12, 4, 4}, {13, 12, 12}}, {{13, 6, 6}, {14, 10, 10}}},
                {{{5, 5, 4}, {11, 11, 5}}, {{4, 4, 3}, {12, 12, 4}}, {{6, 6, 2}, {10, 10, 3}}}};
        int[][][][] fromToArrBlue = {
                {{{7, 14, 7}, {9, 16, 9}}},
                {{{14, 7, 7}, {16, 9, 9}}},
                {{{7, 7, 0}, {9, 9, 2}}}};
        var importerName = name(Blocks.IMPORTER.get());
        var exporterName = name(Blocks.EXPORTER.get());
        String[] suffixes = {"", "_down_east", "_down_north"};
        for (int i = 0; i < suffixes.length; ++i) {
            var importerPath = importerName + "/" + importerName + suffixes[i];
            var importer = baseModel("minecraft:block/cube_all",
                    "all", texture(importerName + "_black"),
                    "blue", texture(importerName),
                    "black", "minecraft:block/anvil");
            var elements = new JsonArray();
            for (var fromTo : fromToArrBlackCommon) addElement(elements, fromTo, "black", false);
            for (var fromTo : fromToArrBlack[i]) addElement(elements, fromTo, "black", false);
            for (var fromTo : fromToArrBlue[i]) addElement(elements, fromTo, "blue", false);
            importer.add("elements", elements);
            blockModels.modelOutput.accept(model(importerPath), () -> importer);

            var exporterPath = exporterName + "/" + exporterName + suffixes[i];
            var exporter = baseModel(model(importerPath).toString(),
                    "all", texture(exporterName + "_black"),
                    "blue", texture(exporterName),
                    "black", "minecraft:block/anvil");
            blockModels.modelOutput.accept(model(exporterPath), () -> exporter);
        }
        registerTransportBlockState(blockModels, Blocks.IMPORTER.get());
        registerTransportBlockState(blockModels, Blocks.EXPORTER.get());
    }

    private void registerTransportBlockState(BlockModelGenerators blockModels, Block block) {
        var dispatch = PropertyDispatch.initial(TransportBlock.FACING_IN, TransportBlock.FACING_OUT)
                .generate((in, out) -> {
                    String[] suffixes = {"", "_down_east", "_down_north"};
                    var blockName = name(block);
                    var path = blockName + "/" + blockName + suffixes[getBuilderIndex(in, out)];
                    var variant = new Variant(model(path))
                            .withXRot(Quadrant.parseJson(getRotationX(in, out)))
                            .withYRot(Quadrant.parseJson(getRotationY(in, out)));
                    return BlockModelGenerators.variant(variant);
                });
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(dispatch));
    }

    private static int getBuilderIndex(Direction in, Direction out) {
        boolean inNS = in == Direction.NORTH || in == Direction.SOUTH;
        boolean inEW = in == Direction.EAST || in == Direction.WEST;
        boolean outNS = out == Direction.NORTH || out == Direction.SOUTH;
        boolean outEW = out == Direction.EAST || out == Direction.WEST;
        if (in == out || in == out.getOpposite()) return 0;
        if ((inNS && outEW) || (inEW && outNS)) return 1;
        return 2;
    }

    private static int getRotationX(Direction in, Direction out) {
        if (in == out || in == Direction.DOWN) return 0;
        if (in == Direction.UP) return 180;
        if ((in == Direction.NORTH && (out == Direction.SOUTH || out == Direction.UP || out == Direction.EAST))
                || (in == Direction.SOUTH && (out == Direction.UP || out == Direction.WEST))
                || (in == Direction.EAST && (out == Direction.UP || out == Direction.SOUTH))
                || (in == Direction.WEST && (out == Direction.UP || out == Direction.NORTH))) return 270;
        return 90;
    }

    private static int getRotationY(Direction in, Direction out) {
        if ((in == Direction.WEST && (out == Direction.EAST || out == Direction.DOWN || out == Direction.SOUTH))
                || (in == Direction.DOWN && out == Direction.EAST)
                || (in == Direction.UP && out == Direction.WEST)
                || (in == Direction.EAST && (out == Direction.UP || out == Direction.SOUTH))) return 90;
        if ((in == Direction.DOWN && out == Direction.SOUTH)
                || (in == Direction.UP && out == Direction.NORTH)
                || (in == Direction.NORTH && (out == Direction.DOWN || out == Direction.WEST))
                || (in == Direction.SOUTH && (out == Direction.UP || out == Direction.WEST))) return 180;
        if ((in == Direction.EAST && (out == Direction.WEST || out == Direction.DOWN || out == Direction.NORTH))
                || (in == Direction.DOWN && out == Direction.WEST)
                || (in == Direction.UP && out == Direction.EAST)
                || (in == Direction.WEST && (out == Direction.UP || out == Direction.NORTH))) return 270;
        return 0;
    }
}
