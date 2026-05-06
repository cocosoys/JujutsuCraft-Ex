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
/*     */ public class Modelclothes_geto<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_geto"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart bone;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart left_leg;
/*     */   public final ModelPart right_boot;
/*     */   public final ModelPart left_boot;
/*     */   public final ModelPart steve;
/*     */   
/*     */   public Modelclothes_geto(ModelPart root) {
/*  37 */     this.head = root.m_171324_("head");
/*  38 */     this.body = root.m_171324_("body");
/*  39 */     this.bone = this.body.m_171324_("bone");
/*  40 */     this.right_arm = root.m_171324_("right_arm");
/*  41 */     this.left_arm = root.m_171324_("left_arm");
/*  42 */     this.right_leg = root.m_171324_("right_leg");
/*  43 */     this.left_leg = root.m_171324_("left_leg");
/*  44 */     this.right_boot = root.m_171324_("right_boot");
/*  45 */     this.left_boot = root.m_171324_("left_boot");
/*  46 */     this.steve = root.m_171324_("steve");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  50 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  51 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  52 */     PartDefinition head = partdefinition.m_171599_("head", 
/*  53 */         CubeListBuilder.m_171558_().m_171514_(32, 48).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.05F)).m_171514_(32, 32).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.45F)), 
/*  54 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  55 */     PartDefinition head_r1 = head.m_171599_("head_r1", CubeListBuilder.m_171558_().m_171514_(8, 56).m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.25F)), 
/*  56 */         PartPose.m_171423_(0.0F, 3.8635F, 4.9383F, 0.2618F, 0.0F, 0.0F));
/*  57 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(4, 56).m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.25F)), 
/*  58 */         PartPose.m_171423_(2.1122F, -3.2067F, 4.7209F, 0.0F, 0.3927F, -0.3927F));
/*  59 */     PartDefinition head_r3 = head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(4, 56).m_171480_().m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(-2.1122F, -3.2067F, 4.7209F, 0.0F, -0.3927F, 0.3927F));
/*  61 */     PartDefinition head_r4 = head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(4, 56).m_171480_().m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  62 */         PartPose.m_171423_(-2.0998F, 2.2635F, 5.4383F, 0.2618F, -0.3927F, 0.3927F));
/*  63 */     PartDefinition head_r5 = head.m_171599_("head_r5", CubeListBuilder.m_171558_().m_171514_(4, 56).m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.25F)), 
/*  64 */         PartPose.m_171423_(2.0998F, 2.2635F, 5.4383F, 0.2618F, 0.3927F, -0.3927F));
/*  65 */     PartDefinition head_r6 = head.m_171599_("head_r6", CubeListBuilder.m_171558_().m_171514_(4, 56).m_171480_().m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  66 */         PartPose.m_171423_(-2.418F, 0.0087F, 5.6942F, 0.4795F, 0.4796F, 0.6974F));
/*  67 */     PartDefinition head_r7 = head.m_171599_("head_r7", CubeListBuilder.m_171558_().m_171514_(4, 56).m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.25F)), 
/*  68 */         PartPose.m_171423_(2.418F, 0.0087F, 5.6942F, 0.4795F, -0.4796F, -0.6974F));
/*  69 */     PartDefinition head_r8 = head.m_171599_("head_r8", CubeListBuilder.m_171558_().m_171514_(4, 56).m_171480_().m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  70 */         PartPose.m_171423_(-1.7855F, -1.7855F, 5.1946F, 0.3927F, -0.1745F, 0.7854F));
/*  71 */     PartDefinition head_r9 = head.m_171599_("head_r9", CubeListBuilder.m_171558_().m_171514_(4, 56).m_171488_(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.25F)), 
/*  72 */         PartPose.m_171423_(1.7855F, -1.7855F, 5.1946F, 0.3927F, 0.1745F, -0.7854F));
/*  73 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.251F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  74 */     PartDefinition Body_r1 = body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(18, 24).m_171488_(-1.0F, -4.0F, -0.1F, 2.0F, 8.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  75 */         PartPose.m_171423_(4.3374F, 15.0437F, -2.3575F, -3.0107F, 0.7854F, -3.1416F));
/*  76 */     PartDefinition Body_r2 = body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(18, 24).m_171480_().m_171488_(-1.0F, -4.0F, -0.1F, 2.0F, 8.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  77 */         PartPose.m_171423_(-4.3374F, 15.0437F, -2.3575F, -3.0107F, -0.7854F, 3.1416F));
/*  78 */     PartDefinition Body_r3 = body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(18, 24).m_171480_().m_171488_(-1.0F, -4.0F, 0.1F, 2.0F, 8.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  79 */         PartPose.m_171423_(-4.3374F, 15.0437F, 2.3575F, 3.0107F, 0.7854F, 3.1416F));
/*  80 */     PartDefinition Body_r4 = body.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(18, 24).m_171488_(-1.0F, -4.0F, 0.1F, 2.0F, 8.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  81 */         PartPose.m_171423_(4.3374F, 15.0437F, 2.3575F, 3.0107F, -0.7854F, -3.1416F));
/*  82 */     PartDefinition Body_r5 = body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(18, 24).m_171488_(-1.5F, -3.6302F, -2.8089F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  83 */         PartPose.m_171423_(2.0F, 15.0306F, 0.0F, -0.1309F, -1.5708F, 0.0F));
/*  84 */     PartDefinition Body_r6 = body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(18, 24).m_171488_(-1.5F, -3.6302F, 2.8089F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  85 */         PartPose.m_171423_(-2.0F, 15.0306F, 0.0F, 0.1309F, -1.5708F, 0.0F));
/*  86 */     PartDefinition Body_r7 = body.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(18, 24).m_171488_(-3.5F, -3.0F, -0.3F, 7.0F, 8.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  87 */         PartPose.m_171423_(0.0F, 14.0F, 3.0F, 0.1309F, 0.0F, 0.0F));
/*  88 */     PartDefinition Body_r8 = body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(18, 24).m_171488_(-3.5F, -3.0F, 0.3F, 7.0F, 8.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  89 */         PartPose.m_171423_(0.0F, 14.0F, -3.0F, -0.1309F, 0.0F, 0.0F));
/*  90 */     PartDefinition bone = body.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.5F, 2.0F, 0.0F));
/*  91 */     PartDefinition Body_r9 = bone.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(54, 12).m_171488_(-0.5F, 0.3F, -2.0F, 1.0F, 0.0F, 4.0F, new CubeDeformation(0.7F)), 
/*  92 */         PartPose.m_171423_(0.5311F, 2.859F, 0.0F, 0.0F, 0.0F, 0.7854F));
/*  93 */     PartDefinition Body_r10 = bone.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(54, 12).m_171488_(0.0F, -2.3F, -2.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.5F)), PartPose.m_171423_(1.0F, 0.2F, 0.0F, 0.0F, 0.0F, 0.1745F));
/*  94 */     PartDefinition Body_r11 = bone.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(49, 0).m_171480_().m_171488_(-2.0F, -4.7387F, -4.4867F, 3.0F, 11.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  95 */         PartPose.m_171423_(-2.2F, 8.0564F, -0.5F, 0.0F, 1.5708F, 0.0873F));
/*  96 */     PartDefinition Body_r12 = bone.m_171599_("Body_r12", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171480_().m_171488_(-4.0F, -5.5F, 0.0F, 8.0F, 11.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  97 */         PartPose.m_171423_(-1.5F, 8.4545F, 3.0417F, 3.0543F, 0.0F, -3.1416F));
/*  98 */     PartDefinition Body_r13 = bone.m_171599_("Body_r13", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(-0.94F, -5.0F, 0.0F, 2.0F, 11.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  99 */         PartPose.m_171423_(-6.1267F, 7.9257F, 2.2657F, 0.0873F, -0.8727F, 0.0F));
/* 100 */     PartDefinition Body_r14 = bone.m_171599_("Body_r14", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171480_().m_171488_(-0.94F, -5.0F, 0.0F, 2.0F, 11.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 101 */         PartPose.m_171423_(-6.1267F, 7.9257F, -2.2657F, -0.0873F, 0.8727F, 0.0F));
/* 102 */     PartDefinition Body_r15 = bone.m_171599_("Body_r15", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171480_().m_171488_(-4.0F, -5.0F, -0.5F, 8.0F, 11.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 103 */         PartPose.m_171423_(-1.5F, 8.0F, -2.5F, -0.0873F, 0.0F, 0.0F));
/* 104 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", 
/* 105 */         CubeListBuilder.m_171558_().m_171514_(37, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.251F)), 
/* 106 */         PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 107 */     PartDefinition right_arm_r1 = right_arm.m_171599_("right_arm_r1", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171488_(-1.0F, -3.135F, 1.6701F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 108 */         PartPose.m_171423_(-1.0F, 2.1661F, 0.0F, 0.1745F, 0.7854F, 0.0F));
/* 109 */     PartDefinition right_arm_r2 = right_arm.m_171599_("right_arm_r2", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171488_(-1.0F, -3.135F, -2.6701F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 110 */         PartPose.m_171423_(-1.0F, 2.1661F, 0.0F, -0.1745F, -0.7854F, 0.0F));
/* 111 */     PartDefinition right_arm_r3 = right_arm.m_171599_("right_arm_r3", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171480_().m_171488_(-1.0F, -3.135F, 1.6701F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 112 */         PartPose.m_171423_(-1.0F, 2.1661F, 0.0F, 0.1745F, -0.7854F, 0.0F));
/* 113 */     PartDefinition right_arm_r4 = right_arm.m_171599_("right_arm_r4", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171480_().m_171488_(-1.0F, -3.135F, -2.6701F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 114 */         PartPose.m_171423_(-1.0F, 2.1661F, 0.0F, -0.1745F, 0.7854F, 0.0F));
/* 115 */     PartDefinition right_arm_r5 = right_arm.m_171599_("right_arm_r5", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171480_().m_171488_(-1.5F, -4.135F, -2.5701F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 116 */         PartPose.m_171423_(-1.0F, 2.6661F, 0.0F, 0.0F, 1.5708F, 0.1745F));
/* 117 */     PartDefinition right_arm_r6 = right_arm.m_171599_("right_arm_r6", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171480_().m_171488_(-1.5F, -4.5F, -0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(-1.0F, 2.6661F, 2.102F, 0.1745F, 0.0F, 0.0F));
/* 119 */     PartDefinition right_arm_r7 = right_arm.m_171599_("right_arm_r7", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171480_().m_171488_(-1.5F, -2.229F, -1.9647F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 120 */         PartPose.m_171423_(-1.0F, 7.701F, 0.0F, 0.6981F, 1.5708F, 0.0F));
/* 121 */     PartDefinition right_arm_r8 = right_arm.m_171599_("right_arm_r8", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171480_().m_171488_(-1.5F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 122 */         PartPose.m_171423_(-1.0F, 7.701F, 1.912F, -0.6981F, 0.0F, 0.0F));
/* 123 */     PartDefinition right_arm_r9 = right_arm.m_171599_("right_arm_r9", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171480_().m_171488_(-1.5F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(-1.0F, 7.701F, -1.912F, 0.6981F, 0.0F, 0.0F));
/* 125 */     PartDefinition right_arm_r10 = right_arm.m_171599_("right_arm_r10", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171480_().m_171488_(0.5F, -4.0F, 0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/* 126 */         PartPose.m_171423_(-3.0F, 2.0F, -3.0F, -0.1745F, 0.0F, 0.0F));
/* 127 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_().m_171514_(37, 16).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 16).m_171480_()
/* 128 */         .m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.251F)).m_171555_(false), PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 129 */     PartDefinition left_arm_r1 = left_arm.m_171599_("left_arm_r1", CubeListBuilder.m_171558_().m_171514_(56, 3).m_171480_().m_171488_(-1.2F, 1.365F, 1.9001F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false).m_171514_(0, 20).m_171480_()
/* 130 */         .m_171488_(-1.0F, -3.135F, 1.6701F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), PartPose.m_171423_(1.0F, 2.1661F, 0.0F, 0.1745F, -0.7854F, 0.0F));
/* 131 */     PartDefinition left_arm_r2 = left_arm.m_171599_("left_arm_r2", 
/* 132 */         CubeListBuilder.m_171558_().m_171514_(56, 3).m_171488_(-1.5F, 0.5F, -0.3F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.251F)).m_171514_(0, 20).m_171488_(-1.5F, -4.5F, -0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 133 */         PartPose.m_171423_(1.0F, 2.6661F, 2.102F, 0.1745F, 0.0F, 0.0F));
/* 134 */     PartDefinition left_arm_r3 = left_arm.m_171599_("left_arm_r3", 
/* 135 */         CubeListBuilder.m_171558_().m_171514_(56, 3).m_171488_(-1.0F, 1.365F, 1.9001F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.251F)).m_171514_(0, 20).m_171488_(-1.0F, -3.135F, 1.6701F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 136 */         PartPose.m_171423_(1.0F, 2.1661F, 0.0F, 0.1745F, 0.7854F, 0.0F));
/* 137 */     PartDefinition left_arm_r4 = left_arm.m_171599_("left_arm_r4", CubeListBuilder.m_171558_().m_171514_(57, 4).m_171488_(0.0F, 3.0F, 0.0F, 1.0F, 0.0F, 0.0F, new CubeDeformation(0.261F)), 
/* 138 */         PartPose.m_171423_(6.6326F, 1.516F, 0.8F, 0.0F, 2.3562F, 0.7854F));
/* 139 */     PartDefinition left_arm_r5 = left_arm.m_171599_("left_arm_r5", CubeListBuilder.m_171558_().m_171514_(57, 4).m_171488_(0.0F, 3.0F, 0.0F, 1.0F, 0.0F, 0.0F, new CubeDeformation(0.251F)), 
/* 140 */         PartPose.m_171423_(6.6326F, 1.516F, -0.8F, 0.0F, -2.3562F, 0.7854F));
/* 141 */     PartDefinition left_arm_r6 = left_arm.m_171599_("left_arm_r6", 
/* 142 */         CubeListBuilder.m_171558_().m_171514_(56, 3).m_171488_(-1.5F, 0.865F, -2.7701F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.251F)).m_171514_(0, 20).m_171488_(-1.5F, -4.135F, -2.5701F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 143 */         PartPose.m_171423_(1.0F, 2.6661F, 0.0F, 0.0F, -1.5708F, -0.1745F));
/* 144 */     PartDefinition left_arm_r7 = left_arm.m_171599_("left_arm_r7", 
/* 145 */         CubeListBuilder.m_171558_().m_171514_(56, 3).m_171488_(-1.0F, 1.365F, -2.9001F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.251F)).m_171514_(0, 20).m_171488_(-1.0F, -3.135F, -2.6701F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 146 */         PartPose.m_171423_(1.0F, 2.1661F, 0.0F, -0.1745F, -0.7854F, 0.0F));
/* 147 */     PartDefinition left_arm_r8 = left_arm.m_171599_("left_arm_r8", CubeListBuilder.m_171558_().m_171514_(56, 3).m_171480_().m_171488_(-1.2F, 1.365F, -2.9101F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false).m_171514_(0, 20).m_171480_()
/* 148 */         .m_171488_(-1.0F, -3.135F, -2.6701F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)).m_171555_(false), PartPose.m_171423_(1.0F, 2.1661F, 0.0F, -0.1745F, 0.7854F, 0.0F));
/* 149 */     PartDefinition left_arm_r9 = left_arm.m_171599_("left_arm_r9", 
/* 150 */         CubeListBuilder.m_171558_().m_171514_(56, 3).m_171488_(-3.5F, 1.0F, 0.3F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.251F)).m_171514_(0, 20).m_171488_(-3.5F, -4.0F, 0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 151 */         PartPose.m_171423_(3.0F, 2.0F, -3.0F, -0.1745F, 0.0F, 0.0F));
/* 152 */     PartDefinition left_arm_r10 = left_arm.m_171599_("left_arm_r10", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171488_(-1.5F, -2.229F, -1.9647F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 153 */         PartPose.m_171423_(1.0F, 7.701F, 0.0F, 0.6981F, -1.5708F, 0.0F));
/* 154 */     PartDefinition left_arm_r11 = left_arm.m_171599_("left_arm_r11", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171488_(-1.5F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 155 */         PartPose.m_171423_(1.0F, 7.701F, 1.912F, -0.6981F, 0.0F, 0.0F));
/* 156 */     PartDefinition left_arm_r12 = left_arm.m_171599_("left_arm_r12", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171488_(-1.5F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.251F)), 
/* 157 */         PartPose.m_171423_(1.0F, 7.701F, -1.912F, 0.6981F, 0.0F, 0.0F));
/* 158 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", 
/* 159 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-2.0F, -0.0648F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.14F)).m_171514_(8, 4).m_171480_()
/* 160 */         .m_171488_(-1.5F, 7.3904F, -3.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(8, 4).m_171480_().m_171488_(-1.5F, 7.3904F, 2.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(48, 0)
/* 161 */         .m_171488_(-2.0F, 9.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.1F)), 
/* 162 */         PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 163 */     PartDefinition right_leg_r1 = right_leg.m_171599_("right_leg_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.4F, -12.0F, 1.7F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 164 */         PartPose.m_171423_(1.9F, 12.1932F, 0.5763F, 0.0873F, 0.0F, 0.0F));
/* 165 */     PartDefinition right_leg_r2 = right_leg.m_171599_("right_leg_r2", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -4.7903F, 1.3058F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 166 */         PartPose.m_171423_(1.9F, 7.2493F, -1.9937F, -0.9599F, 0.0F, 0.0F));
/* 167 */     PartDefinition right_leg_r3 = right_leg.m_171599_("right_leg_r3", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -4.2324F, 2.0565F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 168 */         PartPose.m_171423_(1.9F, 8.3144F, -1.9672F, -0.9599F, 0.0F, 0.0F));
/* 169 */     PartDefinition right_leg_r4 = right_leg.m_171599_("right_leg_r4", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4261F, -0.8962F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 170 */         PartPose.m_171423_(2.1141F, 6.9006F, -1.5013F, 0.9599F, -0.7854F, 0.0F));
/* 171 */     PartDefinition right_leg_r5 = right_leg.m_171599_("right_leg_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -5.8895F, -0.5446F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 172 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, -0.0873F, -0.7854F, 0.0F));
/* 173 */     PartDefinition right_leg_r6 = right_leg.m_171599_("right_leg_r6", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 1.4898F, -0.8631F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 174 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, 0.0F, -0.7854F, 0.0F));
/* 175 */     PartDefinition right_leg_r7 = right_leg.m_171599_("right_leg_r7", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.7211F, -2.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 176 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, 0.9599F, -0.7854F, 0.0F));
/* 177 */     PartDefinition right_leg_r8 = right_leg.m_171599_("right_leg_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -5.8895F, -0.4554F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 178 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, 0.0873F, 0.7854F, 0.0F));
/* 179 */     PartDefinition right_leg_r9 = right_leg.m_171599_("right_leg_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.4F, -11.7761F, -2.8269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 180 */         PartPose.m_171423_(0.397F, 11.9812F, -1.9F, 0.0F, -1.5708F, -0.0873F));
/* 181 */     PartDefinition right_leg_r10 = right_leg.m_171599_("right_leg_r10", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -7.4128F, -2.132F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 182 */         PartPose.m_171423_(-4.0754F, 9.8959F, -1.9F, 0.0F, -1.5708F, 0.9599F));
/* 183 */     PartDefinition right_leg_r11 = right_leg.m_171599_("right_leg_r11", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4261F, -0.1038F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 184 */         PartPose.m_171423_(2.1141F, 6.9006F, 1.5013F, -0.9599F, 0.7854F, 0.0F));
/* 185 */     PartDefinition right_leg_r12 = right_leg.m_171599_("right_leg_r12", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 1.4898F, -0.1369F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 186 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, 0.0F, 0.7854F, 0.0F));
/* 187 */     PartDefinition right_leg_r13 = right_leg.m_171599_("right_leg_r13", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -4.6096F, -3.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 188 */         PartPose.m_171423_(-0.0333F, 12.0F, -1.9F, 0.0F, -1.5708F, 0.0F));
/* 189 */     PartDefinition right_leg_r14 = right_leg.m_171599_("right_leg_r14", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -6.8392F, -2.9511F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 190 */         PartPose.m_171423_(-4.0754F, 9.8959F, -1.9F, 0.0F, -1.5708F, 0.9599F));
/* 191 */     PartDefinition right_leg_r15 = right_leg.m_171599_("right_leg_r15", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.7211F, 1.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 192 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, -0.9599F, 0.7854F, 0.0F));
/* 193 */     PartDefinition right_leg_r16 = right_leg.m_171599_("right_leg_r16", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.7211F, 1.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false).m_171514_(8, 4).m_171480_()
/* 194 */         .m_171488_(-0.5F, -0.4261F, -0.1038F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, -0.9599F, -0.7854F, 0.0F));
/* 195 */     PartDefinition right_leg_r17 = right_leg.m_171599_("right_leg_r17", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.4898F, -0.1369F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 196 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, 0.0F, -0.7854F, 0.0F));
/* 197 */     PartDefinition right_leg_r18 = right_leg.m_171599_("right_leg_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -5.8895F, -0.4554F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 198 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, 0.0873F, -0.7854F, 0.0F));
/* 199 */     PartDefinition right_leg_r19 = right_leg.m_171599_("right_leg_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -5.8895F, -0.5446F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 200 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, -0.0873F, 0.7854F, 0.0F));
/* 201 */     PartDefinition right_leg_r20 = right_leg.m_171599_("right_leg_r20", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, -0.4261F, -0.8962F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false).m_171514_(8, 4).m_171480_()
/* 202 */         .m_171488_(-0.5F, 0.7211F, -2.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, 0.9599F, 0.7854F, 0.0F));
/* 203 */     PartDefinition right_leg_r21 = right_leg.m_171599_("right_leg_r21", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.4898F, -0.8631F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 204 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, 0.0F, 0.7854F, 0.0F));
/* 205 */     PartDefinition right_leg_r22 = right_leg.m_171599_("right_leg_r22", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -7.4128F, -2.132F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 206 */         PartPose.m_171423_(4.0754F, 8.8959F, -1.9F, 0.0F, 1.5708F, -0.9599F));
/* 207 */     PartDefinition right_leg_r23 = right_leg.m_171599_("right_leg_r23", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -6.8392F, -2.9511F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 208 */         PartPose.m_171423_(4.0754F, 9.8959F, -1.9F, 0.0F, 1.5708F, -0.9599F));
/* 209 */     PartDefinition right_leg_r24 = right_leg.m_171599_("right_leg_r24", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -5.6096F, -3.2529F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 210 */         PartPose.m_171423_(0.0333F, 12.0F, -1.9F, 0.0F, 1.5708F, 0.0F));
/* 211 */     PartDefinition right_leg_r25 = right_leg.m_171599_("right_leg_r25", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-0.47F, 0.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 212 */         PartPose.m_171423_(-2.0538F, 8.9677F, 2.1F, -1.3526F, 0.7854F, 3.1416F));
/* 213 */     PartDefinition right_leg_r26 = right_leg.m_171599_("right_leg_r26", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.53F, 0.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 214 */         PartPose.m_171423_(2.0538F, 8.9677F, 2.1F, -1.3526F, -0.7854F, -3.1416F));
/* 215 */     PartDefinition right_leg_r27 = right_leg.m_171599_("right_leg_r27", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.53F, 0.1F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 216 */         PartPose.m_171423_(2.0538F, 8.9677F, -2.1F, 1.3526F, 0.7854F, -3.1416F));
/* 217 */     PartDefinition right_leg_r28 = right_leg.m_171599_("right_leg_r28", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-0.47F, 0.1F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 218 */         PartPose.m_171423_(-2.0538F, 8.9677F, -2.1F, 1.3526F, -0.7854F, 3.1416F));
/* 219 */     PartDefinition right_leg_r29 = right_leg.m_171599_("right_leg_r29", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 220 */         PartPose.m_171423_(-2.0538F, 8.7677F, 0.0F, 0.0F, -1.5708F, -1.789F));
/* 221 */     PartDefinition right_leg_r30 = right_leg.m_171599_("right_leg_r30", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-1.5F, -0.4F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 222 */         PartPose.m_171423_(2.0538F, 8.7677F, 0.0F, 0.0F, 1.5708F, 1.789F));
/* 223 */     PartDefinition right_leg_r31 = right_leg.m_171599_("right_leg_r31", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.4F, -11.7761F, -2.8269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 224 */         PartPose.m_171423_(-0.397F, 11.9812F, -1.9F, 0.0F, 1.5708F, 0.0873F));
/* 225 */     PartDefinition right_leg_r32 = right_leg.m_171599_("right_leg_r32", CubeListBuilder.m_171558_().m_171514_(6, 3).m_171480_().m_171488_(-3.5F, -0.5F, -1.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 226 */         PartPose.m_171423_(2.0F, 7.1177F, 2.5965F, -1.1781F, 0.0F, 0.0F));
/* 227 */     PartDefinition right_leg_r33 = right_leg.m_171599_("right_leg_r33", CubeListBuilder.m_171558_().m_171514_(6, 3).m_171480_().m_171488_(-3.5F, -0.5F, -0.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 228 */         PartPose.m_171423_(2.0F, 7.1177F, -2.5965F, 1.1781F, 0.0F, 0.0F));
/* 229 */     PartDefinition right_leg_r34 = right_leg.m_171599_("right_leg_r34", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-1.4333F, -2.4051F, -0.9446F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 230 */         PartPose.m_171423_(-0.0667F, 8.7676F, 0.0F, -1.789F, 0.0F, 0.0F));
/* 231 */     PartDefinition right_leg_r35 = right_leg.m_171599_("right_leg_r35", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-1.4333F, -2.4051F, -0.0554F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 232 */         PartPose.m_171423_(-0.0667F, 8.7676F, 0.0F, 1.789F, 0.0F, 0.0F));
/* 233 */     PartDefinition right_leg_r36 = right_leg.m_171599_("right_leg_r36", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -4.2324F, -3.0565F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 234 */         PartPose.m_171423_(1.9F, 8.3144F, 1.9672F, 0.9599F, 0.0F, 0.0F));
/* 235 */     PartDefinition right_leg_r37 = right_leg.m_171599_("right_leg_r37", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.4F, -12.0F, -2.7F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 236 */         PartPose.m_171423_(1.9F, 12.1932F, -0.5763F, -0.0873F, 0.0F, 0.0F));
/* 237 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", 
/* 238 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 239 */         .m_171488_(-2.0F, -0.0648F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.14F)).m_171555_(false).m_171514_(8, 4).m_171488_(-1.5F, 7.3904F, -3.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171514_(8, 4)
/* 240 */         .m_171488_(-1.5F, 7.3904F, 2.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171514_(48, 0).m_171480_().m_171488_(-2.0F, 9.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 241 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 242 */     PartDefinition left_leg_r1 = left_leg.m_171599_("left_leg_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.4F, -12.0F, 1.7F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 243 */         PartPose.m_171423_(-1.9F, 12.1932F, 0.5763F, 0.0873F, 0.0F, 0.0F));
/* 244 */     PartDefinition left_leg_r2 = left_leg.m_171599_("left_leg_r2", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -4.7903F, 1.3058F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 245 */         PartPose.m_171423_(-1.9F, 7.2493F, -1.9937F, -0.9599F, 0.0F, 0.0F));
/* 246 */     PartDefinition left_leg_r3 = left_leg.m_171599_("left_leg_r3", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -4.2324F, 2.0565F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 247 */         PartPose.m_171423_(-1.9F, 8.3144F, -1.9672F, -0.9599F, 0.0F, 0.0F));
/* 248 */     PartDefinition left_leg_r4 = left_leg.m_171599_("left_leg_r4", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, -0.4261F, -0.8962F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 249 */         PartPose.m_171423_(-2.1141F, 6.9006F, -1.5013F, 0.9599F, 0.7854F, 0.0F));
/* 250 */     PartDefinition left_leg_r5 = left_leg.m_171599_("left_leg_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -5.8895F, -0.5446F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 251 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, -0.0873F, 0.7854F, 0.0F));
/* 252 */     PartDefinition left_leg_r6 = left_leg.m_171599_("left_leg_r6", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 1.4898F, -0.8631F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 253 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, 0.0F, 0.7854F, 0.0F));
/* 254 */     PartDefinition left_leg_r7 = left_leg.m_171599_("left_leg_r7", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.7211F, -2.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 255 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, 0.9599F, 0.7854F, 0.0F));
/* 256 */     PartDefinition left_leg_r8 = left_leg.m_171599_("left_leg_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -5.8895F, -0.4554F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 257 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, 0.0873F, -0.7854F, 0.0F));
/* 258 */     PartDefinition left_leg_r9 = left_leg.m_171599_("left_leg_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.4F, -11.7761F, -2.8269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 259 */         PartPose.m_171423_(-0.397F, 11.9812F, -1.9F, 0.0F, 1.5708F, 0.0873F));
/* 260 */     PartDefinition left_leg_r10 = left_leg.m_171599_("left_leg_r10", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -7.4128F, -2.132F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 261 */         PartPose.m_171423_(4.0754F, 9.8959F, -1.9F, 0.0F, 1.5708F, -0.9599F));
/* 262 */     PartDefinition left_leg_r11 = left_leg.m_171599_("left_leg_r11", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, -0.4261F, -0.1038F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 263 */         PartPose.m_171423_(-2.1141F, 6.9006F, 1.5013F, -0.9599F, -0.7854F, 0.0F));
/* 264 */     PartDefinition left_leg_r12 = left_leg.m_171599_("left_leg_r12", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 1.4898F, -0.1369F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 265 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, 0.0F, -0.7854F, 0.0F));
/* 266 */     PartDefinition left_leg_r13 = left_leg.m_171599_("left_leg_r13", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -4.6096F, -3.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 267 */         PartPose.m_171423_(0.0333F, 12.0F, -1.9F, 0.0F, 1.5708F, 0.0F));
/* 268 */     PartDefinition left_leg_r14 = left_leg.m_171599_("left_leg_r14", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -6.8392F, -2.9511F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 269 */         PartPose.m_171423_(4.0754F, 9.8959F, -1.9F, 0.0F, 1.5708F, -0.9599F));
/* 270 */     PartDefinition left_leg_r15 = left_leg.m_171599_("left_leg_r15", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.7211F, 1.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 271 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, -0.9599F, -0.7854F, 0.0F));
/* 272 */     PartDefinition left_leg_r16 = left_leg.m_171599_("left_leg_r16", 
/* 273 */         CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.7211F, 1.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171514_(8, 4).m_171488_(-1.5F, -0.4261F, -0.1038F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 274 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, -0.9599F, 0.7854F, 0.0F));
/* 275 */     PartDefinition left_leg_r17 = left_leg.m_171599_("left_leg_r17", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.4898F, -0.1369F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 276 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, 0.0F, 0.7854F, 0.0F));
/* 277 */     PartDefinition left_leg_r18 = left_leg.m_171599_("left_leg_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -5.8895F, -0.4554F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 278 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, 0.0873F, 0.7854F, 0.0F));
/* 279 */     PartDefinition left_leg_r19 = left_leg.m_171599_("left_leg_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -5.8895F, -0.5446F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 280 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, -0.0873F, -0.7854F, 0.0F));
/* 281 */     PartDefinition left_leg_r20 = left_leg.m_171599_("left_leg_r20", 
/* 282 */         CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4261F, -0.8962F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171514_(8, 4).m_171488_(-1.5F, 0.7211F, -2.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 283 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, 0.9599F, -0.7854F, 0.0F));
/* 284 */     PartDefinition left_leg_r21 = left_leg.m_171599_("left_leg_r21", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.4898F, -0.8631F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 285 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, 0.0F, -0.7854F, 0.0F));
/* 286 */     PartDefinition left_leg_r22 = left_leg.m_171599_("left_leg_r22", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -7.4128F, -2.132F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 287 */         PartPose.m_171423_(-4.0754F, 8.8959F, -1.9F, 0.0F, -1.5708F, 0.9599F));
/* 288 */     PartDefinition left_leg_r23 = left_leg.m_171599_("left_leg_r23", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -6.8392F, -2.9511F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 289 */         PartPose.m_171423_(-4.0754F, 9.8959F, -1.9F, 0.0F, -1.5708F, 0.9599F));
/* 290 */     PartDefinition left_leg_r24 = left_leg.m_171599_("left_leg_r24", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -5.6096F, -3.2529F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 291 */         PartPose.m_171423_(-0.0333F, 12.0F, -1.9F, 0.0F, -1.5708F, 0.0F));
/* 292 */     PartDefinition left_leg_r25 = left_leg.m_171599_("left_leg_r25", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.53F, 0.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 293 */         PartPose.m_171423_(2.0538F, 8.9677F, 2.1F, -1.3526F, -0.7854F, -3.1416F));
/* 294 */     PartDefinition left_leg_r26 = left_leg.m_171599_("left_leg_r26", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-0.47F, 0.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 295 */         PartPose.m_171423_(-2.0538F, 8.9677F, 2.1F, -1.3526F, 0.7854F, 3.1416F));
/* 296 */     PartDefinition left_leg_r27 = left_leg.m_171599_("left_leg_r27", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-0.47F, 0.1F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 297 */         PartPose.m_171423_(-2.0538F, 8.9677F, -2.1F, 1.3526F, -0.7854F, 3.1416F));
/* 298 */     PartDefinition left_leg_r28 = left_leg.m_171599_("left_leg_r28", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.53F, 0.1F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 299 */         PartPose.m_171423_(2.0538F, 8.9677F, -2.1F, 1.3526F, 0.7854F, -3.1416F));
/* 300 */     PartDefinition left_leg_r29 = left_leg.m_171599_("left_leg_r29", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-1.5F, -0.4F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 301 */         PartPose.m_171423_(2.0538F, 8.7677F, 0.0F, 0.0F, 1.5708F, 1.789F));
/* 302 */     PartDefinition left_leg_r30 = left_leg.m_171599_("left_leg_r30", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 303 */         PartPose.m_171423_(-2.0538F, 8.7677F, 0.0F, 0.0F, -1.5708F, -1.789F));
/* 304 */     PartDefinition left_leg_r31 = left_leg.m_171599_("left_leg_r31", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.4F, -11.7761F, -2.8269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 305 */         PartPose.m_171423_(0.397F, 11.9812F, -1.9F, 0.0F, -1.5708F, -0.0873F));
/* 306 */     PartDefinition left_leg_r32 = left_leg.m_171599_("left_leg_r32", CubeListBuilder.m_171558_().m_171514_(6, 3).m_171488_(0.5F, -0.5F, -1.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 307 */         PartPose.m_171423_(-2.0F, 7.1177F, 2.5965F, -1.1781F, 0.0F, 0.0F));
/* 308 */     PartDefinition left_leg_r33 = left_leg.m_171599_("left_leg_r33", CubeListBuilder.m_171558_().m_171514_(6, 3).m_171488_(0.5F, -0.5F, -0.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 309 */         PartPose.m_171423_(-2.0F, 7.1177F, -2.5965F, 1.1781F, 0.0F, 0.0F));
/* 310 */     PartDefinition left_leg_r34 = left_leg.m_171599_("left_leg_r34", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5667F, -2.4051F, -0.9446F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 311 */         PartPose.m_171423_(0.0667F, 8.7676F, 0.0F, -1.789F, 0.0F, 0.0F));
/* 312 */     PartDefinition left_leg_r35 = left_leg.m_171599_("left_leg_r35", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5667F, -2.4051F, -0.0554F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 313 */         PartPose.m_171423_(0.0667F, 8.7676F, 0.0F, 1.789F, 0.0F, 0.0F));
/* 314 */     PartDefinition left_leg_r36 = left_leg.m_171599_("left_leg_r36", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -4.2324F, -3.0565F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 315 */         PartPose.m_171423_(-1.9F, 8.3144F, 1.9672F, 0.9599F, 0.0F, 0.0F));
/* 316 */     PartDefinition left_leg_r37 = left_leg.m_171599_("left_leg_r37", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.4F, -12.0F, -2.7F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 317 */         PartPose.m_171423_(-1.9F, 12.1932F, -0.5763F, -0.0873F, 0.0F, 0.0F));
/* 318 */     PartDefinition right_boot = partdefinition.m_171599_("right_boot", 
/* 319 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 19).m_171488_(0.0F, 10.99F, -1.99F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.2F)).m_171514_(-3, 19)
/* 320 */         .m_171488_(-2.0F, 9.7F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.2F)).m_171514_(32, 19).m_171488_(-4.0F, 10.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.8F)), 
/* 321 */         PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 322 */     PartDefinition right_boot_r1 = right_boot.m_171599_("right_boot_r1", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 0.0F, 3.0F, new CubeDeformation(0.19F)), 
/* 323 */         PartPose.m_171423_(0.0F, 10.4F, 1.45F, 0.7854F, 0.0F, 0.0F));
/* 324 */     PartDefinition right_boot_r2 = right_boot.m_171599_("right_boot_r2", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171488_(-2.0F, 0.0F, -1.0F, 4.0F, 0.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 325 */         PartPose.m_171423_(0.0F, 11.2F, -1.1F, -0.3491F, 0.0F, 0.0F));
/* 326 */     PartDefinition left_boot = partdefinition.m_171599_("left_boot", 
/* 327 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 19).m_171480_().m_171488_(0.0F, 10.99F, -1.99F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.2F))
/* 328 */         .m_171555_(false).m_171514_(-3, 19).m_171480_().m_171488_(-2.0F, 9.7F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(32, 19).m_171480_().m_171488_(-4.0F, 10.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.8F))
/* 329 */         .m_171555_(false), 
/* 330 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 331 */     PartDefinition left_boot_r1 = left_boot.m_171599_("left_boot_r1", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 0.0F, 3.0F, new CubeDeformation(0.19F)).m_171555_(false), 
/* 332 */         PartPose.m_171423_(0.0F, 10.4F, 1.45F, 0.7854F, 0.0F, 0.0F));
/* 333 */     PartDefinition left_boot_r2 = left_boot.m_171599_("left_boot_r2", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171480_().m_171488_(-2.0F, 0.0F, -1.0F, 4.0F, 0.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 334 */         PartPose.m_171423_(0.0F, 11.2F, -1.1F, -0.3491F, 0.0F, 0.0F));
/* 335 */     PartDefinition steve = partdefinition.m_171599_("steve", 
/* 336 */         CubeListBuilder.m_171558_().m_171514_(16, 16).m_171488_(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(40, 16).m_171480_().m_171488_(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 337 */         .m_171514_(40, 16).m_171488_(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 16).m_171480_().m_171488_(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 16)
/* 338 */         .m_171488_(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 339 */         PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 340 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 345 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 346 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 347 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 348 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 349 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 350 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 351 */     this.right_boot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 352 */     this.left_boot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 353 */     this.steve.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_geto.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */