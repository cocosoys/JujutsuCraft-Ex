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
/*    */ public class Modelclothes_naobito<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_naobito"), "main");
/*    */   public final ModelPart Head;
/*    */   public final ModelPart Body;
/*    */   public final ModelPart RightArm;
/*    */   public final ModelPart LeftArm;
/*    */   public final ModelPart RightLeg;
/*    */   public final ModelPart LeftLeg;
/*    */   public final ModelPart RightLeg2;
/*    */   public final ModelPart LeftLeg2;
/*    */   
/*    */   public Modelclothes_naobito(ModelPart root) {
/* 35 */     this.Head = root.m_171324_("Head");
/* 36 */     this.Body = root.m_171324_("Body");
/* 37 */     this.RightArm = root.m_171324_("RightArm");
/* 38 */     this.LeftArm = root.m_171324_("LeftArm");
/* 39 */     this.RightLeg = root.m_171324_("RightLeg");
/* 40 */     this.LeftLeg = root.m_171324_("LeftLeg");
/* 41 */     this.RightLeg2 = root.m_171324_("RightLeg2");
/* 42 */     this.LeftLeg2 = root.m_171324_("LeftLeg2");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 46 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 47 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 48 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 49 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 50 */     PartDefinition Body_r1 = Body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(1, 21).m_171488_(-0.5F, -1.5F, 0.2F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.22F)), 
/* 51 */         PartPose.m_171423_(4.2971F, 13.1371F, 2.0F, -0.1745F, -2.1817F, 0.0F));
/* 52 */     PartDefinition Body_r2 = Body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(1, 21).m_171488_(-2.0F, -0.7F, 4.24F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.22F)), 
/* 53 */         PartPose.m_171423_(0.0F, 13.154F, -0.5F, 0.1745F, 1.5708F, 0.0F));
/* 54 */     PartDefinition Body_r3 = Body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(1, 21).m_171488_(-0.5F, -1.5F, -0.2F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.22F)), 
/* 55 */         PartPose.m_171423_(4.2971F, 13.1371F, -2.0F, 0.1745F, 2.1817F, 0.0F));
/* 56 */     PartDefinition Body_r4 = Body.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(1, 21).m_171480_().m_171488_(-0.5F, -1.5F, 0.2F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.22F)).m_171555_(false), 
/* 57 */         PartPose.m_171423_(-4.2971F, 13.1371F, 2.0F, -0.1745F, 2.1817F, 0.0F));
/* 58 */     PartDefinition Body_r5 = Body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(1, 21).m_171480_().m_171488_(-0.5F, -1.5F, -0.2F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.22F)).m_171555_(false), 
/* 59 */         PartPose.m_171423_(-4.2971F, 13.1371F, -2.0F, 0.1745F, -2.1817F, 0.0F));
/* 60 */     PartDefinition Body_r6 = Body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(1, 21).m_171480_().m_171488_(-1.0F, -0.7F, 4.24F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.22F)).m_171555_(false), 
/* 61 */         PartPose.m_171423_(0.0F, 13.154F, -0.5F, 0.1745F, -1.5708F, 0.0F));
/* 62 */     PartDefinition Body_r7 = Body.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(16, 0).m_171480_().m_171488_(-4.0F, -1.5F, 0.0F, 8.0F, 3.0F, 0.0F, new CubeDeformation(0.22F)).m_171555_(false), 
/* 63 */         PartPose.m_171423_(0.0F, 13.154F, 2.296F, -0.1745F, 0.0F, -3.1416F));
/* 64 */     PartDefinition Body_r8 = Body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(4, 1).m_171488_(-4.0F, -1.1F, -0.23F, 8.0F, 3.0F, 0.0F, new CubeDeformation(0.22F)), 
/* 65 */         PartPose.m_171423_(0.0F, 12.8F, -2.0F, -0.1745F, 0.0F, 0.0F));
/* 66 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 67 */     PartDefinition LeftArm_r1 = RightArm.m_171599_("LeftArm_r1", CubeListBuilder.m_171558_().m_171514_(7, 17).m_171480_().m_171488_(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 68 */         PartPose.m_171423_(-1.0071F, 3.883F, 1.0436F, 2.7794F, -0.7519F, -2.8883F));
/* 69 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_().m_171514_(16, 16).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 70 */         PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 71 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", CubeListBuilder.m_171558_().m_171514_(7, 17).m_171488_(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 72 */         PartPose.m_171423_(1.0071F, 3.883F, 1.0436F, 2.7794F, 0.7519F, 2.8883F));
/* 73 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 74 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 75 */     PartDefinition RightLeg2 = partdefinition.m_171599_("RightLeg2", CubeListBuilder.m_171558_().m_171514_(16, 0).m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)), PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 76 */     PartDefinition LeftLeg2 = partdefinition.m_171599_("LeftLeg2", CubeListBuilder.m_171558_().m_171514_(16, 0).m_171480_().m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 77 */         PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 78 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 83 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 84 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 85 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 86 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 87 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 88 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 89 */     this.RightLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 90 */     this.LeftLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_naobito.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */