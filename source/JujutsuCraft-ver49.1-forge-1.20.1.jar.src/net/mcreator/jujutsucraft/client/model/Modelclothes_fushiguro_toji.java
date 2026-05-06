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
/*     */ public class Modelclothes_fushiguro_toji<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_fushiguro_toji"), "main");
/*     */   public final ModelPart body;
/*     */   public final ModelPart himo;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart left_leg;
/*     */   public final ModelPart steve;
/*     */   
/*     */   public Modelclothes_fushiguro_toji(ModelPart root) {
/*  34 */     this.body = root.m_171324_("body");
/*  35 */     this.himo = this.body.m_171324_("himo");
/*  36 */     this.right_arm = root.m_171324_("right_arm");
/*  37 */     this.left_arm = root.m_171324_("left_arm");
/*  38 */     this.right_leg = root.m_171324_("right_leg");
/*  39 */     this.left_leg = root.m_171324_("left_leg");
/*  40 */     this.steve = root.m_171324_("steve");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  44 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  45 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  46 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.251F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  47 */     PartDefinition himo = body.m_171599_("himo", 
/*  48 */         CubeListBuilder.m_171558_().m_171514_(26, 25).m_171488_(-3.0F, -0.85F, -2.83F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(26, 25).m_171488_(-3.0F, -0.55F, -2.83F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(26, 25).m_171480_()
/*  49 */         .m_171488_(-3.0F, -0.55F, -2.83F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(26, 25).m_171480_().m_171488_(-3.0F, -0.85F, -2.83F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/*  50 */         PartPose.m_171419_(2.5F, 11.9F, 0.0F));
/*  51 */     PartDefinition right_himo_r1 = himo.m_171599_("right_himo_r1", CubeListBuilder.m_171558_().m_171514_(26, 25).m_171480_().m_171488_(-0.9907F, -1.7169F, -0.7271F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(26, 25).m_171480_()
/*  52 */         .m_171488_(-0.9907F, -2.1169F, -0.7271F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(-3.3695F, 1.2169F, -2.0822F, 0.0F, 0.1745F, 0.0F));
/*  53 */     PartDefinition right_himo_r2 = himo.m_171599_("right_himo_r2", CubeListBuilder.m_171558_().m_171514_(26, 27).m_171480_().m_171488_(-0.3F, -2.0F, 0.6F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.7F)).m_171555_(false), 
/*  54 */         PartPose.m_171423_(-3.56F, 1.3471F, -3.5724F, -0.0872F, 0.0F, 0.0436F));
/*  55 */     PartDefinition right_himo_r3 = himo.m_171599_("right_himo_r3", CubeListBuilder.m_171558_().m_171514_(26, 27).m_171480_().m_171488_(-0.5F, -2.2F, 0.6F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.7F)).m_171555_(false), 
/*  56 */         PartPose.m_171423_(-3.56F, 1.3471F, -3.5724F, -0.0872F, 0.0F, 0.2618F));
/*  57 */     PartDefinition right_himo_r4 = himo.m_171599_("right_himo_r4", CubeListBuilder.m_171558_().m_171514_(26, 27).m_171480_().m_171488_(-0.8F, -2.4F, 0.6F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.7F)).m_171555_(false), 
/*  58 */         PartPose.m_171423_(-3.56F, 1.3471F, -3.5424F, -0.0872F, 0.0F, 0.2618F));
/*  59 */     PartDefinition left_himo_r1 = himo.m_171599_("left_himo_r1", CubeListBuilder.m_171558_().m_171514_(26, 27).m_171488_(-1.2F, -2.4F, 0.6F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.7F)), 
/*  60 */         PartPose.m_171423_(-1.44F, 1.3471F, -3.5424F, -0.0872F, 0.0F, -0.2618F));
/*  61 */     PartDefinition left_himo_r2 = himo.m_171599_("left_himo_r2", CubeListBuilder.m_171558_().m_171514_(26, 27).m_171488_(-1.5F, -2.2F, 0.6F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.7F)), 
/*  62 */         PartPose.m_171423_(-1.44F, 1.3471F, -3.5724F, -0.0872F, 0.0F, -0.2618F));
/*  63 */     PartDefinition left_himo_r3 = himo.m_171599_("left_himo_r3", CubeListBuilder.m_171558_().m_171514_(26, 27).m_171488_(-1.7F, -2.0F, 0.6F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.7F)), 
/*  64 */         PartPose.m_171423_(-1.44F, 1.3471F, -3.5724F, -0.0872F, 0.0F, -0.0436F));
/*  65 */     PartDefinition left_himo_r4 = himo.m_171599_("left_himo_r4", 
/*  66 */         CubeListBuilder.m_171558_().m_171514_(26, 25).m_171488_(-1.0093F, -2.1169F, -0.7271F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).m_171514_(26, 25).m_171488_(-1.0093F, -1.7169F, -0.7271F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), 
/*  67 */         PartPose.m_171423_(-1.6305F, 1.2169F, -2.0822F, 0.0F, -0.1745F, 0.0F));
/*  68 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/*  69 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)).m_171555_(false), 
/*  70 */         PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/*  71 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", 
/*  72 */         CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-2.0F, -0.0648F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.14F)).m_171514_(8, 4).m_171480_()
/*  73 */         .m_171488_(-1.5F, 7.3904F, -3.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(8, 4).m_171480_().m_171488_(-1.5F, 7.3904F, 2.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/*  74 */         PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/*  75 */     PartDefinition right_leg_r1 = right_leg.m_171599_("right_leg_r1", CubeListBuilder.m_171558_().m_171514_(6, 3).m_171480_().m_171488_(-3.5F, -0.5F, -1.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/*  76 */         PartPose.m_171423_(2.0F, 7.1177F, 2.5965F, -1.1781F, 0.0F, 0.0F));
/*  77 */     PartDefinition right_leg_r2 = right_leg.m_171599_("right_leg_r2", CubeListBuilder.m_171558_().m_171514_(6, 3).m_171480_().m_171488_(-3.5F, -0.5F, -0.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/*  78 */         PartPose.m_171423_(2.0F, 7.1177F, -2.5965F, 1.1781F, 0.0F, 0.0F));
/*  79 */     PartDefinition right_leg_r3 = right_leg.m_171599_("right_leg_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.4F, -12.0F, 1.7F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  80 */         PartPose.m_171423_(1.9F, 12.1932F, 0.5763F, 0.0873F, 0.0F, 0.0F));
/*  81 */     PartDefinition right_leg_r4 = right_leg.m_171599_("right_leg_r4", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -4.2324F, 2.0565F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/*  82 */         PartPose.m_171423_(1.9F, 8.3144F, -1.9672F, -0.9599F, 0.0F, 0.0F));
/*  83 */     PartDefinition right_leg_r5 = right_leg.m_171599_("right_leg_r5", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4261F, -0.8962F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/*  84 */         PartPose.m_171423_(2.1141F, 6.9006F, -1.5013F, 0.9599F, -0.7854F, 0.0F));
/*  85 */     PartDefinition right_leg_r6 = right_leg.m_171599_("right_leg_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -5.8895F, -0.5446F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  86 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, -0.0873F, -0.7854F, 0.0F));
/*  87 */     PartDefinition right_leg_r7 = right_leg.m_171599_("right_leg_r7", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 1.4898F, -0.8631F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)), 
/*  88 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, 0.0F, -0.7854F, 0.0F));
/*  89 */     PartDefinition right_leg_r8 = right_leg.m_171599_("right_leg_r8", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.7211F, -2.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/*  90 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, 0.9599F, -0.7854F, 0.0F));
/*  91 */     PartDefinition right_leg_r9 = right_leg.m_171599_("right_leg_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -5.8895F, -0.4554F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  92 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, 0.0873F, 0.7854F, 0.0F));
/*  93 */     PartDefinition right_leg_r10 = right_leg.m_171599_("right_leg_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.4F, -11.7761F, -2.8269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  94 */         PartPose.m_171423_(0.397F, 11.9812F, -1.9F, 0.0F, -1.5708F, -0.0873F));
/*  95 */     PartDefinition right_leg_r11 = right_leg.m_171599_("right_leg_r11", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -7.4128F, -2.132F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/*  96 */         PartPose.m_171423_(-4.0754F, 9.8959F, -1.9F, 0.0F, -1.5708F, 0.9599F));
/*  97 */     PartDefinition right_leg_r12 = right_leg.m_171599_("right_leg_r12", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4261F, -0.1038F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/*  98 */         PartPose.m_171423_(2.1141F, 6.9006F, 1.5013F, -0.9599F, 0.7854F, 0.0F));
/*  99 */     PartDefinition right_leg_r13 = right_leg.m_171599_("right_leg_r13", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 1.4898F, -0.1369F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 100 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, 0.0F, 0.7854F, 0.0F));
/* 101 */     PartDefinition right_leg_r14 = right_leg.m_171599_("right_leg_r14", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -4.6096F, -3.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 102 */         PartPose.m_171423_(-0.0333F, 12.0F, -1.9F, 0.0F, -1.5708F, 0.0F));
/* 103 */     PartDefinition right_leg_r15 = right_leg.m_171599_("right_leg_r15", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -6.8392F, -2.9511F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 104 */         PartPose.m_171423_(-4.0754F, 9.8959F, -1.9F, 0.0F, -1.5708F, 0.9599F));
/* 105 */     PartDefinition right_leg_r16 = right_leg.m_171599_("right_leg_r16", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.7211F, 1.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 106 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, -0.9599F, 0.7854F, 0.0F));
/* 107 */     PartDefinition right_leg_r17 = right_leg.m_171599_("right_leg_r17", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.7211F, 1.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false).m_171514_(8, 4).m_171480_()
/* 108 */         .m_171488_(-0.5F, -0.4261F, -0.1038F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, -0.9599F, -0.7854F, 0.0F));
/* 109 */     PartDefinition right_leg_r18 = right_leg.m_171599_("right_leg_r18", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.4898F, -0.1369F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 110 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, 0.0F, -0.7854F, 0.0F));
/* 111 */     PartDefinition right_leg_r19 = right_leg.m_171599_("right_leg_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -5.8895F, -0.4554F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 112 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, 0.0873F, -0.7854F, 0.0F));
/* 113 */     PartDefinition right_leg_r20 = right_leg.m_171599_("right_leg_r20", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -5.8895F, -0.5446F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 114 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, -0.0873F, 0.7854F, 0.0F));
/* 115 */     PartDefinition right_leg_r21 = right_leg.m_171599_("right_leg_r21", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, -0.4261F, -0.8962F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false).m_171514_(8, 4).m_171480_()
/* 116 */         .m_171488_(-0.5F, 0.7211F, -2.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, 0.9599F, 0.7854F, 0.0F));
/* 117 */     PartDefinition right_leg_r22 = right_leg.m_171599_("right_leg_r22", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.4898F, -0.8631F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, 0.0F, 0.7854F, 0.0F));
/* 119 */     PartDefinition right_leg_r23 = right_leg.m_171599_("right_leg_r23", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -7.4128F, -2.132F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 120 */         PartPose.m_171423_(4.0754F, 8.8959F, -1.9F, 0.0F, 1.5708F, -0.9599F));
/* 121 */     PartDefinition right_leg_r24 = right_leg.m_171599_("right_leg_r24", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -6.8392F, -2.9511F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 122 */         PartPose.m_171423_(4.0754F, 9.8959F, -1.9F, 0.0F, 1.5708F, -0.9599F));
/* 123 */     PartDefinition right_leg_r25 = right_leg.m_171599_("right_leg_r25", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -5.6096F, -3.2529F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(0.0333F, 12.0F, -1.9F, 0.0F, 1.5708F, 0.0F));
/* 125 */     PartDefinition right_leg_r26 = right_leg.m_171599_("right_leg_r26", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-0.47F, 0.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 126 */         PartPose.m_171423_(-2.0538F, 8.9677F, 2.1F, -1.3526F, 0.7854F, 3.1416F));
/* 127 */     PartDefinition right_leg_r27 = right_leg.m_171599_("right_leg_r27", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.53F, 0.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 128 */         PartPose.m_171423_(2.0538F, 8.9677F, 2.1F, -1.3526F, -0.7854F, -3.1416F));
/* 129 */     PartDefinition right_leg_r28 = right_leg.m_171599_("right_leg_r28", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.53F, 0.1F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 130 */         PartPose.m_171423_(2.0538F, 8.9677F, -2.1F, 1.3526F, 0.7854F, -3.1416F));
/* 131 */     PartDefinition right_leg_r29 = right_leg.m_171599_("right_leg_r29", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-0.47F, 0.1F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 132 */         PartPose.m_171423_(-2.0538F, 8.9677F, -2.1F, 1.3526F, -0.7854F, 3.1416F));
/* 133 */     PartDefinition right_leg_r30 = right_leg.m_171599_("right_leg_r30", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 134 */         PartPose.m_171423_(-2.0538F, 8.7677F, 0.0F, 0.0F, -1.5708F, -1.789F));
/* 135 */     PartDefinition right_leg_r31 = right_leg.m_171599_("right_leg_r31", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-1.5F, -0.4F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 136 */         PartPose.m_171423_(2.0538F, 8.7677F, 0.0F, 0.0F, 1.5708F, 1.789F));
/* 137 */     PartDefinition right_leg_r32 = right_leg.m_171599_("right_leg_r32", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.4F, -11.7761F, -2.8269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 138 */         PartPose.m_171423_(-0.397F, 11.9812F, -1.9F, 0.0F, 1.5708F, 0.0873F));
/* 139 */     PartDefinition right_leg_r33 = right_leg.m_171599_("right_leg_r33", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-1.4333F, -2.4051F, -0.9446F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 140 */         PartPose.m_171423_(-0.0667F, 8.7676F, 0.0F, -1.789F, 0.0F, 0.0F));
/* 141 */     PartDefinition right_leg_r34 = right_leg.m_171599_("right_leg_r34", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-1.4333F, -2.4051F, -0.0554F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 142 */         PartPose.m_171423_(-0.0667F, 8.7676F, 0.0F, 1.789F, 0.0F, 0.0F));
/* 143 */     PartDefinition right_leg_r35 = right_leg.m_171599_("right_leg_r35", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -4.2324F, -3.0565F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 144 */         PartPose.m_171423_(1.9F, 8.3144F, 1.9672F, 0.9599F, 0.0F, 0.0F));
/* 145 */     PartDefinition right_leg_r36 = right_leg.m_171599_("right_leg_r36", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.4F, -12.0F, -2.7F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 146 */         PartPose.m_171423_(1.9F, 12.1932F, -0.5763F, -0.0873F, 0.0F, 0.0F));
/* 147 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", 
/* 148 */         CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 149 */         .m_171488_(-2.0F, -0.0648F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.14F)).m_171555_(false).m_171514_(8, 4).m_171488_(-1.5F, 7.3904F, -3.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171514_(8, 4)
/* 150 */         .m_171488_(-1.5F, 7.3904F, 2.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 151 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 152 */     PartDefinition left_leg_r1 = left_leg.m_171599_("left_leg_r1", CubeListBuilder.m_171558_().m_171514_(6, 3).m_171488_(0.5F, -0.5F, -1.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 153 */         PartPose.m_171423_(-2.0F, 7.1177F, 2.5965F, -1.1781F, 0.0F, 0.0F));
/* 154 */     PartDefinition left_leg_r2 = left_leg.m_171599_("left_leg_r2", CubeListBuilder.m_171558_().m_171514_(6, 3).m_171488_(0.5F, -0.5F, -0.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 155 */         PartPose.m_171423_(-2.0F, 7.1177F, -2.5965F, 1.1781F, 0.0F, 0.0F));
/* 156 */     PartDefinition left_leg_r3 = left_leg.m_171599_("left_leg_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.4F, -12.0F, 1.7F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 157 */         PartPose.m_171423_(-1.9F, 12.1932F, 0.5763F, 0.0873F, 0.0F, 0.0F));
/* 158 */     PartDefinition left_leg_r4 = left_leg.m_171599_("left_leg_r4", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -4.2324F, 2.0565F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 159 */         PartPose.m_171423_(-1.9F, 8.3144F, -1.9672F, -0.9599F, 0.0F, 0.0F));
/* 160 */     PartDefinition left_leg_r5 = left_leg.m_171599_("left_leg_r5", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, -0.4261F, -0.8962F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 161 */         PartPose.m_171423_(-2.1141F, 6.9006F, -1.5013F, 0.9599F, 0.7854F, 0.0F));
/* 162 */     PartDefinition left_leg_r6 = left_leg.m_171599_("left_leg_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -5.8895F, -0.5446F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 163 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, -0.0873F, 0.7854F, 0.0F));
/* 164 */     PartDefinition left_leg_r7 = left_leg.m_171599_("left_leg_r7", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 1.4898F, -0.8631F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 165 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, 0.0F, 0.7854F, 0.0F));
/* 166 */     PartDefinition left_leg_r8 = left_leg.m_171599_("left_leg_r8", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.7211F, -2.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 167 */         PartPose.m_171423_(-2.1141F, 5.9006F, -1.5013F, 0.9599F, 0.7854F, 0.0F));
/* 168 */     PartDefinition left_leg_r9 = left_leg.m_171599_("left_leg_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -5.8895F, -0.4554F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 169 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, 0.0873F, -0.7854F, 0.0F));
/* 170 */     PartDefinition left_leg_r10 = left_leg.m_171599_("left_leg_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.4F, -11.7761F, -2.8269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 171 */         PartPose.m_171423_(-0.397F, 11.9812F, -1.9F, 0.0F, 1.5708F, 0.0873F));
/* 172 */     PartDefinition left_leg_r11 = left_leg.m_171599_("left_leg_r11", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -7.4128F, -2.132F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 173 */         PartPose.m_171423_(4.0754F, 9.8959F, -1.9F, 0.0F, 1.5708F, -0.9599F));
/* 174 */     PartDefinition left_leg_r12 = left_leg.m_171599_("left_leg_r12", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, -0.4261F, -0.1038F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 175 */         PartPose.m_171423_(-2.1141F, 6.9006F, 1.5013F, -0.9599F, -0.7854F, 0.0F));
/* 176 */     PartDefinition left_leg_r13 = left_leg.m_171599_("left_leg_r13", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 1.4898F, -0.1369F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 177 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, 0.0F, -0.7854F, 0.0F));
/* 178 */     PartDefinition left_leg_r14 = left_leg.m_171599_("left_leg_r14", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -4.6096F, -3.2529F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 179 */         PartPose.m_171423_(0.0333F, 12.0F, -1.9F, 0.0F, 1.5708F, 0.0F));
/* 180 */     PartDefinition left_leg_r15 = left_leg.m_171599_("left_leg_r15", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-3.4F, -6.8392F, -2.9511F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 181 */         PartPose.m_171423_(4.0754F, 9.8959F, -1.9F, 0.0F, 1.5708F, -0.9599F));
/* 182 */     PartDefinition left_leg_r16 = left_leg.m_171599_("left_leg_r16", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.5F, 0.7211F, 1.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 183 */         PartPose.m_171423_(-2.1141F, 5.9006F, 1.5013F, -0.9599F, -0.7854F, 0.0F));
/* 184 */     PartDefinition left_leg_r17 = left_leg.m_171599_("left_leg_r17", 
/* 185 */         CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.7211F, 1.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171514_(8, 4).m_171488_(-1.5F, -0.4261F, -0.1038F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 186 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, -0.9599F, 0.7854F, 0.0F));
/* 187 */     PartDefinition left_leg_r18 = left_leg.m_171599_("left_leg_r18", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.4898F, -0.1369F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 188 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, 0.0F, 0.7854F, 0.0F));
/* 189 */     PartDefinition left_leg_r19 = left_leg.m_171599_("left_leg_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -5.8895F, -0.4554F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 190 */         PartPose.m_171423_(2.1141F, 5.9006F, 1.5013F, 0.0873F, 0.7854F, 0.0F));
/* 191 */     PartDefinition left_leg_r20 = left_leg.m_171599_("left_leg_r20", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -5.8895F, -0.5446F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 192 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, -0.0873F, -0.7854F, 0.0F));
/* 193 */     PartDefinition left_leg_r21 = left_leg.m_171599_("left_leg_r21", 
/* 194 */         CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4261F, -0.8962F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171514_(8, 4).m_171488_(-1.5F, 0.7211F, -2.5344F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 195 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, 0.9599F, -0.7854F, 0.0F));
/* 196 */     PartDefinition left_leg_r22 = left_leg.m_171599_("left_leg_r22", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, 0.4898F, -0.8631F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 197 */         PartPose.m_171423_(2.1141F, 5.9006F, -1.5013F, 0.0F, -0.7854F, 0.0F));
/* 198 */     PartDefinition left_leg_r23 = left_leg.m_171599_("left_leg_r23", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -7.4128F, -2.132F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 199 */         PartPose.m_171423_(-4.0754F, 8.8959F, -1.9F, 0.0F, -1.5708F, 0.9599F));
/* 200 */     PartDefinition left_leg_r24 = left_leg.m_171599_("left_leg_r24", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -6.8392F, -2.9511F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 201 */         PartPose.m_171423_(-4.0754F, 9.8959F, -1.9F, 0.0F, -1.5708F, 0.9599F));
/* 202 */     PartDefinition left_leg_r25 = left_leg.m_171599_("left_leg_r25", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -5.6096F, -3.2529F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 203 */         PartPose.m_171423_(-0.0333F, 12.0F, -1.9F, 0.0F, -1.5708F, 0.0F));
/* 204 */     PartDefinition left_leg_r26 = left_leg.m_171599_("left_leg_r26", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.53F, 0.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 205 */         PartPose.m_171423_(2.0538F, 8.9677F, 2.1F, -1.3526F, -0.7854F, -3.1416F));
/* 206 */     PartDefinition left_leg_r27 = left_leg.m_171599_("left_leg_r27", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-0.47F, 0.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 207 */         PartPose.m_171423_(-2.0538F, 8.9677F, 2.1F, -1.3526F, 0.7854F, 3.1416F));
/* 208 */     PartDefinition left_leg_r28 = left_leg.m_171599_("left_leg_r28", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-0.47F, 0.1F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 209 */         PartPose.m_171423_(-2.0538F, 8.9677F, -2.1F, 1.3526F, -0.7854F, 3.1416F));
/* 210 */     PartDefinition left_leg_r29 = left_leg.m_171599_("left_leg_r29", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-0.53F, 0.1F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 211 */         PartPose.m_171423_(2.0538F, 8.9677F, -2.1F, 1.3526F, 0.7854F, -3.1416F));
/* 212 */     PartDefinition left_leg_r30 = left_leg.m_171599_("left_leg_r30", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171480_().m_171488_(-1.5F, -0.4F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 213 */         PartPose.m_171423_(2.0538F, 8.7677F, 0.0F, 0.0F, 1.5708F, 1.789F));
/* 214 */     PartDefinition left_leg_r31 = left_leg.m_171599_("left_leg_r31", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5F, -0.4F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 215 */         PartPose.m_171423_(-2.0538F, 8.7677F, 0.0F, 0.0F, -1.5708F, -1.789F));
/* 216 */     PartDefinition left_leg_r32 = left_leg.m_171599_("left_leg_r32", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.4F, -11.7761F, -2.8269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 217 */         PartPose.m_171423_(0.397F, 11.9812F, -1.9F, 0.0F, -1.5708F, -0.0873F));
/* 218 */     PartDefinition left_leg_r33 = left_leg.m_171599_("left_leg_r33", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5667F, -2.4051F, -0.9446F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 219 */         PartPose.m_171423_(0.0667F, 8.7676F, 0.0F, -1.789F, 0.0F, 0.0F));
/* 220 */     PartDefinition left_leg_r34 = left_leg.m_171599_("left_leg_r34", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(-1.5667F, -2.4051F, -0.0554F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 221 */         PartPose.m_171423_(0.0667F, 8.7676F, 0.0F, 1.789F, 0.0F, 0.0F));
/* 222 */     PartDefinition left_leg_r35 = left_leg.m_171599_("left_leg_r35", CubeListBuilder.m_171558_().m_171514_(8, 4).m_171488_(0.4F, -4.2324F, -3.0565F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), 
/* 223 */         PartPose.m_171423_(-1.9F, 8.3144F, 1.9672F, 0.9599F, 0.0F, 0.0F));
/* 224 */     PartDefinition left_leg_r36 = left_leg.m_171599_("left_leg_r36", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.4F, -12.0F, -2.7F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 225 */         PartPose.m_171423_(-1.9F, 12.1932F, -0.5763F, -0.0873F, 0.0F, 0.0F));
/* 226 */     PartDefinition steve = partdefinition.m_171599_("steve", 
/* 227 */         CubeListBuilder.m_171558_().m_171514_(16, 16).m_171488_(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(40, 16).m_171480_().m_171488_(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 228 */         .m_171514_(40, 16).m_171488_(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 16).m_171480_().m_171488_(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 16)
/* 229 */         .m_171488_(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 230 */         PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 231 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 236 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 237 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 238 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 239 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 240 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 241 */     this.steve.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_fushiguro_toji.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */