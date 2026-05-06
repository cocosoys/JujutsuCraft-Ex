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
/*    */ public class ModelMahitoHand4<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_mahito_hand_4"), "main");
/*    */   public final ModelPart hand_main;
/*    */   
/*    */   public ModelMahitoHand4(ModelPart root) {
/* 28 */     this.hand_main = root.m_171324_("hand_main");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 32 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 34 */     PartDefinition hand_main = partdefinition.m_171599_("hand_main", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 13.0F, -17.0F));
/* 35 */     PartDefinition head = hand_main.m_171599_("head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 1.0F, -1.0F));
/* 36 */     PartDefinition haed_r1 = head.m_171599_("haed_r1", CubeListBuilder.m_171558_().m_171514_(66, 49).m_171488_(30.0F, -7.0F, 8.4F, 9.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.m_171423_(0.0F, 0.0F, 29.0F, 0.0F, 1.5708F, 0.0F));
/* 37 */     PartDefinition haed_r2 = head.m_171599_("haed_r2", CubeListBuilder.m_171558_().m_171514_(66, 49).m_171480_().m_171488_(-39.0F, -7.0F, 8.4F, 9.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 38 */         PartPose.m_171423_(0.0F, 0.0F, 29.0F, 0.0F, -1.5708F, 0.0F));
/* 39 */     PartDefinition haed_r3 = head.m_171599_("haed_r3", CubeListBuilder.m_171558_().m_171514_(4, 44).m_171488_(-7.5F, -0.8F, -6.5F, 15.0F, 1.0F, 13.0F, new CubeDeformation(1.0F)), 
/* 40 */         PartPose.m_171423_(0.0F, 10.6383F, -6.3074F, 1.5708F, 1.3963F, 1.5708F));
/* 41 */     PartDefinition haed_r4 = head.m_171599_("haed_r4", CubeListBuilder.m_171558_().m_171514_(0, 40).m_171488_(-9.0F, -1.0F, -8.5F, 17.0F, 1.0F, 17.0F, new CubeDeformation(1.0F)), 
/* 42 */         PartPose.m_171423_(0.0F, 8.5222F, -8.313F, 1.5708F, 1.3526F, 1.5708F));
/* 43 */     PartDefinition haed_r5 = head.m_171599_("haed_r5", 
/* 44 */         CubeListBuilder.m_171558_().m_171514_(3, 3).m_171488_(-8.0F, 0.0F, -7.5F, 15.0F, 2.0F, 15.0F, new CubeDeformation(1.0F)).m_171514_(0, 40).m_171488_(-8.0F, -4.0F, -8.5F, 16.0F, 4.0F, 17.0F, new CubeDeformation(1.0F)), 
/* 45 */         PartPose.m_171423_(0.0F, -11.5222F, -8.313F, 1.5708F, 1.3526F, -1.5708F));
/* 46 */     PartDefinition haed_r6 = head.m_171599_("haed_r6", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-12.5F, -4.0F, -6.5F, 17.0F, 2.0F, 13.0F, new CubeDeformation(1.0F)), 
/* 47 */         PartPose.m_171423_(0.0F, -17.2717F, -6.5262F, 1.5708F, 1.3526F, -1.5708F));
/* 48 */     PartDefinition bone = head.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, -6.9853F, -16.7122F));
/* 49 */     PartDefinition haed_r7 = bone.m_171599_("haed_r7", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.0335F, -2.6942F, 0.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 50 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5251F, -1.1243F, 2.6601F));
/* 51 */     PartDefinition haed_r8 = bone.m_171599_("haed_r8", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.5216F, -3.0024F, -2.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 52 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.7974F, -1.2635F, 2.3682F));
/* 53 */     PartDefinition haed_r9 = bone.m_171599_("haed_r9", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.9665F, -3.3058F, -5.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 54 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.3765F, -1.3484F, 1.7698F));
/* 55 */     PartDefinition haed_r10 = bone.m_171599_("haed_r10", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.4784F, -3.0024F, -2.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 56 */         PartPose.m_171423_(-9.0F, 0.0F, 0.0F, 0.7974F, 1.2635F, -2.3682F));
/* 57 */     PartDefinition haed_r11 = bone.m_171599_("haed_r11", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.0335F, -3.3058F, -5.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 58 */         PartPose.m_171423_(-9.0F, 0.0F, 0.0F, 1.3765F, 1.3484F, -1.7698F));
/* 59 */     PartDefinition haed_r12 = bone.m_171599_("haed_r12", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.9665F, -2.6942F, 0.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 60 */         PartPose.m_171423_(-9.0F, 0.0F, 0.0F, 0.5251F, 1.1243F, -2.6601F));
/* 61 */     PartDefinition haed_r13 = bone.m_171599_("haed_r13", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.0335F, -3.3058F, 0.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 62 */         PartPose.m_171423_(0.0F, 13.9707F, 1.0F, -0.5251F, -1.1243F, -2.6601F));
/* 63 */     PartDefinition haed_r14 = bone.m_171599_("haed_r14", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.9665F, -2.6942F, -5.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 64 */         PartPose.m_171423_(0.0F, 13.9707F, 1.0F, -1.3765F, -1.3484F, -1.7698F));
/* 65 */     PartDefinition haed_r15 = bone.m_171599_("haed_r15", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.5216F, -2.9976F, -2.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 66 */         PartPose.m_171423_(0.0F, 13.9707F, 1.0F, -0.7974F, -1.2635F, -2.3682F));
/* 67 */     PartDefinition haed_r16 = bone.m_171599_("haed_r16", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.0335F, -2.6942F, -5.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 68 */         PartPose.m_171423_(-9.0F, 13.9707F, 1.0F, -1.3765F, 1.3484F, 1.7698F));
/* 69 */     PartDefinition haed_r17 = bone.m_171599_("haed_r17", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.4784F, -2.9976F, -2.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 70 */         PartPose.m_171423_(-9.0F, 13.9707F, 1.0F, -0.7974F, 1.2635F, 2.3682F));
/* 71 */     PartDefinition haed_r18 = bone.m_171599_("haed_r18", CubeListBuilder.m_171558_().m_171514_(0, 117).m_171488_(-1.9665F, -3.3058F, 0.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 72 */         PartPose.m_171423_(-9.0F, 13.9707F, 1.0F, -0.5251F, 1.1243F, 2.6601F));
/* 73 */     PartDefinition body1 = hand_main.m_171599_("body1", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.9378F, -1.1068F));
/* 74 */     PartDefinition body2_r1 = body1.m_171599_("body2_r1", 
/* 75 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(17.0F, -11.0F, -9.0F, 12.0F, 22.0F, 18.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-10.0F, -10.0F, -10.0F, 40.0F, 20.0F, 20.0F, new CubeDeformation(0.0F)), 
/* 76 */         PartPose.m_171423_(0.0F, 0.0622F, 29.1068F, 0.0F, 1.5708F, 0.0F));
/* 77 */     PartDefinition body2 = body1.m_171599_("body2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -0.0311F, 32.4466F));
/* 78 */     PartDefinition body2_r2 = body2.m_171599_("body2_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.8577F, -13.8708F, -10.0F, 40.0F, 20.0F, 20.0F, new CubeDeformation(-1.0F)), 
/* 79 */         PartPose.m_171423_(0.0F, 1.0F, 32.0F, 1.5708F, 1.4835F, 1.5708F));
/* 80 */     PartDefinition body3 = body2.m_171599_("body3", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 27.0F));
/* 81 */     PartDefinition body3_r1 = body3.m_171599_("body3_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-35.049F, -14.2189F, -10.0F, 40.0F, 20.0F, 20.0F, new CubeDeformation(-2.0F)), 
/* 82 */         PartPose.m_171423_(0.0F, 1.0F, 0.0F, -1.5708F, 1.3963F, -1.5708F));
/* 83 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 88 */     this.hand_main.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 92 */     this.hand_main.f_104204_ = netHeadYaw / 57.295776F;
/* 93 */     this.hand_main.f_104203_ = headPitch / 57.295776F;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelMahitoHand4.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */