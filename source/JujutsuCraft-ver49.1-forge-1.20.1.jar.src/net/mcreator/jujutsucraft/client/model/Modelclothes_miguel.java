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
/*    */ public class Modelclothes_miguel<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_miguel"), "main");
/*    */   public final ModelPart Head;
/*    */   public final ModelPart Body;
/*    */   public final ModelPart RightArm;
/*    */   public final ModelPart LeftArm;
/*    */   public final ModelPart RightLeg;
/*    */   public final ModelPart LeftLeg;
/*    */   public final ModelPart RightLeg2;
/*    */   public final ModelPart LeftLeg2;
/*    */   
/*    */   public Modelclothes_miguel(ModelPart root) {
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
/* 48 */     PartDefinition Head = partdefinition.m_171599_("Head", 
/* 49 */         CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-2.0F, -8.25F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.5F)).m_171514_(16, 38)
/* 50 */         .m_171488_(-2.0F, -6.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.45F)).m_171514_(23, 54).m_171488_(-3.6F, -4.0F, -4.2F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(23, 54).m_171480_()
/* 51 */         .m_171488_(0.6F, -4.0F, -4.2F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(22, 57).m_171480_().m_171488_(0.6F, -4.0F, -4.35F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)).m_171555_(false).m_171514_(22, 57)
/* 52 */         .m_171488_(-3.6F, -4.0F, -4.35F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.03F)).m_171514_(23, 54).m_171480_().m_171488_(-1.5F, -4.05F, -4.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(20, 51).m_171480_()
/* 53 */         .m_171488_(3.5F, -4.05F, -4.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(20, 51).m_171488_(-4.5F, -4.05F, -4.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 54 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 55 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -1.15F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 56 */         .m_171488_(-0.5F, 0.15F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F)).m_171555_(false), PartPose.m_171423_(-4.1F, -0.85F, -1.5F, -1.5708F, 0.0F, 0.2618F));
/* 57 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, 0.15F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 58 */         .m_171488_(-0.5F, -1.15F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F)).m_171555_(false), PartPose.m_171423_(-4.1F, -0.85F, -1.5F, 0.0F, 0.0F, 0.2618F));
/* 59 */     PartDefinition Head_r3 = Head.m_171599_("Head_r3", 
/* 60 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, 0.15F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F)).m_171514_(0, 0).m_171488_(-0.5F, -1.15F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F)), 
/* 61 */         PartPose.m_171423_(4.1F, -0.85F, -1.5F, -1.5708F, 0.0F, -0.2618F));
/* 62 */     PartDefinition Head_r4 = Head.m_171599_("Head_r4", 
/* 63 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, 0.15F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F)).m_171514_(0, 0).m_171488_(-0.5F, -1.15F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F)), 
/* 64 */         PartPose.m_171423_(4.1F, -0.85F, -1.5F, 0.0F, 0.0F, -0.2618F));
/* 65 */     PartDefinition Head_r5 = Head.m_171599_("Head_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -1.5F, -4.0F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.475F)), 
/* 66 */         PartPose.m_171423_(-1.2727F, -7.0936F, 0.0F, 0.0F, 0.0F, -0.3927F));
/* 67 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.3F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 68 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 69 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_().m_171514_(24, 16).m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 70 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", 
/* 71 */         CubeListBuilder.m_171558_().m_171514_(48, 19).m_171488_(-2.1F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(32, 0).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.2F)), 
/* 72 */         PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 73 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_().m_171514_(48, 19).m_171480_().m_171488_(-1.9F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(32, 0).m_171480_()
/* 74 */         .m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 75 */     PartDefinition RightLeg2 = partdefinition.m_171599_("RightLeg2", 
/* 76 */         CubeListBuilder.m_171558_().m_171514_(48, 19).m_171488_(-2.1F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(16, 32).m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)), 
/* 77 */         PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 78 */     PartDefinition LeftLeg2 = partdefinition.m_171599_("LeftLeg2", CubeListBuilder.m_171558_().m_171514_(48, 19).m_171480_().m_171488_(-1.9F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(16, 32).m_171480_()
/* 79 */         .m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 80 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 85 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 86 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 87 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 88 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 89 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 90 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 91 */     this.RightLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 92 */     this.LeftLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_miguel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */