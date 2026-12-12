package moreinventory.blockentity;

import moreinventory.block.Blocks;
import moreinventory.blockentity.storagebox.BronzeStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.CopperStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.DiamondStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.EmeraldStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.GlassStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.GoldStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.IronStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.SilverStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.SteelStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.TinStorageBoxBlockEntity;
import moreinventory.blockentity.storagebox.WoodStorageBoxBlockEntity;
import moreinventory.core.MoreInventoryMOD;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class BlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MoreInventoryMOD.MOD_ID);

    public static final Supplier<BlockEntityType<CatchallBlockEntity>> CATCHALL_BLOCK_ENTITY_TYPE = register(
            "catchall_tile",
            () -> new BlockEntityType<>(CatchallBlockEntity::new, Blocks.CATCHALL.get()));

    public static final Supplier<BlockEntityType<WoodStorageBoxBlockEntity>> WOOD_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_wood",
            () -> new BlockEntityType<>(WoodStorageBoxBlockEntity::new, Blocks.WOOD_STORAGE_BOX.get()));
    public static final Supplier<BlockEntityType<IronStorageBoxBlockEntity>> IRON_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_iron",
            () -> new BlockEntityType<>(IronStorageBoxBlockEntity::new, Blocks.IRON_STORAGE_BOX.get()));
    public static final Supplier<BlockEntityType<GoldStorageBoxBlockEntity>> GOLD_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_gold",
            () -> new BlockEntityType<>(GoldStorageBoxBlockEntity::new, Blocks.GOLD_STORAGE_BOX.get()));
    public static final Supplier<BlockEntityType<DiamondStorageBoxBlockEntity>> DIAMOND_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_diamond",
            () -> new BlockEntityType<>(DiamondStorageBoxBlockEntity::new, Blocks.DIAMOND_STORAGE_BOX.get()));
    public static final Supplier<BlockEntityType<EmeraldStorageBoxBlockEntity>> EMERALD_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_emerald",
            () -> new BlockEntityType<>(EmeraldStorageBoxBlockEntity::new, Blocks.EMERALD_STORAGE_BOX.get()));

    public static final Supplier<BlockEntityType<CopperStorageBoxBlockEntity>> COPPER_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_copper",
            () -> new BlockEntityType<>(CopperStorageBoxBlockEntity::new, Blocks.COPPER_STORAGE_BOX.get()));
    public static final Supplier<BlockEntityType<TinStorageBoxBlockEntity>> TIN_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_tin",
            () -> new BlockEntityType<>(TinStorageBoxBlockEntity::new, Blocks.TIN_STORAGE_BOX.get()));
    public static final Supplier<BlockEntityType<BronzeStorageBoxBlockEntity>> BRONZE_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_bronze",
            () -> new BlockEntityType<>(BronzeStorageBoxBlockEntity::new, Blocks.BRONZE_STORAGE_BOX.get()));
    public static final Supplier<BlockEntityType<SilverStorageBoxBlockEntity>> SILVER_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_silver",
            () -> new BlockEntityType<>(SilverStorageBoxBlockEntity::new, Blocks.SILVER_STORAGE_BOX.get()));
    public static final Supplier<BlockEntityType<SteelStorageBoxBlockEntity>> STEEL_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_steel",
            () -> new BlockEntityType<>(SteelStorageBoxBlockEntity::new, Blocks.STEEL_STORAGE_BOX.get()));
    public static final Supplier<BlockEntityType<GlassStorageBoxBlockEntity>> GLASS_STORAGE_BOX_BLOCK_ENTITY_TYPE = register(
            "storage_box_tile_glass",
            () -> new BlockEntityType<>(GlassStorageBoxBlockEntity::new, Blocks.GLASS_STORAGE_BOX.get()));

    public static final Supplier<BlockEntityType<? extends BaseTransportBlockEntity>> IMPORTER_BLOCK_ENTITY_TYPE = register(
            "importer_tile",
            () -> new BlockEntityType<>(ImporterBlockEntity::new, Blocks.IMPORTER.get()));
    public static final Supplier<BlockEntityType<? extends BaseTransportBlockEntity>> EXPORTER_BLOCK_ENTITY_TYPE = register(
            "exporter_tile",
            () -> new BlockEntityType<>(ExporterBlockEntity::new, Blocks.EXPORTER.get()));

    public static <T extends BlockEntityType<?>> Supplier<T> register(String name, Supplier<T> blockEntity) {
        var ret = BLOCK_ENTITIES.register(name, blockEntity);
        return ret;
    }

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
