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
/*    */ public class Modelclothes_nishimiya<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_nishimiya"), "main");
/*    */   public final ModelPart Head;
/*    */   public final ModelPart Body;
/*    */   public final ModelPart RightArm;
/*    */   public final ModelPart LeftArm;
/*    */   public final ModelPart RightLeg;
/*    */   public final ModelPart LeftLeg;
/*    */   public final ModelPart RightLeg2;
/*    */   public final ModelPart LeftLeg2;
/*    */   
/*    */   public Modelclothes_nishimiya(ModelPart root) {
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
/* 48 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 49 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", 
/* 50 */         CubeListBuilder.m_171558_().m_171514_(22, 10).m_171480_().m_171488_(-4.4888F, 0.8757F, -0.9538F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(22, 10).m_171480_()
/* 51 */         .m_171488_(-4.4888F, -1.1243F, -0.9538F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(28, 25).m_171480_().m_171488_(-2.0921F, -1.1199F, -1.4538F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false)
/* 52 */         .m_171514_(21, 9).m_171480_().m_171488_(-3.5921F, -1.1199F, -1.4538F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(18, 8).m_171480_()
/* 53 */         .m_171488_(-1.8752F, -1.6297F, -1.9538F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(21, 9).m_171480_().m_171488_(3.0248F, -1.1297F, -1.4538F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 54 */         .m_171514_(16, 8).m_171480_().m_171488_(-0.5752F, -1.6297F, -1.9538F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 55 */         PartPose.m_171423_(-6.4987F, -10.1935F, -0.0462F, 0.0F, 0.0F, 0.6981F));
/* 56 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(22, 10).m_171480_().m_171488_(-5.2304F, 0.0523F, -1.4338F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 57 */         PartPose.m_171423_(-6.4987F, -10.1935F, -0.0462F, 1.5708F, 0.2182F, 0.6981F));
/* 58 */     PartDefinition Head_r3 = Head.m_171599_("Head_r3", CubeListBuilder.m_171558_().m_171514_(22, 10).m_171480_().m_171488_(-4.7276F, -1.2063F, -0.9538F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 59 */         PartPose.m_171423_(-6.4987F, -10.1935F, -0.0462F, 0.0F, 0.0F, -0.0873F));
/* 60 */     PartDefinition Head_r4 = Head.m_171599_("Head_r4", CubeListBuilder.m_171558_().m_171514_(22, 10).m_171480_().m_171488_(-5.2801F, -0.8812F, -1.4338F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 61 */         PartPose.m_171423_(-6.4987F, -10.1935F, -0.0462F, 1.5708F, -0.2618F, 0.6981F));
/* 62 */     PartDefinition Head_r5 = Head.m_171599_("Head_r5", CubeListBuilder.m_171558_().m_171514_(22, 10).m_171480_().m_171488_(-4.4339F, 0.4862F, -0.9538F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 63 */         PartPose.m_171423_(-6.4987F, -10.1935F, -0.0462F, 0.0F, 0.0F, 1.3526F));
/* 64 */     PartDefinition Head_r6 = Head.m_171599_("Head_r6", 
/* 65 */         CubeListBuilder.m_171558_().m_171514_(28, 25).m_171488_(1.0921F, -1.1199F, -1.4538F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)).m_171514_(22, 10).m_171488_(1.4888F, 0.8757F, -0.9538F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(22, 10)
/* 66 */         .m_171488_(1.4888F, -1.1243F, -0.9538F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(21, 9).m_171488_(1.5921F, -1.1199F, -1.4538F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(21, 9)
/* 67 */         .m_171488_(-5.0248F, -1.1297F, -1.4538F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(18, 8).m_171488_(-1.1248F, -1.6297F, -1.9538F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.3F)).m_171514_(16, 8)
/* 68 */         .m_171488_(-3.4248F, -1.6297F, -1.9538F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 69 */         PartPose.m_171423_(6.4987F, -10.1935F, -0.0462F, 0.0F, 0.0F, -0.6981F));
/* 70 */     PartDefinition Head_r7 = Head.m_171599_("Head_r7", CubeListBuilder.m_171558_().m_171514_(22, 10).m_171488_(1.7276F, -1.2063F, -0.9538F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 71 */         PartPose.m_171423_(6.4987F, -10.1935F, -0.0462F, 0.0F, 0.0F, 0.0873F));
/* 72 */     PartDefinition Head_r8 = Head.m_171599_("Head_r8", CubeListBuilder.m_171558_().m_171514_(22, 10).m_171488_(2.2304F, 0.0523F, -1.4338F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 73 */         PartPose.m_171423_(6.4987F, -10.1935F, -0.0462F, 1.5708F, -0.2182F, -0.6981F));
/* 74 */     PartDefinition Head_r9 = Head.m_171599_("Head_r9", CubeListBuilder.m_171558_().m_171514_(22, 10).m_171488_(2.2801F, -0.8812F, -1.4338F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 75 */         PartPose.m_171423_(6.4987F, -10.1935F, -0.0462F, 1.5708F, 0.2618F, -0.6981F));
/* 76 */     PartDefinition Head_r10 = Head.m_171599_("Head_r10", CubeListBuilder.m_171558_().m_171514_(22, 10).m_171488_(1.4339F, 0.4862F, -0.9538F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 77 */         PartPose.m_171423_(6.4987F, -10.1935F, -0.0462F, 0.0F, 0.0F, -1.3526F));
/* 78 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.3F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 79 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 80 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_().m_171514_(24, 16).m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 81 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_().m_171514_(32, 0).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 82 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_().m_171514_(32, 0).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 83 */     PartDefinition RightLeg2 = partdefinition.m_171599_("RightLeg2", CubeListBuilder.m_171558_().m_171514_(16, 32).m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)), PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 84 */     PartDefinition LeftLeg2 = partdefinition.m_171599_("LeftLeg2", CubeListBuilder.m_171558_().m_171514_(16, 32).m_171480_().m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 85 */         PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 86 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 91 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 92 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 93 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 94 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 95 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 96 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 97 */     this.RightLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 98 */     this.LeftLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_nishimiya.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */