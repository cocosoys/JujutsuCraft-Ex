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
/*     */ public class Modelclothes_zenin<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_zenin"), "main");
/*     */   public final ModelPart armorHead;
/*     */   public final ModelPart armorBody;
/*     */   public final ModelPart armorRightArm;
/*     */   public final ModelPart armorLeftArm;
/*     */   public final ModelPart armorRightLeg;
/*     */   public final ModelPart armorLeftLeg;
/*     */   public final ModelPart armorRightBoot;
/*     */   public final ModelPart armorLeftBoot;
/*     */   
/*     */   public Modelclothes_zenin(ModelPart root) {
/*  35 */     this.armorHead = root.m_171324_("armorHead");
/*  36 */     this.armorBody = root.m_171324_("armorBody");
/*  37 */     this.armorRightArm = root.m_171324_("armorRightArm");
/*  38 */     this.armorLeftArm = root.m_171324_("armorLeftArm");
/*  39 */     this.armorRightLeg = root.m_171324_("armorRightLeg");
/*  40 */     this.armorLeftLeg = root.m_171324_("armorLeftLeg");
/*  41 */     this.armorRightBoot = root.m_171324_("armorRightBoot");
/*  42 */     this.armorLeftBoot = root.m_171324_("armorLeftBoot");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  46 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  47 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  48 */     PartDefinition armorHead = partdefinition.m_171599_("armorHead", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  49 */     PartDefinition armorBody = partdefinition.m_171599_("armorBody", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.251F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  50 */     PartDefinition armorRightArm = partdefinition.m_171599_("armorRightArm", 
/*  51 */         CubeListBuilder.m_171558_().m_171514_(40, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 48).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)), 
/*  52 */         PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/*  53 */     PartDefinition armorLeftArm = partdefinition.m_171599_("armorLeftArm", CubeListBuilder.m_171558_().m_171514_(40, 16).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/*  54 */         .m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)).m_171555_(false), PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/*  55 */     PartDefinition armorRightLeg = partdefinition.m_171599_("armorRightLeg", 
/*  56 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(37, 1).m_171488_(-1.8352F, -0.0648F, -1.9F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.14F)), 
/*  57 */         PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/*  58 */     PartDefinition right_leg_leggins_r1 = armorRightLeg.m_171599_("right_leg_leggins_r1", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-4.3187F, -11.3883F, -7.3F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  59 */         PartPose.m_171423_(4.0233F, 12.4681F, -5.1187F, 0.0F, 1.5708F, 0.1309F));
/*  60 */     PartDefinition right_leg_leggins_r2 = armorRightLeg.m_171599_("right_leg_leggins_r2", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-5.1059F, -11.7254F, -2.0077F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  61 */         PartPose.m_171423_(1.5415F, 12.2139F, -4.1669F, -0.1396F, 0.7854F, 0.0F));
/*  62 */     PartDefinition right_leg_leggins_r3 = armorRightLeg.m_171599_("right_leg_leggins_r3", 
/*  63 */         CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-1.0422F, -11.7799F, -1.8931F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171514_(37, 1).m_171488_(-3.7F, -11.7799F, -1.8931F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  64 */         PartPose.m_171423_(2.0F, 12.1506F, -1.4885F, -0.1309F, 0.0F, 0.0F));
/*  65 */     PartDefinition right_leg_leggins_r4 = armorRightLeg.m_171599_("right_leg_leggins_r4", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.6363F, -11.7254F, -2.0077F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  66 */         PartPose.m_171423_(1.3624F, 12.2139F, -1.5208F, -0.1396F, -0.7854F, 0.0F));
/*  67 */     PartDefinition right_leg_leggins_r5 = armorRightLeg.m_171599_("right_leg_leggins_r5", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.4234F, -11.3883F, -7.3F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  68 */         PartPose.m_171423_(-3.7654F, 12.4681F, -1.3766F, 0.0F, -1.5708F, -0.1309F));
/*  69 */     PartDefinition right_leg_leggins_r6 = armorRightLeg.m_171599_("right_leg_leggins_r6", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.6363F, -11.7254F, 2.0077F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  70 */         PartPose.m_171423_(1.3624F, 12.2139F, 1.5208F, 0.1396F, 0.7854F, 0.0F));
/*  71 */     PartDefinition right_leg_leggins_r7 = armorRightLeg.m_171599_("right_leg_leggins_r7", 
/*  72 */         CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.0718F, -11.3883F, 7.3117F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(37, 1).m_171488_(-0.4234F, -11.3883F, 7.3F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  73 */         PartPose.m_171423_(-3.7654F, 12.4681F, 1.3766F, 0.0F, 1.5708F, -0.1309F));
/*  74 */     PartDefinition right_leg_leggins_r8 = armorRightLeg.m_171599_("right_leg_leggins_r8", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-1.9282F, -10.8844F, 11.0539F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  75 */         PartPose.m_171423_(7.7654F, 12.4681F, 1.3766F, 0.0F, -1.5708F, 0.1309F));
/*  76 */     PartDefinition right_leg_leggins_r9 = armorRightLeg.m_171599_("right_leg_leggins_r9", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-2.3999F, -11.8344F, 1.9915F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  77 */         PartPose.m_171423_(2.0F, 12.1354F, 1.4409F, 0.1309F, 0.0F, 0.0F));
/*  78 */     PartDefinition right_leg_leggins_r10 = armorRightLeg.m_171599_("right_leg_leggins_r10", 
/*  79 */         CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-3.7F, -11.7799F, 1.8931F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171514_(37, 1).m_171488_(-1.0422F, -11.7799F, 1.8931F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  80 */         PartPose.m_171423_(2.0F, 12.1506F, 1.4885F, 0.1309F, 0.0F, 0.0F));
/*  81 */     PartDefinition right_leg_leggins_r11 = armorRightLeg.m_171599_("right_leg_leggins_r11", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-5.1059F, -11.7254F, 2.0077F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  82 */         PartPose.m_171423_(1.5415F, 12.2139F, 4.1669F, 0.1396F, -0.7854F, 0.0F));
/*  83 */     PartDefinition right_leg_leggins_r12 = armorRightLeg.m_171599_("right_leg_leggins_r12", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-4.3187F, -11.3883F, 7.3F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  84 */         PartPose.m_171423_(4.0233F, 12.4681F, 5.1187F, 0.0F, -1.5708F, 0.1309F));
/*  85 */     PartDefinition right_leg_leggins_r13 = armorRightLeg.m_171599_("right_leg_leggins_r13", 
/*  86 */         CubeListBuilder.m_171558_().m_171514_(37, 1).m_171488_(-0.8882F, -11.8344F, -1.9915F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(37, 0).m_171488_(-2.3999F, -11.8344F, -1.9915F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  87 */         PartPose.m_171423_(2.0F, 12.1354F, -1.4409F, -0.1309F, 0.0F, 0.0F));
/*  88 */     PartDefinition armorLeftLeg = partdefinition.m_171599_("armorLeftLeg", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(37, 1).m_171480_()
/*  89 */         .m_171488_(-2.1648F, -0.0648F, -1.9F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.14F)).m_171555_(false), PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/*  90 */     PartDefinition left_leg_leggins_r1 = armorLeftLeg.m_171599_("left_leg_leggins_r1", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(3.3187F, -11.3883F, -7.3F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  91 */         PartPose.m_171423_(-4.0233F, 12.4681F, -5.1187F, 0.0F, -1.5708F, -0.1309F));
/*  92 */     PartDefinition left_leg_leggins_r2 = armorLeftLeg.m_171599_("left_leg_leggins_r2", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(3.1059F, -11.7254F, -2.0077F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  93 */         PartPose.m_171423_(-1.5415F, 12.2139F, -4.1669F, -0.1396F, -0.7854F, 0.0F));
/*  94 */     PartDefinition left_leg_leggins_r3 = armorLeftLeg.m_171599_("left_leg_leggins_r3", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(0.0422F, -11.7799F, -1.8931F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false)
/*  95 */         .m_171514_(37, 1).m_171480_().m_171488_(2.7F, -11.7799F, -1.8931F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(-2.0F, 12.1506F, -1.4885F, -0.1309F, 0.0F, 0.0F));
/*  96 */     PartDefinition left_leg_leggins_r4 = armorLeftLeg.m_171599_("left_leg_leggins_r4", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-1.3637F, -11.7254F, -2.0077F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  97 */         PartPose.m_171423_(-1.3624F, 12.2139F, -1.5208F, -0.1396F, 0.7854F, 0.0F));
/*  98 */     PartDefinition left_leg_leggins_r5 = armorLeftLeg.m_171599_("left_leg_leggins_r5", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-0.5766F, -11.3883F, -7.3F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  99 */         PartPose.m_171423_(3.7654F, 12.4681F, -1.3766F, 0.0F, 1.5708F, 0.1309F));
/* 100 */     PartDefinition left_leg_leggins_r6 = armorLeftLeg.m_171599_("left_leg_leggins_r6", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-1.3637F, -11.7254F, 2.0077F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 101 */         PartPose.m_171423_(-1.3624F, 12.2139F, 1.5208F, 0.1396F, -0.7854F, 0.0F));
/* 102 */     PartDefinition left_leg_leggins_r7 = armorLeftLeg.m_171599_("left_leg_leggins_r7", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-1.9282F, -11.3883F, 7.3117F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false)
/* 103 */         .m_171514_(37, 1).m_171480_().m_171488_(-0.5766F, -11.3883F, 7.3F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(3.7654F, 12.4681F, 1.3766F, 0.0F, -1.5708F, 0.1309F));
/* 104 */     PartDefinition left_leg_leggins_r8 = armorLeftLeg.m_171599_("left_leg_leggins_r8", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-0.0718F, -10.8844F, 11.0539F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 105 */         PartPose.m_171423_(-7.7654F, 12.4681F, 1.3766F, 0.0F, 1.5708F, -0.1309F));
/* 106 */     PartDefinition left_leg_leggins_r9 = armorLeftLeg.m_171599_("left_leg_leggins_r9", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(0.3999F, -11.8344F, 1.9915F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 107 */         PartPose.m_171423_(-2.0F, 12.1354F, 1.4409F, 0.1309F, 0.0F, 0.0F));
/* 108 */     PartDefinition left_leg_leggins_r10 = armorLeftLeg.m_171599_("left_leg_leggins_r10", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(2.7F, -11.7799F, 1.8931F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false)
/* 109 */         .m_171514_(37, 1).m_171480_().m_171488_(0.0422F, -11.7799F, 1.8931F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(-2.0F, 12.1506F, 1.4885F, 0.1309F, 0.0F, 0.0F));
/* 110 */     PartDefinition left_leg_leggins_r11 = armorLeftLeg.m_171599_("left_leg_leggins_r11", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(3.1059F, -11.7254F, 2.0077F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(-1.5415F, 12.2139F, 4.1669F, 0.1396F, 0.7854F, 0.0F));
/* 112 */     PartDefinition left_leg_leggins_r12 = armorLeftLeg.m_171599_("left_leg_leggins_r12", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(3.3187F, -11.3883F, 7.3F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 113 */         PartPose.m_171423_(-4.0233F, 12.4681F, 5.1187F, 0.0F, 1.5708F, -0.1309F));
/* 114 */     PartDefinition left_leg_leggins_r13 = armorLeftLeg.m_171599_("left_leg_leggins_r13", CubeListBuilder.m_171558_().m_171514_(37, 1).m_171480_().m_171488_(-0.1118F, -11.8344F, -1.9915F, 1.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false)
/* 115 */         .m_171514_(37, 0).m_171480_().m_171488_(0.3999F, -11.8344F, -1.9915F, 2.0F, 10.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), PartPose.m_171423_(-2.0F, 12.1354F, -1.4409F, -0.1309F, 0.0F, 0.0F));
/* 116 */     PartDefinition armorRightBoot = partdefinition.m_171599_("armorRightBoot", 
/* 117 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 20).m_171488_(-4.0F, 10.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.8F)).m_171514_(0, 20)
/* 118 */         .m_171488_(-4.0F, 10.0F, -3.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-1.81F)).m_171514_(0, 20).m_171488_(-4.0F, 10.0F, -1.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-1.81F)).m_171514_(0, 15)
/* 119 */         .m_171488_(0.0F, 10.99F, -1.99F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.2F)).m_171514_(0, 15).m_171488_(-2.0F, 10.9F, -2.0F, 4.0F, 0.0F, 2.0F, new CubeDeformation(0.2F)).m_171514_(0, 15)
/* 120 */         .m_171488_(-2.0F, 11.0F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.19F)), 
/* 121 */         PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 122 */     PartDefinition armorLeftBoot = partdefinition.m_171599_("armorLeftBoot", 
/* 123 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 20).m_171480_().m_171488_(-4.0F, 10.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.8F))
/* 124 */         .m_171555_(false).m_171514_(0, 20).m_171480_().m_171488_(-4.0F, 10.0F, -3.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-1.81F)).m_171555_(false).m_171514_(0, 20).m_171480_().m_171488_(-4.0F, 10.0F, -1.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-1.81F))
/* 125 */         .m_171555_(false).m_171514_(0, 15).m_171480_().m_171488_(0.0F, 10.99F, -1.99F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(0, 15).m_171480_().m_171488_(-2.0F, 10.9F, -2.0F, 4.0F, 0.0F, 2.0F, new CubeDeformation(0.2F))
/* 126 */         .m_171555_(false).m_171514_(0, 15).m_171480_().m_171488_(-2.0F, 11.0F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.19F)).m_171555_(false), 
/* 127 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 128 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 133 */     this.armorHead.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 134 */     this.armorBody.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 135 */     this.armorRightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 136 */     this.armorLeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 137 */     this.armorRightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 138 */     this.armorLeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 139 */     this.armorRightBoot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 140 */     this.armorLeftBoot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_zenin.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */