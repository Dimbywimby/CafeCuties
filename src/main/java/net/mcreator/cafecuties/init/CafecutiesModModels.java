/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cafecuties.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.cafecuties.client.model.Modelsushicat;
import net.mcreator.cafecuties.client.model.Modelkittyroe;

@EventBusSubscriber(Dist.CLIENT)
public class CafecutiesModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelkittyroe.LAYER_LOCATION, Modelkittyroe::createBodyLayer);
		event.registerLayerDefinition(Modelsushicat.LAYER_LOCATION, Modelsushicat::createBodyLayer);
	}
}