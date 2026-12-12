package moreinventory.client.model;

import moreinventory.core.MoreInventoryMOD;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModelLayers {
    public static final ModelLayerLocation TRANSPORTER = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MoreInventoryMOD.MOD_ID, "transport"), "main");
}
