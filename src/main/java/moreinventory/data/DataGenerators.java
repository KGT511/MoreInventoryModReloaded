package moreinventory.data;

import moreinventory.core.MoreInventoryMOD;
import moreinventory.data.lang.EnUsLanguageGenerator;
import moreinventory.data.lang.JaJpLanguageGenerator;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = MoreInventoryMOD.MOD_ID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        init();

        var generator = event.getGenerator();
        var packout = generator.getPackOutput();
        var lookupProvider = event.getLookupProvider();

        generator.addProvider(true, new BlockStateGenerator(packout));
        generator.addProvider(true, new ItemModelGenerator(packout));

        var blockTags = new BlockTagGenerator(packout, lookupProvider);
        generator.addProvider(true, blockTags);
        generator.addProvider(true, LootTablesGenerator.create(packout, lookupProvider));
        generator.addProvider(true, new RecipesGenerator.Runner(packout, lookupProvider));
        generator.addProvider(true, new EnUsLanguageGenerator(packout, MoreInventoryMOD.MOD_ID));
        generator.addProvider(true, new JaJpLanguageGenerator(packout, MoreInventoryMOD.MOD_ID));
    }

    private static void init() {
        MoreInventoryMOD.init();
    }
}
