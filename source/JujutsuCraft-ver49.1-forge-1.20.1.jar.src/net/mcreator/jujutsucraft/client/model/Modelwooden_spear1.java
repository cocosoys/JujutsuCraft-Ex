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
/*     */ public class Modelwooden_spear1<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelwooden_spear_1"), "main");
/*     */   public final ModelPart body;
/*     */   
/*     */   public Modelwooden_spear1(ModelPart root) {
/*  28 */     this.body = root.m_171324_("body");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 8.0F, 0.0F));
/*  35 */     PartDefinition body1 = body.m_171599_("body1", CubeListBuilder.m_171558_(), PartPose.m_171423_(1.7804F, -0.748F, -53.6914F, 1.5708F, 0.0F, 0.0F));
/*  36 */     PartDefinition cube_r1 = body1.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  37 */         PartPose.m_171423_(-3.1899F, 0.0F, -2.1884F, -2.8798F, -0.7854F, 3.1416F));
/*  38 */     PartDefinition cube_r2 = body1.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  39 */         PartPose.m_171423_(-3.1899F, 0.0F, 0.6924F, 2.8798F, 0.7854F, 3.1416F));
/*  40 */     PartDefinition cube_r3 = body1.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  41 */         PartPose.m_171423_(0.2477F, 0.0F, -0.7645F, 0.2618F, 1.5708F, 0.0F));
/*  42 */     PartDefinition cube_r4 = body1.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  43 */         PartPose.m_171423_(-0.9954F, 0.0F, -2.6249F, -2.8798F, 0.3927F, 3.1416F));
/*  44 */     PartDefinition cube_r5 = body1.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  45 */         PartPose.m_171423_(-0.9954F, 0.0F, 1.1289F, 2.8798F, -0.3927F, 3.1416F));
/*  46 */     PartDefinition cube_r6 = body1.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  47 */         PartPose.m_171423_(-1.766F, 0.0F, -2.7782F, -2.8798F, 0.0F, 3.1416F));
/*  48 */     PartDefinition cube_r7 = body1.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  49 */         PartPose.m_171423_(-1.766F, 0.0F, 1.2822F, 2.8798F, 0.0F, 3.1416F));
/*  50 */     PartDefinition cube_r8 = body1.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  51 */         PartPose.m_171423_(-2.5366F, 0.0F, -2.6249F, -2.8798F, -0.3927F, 3.1416F));
/*  52 */     PartDefinition cube_r9 = body1.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  53 */         PartPose.m_171423_(-2.5366F, 0.0F, 1.1289F, 2.8798F, 0.3927F, 3.1416F));
/*  54 */     PartDefinition cube_r10 = body1.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  55 */         PartPose.m_171423_(-3.7796F, 0.0F, -0.7645F, 0.2618F, -1.5708F, 0.0F));
/*  56 */     PartDefinition cube_r11 = body1.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(0.2315F, -8.0F, -0.2523F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  57 */         PartPose.m_171423_(0.0F, 0.0F, -1.496F, -2.8798F, 0.7854F, 3.1416F));
/*  58 */     PartDefinition cube_r12 = body1.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(0.2315F, -8.0F, -0.7477F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  59 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.8798F, -0.7854F, 3.1416F));
/*  60 */     PartDefinition cube_r13 = body1.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  61 */         PartPose.m_171423_(-3.6264F, 0.0F, -1.5351F, -2.8798F, -1.1781F, 3.1416F));
/*  62 */     PartDefinition cube_r14 = body1.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  63 */         PartPose.m_171423_(-3.6264F, 0.0F, 0.0391F, 2.8798F, 1.1781F, 3.1416F));
/*  64 */     PartDefinition cube_r15 = body1.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.3978F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  65 */         PartPose.m_171423_(0.0F, 0.0F, -1.496F, -2.8798F, 1.1781F, 3.1416F));
/*  66 */     PartDefinition cube_r16 = body1.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(2, 11).m_171488_(-0.5F, -8.0F, -0.6022F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  67 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.8798F, -1.1781F, 3.1416F));
/*  68 */     PartDefinition body2 = body.m_171599_("body2", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, -9.0F, 1.5708F, 0.0F, 0.0F));
/*  69 */     PartDefinition cube_r17 = body2.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -39.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  70 */         PartPose.m_171423_(-7.8265F, -4.0F, 7.7582F, 0.2618F, -0.7854F, 0.0F));
/*  71 */     PartDefinition cube_r18 = body2.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -39.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  72 */         PartPose.m_171423_(7.8265F, -4.0F, 7.7582F, 0.2618F, 0.7854F, 0.0F));
/*  73 */     PartDefinition cube_r19 = body2.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(1.5207F, -39.0F, -2.8615F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  74 */         PartPose.m_171423_(-9.7069F, -4.0F, -3.9524F, -0.2618F, 0.7854F, 0.0F));
/*  75 */     PartDefinition cube_r20 = body2.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-6.5207F, -39.0F, -2.8615F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  76 */         PartPose.m_171423_(9.7069F, -4.0F, -3.9524F, -0.2618F, -0.7854F, 0.0F));
/*  77 */     PartDefinition cube_r21 = body2.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -39.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  78 */         PartPose.m_171423_(-11.0683F, -4.0F, 0.0683F, -0.2618F, 1.5708F, 0.0F));
/*  79 */     PartDefinition cube_r22 = body2.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -39.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  80 */         PartPose.m_171423_(11.0683F, -4.0F, 0.0683F, -0.2618F, -1.5708F, 0.0F));
/*  81 */     PartDefinition cube_r23 = body2.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -39.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  82 */         PartPose.m_171423_(-4.2357F, -4.0F, 10.1575F, 0.2618F, -0.3927F, 0.0F));
/*  83 */     PartDefinition cube_r24 = body2.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -39.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  84 */         PartPose.m_171423_(4.2357F, -4.0F, 10.1575F, 0.2618F, 0.3927F, 0.0F));
/*  85 */     PartDefinition cube_r25 = body2.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -39.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  86 */         PartPose.m_171423_(-4.2357F, -4.0F, -10.1575F, -0.2618F, 0.3927F, 0.0F));
/*  87 */     PartDefinition cube_r26 = body2.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -39.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  88 */         PartPose.m_171423_(4.2357F, -4.0F, -10.1575F, -0.2618F, -0.3927F, 0.0F));
/*  89 */     PartDefinition cube_r27 = body2.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -39.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  90 */         PartPose.m_171423_(-10.2258F, -4.0F, 4.1673F, 0.2618F, -1.1781F, 0.0F));
/*  91 */     PartDefinition cube_r28 = body2.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -39.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  92 */         PartPose.m_171423_(10.2258F, -4.0F, 4.1673F, 0.2618F, 1.1781F, 0.0F));
/*  93 */     PartDefinition cube_r29 = body2.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -39.0F, -2.0617F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  94 */         PartPose.m_171423_(-9.7069F, -4.0F, -3.9524F, -0.2618F, 1.1781F, 0.0F));
/*  95 */     PartDefinition cube_r30 = body2.m_171599_("cube_r30", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -39.0F, -2.0617F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  96 */         PartPose.m_171423_(9.7069F, -4.0F, -3.9524F, -0.2618F, -1.1781F, 0.0F));
/*  97 */     PartDefinition cube_r31 = body2.m_171599_("cube_r31", 
/*  98 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -39.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171488_(-2.5F, -39.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  99 */         PartPose.m_171423_(0.0F, -4.0F, 11.0F, 0.2618F, 0.0F, 0.0F));
/* 100 */     PartDefinition cube_r32 = body2.m_171599_("cube_r32", 
/* 101 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -39.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171488_(-2.5F, -39.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 102 */         PartPose.m_171423_(0.0F, -4.0F, -11.0F, -0.2618F, 0.0F, 0.0F));
/* 103 */     PartDefinition body3 = body.m_171599_("body3", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 8.0F, 1.5708F, 0.0F, -0.2182F));
/* 104 */     PartDefinition cube_r33 = body3.m_171599_("cube_r33", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -14.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 105 */         PartPose.m_171423_(-7.8265F, 4.0F, 7.7582F, -0.2618F, -0.7854F, 0.0F));
/* 106 */     PartDefinition cube_r34 = body3.m_171599_("cube_r34", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -14.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 107 */         PartPose.m_171423_(7.8265F, 4.0F, 7.7582F, -0.2618F, 0.7854F, 0.0F));
/* 108 */     PartDefinition cube_r35 = body3.m_171599_("cube_r35", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(1.5207F, -14.0F, -2.8615F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 109 */         PartPose.m_171423_(-9.7069F, 4.0F, -3.9524F, 0.2618F, 0.7854F, 0.0F));
/* 110 */     PartDefinition cube_r36 = body3.m_171599_("cube_r36", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-6.5207F, -14.0F, -2.8615F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(9.7069F, 4.0F, -3.9524F, 0.2618F, -0.7854F, 0.0F));
/* 112 */     PartDefinition cube_r37 = body3.m_171599_("cube_r37", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -14.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 113 */         PartPose.m_171423_(-11.0683F, 4.0F, 0.0683F, 0.2618F, 1.5708F, 0.0F));
/* 114 */     PartDefinition cube_r38 = body3.m_171599_("cube_r38", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -14.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 115 */         PartPose.m_171423_(11.0683F, 4.0F, 0.0683F, 0.2618F, -1.5708F, 0.0F));
/* 116 */     PartDefinition cube_r39 = body3.m_171599_("cube_r39", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -14.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(-4.2357F, 4.0F, 10.1575F, -0.2618F, -0.3927F, 0.0F));
/* 118 */     PartDefinition cube_r40 = body3.m_171599_("cube_r40", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -14.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 119 */         PartPose.m_171423_(4.2357F, 4.0F, 10.1575F, -0.2618F, 0.3927F, 0.0F));
/* 120 */     PartDefinition cube_r41 = body3.m_171599_("cube_r41", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -14.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(-4.2357F, 4.0F, -10.1575F, 0.2618F, 0.3927F, 0.0F));
/* 122 */     PartDefinition cube_r42 = body3.m_171599_("cube_r42", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -14.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 123 */         PartPose.m_171423_(4.2357F, 4.0F, -10.1575F, 0.2618F, -0.3927F, 0.0F));
/* 124 */     PartDefinition cube_r43 = body3.m_171599_("cube_r43", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -14.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 125 */         PartPose.m_171423_(-10.2258F, 4.0F, 4.1673F, -0.2618F, -1.1781F, 0.0F));
/* 126 */     PartDefinition cube_r44 = body3.m_171599_("cube_r44", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -14.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 127 */         PartPose.m_171423_(10.2258F, 4.0F, 4.1673F, -0.2618F, 1.1781F, 0.0F));
/* 128 */     PartDefinition cube_r45 = body3.m_171599_("cube_r45", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -14.0F, -2.0617F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 129 */         PartPose.m_171423_(-9.7069F, 4.0F, -3.9524F, 0.2618F, 1.1781F, 0.0F));
/* 130 */     PartDefinition cube_r46 = body3.m_171599_("cube_r46", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -14.0F, -2.0617F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 131 */         PartPose.m_171423_(9.7069F, 4.0F, -3.9524F, 0.2618F, -1.1781F, 0.0F));
/* 132 */     PartDefinition cube_r47 = body3.m_171599_("cube_r47", 
/* 133 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -14.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171488_(-2.5F, -14.0F, -0.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 134 */         PartPose.m_171423_(0.0F, 4.0F, 11.0F, -0.2618F, 0.0F, 0.0F));
/* 135 */     PartDefinition cube_r48 = body3.m_171599_("cube_r48", 
/* 136 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5F, -14.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171488_(-2.5F, -14.0F, -1.5F, 5.0F, 53.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 137 */         PartPose.m_171423_(0.0F, 4.0F, -11.0F, 0.2618F, 0.0F, 0.0F));
/* 138 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 143 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 147 */     this.body.f_104204_ = netHeadYaw / 57.295776F;
/* 148 */     this.body.f_104203_ = headPitch / 57.295776F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelwooden_spear1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */