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
public class Modelsushicat<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cafecuties", "modelsushicat"), "main");
	public final ModelPart whole;
	public final ModelPart head;
	public final ModelPart ears;
	public final ModelPart backlegs;
	public final ModelPart legbackleft;
	public final ModelPart legbackright;
	public final ModelPart frontlegs;
	public final ModelPart legfrontleft;
	public final ModelPart legfrontright;
	public final ModelPart kitty;
	public final ModelPart tail;
	public final ModelPart tail2;

	public Modelsushicat(ModelPart root) {
		this.whole = root.getChild("whole");
		this.head = this.whole.getChild("head");
		this.ears = this.head.getChild("ears");
		this.backlegs = this.whole.getChild("backlegs");
		this.legbackleft = this.backlegs.getChild("legbackleft");
		this.legbackright = this.backlegs.getChild("legbackright");
		this.frontlegs = this.whole.getChild("frontlegs");
		this.legfrontleft = this.frontlegs.getChild("legfrontleft");
		this.legfrontright = this.frontlegs.getChild("legfrontright");
		this.kitty = this.whole.getChild("kitty");
		this.tail = this.kitty.getChild("tail");
		this.tail2 = this.tail.getChild("tail2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition whole = partdefinition.addOrReplaceChild("whole", CubeListBuilder.create(), PartPose.offset(0.125F, 20.0F, -1.125F));
		PartDefinition head = whole.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(38, 14).addBox(-3.14F, -6.0F, -4.5475F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(36, 55).addBox(-1.57F, -2.0F, -6.54F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -7.2212F, -3.3887F));
		PartDefinition ears = head.addOrReplaceChild("ears", CubeListBuilder.create(), PartPose.offset(-0.125F, -6.125F, -2.375F));
		PartDefinition cube_r1 = ears.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(50, 45).mirror().addBox(-0.6725F, -2.9375F, -1.0475F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-2.3125F, 1.4375F, 0.875F, 0.2025F, 0.1975F, -0.582F));
		PartDefinition cube_r2 = ears.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(50, 45).addBox(-2.3275F, -2.9375F, -1.0475F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.3125F, 1.4375F, 0.875F, 0.2025F, -0.1975F, 0.582F));
		PartDefinition backlegs = whole.addOrReplaceChild("backlegs", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0F, 6.5F));
		PartDefinition legbackleft = backlegs.addOrReplaceChild("legbackleft", CubeListBuilder.create().texOffs(38, 45).addBox(-1.625F, 0.0F, -1.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(1.625F, -0.2512F, -0.4444F));
		PartDefinition legbackright = backlegs.addOrReplaceChild("legbackright", CubeListBuilder.create().texOffs(38, 45).mirror().addBox(-1.375F, 0.0F, -1.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(-1.875F, -0.2512F, -0.4444F));
		PartDefinition frontlegs = whole.addOrReplaceChild("frontlegs", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0F, -3.125F));
		PartDefinition legfrontleft = frontlegs.addOrReplaceChild("legfrontleft", CubeListBuilder.create().texOffs(38, 45).addBox(-1.625F, 0.0F, -2.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(1.625F, -0.2512F, 0.4444F));
		PartDefinition legfrontright = frontlegs.addOrReplaceChild("legfrontright", CubeListBuilder.create().texOffs(38, 45).mirror().addBox(-1.375F, 0.0F, -2.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(-1.875F, -0.2512F, 0.4444F));
		PartDefinition kitty = whole.addOrReplaceChild("kitty",
				CubeListBuilder.create().texOffs(0, 14).addBox(-3.14F, -0.0625F, -1.6725F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(0, 33).addBox(-4.14F, -1.0625F, 0.3275F, 8.0F, 5.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -7.1888F, -3.2431F));
		PartDefinition tail = kitty.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(38, 26).addBox(-3.14F, -2.8125F, -0.985F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.75F, 12.3125F));
		PartDefinition tail2 = tail.addOrReplaceChild("tail2",
				CubeListBuilder.create().texOffs(38, 37).addBox(-2.14F, -1.375F, -0.985F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-6.64F, 0.125F, -0.985F, 14.0F, 0.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -0.4375F, 6.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		whole.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.head.xRot = headPitch / (180F / (float) Math.PI);
	}
}