/*    */ package net.mcreator.jujutsucraft.client.model;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.model.geom.ModelLayerLocation;
/*    */ import net.minecraft.client.model.geom.ModelPart;
/*    */ import net.minecraft.client.model.geom.PartPose;
/*    */ import net.minecraft.client.model.geom.builders.CubeDeformation;
/*    */ import net.minecraft.client.model.geom.builders.CubeListBuilder;
/*    */ import net.minecraft.client.model.geom.builders.LayerDefinition;
/*    */ import net.minecraft.client.model.geom.builders.MeshDefinition;
/*    */ import net.minecraft.client.model.geom.builders.PartDefinition;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Modeluniform_takaba<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modeluniform_takaba"), "main");
/*    */   public final ModelPart armorHead;
/*    */   public final ModelPart armorBody;
/*    */   public final ModelPart armorRightArm;
/*    */   public final ModelPart armorLeftArm;
/*    */   public final ModelPart armorRightLeg;
/*    */   public final ModelPart armorLeftLeg;
/*    */   public final ModelPart armorRightBoot;
/*    */   public final ModelPart armorLeftBoot;
/*    */   
/*    */   public Modeluniform_takaba(ModelPart root) {
/* 35 */     this.armorHead = root.m_171324_("armorHead");
/* 36 */     this.armorBody = root.m_171324_("armorBody");
/* 37 */     this.armorRightArm = root.m_171324_("armorRightArm");
/* 38 */     this.armorLeftArm = root.m_171324_("armorLeftArm");
/* 39 */     this.armorRightLeg = root.m_171324_("armorRightLeg");
/* 40 */     this.armorLeftLeg = root.m_171324_("armorLeftLeg");
/* 41 */     this.armorRightBoot = root.m_171324_("armorRightBoot");
/* 42 */     this.armorLeftBoot = root.m_171324_("armorLeftBoot");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 46 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 47 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 48 */     PartDefinition armorHead = partdefinition.m_171599_("armorHead", 
/* 49 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(0, 20).m_171488_(-3.0F, -12.0F, -2.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(-0.8F)), 
/* 50 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 51 */     PartDefinition armorBody = partdefinition.m_171599_("armorBody", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.1F)).m_171514_(20, 10)
/* 52 */         .m_171488_(-2.0F, 9.7F, -3.1F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-1.1F)).m_171514_(20, 10).m_171488_(-2.0F, -1.7F, -2.7F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-1.5F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 53 */     PartDefinition armorRightArm = partdefinition.m_171599_("armorRightArm", CubeListBuilder.m_171558_().m_171514_(16, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.29F)), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 54 */     PartDefinition armorLeftArm = partdefinition.m_171599_("armorLeftArm", CubeListBuilder.m_171558_().m_171514_(16, 16).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.29F)).m_171555_(false).m_171514_(0, 16).m_171480_()
/* 55 */         .m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.08F)).m_171555_(false), PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 56 */     PartDefinition armorRightLeg = partdefinition.m_171599_("armorRightLeg", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.08F)), PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 57 */     PartDefinition armorLeftLeg = partdefinition.m_171599_("armorLeftLeg", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.08F)).m_171555_(false), 
/* 58 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 59 */     PartDefinition armorRightBoot = partdefinition.m_171599_("armorRightBoot", CubeListBuilder.m_171558_().m_171514_(16, 0).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.3F)), PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 60 */     PartDefinition armorLeftBoot = partdefinition.m_171599_("armorLeftBoot", CubeListBuilder.m_171558_().m_171514_(16, 0).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 61 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 62 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 67 */     this.armorHead.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 68 */     this.armorBody.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 69 */     this.armorRightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 70 */     this.armorLeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 71 */     this.armorRightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 72 */     this.armorLeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 73 */     this.armorRightBoot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 74 */     this.armorLeftBoot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modeluniform_takaba.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */