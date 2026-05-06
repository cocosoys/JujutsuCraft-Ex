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
/*     */ public class Modelclothes_decisive_battle<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_decisive_battle"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart steve;
/*     */   
/*     */   public Modelclothes_decisive_battle(ModelPart root) {
/*  32 */     this.head = root.m_171324_("head");
/*  33 */     this.body = root.m_171324_("body");
/*  34 */     this.right_arm = root.m_171324_("right_arm");
/*  35 */     this.left_arm = root.m_171324_("left_arm");
/*  36 */     this.steve = root.m_171324_("steve");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  40 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  41 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  42 */     PartDefinition head = partdefinition.m_171599_("head", 
/*  43 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(32, 55).m_171480_().m_171488_(-4.5F, -0.6541F, -3.0F, 9.0F, 3.0F, 6.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  44 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  45 */     PartDefinition head_r1 = head.m_171599_("head_r1", CubeListBuilder.m_171558_().m_171514_(37, 60).m_171480_().m_171488_(-2.5F, -2.7411F, 2.4962F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  46 */         PartPose.m_171423_(-1.5F, 0.0689F, -0.5F, -0.3927F, -1.5708F, 0.0F));
/*  47 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(37, 60).m_171480_().m_171488_(-2.5F, -2.7411F, -3.4962F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  48 */         PartPose.m_171423_(1.5F, 0.0689F, -0.5F, 0.3927F, -1.5708F, 0.0F));
/*  49 */     PartDefinition head_r3 = head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(37, 60).m_171480_().m_171488_(-4.5F, -1.3F, -0.3F, 9.0F, 3.0F, 1.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  50 */         PartPose.m_171423_(0.0F, -0.1541F, 3.2272F, -0.3927F, 0.0F, 0.0F));
/*  51 */     PartDefinition head_r4 = head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(37, 60).m_171480_().m_171488_(-4.5F, -0.3F, -0.7F, 9.0F, 2.0F, 1.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  52 */         PartPose.m_171423_(0.0F, -0.1541F, -3.2272F, 0.3927F, 0.0F, 0.0F));
/*  53 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(32, 0).m_171480_().m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.251F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  54 */     PartDefinition Body_r1 = body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-0.5F, -1.5F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  55 */         PartPose.m_171423_(-3.8057F, 13.5098F, -2.3311F, -0.121F, 0.05F, 0.3897F));
/*  56 */     PartDefinition Body_r2 = body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171480_().m_171488_(-0.5F, -4.4F, -0.1F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  57 */         PartPose.m_171423_(-4.9736F, 13.6497F, -2.0086F, -3.0183F, -0.7601F, -2.953F));
/*  58 */     PartDefinition Body_r3 = body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171480_().m_171488_(-1.5F, -3.5F, 0.0F, 3.0F, 7.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  59 */         PartPose.m_171423_(-4.8981F, 12.2775F, 0.0F, 0.0F, 1.5708F, 0.2182F));
/*  60 */     PartDefinition Body_r4 = body.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171480_().m_171488_(-1.0F, -4.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  61 */         PartPose.m_171423_(-4.416F, 13.4251F, 2.34F, 3.0183F, 0.7601F, -3.0839F));
/*  62 */     PartDefinition Body_r5 = body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171480_().m_171488_(0.0F, -3.0F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  63 */         PartPose.m_171423_(-2.0844F, 15.2159F, 4.4432F, 2.8328F, 0.3669F, 3.125F));
/*  64 */     PartDefinition Body_r6 = body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171480_().m_171488_(-0.5F, -3.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  65 */         PartPose.m_171423_(-2.1346F, 6.4371F, 2.4674F, 3.0073F, 0.3669F, 3.125F));
/*  66 */     PartDefinition Body_r7 = body.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171480_().m_171488_(-0.5F, -3.5F, 0.0F, 2.0F, 5.0F, 0.0F, new CubeDeformation(0.151F)).m_171555_(false), 
/*  67 */         PartPose.m_171423_(-2.1346F, 11.4371F, 3.4674F, 3.0073F, 0.3669F, 3.125F));
/*  68 */     PartDefinition Body_r8 = body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-1.5F, -3.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  69 */         PartPose.m_171423_(2.1346F, 6.4371F, 2.4674F, 3.0073F, -0.3669F, -3.125F));
/*  70 */     PartDefinition Body_r9 = body.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-2.0F, -5.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  71 */         PartPose.m_171423_(0.0F, 7.9337F, 2.7813F, 0.1745F, 0.0F, 0.0F));
/*  72 */     PartDefinition Body_r10 = body.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  73 */         PartPose.m_171423_(0.0F, 12.9337F, 3.7813F, 0.1745F, 0.0F, 0.0F));
/*  74 */     PartDefinition Body_r11 = body.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-1.5F, -3.5F, 0.0F, 2.0F, 5.0F, 0.0F, new CubeDeformation(0.151F)), 
/*  75 */         PartPose.m_171423_(2.1346F, 11.4371F, 3.4674F, 3.0073F, -0.3669F, -3.125F));
/*  76 */     PartDefinition Body_r12 = body.m_171599_("Body_r12", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-2.0F, 1.0F, -0.3F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  77 */         PartPose.m_171423_(0.0F, 10.7904F, 3.2925F, 0.3491F, 0.0F, 0.0F));
/*  78 */     PartDefinition Body_r13 = body.m_171599_("Body_r13", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171480_().m_171488_(-0.5F, -1.5F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  79 */         PartPose.m_171423_(3.8057F, 13.5098F, -2.3311F, -0.121F, -0.05F, -0.3897F));
/*  80 */     PartDefinition Body_r14 = body.m_171599_("Body_r14", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-2.0F, -3.0F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  81 */         PartPose.m_171423_(2.0844F, 15.2159F, 4.4432F, 2.8328F, -0.3669F, -3.125F));
/*  82 */     PartDefinition Body_r15 = body.m_171599_("Body_r15", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-1.0F, -4.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  83 */         PartPose.m_171423_(4.416F, 13.4251F, 2.34F, 3.0183F, -0.7601F, 3.0839F));
/*  84 */     PartDefinition Body_r16 = body.m_171599_("Body_r16", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-0.5F, -4.4F, -0.1F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  85 */         PartPose.m_171423_(4.9736F, 13.6497F, -2.0086F, -3.0183F, 0.7601F, 2.953F));
/*  86 */     PartDefinition Body_r17 = body.m_171599_("Body_r17", CubeListBuilder.m_171558_().m_171514_(50, 24).m_171488_(-1.5F, -3.5F, 0.0F, 3.0F, 7.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  87 */         PartPose.m_171423_(4.8981F, 12.2775F, 0.0F, 0.0F, -1.5708F, -0.2182F));
/*  88 */     PartDefinition Body_r18 = body.m_171599_("Body_r18", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171488_(-1.7F, -2.9F, 0.4F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)), 
/*  89 */         PartPose.m_171423_(1.8F, 6.5F, -2.5F, 0.0F, -0.3927F, -0.3927F));
/*  90 */     PartDefinition Body_r19 = body.m_171599_("Body_r19", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171480_().m_171488_(-0.3F, -2.9F, 0.4F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)).m_171555_(false), 
/*  91 */         PartPose.m_171423_(-1.8F, 6.5F, -2.5F, 0.0F, 0.3927F, 0.3927F));
/*  92 */     PartDefinition Body_r20 = body.m_171599_("Body_r20", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171488_(-1.5F, 0.0F, 0.0F, 3.0F, 0.0F, 0.0F, new CubeDeformation(0.2F)), PartPose.m_171423_(1.5F, 4.7F, -2.0F, 0.0F, 0.0F, -0.2618F));
/*  93 */     PartDefinition Body_r21 = body.m_171599_("Body_r21", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171480_().m_171488_(-1.5F, 0.0F, 0.0F, 3.0F, 0.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  94 */         PartPose.m_171423_(-1.5F, 4.7F, -2.0F, 0.0F, 0.0F, 0.2618F));
/*  95 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", 
/*  96 */         CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(32, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.251F)), 
/*  97 */         PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/*  98 */     PartDefinition right_arm_r1 = right_arm.m_171599_("right_arm_r1", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-1.0F, -3.135F, 1.6701F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)), 
/*  99 */         PartPose.m_171423_(-1.0F, 2.1661F, 0.0F, 0.1745F, 0.7854F, 0.0F));
/* 100 */     PartDefinition right_arm_r2 = right_arm.m_171599_("right_arm_r2", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-1.0F, -3.135F, -2.6701F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 101 */         PartPose.m_171423_(-1.0F, 2.1661F, 0.0F, -0.1745F, -0.7854F, 0.0F));
/* 102 */     PartDefinition right_arm_r3 = right_arm.m_171599_("right_arm_r3", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(-1.0F, -3.135F, 1.6701F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 103 */         PartPose.m_171423_(-1.0F, 2.1661F, 0.0F, 0.1745F, -0.7854F, 0.0F));
/* 104 */     PartDefinition right_arm_r4 = right_arm.m_171599_("right_arm_r4", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(-1.0F, -3.135F, -2.6701F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 105 */         PartPose.m_171423_(-1.0F, 2.1661F, 0.0F, -0.1745F, 0.7854F, 0.0F));
/* 106 */     PartDefinition right_arm_r5 = right_arm.m_171599_("right_arm_r5", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(-1.5F, -4.135F, -2.5701F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 107 */         PartPose.m_171423_(-1.0F, 2.6661F, 0.0F, 0.0F, 1.5708F, 0.1745F));
/* 108 */     PartDefinition right_arm_r6 = right_arm.m_171599_("right_arm_r6", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(-1.5F, -4.5F, -0.5F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 109 */         PartPose.m_171423_(-1.0F, 2.6661F, 2.102F, 0.1745F, 0.0F, 0.0F));
/* 110 */     PartDefinition right_arm_r7 = right_arm.m_171599_("right_arm_r7", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(-1.5F, -2.229F, -1.9647F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(-1.0F, 5.701F, 0.0F, 0.6981F, 1.5708F, 0.0F));
/* 112 */     PartDefinition right_arm_r8 = right_arm.m_171599_("right_arm_r8", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(-1.5F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 113 */         PartPose.m_171423_(-1.0F, 5.701F, 1.912F, -0.6981F, 0.0F, 0.0F));
/* 114 */     PartDefinition right_arm_r9 = right_arm.m_171599_("right_arm_r9", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(-1.5F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 115 */         PartPose.m_171423_(-1.0F, 5.701F, -1.912F, 0.6981F, 0.0F, 0.0F));
/* 116 */     PartDefinition right_arm_r10 = right_arm.m_171599_("right_arm_r10", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(0.5F, -4.0F, 0.5F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(-3.0F, 2.0F, -3.0F, -0.1745F, 0.0F, 0.0F));
/* 118 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(32, 16).m_171480_()
/* 119 */         .m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.251F)).m_171555_(false), PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 120 */     PartDefinition left_arm_r1 = left_arm.m_171599_("left_arm_r1", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(-1.0F, -3.135F, 1.6701F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(1.0F, 2.1661F, 0.0F, 0.1745F, -0.7854F, 0.0F));
/* 122 */     PartDefinition left_arm_r2 = left_arm.m_171599_("left_arm_r2", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171480_().m_171488_(-1.0F, -3.135F, -2.6701F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 123 */         PartPose.m_171423_(1.0F, 2.1661F, 0.0F, -0.1745F, 0.7854F, 0.0F));
/* 124 */     PartDefinition left_arm_r3 = left_arm.m_171599_("left_arm_r3", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-1.0F, -3.135F, 1.6701F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 125 */         PartPose.m_171423_(1.0F, 2.1661F, 0.0F, 0.1745F, 0.7854F, 0.0F));
/* 126 */     PartDefinition left_arm_r4 = left_arm.m_171599_("left_arm_r4", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-1.0F, -3.135F, -2.6701F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 127 */         PartPose.m_171423_(1.0F, 2.1661F, 0.0F, -0.1745F, -0.7854F, 0.0F));
/* 128 */     PartDefinition left_arm_r5 = left_arm.m_171599_("left_arm_r5", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-1.5F, -4.135F, -2.5701F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 129 */         PartPose.m_171423_(1.0F, 2.6661F, 0.0F, 0.0F, -1.5708F, -0.1745F));
/* 130 */     PartDefinition left_arm_r6 = left_arm.m_171599_("left_arm_r6", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-1.5F, -4.5F, -0.5F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 131 */         PartPose.m_171423_(1.0F, 2.6661F, 2.102F, 0.1745F, 0.0F, 0.0F));
/* 132 */     PartDefinition left_arm_r7 = left_arm.m_171599_("left_arm_r7", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-1.5F, -2.229F, -1.9647F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 133 */         PartPose.m_171423_(1.0F, 5.701F, 0.0F, 0.6981F, -1.5708F, 0.0F));
/* 134 */     PartDefinition left_arm_r8 = left_arm.m_171599_("left_arm_r8", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-1.5F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 135 */         PartPose.m_171423_(1.0F, 5.701F, 1.912F, -0.6981F, 0.0F, 0.0F));
/* 136 */     PartDefinition left_arm_r9 = left_arm.m_171599_("left_arm_r9", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-1.5F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 137 */         PartPose.m_171423_(1.0F, 5.701F, -1.912F, 0.6981F, 0.0F, 0.0F));
/* 138 */     PartDefinition left_arm_r10 = left_arm.m_171599_("left_arm_r10", CubeListBuilder.m_171558_().m_171514_(32, 20).m_171488_(-3.5F, -4.0F, 0.5F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 139 */         PartPose.m_171423_(3.0F, 2.0F, -3.0F, -0.1745F, 0.0F, 0.0F));
/* 140 */     PartDefinition steve = partdefinition.m_171599_("steve", 
/* 141 */         CubeListBuilder.m_171558_().m_171514_(32, 0).m_171488_(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(32, 0).m_171480_().m_171488_(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 142 */         .m_171514_(32, 0).m_171488_(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(32, 0).m_171480_().m_171488_(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(32, 0)
/* 143 */         .m_171488_(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(32, 0).m_171488_(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 144 */         PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 145 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 150 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 151 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 152 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 153 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 154 */     this.steve.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_decisive_battle.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */