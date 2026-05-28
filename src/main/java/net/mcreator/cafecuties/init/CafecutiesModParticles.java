/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cafecuties.init;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.cafecuties.client.particle.MroewSpawnParticle;

@EventBusSubscriber(Dist.CLIENT)
public class CafecutiesModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(CafecutiesModParticleTypes.MROEW_SPAWN.get(), MroewSpawnParticle::provider);
	}
}