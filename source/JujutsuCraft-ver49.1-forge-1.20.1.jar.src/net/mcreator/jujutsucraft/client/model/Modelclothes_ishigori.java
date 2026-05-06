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
/*     */ public class Modelclothes_ishigori<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_ishigori"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart left_leg;
/*     */   public final ModelPart right_boot;
/*     */   public final ModelPart left_boot;
/*     */   public final ModelPart steve;
/*     */   
/*     */   public Modelclothes_ishigori(ModelPart root) {
/*  36 */     this.head = root.m_171324_("head");
/*  37 */     this.body = root.m_171324_("body");
/*  38 */     this.right_arm = root.m_171324_("right_arm");
/*  39 */     this.left_arm = root.m_171324_("left_arm");
/*  40 */     this.right_leg = root.m_171324_("right_leg");
/*  41 */     this.left_leg = root.m_171324_("left_leg");
/*  42 */     this.right_boot = root.m_171324_("right_boot");
/*  43 */     this.left_boot = root.m_171324_("left_boot");
/*  44 */     this.steve = root.m_171324_("steve");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  48 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  49 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  50 */     PartDefinition head = partdefinition.m_171599_("head", 
/*  51 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(2, 20).m_171488_(-3.0F, -9.0F, -4.0F, 6.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(9, 25)
/*  52 */         .m_171488_(-3.0F, -9.0F, -7.0F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(8, 24).m_171488_(-2.5F, -8.5F, -8.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(7, 23)
/*  53 */         .m_171488_(-3.0F, -6.0F, 4.0F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  54 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  55 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.251F)).m_171514_(20, 27)
/*  56 */         .m_171488_(-4.0F, 12.0F, -2.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.351F)).m_171514_(20, 27).m_171480_().m_171488_(2.0F, 12.0F, -2.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.351F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  57 */     PartDefinition Body_r1 = body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-4.1F, -1.8F, -0.3F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  58 */         PartPose.m_171423_(0.0F, 11.5F, -1.8F, 0.2182F, 0.0F, 3.1416F));
/*  59 */     PartDefinition Body_r2 = body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(2.1F, -1.8F, -0.3F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(0.0F, 11.5F, -1.8F, 0.2182F, 0.0F, -3.1416F));
/*  61 */     PartDefinition Body_r3 = body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.5F, -2.0F, 0.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  62 */         PartPose.m_171423_(0.0F, -0.3161F, 3.466F, -1.1781F, 0.0F, 0.0F));
/*  63 */     PartDefinition Body_r4 = body.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -1.4381F, 0.1543F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  64 */         PartPose.m_171423_(3.828F, -0.3704F, 2.0F, -1.5708F, 0.7854F, 0.0F));
/*  65 */     PartDefinition Body_r5 = body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -1.6448F, -0.0883F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  66 */         PartPose.m_171423_(3.828F, -0.3704F, 2.0F, -1.1781F, 0.7854F, 0.0F));
/*  67 */     PartDefinition Body_r6 = body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -1.2006F, -0.2882F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  68 */         PartPose.m_171423_(3.828F, -0.3704F, 2.0F, -0.7854F, 0.7854F, 0.0F));
/*  69 */     PartDefinition Body_r7 = body.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -1.5399F, 0.3576F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  70 */         PartPose.m_171423_(3.828F, -0.3704F, 2.0F, -1.9635F, 0.7854F, 0.0F));
/*  71 */     PartDefinition Body_r8 = body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-0.5F, -1.4381F, 0.1543F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  72 */         PartPose.m_171423_(-3.828F, -0.3704F, 2.0F, -1.5708F, -0.7854F, 0.0F));
/*  73 */     PartDefinition Body_r9 = body.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-0.5F, -1.6448F, -0.0883F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  74 */         PartPose.m_171423_(-3.828F, -0.3704F, 2.0F, -1.1781F, -0.7854F, 0.0F));
/*  75 */     PartDefinition Body_r10 = body.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-0.5F, -1.2006F, -0.2882F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  76 */         PartPose.m_171423_(-3.828F, -0.3704F, 2.0F, -0.7854F, -0.7854F, 0.0F));
/*  77 */     PartDefinition Body_r11 = body.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-0.5F, -1.5399F, 0.3576F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  78 */         PartPose.m_171423_(-3.828F, -0.3704F, 2.0F, -1.9635F, -0.7854F, 0.0F));
/*  79 */     PartDefinition Body_r12 = body.m_171599_("Body_r12", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.5F, -2.0F, 0.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  80 */         PartPose.m_171423_(-3.466F, -0.3161F, 0.0F, 0.0F, -1.5708F, -1.1781F));
/*  81 */     PartDefinition Body_r13 = body.m_171599_("Body_r13", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -2.0F, 0.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  82 */         PartPose.m_171423_(3.466F, -0.3161F, 0.0F, 0.0F, 1.5708F, 1.1781F));
/*  83 */     PartDefinition Body_r14 = body.m_171599_("Body_r14", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -1.0F, 0.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  84 */         PartPose.m_171423_(3.766F, -0.7161F, 0.0F, 0.0F, 1.5708F, 0.7854F));
/*  85 */     PartDefinition Body_r15 = body.m_171599_("Body_r15", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -2.0F, 0.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  86 */         PartPose.m_171423_(3.266F, -0.2161F, 0.0F, 0.0F, 1.5708F, 1.5708F));
/*  87 */     PartDefinition Body_r16 = body.m_171599_("Body_r16", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.5F, -1.0F, 0.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  88 */         PartPose.m_171423_(-3.766F, -0.7161F, 0.0F, 0.0F, -1.5708F, -0.7854F));
/*  89 */     PartDefinition Body_r17 = body.m_171599_("Body_r17", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -2.0F, 0.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  90 */         PartPose.m_171423_(3.266F, -0.2161F, 0.0F, 0.0F, 1.5708F, 1.9635F));
/*  91 */     PartDefinition Body_r18 = body.m_171599_("Body_r18", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.5F, -2.0F, 0.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  92 */         PartPose.m_171423_(-3.266F, -0.2161F, 0.0F, 0.0F, -1.5708F, -1.9635F));
/*  93 */     PartDefinition Body_r19 = body.m_171599_("Body_r19", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.5F, -2.0F, 0.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  94 */         PartPose.m_171423_(-3.266F, -0.2161F, 0.0F, 0.0F, -1.5708F, -1.5708F));
/*  95 */     PartDefinition Body_r20 = body.m_171599_("Body_r20", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.5F, -2.0F, 0.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  96 */         PartPose.m_171423_(0.0F, -0.2161F, 3.266F, -1.9635F, 0.0F, 0.0F));
/*  97 */     PartDefinition Body_r21 = body.m_171599_("Body_r21", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.5F, -2.0F, 0.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  98 */         PartPose.m_171423_(0.0F, -0.2161F, 3.266F, -1.5708F, 0.0F, 0.0F));
/*  99 */     PartDefinition Body_r22 = body.m_171599_("Body_r22", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.5F, -1.0F, 0.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 100 */         PartPose.m_171423_(0.0F, -0.7161F, 3.766F, -0.7854F, 0.0F, 0.0F));
/* 101 */     PartDefinition Body_r23 = body.m_171599_("Body_r23", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-4.1F, -1.8F, 0.3F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 102 */         PartPose.m_171423_(0.0F, 12.0F, 2.0F, -0.2182F, 0.0F, 3.1416F));
/* 103 */     PartDefinition Body_r24 = body.m_171599_("Body_r24", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-1.5F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 104 */         PartPose.m_171423_(4.3F, 12.4161F, -0.534F, -0.2182F, -1.5708F, 3.1416F));
/* 105 */     PartDefinition Body_r25 = body.m_171599_("Body_r25", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 106 */         PartPose.m_171423_(-4.3F, 12.4161F, -0.534F, -0.2182F, 1.5708F, -3.1416F));
/* 107 */     PartDefinition Body_r26 = body.m_171599_("Body_r26", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-0.9F, -1.8F, 0.3F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 108 */         PartPose.m_171423_(0.0F, 12.0F, 2.0F, -0.2182F, 0.0F, -3.1416F));
/* 109 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", 
/* 110 */         CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)).m_171514_(24, 30).m_171488_(-3.0F, 7.0F, -2.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.351F)).m_171514_(24, 30)
/* 111 */         .m_171488_(-3.0F, 7.0F, 2.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.351F)).m_171514_(20, 26).m_171488_(-3.0F, 7.0F, -2.0F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.301F)).m_171514_(20, 26)
/* 112 */         .m_171488_(1.0F, 7.0F, -2.0F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.301F)), 
/* 113 */         PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 114 */     PartDefinition right_arm_r1 = right_arm.m_171599_("right_arm_r1", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 115 */         PartPose.m_171423_(1.3F, 7.4161F, 0.034F, 0.0F, -1.5708F, 2.9234F));
/* 116 */     PartDefinition right_arm_r2 = right_arm.m_171599_("right_arm_r2", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(-1.034F, 7.4161F, 2.3F, -0.2182F, 0.0F, -3.1416F));
/* 118 */     PartDefinition right_arm_r3 = right_arm.m_171599_("right_arm_r3", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 119 */         PartPose.m_171423_(-0.966F, 7.4161F, -2.3F, 2.9234F, 0.0F, 0.0F));
/* 120 */     PartDefinition right_arm_r4 = right_arm.m_171599_("right_arm_r4", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171480_().m_171488_(-2.5F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(-3.3F, 7.4161F, -0.534F, -0.2182F, 1.5708F, -3.1416F));
/* 122 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", 
/* 123 */         CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)).m_171555_(false).m_171514_(24, 30).m_171480_()
/* 124 */         .m_171488_(-1.0F, 7.0F, -2.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.351F)).m_171555_(false).m_171514_(24, 30).m_171480_().m_171488_(-1.0F, 7.0F, 2.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.351F)).m_171555_(false).m_171514_(20, 26).m_171480_()
/* 125 */         .m_171488_(3.0F, 7.0F, -2.0F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.301F)).m_171555_(false).m_171514_(20, 26).m_171480_().m_171488_(-1.0F, 7.0F, -2.0F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.301F)).m_171555_(false), 
/* 126 */         PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 127 */     PartDefinition right_arm_r5 = left_arm.m_171599_("right_arm_r5", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 128 */         PartPose.m_171423_(-1.3F, 7.4161F, 0.034F, 0.0F, 1.5708F, -2.9234F));
/* 129 */     PartDefinition right_arm_r6 = left_arm.m_171599_("right_arm_r6", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 130 */         PartPose.m_171423_(1.034F, 7.4161F, 2.3F, -0.2182F, 0.0F, 3.1416F));
/* 131 */     PartDefinition right_arm_r7 = left_arm.m_171599_("right_arm_r7", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 132 */         PartPose.m_171423_(0.966F, 7.4161F, -2.3F, 2.9234F, 0.0F, 0.0F));
/* 133 */     PartDefinition right_arm_r8 = left_arm.m_171599_("right_arm_r8", CubeListBuilder.m_171558_().m_171514_(18, 26).m_171488_(-1.5F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 134 */         PartPose.m_171423_(3.3F, 7.4161F, -0.534F, -0.2182F, -1.5708F, 3.1416F));
/* 135 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-2.1F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 136 */         .m_171488_(-1.9352F, 0.4352F, -1.9F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.14F)).m_171514_(0, 0).m_171488_(-1.9352F, 5.4352F, -1.9F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.15F)), PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 137 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", 
/* 138 */         CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-1.9F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 139 */         .m_171488_(-2.0648F, 0.4352F, -1.9F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.14F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-2.0648F, 5.4352F, -1.9F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.15F)).m_171555_(false), 
/* 140 */         PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 141 */     PartDefinition right_boot = partdefinition.m_171599_("right_boot", CubeListBuilder.m_171558_(), PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 142 */     PartDefinition left_boot = partdefinition.m_171599_("left_boot", CubeListBuilder.m_171558_(), PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 143 */     PartDefinition steve = partdefinition.m_171599_("steve", 
/* 144 */         CubeListBuilder.m_171558_().m_171514_(16, 16).m_171488_(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(40, 16).m_171480_().m_171488_(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 145 */         .m_171514_(40, 16).m_171488_(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 16).m_171480_().m_171488_(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 16)
/* 146 */         .m_171488_(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 147 */         PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 148 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 153 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 154 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 155 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 156 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 157 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 158 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 159 */     this.right_boot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 160 */     this.left_boot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 161 */     this.steve.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_ishigori.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */