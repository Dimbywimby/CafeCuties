/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cafecuties.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.cafecuties.client.renderer.NyagiriRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class CafecutiesModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(CafecutiesModEntities.NYAGIRI.get(), NyagiriRenderer::new);
	}
}