package net.mcreator.cafecuties.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelkittyroe<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cafecuties", "modelkittyroe"), "main");
	public final ModelPart whole;
	public final ModelPart main;
	public final ModelPart tail;
	public final ModelPart tail2;
	public final ModelPart tail3;
	public final ModelPart ears;
	public final ModelPart under1;
	public final ModelPart under2;
	public final ModelPart under3;

	public Modelkittyroe(ModelPart root) {
		this.whole = root.getChild("whole");
		this.main = this.whole.getChild("main");
		this.tail = this.main.getChild("tail");
		this.tail2 = this.tail.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
		this.ears = this.main.getChild("ears");
		this.under1 = this.whole.getChild("under1");
		this.under2 = this.whole.getChild("under2");
		this.under3 = this.whole.getChild("under3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition whole = partdefinition.addOrReplaceChild("whole", CubeListBuilder.create(), PartPose.offset(-1.25F, 19.3125F, 2.5F));
		PartDefinition main = whole.addOrReplaceChild("main", CubeListBuilder.create(), PartPose.offset(-1.75F, 3.625F, -4.4375F));
		PartDefinition cube_r1 = main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 0).addBox(-3.0F, -4.0F, -2.0F, 0.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.75F, -3.4375F, 4.4375F, 0.0F, -1.4835F, 0.0F));
		PartDefinition cube_r2 = main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -5.0F, -2.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.125F, -3.875F, 1.4375F, 0.0F, -1.4835F, 0.0F));
		PartDefinition tail = main.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(1.75F, -5.0625F, 4.4375F));
		PartDefinition cube_r3 = tail.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 28).addBox(0.0509F, -1.1875F, 0.2669F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.375F, 1.0625F, -0.1875F, 0.0F, -1.4835F, 0.0F));
		PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.3125F, 0.0625F, 2.75F));
		PartDefinition cube_r4 = tail2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(30, 20).addBox(-0.0215F, -1.1875F, -1.0569F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0625F, 1.0625F, 0.0F, 0.0F, -1.4835F, 0.0F));
		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.375F, 0.0F, 2.9375F));
		PartDefinition cube_r5 = tail3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(16, 20).addBox(-0.0215F, -2.1875F, -2.0569F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.75F, 1.625F, -0.375F, 0.0F, -1.4835F, 0.0F));
		PartDefinition ears = main.addOrReplaceChild("ears", CubeListBuilder.create(), PartPose.offset(2.1875F, -10.375F, 1.4375F));
		PartDefinition cube_r6 = ears.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(16, 26).addBox(-0.8093F, -1.9375F, -1.1792F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.8125F, 1.0625F, 0.0F, -0.48F, -1.4835F, 0.0F));
		PartDefinition cube_r7 = ears.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(26, 26).addBox(-1.1906F, -1.9375F, -1.1792F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.6875F, 1.0625F, 0.0F, -0.48F, 1.4835F, 0.0F));
		PartDefinition under1 = whole.addOrReplaceChild("under1", CubeListBuilder.create(), PartPose.offset(-1.75F, 4.6875F, -4.4375F));
		PartDefinition cube_r8 = under1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 12).addBox(-2.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4363F, 0.0F));
		PartDefinition under2 = whole.addOrReplaceChild("under2", CubeListBuilder.create(), PartPose.offset(2.75F, 4.6875F, -6.9375F));
		PartDefinition cube_r9 = under2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 20).addBox(-2.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8727F, 0.0F));
		PartDefinition under3 = whole.addOrReplaceChild("under3", CubeListBuilder.create(), PartPose.offset(1.875F, 4.6875F, -1.375F));
		PartDefinition cube_r10 = under3.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(16, 12).addBox(-2.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.7453F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		whole.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
}