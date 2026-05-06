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
/*     */ import net.minecraft.world.entity.Entity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Modelslicing_exorcism<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelslicing_exorcism"), "main");
/*     */   public final ModelPart main;
/*     */   
/*     */   public Modelslicing_exorcism(ModelPart root) {
/*  28 */     this.main = root.m_171324_("main");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition main = partdefinition.m_171599_("main", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  35 */     PartDefinition body = main.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.11F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  36 */     PartDefinition cube_r1 = body.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.1F)), 
/*  37 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, -1.1781F, 3.1416F));
/*  38 */     PartDefinition cube_r2 = body.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.11F)), 
/*  39 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, -0.7854F, 3.1416F));
/*  40 */     PartDefinition cube_r3 = body.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.1F)), 
/*  41 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, -0.3927F, 3.1416F));
/*  42 */     PartDefinition cube_r4 = body.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.11F)), 
/*  43 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
/*  44 */     PartDefinition cube_r5 = body.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.11F)), 
/*  45 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 0.7854F, 3.1416F));
/*  46 */     PartDefinition cube_r6 = body.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.1F)), 
/*  47 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 1.1781F, 3.1416F));
/*  48 */     PartDefinition cube_r7 = body.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.1F)), 
/*  49 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 0.3927F, 3.1416F));
/*  50 */     PartDefinition cube_r8 = body.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.11F)), 
/*  51 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 0.0F, 3.1416F));
/*  52 */     PartDefinition cube_r9 = body.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.1F)), 
/*  53 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -0.3927F, 0.0F));
/*  54 */     PartDefinition cube_r10 = body.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.11F)), 
/*  55 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
/*  56 */     PartDefinition cube_r11 = body.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.1F)), 
/*  57 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -1.1781F, 0.0F));
/*  58 */     PartDefinition cube_r12 = body.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.1F)), 
/*  59 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 1.1781F, 0.0F));
/*  60 */     PartDefinition cube_r13 = body.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.11F)), 
/*  61 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
/*  62 */     PartDefinition cube_r14 = body.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.1F)), 
/*  63 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.3927F, 0.0F));
/*  64 */     PartDefinition cube_r15 = body.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(-2, 0).m_171488_(-5.4301F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.11F)), 
/*  65 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
/*  66 */     PartDefinition bone6 = body.m_171599_("bone6", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  67 */     PartDefinition bone2 = bone6.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  68 */     PartDefinition cube_r16 = bone2.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.5883F, 0.0F, -0.7976F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  69 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -1.2654F, 0.0F));
/*  70 */     PartDefinition cube_r17 = bone2.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.5F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  71 */         PartPose.m_171423_(-5.0085F, 0.0F, -0.4387F, 0.0F, -0.9163F, 0.0F));
/*  72 */     PartDefinition cube_r18 = bone2.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(1, 3).m_171488_(-0.7622F, 0.0F, -0.0584F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  73 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -0.2182F, 0.0F));
/*  74 */     PartDefinition cube_r19 = bone2.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.7112F, 0.0F, -0.7852F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  75 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -0.6109F, 0.0F));
/*  76 */     PartDefinition bone3 = bone6.m_171599_("bone3", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
/*  77 */     PartDefinition cube_r20 = bone3.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.5883F, 0.0F, -0.7976F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  78 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -1.2654F, 0.0F));
/*  79 */     PartDefinition cube_r21 = bone3.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.5F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  80 */         PartPose.m_171423_(-5.0085F, 0.0F, -0.4387F, 0.0F, -0.9163F, 0.0F));
/*  81 */     PartDefinition cube_r22 = bone3.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(1, 3).m_171488_(-0.7622F, 0.0F, -0.0584F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  82 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -0.2182F, 0.0F));
/*  83 */     PartDefinition cube_r23 = bone3.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.7112F, 0.0F, -0.7852F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  84 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -0.6109F, 0.0F));
/*  85 */     PartDefinition bone4 = bone6.m_171599_("bone4", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
/*  86 */     PartDefinition cube_r24 = bone4.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.5883F, 0.0F, -0.7976F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  87 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -1.2654F, 0.0F));
/*  88 */     PartDefinition cube_r25 = bone4.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.5F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  89 */         PartPose.m_171423_(-5.0085F, 0.0F, -0.4387F, 0.0F, -0.9163F, 0.0F));
/*  90 */     PartDefinition cube_r26 = bone4.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(1, 3).m_171488_(-0.7622F, 0.0F, -0.0584F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  91 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -0.2182F, 0.0F));
/*  92 */     PartDefinition cube_r27 = bone4.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.7112F, 0.0F, -0.7852F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  93 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -0.6109F, 0.0F));
/*  94 */     PartDefinition bone5 = bone6.m_171599_("bone5", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
/*  95 */     PartDefinition cube_r28 = bone5.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.5883F, 0.0F, -0.7976F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  96 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -1.2654F, 0.0F));
/*  97 */     PartDefinition cube_r29 = bone5.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.5F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  98 */         PartPose.m_171423_(-5.0085F, 0.0F, -0.4387F, 0.0F, -0.9163F, 0.0F));
/*  99 */     PartDefinition cube_r30 = bone5.m_171599_("cube_r30", CubeListBuilder.m_171558_().m_171514_(1, 3).m_171488_(-0.7622F, 0.0F, -0.0584F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 100 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -0.2182F, 0.0F));
/* 101 */     PartDefinition cube_r31 = bone5.m_171599_("cube_r31", CubeListBuilder.m_171558_().m_171514_(-1, 3).m_171488_(-0.7112F, 0.0F, -0.7852F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 102 */         PartPose.m_171423_(-5.7238F, 0.0F, 0.6247F, 0.0F, -0.6109F, 0.0F));
/* 103 */     return LayerDefinition.m_171565_(meshdefinition, 4, 4);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 108 */     this.main.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 112 */     this.main.f_104204_ = ageInTicks;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelslicing_exorcism.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */