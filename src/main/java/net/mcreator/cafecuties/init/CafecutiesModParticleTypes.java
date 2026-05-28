/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cafecuties.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.cafecuties.CafecutiesMod;

public class CafecutiesModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, CafecutiesMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> MROEW_SPAWN = REGISTRY.register("mroew_spawn", () -> new SimpleParticleType(false));
}