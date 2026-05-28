package net.mcreator.cafecuties.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.cafecuties.entity.NyagiriEntity;
import net.mcreator.cafecuties.client.model.animations.sushicatAnimation;
import net.mcreator.cafecuties.client.model.Modelsushicat;

import com.mojang.blaze3d.vertex.PoseStack;

public class NyagiriRenderer extends MobRenderer<NyagiriEntity, Modelsushicat<NyagiriEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("cafecuties:textures/entities/sushicat_1.png");

	public NyagiriRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelsushicat.LAYER_LOCATION)), 0.5f);
	}

	@Override
	protected void scale(NyagiriEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(entity.getAgeScale(), entity.getAgeScale(), entity.getAgeScale());
	}

	@Override
	public ResourceLocation getTextureLocation(NyagiriEntity entity) {
		if (entity.getTexture() != "sushicat_1")
			return ResourceLocation.parse("cafecuties:textures/entities/" + entity.getTexture() + ".png");
		return entityTexture;
	}

	private static final class AnimatedModel extends Modelsushicat<NyagiriEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<NyagiriEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(NyagiriEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, sushicatAnimation.passive, ageInTicks, 1f);
				this.animateWalk(sushicatAnimation.walk, limbSwing, limbSwingAmount, 2f, 1f);
				this.animate(entity.animationState2, sushicatAnimation.sit, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(NyagiriEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}