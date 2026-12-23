package dev.cheburashka.crowhide.client.model;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.cheburashka.crowhide.CrowHide;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;

public class CrowModel extends EntityModel<EntityRenderState> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(CrowHide.id("crow"), "main");
    private final ModelPart crow;
    private final ModelPart head;
    private final ModelPart tail;
    private final ModelPart left_wing;
    private final ModelPart right_wing;

    @Override
    public void setupAnim(EntityRenderState state) {
        super.setupAnim(state);
        double phase = state.ageInTicks / 12.0;
        float wingAngle = (float) (0.52 * Math.sin(2.0 * Math.PI * phase));

        left_wing.zRot = -wingAngle;
        right_wing.zRot = wingAngle;
    }


    public CrowModel(ModelPart root) {
        super(root);
        this.crow = root.getChild("crow");
        this.head = this.crow.getChild("head");
        this.tail = this.crow.getChild("tail");
        this.left_wing = this.crow.getChild("left_wing");
        this.right_wing = this.crow.getChild("right_wing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition crow = partdefinition.addOrReplaceChild("crow", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -6.0F, -3.0F, 4.0F, 4.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(25, 0).addBox(-1.0F, -6.0F, -4.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition head = crow.addOrReplaceChild("head", CubeListBuilder.create().texOffs(34, 0).addBox(-2.0F, -3.0F, -4.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(55, 0).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(69, 0).addBox(-1.0F, 0.0F, -9.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, -3.0F));

        PartDefinition tail = crow.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 17).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(19, 17).addBox(-1.0F, -1.0F, 4.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 4.0F));

        PartDefinition left_wing = crow.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 30).addBox(0.0F, -1.0F, -2.0F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(26, 30).addBox(5.0F, 0.0F, -1.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(48, 30).addBox(10.0F, 0.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(63, 30).addBox(2.0F, 0.0F, 4.0F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -5.0F, 0.0F));

        PartDefinition right_wing = crow.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(0, 46).addBox(-5.0F, -1.0F, -2.0F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(26, 46).addBox(-10.0F, 0.0F, -1.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(48, 46).addBox(-13.0F, 0.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(63, 46).addBox(-8.0F, 0.0F, 4.0F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -5.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 64);
    }
}