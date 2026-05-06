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
/*     */ public class Modelkurourushi<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelkurourushi"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   
/*     */   public Modelkurourushi(ModelPart root) {
/*  33 */     this.head = root.m_171324_("head");
/*  34 */     this.body = root.m_171324_("body");
/*  35 */     this.RightArm = root.m_171324_("RightArm");
/*  36 */     this.LeftArm = root.m_171324_("LeftArm");
/*  37 */     this.RightLeg = root.m_171324_("RightLeg");
/*  38 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  42 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  43 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*     */     
/*  45 */     PartDefinition head = partdefinition.m_171599_("head", 
/*  46 */         CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-3.5F, -6.8042F, -4.6747F, 7.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(0, 32).m_171488_(-3.5F, -7.8042F, -4.2247F, 7.0F, 2.0F, 7.0F, new CubeDeformation(-0.3F))
/*  47 */         .m_171514_(0, 32).m_171488_(-3.0F, -9.0542F, -5.0247F, 6.0F, 2.0F, 7.0F, new CubeDeformation(-0.3F)).m_171514_(0, 32).m_171488_(-4.0F, -4.8042F, -3.5247F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.1F)), 
/*  48 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  49 */     PartDefinition haed_r1 = head.m_171599_("haed_r1", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(1.0F, -1.0F, -3.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(-0.295F)), 
/*  50 */         PartPose.m_171423_(-2.9657F, -5.9776F, -1.0247F, 0.0F, 0.0F, -1.2217F));
/*  51 */     PartDefinition haed_r2 = head.m_171599_("haed_r2", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(-3.0F, -1.0F, -3.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(-0.295F)).m_171555_(false), 
/*  52 */         PartPose.m_171423_(2.9657F, -5.9776F, -1.0247F, 0.0F, 0.0F, 1.2217F));
/*  53 */     PartDefinition haed_r3 = head.m_171599_("haed_r3", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-3.0F, -1.0F, -3.0F, 6.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  54 */         PartPose.m_171423_(0.0F, -6.141F, 2.6505F, -0.9599F, 0.0F, 0.0F));
/*  55 */     PartDefinition haed_r4 = head.m_171599_("haed_r4", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-1.9F, -0.6F, -3.5F, 4.0F, 2.0F, 7.0F, new CubeDeformation(-0.29F)), 
/*  56 */         PartPose.m_171423_(-3.6795F, -5.7293F, -0.5247F, 0.0F, 0.0F, -1.1345F));
/*  57 */     PartDefinition haed_r5 = head.m_171599_("haed_r5", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(-2.1F, -0.6F, -3.5F, 4.0F, 2.0F, 7.0F, new CubeDeformation(-0.29F)).m_171555_(false), 
/*  58 */         PartPose.m_171423_(3.6795F, -5.7293F, -0.5247F, 0.0F, 0.0F, 1.1345F));
/*  59 */     PartDefinition haed_r6 = head.m_171599_("haed_r6", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(-3.5F, 1.5F, -3.5F, 6.0F, 2.0F, 3.0F, new CubeDeformation(-0.31F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(1.8752F, -1.9929F, 6.6506F, -1.2654F, -0.2182F, 1.4399F));
/*  61 */     PartDefinition haed_r7 = head.m_171599_("haed_r7", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-2.5F, 1.5F, -3.5F, 6.0F, 2.0F, 3.0F, new CubeDeformation(-0.31F)), 
/*  62 */         PartPose.m_171423_(-1.8752F, -1.9929F, 6.6506F, -1.2654F, 0.2182F, -1.4399F));
/*  63 */     PartDefinition haed_r8 = head.m_171599_("haed_r8", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-2.5F, -1.0F, -3.5F, 6.0F, 2.0F, 2.0F, new CubeDeformation(-0.32F)), 
/*  64 */         PartPose.m_171423_(-2.1777F, -1.9743F, 4.7909F, -0.7854F, 0.1309F, -1.4399F));
/*  65 */     PartDefinition haed_r9 = head.m_171599_("haed_r9", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(-3.5F, -1.0F, -3.5F, 6.0F, 2.0F, 2.0F, new CubeDeformation(-0.32F)).m_171555_(false), 
/*  66 */         PartPose.m_171423_(2.1777F, -1.9743F, 4.7909F, -0.7854F, -0.1309F, 1.4399F));
/*  67 */     PartDefinition haed_r10 = head.m_171599_("haed_r10", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(2.0F, -12.0F, -1.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.11F)).m_171555_(false), 
/*  68 */         PartPose.m_171423_(-5.4956F, 7.1958F, -0.7484F, -0.0436F, 0.7854F, 0.0F));
/*  69 */     PartDefinition haed_r11 = head.m_171599_("haed_r11", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-4.0F, -12.0F, -1.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.11F)), 
/*  70 */         PartPose.m_171423_(5.4956F, 7.1958F, -0.7484F, -0.0436F, -0.7854F, 0.0F));
/*  71 */     PartDefinition haed_r12 = head.m_171599_("haed_r12", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-2.5F, -1.0F, -1.5F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.01F)), 
/*  72 */         PartPose.m_171423_(0.0F, -3.1707F, 3.0065F, -1.3526F, 0.0F, 0.0F));
/*  73 */     PartDefinition haed_r13 = head.m_171599_("haed_r13", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-3.0F, -12.0F, -1.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.11F)), 
/*  74 */         PartPose.m_171423_(0.0F, 7.1958F, -3.0247F, -0.0436F, 0.0F, 0.0F));
/*  75 */     PartDefinition haed_r14 = head.m_171599_("haed_r14", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(-3.5F, -1.025F, -3.5F, 6.0F, 2.0F, 7.0F, new CubeDeformation(-0.31F)).m_171555_(false), 
/*  76 */         PartPose.m_171423_(4.3025F, -1.6F, -0.1344F, 0.0F, -0.1309F, 1.4399F));
/*  77 */     PartDefinition haed_r15 = head.m_171599_("haed_r15", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-2.5F, -1.025F, -3.5F, 6.0F, 2.0F, 7.0F, new CubeDeformation(-0.31F)), 
/*  78 */         PartPose.m_171423_(-4.3025F, -1.6F, -0.1344F, 0.0F, 0.1309F, -1.4399F));
/*  79 */     PartDefinition haed_r16 = head.m_171599_("haed_r16", 
/*  80 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.075F, 1.025F, -1.775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(0.325F, 1.025F, -1.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), 
/*  81 */         PartPose.m_171423_(0.0F, -4.0542F, -4.1747F, 0.0F, 0.3927F, 1.2654F));
/*  82 */     PartDefinition haed_r17 = head.m_171599_("haed_r17", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.925F, 1.025F, -1.775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  83 */         .m_171488_(-1.325F, 1.025F, -1.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(0.0F, -4.0542F, -4.1747F, 0.0F, -0.3927F, -1.2654F));
/*  84 */     PartDefinition haed_r18 = head.m_171599_("haed_r18", 
/*  85 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.994F, -0.7761F, -0.79F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(0.744F, -0.7761F, -0.79F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/*  86 */         PartPose.m_171423_(-5.5198F, -0.2822F, -4.4967F, 0.0553F, 0.0557F, -0.43F));
/*  87 */     PartDefinition haed_r19 = head.m_171599_("haed_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.029F, -0.2221F, -2.2972F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/*  88 */         PartPose.m_171423_(-5.5198F, -0.2822F, -4.4967F, 0.0756F, 0.7525F, -0.3813F));
/*  89 */     PartDefinition haed_r20 = head.m_171599_("haed_r20", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.4306F, -0.2221F, -0.9613F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/*  90 */         PartPose.m_171423_(-5.5198F, -0.2822F, -4.4967F, 0.0573F, 0.2735F, -0.4176F));
/*  91 */     PartDefinition haed_r21 = head.m_171599_("haed_r21", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.3957F, -0.4892F, -0.7794F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/*  92 */         PartPose.m_171423_(-5.5198F, -0.2822F, -4.4967F, 0.0842F, 0.0738F, -0.6877F));
/*  93 */     PartDefinition haed_r22 = head.m_171599_("haed_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(2.029F, -0.2221F, -2.2972F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/*  94 */         PartPose.m_171423_(5.5198F, -0.2822F, -4.4967F, 0.0756F, -0.7525F, 0.3813F));
/*  95 */     PartDefinition haed_r23 = head.m_171599_("haed_r23", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.029F, -0.2221F, -2.2972F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/*  96 */         PartPose.m_171423_(-5.7698F, -2.2822F, -4.0467F, 0.0756F, 0.7525F, -0.3813F));
/*  97 */     PartDefinition haed_r24 = head.m_171599_("haed_r24", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.4306F, -0.2221F, -0.9613F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/*  98 */         PartPose.m_171423_(-5.7698F, -2.2822F, -4.0467F, 0.0573F, 0.2735F, -0.4176F));
/*  99 */     PartDefinition haed_r25 = head.m_171599_("haed_r25", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.3957F, -0.4892F, -0.7794F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/* 100 */         PartPose.m_171423_(-5.7698F, -2.2822F, -4.0467F, 0.0842F, 0.0738F, -0.6877F));
/* 101 */     PartDefinition haed_r26 = head.m_171599_("haed_r26", 
/* 102 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.744F, -0.7761F, -0.79F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 0).m_171488_(2.994F, -0.7761F, -0.79F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), 
/* 103 */         PartPose.m_171423_(-5.7698F, -2.2822F, -4.0467F, 0.0553F, 0.0557F, -0.43F));
/* 104 */     PartDefinition haed_r27 = head.m_171599_("haed_r27", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(2.029F, -0.2221F, -2.2972F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 105 */         PartPose.m_171423_(5.7698F, -2.2822F, -4.0467F, 0.0756F, -0.7525F, 0.3813F));
/* 106 */     PartDefinition haed_r28 = head.m_171599_("haed_r28", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/* 107 */         PartPose.m_171423_(-9.2434F, -9.0064F, -2.2486F, 0.0F, 0.8727F, 0.5672F));
/* 108 */     PartDefinition haed_r29 = head.m_171599_("haed_r29", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.5F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 109 */         PartPose.m_171423_(9.2434F, -9.0064F, -2.2486F, 0.0F, -0.8727F, -0.5672F));
/* 110 */     PartDefinition haed_r30 = head.m_171599_("haed_r30", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.4306F, -0.2221F, -0.9613F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(5.5198F, -0.2822F, -4.4967F, 0.0573F, -0.2735F, 0.4176F));
/* 112 */     PartDefinition haed_r31 = head.m_171599_("haed_r31", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.4306F, -0.2221F, -0.9613F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 113 */         PartPose.m_171423_(5.7698F, -2.2822F, -4.0467F, 0.0573F, -0.2735F, 0.4176F));
/* 114 */     PartDefinition haed_r32 = head.m_171599_("haed_r32", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-6.175F, -0.475F, -1.55F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/* 115 */         PartPose.m_171423_(-3.8272F, -5.5856F, -4.303F, 0.0F, 0.3927F, 0.5672F));
/* 116 */     PartDefinition haed_r33 = head.m_171599_("haed_r33", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(3.175F, -0.475F, -1.55F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(3.8272F, -5.5856F, -4.303F, 0.0F, -0.3927F, -0.5672F));
/* 118 */     PartDefinition haed_r34 = head.m_171599_("haed_r34", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.6043F, -0.4892F, -0.7794F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 119 */         PartPose.m_171423_(5.5198F, -0.2822F, -4.4967F, 0.0842F, -0.0738F, 0.6877F));
/* 120 */     PartDefinition haed_r35 = head.m_171599_("haed_r35", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.6043F, -0.4892F, -0.7794F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(5.7698F, -2.2822F, -4.0467F, 0.0842F, -0.0738F, 0.6877F));
/* 122 */     PartDefinition haed_r36 = head.m_171599_("haed_r36", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-6.175F, -0.475F, -1.55F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), 
/* 123 */         PartPose.m_171423_(-1.3991F, -5.8402F, -3.8677F, 0.0F, 0.1745F, 0.3054F));
/* 124 */     PartDefinition haed_r37 = head.m_171599_("haed_r37", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(3.175F, -0.475F, -1.55F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 125 */         PartPose.m_171423_(1.3991F, -5.8402F, -3.8677F, 0.0F, -0.1745F, -0.3054F));
/* 126 */     PartDefinition haed_r38 = head.m_171599_("haed_r38", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.744F, -0.7761F, -0.79F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 127 */         .m_171488_(-3.994F, -0.7761F, -0.79F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(5.5198F, -0.2822F, -4.4967F, 0.0553F, -0.0557F, 0.43F));
/* 128 */     PartDefinition haed_r39 = head.m_171599_("haed_r39", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.744F, -0.7761F, -0.79F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 129 */         .m_171488_(-3.994F, -0.7761F, -0.79F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(5.7698F, -2.2822F, -4.0467F, 0.0553F, -0.0557F, 0.43F));
/* 130 */     PartDefinition haed_r40 = head.m_171599_("haed_r40", 
/* 131 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-6.175F, -0.475F, -1.55F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 0).m_171488_(-3.925F, -0.475F, -1.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), 
/* 132 */         PartPose.m_171423_(0.0F, -3.8042F, -4.2497F, 0.0F, 0.1745F, 0.5672F));
/* 133 */     PartDefinition haed_r41 = head.m_171599_("haed_r41", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(3.175F, -0.475F, -1.55F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 134 */         .m_171488_(2.925F, -0.475F, -1.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(0.0F, -3.8042F, -4.2497F, 0.0F, -0.1745F, -0.5672F));
/* 135 */     PartDefinition haed_r42 = head.m_171599_("haed_r42", 
/* 136 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.675F, 0.275F, -1.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(0, 0).m_171488_(-1.4F, 0.45F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(0, 0)
/* 137 */         .m_171488_(-1.65F, 1.45F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(0, 0).m_171488_(-0.9F, 2.95F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 138 */         PartPose.m_171423_(0.0F, -4.3042F, -4.1747F, 0.0F, 0.1745F, 0.5672F));
/* 139 */     PartDefinition haed_r43 = head.m_171599_("haed_r43", 
/* 140 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.1F, 2.95F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 141 */         .m_171488_(-0.35F, 1.45F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-0.6F, 0.45F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 142 */         .m_171488_(-0.325F, 0.275F, -1.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 143 */         PartPose.m_171423_(0.0F, -4.3042F, -4.1747F, 0.0F, -0.1745F, -0.5672F));
/* 144 */     PartDefinition haed_r44 = head.m_171599_("haed_r44", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.15F, 2.2F, -0.95F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 145 */         PartPose.m_171423_(0.0F, -4.3042F, -4.1747F, 0.0F, 0.1745F, 1.3963F));
/* 146 */     PartDefinition haed_r45 = head.m_171599_("haed_r45", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.85F, 2.2F, -0.95F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 147 */         PartPose.m_171423_(0.0F, -4.3042F, -4.1747F, 0.0F, -0.1745F, -1.3963F));
/* 148 */     PartDefinition haed_r46 = head.m_171599_("haed_r46", 
/* 149 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.775F, 1.45F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(0, 0).m_171488_(-1.55F, 2.95F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 150 */         PartPose.m_171423_(0.0F, -4.3042F, -4.1747F, 0.0F, 0.1745F, 0.2618F));
/* 151 */     PartDefinition haed_r47 = head.m_171599_("haed_r47", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.45F, 2.95F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 152 */         .m_171488_(-0.225F, 1.45F, -1.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(0.0F, -4.3042F, -4.1747F, 0.0F, -0.1745F, -0.2618F));
/* 153 */     PartDefinition haed_r48 = head.m_171599_("haed_r48", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.05F, -2.725F, -1.05F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 154 */         PartPose.m_171423_(0.0F, -3.8042F, -4.1747F, 0.0F, 0.0873F, 0.1309F));
/* 155 */     PartDefinition haed_r49 = head.m_171599_("haed_r49", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.875F, -1.725F, -0.825F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 156 */         PartPose.m_171423_(0.0F, -3.8042F, -4.1747F, -0.0436F, -0.0873F, 0.0F));
/* 157 */     PartDefinition haed_r50 = head.m_171599_("haed_r50", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.875F, -1.725F, -0.825F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 158 */         PartPose.m_171423_(0.0F, -3.8042F, -4.1747F, -0.0436F, 0.0873F, 0.0F));
/* 159 */     PartDefinition haed_r51 = head.m_171599_("haed_r51", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.05F, -4.225F, -1.075F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 160 */         PartPose.m_171423_(0.0F, -3.8042F, -4.1747F, -0.0436F, 0.0873F, -0.3491F));
/* 161 */     PartDefinition haed_r52 = head.m_171599_("haed_r52", CubeListBuilder.m_171558_().m_171514_(60, 0).m_171480_().m_171488_(-0.75F, 0.275F, -0.925F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 162 */         PartPose.m_171423_(0.0F, -4.3042F, -4.1747F, -0.0436F, 0.0F, 0.0F));
/* 163 */     PartDefinition haed_r53 = head.m_171599_("haed_r53", CubeListBuilder.m_171558_().m_171514_(60, 0).m_171480_().m_171488_(-0.5F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 164 */         PartPose.m_171423_(-0.75F, -1.6506F, -4.7313F, -0.0436F, 0.0F, 0.0873F));
/* 165 */     PartDefinition haed_r54 = head.m_171599_("haed_r54", CubeListBuilder.m_171558_().m_171514_(60, 0).m_171480_().m_171488_(-0.75F, 2.275F, -0.925F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(60, 0).m_171480_()
/* 166 */         .m_171488_(-0.25F, 2.275F, -0.925F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(0.0F, -4.6542F, -4.1747F, -0.0436F, 0.0F, 0.0F));
/* 167 */     PartDefinition haed_r55 = head.m_171599_("haed_r55", CubeListBuilder.m_171558_().m_171514_(60, 0).m_171480_().m_171488_(-0.5F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 168 */         PartPose.m_171423_(0.75F, -1.6506F, -4.7313F, -0.0436F, 0.0F, -0.0873F));
/* 169 */     PartDefinition haed_r56 = head.m_171599_("haed_r56", CubeListBuilder.m_171558_().m_171514_(60, 0).m_171480_().m_171488_(-0.25F, 0.525F, -0.925F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 170 */         PartPose.m_171423_(0.0F, -4.5542F, -4.1747F, -0.0436F, 0.0F, 0.0F));
/* 171 */     PartDefinition haed_r57 = head.m_171599_("haed_r57", CubeListBuilder.m_171558_().m_171514_(60, 0).m_171480_().m_171488_(-0.5F, -1.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 172 */         PartPose.m_171423_(0.75F, -2.7992F, -4.6658F, -0.0436F, 0.0F, 0.0436F));
/* 173 */     PartDefinition haed_r58 = head.m_171599_("haed_r58", CubeListBuilder.m_171558_().m_171514_(60, 0).m_171480_().m_171488_(-0.5F, -1.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 174 */         PartPose.m_171423_(-0.75F, -2.7992F, -4.6658F, -0.0436F, 0.0F, -0.0436F));
/* 175 */     PartDefinition haed_r59 = head.m_171599_("haed_r59", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.625F, 2.675F, -1.175F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), 
/* 176 */         PartPose.m_171423_(1.8254F, -2.3729F, -4.1922F, -0.0436F, 0.0F, 1.5272F));
/* 177 */     PartDefinition haed_r60 = head.m_171599_("haed_r60", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.875F, 2.675F, -1.175F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 178 */         PartPose.m_171423_(-1.8254F, -1.8729F, -4.1922F, -0.0436F, 0.0F, -1.5272F));
/* 179 */     PartDefinition haed_r61 = head.m_171599_("haed_r61", 
/* 180 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.5F, 1.825F, -1.175F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 181 */         .m_171488_(-0.5F, -0.975F, -1.175F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171488_(-1.5F, -3.225F, -1.125F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171480_()
/* 182 */         .m_171488_(-1.0F, -3.725F, -1.2F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 183 */         PartPose.m_171423_(0.0F, -3.8042F, -4.1747F, -0.0436F, 0.0F, 0.0F));
/* 184 */     PartDefinition haed_r62 = head.m_171599_("haed_r62", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.95F, -4.225F, -1.075F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 185 */         PartPose.m_171423_(0.0F, -3.8042F, -4.1747F, -0.0436F, -0.0873F, 0.3491F));
/* 186 */     PartDefinition haed_r63 = head.m_171599_("haed_r63", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.05F, -2.725F, -1.05F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 187 */         PartPose.m_171423_(0.0F, -3.8042F, -4.1747F, 0.0F, -0.0873F, -0.1309F));
/* 188 */     PartDefinition eye = head.m_171599_("eye", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -3.8042F, -4.2497F));
/* 189 */     PartDefinition haed_r64 = eye.m_171599_("haed_r64", CubeListBuilder.m_171558_().m_171514_(4, 60).m_171488_(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-1.1F)), 
/* 190 */         PartPose.m_171423_(0.5F, -2.297F, -1.5263F, -0.0436F, 0.0F, -0.2618F));
/* 191 */     PartDefinition haed_r65 = eye.m_171599_("haed_r65", CubeListBuilder.m_171558_().m_171514_(4, 60).m_171488_(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-1.1F)), 
/* 192 */         PartPose.m_171423_(0.75F, -2.047F, -1.5263F, -0.0436F, 0.0F, -0.2618F));
/* 193 */     PartDefinition haed_r66 = eye.m_171599_("haed_r66", CubeListBuilder.m_171558_().m_171514_(4, 60).m_171480_().m_171488_(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-1.1F)).m_171555_(false), 
/* 194 */         PartPose.m_171423_(-0.75F, -2.047F, -1.5263F, -0.0436F, 0.0F, 0.2618F));
/* 195 */     PartDefinition haed_r67 = eye.m_171599_("haed_r67", CubeListBuilder.m_171558_().m_171514_(4, 60).m_171480_().m_171488_(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-1.1F)).m_171555_(false), 
/* 196 */         PartPose.m_171423_(-0.5F, -2.297F, -1.5263F, -0.0436F, 0.0F, 0.2618F));
/* 197 */     PartDefinition haed_r68 = eye.m_171599_("haed_r68", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(2.425F, -2.475F, -1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(8, 61).m_171480_()
/* 198 */         .m_171488_(2.425F, -2.475F, -1.8F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -0.1745F, -0.5672F));
/* 199 */     PartDefinition haed_r69 = eye.m_171599_("haed_r69", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.425F, -0.975F, -1.35F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.11F)).m_171555_(false).m_171514_(0, 61).m_171480_()
/* 200 */         .m_171488_(0.425F, -0.975F, -1.55F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F)).m_171555_(false), PartPose.m_171423_(0.0F, 0.0F, -0.1F, 0.0F, -0.1745F, -0.5672F));
/* 201 */     PartDefinition haed_r70 = eye.m_171599_("haed_r70", 
/* 202 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.425F, -0.975F, -1.35F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.11F)).m_171514_(0, 61).m_171488_(-3.425F, -0.975F, -1.55F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F)), 
/* 203 */         PartPose.m_171423_(0.0F, 0.0F, -0.1F, 0.0F, 0.1745F, 0.5672F));
/* 204 */     PartDefinition haed_r71 = eye.m_171599_("haed_r71", 
/* 205 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.425F, -2.475F, -1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(8, 61).m_171488_(-4.425F, -2.475F, -1.8F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 206 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.1745F, 0.5672F));
/* 207 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 208 */     PartDefinition body_r1 = body.m_171599_("body_r1", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-12.5F, 1.5F, -3.5F, 11.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)), 
/* 209 */         PartPose.m_171423_(-1.8752F, -1.8779F, 6.3382F, -1.2654F, 0.2182F, -1.4399F));
/* 210 */     PartDefinition body_r2 = body.m_171599_("body_r2", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(-5.5748F, -2.4712F, -6.4752F, 12.0F, 3.0F, 5.0F, new CubeDeformation(-0.25F)).m_171555_(false), 
/* 211 */         PartPose.m_171423_(0.0F, 15.9234F, 6.642F, -1.2768F, -0.1316F, 1.4419F));
/* 212 */     PartDefinition body_r3 = body.m_171599_("body_r3", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-3.0F, -1.1528F, -5.9009F, 6.0F, 2.0F, 12.0F, new CubeDeformation(0.05F)), 
/* 213 */         PartPose.m_171423_(0.0F, 15.9234F, 6.642F, -1.4399F, 0.0F, 0.0F));
/* 214 */     PartDefinition body_r4 = body.m_171599_("body_r4", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-6.4252F, -2.4712F, -6.4752F, 12.0F, 3.0F, 5.0F, new CubeDeformation(-0.25F)), 
/* 215 */         PartPose.m_171423_(0.0F, 15.9234F, 6.642F, -1.2768F, 0.1316F, -1.4419F));
/* 216 */     PartDefinition body_r5 = body.m_171599_("body_r5", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(1.5F, 1.5F, -3.5F, 11.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 217 */         PartPose.m_171423_(1.8752F, -1.8779F, 6.3382F, -1.2654F, -0.2182F, 1.4399F));
/* 218 */     PartDefinition body_r6 = body.m_171599_("body_r6", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(11.5F, -1.0F, -3.5F, 12.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(0, 32).m_171480_()
/* 219 */         .m_171488_(-1.5F, -1.0F, -3.5F, 14.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(2.1777F, -1.8592F, 4.4785F, -0.7854F, -0.1309F, 1.4399F));
/* 220 */     PartDefinition body_r7 = body.m_171599_("body_r7", 
/* 221 */         CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-23.5F, -1.0F, -3.5F, 12.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)).m_171514_(0, 32).m_171488_(-12.5F, -1.0F, -3.5F, 14.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F)), 
/* 222 */         PartPose.m_171423_(-2.1777F, -1.8592F, 4.4785F, -0.7854F, 0.1309F, -1.4399F));
/* 223 */     PartDefinition body_r8 = body.m_171599_("body_r8", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-23.0F, -1.0F, -2.5F, 11.0F, 2.0F, 6.0F, new CubeDeformation(-0.3F)), 
/* 224 */         PartPose.m_171423_(-4.3025F, -1.5849F, -0.4468F, 0.0F, 0.1309F, -1.4399F));
/* 225 */     PartDefinition body_r9 = body.m_171599_("body_r9", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(12.0F, -1.0F, -2.5F, 12.0F, 2.0F, 6.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 226 */         PartPose.m_171423_(4.3025F, -1.5849F, -0.4468F, 0.0F, -0.1309F, 1.4399F));
/* 227 */     PartDefinition body_r10 = body.m_171599_("body_r10", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(-1.5F, -1.0F, -3.5F, 14.0F, 2.0F, 7.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 228 */         PartPose.m_171423_(4.3025F, -1.4849F, -0.4468F, 0.0F, -0.1309F, 1.4399F));
/* 229 */     PartDefinition body_r11 = body.m_171599_("body_r11", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-12.5F, -1.0F, -3.5F, 14.0F, 2.0F, 7.0F, new CubeDeformation(-0.3F)), 
/* 230 */         PartPose.m_171423_(-4.3025F, -1.4849F, -0.4468F, 0.0F, 0.1309F, -1.4399F));
/* 231 */     PartDefinition body_r12 = body.m_171599_("body_r12", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(1.5F, 3.825F, -2.25F, 4.0F, 11.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(0, 32).m_171480_()
/* 232 */         .m_171488_(1.0F, -3.175F, -2.25F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), PartPose.m_171423_(-5.4613F, 7.3109F, 0.7067F, -0.0436F, 0.8727F, 0.0F));
/* 233 */     PartDefinition body_r13 = body.m_171599_("body_r13", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(-2.5F, -5.5F, -0.5F, 5.0F, 11.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 234 */         PartPose.m_171423_(-6.1061F, 16.3505F, -1.3355F, 0.0722F, 1.0025F, 0.1504F));
/* 235 */     PartDefinition body_r14 = body.m_171599_("body_r14", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(0.1F, -8.0F, -0.5F, 5.0F, 11.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 236 */         PartPose.m_171423_(4.946F, 19.0483F, -3.4298F, 0.0722F, -1.0025F, -0.1504F));
/* 237 */     PartDefinition body_r15 = body.m_171599_("body_r15", 
/* 238 */         CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-5.5F, 3.825F, -2.25F, 4.0F, 11.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(0, 32).m_171488_(-4.0F, -3.175F, -2.25F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 239 */         PartPose.m_171423_(5.4613F, 7.3109F, 0.7067F, -0.0436F, -0.8727F, 0.0F));
/* 240 */     PartDefinition body_r16 = body.m_171599_("body_r16", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(1.0F, -9.0F, -1.5F, 3.0F, 13.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 241 */         PartPose.m_171423_(-5.4956F, 7.3109F, -1.0607F, -0.0436F, 0.7854F, 0.0F));
/* 242 */     PartDefinition body_r17 = body.m_171599_("body_r17", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171480_().m_171488_(2.0F, -12.0F, -1.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 243 */         PartPose.m_171423_(-1.7981F, 21.3312F, 2.6368F, 0.48F, 0.7854F, 0.0F));
/* 244 */     PartDefinition body_r18 = body.m_171599_("body_r18", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-4.0F, -9.0F, -1.5F, 3.0F, 13.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 245 */         PartPose.m_171423_(5.4956F, 7.3109F, -1.0607F, -0.0436F, -0.7854F, 0.0F));
/* 246 */     PartDefinition body_r19 = body.m_171599_("body_r19", 
/* 247 */         CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-4.0F, 4.0F, -1.5F, 8.0F, 11.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(0, 32).m_171488_(-3.5F, -9.0F, -1.5F, 7.0F, 13.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 248 */         PartPose.m_171423_(0.0F, 7.3109F, -3.3371F, -0.0436F, 0.0F, 0.0F));
/* 249 */     PartDefinition body_r20 = body.m_171599_("body_r20", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-3.5F, -1.5F, -3.5F, 7.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), 
/* 250 */         PartPose.m_171423_(0.0F, -1.0556F, -0.3058F, 0.1309F, 0.0F, 0.0F));
/* 251 */     PartDefinition body_r21 = body.m_171599_("body_r21", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-3.5F, -1.0F, 0.7F, 7.0F, 2.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 252 */         PartPose.m_171423_(0.0F, -3.0556F, 2.6942F, -1.3526F, 0.0F, 0.0F));
/* 253 */     PartDefinition body_r22 = body.m_171599_("body_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.225F, -1.0F, -0.525F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 254 */         PartPose.m_171423_(-4.7667F, 1.6457F, -3.3495F, 0.0905F, 0.768F, -0.0523F));
/* 255 */     PartDefinition body_r23 = body.m_171599_("body_r23", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.775F, -1.0F, -0.525F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 256 */         PartPose.m_171423_(4.7667F, 1.6457F, -3.3495F, 0.0905F, -0.768F, 0.0523F));
/* 257 */     PartDefinition RightBodyArm = body.m_171599_("RightBodyArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-6.4902F, 17.1685F, -4.5544F));
/* 258 */     PartDefinition body_r24 = RightBodyArm.m_171599_("body_r24", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.771F, -0.1013F, -2.0419F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 259 */         PartPose.m_171423_(0.0F, -0.6F, 0.0F, -0.4194F, -0.1179F, -1.7669F));
/* 260 */     PartDefinition body_r25 = RightBodyArm.m_171599_("body_r25", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.1459F, 0.5723F, -1.675F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 261 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -1.4198F, -0.8704F, -2.3242F));
/* 262 */     PartDefinition body_r26 = RightBodyArm.m_171599_("body_r26", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.295F, -0.1013F, -1.7058F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/* 263 */         PartPose.m_171423_(0.0F, -0.6F, 0.0F, -0.5394F, -0.6644F, -1.4657F));
/* 264 */     PartDefinition body_r27 = RightBodyArm.m_171599_("body_r27", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.295F, -1.1013F, -1.7058F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/* 265 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.5394F, -0.6644F, -1.4657F));
/* 266 */     PartDefinition body_r28 = RightBodyArm.m_171599_("body_r28", 
/* 267 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.0464F, -1.1013F, -1.0042F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171514_(0, 0).m_171488_(-1.0464F, -1.1013F, -0.3292F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/* 268 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.4461F, -0.3558F, -1.6543F));
/* 269 */     PartDefinition body_r29 = RightBodyArm.m_171599_("body_r29", 
/* 270 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.9756F, 0.5399F, -0.2886F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(0, 0).m_171488_(-1.9005F, 0.3925F, -0.943F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 271 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.0744F, -0.6567F, -2.3051F));
/* 272 */     PartDefinition body_r30 = RightBodyArm.m_171599_("body_r30", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5429F, -1.1718F, 0.5747F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 273 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.114F, -0.4994F, -2.4237F));
/* 274 */     PartDefinition body_r31 = RightBodyArm.m_171599_("body_r31", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.9053F, -1.1013F, 0.397F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/* 275 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.4166F, -0.0381F, -1.8025F));
/* 276 */     PartDefinition body_r32 = RightBodyArm.m_171599_("body_r32", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.7036F, -0.8513F, -1.2042F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 277 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.6206F, -0.3558F, -1.6543F));
/* 278 */     PartDefinition body_r33 = RightBodyArm.m_171599_("body_r33", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -1.0F, -0.75F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 279 */         PartPose.m_171423_(0.0617F, -5.3686F, 0.7369F, -0.8396F, 0.0298F, -1.236F));
/* 280 */     PartDefinition body_r34 = RightBodyArm.m_171599_("body_r34", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-4.25F, -0.75F, -1.45F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 281 */         PartPose.m_171423_(3.2914F, -10.9001F, 1.1808F, -0.7941F, 0.0584F, -1.0656F));
/* 282 */     PartDefinition LeftBodyArm = body.m_171599_("LeftBodyArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.1988F, 6.2684F, -3.3736F));
/* 283 */     PartDefinition body_r35 = LeftBodyArm.m_171599_("body_r35", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.75F, -0.75F, -1.45F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 284 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.7941F, -0.0584F, 1.0656F));
/* 285 */     PartDefinition body_r36 = LeftBodyArm.m_171599_("body_r36", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -1.0F, -0.75F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 286 */         PartPose.m_171423_(3.2297F, 5.5315F, -0.4439F, -0.8396F, -0.0298F, 1.236F));
/* 287 */     PartDefinition body_r37 = LeftBodyArm.m_171599_("body_r37", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.7036F, -0.8513F, -1.2042F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 288 */         PartPose.m_171423_(3.2914F, 10.9001F, -1.1808F, -0.6206F, 0.3558F, 1.6543F));
/* 289 */     PartDefinition body_r38 = LeftBodyArm.m_171599_("body_r38", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0947F, -1.1013F, 0.397F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/* 290 */         PartPose.m_171423_(3.2914F, 10.9001F, -1.1808F, -0.4166F, 0.0381F, 1.8025F));
/* 291 */     PartDefinition body_r39 = LeftBodyArm.m_171599_("body_r39", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.4571F, -1.1718F, 0.5747F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 292 */         PartPose.m_171423_(3.2914F, 10.9001F, -1.1808F, -0.114F, 0.4994F, 2.4237F));
/* 293 */     PartDefinition body_r40 = LeftBodyArm.m_171599_("body_r40", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.0995F, 0.3925F, -0.943F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 294 */         .m_171488_(-0.0244F, 0.5399F, -0.2886F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(3.2914F, 10.9001F, -1.1808F, -3.0744F, 0.6567F, 2.3051F));
/* 295 */     PartDefinition body_r41 = LeftBodyArm.m_171599_("body_r41", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.9536F, -1.1013F, -0.3292F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 296 */         .m_171488_(-0.9536F, -1.1013F, -1.0042F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), PartPose.m_171423_(3.2914F, 10.9001F, -1.1808F, -0.4461F, 0.3558F, 1.6543F));
/* 297 */     PartDefinition body_r42 = LeftBodyArm.m_171599_("body_r42", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.229F, -0.1013F, -2.0419F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 298 */         PartPose.m_171423_(3.2914F, 10.3001F, -1.1808F, -0.4194F, 0.1179F, 1.7669F));
/* 299 */     PartDefinition body_r43 = LeftBodyArm.m_171599_("body_r43", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.705F, -0.1013F, -1.7058F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/* 300 */         PartPose.m_171423_(3.2914F, 10.3001F, -1.1808F, -0.5394F, 0.6644F, 1.4657F));
/* 301 */     PartDefinition body_r44 = LeftBodyArm.m_171599_("body_r44", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.1459F, 0.5723F, -1.675F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 302 */         PartPose.m_171423_(3.2914F, 10.9001F, -1.1808F, -1.4198F, 0.8704F, 2.3242F));
/* 303 */     PartDefinition body_r45 = LeftBodyArm.m_171599_("body_r45", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.705F, -1.1013F, -1.7058F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/* 304 */         PartPose.m_171423_(3.2914F, 10.9001F, -1.1808F, -0.5394F, 0.6644F, 1.4657F));
/* 305 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 306 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171488_(-6.3675F, -3.0384F, -6.2558F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 307 */         PartPose.m_171423_(-2.1505F, 1.595F, 0.3717F, -1.2264F, -0.2736F, -2.4722F));
/* 308 */     PartDefinition RightArm_r2 = RightArm.m_171599_("RightArm_r2", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171488_(-7.6958F, -2.4285F, 1.3124F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/* 309 */         PartPose.m_171423_(-2.1505F, 1.595F, 0.3717F, 0.0646F, -0.3374F, -1.8049F));
/* 310 */     PartDefinition RightArm_r3 = RightArm.m_171599_("RightArm_r3", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171488_(-7.6958F, -1.4285F, 1.3124F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/* 311 */         PartPose.m_171423_(-2.1505F, 0.995F, 0.3717F, 0.0646F, -0.3374F, -1.8049F));
/* 312 */     PartDefinition RightArm_r4 = RightArm.m_171599_("RightArm_r4", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171488_(-8.7454F, -1.4285F, -3.2409F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 313 */         PartPose.m_171423_(-2.1505F, 0.995F, 0.3717F, 0.0632F, 0.2723F, -1.7664F));
/* 314 */     PartDefinition RightArm_r5 = RightArm.m_171599_("RightArm_r5", 
/* 315 */         CubeListBuilder.m_171558_().m_171514_(3, 0).m_171488_(-8.0935F, -2.4285F, 0.3177F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171514_(3, 0).m_171488_(-8.0935F, -2.4285F, -0.3573F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/* 316 */         PartPose.m_171423_(-2.1505F, 1.595F, 0.3717F, 0.0609F, 0.011F, -1.7828F));
/* 317 */     PartDefinition RightArm_r6 = RightArm.m_171599_("RightArm_r6", 
/* 318 */         CubeListBuilder.m_171558_().m_171514_(3, 0).m_171488_(-6.7131F, 5.225F, -3.2512F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(2, 0).m_171488_(-6.7882F, 5.3725F, -2.5968F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 319 */         PartPose.m_171423_(-2.1505F, 1.595F, 0.3717F, -2.8772F, -0.0666F, -2.4164F));
/* 320 */     PartDefinition RightArm_r7 = RightArm.m_171599_("RightArm_r7", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171488_(-7.7487F, -2.4285F, -1.4054F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/* 321 */         PartPose.m_171423_(-2.1505F, 1.595F, 0.3717F, 0.0651F, 0.3594F, -1.7605F));
/* 322 */     PartDefinition RightArm_r8 = RightArm.m_171599_("RightArm_r8", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171488_(-6.0583F, -6.7738F, 0.8405F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 323 */         PartPose.m_171423_(-2.1505F, 1.595F, 0.3717F, 0.0168F, 0.1047F, -2.4888F));
/* 324 */     PartDefinition RightArm_r9 = RightArm.m_171599_("RightArm_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-6.4435F, -2.2706F, -0.7976F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 325 */         PartPose.m_171423_(-2.1505F, 1.595F, 0.3717F, -0.1136F, 0.011F, -1.7828F));
/* 326 */     PartDefinition RightArm_r10 = RightArm.m_171599_("RightArm_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.4516F, -1.2292F, -1.1444F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 327 */         PartPose.m_171423_(-2.1505F, 1.595F, 0.3717F, -0.0849F, 0.1948F, -1.2861F));
/* 328 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 329 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171480_().m_171488_(4.3675F, -3.0384F, -6.2558F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 330 */         PartPose.m_171423_(2.1505F, 1.595F, 0.3717F, -1.2264F, 0.2736F, 2.4722F));
/* 331 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171480_().m_171488_(5.6958F, -2.4285F, 1.3124F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/* 332 */         PartPose.m_171423_(2.1505F, 1.595F, 0.3717F, 0.0646F, 0.3374F, 1.8049F));
/* 333 */     PartDefinition LeftArm_r3 = LeftArm.m_171599_("LeftArm_r3", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171480_().m_171488_(5.6958F, -1.4285F, 1.3124F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/* 334 */         PartPose.m_171423_(2.1505F, 0.995F, 0.3717F, 0.0646F, 0.3374F, 1.8049F));
/* 335 */     PartDefinition LeftArm_r4 = LeftArm.m_171599_("LeftArm_r4", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171480_().m_171488_(6.7454F, -1.4285F, -3.2409F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 336 */         PartPose.m_171423_(2.1505F, 0.995F, 0.3717F, 0.0632F, -0.2723F, 1.7664F));
/* 337 */     PartDefinition LeftArm_r5 = LeftArm.m_171599_("LeftArm_r5", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171480_().m_171488_(6.0935F, -2.4285F, 0.3177F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false).m_171514_(3, 0).m_171480_()
/* 338 */         .m_171488_(6.0935F, -2.4285F, -0.3573F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), PartPose.m_171423_(2.1505F, 1.595F, 0.3717F, 0.0609F, -0.011F, 1.7828F));
/* 339 */     PartDefinition LeftArm_r6 = LeftArm.m_171599_("LeftArm_r6", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171480_().m_171488_(4.7131F, 5.225F, -3.2512F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(2, 0).m_171480_()
/* 340 */         .m_171488_(4.7882F, 5.3725F, -2.5968F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(2.1505F, 1.595F, 0.3717F, -2.8772F, 0.0666F, 2.4164F));
/* 341 */     PartDefinition LeftArm_r7 = LeftArm.m_171599_("LeftArm_r7", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171480_().m_171488_(5.7487F, -2.4285F, -1.4054F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/* 342 */         PartPose.m_171423_(2.1505F, 1.595F, 0.3717F, 0.0651F, -0.3594F, 1.7605F));
/* 343 */     PartDefinition LeftArm_r8 = LeftArm.m_171599_("LeftArm_r8", CubeListBuilder.m_171558_().m_171514_(3, 0).m_171480_().m_171488_(4.0583F, -6.7738F, 0.8405F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 344 */         PartPose.m_171423_(2.1505F, 1.595F, 0.3717F, 0.0168F, -0.1047F, 2.4888F));
/* 345 */     PartDefinition LeftArm_r9 = LeftArm.m_171599_("LeftArm_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(1.4435F, -2.2706F, -0.7976F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 346 */         PartPose.m_171423_(2.1505F, 1.595F, 0.3717F, -0.1136F, -0.011F, 1.7828F));
/* 347 */     PartDefinition LeftArm_r10 = LeftArm.m_171599_("LeftArm_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5484F, -1.2292F, -1.1444F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 348 */         PartPose.m_171423_(2.1505F, 1.595F, 0.3717F, -0.0849F, -0.1948F, 1.2861F));
/* 349 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", 
/* 350 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.0F, 4.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.17F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 351 */         .m_171488_(-2.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-2.0F, 11.0F, -3.775F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 352 */         PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 353 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.0F, 4.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.17F)).m_171514_(0, 0)
/* 354 */         .m_171488_(-0.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.25F)).m_171514_(0, 0).m_171488_(0.0F, 11.0F, -3.775F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.3F)), PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 355 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 360 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 361 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 362 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 363 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 364 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 365 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelkurourushi.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */