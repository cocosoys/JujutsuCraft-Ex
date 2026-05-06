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
/*    */ public class Modeluniform_q<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modeluniform_q"), "main");
/*    */   public final ModelPart Head;
/*    */   public final ModelPart Body;
/*    */   public final ModelPart RightArm;
/*    */   public final ModelPart LeftArm;
/*    */   public final ModelPart RightLeg;
/*    */   public final ModelPart LeftLeg;
/*    */   public final ModelPart RightLeg2;
/*    */   public final ModelPart LeftLeg2;
/*    */   
/*    */   public Modeluniform_q(ModelPart root) {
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
/* 49 */         CubeListBuilder.m_171558_().m_171514_(32, 39).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(16, 54).m_171488_(-4.0F, -2.0F, -4.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.05F)).m_171514_(0, 0)
/* 50 */         .m_171488_(-4.0F, -9.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.6F)).m_171514_(38, 0).m_171488_(-4.0F, -5.0F, -7.0F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.15F)), 
/* 51 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 52 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.0F, -2.35F, 0.0F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), 
/* 53 */         PartPose.m_171423_(0.0638F, -6.7F, -4.65F, 0.0F, 0.0F, -0.1833F));
/* 54 */     PartDefinition Body = partdefinition.m_171599_("Body", 
/* 55 */         CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 9.0F, 4.0F, new CubeDeformation(0.21F)).m_171514_(24, 32).m_171488_(-4.0F, 10.0F, -2.0F, 8.0F, 3.0F, 4.0F, new CubeDeformation(0.21F)).m_171514_(40, 6)
/* 56 */         .m_171488_(-4.0F, 9.0F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.205F)).m_171514_(24, 16).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)), 
/* 57 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 58 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_().m_171514_(48, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 59 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_().m_171514_(48, 16).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 60 */         PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 61 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", 
/* 62 */         CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)).m_171514_(0, 41).m_171488_(-2.0F, 4.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.225F)), 
/* 63 */         PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 64 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(0, 41).m_171480_()
/* 65 */         .m_171488_(-2.0F, 4.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.225F)).m_171555_(false), PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 66 */     PartDefinition RightLeg2 = partdefinition.m_171599_("RightLeg2", 
/* 67 */         CubeListBuilder.m_171558_().m_171514_(0, 58).m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).m_171514_(0, 32).m_171488_(-2.0F, 5.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.15F)), 
/* 68 */         PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 69 */     PartDefinition LeftLeg2 = partdefinition.m_171599_("LeftLeg2", CubeListBuilder.m_171558_().m_171514_(0, 58).m_171480_().m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).m_171555_(false).m_171514_(0, 32).m_171480_()
/* 70 */         .m_171488_(-2.0F, 5.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.15F)).m_171555_(false), PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 71 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 76 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 77 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 78 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 79 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 80 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 81 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 82 */     this.RightLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 83 */     this.LeftLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modeluniform_q.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */