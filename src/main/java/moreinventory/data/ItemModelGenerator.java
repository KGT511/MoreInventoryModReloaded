package moreinventory.data;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.stream.Stream;
import moreinventory.core.MoreInventoryMOD;
import moreinventory.item.TransporterItem;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.renderer.item.properties.numeric.CustomModelDataProperty;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

public class ItemModelGenerator extends ModelProvider {
    public ItemModelGenerator(PackOutput output) {
        super(output, MoreInventoryMOD.MOD_ID);
    }

    @Override
    public String getName() {
        return "MoreInventoryMOD item models";
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return Stream.empty();
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        for (var item : BuiltInRegistries.ITEM) {
            var key = BuiltInRegistries.ITEM.getKey(item);
            if (!key.getNamespace().equals(MoreInventoryMOD.MOD_ID)) continue;
            var itemName = key.getPath();
            if (item instanceof BlockItem blockItem
                    && blockItem.getBlock() != moreinventory.block.Blocks.IMPORTER.get()
                    && blockItem.getBlock() != moreinventory.block.Blocks.EXPORTER.get()) {
                registerBlockItemModel(itemModels, itemName);
            } else {
                registerFlatItemModel(itemModels, itemName);
            }
            var baseModel = ItemModelUtils.plainModel(Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "item/" + key.getPath()));
            if (item == moreinventory.item.Items.TRANSPORTER.get()) {
                var overrides = new ArrayList<net.minecraft.client.renderer.item.RangeSelectItemModel.Entry>();
                for (var block : TransporterItem.transportableBlocks) {
                    var name = "transporter_" + BlockStateGenerator.name(block);
                    var model = ItemModelUtils.plainModel(Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "item/" + name));
                    overrides.add(ItemModelUtils.override(model, TransporterItem.transportableBlocks.indexOf(block) + 1));
                }
                var litModel = ItemModelUtils.plainModel(Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "item/transporter_furnace_lit"));
                overrides.add(ItemModelUtils.override(litModel, 99));
                itemModels.itemModelOutput.accept(item, ItemModelUtils.rangeSelect(new CustomModelDataProperty(0), baseModel, overrides));
            } else {
                itemModels.itemModelOutput.accept(item, baseModel);
            }
        }
        for (int i = 0; i < 30; ++i) {
            registerFlatItemModel(itemModels, "transporter_mod_" + i);
        }
        for (var block : TransporterItem.transportableBlocks) {
            registerFlatItemModel(itemModels, "transporter_" + BlockStateGenerator.name(block));
        }
        registerFlatItemModel(itemModels, "transporter_furnace_lit");
    }

    private static void registerBlockItemModel(ItemModelGenerators itemModels, String name) {
        var model = new JsonObject();
        model.addProperty("parent", MoreInventoryMOD.MOD_ID + ":block/" + name);
        itemModels.modelOutput.accept(Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "item/" + name), () -> model);
    }

    private static void registerFlatItemModel(ItemModelGenerators itemModels, String name) {
        var model = new JsonObject();
        model.addProperty("parent", "minecraft:item/generated");
        var textures = new JsonObject();
        textures.addProperty("layer0", MoreInventoryMOD.MOD_ID + ":item/" + name);
        model.add("textures", textures);
        itemModels.modelOutput.accept(Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "item/" + name), () -> model);
    }
}
