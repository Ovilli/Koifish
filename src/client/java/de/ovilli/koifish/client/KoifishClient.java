package de.ovilli.koifish.client;



import de.ovilli.koifish.client.entity.KoifishModel;
import de.ovilli.koifish.client.entity.KoifishRenderer;
import de.ovilli.koifish.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class KoifishClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        EntityModelLayerRegistry.registerModelLayer(KoifishModel.KOIFISH, KoifishModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.KOIFISCH, KoifishRenderer::new);

    }
}
