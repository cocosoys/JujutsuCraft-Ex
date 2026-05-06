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
/*     */ public class Modelball<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelball"), "main");
/*     */   public final ModelPart ball;
/*     */   
/*     */   public Modelball(ModelPart root) {
/*  28 */     this.ball = root.m_171324_("ball");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition ball = partdefinition.m_171599_("ball", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  35 */     PartDefinition ball_r1 = ball.m_171599_("ball_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 1.5708F));
/*  36 */     PartDefinition ball_r2 = ball.m_171599_("ball_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  37 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3655F, 0.147F, 1.2053F));
/*  38 */     PartDefinition ball_r3 = ball.m_171599_("ball_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  39 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.8567F, 0.274F, -0.8249F));
/*  40 */     PartDefinition ball_r4 = ball.m_171599_("ball_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  41 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1572F, 0.3614F, 0.4215F));
/*  42 */     PartDefinition ball_r5 = ball.m_171599_("ball_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  43 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1572F, -0.3614F, 2.7201F));
/*  44 */     PartDefinition ball_r6 = ball.m_171599_("ball_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  45 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3655F, -0.147F, 1.9363F));
/*  46 */     PartDefinition ball_r7 = ball.m_171599_("ball_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  47 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.8567F, -0.274F, -2.3166F));
/*  48 */     PartDefinition ball_r8 = ball.m_171599_("ball_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 1.5708F));
/*  49 */     PartDefinition ball_r9 = ball.m_171599_("ball_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  50 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.7459F, 0.274F, 1.2859F));
/*  51 */     PartDefinition ball_r10 = ball.m_171599_("ball_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  52 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.5261F, 0.5236F, -0.9553F));
/*  53 */     PartDefinition ball_r11 = ball.m_171599_("ball_r11", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  54 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3655F, 0.7119F, 0.5299F));
/*  55 */     PartDefinition ball_r12 = ball.m_171599_("ball_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  56 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3655F, -0.7119F, 2.6117F));
/*  57 */     PartDefinition ball_r13 = ball.m_171599_("ball_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  58 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.7459F, -0.274F, 1.8557F));
/*  59 */     PartDefinition ball_r14 = ball.m_171599_("ball_r14", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  60 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.5261F, -0.5236F, -2.1863F));
/*  61 */     PartDefinition ball_r15 = ball.m_171599_("ball_r15", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  62 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.1781F, 0.0F, 1.5708F));
/*  63 */     PartDefinition ball_r16 = ball.m_171599_("ball_r16", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  64 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.1493F, 0.3614F, 1.4136F));
/*  65 */     PartDefinition ball_r17 = ball.m_171599_("ball_r17", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  66 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.1007F, 0.7119F, -1.2053F));
/*  67 */     PartDefinition ball_r18 = ball.m_171599_("ball_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  68 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.7459F, 1.0228F, 0.8249F));
/*  69 */     PartDefinition ball_r19 = ball.m_171599_("ball_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  70 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.7459F, -1.0228F, 2.3166F));
/*  71 */     PartDefinition ball_r20 = ball.m_171599_("ball_r20", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  72 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.1493F, -0.3614F, 1.728F));
/*  73 */     PartDefinition ball_r21 = ball.m_171599_("ball_r21", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  74 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.1007F, -0.7119F, -1.9363F));
/*  75 */     PartDefinition ball_r22 = ball.m_171599_("ball_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  76 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 1.5708F));
/*  77 */     PartDefinition ball_r23 = ball.m_171599_("ball_r23", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  78 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, 0.3927F, 1.5708F));
/*  79 */     PartDefinition ball_r24 = ball.m_171599_("ball_r24", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  80 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, 0.7854F, -1.5708F));
/*  81 */     PartDefinition ball_r25 = ball.m_171599_("ball_r25", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  82 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, 1.1781F, 1.5708F));
/*  83 */     PartDefinition ball_r26 = ball.m_171599_("ball_r26", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  84 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, -1.1781F, 1.5708F));
/*  85 */     PartDefinition ball_r27 = ball.m_171599_("ball_r27", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  86 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, -0.3927F, 1.5708F));
/*  87 */     PartDefinition ball_r28 = ball.m_171599_("ball_r28", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  88 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, -0.7854F, -1.5708F));
/*  89 */     PartDefinition ball_r29 = ball.m_171599_("ball_r29", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  90 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.9635F, 0.0F, 1.5708F));
/*  91 */     PartDefinition ball_r30 = ball.m_171599_("ball_r30", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  92 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.9923F, 0.3614F, 1.728F));
/*  93 */     PartDefinition ball_r31 = ball.m_171599_("ball_r31", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  94 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.0409F, 0.7119F, -1.9363F));
/*  95 */     PartDefinition ball_r32 = ball.m_171599_("ball_r32", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  96 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3957F, 1.0228F, 2.3166F));
/*  97 */     PartDefinition ball_r33 = ball.m_171599_("ball_r33", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  98 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3957F, -1.0228F, 0.8249F));
/*  99 */     PartDefinition ball_r34 = ball.m_171599_("ball_r34", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 100 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.9923F, -0.3614F, 1.4136F));
/* 101 */     PartDefinition ball_r35 = ball.m_171599_("ball_r35", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 102 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.0409F, -0.7119F, -1.2053F));
/* 103 */     PartDefinition ball_r36 = ball.m_171599_("ball_r36", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 104 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3562F, 0.0F, 1.5708F));
/* 105 */     PartDefinition ball_r37 = ball.m_171599_("ball_r37", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 106 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3957F, 0.274F, 1.8557F));
/* 107 */     PartDefinition ball_r38 = ball.m_171599_("ball_r38", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 108 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6155F, 0.5236F, -2.1863F));
/* 109 */     PartDefinition ball_r39 = ball.m_171599_("ball_r39", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 110 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.7761F, 0.7119F, 2.6117F));
/* 111 */     PartDefinition ball_r40 = ball.m_171599_("ball_r40", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 112 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.7761F, -0.7119F, 0.5299F));
/* 113 */     PartDefinition ball_r41 = ball.m_171599_("ball_r41", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 114 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.3957F, -0.274F, 1.2859F));
/* 115 */     PartDefinition ball_r42 = ball.m_171599_("ball_r42", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 116 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6155F, -0.5236F, -0.9553F));
/* 117 */     PartDefinition ball_r43 = ball.m_171599_("ball_r43", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 0.0F, 0.0F));
/* 118 */     PartDefinition ball_r44 = ball.m_171599_("ball_r44", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 119 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.7489F, 0.0F, 1.5708F));
/* 120 */     PartDefinition ball_r45 = ball.m_171599_("ball_r45", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 121 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.7761F, 0.147F, 1.9363F));
/* 122 */     PartDefinition ball_r46 = ball.m_171599_("ball_r46", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 123 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.2849F, 0.274F, -2.3166F));
/* 124 */     PartDefinition ball_r47 = ball.m_171599_("ball_r47", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 125 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.9844F, 0.3614F, 2.7201F));
/* 126 */     PartDefinition ball_r48 = ball.m_171599_("ball_r48", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 127 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.9844F, -0.3614F, 0.4215F));
/* 128 */     PartDefinition ball_r49 = ball.m_171599_("ball_r49", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 129 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.7761F, -0.147F, 1.2053F));
/* 130 */     PartDefinition ball_r50 = ball.m_171599_("ball_r50", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 131 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.2849F, -0.274F, -0.8249F));
/* 132 */     PartDefinition ball_r51 = ball.m_171599_("ball_r51", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5137F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 133 */         PartPose.m_171423_(0.0137F, 0.0F, 0.0F, 3.1416F, 0.0F, 1.5708F));
/* 134 */     PartDefinition ball_r52 = ball.m_171599_("ball_r52", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 135 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 3.1416F, 0.0F, 1.9635F));
/* 136 */     PartDefinition ball_r53 = ball.m_171599_("ball_r53", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.3562F));
/* 137 */     PartDefinition ball_r54 = ball.m_171599_("ball_r54", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 138 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 0.0F, 2.7489F));
/* 139 */     PartDefinition ball_r55 = ball.m_171599_("ball_r55", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 140 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 0.0F, 0.3927F));
/* 141 */     PartDefinition ball_r56 = ball.m_171599_("ball_r56", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 142 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 0.0F, 1.1781F));
/* 143 */     PartDefinition ball_r57 = ball.m_171599_("ball_r57", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));
/* 144 */     return LayerDefinition.m_171565_(meshdefinition, 6, 6);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 149 */     this.ball.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 153 */     this.ball.f_104204_ = netHeadYaw / 57.295776F;
/* 154 */     this.ball.f_104203_ = headPitch / 57.295776F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelball.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */