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
/*     */ public class Modelclothes_hakari<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_hakari"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart Body;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   public final ModelPart RightLeg2;
/*     */   public final ModelPart LeftLeg2;
/*     */   
/*     */   public Modelclothes_hakari(ModelPart root) {
/*  35 */     this.Head = root.m_171324_("Head");
/*  36 */     this.Body = root.m_171324_("Body");
/*  37 */     this.RightArm = root.m_171324_("RightArm");
/*  38 */     this.LeftArm = root.m_171324_("LeftArm");
/*  39 */     this.RightLeg = root.m_171324_("RightLeg");
/*  40 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*  41 */     this.RightLeg2 = root.m_171324_("RightLeg2");
/*  42 */     this.LeftLeg2 = root.m_171324_("LeftLeg2");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  46 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  47 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  48 */     PartDefinition Head = partdefinition.m_171599_("Head", 
/*  49 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)).m_171514_(32, 0).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.53F)), 
/*  50 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  51 */     PartDefinition headwear_r1 = Head.m_171599_("headwear_r1", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.0F, -1.5518F, -1.421F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  52 */         PartPose.m_171423_(0.0F, -8.9152F, 2.3171F, -2.3562F, 0.0F, 0.0F));
/*  53 */     PartDefinition headwear_r2 = Head.m_171599_("headwear_r2", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.0F, -2.4586F, -1.646F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/*  54 */         PartPose.m_171423_(0.0F, -8.9152F, 0.3171F, -1.5708F, 0.0F, 0.0F));
/*  55 */     PartDefinition headwear_r3 = Head.m_171599_("headwear_r3", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.0F, -3.1F, -1.6F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  56 */         PartPose.m_171423_(0.0F, -6.9369F, -3.5715F, -0.7854F, 0.0F, 0.0F));
/*  57 */     PartDefinition headwear_r4 = Head.m_171599_("headwear_r4", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.0F, -1.3F, -0.6F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  58 */         PartPose.m_171423_(0.0F, -7.0594F, -3.6019F, 0.3927F, 0.0F, 0.0F));
/*  59 */     PartDefinition headwear_r5 = Head.m_171599_("headwear_r5", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-0.95F, -2.3201F, -2.0669F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(2.1F, -8.4152F, 1.3171F, -2.3562F, 0.0F, 0.5236F));
/*  61 */     PartDefinition headwear_r6 = Head.m_171599_("headwear_r6", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-0.95F, -2.4586F, -1.4594F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.4F)).m_171555_(false), 
/*  62 */         PartPose.m_171423_(2.1F, -8.4152F, 0.3171F, -1.5708F, 0.0F, 0.5236F));
/*  63 */     PartDefinition headwear_r7 = Head.m_171599_("headwear_r7", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-0.95F, -3.0388F, -1.5388F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  64 */         PartPose.m_171423_(1.1109F, -6.702F, -3.5715F, -0.7854F, 0.0F, 0.5236F));
/*  65 */     PartDefinition headwear_r8 = Head.m_171599_("headwear_r8", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-0.95F, -1.22F, -0.6331F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  66 */         PartPose.m_171423_(1.1721F, -6.808F, -3.6019F, 0.3927F, 0.0F, 0.5236F));
/*  67 */     PartDefinition headwear_r9 = Head.m_171599_("headwear_r9", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.0F, -2.2589F, -2.1281F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  68 */         PartPose.m_171423_(3.4F, -6.7152F, 1.3171F, -2.3562F, 0.0F, 1.0472F));
/*  69 */     PartDefinition headwear_r10 = Head.m_171599_("headwear_r10", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.0F, -2.4586F, -1.446F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/*  70 */         PartPose.m_171423_(3.4F, -6.7152F, 0.3171F, -1.5708F, 0.0F, 1.0472F));
/*  71 */     PartDefinition headwear_r11 = Head.m_171599_("headwear_r11", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.0F, -3.1F, -1.6F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  72 */         PartPose.m_171423_(1.6868F, -5.7261F, -3.5715F, -0.7854F, 0.0F, 1.0472F));
/*  73 */     PartDefinition headwear_r12 = Head.m_171599_("headwear_r12", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.4981F, -2.9847F, -2.6656F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  74 */         PartPose.m_171423_(3.2768F, -4.5152F, 0.4239F, -2.3562F, 0.0F, 1.4835F));
/*  75 */     PartDefinition headwear_r13 = Head.m_171599_("headwear_r13", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.4981F, -2.3519F, -1.3128F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/*  76 */         PartPose.m_171423_(3.2768F, -4.5152F, 0.4239F, -1.5708F, 0.0F, 1.4835F));
/*  77 */     PartDefinition headwear_r14 = Head.m_171599_("headwear_r14", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171480_().m_171488_(-1.4981F, 1.2182F, -2.9321F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  78 */         PartPose.m_171423_(3.2768F, -4.5152F, 0.4239F, -0.7854F, 0.0F, 1.4835F));
/*  79 */     PartDefinition headwear_r15 = Head.m_171599_("headwear_r15", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-0.5019F, -2.9847F, -2.6656F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)), 
/*  80 */         PartPose.m_171423_(-3.2768F, -4.5152F, 0.4239F, -2.3562F, 0.0F, -1.4835F));
/*  81 */     PartDefinition headwear_r16 = Head.m_171599_("headwear_r16", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-0.5019F, -2.3519F, -1.3128F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.3F)), 
/*  82 */         PartPose.m_171423_(-3.2768F, -4.5152F, 0.4239F, -1.5708F, 0.0F, -1.4835F));
/*  83 */     PartDefinition headwear_r17 = Head.m_171599_("headwear_r17", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-0.5019F, 1.2182F, -2.9321F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.25F)), 
/*  84 */         PartPose.m_171423_(-3.2768F, -4.5152F, 0.4239F, -0.7854F, 0.0F, -1.4835F));
/*  85 */     PartDefinition headwear_r18 = Head.m_171599_("headwear_r18", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-1.0F, -2.2589F, -2.1281F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)), 
/*  86 */         PartPose.m_171423_(-3.4F, -6.7152F, 1.3171F, -2.3562F, 0.0F, -1.0472F));
/*  87 */     PartDefinition headwear_r19 = Head.m_171599_("headwear_r19", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-1.0F, -2.4586F, -1.446F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.3F)), 
/*  88 */         PartPose.m_171423_(-3.4F, -6.7152F, 0.3171F, -1.5708F, 0.0F, -1.0472F));
/*  89 */     PartDefinition headwear_r20 = Head.m_171599_("headwear_r20", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-1.0F, -3.1F, -1.6F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.25F)), 
/*  90 */         PartPose.m_171423_(-1.6868F, -5.7261F, -3.5715F, -0.7854F, 0.0F, -1.0472F));
/*  91 */     PartDefinition headwear_r21 = Head.m_171599_("headwear_r21", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-1.05F, -2.3201F, -2.0669F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)), 
/*  92 */         PartPose.m_171423_(-2.1F, -8.4152F, 1.3171F, -2.3562F, 0.0F, -0.5236F));
/*  93 */     PartDefinition headwear_r22 = Head.m_171599_("headwear_r22", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-1.05F, -2.4586F, -1.4594F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.4F)), 
/*  94 */         PartPose.m_171423_(-2.1F, -8.4152F, 0.3171F, -1.5708F, 0.0F, -0.5236F));
/*  95 */     PartDefinition headwear_r23 = Head.m_171599_("headwear_r23", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-1.05F, -3.0388F, -1.5388F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.25F)), 
/*  96 */         PartPose.m_171423_(-1.1109F, -6.702F, -3.5715F, -0.7854F, 0.0F, -0.5236F));
/*  97 */     PartDefinition headwear_r24 = Head.m_171599_("headwear_r24", CubeListBuilder.m_171558_().m_171514_(8, 0).m_171488_(-1.05F, -1.22F, -0.6331F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)), 
/*  98 */         PartPose.m_171423_(-1.1721F, -6.808F, -3.6019F, 0.3927F, 0.0F, -0.5236F));
/*  99 */     PartDefinition Body = partdefinition.m_171599_("Body", 
/* 100 */         CubeListBuilder.m_171558_().m_171514_(16, 16).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 10.0F, 4.0F, new CubeDeformation(0.6F)).m_171514_(16, 16).m_171488_(-4.0F, 2.0F, -2.0F, 8.0F, 10.0F, 4.0F, new CubeDeformation(0.3F)).m_171514_(16, 16)
/* 101 */         .m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(1.0F)).m_171514_(0, 0).m_171488_(0.5F, 0.7F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 102 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 103 */     PartDefinition body_r1 = Body.m_171599_("body_r1", 
/* 104 */         CubeListBuilder.m_171558_().m_171514_(19, 22).m_171488_(-3.0F, 0.25F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(1.05F)).m_171514_(17, 20).m_171488_(-4.0F, -1.25F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(1.05F)), 
/* 105 */         PartPose.m_171423_(0.0F, -0.5441F, 3.8555F, 0.8727F, 0.0F, 0.0F));
/* 106 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", 
/* 107 */         CubeListBuilder.m_171558_().m_171514_(40, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.55F)).m_171514_(40, 16).m_171488_(-3.0F, -0.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), 
/* 108 */         PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 109 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", 
/* 110 */         CubeListBuilder.m_171558_().m_171514_(40, 16).m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.55F)).m_171514_(40, 16).m_171488_(-1.0F, -0.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), 
/* 111 */         PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 112 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-2.1F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.15F)), PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 113 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-1.9F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.15F)).m_171555_(false), 
/* 114 */         PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 115 */     PartDefinition RightLeg2 = partdefinition.m_171599_("RightLeg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 116 */     PartDefinition LeftLeg2 = partdefinition.m_171599_("LeftLeg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 117 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 122 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 123 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 124 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 125 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 126 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 127 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 128 */     this.RightLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 129 */     this.LeftLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_hakari.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */