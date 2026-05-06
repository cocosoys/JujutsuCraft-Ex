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
/*     */ public class Modelcursedspirit3_21<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_21"), "main");
/*     */   public final ModelPart body;
/*     */   public final ModelPart left_leg;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart right_leg2;
/*     */   public final ModelPart left_leg2;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart head;
/*     */   
/*     */   public Modelcursedspirit3_21(ModelPart root) {
/*  36 */     this.body = root.m_171324_("body");
/*  37 */     this.left_leg = root.m_171324_("left_leg");
/*  38 */     this.right_leg = root.m_171324_("right_leg");
/*  39 */     this.right_leg2 = root.m_171324_("right_leg2");
/*  40 */     this.left_leg2 = root.m_171324_("left_leg2");
/*  41 */     this.left_arm = root.m_171324_("left_arm");
/*  42 */     this.right_arm = root.m_171324_("right_arm");
/*  43 */     this.head = root.m_171324_("head");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  47 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  48 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  49 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(40, 48).m_171488_(-4.0F, -17.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(1.0F)), PartPose.m_171419_(0.0F, 12.0F, -7.0F));
/*  50 */     PartDefinition cube_r1 = body.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(-5.0F, -6.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  51 */         PartPose.m_171423_(3.0F, -5.6391F, 27.6136F, 2.0508F, 0.0F, 0.0F));
/*  52 */     PartDefinition cube_r2 = body.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-5.0F, -6.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.8F)), 
/*  53 */         PartPose.m_171423_(1.0F, -1.6391F, 15.6136F, 1.6581F, 0.0F, 0.0F));
/*  54 */     PartDefinition cube_r3 = body.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-5.0F, -6.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.75F)), 
/*  55 */         PartPose.m_171423_(1.0F, -1.2455F, 21.2706F, 1.5272F, 0.0F, 0.0F));
/*  56 */     PartDefinition cube_r4 = body.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-5.0F, -6.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.9F)), 
/*  57 */         PartPose.m_171423_(1.0F, -1.2455F, 7.7706F, 1.3526F, 0.0F, 0.0F));
/*  58 */     PartDefinition cube_r5 = body.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -6.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.925F)), 
/*  59 */         PartPose.m_171423_(1.0F, -3.2455F, 16.2706F, 1.5272F, 0.0F, 0.0F));
/*  60 */     PartDefinition cube_r6 = body.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -6.0F, -2.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(0.8F)), 
/*  61 */         PartPose.m_171423_(1.0F, -1.3891F, 23.8636F, 1.2654F, 0.0F, 0.0F));
/*  62 */     PartDefinition cube_r7 = body.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -6.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.95F)), 
/*  63 */         PartPose.m_171423_(1.0F, -3.3891F, 7.8636F, 1.6581F, 0.0F, 0.0F));
/*  64 */     PartDefinition cube_r8 = body.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(40, 56).m_171488_(-4.0F, -6.0F, -2.0F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.8F)), 
/*  65 */         PartPose.m_171423_(0.0F, -0.6716F, 3.5711F, 0.6981F, 0.0F, 0.0F));
/*  66 */     PartDefinition cube_r9 = body.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(40, 52).m_171480_().m_171488_(2.0F, -6.0F, -2.0F, 2.0F, 8.0F, 4.0F, new CubeDeformation(0.9F)).m_171555_(false), 
/*  67 */         PartPose.m_171423_(-6.9406F, -9.6194F, 0.0F, 0.0F, 0.0F, -0.3927F));
/*  68 */     PartDefinition cube_r10 = body.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(40, 52).m_171488_(-4.0F, -6.0F, -2.0F, 2.0F, 8.0F, 4.0F, new CubeDeformation(0.9F)), 
/*  69 */         PartPose.m_171423_(6.9406F, -9.6194F, 0.0F, 0.0F, 0.0F, 0.3927F));
/*  70 */     PartDefinition cube_r11 = body.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(40, 48).m_171488_(-4.0F, -6.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.9F)), 
/*  71 */         PartPose.m_171423_(0.0F, -10.6683F, 2.3393F, 0.3054F, 0.0F, 0.0F));
/*  72 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(5.0F, 8.0F, -3.0F));
/*  73 */     PartDefinition cube_r12 = left_leg.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171480_().m_171488_(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/*  74 */         PartPose.m_171423_(5.0577F, 9.1299F, 0.0F, -0.7854F, 0.0F, 1.7453F));
/*  75 */     PartDefinition cube_r13 = left_leg.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(44, 44).m_171488_(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.7F)), 
/*  76 */         PartPose.m_171423_(2.5834F, 1.9598F, 0.0F, -0.7854F, 0.0F, 1.1781F));
/*  77 */     PartDefinition cube_r14 = left_leg.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(44, 44).m_171488_(-1.0F, -1.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  78 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.3927F));
/*  79 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-5.0F, 8.0F, -3.0F));
/*  80 */     PartDefinition cube_r15 = right_leg.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171488_(-3.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.45F)), 
/*  81 */         PartPose.m_171423_(-4.3631F, 13.0691F, 0.0F, -0.7854F, 0.0F, -1.7453F));
/*  82 */     PartDefinition cube_r16 = right_leg.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(44, 44).m_171488_(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.7F)), 
/*  83 */         PartPose.m_171423_(-2.5834F, 1.9598F, 0.0F, -0.7854F, 0.0F, -1.1781F));
/*  84 */     PartDefinition cube_r17 = right_leg.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(44, 44).m_171488_(-4.0F, -1.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  85 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, -0.3927F));
/*  86 */     PartDefinition right_leg2 = partdefinition.m_171599_("right_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-5.0F, 8.0F, 8.0F));
/*  87 */     PartDefinition cube_r18 = right_leg2.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171488_(-3.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.45F)), 
/*  88 */         PartPose.m_171423_(-4.3631F, 13.0691F, 0.0F, -0.7854F, 0.0F, -1.7453F));
/*  89 */     PartDefinition cube_r19 = right_leg2.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(44, 44).m_171488_(-7.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.7F)), 
/*  90 */         PartPose.m_171423_(-2.5834F, 1.9598F, 0.0F, -0.7854F, 0.0F, -1.1781F));
/*  91 */     PartDefinition cube_r20 = right_leg2.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(44, 44).m_171488_(-4.0F, -1.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  92 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, -0.3927F));
/*  93 */     PartDefinition left_leg2 = partdefinition.m_171599_("left_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(5.0F, 8.0F, 8.0F));
/*  94 */     PartDefinition cube_r21 = left_leg2.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171480_().m_171488_(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/*  95 */         PartPose.m_171423_(5.0577F, 9.1299F, 0.0F, -0.7854F, 0.0F, 1.7453F));
/*  96 */     PartDefinition cube_r22 = left_leg2.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(44, 44).m_171488_(-1.0F, -1.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.7F)), 
/*  97 */         PartPose.m_171423_(2.5834F, 1.9598F, 0.0F, -0.7854F, 0.0F, 1.1781F));
/*  98 */     PartDefinition cube_r23 = left_leg2.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(44, 44).m_171488_(-1.0F, -1.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  99 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.3927F));
/* 100 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(6.0F, -4.0F, -7.5F));
/* 101 */     PartDefinition cube_r24 = left_arm.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(41, 48).m_171480_().m_171488_(-2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 102 */         PartPose.m_171423_(1.0F, 1.0F, -0.5F, 0.0F, 0.0F, -0.1745F));
/* 103 */     PartDefinition cube_r25 = left_arm.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(42, 48).m_171480_().m_171488_(-2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 104 */         PartPose.m_171423_(2.7663F, 12.216F, -0.5F, 0.0F, 0.0F, 0.1309F));
/* 105 */     PartDefinition cube_r26 = left_arm.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171480_().m_171488_(1.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 106 */         PartPose.m_171423_(-1.3953F, 26.4116F, 0.5F, -0.7854F, 0.0F, 2.9234F));
/* 107 */     PartDefinition cube_r27 = left_arm.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171480_().m_171488_(1.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 108 */         PartPose.m_171423_(0.4726F, 24.414F, 0.5F, -0.7854F, 0.0F, 2.5307F));
/* 109 */     PartDefinition cube_r28 = left_arm.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171480_().m_171488_(1.0F, -1.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 110 */         PartPose.m_171423_(2.5577F, 20.1299F, 0.5F, -0.7854F, 0.0F, 2.138F));
/* 111 */     PartDefinition cube_r29 = left_arm.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(0, 49).m_171488_(-1.0F, -2.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.14F)), 
/* 112 */         PartPose.m_171423_(0.0F, 0.75F, -0.5F, -0.7854F, 0.0F, 0.3927F));
/* 113 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-6.0F, -4.0F, -7.5F));
/* 114 */     PartDefinition cube_r30 = right_arm.m_171599_("cube_r30", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171488_(-6.0F, -1.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.5F)), 
/* 115 */         PartPose.m_171423_(-2.5577F, 20.1299F, 0.5F, -0.7854F, 0.0F, -2.138F));
/* 116 */     PartDefinition cube_r31 = right_arm.m_171599_("cube_r31", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171488_(-4.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)), 
/* 117 */         PartPose.m_171423_(-0.4726F, 24.414F, 0.5F, -0.7854F, 0.0F, -2.5307F));
/* 118 */     PartDefinition cube_r32 = right_arm.m_171599_("cube_r32", CubeListBuilder.m_171558_().m_171514_(0, 45).m_171488_(-4.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 119 */         PartPose.m_171423_(1.3953F, 26.4116F, 0.5F, -0.7854F, 0.0F, -2.9234F));
/* 120 */     PartDefinition cube_r33 = right_arm.m_171599_("cube_r33", CubeListBuilder.m_171558_().m_171514_(0, 49).m_171488_(-2.0F, -2.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.14F)), 
/* 121 */         PartPose.m_171423_(0.0F, 0.75F, -0.5F, -0.7854F, 0.0F, -0.3927F));
/* 122 */     PartDefinition cube_r34 = right_arm.m_171599_("cube_r34", CubeListBuilder.m_171558_().m_171514_(42, 48).m_171488_(-2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(-0.1F)), 
/* 123 */         PartPose.m_171423_(-2.7663F, 12.216F, -0.5F, 0.0F, 0.0F, -0.1309F));
/* 124 */     PartDefinition cube_r35 = right_arm.m_171599_("cube_r35", CubeListBuilder.m_171558_().m_171514_(41, 48).m_171488_(-2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 125 */         PartPose.m_171423_(-1.0F, 1.0F, -0.5F, 0.0F, 0.0F, 0.1745F));
/* 126 */     PartDefinition head = partdefinition.m_171599_("head", 
/* 127 */         CubeListBuilder.m_171558_().m_171514_(1, 11).m_171488_(-2.7055F, -5.75F, -3.0F, 6.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(1, 14).m_171488_(-3.0F, -3.75F, -2.0F, 7.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(22, 11)
/* 128 */         .m_171488_(-3.0F, 1.0F, -4.1F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(22, 11).m_171488_(-3.0F, -0.25F, -3.75F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(0, 21)
/* 129 */         .m_171488_(-3.0F, -0.75F, -4.0F, 6.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)).m_171514_(0, 25).m_171488_(-3.0F, 0.25F, -4.0F, 6.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)), 
/* 130 */         PartPose.m_171419_(-0.2945F, -6.0F, -7.0F));
/* 131 */     PartDefinition cube_r36 = head.m_171599_("cube_r36", CubeListBuilder.m_171558_().m_171514_(1, 11).m_171488_(-4.0F, -5.0F, -4.0F, 5.0F, 2.0F, 8.0F, new CubeDeformation(-0.15F)), 
/* 132 */         PartPose.m_171423_(-4.0177F, 4.4903F, -0.5F, 0.0F, 0.0F, 0.7854F));
/* 133 */     PartDefinition cube_r37 = head.m_171599_("cube_r37", CubeListBuilder.m_171558_().m_171514_(0, 11).m_171488_(-3.0F, -5.0F, -4.0F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.175F)), 
/* 134 */         PartPose.m_171423_(0.0177F, 2.4903F, -0.5F, 0.0F, 0.0F, -0.7854F));
/* 135 */     PartDefinition cube_r38 = head.m_171599_("cube_r38", CubeListBuilder.m_171558_().m_171514_(0, 11).m_171488_(-4.0F, -5.0F, -3.0F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-0.15F)), 
/* 136 */         PartPose.m_171423_(-0.0177F, 2.4903F, -1.3F, 0.0F, 0.0F, 0.7854F));
/* 137 */     PartDefinition cube_r39 = head.m_171599_("cube_r39", CubeListBuilder.m_171558_().m_171514_(0, 11).m_171488_(-3.5F, -0.5429F, -1.6893F, 7.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 138 */         PartPose.m_171423_(3.9948F, -1.2758F, -0.2718F, 0.0F, 1.5708F, 0.3927F));
/* 139 */     PartDefinition cube_r40 = head.m_171599_("cube_r40", CubeListBuilder.m_171558_().m_171514_(0, 11).m_171480_().m_171488_(-2.5F, -4.4571F, -0.6893F, 5.0F, 8.0F, 2.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/* 140 */         PartPose.m_171423_(3.9948F, -1.2758F, -0.2718F, 0.0F, 1.5708F, -0.3927F));
/* 141 */     PartDefinition cube_r41 = head.m_171599_("cube_r41", CubeListBuilder.m_171558_().m_171514_(0, 11).m_171488_(-3.5F, -4.4571F, -0.6893F, 6.0F, 8.0F, 2.0F, new CubeDeformation(-0.01F)), 
/* 142 */         PartPose.m_171423_(-2.9948F, -1.2758F, -0.2718F, 0.0F, -1.5708F, 0.3927F));
/* 143 */     PartDefinition cube_r42 = head.m_171599_("cube_r42", CubeListBuilder.m_171558_().m_171514_(0, 11).m_171488_(-3.5F, -2.5F, -0.5F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 144 */         PartPose.m_171423_(0.0F, 0.8425F, 2.723F, -0.3927F, 0.0F, 0.0F));
/* 145 */     PartDefinition cube_r43 = head.m_171599_("cube_r43", CubeListBuilder.m_171558_().m_171514_(1, 11).m_171488_(-2.5F, -2.5F, -0.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 146 */         PartPose.m_171423_(0.0F, -3.3942F, 2.723F, 0.3927F, 0.0F, 0.0F));
/* 147 */     PartDefinition cube_r44 = head.m_171599_("cube_r44", CubeListBuilder.m_171558_().m_171514_(1, 11).m_171488_(-2.5F, -2.5F, -0.5F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 148 */         PartPose.m_171423_(0.0F, -3.3942F, -3.723F, -0.3927F, 0.0F, 0.0F));
/* 149 */     PartDefinition cube_r45 = head.m_171599_("cube_r45", CubeListBuilder.m_171558_().m_171514_(0, 11).m_171488_(-3.0F, -5.0F, -4.0F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 150 */         PartPose.m_171423_(-0.5F, 4.5F, 1.25F, 0.3927F, 0.0F, 0.0F));
/* 151 */     PartDefinition cube_r46 = head.m_171599_("cube_r46", CubeListBuilder.m_171558_().m_171514_(56, 25).m_171488_(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 152 */         PartPose.m_171423_(2.6774F, -3.2362F, -2.5239F, -0.2222F, 0.0376F, -0.6077F));
/* 153 */     PartDefinition cube_r47 = head.m_171599_("cube_r47", CubeListBuilder.m_171558_().m_171514_(1, 11).m_171488_(-3.0F, -2.0F, -4.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 154 */         PartPose.m_171423_(0.0F, -0.5F, -0.5F, 0.0F, 0.0F, -0.1745F));
/* 155 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 160 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 161 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 162 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 163 */     this.right_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 164 */     this.left_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 165 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 166 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 167 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 171 */     this.head.f_104204_ = netHeadYaw / 57.295776F;
/* 172 */     this.head.f_104203_ = headPitch / 57.295776F;
/* 173 */     this.right_leg2.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 174 */     this.left_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 175 */     this.right_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 176 */     this.right_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 177 */     this.left_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 178 */     this.left_leg2.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_21.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */