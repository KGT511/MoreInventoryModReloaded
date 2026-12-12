package moreinventory.block;

import moreinventory.core.MoreInventoryMOD;
import moreinventory.item.Items;
import moreinventory.storagebox.StorageBoxType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class Blocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MoreInventoryMOD.MOD_ID);

    public static final DeferredBlock<Block> CATCHALL = register("catchall", CatchallBlock::new);

    public static final DeferredBlock<Block> WOOD_STORAGE_BOX = register("storage_box_wood", properties -> new StorageBoxBlock(StorageBoxType.WOOD, properties));
    public static final DeferredBlock<Block> IRON_STORAGE_BOX = register("storage_box_iron", properties -> new StorageBoxBlock(StorageBoxType.IRON, properties));
    public static final DeferredBlock<Block> GOLD_STORAGE_BOX = register("storage_box_gold", properties -> new StorageBoxBlock(StorageBoxType.GOLD, properties));
    public static final DeferredBlock<Block> DIAMOND_STORAGE_BOX = register("storage_box_diamond", properties -> new StorageBoxBlock(StorageBoxType.DIAMOND, properties));

    public static final DeferredBlock<Block> EMERALD_STORAGE_BOX = register("storage_box_emerald", properties -> new StorageBoxBlock(StorageBoxType.EMERALD, properties));
    public static final DeferredBlock<Block> COPPER_STORAGE_BOX = register("storage_box_copper", properties -> new StorageBoxBlock(StorageBoxType.COPPER, properties));
    public static final DeferredBlock<Block> TIN_STORAGE_BOX = register("storage_box_tin", properties -> new StorageBoxBlock(StorageBoxType.TIN, properties));
    public static final DeferredBlock<Block> BRONZE_STORAGE_BOX = register("storage_box_bronze", properties -> new StorageBoxBlock(StorageBoxType.BRONZE, properties));
    public static final DeferredBlock<Block> SILVER_STORAGE_BOX = register("storage_box_silver", properties -> new StorageBoxBlock(StorageBoxType.SILVER, properties));
    public static final DeferredBlock<Block> STEEL_STORAGE_BOX = register("storage_box_steel", properties -> new StorageBoxBlock(StorageBoxType.STEEL, properties));

    public static final DeferredBlock<Block> GLASS_STORAGE_BOX = register("storage_box_glass", properties -> new StorageBoxBlock(StorageBoxType.GLASS, properties));

    public static final DeferredBlock<Block> IMPORTER = register("importer", properties -> new TransportBlock(true, properties));
    public static final DeferredBlock<Block> EXPORTER = register("exporter", properties -> new TransportBlock(false, properties));

    private static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block) {
        var ret = BLOCKS.registerBlock(name, block);
        registerBlockItem(name, ret);
        return ret;
    }

    private static <T extends Block> DeferredItem<BlockItem> registerBlockItem(String name, DeferredBlock<T> block) {
        var ret = Items.register(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
        return ret;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
