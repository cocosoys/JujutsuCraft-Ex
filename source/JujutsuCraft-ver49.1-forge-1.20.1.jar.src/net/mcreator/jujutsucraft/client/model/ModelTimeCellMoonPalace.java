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
/*     */ public class ModelTimeCellMoonPalace<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_time_cell_moon_palace"), "main");
/*     */   public final ModelPart bodyMain;
/*     */   
/*     */   public ModelTimeCellMoonPalace(ModelPart root) {
/*  28 */     this.bodyMain = root.m_171324_("bodyMain");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition bodyMain = partdefinition.m_171599_("bodyMain", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 9.0F, 0.0F));
/*  35 */     PartDefinition eye = bodyMain.m_171599_("eye", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -24.8065F, -166.0294F));
/*  36 */     PartDefinition eye_r1 = eye.m_171599_("eye_r1", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  37 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.1781F, 2.7489F));
/*  38 */     PartDefinition eye_r2 = eye.m_171599_("eye_r2", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  39 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -0.7854F, 2.7489F));
/*  40 */     PartDefinition eye_r3 = eye.m_171599_("eye_r3", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  41 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.5708F, 2.7489F));
/*  42 */     PartDefinition eye_r4 = eye.m_171599_("eye_r4", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  43 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.1781F, 2.7489F));
/*  44 */     PartDefinition eye_r5 = eye.m_171599_("eye_r5", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  45 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 0.7854F, 2.7489F));
/*  46 */     PartDefinition eye_r6 = eye.m_171599_("eye_r6", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  47 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.5708F, 2.7489F));
/*  48 */     PartDefinition eye_r7 = eye.m_171599_("eye_r7", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  49 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 0.7854F, -1.9635F));
/*  50 */     PartDefinition eye_r8 = eye.m_171599_("eye_r8", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  51 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.5708F, -1.9635F));
/*  52 */     PartDefinition eye_r9 = eye.m_171599_("eye_r9", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  53 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.1781F, -1.9635F));
/*  54 */     PartDefinition eye_r10 = eye.m_171599_("eye_r10", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  55 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.5708F, -1.9635F));
/*  56 */     PartDefinition eye_r11 = eye.m_171599_("eye_r11", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  57 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -0.7854F, -1.9635F));
/*  58 */     PartDefinition eye_r12 = eye.m_171599_("eye_r12", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  59 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.1781F, -1.9635F));
/*  60 */     PartDefinition eye_r13 = eye.m_171599_("eye_r13", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  61 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.1781F, -2.7489F));
/*  62 */     PartDefinition eye_r14 = eye.m_171599_("eye_r14", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  63 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -0.7854F, -2.7489F));
/*  64 */     PartDefinition eye_r15 = eye.m_171599_("eye_r15", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  65 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.5708F, -2.7489F));
/*  66 */     PartDefinition eye_r16 = eye.m_171599_("eye_r16", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  67 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.1781F, -2.7489F));
/*  68 */     PartDefinition eye_r17 = eye.m_171599_("eye_r17", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  69 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 0.7854F, -2.7489F));
/*  70 */     PartDefinition eye_r18 = eye.m_171599_("eye_r18", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  71 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.5708F, -2.7489F));
/*  72 */     PartDefinition eye_r19 = eye.m_171599_("eye_r19", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  73 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 0.7854F, -1.1781F));
/*  74 */     PartDefinition eye_r20 = eye.m_171599_("eye_r20", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  75 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.5708F, -1.1781F));
/*  76 */     PartDefinition eye_r21 = eye.m_171599_("eye_r21", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  77 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.1781F, -1.1781F));
/*  78 */     PartDefinition eye_r22 = eye.m_171599_("eye_r22", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  79 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.5708F, -1.1781F));
/*  80 */     PartDefinition eye_r23 = eye.m_171599_("eye_r23", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  81 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -0.7854F, -1.1781F));
/*  82 */     PartDefinition eye_r24 = eye.m_171599_("eye_r24", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  83 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.1781F, -1.1781F));
/*  84 */     PartDefinition eye_r25 = eye.m_171599_("eye_r25", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  85 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.1781F, -2.3562F));
/*  86 */     PartDefinition eye_r26 = eye.m_171599_("eye_r26", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  87 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -0.7854F, -2.3562F));
/*  88 */     PartDefinition eye_r27 = eye.m_171599_("eye_r27", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  89 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.5708F, -2.3562F));
/*  90 */     PartDefinition eye_r28 = eye.m_171599_("eye_r28", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  91 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.1781F, -2.3562F));
/*  92 */     PartDefinition eye_r29 = eye.m_171599_("eye_r29", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  93 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 0.7854F, -2.3562F));
/*  94 */     PartDefinition eye_r30 = eye.m_171599_("eye_r30", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  95 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.5708F, -2.3562F));
/*  96 */     PartDefinition eye_r31 = eye.m_171599_("eye_r31", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  97 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 0.7854F, -0.7854F));
/*  98 */     PartDefinition eye_r32 = eye.m_171599_("eye_r32", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  99 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.5708F, -0.7854F));
/* 100 */     PartDefinition eye_r33 = eye.m_171599_("eye_r33", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 101 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.1781F, -0.7854F));
/* 102 */     PartDefinition eye_r34 = eye.m_171599_("eye_r34", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 103 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.5708F, -0.7854F));
/* 104 */     PartDefinition eye_r35 = eye.m_171599_("eye_r35", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 105 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -0.7854F, -0.7854F));
/* 106 */     PartDefinition eye_r36 = eye.m_171599_("eye_r36", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 107 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.1781F, -0.7854F));
/* 108 */     PartDefinition eye_r37 = eye.m_171599_("eye_r37", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 109 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.5708F, -1.5708F));
/* 110 */     PartDefinition eye_r38 = eye.m_171599_("eye_r38", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 111 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 0.7854F, -1.5708F));
/* 112 */     PartDefinition eye_r39 = eye.m_171599_("eye_r39", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 113 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, 1.1781F, -1.5708F));
/* 114 */     PartDefinition eye_r40 = eye.m_171599_("eye_r40", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 115 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.5708F, -1.5708F));
/* 116 */     PartDefinition eye_r41 = eye.m_171599_("eye_r41", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 117 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -0.7854F, -1.5708F));
/* 118 */     PartDefinition eye_r42 = eye.m_171599_("eye_r42", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-6.0F, -6.0F, -30.164F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 119 */         PartPose.m_171423_(0.0F, 0.0F, 188.0F, 0.0F, -1.1781F, -1.5708F));
/* 120 */     PartDefinition eye_r43 = eye.m_171599_("eye_r43", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(0.3793F, -7.0F, -17.5642F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 121 */         PartPose.m_171423_(-14.082F, 1.0F, 189.0719F, 0.0F, 1.1781F, 0.0F));
/* 122 */     PartDefinition eye_r44 = eye.m_171599_("eye_r44", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-4.9281F, -7.0F, -16.082F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 123 */         PartPose.m_171423_(-14.082F, 1.0F, 189.0719F, 0.0F, 1.5708F, 0.0F));
/* 124 */     PartDefinition eye_r45 = eye.m_171599_("eye_r45", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(4.7155F, -7.0F, -20.9645F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 125 */         PartPose.m_171423_(-14.082F, 1.0F, 189.0719F, 0.0F, 0.7854F, 0.0F));
/* 126 */     PartDefinition eye_r46 = eye.m_171599_("eye_r46", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-19.0101F, -7.0F, -10.6931F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 127 */         PartPose.m_171423_(19.471F, 1.0F, 201.0101F, 0.0F, -1.5708F, 0.0F));
/* 128 */     PartDefinition eye_r47 = eye.m_171599_("eye_r47", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-0.611F, -7.0F, -3.0719F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 129 */         PartPose.m_171423_(22.9676F, 1.0F, 172.6536F, 0.0F, -1.1781F, 0.0F));
/* 130 */     PartDefinition eye_r48 = eye.m_171599_("eye_r48", CubeListBuilder.m_171558_().m_171514_(200, 228).m_171488_(-11.389F, -7.0F, -3.0719F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 131 */         PartPose.m_171423_(22.9676F, 1.0F, 172.6536F, 0.0F, -0.7854F, 0.0F));
/* 132 */     PartDefinition bone2 = eye.m_171599_("bone2", CubeListBuilder.m_171558_().m_171514_(206, 206).m_171488_(-6.0F, -6.0F, -30.664F, 12.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 188.5F));
/* 133 */     PartDefinition eye_r49 = bone2.m_171599_("eye_r49", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 134 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, 0.0F));
/* 135 */     PartDefinition eye_r50 = bone2.m_171599_("eye_r50", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -3.0F, -30.164F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 136 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, -0.3927F));
/* 137 */     PartDefinition eye_r51 = bone2.m_171599_("eye_r51", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 138 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, -0.7854F));
/* 139 */     PartDefinition eye_r52 = bone2.m_171599_("eye_r52", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -3.0F, -30.164F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 140 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, -1.1781F));
/* 141 */     PartDefinition eye_r53 = bone2.m_171599_("eye_r53", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 142 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, -1.5708F));
/* 143 */     PartDefinition eye_r54 = bone2.m_171599_("eye_r54", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -3.0F, -30.164F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 144 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, -1.9635F));
/* 145 */     PartDefinition eye_r55 = bone2.m_171599_("eye_r55", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 146 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, -2.3562F));
/* 147 */     PartDefinition eye_r56 = bone2.m_171599_("eye_r56", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -3.0F, -30.164F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 148 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.3927F, 2.7489F));
/* 149 */     PartDefinition eye_r57 = bone2.m_171599_("eye_r57", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -3.0F, -30.164F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 150 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, -2.7489F));
/* 151 */     PartDefinition eye_r58 = bone2.m_171599_("eye_r58", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 152 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, 2.3562F));
/* 153 */     PartDefinition eye_r59 = bone2.m_171599_("eye_r59", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 154 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, -3.1416F));
/* 155 */     PartDefinition eye_r60 = bone2.m_171599_("eye_r60", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -3.0F, -30.164F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 156 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, 1.9635F));
/* 157 */     PartDefinition eye_r61 = bone2.m_171599_("eye_r61", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -3.0F, -30.164F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 158 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, 1.1781F));
/* 159 */     PartDefinition eye_r62 = bone2.m_171599_("eye_r62", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 160 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, 0.7854F));
/* 161 */     PartDefinition eye_r63 = bone2.m_171599_("eye_r63", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -4.0F, -30.164F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 162 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, 1.5708F));
/* 163 */     PartDefinition eye_r64 = bone2.m_171599_("eye_r64", CubeListBuilder.m_171558_().m_171514_(168, 212).m_171488_(-6.0F, -3.0F, -30.164F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 164 */         PartPose.m_171423_(0.0F, 0.0F, -0.5F, 0.0F, 0.3927F, 0.3927F));
/* 165 */     PartDefinition body = bodyMain.m_171599_("body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 10.0F, 0.0F));
/* 166 */     PartDefinition body1 = body.m_171599_("body1", 
/* 167 */         CubeListBuilder.m_171558_().m_171514_(0, 212).m_171488_(-18.0F, 37.0F, -55.4558F, 36.0F, 8.0F, 36.0F, new CubeDeformation(0.0F)).m_171514_(0, 212).m_171488_(-18.0F, 37.0F, -128.4558F, 36.0F, 8.0F, 36.0F, new CubeDeformation(0.0F))
/* 168 */         .m_171514_(0, 212).m_171488_(-18.0F, 37.0F, -274.4558F, 36.0F, 8.0F, 36.0F, new CubeDeformation(0.0F)).m_171514_(0, 212).m_171488_(-18.0F, 37.0F, -201.4558F, 36.0F, 8.0F, 36.0F, new CubeDeformation(0.0F)), 
/* 169 */         PartPose.m_171419_(0.0F, -36.0F, 56.9706F));
/* 170 */     PartDefinition body_r1 = body1.m_171599_("body_r1", CubeListBuilder.m_171558_().m_171514_(0, 212).m_171488_(-18.0F, -4.0F, -18.0F, 36.0F, 8.0F, 36.0F, new CubeDeformation(1.0F)), 
/* 171 */         PartPose.m_171423_(0.0F, 41.0F, -219.4558F, 0.0F, 3.1416F, 0.0F));
/* 172 */     PartDefinition body_r2 = body1.m_171599_("body_r2", CubeListBuilder.m_171558_().m_171514_(0, 212).m_171488_(-18.0F, -4.0F, -18.0F, 36.0F, 8.0F, 36.0F, new CubeDeformation(1.0F)), 
/* 173 */         PartPose.m_171423_(0.0F, 41.0F, -146.4558F, 0.0F, 3.1416F, 0.0F));
/* 174 */     PartDefinition body_r3 = body1.m_171599_("body_r3", CubeListBuilder.m_171558_().m_171514_(0, 212).m_171488_(-18.0F, -4.0F, -18.0F, 36.0F, 8.0F, 36.0F, new CubeDeformation(1.0F)), 
/* 175 */         PartPose.m_171423_(0.0F, 41.0F, -73.4558F, 0.0F, 3.1416F, 0.0F));
/* 176 */     PartDefinition body2 = body.m_171599_("body2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -36.0F, 36.9706F));
/* 177 */     PartDefinition body_r4 = body2.m_171599_("body_r4", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, 2.0F, -43.4558F, 36.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 178 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
/* 179 */     PartDefinition body_r5 = body2.m_171599_("body_r5", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 180 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 0.0F, 0.0F));
/* 181 */     PartDefinition body_r6 = body2.m_171599_("body_r6", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, 2.0F, -43.4558F, 36.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 182 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -1.5708F, 0.0F, -0.7854F));
/* 183 */     PartDefinition body_r7 = body2.m_171599_("body_r7", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 184 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3562F, 0.0F, 0.7854F));
/* 185 */     PartDefinition body_r8 = body2.m_171599_("body_r8", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 186 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3562F, 0.0F, 1.5708F));
/* 187 */     PartDefinition body_r9 = body2.m_171599_("body_r9", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 188 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3562F, 0.0F, 2.3562F));
/* 189 */     PartDefinition body_r10 = body2.m_171599_("body_r10", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 190 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3562F, 0.0F, -3.1416F));
/* 191 */     PartDefinition body_r11 = body2.m_171599_("body_r11", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 192 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3562F, 0.0F, -0.7854F));
/* 193 */     PartDefinition body_r12 = body2.m_171599_("body_r12", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 194 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -0.7854F, 0.0F, -3.1416F));
/* 195 */     PartDefinition body_r13 = body2.m_171599_("body_r13", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 196 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -0.7854F, 0.0F, 2.3562F));
/* 197 */     PartDefinition body_r14 = body2.m_171599_("body_r14", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 198 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -0.7854F, 0.0F, 1.5708F));
/* 199 */     PartDefinition body_r15 = body2.m_171599_("body_r15", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 200 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -0.7854F, 0.0F, 0.7854F));
/* 201 */     PartDefinition body_r16 = body2.m_171599_("body_r16", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 202 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -0.7854F, 0.0F, -0.7854F));
/* 203 */     PartDefinition body_r17 = body2.m_171599_("body_r17", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, 2.0F, -43.4558F, 36.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 204 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, -0.7854F));
/* 205 */     PartDefinition body_r18 = body2.m_171599_("body_r18", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, 2.0F, -43.4558F, 36.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 206 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -1.5708F, 0.0F, -2.3562F));
/* 207 */     PartDefinition body_r19 = body2.m_171599_("body_r19", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 208 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3562F, 0.0F, -2.3562F));
/* 209 */     PartDefinition body_r20 = body2.m_171599_("body_r20", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 210 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -0.7854F, 0.0F, -2.3562F));
/* 211 */     PartDefinition body_r21 = body2.m_171599_("body_r21", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, 2.0F, -43.4558F, 36.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 212 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, -2.3562F));
/* 213 */     PartDefinition body_r22 = body2.m_171599_("body_r22", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, 2.0F, -43.4558F, 36.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 214 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -1.5708F, 0.0F, -1.5708F));
/* 215 */     PartDefinition body_r23 = body2.m_171599_("body_r23", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 216 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3562F, 0.0F, -1.5708F));
/* 217 */     PartDefinition body_r24 = body2.m_171599_("body_r24", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 218 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -0.7854F, 0.0F, -1.5708F));
/* 219 */     PartDefinition body_r25 = body2.m_171599_("body_r25", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, 2.0F, -43.4558F, 36.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 220 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, -1.5708F));
/* 221 */     PartDefinition body_r26 = body2.m_171599_("body_r26", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 222 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3562F, 0.0F, 0.0F));
/* 223 */     PartDefinition body_r27 = body2.m_171599_("body_r27", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, 2.0F, -43.4558F, 36.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 224 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -1.5708F, 0.0F, 0.0F));
/* 225 */     PartDefinition body_r28 = body2.m_171599_("body_r28", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 226 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, -0.7854F, 0.0F, 0.0F));
/* 227 */     PartDefinition body_r29 = body2.m_171599_("body_r29", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -18.0F, -43.4558F, 36.0F, 36.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 228 */         PartPose.m_171423_(0.0F, 0.0F, 20.0F, 0.0F, 0.0F, 0.0F));
/* 229 */     PartDefinition left = bodyMain.m_171599_("left", 
/* 230 */         CubeListBuilder.m_171558_().m_171514_(183, 117).m_171480_().m_171488_(86.852F, -28.9578F, -51.2322F, 18.0F, 32.0F, 18.0F, new CubeDeformation(-2.0F)).m_171555_(false).m_171514_(183, 117).m_171480_()
/* 231 */         .m_171488_(86.852F, -12.578F, -51.2322F, 18.0F, 23.0F, 18.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(185, 139).m_171480_().m_171488_(83.852F, -2.578F, -49.2322F, 22.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 232 */         .m_171514_(185, 139).m_171480_().m_171488_(84.852F, -6.578F, -45.2322F, 22.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 233 */         PartPose.m_171419_(5.3514F, -1.422F, 10.0497F));
/* 234 */     PartDefinition left_r1 = left.m_171599_("left_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(49.5F, -10.8493F, 5.2221F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 235 */         PartPose.m_171423_(4.0F, 10.0F, 0.0F, -0.3927F, -0.3927F, -1.1781F));
/* 236 */     PartDefinition left_r2 = left.m_171599_("left_r2", 
/* 237 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-38.0F, -8.0F, -12.0F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 238 */         .m_171488_(-12.0F, 3.0F, -12.0F, 40.0F, 24.0F, 24.0F, new CubeDeformation(1.0F)).m_171555_(false).m_171514_(0, 48).m_171480_().m_171488_(-20.0F, -8.0F, -12.0F, 40.0F, 24.0F, 24.0F, new CubeDeformation(4.0F)).m_171555_(false), 
/* 239 */         PartPose.m_171423_(110.3885F, -45.1217F, -26.8885F, -0.3927F, -0.3927F, -0.7854F));
/* 240 */     PartDefinition left_r3 = left.m_171599_("left_r3", CubeListBuilder.m_171558_().m_171514_(185, 139).m_171480_().m_171488_(-10.5F, -7.0F, -3.0F, 22.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(185, 139).m_171480_()
/* 241 */         .m_171488_(-11.5F, -1.0F, -7.0F, 22.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(95.352F, -1.578F, -42.2322F, 0.0F, -1.5708F, 0.0F));
/* 242 */     PartDefinition left_r4 = left.m_171599_("left_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(52.0866F, -2.5563F, 7.7574F, 40.0F, 24.0F, 24.0F, new CubeDeformation(3.0F)).m_171555_(false), 
/* 243 */         PartPose.m_171423_(89.0F, 2.0F, -49.0F, -0.3927F, -0.3927F, -1.1781F));
/* 244 */     PartDefinition left_r5 = left.m_171599_("left_r5", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-22.7933F, 3.5612F, -24.2187F, 40.0F, 24.0F, 24.0F, new CubeDeformation(2.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 245 */         .m_171488_(-18.2925F, -12.9594F, -8.4767F, 40.0F, 24.0F, 24.0F, new CubeDeformation(1.0F)).m_171555_(false), PartPose.m_171423_(109.8885F, -48.1217F, 35.1115F, -0.3927F, -0.3927F, -1.309F));
/* 246 */     PartDefinition left_r6 = left.m_171599_("left_r6", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-17.2067F, -27.5612F, 0.2187F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 247 */         PartPose.m_171423_(101.8885F, -48.1217F, 23.1115F, -0.3927F, -0.3927F, -1.309F));
/* 248 */     PartDefinition left_r7 = left.m_171599_("left_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-11.3302F, 1.7603F, -10.6787F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/* 249 */         .m_171488_(-20.9012F, -10.7924F, -11.5871F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(60.5185F, -37.3499F, 41.5309F, -0.3927F, -0.3927F, -1.309F));
/* 250 */     PartDefinition left_r8 = left.m_171599_("left_r8", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171480_().m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 251 */         PartPose.m_171423_(99.9946F, -30.1657F, 34.9949F, 0.0F, -0.3927F, 0.0F));
/* 252 */     PartDefinition left_r9 = left.m_171599_("left_r9", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171480_().m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 253 */         PartPose.m_171423_(83.9946F, -24.1657F, 34.9949F, 0.0F, -0.3927F, 0.0F));
/* 254 */     PartDefinition left_r10 = left.m_171599_("left_r10", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171480_().m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 255 */         PartPose.m_171423_(67.9946F, -18.1657F, 34.9949F, 0.0F, -0.3927F, 0.0F));
/* 256 */     PartDefinition left_r11 = left.m_171599_("left_r11", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171480_().m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 257 */         PartPose.m_171423_(51.9946F, -12.1657F, 34.9949F, 0.0F, -0.3927F, 0.0F));
/* 258 */     PartDefinition left_r12 = left.m_171599_("left_r12", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171480_().m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 259 */         PartPose.m_171423_(35.9946F, -6.1657F, 34.9949F, 0.0F, -0.3927F, 0.0F));
/* 260 */     PartDefinition left_r13 = left.m_171599_("left_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-28.6698F, -25.7603F, -13.3213F, 40.0F, 24.0F, 24.0F, new CubeDeformation(1.0F)).m_171555_(false), 
/* 261 */         PartPose.m_171423_(60.5185F, -49.3499F, 41.5309F, -0.3927F, -0.3927F, -1.309F));
/* 262 */     PartDefinition left_r14 = left.m_171599_("left_r14", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(53.5F, -43.8493F, -7.7779F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 263 */         .m_171488_(52.5F, -26.8493F, -0.7779F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(4.0F, 8.0F, 0.0F, -0.3927F, -0.3927F, -1.1781F));
/* 264 */     PartDefinition right = bodyMain.m_171599_("right", 
/* 265 */         CubeListBuilder.m_171558_().m_171514_(183, 117).m_171488_(-104.852F, -28.9578F, -51.2322F, 18.0F, 32.0F, 18.0F, new CubeDeformation(-2.0F)).m_171514_(183, 117)
/* 266 */         .m_171488_(-104.852F, -12.578F, -51.2322F, 18.0F, 23.0F, 18.0F, new CubeDeformation(0.0F)).m_171514_(185, 139).m_171488_(-105.852F, -2.578F, -49.2322F, 22.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(185, 139)
/* 267 */         .m_171488_(-106.852F, -6.578F, -45.2322F, 22.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)), 
/* 268 */         PartPose.m_171419_(-5.3514F, -1.422F, 10.0497F));
/* 269 */     PartDefinition right_r1 = right.m_171599_("right_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-89.5F, -10.8493F, 5.2221F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)), 
/* 270 */         PartPose.m_171423_(-4.0F, 10.0F, 0.0F, -0.3927F, 0.3927F, 1.1781F));
/* 271 */     PartDefinition right_r2 = right.m_171599_("right_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.0F, -8.0F, -12.0F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 272 */         .m_171488_(-28.0F, 3.0F, -12.0F, 40.0F, 24.0F, 24.0F, new CubeDeformation(1.0F)).m_171514_(0, 48).m_171488_(-20.0F, -8.0F, -12.0F, 40.0F, 24.0F, 24.0F, new CubeDeformation(4.0F)), 
/* 273 */         PartPose.m_171423_(-110.3885F, -45.1217F, -26.8885F, -0.3927F, 0.3927F, 0.7854F));
/* 274 */     PartDefinition right_r3 = right.m_171599_("right_r3", 
/* 275 */         CubeListBuilder.m_171558_().m_171514_(185, 139).m_171488_(-11.5F, -7.0F, -3.0F, 22.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(185, 139).m_171488_(-10.5F, -1.0F, -7.0F, 22.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)), 
/* 276 */         PartPose.m_171423_(-95.352F, -1.578F, -42.2322F, 0.0F, 1.5708F, 0.0F));
/* 277 */     PartDefinition right_r4 = right.m_171599_("right_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-92.0866F, -2.5563F, 7.7574F, 40.0F, 24.0F, 24.0F, new CubeDeformation(3.0F)), 
/* 278 */         PartPose.m_171423_(-89.0F, 2.0F, -49.0F, -0.3927F, 0.3927F, 1.1781F));
/* 279 */     PartDefinition right_r5 = right.m_171599_("right_r5", 
/* 280 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-17.2067F, 3.5612F, -24.2187F, 40.0F, 24.0F, 24.0F, new CubeDeformation(2.0F)).m_171514_(0, 0).m_171488_(-21.7075F, -12.9594F, -8.4767F, 40.0F, 24.0F, 24.0F, new CubeDeformation(1.0F)), 
/* 281 */         PartPose.m_171423_(-109.8885F, -48.1217F, 35.1115F, -0.3927F, 0.3927F, 1.309F));
/* 282 */     PartDefinition right_r6 = right.m_171599_("right_r6", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-22.7933F, -27.5612F, 0.2187F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)), 
/* 283 */         PartPose.m_171423_(-101.8885F, -48.1217F, 23.1115F, -0.3927F, 0.3927F, 1.309F));
/* 284 */     PartDefinition right_r7 = right.m_171599_("right_r7", 
/* 285 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-28.6698F, 1.7603F, -10.6787F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171514_(0, 48).m_171488_(-19.0988F, -10.7924F, -11.5871F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)), 
/* 286 */         PartPose.m_171423_(-60.5185F, -37.3499F, 41.5309F, -0.3927F, 0.3927F, 1.309F));
/* 287 */     PartDefinition right_r8 = right.m_171599_("right_r8", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 288 */         PartPose.m_171423_(-99.9946F, -30.1657F, 34.9949F, 0.0F, 0.3927F, 0.0F));
/* 289 */     PartDefinition right_r9 = right.m_171599_("right_r9", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 290 */         PartPose.m_171423_(-83.9946F, -24.1657F, 34.9949F, 0.0F, 0.3927F, 0.0F));
/* 291 */     PartDefinition right_r10 = right.m_171599_("right_r10", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 292 */         PartPose.m_171423_(-67.9946F, -18.1657F, 34.9949F, 0.0F, 0.3927F, 0.0F));
/* 293 */     PartDefinition right_r11 = right.m_171599_("right_r11", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 294 */         PartPose.m_171423_(-51.9946F, -12.1657F, 34.9949F, 0.0F, 0.3927F, 0.0F));
/* 295 */     PartDefinition right_r12 = right.m_171599_("right_r12", CubeListBuilder.m_171558_().m_171514_(206, 167).m_171488_(-12.0F, -20.0F, -0.5F, 24.0F, 32.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 296 */         PartPose.m_171423_(-35.9946F, -6.1657F, 34.9949F, 0.0F, 0.3927F, 0.0F));
/* 297 */     PartDefinition right_r13 = right.m_171599_("right_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-11.3302F, -25.7603F, -13.3213F, 40.0F, 24.0F, 24.0F, new CubeDeformation(1.0F)), 
/* 298 */         PartPose.m_171423_(-60.5185F, -49.3499F, 41.5309F, -0.3927F, 0.3927F, 1.309F));
/* 299 */     PartDefinition right_r14 = right.m_171599_("right_r14", 
/* 300 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-93.5F, -43.8493F, -7.7779F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-92.5F, -26.8493F, -0.7779F, 40.0F, 24.0F, 24.0F, new CubeDeformation(0.0F)), 
/* 301 */         PartPose.m_171423_(-4.0F, 8.0F, 0.0F, -0.3927F, 0.3927F, 1.1781F));
/* 302 */     return LayerDefinition.m_171565_(meshdefinition, 256, 256);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 307 */     this.bodyMain.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelTimeCellMoonPalace.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */