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
/*     */ public class Modelclothes_uraume<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_uraume"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart right_leg_leggins;
/*     */   public final ModelPart left_leg_leggins;
/*     */   public final ModelPart right_leg_boot;
/*     */   public final ModelPart left_leg_boot;
/*     */   public final ModelPart steve;
/*     */   
/*     */   public Modelclothes_uraume(ModelPart root) {
/*  36 */     this.head = root.m_171324_("head");
/*  37 */     this.body = root.m_171324_("body");
/*  38 */     this.right_arm = root.m_171324_("right_arm");
/*  39 */     this.left_arm = root.m_171324_("left_arm");
/*  40 */     this.right_leg_leggins = root.m_171324_("right_leg_leggins");
/*  41 */     this.left_leg_leggins = root.m_171324_("left_leg_leggins");
/*  42 */     this.right_leg_boot = root.m_171324_("right_leg_boot");
/*  43 */     this.left_leg_boot = root.m_171324_("left_leg_boot");
/*  44 */     this.steve = root.m_171324_("steve");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  48 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  49 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  50 */     PartDefinition head = partdefinition.m_171599_("head", 
/*  51 */         CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)).m_171514_(32, 32).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.45F)), 
/*  52 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  53 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(15, 15).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 32)
/*  54 */         .m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.261F)).m_171514_(54, 53).m_171488_(3.0F, 0.0F, -2.0F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.301F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  55 */     PartDefinition Body_r1 = body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(48, 52).m_171480_().m_171488_(-6.0398F, -4.7158F, -3.0722F, 7.0F, 6.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  56 */         PartPose.m_171423_(-2.6398F, 10.9373F, -0.5F, 3.0543F, 0.0F, 3.0543F));
/*  57 */     PartDefinition Body_r2 = body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(48, 52).m_171480_().m_171488_(-0.9602F, -4.7158F, -3.0722F, 7.0F, 6.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  58 */         PartPose.m_171423_(-2.6398F, 10.9373F, 0.5F, -0.0873F, 0.0F, -0.0873F));
/*  59 */     PartDefinition Body_r3 = body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(48, 52).m_171480_().m_171488_(-4.0F, -2.7443F, -2.9227F, 8.0F, 6.0F, 0.0F, new CubeDeformation(0.261F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(0.3386F, 14.6921F, 0.0F, 3.0543F, 0.0F, 3.098F));
/*  61 */     PartDefinition Body_r4 = body.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(48, 52).m_171488_(0.1784F, -4.5719F, -5.0697F, 2.0F, 12.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  62 */         PartPose.m_171423_(-0.3F, 10.5373F, 0.5F, -0.0873F, -0.8727F, 0.0F));
/*  63 */     PartDefinition Body_r5 = body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(49, 52).m_171488_(-1.5F, -4.5552F, -5.2608F, 3.0F, 12.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  64 */         PartPose.m_171423_(-0.3F, 10.5373F, 0.0F, 0.0F, -1.5708F, -0.0873F));
/*  65 */     PartDefinition Body_r6 = body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(48, 52).m_171480_().m_171488_(0.1784F, -4.5719F, 5.0697F, 2.0F, 12.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  66 */         PartPose.m_171423_(-0.3F, 10.5373F, -0.5F, 0.0873F, 0.8727F, 0.0F));
/*  67 */     PartDefinition Body_r7 = body.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(48, 52).m_171488_(0.6809F, -5.9138F, 0.9857F, 2.0F, 12.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  68 */         PartPose.m_171423_(-4.4495F, 11.9239F, 0.0F, 0.1237F, -0.8572F, -0.0324F));
/*  69 */     PartDefinition Body_r8 = body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(48, 52).m_171480_().m_171488_(0.6809F, -5.9138F, -0.9857F, 2.0F, 12.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  70 */         PartPose.m_171423_(-4.4495F, 11.9239F, 0.0F, -0.0495F, 0.8875F, 0.0244F));
/*  71 */     PartDefinition Body_r9 = body.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(49, 52).m_171480_().m_171488_(-1.5F, -5.9719F, -0.3213F, 3.0F, 12.0F, 0.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  72 */         PartPose.m_171423_(-4.4495F, 11.9239F, 0.0F, 2.0496F, 1.5426F, 2.1322F));
/*  73 */     PartDefinition Body_r10 = body.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(48, 52).m_171480_().m_171488_(-4.0F, -2.7443F, -2.9227F, 8.0F, 6.0F, 0.0F, new CubeDeformation(0.261F)).m_171555_(false), 
/*  74 */         PartPose.m_171423_(0.3386F, 14.6921F, 0.0F, -0.0873F, 0.0F, -0.0436F));
/*  75 */     PartDefinition Body_r11 = body.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(54, 55).m_171488_(-0.5F, -1.0F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.291F)), 
/*  76 */         PartPose.m_171423_(3.129F, 3.9698F, 0.0F, 0.0F, 0.0F, 0.2618F));
/*  77 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", 
/*  78 */         CubeListBuilder.m_171558_().m_171514_(41, 15).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 48).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)), 
/*  79 */         PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/*  80 */     PartDefinition RightArm_r1 = right_arm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(10, 49).m_171480_().m_171488_(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  81 */         PartPose.m_171423_(-1.0071F, 3.883F, 1.0436F, 2.7794F, -0.7519F, -2.8883F));
/*  82 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_().m_171514_(41, 15).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(32, 32).m_171480_()
/*  83 */         .m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)).m_171555_(false), PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/*  84 */     PartDefinition LeftArm_r1 = left_arm.m_171599_("LeftArm_r1", CubeListBuilder.m_171558_().m_171514_(42, 32).m_171488_(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  85 */         PartPose.m_171423_(1.0071F, 3.883F, 1.0436F, 2.7794F, 0.7519F, 2.8883F));
/*  86 */     PartDefinition right_leg_leggins = partdefinition.m_171599_("right_leg_leggins", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(32, 18)
/*  87 */         .m_171488_(-1.8352F, -0.0648F, -1.9F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.14F)).m_171514_(48, 0).m_171488_(-1.8352F, 7.7352F, -1.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.34F)), PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/*  88 */     PartDefinition right_leg_leggins_r1 = right_leg_leggins.m_171599_("right_leg_leggins_r1", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-4.3187F, -11.3883F, -7.3F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  89 */         PartPose.m_171423_(4.0233F, 12.4681F, -5.1187F, 0.0F, 1.5708F, 0.1309F));
/*  90 */     PartDefinition right_leg_leggins_r2 = right_leg_leggins.m_171599_("right_leg_leggins_r2", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-5.1059F, -11.7254F, -2.0077F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  91 */         PartPose.m_171423_(1.5415F, 12.2139F, -4.1669F, -0.1396F, 0.7854F, 0.0F));
/*  92 */     PartDefinition right_leg_leggins_r3 = right_leg_leggins.m_171599_("right_leg_leggins_r3", 
/*  93 */         CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-1.0422F, -11.7799F, -1.8931F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)).m_171514_(37, 1).m_171488_(-3.7F, -11.7799F, -1.8931F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  94 */         PartPose.m_171423_(2.0F, 12.1506F, -1.4885F, -0.1309F, 0.0F, 0.0F));
/*  95 */     PartDefinition right_leg_leggins_r4 = right_leg_leggins.m_171599_("right_leg_leggins_r4", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.6363F, -11.7254F, -2.0077F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  96 */         PartPose.m_171423_(1.3624F, 12.2139F, -1.5208F, -0.1396F, -0.7854F, 0.0F));
/*  97 */     PartDefinition right_leg_leggins_r5 = right_leg_leggins.m_171599_("right_leg_leggins_r5", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.4234F, -11.3883F, -7.3F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  98 */         PartPose.m_171423_(-3.7654F, 12.4681F, -1.3766F, 0.0F, -1.5708F, -0.1309F));
/*  99 */     PartDefinition right_leg_leggins_r6 = right_leg_leggins.m_171599_("right_leg_leggins_r6", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.6363F, -11.7254F, 2.0077F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 100 */         PartPose.m_171423_(1.3624F, 12.2139F, 1.5208F, 0.1396F, 0.7854F, 0.0F));
/* 101 */     PartDefinition right_leg_leggins_r7 = right_leg_leggins.m_171599_("right_leg_leggins_r7", 
/* 102 */         CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.0718F, -11.3883F, 7.3117F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(37, 1).m_171488_(-0.4234F, -11.3883F, 7.3F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)), 
/* 103 */         PartPose.m_171423_(-3.7654F, 12.4681F, 1.3766F, 0.0F, 1.5708F, -0.1309F));
/* 104 */     PartDefinition right_leg_leggins_r8 = right_leg_leggins.m_171599_("right_leg_leggins_r8", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-1.9282F, -10.8844F, 11.0539F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 105 */         PartPose.m_171423_(7.7654F, 12.4681F, 1.3766F, 0.0F, -1.5708F, 0.1309F));
/* 106 */     PartDefinition right_leg_leggins_r9 = right_leg_leggins.m_171599_("right_leg_leggins_r9", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-2.3999F, -11.8344F, 1.9915F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 107 */         PartPose.m_171423_(2.0F, 12.1354F, 1.4409F, 0.1309F, 0.0F, 0.0F));
/* 108 */     PartDefinition right_leg_leggins_r10 = right_leg_leggins.m_171599_("right_leg_leggins_r10", 
/* 109 */         CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-3.7F, -11.7799F, 1.8931F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)).m_171514_(37, 1).m_171488_(-1.0422F, -11.7799F, 1.8931F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)), 
/* 110 */         PartPose.m_171423_(2.0F, 12.1506F, 1.4885F, 0.1309F, 0.0F, 0.0F));
/* 111 */     PartDefinition right_leg_leggins_r11 = right_leg_leggins.m_171599_("right_leg_leggins_r11", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-5.1059F, -11.7254F, 2.0077F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 112 */         PartPose.m_171423_(1.5415F, 12.2139F, 4.1669F, 0.1396F, -0.7854F, 0.0F));
/* 113 */     PartDefinition right_leg_leggins_r12 = right_leg_leggins.m_171599_("right_leg_leggins_r12", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-4.3187F, -11.3883F, 7.3F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)), 
/* 114 */         PartPose.m_171423_(4.0233F, 12.4681F, 5.1187F, 0.0F, -1.5708F, 0.1309F));
/* 115 */     PartDefinition right_leg_leggins_r13 = right_leg_leggins.m_171599_("right_leg_leggins_r13", 
/* 116 */         CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.8882F, -11.8344F, -1.9915F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(37, 0).m_171488_(-2.3999F, -11.8344F, -1.9915F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 117 */         PartPose.m_171423_(2.0F, 12.1354F, -1.4409F, -0.1309F, 0.0F, 0.0F));
/* 118 */     PartDefinition left_leg_leggins = partdefinition.m_171599_("left_leg_leggins", 
/* 119 */         CubeListBuilder.m_171558_().m_171514_(0, 13).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(32, 18).m_171480_()
/* 120 */         .m_171488_(-2.1648F, -0.0648F, -1.9F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.14F)).m_171555_(false).m_171514_(48, 0).m_171480_().m_171488_(-2.1648F, 7.7352F, -1.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.34F)).m_171555_(false), 
/* 121 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 122 */     PartDefinition left_leg_leggins_r1 = left_leg_leggins.m_171599_("left_leg_leggins_r1", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(3.3187F, -11.3883F, -7.3F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 123 */         PartPose.m_171423_(-4.0233F, 12.4681F, -5.1187F, 0.0F, -1.5708F, -0.1309F));
/* 124 */     PartDefinition left_leg_leggins_r2 = left_leg_leggins.m_171599_("left_leg_leggins_r2", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(3.1059F, -11.7254F, -2.0077F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 125 */         PartPose.m_171423_(-1.5415F, 12.2139F, -4.1669F, -0.1396F, -0.7854F, 0.0F));
/* 126 */     PartDefinition left_leg_leggins_r3 = left_leg_leggins.m_171599_("left_leg_leggins_r3", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(0.0422F, -11.7799F, -1.8931F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false)
/* 127 */         .m_171514_(37, 1).m_171480_().m_171488_(2.7F, -11.7799F, -1.8931F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(-2.0F, 12.1506F, -1.4885F, -0.1309F, 0.0F, 0.0F));
/* 128 */     PartDefinition left_leg_leggins_r4 = left_leg_leggins.m_171599_("left_leg_leggins_r4", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-1.3637F, -11.7254F, -2.0077F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 129 */         PartPose.m_171423_(-1.3624F, 12.2139F, -1.5208F, -0.1396F, 0.7854F, 0.0F));
/* 130 */     PartDefinition left_leg_leggins_r5 = left_leg_leggins.m_171599_("left_leg_leggins_r5", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-0.5766F, -11.3883F, -7.3F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 131 */         PartPose.m_171423_(3.7654F, 12.4681F, -1.3766F, 0.0F, 1.5708F, 0.1309F));
/* 132 */     PartDefinition left_leg_leggins_r6 = left_leg_leggins.m_171599_("left_leg_leggins_r6", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-1.3637F, -11.7254F, 2.0077F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 133 */         PartPose.m_171423_(-1.3624F, 12.2139F, 1.5208F, 0.1396F, -0.7854F, 0.0F));
/* 134 */     PartDefinition left_leg_leggins_r7 = left_leg_leggins.m_171599_("left_leg_leggins_r7", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-1.9282F, -11.3883F, 7.3117F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 135 */         PartPose.m_171423_(3.7654F, 12.4681F, 1.3766F, 0.0F, -1.5708F, 0.1309F));
/* 136 */     PartDefinition left_leg_leggins_r8 = left_leg_leggins.m_171599_("left_leg_leggins_r8", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-0.0718F, -10.8844F, 11.0539F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 137 */         PartPose.m_171423_(-7.7654F, 12.4681F, 1.3766F, 0.0F, 1.5708F, -0.1309F));
/* 138 */     PartDefinition left_leg_leggins_r9 = left_leg_leggins.m_171599_("left_leg_leggins_r9", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(0.3999F, -11.8344F, 1.9915F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 139 */         PartPose.m_171423_(-2.0F, 12.1354F, 1.4409F, 0.1309F, 0.0F, 0.0F));
/* 140 */     PartDefinition left_leg_leggins_r10 = left_leg_leggins.m_171599_("left_leg_leggins_r10", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(2.7F, -11.7799F, 1.8931F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false)
/* 141 */         .m_171514_(37, 1).m_171480_().m_171488_(0.0422F, -11.7799F, 1.8931F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(-2.0F, 12.1506F, 1.4885F, 0.1309F, 0.0F, 0.0F));
/* 142 */     PartDefinition left_leg_leggins_r11 = left_leg_leggins.m_171599_("left_leg_leggins_r11", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(3.1059F, -11.7254F, 2.0077F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 143 */         PartPose.m_171423_(-1.5415F, 12.2139F, 4.1669F, 0.1396F, 0.7854F, 0.0F));
/* 144 */     PartDefinition left_leg_leggins_r12 = left_leg_leggins.m_171599_("left_leg_leggins_r12", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(3.3187F, -11.3883F, 7.3F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 145 */         PartPose.m_171423_(-4.0233F, 12.4681F, 5.1187F, 0.0F, 1.5708F, -0.1309F));
/* 146 */     PartDefinition left_leg_leggins_r13 = left_leg_leggins.m_171599_("left_leg_leggins_r13", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-0.1118F, -11.8344F, -1.9915F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false)
/* 147 */         .m_171514_(37, 0).m_171480_().m_171488_(0.3999F, -11.8344F, -1.9915F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), PartPose.m_171423_(-2.0F, 12.1354F, -1.4409F, -0.1309F, 0.0F, 0.0F));
/* 148 */     PartDefinition right_leg_boot = partdefinition.m_171599_("right_leg_boot", 
/* 149 */         CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 20).m_171488_(-4.0F, 10.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.8F)).m_171514_(0, 20)
/* 150 */         .m_171488_(-4.0F, 10.0F, -3.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-1.81F)).m_171514_(0, 20).m_171488_(-4.0F, 10.0F, -1.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-1.81F)).m_171514_(0, 15)
/* 151 */         .m_171488_(0.0F, 10.99F, -1.99F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.2F)).m_171514_(0, 15).m_171488_(-2.0F, 10.9F, -2.0F, 4.0F, 0.0F, 2.0F, new CubeDeformation(0.2F)).m_171514_(0, 15)
/* 152 */         .m_171488_(-2.0F, 11.0F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.19F)), 
/* 153 */         PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 154 */     PartDefinition left_leg_boot = partdefinition.m_171599_("left_leg_boot", 
/* 155 */         CubeListBuilder.m_171558_().m_171514_(0, 13).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 20).m_171480_().m_171488_(-4.0F, 10.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.8F))
/* 156 */         .m_171555_(false).m_171514_(0, 20).m_171480_().m_171488_(-4.0F, 10.0F, -3.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-1.81F)).m_171555_(false).m_171514_(0, 20).m_171480_().m_171488_(-4.0F, 10.0F, -1.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-1.81F))
/* 157 */         .m_171555_(false).m_171514_(0, 15).m_171480_().m_171488_(0.0F, 10.99F, -1.99F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(0, 15).m_171480_().m_171488_(-2.0F, 10.9F, -2.0F, 4.0F, 0.0F, 2.0F, new CubeDeformation(0.2F))
/* 158 */         .m_171555_(false).m_171514_(0, 15).m_171480_().m_171488_(-2.0F, 11.0F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.19F)).m_171555_(false), 
/* 159 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 160 */     PartDefinition steve = partdefinition.m_171599_("steve", 
/* 161 */         CubeListBuilder.m_171558_().m_171514_(16, 16).m_171488_(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(40, 16).m_171480_().m_171488_(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 162 */         .m_171514_(40, 16).m_171488_(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 16).m_171480_().m_171488_(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 16)
/* 163 */         .m_171488_(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 164 */         PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 165 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 170 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 171 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 172 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 173 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 174 */     this.right_leg_leggins.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 175 */     this.left_leg_leggins.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 176 */     this.right_leg_boot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 177 */     this.left_leg_boot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 178 */     this.steve.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_uraume.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */