/*     */ package net.mcreator.jujutsucraft.client.model;
/*     */ 
/*     */ import com.mojang.blaze3d.vertex.PoseStack;
/*     */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*     */ import net.minecraft.client.model.EntityModel;
/*     */ import net.minecraft.client.model.geom.ModelLayerLocation;
/*     */ import net.minecraft.client.model.geom.ModelPart;
/*     */ import net.minecraft.client.model.geom.PartPose;
/*     */ import net.minecraft.client.model.geom.builders.CubeDeformation;
/*     */ import net.minecraft.client.model.geom.builders.CubeListBuilder;
/*     */ import net.minecraft.client.model.geom.builders.LayerDefinition;
/*     */ import net.minecraft.client.model.geom.builders.MeshDefinition;
/*     */ import net.minecraft.client.model.geom.builders.PartDefinition;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Modelcursedspirit3_19<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_19"), "main");
/*     */   public final ModelPart bone;
/*     */   public final ModelPart left_leg;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   
/*     */   public Modelcursedspirit3_19(ModelPart root) {
/*  33 */     this.bone = root.m_171324_("bone");
/*  34 */     this.left_leg = root.m_171324_("left_leg");
/*  35 */     this.right_leg = root.m_171324_("right_leg");
/*  36 */     this.right_arm = root.m_171324_("right_arm");
/*  37 */     this.left_arm = root.m_171324_("left_arm");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  41 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  42 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  43 */     PartDefinition bone = partdefinition.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 18.0F, 0.0F));
/*  44 */     PartDefinition cube_r1 = bone.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -3.0F, -3.0F, 2.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  45 */         PartPose.m_171423_(1.5858F, -1.0F, -0.4142F, 0.0F, 2.3562F, 0.0F));
/*  46 */     PartDefinition cube_r2 = bone.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.0F, -3.0F, 3.0F, 6.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  47 */         PartPose.m_171423_(0.1213F, -1.0F, 0.1213F, 0.0F, 1.5708F, 0.0F));
/*  48 */     PartDefinition cube_r3 = bone.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(3.0F, -3.0F, -3.0F, 2.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  49 */         PartPose.m_171423_(-1.5858F, -1.0F, -0.4142F, 0.0F, -2.3562F, 0.0F));
/*  50 */     PartDefinition cube_r4 = bone.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(3.0F, -3.0F, 0.0F, 2.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  51 */         PartPose.m_171423_(-1.5858F, -1.0F, 0.6569F, 0.0F, 2.3562F, 0.0F));
/*  52 */     PartDefinition cube_r5 = bone.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -3.0F, 0.0F, 2.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  53 */         PartPose.m_171423_(1.5858F, -1.0F, 0.6569F, 0.0F, -2.3562F, 0.0F));
/*  54 */     PartDefinition cube_r6 = bone.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.0F, -3.0F, 3.0F, 6.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  55 */         PartPose.m_171423_(-0.1213F, -1.0F, 0.1213F, 0.0F, -1.5708F, 0.0F));
/*  56 */     PartDefinition cube_r7 = bone.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -3.0F, -3.0F, 2.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  57 */         PartPose.m_171423_(0.0F, -1.0F, 0.2426F, 0.0F, 1.5708F, 0.0F));
/*  58 */     PartDefinition cube_r8 = bone.m_171599_("cube_r8", 
/*  59 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.5F, 4.75F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(0, 50).m_171488_(-5.0F, -3.0F, -3.0F, 2.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  60 */         PartPose.m_171423_(0.0F, -1.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
/*  61 */     PartDefinition bone2 = bone.m_171599_("bone2", CubeListBuilder.m_171558_().m_171514_(0, 28).m_171488_(-6.0F, -10.75F, -8.0F, 12.0F, 2.0F, 12.0F, new CubeDeformation(-0.01F)).m_171514_(0, 28)
/*  62 */         .m_171488_(-6.0F, -10.75F, -4.0F, 12.0F, 2.0F, 12.0F, new CubeDeformation(-0.01F)).m_171514_(0, 14).m_171488_(-3.0F, -15.75F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 6.0F, 0.0F));
/*  63 */     PartDefinition cube_r9 = bone2.m_171599_("cube_r9", 
/*  64 */         CubeListBuilder.m_171558_().m_171514_(0, 28).m_171488_(-6.0F, -1.0F, -8.0F, 12.0F, 2.0F, 12.0F, new CubeDeformation(-0.001F)).m_171514_(0, 28).m_171488_(8.0F, -1.0F, -4.0F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(36, 37)
/*  65 */         .m_171488_(-4.0F, -1.0F, 8.0F, 8.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 28).m_171488_(-6.0F, -1.0F, -4.0F, 12.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), 
/*  66 */         PartPose.m_171423_(0.0F, -9.75F, 0.0F, 0.0F, 1.5708F, 0.0F));
/*  67 */     PartDefinition cube_r10 = bone2.m_171599_("cube_r10", 
/*  68 */         CubeListBuilder.m_171558_().m_171514_(0, 28).m_171488_(8.0F, -1.25F, -4.0F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(36, 37).m_171488_(-4.0F, -1.25F, 8.0F, 8.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  69 */         PartPose.m_171423_(0.0F, -9.5F, 0.0F, 0.0F, -1.5708F, 0.0F));
/*  70 */     PartDefinition cube_r11 = bone2.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-3.0F, -1.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(-0.01F)), 
/*  71 */         PartPose.m_171423_(4.4042F, -11.9257F, 0.0F, 0.0F, 0.0F, 0.7854F));
/*  72 */     PartDefinition cube_r12 = bone2.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-3.0F, -1.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(-0.01F)), 
/*  73 */         PartPose.m_171423_(-4.4042F, -11.9257F, 0.0F, 0.0F, 0.0F, -0.7854F));
/*  74 */     PartDefinition cube_r13 = bone2.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-3.0F, -1.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(-0.01F)), 
/*  75 */         PartPose.m_171423_(0.0F, -11.9257F, 4.4042F, -0.7854F, 0.0F, 0.0F));
/*  76 */     PartDefinition cube_r14 = bone2.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-3.0F, -1.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(-0.01F)), 
/*  77 */         PartPose.m_171423_(0.0F, -11.9257F, -4.4042F, 0.7854F, 0.0F, 0.0F));
/*  78 */     PartDefinition cube_r15 = bone2.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-2.0F, -0.85F, -3.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  79 */         PartPose.m_171423_(2.1602F, -10.4599F, 2.1602F, 0.3927F, 0.7854F, 0.0F));
/*  80 */     PartDefinition cube_r16 = bone2.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-1.5F, -1.6F, -2.9F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  81 */         PartPose.m_171423_(2.1602F, -10.4599F, 2.1602F, 0.7854F, 0.7854F, 0.0F));
/*  82 */     PartDefinition cube_r17 = bone2.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-2.0F, -0.85F, -3.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  83 */         PartPose.m_171423_(-2.1602F, -10.4599F, 2.1602F, 0.3927F, -0.7854F, 0.0F));
/*  84 */     PartDefinition cube_r18 = bone2.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-1.5F, -1.6F, -2.9F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  85 */         PartPose.m_171423_(-2.1602F, -10.4599F, 2.1602F, 0.7854F, -0.7854F, 0.0F));
/*  86 */     PartDefinition cube_r19 = bone2.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-2.0F, -0.85F, -3.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  87 */         PartPose.m_171423_(-2.1602F, -10.4599F, -2.1602F, -0.3927F, 0.7854F, 0.0F));
/*  88 */     PartDefinition cube_r20 = bone2.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-1.5F, -1.6F, -3.1F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  89 */         PartPose.m_171423_(-2.1602F, -10.4599F, -2.1602F, -0.7854F, 0.7854F, 0.0F));
/*  90 */     PartDefinition cube_r21 = bone2.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-1.5F, -1.6F, -3.1F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  91 */         PartPose.m_171423_(2.1602F, -10.4599F, -2.1602F, -0.7854F, -0.7854F, 0.0F));
/*  92 */     PartDefinition cube_r22 = bone2.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-2.0F, -0.85F, -3.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  93 */         PartPose.m_171423_(2.1602F, -10.4599F, -2.1602F, -0.3927F, -0.7854F, 0.0F));
/*  94 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(4.0F, 22.0F, 0.0F));
/*  95 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(-4.0F, 22.0F, 0.0F));
/*  96 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(-2.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(-5.0F, 17.0F, 0.0F));
/*  97 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(0.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(5.0F, 17.0F, 0.0F));
/*  98 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 103 */     this.bone.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 104 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 105 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 106 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 107 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 111 */     this.left_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 112 */     this.right_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 113 */     this.right_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 114 */     this.left_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_19.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */