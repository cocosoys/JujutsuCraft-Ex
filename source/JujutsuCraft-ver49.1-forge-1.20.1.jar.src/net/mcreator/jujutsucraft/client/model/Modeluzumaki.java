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
/*     */ public class Modeluzumaki<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modeluzumaki"), "main");
/*     */   public final ModelPart uzumaki;
/*     */   
/*     */   public Modeluzumaki(ModelPart root) {
/*  28 */     this.uzumaki = root.m_171324_("uzumaki");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition uzumaki = partdefinition.m_171599_("uzumaki", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -11.8F, -5.0F));
/*  35 */     PartDefinition circle1 = uzumaki.m_171599_("circle1", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -0.7F, 4.2F));
/*  36 */     PartDefinition circle1_main = circle1.m_171599_("circle1_main", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 25.944F, -5.844F, 16.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  37 */     PartDefinition circle1_main_r1 = circle1_main.m_171599_("circle1_main_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 25.944F, -4.444F, 16.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)), 
/*  38 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));
/*  39 */     PartDefinition circle1_main_r2 = circle1_main.m_171599_("circle1_main_r2", CubeListBuilder.m_171558_().m_171514_(-2, 3).m_171488_(-5.756F, 25.944F, -5.844F, 20.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)), 
/*  40 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
/*  41 */     PartDefinition circle1_main_r3 = circle1_main.m_171599_("circle1_main_r3", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 25.944F, -5.844F, 16.0F, 10.0F, 10.0F, new CubeDeformation(0.61F)), 
/*  42 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.7925F));
/*  43 */     PartDefinition circle1_main_r4 = circle1_main.m_171599_("circle1_main_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 25.944F, -4.444F, 16.0F, 10.0F, 10.0F, new CubeDeformation(0.61F)), 
/*  44 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.1416F));
/*  45 */     PartDefinition circle1_main_r5 = circle1_main.m_171599_("circle1_main_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 25.944F, -7.244F, 16.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/*  46 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.4435F));
/*  47 */     PartDefinition circle1_main_r6 = circle1_main.m_171599_("circle1_main_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 25.944F, -4.444F, 16.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/*  48 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
/*  49 */     PartDefinition circle1_main_r7 = circle1_main.m_171599_("circle1_main_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 25.944F, -5.844F, 16.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/*  50 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.0944F));
/*  51 */     PartDefinition circle1_main_r8 = circle1_main.m_171599_("circle1_main_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 25.944F, -5.844F, 16.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/*  52 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3963F));
/*  53 */     PartDefinition circle1_main_r9 = circle1_main.m_171599_("circle1_main_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 25.944F, -7.244F, 16.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/*  54 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));
/*  55 */     PartDefinition circle1_main_r10 = circle1_main.m_171599_("circle1_main_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 25.944F, -8.644F, 16.0F, 10.0F, 16.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/*  56 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6981F));
/*  57 */     PartDefinition circle1_main_r11 = circle1_main.m_171599_("circle1_main_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 25.944F, -7.244F, 16.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/*  58 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));
/*  59 */     PartDefinition circle1_main_r12 = circle1_main.m_171599_("circle1_main_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 25.944F, -5.844F, 16.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)), 
/*  60 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.7925F));
/*  61 */     PartDefinition circle1_main_r13 = circle1_main.m_171599_("circle1_main_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 25.944F, -8.644F, 16.0F, 10.0F, 16.0F, new CubeDeformation(0.61F)), 
/*  62 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
/*  63 */     PartDefinition circle1_main_r14 = circle1_main.m_171599_("circle1_main_r14", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 25.944F, -7.244F, 16.0F, 10.0F, 16.0F, new CubeDeformation(0.61F)), 
/*  64 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.4435F));
/*  65 */     PartDefinition circle1_main_r15 = circle1_main.m_171599_("circle1_main_r15", CubeListBuilder.m_171558_().m_171514_(-6, 3).m_171488_(-6.156F, 25.944F, -10.044F, 19.0F, 10.0F, 16.0F, new CubeDeformation(0.61F)), 
/*  66 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
/*  67 */     PartDefinition circle1_main_r16 = circle1_main.m_171599_("circle1_main_r16", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-6.156F, 25.944F, -8.644F, 19.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)), 
/*  68 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.3963F));
/*  69 */     PartDefinition circle1_main_r17 = circle1_main.m_171599_("circle1_main_r17", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(1.244F, 35.944F, -4.444F, 20.0F, 0.0F, 9.0F, new CubeDeformation(0.61F)), 
/*  70 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0071F));
/*  71 */     PartDefinition circle1_main_r18 = circle1_main.m_171599_("circle1_main_r18", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(1.244F, 35.944F, -4.444F, 20.0F, 0.0F, 9.0F, new CubeDeformation(0.61F)), 
/*  72 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.7053F));
/*  73 */     PartDefinition circle1_main_r19 = circle1_main.m_171599_("circle1_main_r19", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(1.244F, 35.944F, -4.444F, 20.0F, 0.0F, 9.0F, new CubeDeformation(0.61F)), 
/*  74 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.9234F));
/*  75 */     PartDefinition circle1_main_r20 = circle1_main.m_171599_("circle1_main_r20", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(1.244F, 35.944F, -4.444F, 20.0F, 0.0F, 9.0F, new CubeDeformation(0.61F)), 
/*  76 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.4835F));
/*  77 */     PartDefinition circle1_main_r21 = circle1_main.m_171599_("circle1_main_r21", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(1.244F, 35.944F, -4.444F, 20.0F, 0.0F, 9.0F, new CubeDeformation(0.61F)), 
/*  78 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.1817F));
/*  79 */     PartDefinition circle1_main_r22 = circle1_main.m_171599_("circle1_main_r22", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(1.244F, 35.944F, -4.444F, 20.0F, 0.0F, 9.0F, new CubeDeformation(0.61F)), 
/*  80 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));
/*  81 */     PartDefinition circle1_main_r23 = circle1_main.m_171599_("circle1_main_r23", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-9.956F, 0.244F, -4.444F, 20.0F, 0.0F, 9.0F, new CubeDeformation(0.61F)), 
/*  82 */         PartPose.m_171423_(14.2688F, 34.588F, 0.0F, 0.0F, 0.0F, 0.3491F));
/*  83 */     PartDefinition circle1_main_r24 = circle1_main.m_171599_("circle1_main_r24", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-11.636F, 4.584F, -4.444F, 20.0F, 0.0F, 9.0F, new CubeDeformation(0.61F)), 
/*  84 */         PartPose.m_171423_(-11.3022F, 35.6678F, 0.0F, 0.0F, 0.0F, 1.0297F));
/*  85 */     PartDefinition circle1_main_r25 = circle1_main.m_171599_("circle1_main_r25", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(1.244F, 35.944F, -4.444F, 20.0F, 0.0F, 9.0F, new CubeDeformation(0.61F)), 
/*  86 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.309F));
/*  87 */     PartDefinition circle1_main_r26 = circle1_main.m_171599_("circle1_main_r26", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-6.156F, 25.944F, -7.244F, 19.0F, 10.0F, 13.0F, new CubeDeformation(0.61F)), 
/*  88 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
/*  89 */     PartDefinition hand1 = circle1.m_171599_("hand1", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));
/*  90 */     PartDefinition hand1_r1 = hand1.m_171599_("hand1_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-1.856F, -0.256F, -0.744F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/*  91 */         PartPose.m_171423_(25.0286F, 10.4087F, -16.1411F, -0.5862F, 0.0901F, -1.4916F));
/*  92 */     PartDefinition hand1_r2 = hand1.m_171599_("hand1_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/*  93 */         PartPose.m_171423_(24.5607F, 12.858F, -15.7353F, -0.4619F, 0.385F, -0.9801F));
/*  94 */     PartDefinition hand1_r3 = hand1.m_171599_("hand1_r3", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-1.856F, -0.256F, -0.744F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/*  95 */         PartPose.m_171423_(25.5018F, 10.1926F, -14.2333F, -0.609F, -0.0878F, -1.6026F));
/*  96 */     PartDefinition hand1_r4 = hand1.m_171599_("hand1_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/*  97 */         PartPose.m_171423_(25.3133F, 12.7117F, -14.2664F, -0.5717F, 0.2391F, -1.1248F));
/*  98 */     PartDefinition hand1_r5 = hand1.m_171599_("hand1_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/*  99 */         PartPose.m_171423_(20.8981F, 11.7371F, -13.0854F, -2.3691F, -0.2619F, -1.3299F));
/* 100 */     PartDefinition hand1_r6 = hand1.m_171599_("hand1_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 101 */         PartPose.m_171423_(20.5345F, 14.2003F, -13.5133F, -2.3457F, 0.1506F, -1.7355F));
/* 102 */     PartDefinition hand1_r7 = hand1.m_171599_("hand1_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 103 */         PartPose.m_171423_(25.9397F, 10.1561F, -9.8462F, -0.5223F, -0.4133F, -1.9228F));
/* 104 */     PartDefinition hand1_r8 = hand1.m_171599_("hand1_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 105 */         PartPose.m_171423_(26.4871F, 12.469F, -10.7029F, -0.6488F, -0.0882F, -1.4292F));
/* 106 */     PartDefinition hand1_r9 = hand1.m_171599_("hand1_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-1.856F, -0.256F, -0.744F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 107 */         PartPose.m_171423_(25.6007F, 10.1541F, -12.079F, -0.5833F, -0.2057F, -1.7777F));
/* 108 */     PartDefinition hand1_r10 = hand1.m_171599_("hand1_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 109 */         PartPose.m_171423_(25.8446F, 12.6463F, -12.4142F, -0.6037F, 0.1226F, -1.3019F));
/* 110 */     PartDefinition hand1_r11 = hand1.m_171599_("hand1_r11", 
/* 111 */         CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(2.344F, -0.536F, -2.884F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.21F)).m_171514_(0, 3).m_171488_(-3.976F, -1.116F, -2.884F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.21F)), 
/* 112 */         PartPose.m_171423_(20.0849F, 21.1688F, -9.7971F, -0.5671F, 0.2359F, -1.1547F));
/* 113 */     PartDefinition hand1_r12 = hand1.m_171599_("hand1_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.156F, -3.036F, -2.964F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.41F)), 
/* 114 */         PartPose.m_171423_(17.6962F, 25.3908F, -8.3231F, -0.4645F, 0.4097F, -0.8348F));
/* 115 */     PartDefinition hand1_r13 = hand1.m_171599_("hand1_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(5.044F, -2.956F, -3.044F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.61F)), 
/* 116 */         PartPose.m_171423_(6.9915F, 33.9211F, -1.2515F, -0.3532F, 0.5074F, -0.5847F));
/* 117 */     PartDefinition hand2 = circle1.m_171599_("hand2", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.4871F));
/* 118 */     PartDefinition hand2_r1 = hand2.m_171599_("hand2_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-1.856F, -0.256F, -0.744F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 119 */         PartPose.m_171423_(25.0286F, 10.4087F, -16.1411F, -0.5862F, 0.0901F, -1.4916F));
/* 120 */     PartDefinition hand2_r2 = hand2.m_171599_("hand2_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 121 */         PartPose.m_171423_(24.5607F, 12.858F, -15.7353F, -0.4619F, 0.385F, -0.9801F));
/* 122 */     PartDefinition hand2_r3 = hand2.m_171599_("hand2_r3", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-1.856F, -0.256F, -0.744F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 123 */         PartPose.m_171423_(25.5018F, 10.1926F, -14.2333F, -0.609F, -0.0878F, -1.6026F));
/* 124 */     PartDefinition hand2_r4 = hand2.m_171599_("hand2_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 125 */         PartPose.m_171423_(25.3133F, 12.7117F, -14.2664F, -0.5717F, 0.2391F, -1.1248F));
/* 126 */     PartDefinition hand2_r5 = hand2.m_171599_("hand2_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 127 */         PartPose.m_171423_(20.8981F, 11.7371F, -13.0854F, -2.3691F, -0.2619F, -1.3299F));
/* 128 */     PartDefinition hand2_r6 = hand2.m_171599_("hand2_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 129 */         PartPose.m_171423_(20.5345F, 14.2003F, -13.5133F, -2.3457F, 0.1506F, -1.7355F));
/* 130 */     PartDefinition hand2_r7 = hand2.m_171599_("hand2_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 131 */         PartPose.m_171423_(25.9397F, 10.1561F, -9.8462F, -0.5223F, -0.4133F, -1.9228F));
/* 132 */     PartDefinition hand2_r8 = hand2.m_171599_("hand2_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 133 */         PartPose.m_171423_(26.4871F, 12.469F, -10.7029F, -0.6488F, -0.0882F, -1.4292F));
/* 134 */     PartDefinition hand2_r9 = hand2.m_171599_("hand2_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-1.856F, -0.256F, -0.744F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 135 */         PartPose.m_171423_(25.6007F, 10.1541F, -12.079F, -0.5833F, -0.2057F, -1.7777F));
/* 136 */     PartDefinition hand2_r10 = hand2.m_171599_("hand2_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 137 */         PartPose.m_171423_(25.8446F, 12.6463F, -12.4142F, -0.6037F, 0.1226F, -1.3019F));
/* 138 */     PartDefinition hand2_r11 = hand2.m_171599_("hand2_r11", 
/* 139 */         CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(2.344F, -0.536F, -2.884F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.21F)).m_171514_(0, 3).m_171488_(-3.976F, -1.116F, -2.884F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.21F)), 
/* 140 */         PartPose.m_171423_(20.0849F, 21.1688F, -9.7971F, -0.5671F, 0.2359F, -1.1547F));
/* 141 */     PartDefinition hand2_r12 = hand2.m_171599_("hand2_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.156F, -3.036F, -2.964F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.41F)), 
/* 142 */         PartPose.m_171423_(17.6962F, 25.3908F, -8.3231F, -0.4645F, 0.4097F, -0.8348F));
/* 143 */     PartDefinition hand2_r13 = hand2.m_171599_("hand2_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(5.044F, -2.956F, -3.044F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.61F)), 
/* 144 */         PartPose.m_171423_(6.9915F, 33.9211F, -1.2515F, -0.3532F, 0.5074F, -0.5847F));
/* 145 */     PartDefinition hand3 = circle1.m_171599_("hand3", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.2654F));
/* 146 */     PartDefinition hand3_r1 = hand3.m_171599_("hand3_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-1.856F, -0.256F, -0.744F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 147 */         PartPose.m_171423_(25.0286F, 10.4087F, -16.1411F, -0.5862F, 0.0901F, -1.4916F));
/* 148 */     PartDefinition hand3_r2 = hand3.m_171599_("hand3_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 149 */         PartPose.m_171423_(24.5607F, 12.858F, -15.7353F, -0.4619F, 0.385F, -0.9801F));
/* 150 */     PartDefinition hand3_r3 = hand3.m_171599_("hand3_r3", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-1.856F, -0.256F, -0.744F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 151 */         PartPose.m_171423_(25.5018F, 10.1926F, -14.2333F, -0.609F, -0.0878F, -1.6026F));
/* 152 */     PartDefinition hand3_r4 = hand3.m_171599_("hand3_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 153 */         PartPose.m_171423_(25.3133F, 12.7117F, -14.2664F, -0.5717F, 0.2391F, -1.1248F));
/* 154 */     PartDefinition hand3_r5 = hand3.m_171599_("hand3_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 155 */         PartPose.m_171423_(20.8981F, 11.7371F, -13.0854F, -2.3691F, -0.2619F, -1.3299F));
/* 156 */     PartDefinition hand3_r6 = hand3.m_171599_("hand3_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 157 */         PartPose.m_171423_(20.5345F, 14.2003F, -13.5133F, -2.3457F, 0.1506F, -1.7355F));
/* 158 */     PartDefinition hand3_r7 = hand3.m_171599_("hand3_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 159 */         PartPose.m_171423_(25.9397F, 10.1561F, -9.8462F, -0.5223F, -0.4133F, -1.9228F));
/* 160 */     PartDefinition hand3_r8 = hand3.m_171599_("hand3_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 161 */         PartPose.m_171423_(26.4871F, 12.469F, -10.7029F, -0.6488F, -0.0882F, -1.4292F));
/* 162 */     PartDefinition hand3_r9 = hand3.m_171599_("hand3_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-1.856F, -0.256F, -0.744F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 163 */         PartPose.m_171423_(25.6007F, 10.1541F, -12.079F, -0.5833F, -0.2057F, -1.7777F));
/* 164 */     PartDefinition hand3_r10 = hand3.m_171599_("hand3_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 165 */         PartPose.m_171423_(25.8446F, 12.6463F, -12.4142F, -0.6037F, 0.1226F, -1.3019F));
/* 166 */     PartDefinition hand3_r11 = hand3.m_171599_("hand3_r11", 
/* 167 */         CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(2.344F, -0.536F, -2.884F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.21F)).m_171514_(0, 3).m_171488_(-3.976F, -1.116F, -2.884F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.21F)), 
/* 168 */         PartPose.m_171423_(20.0849F, 21.1688F, -9.7971F, -0.5671F, 0.2359F, -1.1547F));
/* 169 */     PartDefinition hand3_r12 = hand3.m_171599_("hand3_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.156F, -3.036F, -2.964F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.41F)), 
/* 170 */         PartPose.m_171423_(17.6962F, 25.3908F, -8.3231F, -0.4645F, 0.4097F, -0.8348F));
/* 171 */     PartDefinition hand3_r13 = hand3.m_171599_("hand3_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(5.044F, -2.956F, -3.044F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.61F)), 
/* 172 */         PartPose.m_171423_(6.9915F, 33.9211F, -1.2515F, -0.3532F, 0.5074F, -0.5847F));
/* 173 */     PartDefinition hand4 = circle1.m_171599_("hand4", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.5562F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));
/* 174 */     PartDefinition hand4_r1 = hand4.m_171599_("hand4_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-9.956F, -2.956F, -3.044F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.61F)), 
/* 175 */         PartPose.m_171423_(-24.0434F, 24.8694F, 0.7F, 0.0F, 0.0F, 1.309F));
/* 176 */     PartDefinition hand4_r2 = hand4.m_171599_("hand4_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.156F, -3.036F, -2.964F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.41F)), 
/* 177 */         PartPose.m_171423_(-18.83F, 39.3672F, 0.7F, 0.0F, 0.0F, 1.0647F));
/* 178 */     PartDefinition hand4_r3 = hand4.m_171599_("hand4_r3", 
/* 179 */         CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-3.976F, -1.116F, -2.884F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.21F)).m_171514_(0, 3).m_171488_(2.344F, -0.536F, -2.884F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.21F)), 
/* 180 */         PartPose.m_171423_(-15.4F, 43.1007F, 0.7F, 0.0F, 0.0F, 0.7156F));
/* 181 */     PartDefinition hand4_r4 = hand4.m_171599_("hand4_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 182 */         PartPose.m_171423_(-6.1126F, 52.0612F, 1.5725F, -0.0014F, -0.0174F, 0.0786F));
/* 183 */     PartDefinition hand4_r5 = hand4.m_171599_("hand4_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 184 */         PartPose.m_171423_(-8.5839F, 51.5384F, 1.5294F, -0.0106F, -0.0138F, 0.6546F));
/* 185 */     PartDefinition hand4_r6 = hand4.m_171599_("hand4_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 186 */         PartPose.m_171423_(-6.5169F, 52.8514F, 3.5046F, -0.041F, -0.1151F, 0.3427F));
/* 187 */     PartDefinition hand4_r7 = hand4.m_171599_("hand4_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 188 */         PartPose.m_171423_(-8.7522F, 51.7066F, 3.2302F, -0.0971F, -0.0743F, 0.9199F));
/* 189 */     PartDefinition hand4_r8 = hand4.m_171599_("hand4_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 190 */         PartPose.m_171423_(-6.9185F, 46.5554F, -1.7283F, -1.681F, -0.3561F, -0.0308F));
/* 191 */     PartDefinition hand4_r9 = hand4.m_171599_("hand4_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 192 */         PartPose.m_171423_(-9.3776F, 46.6672F, -2.2967F, -1.6765F, 0.2167F, -0.0922F));
/* 193 */     PartDefinition hand4_r10 = hand4.m_171599_("hand4_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 194 */         PartPose.m_171423_(-5.9359F, 51.617F, -0.2469F, 2.0E-4F, -0.0175F, -0.0087F));
/* 195 */     PartDefinition hand4_r11 = hand4.m_171599_("hand4_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 196 */         PartPose.m_171423_(-8.4434F, 51.3115F, -0.2906F, -0.0094F, -0.0147F, 0.5673F));
/* 197 */     PartDefinition hand4_r12 = hand4.m_171599_("hand4_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 198 */         PartPose.m_171423_(-5.7709F, 50.8958F, -2.0945F, -0.0115F, 0.0689F, -0.1662F));
/* 199 */     PartDefinition hand4_r13 = hand4.m_171599_("hand4_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 200 */         PartPose.m_171423_(-8.2895F, 50.9864F, -1.9184F, 0.0279F, 0.064F, 0.411F));
/* 201 */     PartDefinition hand5 = circle1.m_171599_("hand5", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.5562F, 0.0F, 0.0F, 0.0F, 0.0F, -1.6144F));
/* 202 */     PartDefinition hand5_r1 = hand5.m_171599_("hand5_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-9.956F, -2.956F, -3.044F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.61F)), 
/* 203 */         PartPose.m_171423_(-24.0434F, 24.8694F, 0.7F, 0.0F, 0.0F, 1.309F));
/* 204 */     PartDefinition hand5_r2 = hand5.m_171599_("hand5_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.156F, -3.036F, -2.964F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.41F)), 
/* 205 */         PartPose.m_171423_(-18.83F, 39.3672F, 0.7F, 0.0F, 0.0F, 1.0647F));
/* 206 */     PartDefinition hand5_r3 = hand5.m_171599_("hand5_r3", 
/* 207 */         CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-3.976F, -1.116F, -2.884F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.21F)).m_171514_(0, 3).m_171488_(2.344F, -0.536F, -2.884F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.21F)), 
/* 208 */         PartPose.m_171423_(-15.4F, 43.1007F, 0.7F, 0.0F, 0.0F, 0.7156F));
/* 209 */     PartDefinition hand5_r4 = hand5.m_171599_("hand5_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 210 */         PartPose.m_171423_(-6.1126F, 52.0612F, 1.5725F, -0.0014F, -0.0174F, 0.0786F));
/* 211 */     PartDefinition hand5_r5 = hand5.m_171599_("hand5_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 212 */         PartPose.m_171423_(-8.5839F, 51.5384F, 1.5294F, -0.0106F, -0.0138F, 0.6546F));
/* 213 */     PartDefinition hand5_r6 = hand5.m_171599_("hand5_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 214 */         PartPose.m_171423_(-6.5169F, 52.8514F, 3.5046F, -0.041F, -0.1151F, 0.3427F));
/* 215 */     PartDefinition hand5_r7 = hand5.m_171599_("hand5_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 216 */         PartPose.m_171423_(-8.7522F, 51.7066F, 3.2302F, -0.0971F, -0.0743F, 0.9199F));
/* 217 */     PartDefinition hand5_r8 = hand5.m_171599_("hand5_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 218 */         PartPose.m_171423_(-6.9185F, 46.5554F, -1.7283F, -1.681F, -0.3561F, -0.0308F));
/* 219 */     PartDefinition hand5_r9 = hand5.m_171599_("hand5_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 220 */         PartPose.m_171423_(-9.3776F, 46.6672F, -2.2967F, -1.6765F, 0.2167F, -0.0922F));
/* 221 */     PartDefinition hand5_r10 = hand5.m_171599_("hand5_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 222 */         PartPose.m_171423_(-5.9359F, 51.617F, -0.2469F, 2.0E-4F, -0.0175F, -0.0087F));
/* 223 */     PartDefinition hand5_r11 = hand5.m_171599_("hand5_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 224 */         PartPose.m_171423_(-8.4434F, 51.3115F, -0.2906F, -0.0094F, -0.0147F, 0.5673F));
/* 225 */     PartDefinition hand5_r12 = hand5.m_171599_("hand5_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 226 */         PartPose.m_171423_(-5.7709F, 50.8958F, -2.0945F, -0.0115F, 0.0689F, -0.1662F));
/* 227 */     PartDefinition hand5_r13 = hand5.m_171599_("hand5_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 228 */         PartPose.m_171423_(-8.2895F, 50.9864F, -1.9184F, 0.0279F, 0.064F, 0.411F));
/* 229 */     PartDefinition hand6 = circle1.m_171599_("hand6", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.5562F, 0.0F, 0.0F, 0.0F, 0.0F, -2.9234F));
/* 230 */     PartDefinition hand6_r1 = hand6.m_171599_("hand6_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-9.956F, -2.956F, -3.044F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.61F)), 
/* 231 */         PartPose.m_171423_(-24.0434F, 24.8694F, 0.7F, 0.0F, 0.0F, 1.309F));
/* 232 */     PartDefinition hand6_r2 = hand6.m_171599_("hand6_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.156F, -3.036F, -2.964F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.41F)), 
/* 233 */         PartPose.m_171423_(-18.83F, 39.3672F, 0.7F, 0.0F, 0.0F, 1.0647F));
/* 234 */     PartDefinition hand6_r3 = hand6.m_171599_("hand6_r3", 
/* 235 */         CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-3.976F, -1.116F, -2.884F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.21F)).m_171514_(0, 3).m_171488_(2.344F, -0.536F, -2.884F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.21F)), 
/* 236 */         PartPose.m_171423_(-15.4F, 43.1007F, 0.7F, 0.0F, 0.0F, 0.7156F));
/* 237 */     PartDefinition hand6_r4 = hand6.m_171599_("hand6_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 238 */         PartPose.m_171423_(-6.1126F, 52.0612F, 1.5725F, -0.0014F, -0.0174F, 0.0786F));
/* 239 */     PartDefinition hand6_r5 = hand6.m_171599_("hand6_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 240 */         PartPose.m_171423_(-8.5839F, 51.5384F, 1.5294F, -0.0106F, -0.0138F, 0.6546F));
/* 241 */     PartDefinition hand6_r6 = hand6.m_171599_("hand6_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 242 */         PartPose.m_171423_(-6.5169F, 52.8514F, 3.5046F, -0.041F, -0.1151F, 0.3427F));
/* 243 */     PartDefinition hand6_r7 = hand6.m_171599_("hand6_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 244 */         PartPose.m_171423_(-8.7522F, 51.7066F, 3.2302F, -0.0971F, -0.0743F, 0.9199F));
/* 245 */     PartDefinition hand6_r8 = hand6.m_171599_("hand6_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 246 */         PartPose.m_171423_(-6.9185F, 46.5554F, -1.7283F, -1.681F, -0.3561F, -0.0308F));
/* 247 */     PartDefinition hand6_r9 = hand6.m_171599_("hand6_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 248 */         PartPose.m_171423_(-9.3776F, 46.6672F, -2.2967F, -1.6765F, 0.2167F, -0.0922F));
/* 249 */     PartDefinition hand6_r10 = hand6.m_171599_("hand6_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 250 */         PartPose.m_171423_(-5.9359F, 51.617F, -0.2469F, 2.0E-4F, -0.0175F, -0.0087F));
/* 251 */     PartDefinition hand6_r11 = hand6.m_171599_("hand6_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 252 */         PartPose.m_171423_(-8.4434F, 51.3115F, -0.2906F, -0.0094F, -0.0147F, 0.5673F));
/* 253 */     PartDefinition hand6_r12 = hand6.m_171599_("hand6_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 254 */         PartPose.m_171423_(-5.7709F, 50.8958F, -2.0945F, -0.0115F, 0.0689F, -0.1662F));
/* 255 */     PartDefinition hand6_r13 = hand6.m_171599_("hand6_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 256 */         PartPose.m_171423_(-8.2895F, 50.9864F, -1.9184F, 0.0279F, 0.064F, 0.411F));
/* 257 */     PartDefinition hand7 = circle1.m_171599_("hand7", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.5562F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0071F));
/* 258 */     PartDefinition hand7_r1 = hand7.m_171599_("hand7_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-9.956F, -2.956F, -3.044F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.61F)), 
/* 259 */         PartPose.m_171423_(-24.0434F, 24.8694F, 0.7F, 0.0F, 0.0F, 1.309F));
/* 260 */     PartDefinition hand7_r2 = hand7.m_171599_("hand7_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.156F, -3.036F, -2.964F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.41F)), 
/* 261 */         PartPose.m_171423_(-18.83F, 39.3672F, 0.7F, 0.0F, 0.0F, 1.0647F));
/* 262 */     PartDefinition hand7_r3 = hand7.m_171599_("hand7_r3", 
/* 263 */         CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-3.976F, -1.116F, -2.884F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.21F)).m_171514_(0, 3).m_171488_(2.344F, -0.536F, -2.884F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.21F)), 
/* 264 */         PartPose.m_171423_(-15.4F, 43.1007F, 0.7F, 0.0F, 0.0F, 0.7156F));
/* 265 */     PartDefinition hand7_r4 = hand7.m_171599_("hand7_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 266 */         PartPose.m_171423_(-6.1126F, 52.0612F, 1.5725F, -0.0014F, -0.0174F, 0.0786F));
/* 267 */     PartDefinition hand7_r5 = hand7.m_171599_("hand7_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 268 */         PartPose.m_171423_(-8.5839F, 51.5384F, 1.5294F, -0.0106F, -0.0138F, 0.6546F));
/* 269 */     PartDefinition hand7_r6 = hand7.m_171599_("hand7_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 270 */         PartPose.m_171423_(-6.5169F, 52.8514F, 3.5046F, -0.041F, -0.1151F, 0.3427F));
/* 271 */     PartDefinition hand7_r7 = hand7.m_171599_("hand7_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 272 */         PartPose.m_171423_(-8.7522F, 51.7066F, 3.2302F, -0.0971F, -0.0743F, 0.9199F));
/* 273 */     PartDefinition hand7_r8 = hand7.m_171599_("hand7_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 274 */         PartPose.m_171423_(-6.9185F, 46.5554F, -1.7283F, -1.681F, -0.3561F, -0.0308F));
/* 275 */     PartDefinition hand7_r9 = hand7.m_171599_("hand7_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 276 */         PartPose.m_171423_(-9.3776F, 46.6672F, -2.2967F, -1.6765F, 0.2167F, -0.0922F));
/* 277 */     PartDefinition hand7_r10 = hand7.m_171599_("hand7_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 278 */         PartPose.m_171423_(-5.9359F, 51.617F, -0.2469F, 2.0E-4F, -0.0175F, -0.0087F));
/* 279 */     PartDefinition hand7_r11 = hand7.m_171599_("hand7_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 280 */         PartPose.m_171423_(-8.4434F, 51.3115F, -0.2906F, -0.0094F, -0.0147F, 0.5673F));
/* 281 */     PartDefinition hand7_r12 = hand7.m_171599_("hand7_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 282 */         PartPose.m_171423_(-5.7709F, 50.8958F, -2.0945F, -0.0115F, 0.0689F, -0.1662F));
/* 283 */     PartDefinition hand7_r13 = hand7.m_171599_("hand7_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 284 */         PartPose.m_171423_(-8.2895F, 50.9864F, -1.9184F, 0.0279F, 0.064F, 0.411F));
/* 285 */     PartDefinition hand8 = circle1.m_171599_("hand8", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.5562F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
/* 286 */     PartDefinition hand8_r1 = hand8.m_171599_("hand8_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-9.956F, -2.956F, -3.044F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.61F)), 
/* 287 */         PartPose.m_171423_(-24.0434F, 24.8694F, 0.7F, 0.0F, 0.0F, 1.309F));
/* 288 */     PartDefinition hand8_r2 = hand8.m_171599_("hand8_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.156F, -3.036F, -2.964F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.41F)), 
/* 289 */         PartPose.m_171423_(-18.83F, 39.3672F, 0.7F, 0.0F, 0.0F, 1.0647F));
/* 290 */     PartDefinition hand8_r3 = hand8.m_171599_("hand8_r3", 
/* 291 */         CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-3.976F, -1.116F, -2.884F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.21F)).m_171514_(0, 3).m_171488_(2.344F, -0.536F, -2.884F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.21F)), 
/* 292 */         PartPose.m_171423_(-15.4F, 43.1007F, 0.7F, 0.0F, 0.0F, 0.7156F));
/* 293 */     PartDefinition hand8_r4 = hand8.m_171599_("hand8_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 294 */         PartPose.m_171423_(-6.1126F, 52.0612F, 1.5725F, -0.0014F, -0.0174F, 0.0786F));
/* 295 */     PartDefinition hand8_r5 = hand8.m_171599_("hand8_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 296 */         PartPose.m_171423_(-8.5839F, 51.5384F, 1.5294F, -0.0106F, -0.0138F, 0.6546F));
/* 297 */     PartDefinition hand8_r6 = hand8.m_171599_("hand8_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 298 */         PartPose.m_171423_(-6.5169F, 52.8514F, 3.5046F, -0.041F, -0.1151F, 0.3427F));
/* 299 */     PartDefinition hand8_r7 = hand8.m_171599_("hand8_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 300 */         PartPose.m_171423_(-8.7522F, 51.7066F, 3.2302F, -0.0971F, -0.0743F, 0.9199F));
/* 301 */     PartDefinition hand8_r8 = hand8.m_171599_("hand8_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 302 */         PartPose.m_171423_(-6.9185F, 46.5554F, -1.7283F, -1.681F, -0.3561F, -0.0308F));
/* 303 */     PartDefinition hand8_r9 = hand8.m_171599_("hand8_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 304 */         PartPose.m_171423_(-9.3776F, 46.6672F, -2.2967F, -1.6765F, 0.2167F, -0.0922F));
/* 305 */     PartDefinition hand8_r10 = hand8.m_171599_("hand8_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 306 */         PartPose.m_171423_(-5.9359F, 51.617F, -0.2469F, 2.0E-4F, -0.0175F, -0.0087F));
/* 307 */     PartDefinition hand8_r11 = hand8.m_171599_("hand8_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 308 */         PartPose.m_171423_(-8.4434F, 51.3115F, -0.2906F, -0.0094F, -0.0147F, 0.5673F));
/* 309 */     PartDefinition hand8_r12 = hand8.m_171599_("hand8_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 310 */         PartPose.m_171423_(-5.7709F, 50.8958F, -2.0945F, -0.0115F, 0.0689F, -0.1662F));
/* 311 */     PartDefinition hand8_r13 = hand8.m_171599_("hand8_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-2.256F, -0.256F, -0.744F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.11F)), 
/* 312 */         PartPose.m_171423_(-8.2895F, 50.9864F, -1.9184F, 0.0279F, 0.064F, 0.411F));
/* 313 */     PartDefinition circle2 = uzumaki.m_171599_("circle2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -5.844F, 16.0F, 7.0F, 14.0F, new CubeDeformation(0.61F)), PartPose.m_171419_(0.0F, -0.7F, 5.74F));
/* 314 */     PartDefinition circle2_r1 = circle2.m_171599_("circle2_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 17.744F, -7.244F, 16.0F, 7.0F, 12.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 315 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.1416F));
/* 316 */     PartDefinition circle2_r2 = circle2.m_171599_("circle2_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -8.644F, 16.0F, 7.0F, 13.0F, new CubeDeformation(0.61F)), 
/* 317 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.7925F));
/* 318 */     PartDefinition circle2_r3 = circle2.m_171599_("circle2_r3", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 17.744F, -7.104F, 16.0F, 7.0F, 14.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 319 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.4435F));
/* 320 */     PartDefinition circle2_r4 = circle2.m_171599_("circle2_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 17.744F, -4.444F, 16.0F, 7.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 321 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.0944F));
/* 322 */     PartDefinition circle2_r5 = circle2.m_171599_("circle2_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 17.744F, -4.444F, 16.0F, 7.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 323 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
/* 324 */     PartDefinition circle2_r6 = circle2.m_171599_("circle2_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 17.744F, -5.844F, 16.0F, 7.0F, 12.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 325 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3963F));
/* 326 */     PartDefinition circle2_r7 = circle2.m_171599_("circle2_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 17.744F, -7.244F, 16.0F, 7.0F, 12.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 327 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));
/* 328 */     PartDefinition circle2_r8 = circle2.m_171599_("circle2_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -8.644F, 16.0F, 7.0F, 13.0F, new CubeDeformation(0.61F)), 
/* 329 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6981F));
/* 330 */     PartDefinition circle2_r9 = circle2.m_171599_("circle2_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 17.744F, -7.244F, 16.0F, 7.0F, 14.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 331 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));
/* 332 */     PartDefinition circle2_r10 = circle2.m_171599_("circle2_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -5.844F, 16.0F, 7.0F, 10.0F, new CubeDeformation(0.61F)), 
/* 333 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.7925F));
/* 334 */     PartDefinition circle2_r11 = circle2.m_171599_("circle2_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -4.444F, 16.0F, 7.0F, 10.0F, new CubeDeformation(0.61F)), 
/* 335 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.4435F));
/* 336 */     PartDefinition circle2_r12 = circle2.m_171599_("circle2_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -5.004F, 16.0F, 7.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 337 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
/* 338 */     PartDefinition circle2_r13 = circle2.m_171599_("circle2_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -5.844F, 16.0F, 7.0F, 12.0F, new CubeDeformation(0.61F)), 
/* 339 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
/* 340 */     PartDefinition circle2_r14 = circle2.m_171599_("circle2_r14", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -7.244F, 16.0F, 7.0F, 12.0F, new CubeDeformation(0.61F)), 
/* 341 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.3963F));
/* 342 */     PartDefinition circle2_r15 = circle2.m_171599_("circle2_r15", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -8.644F, 16.0F, 7.0F, 14.0F, new CubeDeformation(0.61F)), 
/* 343 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
/* 344 */     PartDefinition circle2_r16 = circle2.m_171599_("circle2_r16", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -7.104F, 16.0F, 7.0F, 14.0F, new CubeDeformation(0.61F)), 
/* 345 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
/* 346 */     PartDefinition circle2_r17 = circle2.m_171599_("circle2_r17", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 17.744F, -4.444F, 16.0F, 7.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 347 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));
/* 348 */     PartDefinition circle3 = uzumaki.m_171599_("circle3", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 10.744F, -8.504F, 16.0F, 7.0F, 13.0F, new CubeDeformation(0.61F)), PartPose.m_171419_(0.0F, -0.7F, 8.54F));
/* 349 */     PartDefinition circle3_r1 = circle3.m_171599_("circle3_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 10.744F, -4.444F, 16.0F, 7.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 350 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.1416F));
/* 351 */     PartDefinition circle3_r2 = circle3.m_171599_("circle3_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 10.744F, -8.644F, 16.0F, 7.0F, 14.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 352 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.7925F));
/* 353 */     PartDefinition circle3_r3 = circle3.m_171599_("circle3_r3", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 10.744F, -7.244F, 16.0F, 7.0F, 12.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 354 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.4435F));
/* 355 */     PartDefinition circle3_r4 = circle3.m_171599_("circle3_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 10.744F, -4.444F, 16.0F, 7.0F, 12.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 356 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.0944F));
/* 357 */     PartDefinition circle3_r5 = circle3.m_171599_("circle3_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 10.744F, -5.844F, 16.0F, 7.0F, 10.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 358 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
/* 359 */     PartDefinition circle3_r6 = circle3.m_171599_("circle3_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 10.744F, -4.444F, 16.0F, 7.0F, 10.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 360 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3963F));
/* 361 */     PartDefinition circle3_r7 = circle3.m_171599_("circle3_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 10.744F, -4.444F, 16.0F, 7.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 362 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));
/* 363 */     PartDefinition circle3_r8 = circle3.m_171599_("circle3_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 10.744F, -7.244F, 16.0F, 7.0F, 14.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 364 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6981F));
/* 365 */     PartDefinition circle3_r9 = circle3.m_171599_("circle3_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 10.744F, -4.444F, 16.0F, 7.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 366 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));
/* 367 */     PartDefinition circle3_r10 = circle3.m_171599_("circle3_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 10.744F, -7.244F, 16.0F, 7.0F, 14.0F, new CubeDeformation(0.61F)), 
/* 368 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.7925F));
/* 369 */     PartDefinition circle3_r11 = circle3.m_171599_("circle3_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 10.744F, -4.444F, 16.0F, 7.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 370 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.4435F));
/* 371 */     PartDefinition circle3_r12 = circle3.m_171599_("circle3_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 10.744F, -4.304F, 16.0F, 7.0F, 12.0F, new CubeDeformation(0.61F)), 
/* 372 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
/* 373 */     PartDefinition circle3_r13 = circle3.m_171599_("circle3_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 10.744F, -5.844F, 16.0F, 7.0F, 10.0F, new CubeDeformation(0.61F)), 
/* 374 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
/* 375 */     PartDefinition circle3_r14 = circle3.m_171599_("circle3_r14", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 10.744F, -4.444F, 16.0F, 7.0F, 10.0F, new CubeDeformation(0.61F)), 
/* 376 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.3963F));
/* 377 */     PartDefinition circle3_r15 = circle3.m_171599_("circle3_r15", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 10.744F, -5.844F, 16.0F, 7.0F, 10.0F, new CubeDeformation(0.61F)), 
/* 378 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
/* 379 */     PartDefinition circle3_r16 = circle3.m_171599_("circle3_r16", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 10.744F, -4.444F, 16.0F, 7.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 380 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
/* 381 */     PartDefinition circle3_r17 = circle3.m_171599_("circle3_r17", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 10.744F, -7.244F, 16.0F, 7.0F, 12.0F, new CubeDeformation(0.61F)), 
/* 382 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));
/* 383 */     PartDefinition circle4 = uzumaki.m_171599_("circle4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 4.744F, -10.044F, 16.0F, 6.0F, 14.0F, new CubeDeformation(0.61F)), PartPose.m_171419_(0.0F, -0.7F, 11.9F));
/* 384 */     PartDefinition circle4_r1 = circle4.m_171599_("circle4_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 4.744F, -4.444F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 385 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.1416F));
/* 386 */     PartDefinition circle4_r2 = circle4.m_171599_("circle4_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 4.744F, -7.244F, 16.0F, 6.0F, 12.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 387 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.7925F));
/* 388 */     PartDefinition circle4_r3 = circle4.m_171599_("circle4_r3", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 4.744F, -4.444F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 389 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.4435F));
/* 390 */     PartDefinition circle4_r4 = circle4.m_171599_("circle4_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 4.744F, -4.444F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 391 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.0944F));
/* 392 */     PartDefinition circle4_r5 = circle4.m_171599_("circle4_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 4.744F, -8.644F, 16.0F, 6.0F, 13.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 393 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
/* 394 */     PartDefinition circle4_r6 = circle4.m_171599_("circle4_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 4.744F, -4.444F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 395 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3963F));
/* 396 */     PartDefinition circle4_r7 = circle4.m_171599_("circle4_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 4.744F, -4.444F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 397 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));
/* 398 */     PartDefinition circle4_r8 = circle4.m_171599_("circle4_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 4.744F, -4.444F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 399 */         PartPose.m_171423_(0.0F, 0.0F, -3.64F, 0.0F, 0.0F, -0.6981F));
/* 400 */     PartDefinition circle4_r9 = circle4.m_171599_("circle4_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 4.744F, -3.184F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 401 */         PartPose.m_171423_(0.0F, 0.0F, -3.64F, 0.0F, 0.0F, -0.3491F));
/* 402 */     PartDefinition circle4_r10 = circle4.m_171599_("circle4_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 4.744F, -8.644F, 16.0F, 6.0F, 13.0F, new CubeDeformation(0.61F)), 
/* 403 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.7925F));
/* 404 */     PartDefinition circle4_r11 = circle4.m_171599_("circle4_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 4.744F, -4.444F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 405 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.4435F));
/* 406 */     PartDefinition circle4_r12 = circle4.m_171599_("circle4_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 4.744F, -7.244F, 16.0F, 6.0F, 12.0F, new CubeDeformation(0.61F)), 
/* 407 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
/* 408 */     PartDefinition circle4_r13 = circle4.m_171599_("circle4_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 4.744F, -4.444F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 409 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
/* 410 */     PartDefinition circle4_r14 = circle4.m_171599_("circle4_r14", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 4.744F, -4.444F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 411 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.3963F));
/* 412 */     PartDefinition circle4_r15 = circle4.m_171599_("circle4_r15", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 4.744F, -5.424F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 413 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
/* 414 */     PartDefinition circle4_r16 = circle4.m_171599_("circle4_r16", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 4.744F, -8.644F, 16.0F, 6.0F, 13.0F, new CubeDeformation(0.61F)), 
/* 415 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
/* 416 */     PartDefinition circle4_r17 = circle4.m_171599_("circle4_r17", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 4.744F, -5.844F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 417 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));
/* 418 */     PartDefinition circle5 = uzumaki.m_171599_("circle5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 12.0F, new CubeDeformation(0.61F)), PartPose.m_171419_(0.0F, -0.7F, 13.58F));
/* 419 */     PartDefinition circle5_r1 = circle5.m_171599_("circle5_r1", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 420 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.1416F));
/* 421 */     PartDefinition circle5_r2 = circle5.m_171599_("circle5_r2", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 12.0F, new CubeDeformation(0.61F)), 
/* 422 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.7925F));
/* 423 */     PartDefinition circle5_r3 = circle5.m_171599_("circle5_r3", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 424 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.4435F));
/* 425 */     PartDefinition circle5_r4 = circle5.m_171599_("circle5_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 426 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.0944F));
/* 427 */     PartDefinition circle5_r5 = circle5.m_171599_("circle5_r5", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 10.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 428 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.7453F));
/* 429 */     PartDefinition circle5_r6 = circle5.m_171599_("circle5_r6", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 430 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3963F));
/* 431 */     PartDefinition circle5_r7 = circle5.m_171599_("circle5_r7", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 12.0F, new CubeDeformation(0.61F)), 
/* 432 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));
/* 433 */     PartDefinition circle5_r8 = circle5.m_171599_("circle5_r8", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 434 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6981F));
/* 435 */     PartDefinition circle5_r9 = circle5.m_171599_("circle5_r9", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171480_().m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 10.0F, new CubeDeformation(0.61F)).m_171555_(false), 
/* 436 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));
/* 437 */     PartDefinition circle5_r10 = circle5.m_171599_("circle5_r10", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 10.0F, new CubeDeformation(0.61F)), 
/* 438 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.7925F));
/* 439 */     PartDefinition circle5_r11 = circle5.m_171599_("circle5_r11", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 440 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.4435F));
/* 441 */     PartDefinition circle5_r12 = circle5.m_171599_("circle5_r12", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 442 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
/* 443 */     PartDefinition circle5_r13 = circle5.m_171599_("circle5_r13", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 10.0F, new CubeDeformation(0.61F)), 
/* 444 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.7453F));
/* 445 */     PartDefinition circle5_r14 = circle5.m_171599_("circle5_r14", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 446 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.3963F));
/* 447 */     PartDefinition circle5_r15 = circle5.m_171599_("circle5_r15", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 10.0F, new CubeDeformation(0.61F)), 
/* 448 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
/* 449 */     PartDefinition circle5_r16 = circle5.m_171599_("circle5_r16", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 450 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
/* 451 */     PartDefinition circle5_r17 = circle5.m_171599_("circle5_r17", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-5.956F, 0.744F, -4.444F, 16.0F, 3.0F, 9.0F, new CubeDeformation(0.61F)), 
/* 452 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));
/* 453 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 458 */     this.uzumaki.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 462 */     this.uzumaki.f_104205_ = ageInTicks / 20.0F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modeluzumaki.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */