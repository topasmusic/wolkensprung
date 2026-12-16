package de.wolkensprung.client;

import de.wolkensprung.client.render.QuestGiverEntityRenderer;
import de.wolkensprung.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;

public final class WolkensprungClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(
                QuestGiverEntityRenderer.WOLKENSPRUNG_NPC_LAYER,
                QuestGiverEntityRenderer::createModelData
        );
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,
                ModEntities.WOLKENSPRUNG_NPC, QuestGiverEntityRenderer::new);
    }
}
