package net.mcreator.cafecuties.procedures;

import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.cafecuties.init.CafecutiesModAttributes;
import net.mcreator.cafecuties.entity.NyagiriEntity;

public class NyagiriSitProcedure {
	public static void execute(double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(CafecutiesModAttributes.NYAGIRI_SIT_ATTRIBUTE) && (entity instanceof TamableAnimal _tamEnt ? _tamEnt.isTame() : false)) {
			if (entity.getPersistentData().getBoolean("SITTING") == false) {
				entity.getPersistentData().putBoolean("SITTING", true);
				if (entity instanceof NyagiriEntity _ent4) {
					_ent4.getEntityData().set(NyagiriEntity.ANIM, 1000);
					_ent4.getEntityData().set(NyagiriEntity.ANIM, 2);
				}
				if (entity instanceof NyagiriEntity _ent5) {
					_ent5.getEntityData().set(NyagiriEntity.ANIM, 1000);
					_ent5.getEntityData().set(NyagiriEntity.ANIM, -1 - 0);
				}
				{
					Entity _ent = entity;
					_ent.teleportTo(x, y, z);
					if (_ent instanceof ServerPlayer _serverPlayer)
						_serverPlayer.connection.teleport(x, y, z, _ent.getYRot(), _ent.getXRot());
				}
			} else {
				entity.getPersistentData().putBoolean("SITTING", false);
				if (entity instanceof NyagiriEntity _ent8) {
					_ent8.getEntityData().set(NyagiriEntity.ANIM, 1000);
					_ent8.getEntityData().set(NyagiriEntity.ANIM, -1 - 2);
				}
				if (entity instanceof NyagiriEntity _ent9) {
					_ent9.getEntityData().set(NyagiriEntity.ANIM, 1000);
					_ent9.getEntityData().set(NyagiriEntity.ANIM, 0);
				}
			}
		}
	}
}