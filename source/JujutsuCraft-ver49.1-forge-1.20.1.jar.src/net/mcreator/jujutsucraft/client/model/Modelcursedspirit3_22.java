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
/*     */ public class Modelcursedspirit3_22<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_22"), "main");
/*     */   public final ModelPart bone;
/*     */   public final ModelPart head;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart left_leg;
/*     */   public final ModelPart left_leg2;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart right_leg2;
/*     */   
/*     */   public Modelcursedspirit3_22(ModelPart root) {
/*  36 */     this.bone = root.m_171324_("bone");
/*  37 */     this.head = root.m_171324_("head");
/*  38 */     this.left_arm = root.m_171324_("left_arm");
/*  39 */     this.left_leg = root.m_171324_("left_leg");
/*  40 */     this.left_leg2 = root.m_171324_("left_leg2");
/*  41 */     this.right_arm = root.m_171324_("right_arm");
/*  42 */     this.right_leg = root.m_171324_("right_leg");
/*  43 */     this.right_leg2 = root.m_171324_("right_leg2");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  47 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  48 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  49 */     PartDefinition bone = partdefinition.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  50 */     PartDefinition cube_r1 = bone.m_171599_("cube_r1", 
/*  51 */         CubeListBuilder.m_171558_().m_171514_(0, 15).m_171480_().m_171488_(-8.25F, -3.5F, 2.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(0, 15).m_171480_()
/*  52 */         .m_171488_(-8.25F, -3.5F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(0, 15).m_171480_().m_171488_(-8.25F, -3.5F, -2.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(0, 15)
/*  53 */         .m_171488_(0.25F, -3.5F, 2.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(0, 15).m_171488_(0.25F, -3.5F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(0, 15)
/*  54 */         .m_171488_(0.25F, -3.5F, -2.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(0, 0).m_171488_(-7.0F, -3.75F, -3.0F, 8.0F, 3.0F, 8.0F, new CubeDeformation(0.75F)).m_171514_(0, 22)
/*  55 */         .m_171488_(-7.0F, -5.5F, -3.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-7.0F, -1.0F, -3.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.5F)), 
/*  56 */         PartPose.m_171423_(3.0F, -9.0F, 0.0F, -0.3927F, 0.0F, 0.0F));
/*  57 */     PartDefinition cube_r2 = bone.m_171599_("cube_r2", 
/*  58 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.7336F, -3.3394F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-3.7336F, -3.3394F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  59 */         PartPose.m_171423_(0.0F, -12.6796F, 2.8743F, -0.3655F, -0.147F, -0.3655F));
/*  60 */     PartDefinition cube_r3 = bone.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(16, 15).m_171488_(-3.8336F, -4.3394F, -3.15F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)), 
/*  61 */         PartPose.m_171423_(-0.4619F, -10.6796F, 7.0483F, -0.3655F, -0.147F, -0.3655F));
/*  62 */     PartDefinition cube_r4 = bone.m_171599_("cube_r4", 
/*  63 */         CubeListBuilder.m_171558_().m_171514_(16, 15).m_171488_(-3.8336F, -4.3394F, -1.15F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)).m_171514_(16, 15).m_171488_(-3.8336F, -4.3394F, -3.15F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)), 
/*  64 */         PartPose.m_171423_(-0.4619F, -12.6796F, 3.0483F, -0.3655F, -0.147F, -0.3655F));
/*  65 */     PartDefinition cube_r5 = bone.m_171599_("cube_r5", 
/*  66 */         CubeListBuilder.m_171558_().m_171514_(16, 15).m_171488_(1.8336F, -4.3394F, -3.15F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)).m_171514_(16, 15).m_171488_(1.8336F, -4.3394F, -1.15F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)), 
/*  67 */         PartPose.m_171423_(0.4619F, -12.6796F, 3.0483F, -0.3655F, 0.147F, 0.3655F));
/*  68 */     PartDefinition cube_r6 = bone.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(16, 15).m_171488_(1.8336F, -4.3394F, -3.15F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)), 
/*  69 */         PartPose.m_171423_(0.4619F, -10.6796F, 7.0483F, -0.3655F, 0.147F, 0.3655F));
/*  70 */     PartDefinition cube_r7 = bone.m_171599_("cube_r7", 
/*  71 */         CubeListBuilder.m_171558_().m_171514_(16, 15).m_171488_(-5.35F, -3.5F, 0.475F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)).m_171514_(16, 15).m_171488_(-5.35F, -3.5F, 2.475F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)), 
/*  72 */         PartPose.m_171423_(-4.1533F, -13.4891F, 2.3012F, -1.5398F, 0.9314F, -1.5091F));
/*  73 */     PartDefinition cube_r8 = bone.m_171599_("cube_r8", 
/*  74 */         CubeListBuilder.m_171558_().m_171514_(16, 15).m_171488_(3.35F, -3.5F, 0.475F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)).m_171514_(16, 15).m_171488_(3.35F, -3.5F, 2.475F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)), 
/*  75 */         PartPose.m_171423_(4.1533F, -13.4891F, 2.3012F, -1.5398F, -0.9314F, 1.5091F));
/*  76 */     PartDefinition cube_r9 = bone.m_171599_("cube_r9", 
/*  77 */         CubeListBuilder.m_171558_().m_171514_(16, 15).m_171488_(-2.55F, -3.75F, -1.55F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)).m_171514_(16, 15).m_171488_(-2.55F, -3.75F, -3.3F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)), 
/*  78 */         PartPose.m_171423_(3.2294F, -13.4891F, -2.4532F, -1.3086F, 1.4193F, -1.3244F));
/*  79 */     PartDefinition cube_r10 = bone.m_171599_("cube_r10", 
/*  80 */         CubeListBuilder.m_171558_().m_171514_(16, 15).m_171488_(0.55F, -3.75F, -1.55F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)).m_171514_(16, 15).m_171488_(0.55F, -3.75F, -3.3F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)), 
/*  81 */         PartPose.m_171423_(-3.2294F, -13.4891F, -2.4532F, -1.3086F, -1.4193F, 1.3244F));
/*  82 */     PartDefinition cube_r11 = bone.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.7336F, -3.3394F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  83 */         PartPose.m_171423_(0.0F, -10.6796F, 6.8743F, -0.3655F, 0.147F, 0.3655F));
/*  84 */     PartDefinition cube_r12 = bone.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.7336F, -3.3394F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  85 */         PartPose.m_171423_(0.0F, -10.6796F, 6.8743F, -0.3655F, -0.147F, -0.3655F));
/*  86 */     PartDefinition cube_r13 = bone.m_171599_("cube_r13", 
/*  87 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.25F, -2.75F, -3.25F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-2.25F, -2.75F, -1.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  88 */         PartPose.m_171423_(3.6913F, -13.4891F, -2.6272F, -1.3086F, 1.4193F, -1.3244F));
/*  89 */     PartDefinition cube_r14 = bone.m_171599_("cube_r14", 
/*  90 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(1.25F, -2.75F, -3.25F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(1.25F, -2.75F, -1.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  91 */         PartPose.m_171423_(-3.6913F, -13.4891F, -2.6272F, -1.3086F, -1.4193F, 1.3244F));
/*  92 */     PartDefinition cube_r15 = bone.m_171599_("cube_r15", 
/*  93 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -2.25F, 2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-5.0F, -2.25F, 0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  94 */         PartPose.m_171423_(-3.6913F, -13.4891F, 2.1272F, -1.5398F, 0.9314F, -1.5091F));
/*  95 */     PartDefinition cube_r16 = bone.m_171599_("cube_r16", 
/*  96 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(4.0F, -2.25F, 2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(4.0F, -2.25F, 0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  97 */         PartPose.m_171423_(3.6913F, -13.4891F, 2.1272F, -1.5398F, -0.9314F, 1.5091F));
/*  98 */     PartDefinition cube_r17 = bone.m_171599_("cube_r17", 
/*  99 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.7336F, -3.3394F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(2.7336F, -3.3394F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 100 */         PartPose.m_171423_(0.0F, -12.6796F, 2.8743F, -0.3655F, 0.147F, 0.3655F));
/* 101 */     PartDefinition bone2 = bone.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -5.1356F, -3.7542F));
/* 102 */     PartDefinition cube_r18 = bone2.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(2, 21).m_171488_(-2.0F, -2.0F, -5.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 103 */         PartPose.m_171423_(-2.0F, -0.7654F, 9.1491F, 0.3927F, 0.0F, 0.0F));
/* 104 */     PartDefinition cube_r19 = bone2.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171488_(-2.0F, -2.0F, -5.0F, 8.0F, 5.0F, 8.0F, new CubeDeformation(0.05F)), 
/* 105 */         PartPose.m_171423_(-2.0F, 0.0F, 4.0F, -0.3927F, 0.0F, 0.0F));
/* 106 */     PartDefinition head = partdefinition.m_171599_("head", 
/* 107 */         CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.05F)).m_171514_(24, 21).m_171488_(-1.5F, -1.0F, -1.9F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 108 */         PartPose.m_171419_(0.0F, 17.0F, -5.0F));
/* 109 */     PartDefinition cube_r20 = head.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(8, 15).m_171480_().m_171488_(-2.25F, 0.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 110 */         PartPose.m_171423_(-0.3827F, -2.0566F, -1.4651F, -0.7171F, 0.2377F, -0.0212F));
/* 111 */     PartDefinition cube_r21 = head.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(8, 15).m_171488_(0.25F, 0.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.1F)), 
/* 112 */         PartPose.m_171423_(0.3827F, -2.0566F, -1.4651F, -0.7171F, -0.2377F, 0.0212F));
/* 113 */     PartDefinition cube_r22 = head.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-2.25F, 0.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 114 */         PartPose.m_171423_(0.0F, -0.75F, 0.0F, -0.7171F, 0.2377F, -0.0212F));
/* 115 */     PartDefinition cube_r23 = head.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(0.25F, 0.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 116 */         PartPose.m_171423_(0.0F, -0.75F, 0.0F, -0.7171F, -0.2377F, 0.0212F));
/* 117 */     PartDefinition cube_r24 = head.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 118 */         PartPose.m_171423_(-0.9176F, 0.0F, 0.6131F, 0.0F, 1.1781F, 0.0F));
/* 119 */     PartDefinition cube_r25 = head.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 120 */         PartPose.m_171423_(0.9176F, 0.0F, 0.6131F, 0.0F, -1.1781F, 0.0F));
/* 121 */     PartDefinition cube_r26 = head.m_171599_("cube_r26", 
/* 122 */         CubeListBuilder.m_171558_().m_171514_(24, 11).m_171480_().m_171488_(0.0F, -6.5F, -4.75F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.55F)).m_171555_(false).m_171514_(24, 11).m_171488_(-1.0F, -6.5F, -4.75F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.55F)), 
/* 123 */         PartPose.m_171423_(0.0F, -0.9405F, 0.6285F, -0.3054F, 0.0F, 0.0F));
/* 124 */     PartDefinition cube_r27 = head.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.05F)), 
/* 125 */         PartPose.m_171423_(0.0F, -0.9405F, 0.6285F, 0.3927F, 0.0F, 0.0F));
/* 126 */     PartDefinition cube_r28 = head.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(24, 21).m_171488_(-0.4451F, -0.7354F, -0.623F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 127 */         PartPose.m_171423_(0.0F, 1.9707F, -1.1F, 0.1253F, -0.2665F, 0.3626F));
/* 128 */     PartDefinition cube_r29 = head.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(24, 21).m_171488_(-1.5549F, -0.7354F, -0.623F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 129 */         PartPose.m_171423_(-0.4F, 2.0707F, -1.1F, 0.1806F, 0.2331F, -0.14F));
/* 130 */     PartDefinition cube_r30 = head.m_171599_("cube_r30", CubeListBuilder.m_171558_().m_171514_(24, 21).m_171488_(0.5549F, -0.7354F, -0.623F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 131 */         PartPose.m_171423_(0.4F, 2.0707F, -1.1F, 0.1806F, -0.2331F, 0.14F));
/* 132 */     PartDefinition cube_r31 = head.m_171599_("cube_r31", CubeListBuilder.m_171558_().m_171514_(24, 21).m_171488_(-1.5549F, -0.7354F, -0.623F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 133 */         PartPose.m_171423_(0.0F, 1.9707F, -1.1F, 0.1253F, 0.2665F, -0.3626F));
/* 134 */     PartDefinition cube_r32 = head.m_171599_("cube_r32", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.05F)), 
/* 135 */         PartPose.m_171423_(0.0F, 1.8644F, 1.2458F, -0.3927F, 0.0F, 0.0F));
/* 136 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.0F, 19.0F, -4.25F));
/* 137 */     PartDefinition cube_r33 = left_arm.m_171599_("cube_r33", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171488_(-1.0F, -2.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 138 */         PartPose.m_171423_(-0.4709F, 2.9841F, -0.1698F, 2.4208F, -0.2331F, -2.4621F));
/* 139 */     PartDefinition cube_r34 = left_arm.m_171599_("cube_r34", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171488_(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 140 */         PartPose.m_171423_(0.0F, -1.0F, 0.25F, -2.3166F, -1.0228F, 2.3957F));
/* 141 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.0F, 19.5F, -0.75F));
/* 142 */     PartDefinition cube_r35 = left_leg.m_171599_("cube_r35", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171488_(-1.435F, -1.3293F, -0.565F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 143 */         PartPose.m_171423_(1.6762F, 1.336F, 0.0679F, 3.0894F, 0.9309F, 3.0727F));
/* 144 */     PartDefinition cube_r36 = left_leg.m_171599_("cube_r36", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171488_(-1.8462F, -3.0164F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 145 */         PartPose.m_171423_(1.6762F, 1.336F, 0.0679F, 2.9946F, 0.0269F, 1.9323F));
/* 146 */     PartDefinition left_leg2 = partdefinition.m_171599_("left_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.0F, 19.5F, 4.25F));
/* 147 */     PartDefinition cube_r37 = left_leg2.m_171599_("cube_r37", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171488_(-1.435F, -1.3293F, -0.565F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 148 */         PartPose.m_171423_(1.6762F, 1.336F, 0.0679F, 3.0894F, 0.9309F, 3.0727F));
/* 149 */     PartDefinition cube_r38 = left_leg2.m_171599_("cube_r38", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171488_(-1.8462F, -3.0164F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 150 */         PartPose.m_171423_(1.6762F, 1.336F, 0.0679F, 2.9946F, 0.0269F, 1.9323F));
/* 151 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.0F, 19.0F, -4.25F));
/* 152 */     PartDefinition cube_r39 = right_arm.m_171599_("cube_r39", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171480_().m_171488_(-1.0F, -2.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F)).m_171555_(false), 
/* 153 */         PartPose.m_171423_(0.4709F, 2.9841F, -0.1698F, 2.4208F, 0.2331F, 2.4621F));
/* 154 */     PartDefinition cube_r40 = right_arm.m_171599_("cube_r40", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171480_().m_171488_(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 155 */         PartPose.m_171423_(0.0F, -1.0F, 0.25F, -2.3166F, 1.0228F, -2.3957F));
/* 156 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.0F, 19.5F, -0.75F));
/* 157 */     PartDefinition cube_r41 = right_leg.m_171599_("cube_r41", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171480_().m_171488_(-0.565F, -1.3293F, -0.565F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F)).m_171555_(false), 
/* 158 */         PartPose.m_171423_(-1.6762F, 1.336F, 0.0679F, 3.0894F, -0.9309F, -3.0727F));
/* 159 */     PartDefinition cube_r42 = right_leg.m_171599_("cube_r42", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171480_().m_171488_(-0.1538F, -3.0164F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 160 */         PartPose.m_171423_(-1.6762F, 1.336F, 0.0679F, 2.9946F, -0.0269F, -1.9323F));
/* 161 */     PartDefinition right_leg2 = partdefinition.m_171599_("right_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.0F, 19.5F, 4.25F));
/* 162 */     PartDefinition cube_r43 = right_leg2.m_171599_("cube_r43", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171480_().m_171488_(-0.565F, -1.3293F, -0.565F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F)).m_171555_(false), 
/* 163 */         PartPose.m_171423_(-1.6762F, 1.336F, 0.0679F, 3.0894F, -0.9309F, -3.0727F));
/* 164 */     PartDefinition cube_r44 = right_leg2.m_171599_("cube_r44", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171480_().m_171488_(-0.1538F, -3.0164F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 165 */         PartPose.m_171423_(-1.6762F, 1.336F, 0.0679F, 2.9946F, -0.0269F, -1.9323F));
/* 166 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 171 */     this.bone.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 172 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 173 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 174 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 175 */     this.left_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 176 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 177 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 178 */     this.right_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 182 */     this.head.f_104204_ = netHeadYaw / 57.295776F;
/* 183 */     this.head.f_104203_ = headPitch / 57.295776F;
/* 184 */     this.right_leg2.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 185 */     this.left_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 186 */     this.right_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 187 */     this.left_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 188 */     this.right_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 189 */     this.left_leg2.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_22.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */