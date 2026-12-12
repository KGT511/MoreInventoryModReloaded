package moreinventory.item;

import moreinventory.core.MoreInventoryMOD;
import moreinventory.storagebox.StorageBoxType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class Items {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MoreInventoryMOD.MOD_ID);

    public static final DeferredItem<TransporterItem> TRANSPORTER = register("transporter", TransporterItem::new);
    public static final DeferredItem<SpannerItem> SPANNER = register("spanner", SpannerItem::new);
    public static final DeferredItem<PouchItem> POUCH = register("pouch", properties -> new PouchItem(null, properties));
    public static final DeferredItem<PouchItem> POUCH_WHITE = register("pouch_white", properties -> new PouchItem(DyeColor.WHITE, properties));
    public static final DeferredItem<PouchItem> POUCH_ORANGE = register("pouch_orange", properties -> new PouchItem(DyeColor.ORANGE, properties));
    public static final DeferredItem<PouchItem> POUCH_MAGENTA = register("pouch_magenta", properties -> new PouchItem(DyeColor.MAGENTA, properties));
    public static final DeferredItem<PouchItem> POUCH_LIGHT_BLUE = register("pouch_light_blue", properties -> new PouchItem(DyeColor.LIGHT_BLUE, properties));
    public static final DeferredItem<PouchItem> POUCH_YELLOW = register("pouch_yellow", properties -> new PouchItem(DyeColor.YELLOW, properties));
    public static final DeferredItem<PouchItem> POUCH_LIME = register("pouch_lime", properties -> new PouchItem(DyeColor.LIME, properties));
    public static final DeferredItem<PouchItem> POUCH_PINK = register("pouch_pink", properties -> new PouchItem(DyeColor.PINK, properties));
    public static final DeferredItem<PouchItem> POUCH_GRAY = register("pouch_gray", properties -> new PouchItem(DyeColor.GRAY, properties));
    public static final DeferredItem<PouchItem> POUCH_LIGHT_GRAY = register("pouch_light_gray", properties -> new PouchItem(DyeColor.LIGHT_GRAY, properties));
    public static final DeferredItem<PouchItem> POUCH_CYAN = register("pouch_cyan", properties -> new PouchItem(DyeColor.CYAN, properties));
    public static final DeferredItem<PouchItem> POUCH_PURPLE = register("pouch_purple", properties -> new PouchItem(DyeColor.PURPLE, properties));
    public static final DeferredItem<PouchItem> POUCH_BLUE = register("pouch_blue", properties -> new PouchItem(DyeColor.BLUE, properties));
    public static final DeferredItem<PouchItem> POUCH_BROWN = register("pouch_brown", properties -> new PouchItem(DyeColor.BROWN, properties));
    public static final DeferredItem<PouchItem> POUCH_GREEN = register("pouch_green", properties -> new PouchItem(DyeColor.GREEN, properties));
    public static final DeferredItem<PouchItem> POUCH_RED = register("pouch_red", properties -> new PouchItem(DyeColor.RED, properties));
    public static final DeferredItem<PouchItem> POUCH_BLACK = register("pouch_black", properties -> new PouchItem(DyeColor.BLACK, properties));
    public static final DeferredItem<Item> LEATHER_PACK = register("leather_pack", Item::new);

    public static final DeferredItem<Item> BRUSH = register("brush", Item::new);
    public static final DeferredItem<Item> IRON_PLATING = register("plating_iron", properties -> new PlatingItem(StorageBoxType.IRON, properties));
    public static final DeferredItem<Item> GOLD_PLATING = register("plating_gold", properties -> new PlatingItem(StorageBoxType.GOLD, properties));
    public static final DeferredItem<Item> DIAMOND_PLATING = register("plating_diamond", properties -> new PlatingItem(StorageBoxType.DIAMOND, properties));
    public static final DeferredItem<Item> EMERALD_PLATING = register("plating_emerald", properties -> new PlatingItem(StorageBoxType.EMERALD, properties));

    public static final DeferredItem<Item> COPPER_PLATING = register("plating_copper", properties -> new PlatingItem(StorageBoxType.COPPER, properties));
    public static final DeferredItem<Item> TIN_PLATING = register("plating_tin", properties -> new PlatingItem(StorageBoxType.TIN, properties));
    public static final DeferredItem<Item> BRONZE_PLATING = register("plating_bronze", properties -> new PlatingItem(StorageBoxType.BRONZE, properties));
    public static final DeferredItem<Item> SILVER_PLATING = register("plating_silver", properties -> new PlatingItem(StorageBoxType.SILVER, properties));
    public static final DeferredItem<Item> STEEL_PLATING = register("plating_steel", properties -> new PlatingItem(StorageBoxType.STEEL, properties));

    public static <T extends Item> DeferredItem<T> register(String name, Function<Item.Properties, T> item) {
        var ret = ITEMS.registerItem(name, item);
        return ret;
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
