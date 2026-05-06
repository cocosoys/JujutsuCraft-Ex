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
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Modelcursedspirit3_2<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_2"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart Body;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   
/*     */   public Modelcursedspirit3_2(ModelPart root) {
/*  34 */     this.Head = root.m_171324_("Head");
/*  35 */     this.Body = root.m_171324_("Body");
/*  36 */     this.RightArm = root.m_171324_("RightArm");
/*  37 */     this.LeftArm = root.m_171324_("LeftArm");
/*  38 */     this.RightLeg = root.m_171324_("RightLeg");
/*  39 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  43 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  44 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  45 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -23.0F, -4.0F));
/*  46 */     PartDefinition Eye = Head.m_171599_("Eye", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.0697F, 3.0625F, 3.9626F));
/*  47 */     PartDefinition Eye_r1 = Eye.m_171599_("Eye_r1", CubeListBuilder.m_171558_().m_171514_(22, 84).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  48 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.5708F, 0.0F, -1.5708F));
/*  49 */     PartDefinition Eye_r2 = Eye.m_171599_("Eye_r2", CubeListBuilder.m_171558_().m_171514_(56, 83).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  50 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.5708F, 0.0F, -2.3562F));
/*  51 */     PartDefinition Eye_r3 = Eye.m_171599_("Eye_r3", CubeListBuilder.m_171558_().m_171514_(39, 83).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  52 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.5708F, 0.0F, -2.7489F));
/*  53 */     PartDefinition Eye_r4 = Eye.m_171599_("Eye_r4", CubeListBuilder.m_171558_().m_171514_(83, 18).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  54 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.5708F, 0.0F, -2.7489F));
/*  55 */     PartDefinition Eye_r5 = Eye.m_171599_("Eye_r5", CubeListBuilder.m_171558_().m_171514_(82, 69).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  56 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.1781F, 0.0F, -2.7489F));
/*  57 */     PartDefinition Eye_r6 = Eye.m_171599_("Eye_r6", CubeListBuilder.m_171558_().m_171514_(36, 82).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  58 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -0.7854F, 0.0F, -2.7489F));
/*  59 */     PartDefinition Eye_r7 = Eye.m_171599_("Eye_r7", CubeListBuilder.m_171558_().m_171514_(6, 44).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  60 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, -0.3927F, 0.0F, -2.7489F));
/*  61 */     PartDefinition Eye_r8 = Eye.m_171599_("Eye_r8", CubeListBuilder.m_171558_().m_171514_(61, 80).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  62 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.7489F, 0.0F, -2.7489F));
/*  63 */     PartDefinition Eye_r9 = Eye.m_171599_("Eye_r9", CubeListBuilder.m_171558_().m_171514_(80, 60).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  64 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.3562F, 0.0F, -2.7489F));
/*  65 */     PartDefinition Eye_r10 = Eye.m_171599_("Eye_r10", CubeListBuilder.m_171558_().m_171514_(36, 80).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  66 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.9635F, 0.0F, -2.7489F));
/*  67 */     PartDefinition Eye_r11 = Eye.m_171599_("Eye_r11", CubeListBuilder.m_171558_().m_171514_(80, 17).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  68 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.9635F, 0.0F, -2.7489F));
/*  69 */     PartDefinition Eye_r12 = Eye.m_171599_("Eye_r12", CubeListBuilder.m_171558_().m_171514_(77, 79).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  70 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.3562F, 0.0F, -2.7489F));
/*  71 */     PartDefinition Eye_r13 = Eye.m_171599_("Eye_r13", CubeListBuilder.m_171558_().m_171514_(78, 71).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  72 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.7489F, 0.0F, -2.7489F));
/*  73 */     PartDefinition Eye_r14 = Eye.m_171599_("Eye_r14", CubeListBuilder.m_171558_().m_171514_(78, 69).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  74 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, 0.3927F, 0.0F, -2.7489F));
/*  75 */     PartDefinition Eye_r15 = Eye.m_171599_("Eye_r15", CubeListBuilder.m_171558_().m_171514_(78, 7).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  76 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 0.7854F, 0.0F, -2.7489F));
/*  77 */     PartDefinition Eye_r16 = Eye.m_171599_("Eye_r16", CubeListBuilder.m_171558_().m_171514_(76, 56).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  78 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.1781F, 0.0F, -2.7489F));
/*  79 */     PartDefinition Eye_r17 = Eye.m_171599_("Eye_r17", CubeListBuilder.m_171558_().m_171514_(13, 76).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  80 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.5708F, 0.0F, -2.3562F));
/*  81 */     PartDefinition Eye_r18 = Eye.m_171599_("Eye_r18", CubeListBuilder.m_171558_().m_171514_(3, 76).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  82 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.1781F, 0.0F, -2.3562F));
/*  83 */     PartDefinition Eye_r19 = Eye.m_171599_("Eye_r19", CubeListBuilder.m_171558_().m_171514_(75, 70).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  84 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -0.7854F, 0.0F, -2.3562F));
/*  85 */     PartDefinition Eye_r20 = Eye.m_171599_("Eye_r20", CubeListBuilder.m_171558_().m_171514_(75, 68).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  86 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, -0.3927F, 0.0F, -2.3562F));
/*  87 */     PartDefinition Eye_r21 = Eye.m_171599_("Eye_r21", CubeListBuilder.m_171558_().m_171514_(44, 75).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  88 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.7489F, 0.0F, -2.3562F));
/*  89 */     PartDefinition Eye_r22 = Eye.m_171599_("Eye_r22", CubeListBuilder.m_171558_().m_171514_(16, 75).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  90 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.3562F, 0.0F, -2.3562F));
/*  91 */     PartDefinition Eye_r23 = Eye.m_171599_("Eye_r23", CubeListBuilder.m_171558_().m_171514_(0, 75).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  92 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.9635F, 0.0F, -2.3562F));
/*  93 */     PartDefinition Eye_r24 = Eye.m_171599_("Eye_r24", CubeListBuilder.m_171558_().m_171514_(41, 74).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  94 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.9635F, 0.0F, -2.3562F));
/*  95 */     PartDefinition Eye_r25 = Eye.m_171599_("Eye_r25", CubeListBuilder.m_171558_().m_171514_(30, 74).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  96 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.3562F, 0.0F, -2.3562F));
/*  97 */     PartDefinition Eye_r26 = Eye.m_171599_("Eye_r26", CubeListBuilder.m_171558_().m_171514_(26, 74).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  98 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.7489F, 0.0F, -2.3562F));
/*  99 */     PartDefinition Eye_r27 = Eye.m_171599_("Eye_r27", CubeListBuilder.m_171558_().m_171514_(13, 74).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 100 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, 0.3927F, 0.0F, -2.3562F));
/* 101 */     PartDefinition Eye_r28 = Eye.m_171599_("Eye_r28", CubeListBuilder.m_171558_().m_171514_(3, 74).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 102 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 0.7854F, 0.0F, -2.3562F));
/* 103 */     PartDefinition Eye_r29 = Eye.m_171599_("Eye_r29", CubeListBuilder.m_171558_().m_171514_(58, 73).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 104 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.1781F, 0.0F, -2.3562F));
/* 105 */     PartDefinition Eye_r30 = Eye.m_171599_("Eye_r30", CubeListBuilder.m_171558_().m_171514_(54, 73).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 106 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.5708F, 0.0F, -1.9635F));
/* 107 */     PartDefinition Eye_r31 = Eye.m_171599_("Eye_r31", CubeListBuilder.m_171558_().m_171514_(44, 73).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 108 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.5708F, 0.0F, -1.9635F));
/* 109 */     PartDefinition Eye_r32 = Eye.m_171599_("Eye_r32", CubeListBuilder.m_171558_().m_171514_(73, 35).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 110 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.1781F, 0.0F, -1.9635F));
/* 111 */     PartDefinition Eye_r33 = Eye.m_171599_("Eye_r33", CubeListBuilder.m_171558_().m_171514_(72, 56).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 112 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -0.7854F, 0.0F, -1.9635F));
/* 113 */     PartDefinition Eye_r34 = Eye.m_171599_("Eye_r34", CubeListBuilder.m_171558_().m_171514_(72, 4).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 114 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, -0.3927F, 0.0F, -1.9635F));
/* 115 */     PartDefinition Eye_r35 = Eye.m_171599_("Eye_r35", CubeListBuilder.m_171558_().m_171514_(45, 70).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 116 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.7489F, 0.0F, -1.9635F));
/* 117 */     PartDefinition Eye_r36 = Eye.m_171599_("Eye_r36", CubeListBuilder.m_171558_().m_171514_(68, 56).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 118 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.3562F, 0.0F, -1.9635F));
/* 119 */     PartDefinition Eye_r37 = Eye.m_171599_("Eye_r37", CubeListBuilder.m_171558_().m_171514_(67, 31).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 120 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.9635F, 0.0F, -1.9635F));
/* 121 */     PartDefinition Eye_r38 = Eye.m_171599_("Eye_r38", CubeListBuilder.m_171558_().m_171514_(18, 67).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 122 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.9635F, 0.0F, -1.9635F));
/* 123 */     PartDefinition Eye_r39 = Eye.m_171599_("Eye_r39", CubeListBuilder.m_171558_().m_171514_(52, 66).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 124 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.3562F, 0.0F, -1.9635F));
/* 125 */     PartDefinition Eye_r40 = Eye.m_171599_("Eye_r40", CubeListBuilder.m_171558_().m_171514_(0, 66).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 126 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.7489F, 0.0F, -1.9635F));
/* 127 */     PartDefinition Eye_r41 = Eye.m_171599_("Eye_r41", CubeListBuilder.m_171558_().m_171514_(0, 28).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 128 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, 0.3927F, 0.0F, -1.9635F));
/* 129 */     PartDefinition Eye_r42 = Eye.m_171599_("Eye_r42", CubeListBuilder.m_171558_().m_171514_(65, 37).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 130 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 0.7854F, 0.0F, -1.9635F));
/* 131 */     PartDefinition Eye_r43 = Eye.m_171599_("Eye_r43", CubeListBuilder.m_171558_().m_171514_(64, 56).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 132 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.1781F, 0.0F, -1.9635F));
/* 133 */     PartDefinition Eye_r44 = Eye.m_171599_("Eye_r44", CubeListBuilder.m_171558_().m_171514_(64, 18).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 134 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.5708F, 0.0F, -1.5708F));
/* 135 */     PartDefinition Eye_r45 = Eye.m_171599_("Eye_r45", CubeListBuilder.m_171558_().m_171514_(61, 37).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 136 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.1781F, 0.0F, -1.5708F));
/* 137 */     PartDefinition Eye_r46 = Eye.m_171599_("Eye_r46", CubeListBuilder.m_171558_().m_171514_(60, 56).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 138 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -0.7854F, 0.0F, -1.5708F));
/* 139 */     PartDefinition Eye_r47 = Eye.m_171599_("Eye_r47", CubeListBuilder.m_171558_().m_171514_(34, 58).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 140 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, -0.3927F, 0.0F, -1.5708F));
/* 141 */     PartDefinition Eye_r48 = Eye.m_171599_("Eye_r48", CubeListBuilder.m_171558_().m_171514_(58, 14).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 142 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.7489F, 0.0F, -1.5708F));
/* 143 */     PartDefinition Eye_r49 = Eye.m_171599_("Eye_r49", CubeListBuilder.m_171558_().m_171514_(57, 37).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 144 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.3562F, 0.0F, -1.5708F));
/* 145 */     PartDefinition Eye_r50 = Eye.m_171599_("Eye_r50", CubeListBuilder.m_171558_().m_171514_(18, 57).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 146 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.9635F, 0.0F, -1.5708F));
/* 147 */     PartDefinition Eye_r51 = Eye.m_171599_("Eye_r51", CubeListBuilder.m_171558_().m_171514_(14, 57).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 148 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.9635F, 0.0F, -1.5708F));
/* 149 */     PartDefinition Eye_r52 = Eye.m_171599_("Eye_r52", CubeListBuilder.m_171558_().m_171514_(56, 42).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 150 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.3562F, 0.0F, -1.5708F));
/* 151 */     PartDefinition Eye_r53 = Eye.m_171599_("Eye_r53", CubeListBuilder.m_171558_().m_171514_(54, 48).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 152 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -3.1416F, 0.0F, -1.5708F));
/* 153 */     PartDefinition Eye_r54 = Eye.m_171599_("Eye_r54", CubeListBuilder.m_171558_().m_171514_(54, 14).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 154 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.7489F, 0.0F, -1.5708F));
/* 155 */     PartDefinition Eye_r55 = Eye.m_171599_("Eye_r55", CubeListBuilder.m_171558_().m_171514_(12, 48).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 156 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, 0.3927F, 0.0F, -1.5708F));
/* 157 */     PartDefinition Eye_r56 = Eye.m_171599_("Eye_r56", CubeListBuilder.m_171558_().m_171514_(46, 9).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 158 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 0.7854F, 0.0F, -1.5708F));
/* 159 */     PartDefinition Eye_r57 = Eye.m_171599_("Eye_r57", CubeListBuilder.m_171558_().m_171514_(46, 0).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 160 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.1781F, 0.0F, -1.5708F));
/* 161 */     PartDefinition Eye_r58 = Eye.m_171599_("Eye_r58", CubeListBuilder.m_171558_().m_171514_(12, 93).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 162 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.5708F, 0.0F, -0.7854F));
/* 163 */     PartDefinition Eye_r59 = Eye.m_171599_("Eye_r59", CubeListBuilder.m_171558_().m_171514_(38, 92).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 164 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.5708F, 0.0F, -1.1781F));
/* 165 */     PartDefinition Eye_r60 = Eye.m_171599_("Eye_r60", CubeListBuilder.m_171558_().m_171514_(92, 17).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 166 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.5708F, 0.0F, -1.1781F));
/* 167 */     PartDefinition Eye_r61 = Eye.m_171599_("Eye_r61", CubeListBuilder.m_171558_().m_171514_(9, 92).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 168 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.1781F, 0.0F, -1.1781F));
/* 169 */     PartDefinition Eye_r62 = Eye.m_171599_("Eye_r62", CubeListBuilder.m_171558_().m_171514_(0, 92).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 170 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -0.7854F, 0.0F, -1.1781F));
/* 171 */     PartDefinition Eye_r63 = Eye.m_171599_("Eye_r63", CubeListBuilder.m_171558_().m_171514_(12, 91).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 172 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, -0.3927F, 0.0F, -1.1781F));
/* 173 */     PartDefinition Eye_r64 = Eye.m_171599_("Eye_r64", CubeListBuilder.m_171558_().m_171514_(90, 64).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 174 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.7489F, 0.0F, -1.1781F));
/* 175 */     PartDefinition Eye_r65 = Eye.m_171599_("Eye_r65", CubeListBuilder.m_171558_().m_171514_(90, 62).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 176 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.3562F, 0.0F, -1.1781F));
/* 177 */     PartDefinition Eye_r66 = Eye.m_171599_("Eye_r66", CubeListBuilder.m_171558_().m_171514_(90, 60).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 178 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.9635F, 0.0F, -1.1781F));
/* 179 */     PartDefinition Eye_r67 = Eye.m_171599_("Eye_r67", CubeListBuilder.m_171558_().m_171514_(39, 90).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 180 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.9635F, 0.0F, -1.1781F));
/* 181 */     PartDefinition Eye_r68 = Eye.m_171599_("Eye_r68", CubeListBuilder.m_171558_().m_171514_(9, 90).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 182 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.3562F, 0.0F, -1.1781F));
/* 183 */     PartDefinition Eye_r69 = Eye.m_171599_("Eye_r69", CubeListBuilder.m_171558_().m_171514_(0, 90).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 184 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.7489F, 0.0F, -1.1781F));
/* 185 */     PartDefinition Eye_r70 = Eye.m_171599_("Eye_r70", CubeListBuilder.m_171558_().m_171514_(36, 89).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 186 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, 0.3927F, 0.0F, -1.1781F));
/* 187 */     PartDefinition Eye_r71 = Eye.m_171599_("Eye_r71", CubeListBuilder.m_171558_().m_171514_(89, 35).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 188 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 0.7854F, 0.0F, -1.1781F));
/* 189 */     PartDefinition Eye_r72 = Eye.m_171599_("Eye_r72", CubeListBuilder.m_171558_().m_171514_(89, 33).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 190 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.1781F, 0.0F, -1.1781F));
/* 191 */     PartDefinition Eye_r73 = Eye.m_171599_("Eye_r73", CubeListBuilder.m_171558_().m_171514_(89, 28).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 192 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.5708F, 0.0F, -0.7854F));
/* 193 */     PartDefinition Eye_r74 = Eye.m_171599_("Eye_r74", CubeListBuilder.m_171558_().m_171514_(89, 18).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 194 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.1781F, 0.0F, -0.7854F));
/* 195 */     PartDefinition Eye_r75 = Eye.m_171599_("Eye_r75", CubeListBuilder.m_171558_().m_171514_(80, 88).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 196 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -0.7854F, 0.0F, -0.7854F));
/* 197 */     PartDefinition Eye_r76 = Eye.m_171599_("Eye_r76", CubeListBuilder.m_171558_().m_171514_(88, 52).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 198 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, -0.3927F, 0.0F, -0.7854F));
/* 199 */     PartDefinition Eye_r77 = Eye.m_171599_("Eye_r77", CubeListBuilder.m_171558_().m_171514_(88, 26).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 200 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.7489F, 0.0F, -0.7854F));
/* 201 */     PartDefinition Eye_r78 = Eye.m_171599_("Eye_r78", CubeListBuilder.m_171558_().m_171514_(86, 69).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 202 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.3562F, 0.0F, -0.7854F));
/* 203 */     PartDefinition Eye_r79 = Eye.m_171599_("Eye_r79", CubeListBuilder.m_171558_().m_171514_(86, 17).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 204 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.9635F, 0.0F, -0.7854F));
/* 205 */     PartDefinition Eye_r80 = Eye.m_171599_("Eye_r80", CubeListBuilder.m_171558_().m_171514_(72, 84).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 206 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.9635F, 0.0F, -0.7854F));
/* 207 */     PartDefinition Eye_r81 = Eye.m_171599_("Eye_r81", CubeListBuilder.m_171558_().m_171514_(64, 84).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 208 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.3562F, 0.0F, -0.7854F));
/* 209 */     PartDefinition Eye_r82 = Eye.m_171599_("Eye_r82", CubeListBuilder.m_171558_().m_171514_(84, 52).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 210 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.7489F, 0.0F, -0.7854F));
/* 211 */     PartDefinition Eye_r83 = Eye.m_171599_("Eye_r83", CubeListBuilder.m_171558_().m_171514_(36, 84).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 212 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, 0.3927F, 0.0F, -0.7854F));
/* 213 */     PartDefinition Eye_r84 = Eye.m_171599_("Eye_r84", CubeListBuilder.m_171558_().m_171514_(84, 26).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 214 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 0.7854F, 0.0F, -0.7854F));
/* 215 */     PartDefinition Eye_r85 = Eye.m_171599_("Eye_r85", CubeListBuilder.m_171558_().m_171514_(26, 84).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 216 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.1781F, 0.0F, -0.7854F));
/* 217 */     PartDefinition Eye_r86 = Eye.m_171599_("Eye_r86", CubeListBuilder.m_171558_().m_171514_(18, 99).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 218 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.5708F, 0.0F, -0.3927F));
/* 219 */     PartDefinition Eye_r87 = Eye.m_171599_("Eye_r87", CubeListBuilder.m_171558_().m_171514_(14, 99).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 220 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.5708F, 0.0F, -0.3927F));
/* 221 */     PartDefinition Eye_r88 = Eye.m_171599_("Eye_r88", CubeListBuilder.m_171558_().m_171514_(98, 54).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 222 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.1781F, 0.0F, -0.3927F));
/* 223 */     PartDefinition Eye_r89 = Eye.m_171599_("Eye_r89", CubeListBuilder.m_171558_().m_171514_(12, 97).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 224 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -0.7854F, 0.0F, -0.3927F));
/* 225 */     PartDefinition Eye_r90 = Eye.m_171599_("Eye_r90", CubeListBuilder.m_171558_().m_171514_(97, 1).m_171488_(-0.5F, -0.5F, -2.4637F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 226 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, 0.0F, 0.0F, -0.3927F));
/* 227 */     PartDefinition Eye_r91 = Eye.m_171599_("Eye_r91", CubeListBuilder.m_171558_().m_171514_(96, 89).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 228 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, -0.3927F, 0.0F, -0.3927F));
/* 229 */     PartDefinition Eye_r92 = Eye.m_171599_("Eye_r92", CubeListBuilder.m_171558_().m_171514_(96, 62).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 230 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.7489F, 0.0F, -0.3927F));
/* 231 */     PartDefinition Eye_r93 = Eye.m_171599_("Eye_r93", CubeListBuilder.m_171558_().m_171514_(95, 18).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 232 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.3562F, 0.0F, -0.3927F));
/* 233 */     PartDefinition Eye_r94 = Eye.m_171599_("Eye_r94", CubeListBuilder.m_171558_().m_171514_(54, 94).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 234 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.9635F, 0.0F, -0.3927F));
/* 235 */     PartDefinition Eye_r95 = Eye.m_171599_("Eye_r95", CubeListBuilder.m_171558_().m_171514_(94, 42).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 236 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.9635F, 0.0F, -0.3927F));
/* 237 */     PartDefinition Eye_r96 = Eye.m_171599_("Eye_r96", CubeListBuilder.m_171558_().m_171514_(94, 40).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 238 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.3562F, 0.0F, -0.3927F));
/* 239 */     PartDefinition Eye_r97 = Eye.m_171599_("Eye_r97", CubeListBuilder.m_171558_().m_171514_(38, 94).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 240 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.7489F, 0.0F, -0.3927F));
/* 241 */     PartDefinition Eye_r98 = Eye.m_171599_("Eye_r98", CubeListBuilder.m_171558_().m_171514_(94, 2).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 242 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, 0.3927F, 0.0F, -0.3927F));
/* 243 */     PartDefinition Eye_r99 = Eye.m_171599_("Eye_r99", CubeListBuilder.m_171558_().m_171514_(94, 0).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 244 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 0.7854F, 0.0F, -0.3927F));
/* 245 */     PartDefinition Eye_r100 = Eye.m_171599_("Eye_r100", CubeListBuilder.m_171558_().m_171514_(93, 61).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 246 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.1781F, 0.0F, -0.3927F));
/* 247 */     PartDefinition Eye_r101 = Eye.m_171599_("Eye_r101", CubeListBuilder.m_171558_().m_171514_(102, 50).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 248 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.5708F, 0.0F, 0.0F));
/* 249 */     PartDefinition Eye_r102 = Eye.m_171599_("Eye_r102", CubeListBuilder.m_171558_().m_171514_(24, 102).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 250 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.1781F, 0.0F, 0.0F));
/* 251 */     PartDefinition Eye_r103 = Eye.m_171599_("Eye_r103", CubeListBuilder.m_171558_().m_171514_(101, 55).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 252 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -0.7854F, 0.0F, 0.0F));
/* 253 */     PartDefinition Eye_r104 = Eye.m_171599_("Eye_r104", CubeListBuilder.m_171558_().m_171514_(100, 94).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 254 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, -0.3927F, 0.0F, 0.0F));
/* 255 */     PartDefinition Eye_r105 = Eye.m_171599_("Eye_r105", CubeListBuilder.m_171558_().m_171514_(100, 67).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 256 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.7489F, 0.0F, 0.0F));
/* 257 */     PartDefinition Eye_r106 = Eye.m_171599_("Eye_r106", CubeListBuilder.m_171558_().m_171514_(100, 20).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 258 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -2.3562F, 0.0F, 0.0F));
/* 259 */     PartDefinition Eye_r107 = Eye.m_171599_("Eye_r107", CubeListBuilder.m_171558_().m_171514_(99, 76).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 260 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, -1.9635F, 0.0F, 0.0F));
/* 261 */     PartDefinition Eye_r108 = Eye.m_171599_("Eye_r108", CubeListBuilder.m_171558_().m_171514_(103, 31).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 262 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.9635F, 0.0F, 0.0F));
/* 263 */     PartDefinition Eye_r109 = Eye.m_171599_("Eye_r109", CubeListBuilder.m_171558_().m_171514_(102, 80).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 264 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.3562F, 0.0F, 0.0F));
/* 265 */     PartDefinition Eye_r110 = Eye.m_171599_("Eye_r110", CubeListBuilder.m_171558_().m_171514_(78, 102).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 266 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 2.7489F, 0.0F, 0.0F));
/* 267 */     PartDefinition Eye_r111 = Eye.m_171599_("Eye_r111", CubeListBuilder.m_171558_().m_171514_(104, 67).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 268 */         PartPose.m_171423_(0.0F, -3.0F, -3.93F, 0.3927F, 0.0F, 0.0F));
/* 269 */     PartDefinition Eye_r112 = Eye.m_171599_("Eye_r112", CubeListBuilder.m_171558_().m_171514_(48, 104).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 270 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 0.7854F, 0.0F, 0.0F));
/* 271 */     PartDefinition Eye_r113 = Eye.m_171599_("Eye_r113", CubeListBuilder.m_171558_().m_171514_(105, 69).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 272 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.1781F, 0.0F, 0.0F));
/* 273 */     PartDefinition Eye_r114 = Eye.m_171599_("Eye_r114", CubeListBuilder.m_171558_().m_171514_(105, 81).m_171488_(-0.5F, -0.5F, -2.5137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 274 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 1.5708F, 0.0F, 0.0F));
/* 275 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 276 */     PartDefinition Sealed = Body.m_171599_("Sealed", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.6045F, -15.6229F, -1.0452F));
/* 277 */     PartDefinition Sealed_r1 = Sealed.m_171599_("Sealed_r1", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171480_().m_171488_(0.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 278 */         PartPose.m_171423_(11.1089F, 18.2F, -6.2F, 1.309F, 0.3927F, -2.3126F));
/* 279 */     PartDefinition Sealed_r2 = Sealed.m_171599_("Sealed_r2", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171480_().m_171488_(0.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 280 */         PartPose.m_171423_(10.4089F, 15.5F, -6.2F, 1.309F, 0.3927F, -2.3126F));
/* 281 */     PartDefinition Sealed_r3 = Sealed.m_171599_("Sealed_r3", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171480_().m_171488_(0.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 282 */         PartPose.m_171423_(8.4089F, 7.5F, -5.5F, 1.309F, 0.3927F, -2.3126F));
/* 283 */     PartDefinition Sealed_r4 = Sealed.m_171599_("Sealed_r4", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171480_().m_171488_(0.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 284 */         PartPose.m_171423_(9.3089F, 12.8F, -6.8F, 1.309F, 0.3927F, -2.3126F));
/* 285 */     PartDefinition Sealed_r5 = Sealed.m_171599_("Sealed_r5", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171480_().m_171488_(0.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 286 */         PartPose.m_171423_(9.1089F, 10.2F, -6.1F, 1.309F, 0.3927F, -2.3126F));
/* 287 */     PartDefinition Sealed_r6 = Sealed.m_171599_("Sealed_r6", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171480_().m_171488_(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 288 */         PartPose.m_171423_(7.6418F, 4.9114F, -5.3737F, 1.1781F, 0.4363F, -1.6144F));
/* 289 */     PartDefinition Sealed_r7 = Sealed.m_171599_("Sealed_r7", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171480_().m_171488_(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 290 */         PartPose.m_171423_(7.3418F, 2.1114F, -4.8737F, 1.1781F, 0.3491F, -1.789F));
/* 291 */     PartDefinition Sealed_r8 = Sealed.m_171599_("Sealed_r8", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171480_().m_171488_(0.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 292 */         PartPose.m_171423_(7.2089F, 0.0F, -4.0F, 1.1781F, 0.0873F, -1.6144F));
/* 293 */     PartDefinition Sealed_r9 = Sealed.m_171599_("Sealed_r9", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171488_(-1.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), 
/* 294 */         PartPose.m_171423_(0.0F, 0.0F, -4.0F, 1.1781F, -0.0873F, 1.6144F));
/* 295 */     PartDefinition Sealed_r10 = Sealed.m_171599_("Sealed_r10", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171488_(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), 
/* 296 */         PartPose.m_171423_(-0.1328F, 2.1114F, -4.8737F, 1.1781F, -0.3491F, 1.789F));
/* 297 */     PartDefinition Sealed_r11 = Sealed.m_171599_("Sealed_r11", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171488_(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), 
/* 298 */         PartPose.m_171423_(-0.4328F, 4.9114F, -5.3737F, 1.1781F, -0.4363F, 1.6144F));
/* 299 */     PartDefinition Sealed_r12 = Sealed.m_171599_("Sealed_r12", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171488_(-1.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), 
/* 300 */         PartPose.m_171423_(-1.2F, 7.5F, -5.5F, 1.309F, -0.3927F, 2.3126F));
/* 301 */     PartDefinition Sealed_r13 = Sealed.m_171599_("Sealed_r13", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171488_(-1.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), 
/* 302 */         PartPose.m_171423_(-1.9F, 10.2F, -6.1F, 1.309F, -0.3927F, 2.3126F));
/* 303 */     PartDefinition Sealed_r14 = Sealed.m_171599_("Sealed_r14", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171488_(-1.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), 
/* 304 */         PartPose.m_171423_(-2.1F, 12.8F, -6.8F, 1.309F, -0.3927F, 2.3126F));
/* 305 */     PartDefinition Sealed_r15 = Sealed.m_171599_("Sealed_r15", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171488_(-1.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), 
/* 306 */         PartPose.m_171423_(-3.2F, 15.5F, -6.2F, 1.309F, -0.3927F, 2.3126F));
/* 307 */     PartDefinition Sealed_r16 = Sealed.m_171599_("Sealed_r16", CubeListBuilder.m_171558_().m_171514_(0, 124).m_171488_(-1.0F, -1.6F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), 
/* 308 */         PartPose.m_171423_(-3.9F, 18.2F, -6.2F, 1.309F, -0.3927F, 2.3126F));
/* 309 */     PartDefinition Tongue = Body.m_171599_("Tongue", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -1.329F, 0.1623F));
/* 310 */     PartDefinition Tongue_r1 = Tongue.m_171599_("Tongue_r1", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-4.0F, -4.1596F, 3.7544F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 311 */         PartPose.m_171423_(0.0F, 4.6157F, -6.6667F, 0.1309F, 0.0F, 0.0F));
/* 312 */     PartDefinition Tongue_r2 = Tongue.m_171599_("Tongue_r2", 
/* 313 */         CubeListBuilder.m_171558_().m_171514_(40, 54).m_171488_(-4.0F, -3.6912F, -9.622F, 8.0F, 4.0F, 4.0F, new CubeDeformation(-0.9F)).m_171514_(60, 48).m_171488_(-4.0F, -3.6912F, -7.622F, 8.0F, 4.0F, 4.0F, new CubeDeformation(-0.6F)), 
/* 314 */         PartPose.m_171423_(0.0F, 4.4157F, -5.6667F, 0.829F, 0.0F, 0.0F));
/* 315 */     PartDefinition Tongue_r3 = Tongue.m_171599_("Tongue_r3", CubeListBuilder.m_171558_().m_171514_(60, 58).m_171488_(-4.0F, -2.7392F, -5.1758F, 8.0F, 4.0F, 4.0F, new CubeDeformation(-0.3F)), 
/* 316 */         PartPose.m_171423_(0.0F, 4.4157F, -5.6667F, 0.6109F, 0.0F, 0.0F));
/* 317 */     PartDefinition Tongue_r4 = Tongue.m_171599_("Tongue_r4", CubeListBuilder.m_171558_().m_171514_(24, 6).m_171488_(-4.0F, -2.2076F, -0.9682F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 318 */         PartPose.m_171423_(0.0F, 4.6157F, -6.6667F, 0.5236F, 0.0F, 0.0F));
/* 319 */     PartDefinition Tooth = Body.m_171599_("Tooth", CubeListBuilder.m_171558_(), PartPose.m_171419_(6.4F, 4.9975F, 3.4453F));
/* 320 */     PartDefinition Teeth_r1 = Tooth.m_171599_("Teeth_r1", 
/* 321 */         CubeListBuilder.m_171558_().m_171514_(22, 26).m_171488_(-1.0F, -2.0F, -0.2F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(46, 5).m_171488_(-3.7048F, -2.0F, -0.2F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 322 */         PartPose.m_171423_(-5.0476F, -20.8312F, -8.4345F, -0.2618F, 0.0F, 0.0F));
/* 323 */     PartDefinition Teeth_r2 = Tooth.m_171599_("Teeth_r2", 
/* 324 */         CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-1.0F, 1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(12, 44).m_171488_(-3.7048F, 1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 325 */         PartPose.m_171423_(-5.0476F, -20.8312F, -8.4345F, -0.1309F, 0.0F, 0.0F));
/* 326 */     PartDefinition Teeth_r3 = Tooth.m_171599_("Teeth_r3", CubeListBuilder.m_171558_().m_171514_(60, 66).m_171488_(-1.1F, -4.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 327 */         PartPose.m_171423_(-4.552F, -12.0934F, -9.4843F, -0.0873F, -0.1309F, -0.0873F));
/* 328 */     PartDefinition Teeth_r4 = Tooth.m_171599_("Teeth_r4", CubeListBuilder.m_171558_().m_171514_(64, 22).m_171488_(-1.1F, -0.7F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 329 */         PartPose.m_171423_(-4.552F, -12.0934F, -9.4843F, -0.0873F, -0.1309F, -0.2618F));
/* 330 */     PartDefinition Teeth_r5 = Tooth.m_171599_("Teeth_r5", CubeListBuilder.m_171558_().m_171514_(21, 5).m_171488_(-0.3F, 3.1F, -0.4F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 331 */         PartPose.m_171423_(-4.5476F, -12.6022F, -9.5178F, -0.1309F, -0.1309F, 0.0F));
/* 332 */     PartDefinition Teeth_r6 = Tooth.m_171599_("Teeth_r6", CubeListBuilder.m_171558_().m_171514_(34, 54).m_171488_(0.3F, 6.5F, -0.4F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 333 */         PartPose.m_171423_(-4.5476F, -12.6022F, -9.5178F, -0.1309F, -0.1309F, 0.0873F));
/* 334 */     PartDefinition Teeth_r7 = Tooth.m_171599_("Teeth_r7", CubeListBuilder.m_171558_().m_171514_(72, 0).m_171488_(-4.3F, 6.5F, -0.4F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 335 */         PartPose.m_171423_(-8.2524F, -12.6022F, -9.5178F, -0.1309F, 0.1309F, -0.0873F));
/* 336 */     PartDefinition Teeth_r8 = Tooth.m_171599_("Teeth_r8", CubeListBuilder.m_171558_().m_171514_(72, 40).m_171488_(-2.7F, 3.1F, -0.4F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 337 */         PartPose.m_171423_(-8.2524F, -12.6022F, -9.5178F, -0.1309F, 0.1309F, 0.0F));
/* 338 */     PartDefinition Teeth_r9 = Tooth.m_171599_("Teeth_r9", CubeListBuilder.m_171558_().m_171514_(26, 68).m_171488_(-1.9F, -4.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 339 */         PartPose.m_171423_(-8.248F, -12.0934F, -9.4843F, -0.0873F, 0.1309F, 0.0873F));
/* 340 */     PartDefinition Teeth_r10 = Tooth.m_171599_("Teeth_r10", CubeListBuilder.m_171558_().m_171514_(47, 91).m_171488_(-1.9F, -0.7F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 341 */         PartPose.m_171423_(-8.248F, -12.0934F, -9.4843F, -0.0873F, 0.1309F, 0.2618F));
/* 342 */     PartDefinition BodyMouth = Body.m_171599_("BodyMouth", 
/* 343 */         CubeListBuilder.m_171558_().m_171514_(98, 5).m_171488_(-0.1773F, 26.5702F, -8.9151F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(60, 104).m_171488_(0.8227F, -5.0298F, -4.5151F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 344 */         PartPose.m_171419_(-2.8227F, -19.1702F, 1.4151F));
/* 345 */     PartDefinition Body_r1 = BodyMouth.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(112, 2).m_171480_().m_171488_(-2.5F, -1.0F, -1.5F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 346 */         PartPose.m_171423_(9.8022F, 21.4739F, -7.0026F, 0.7418F, 0.0F, 1.7017F));
/* 347 */     PartDefinition Body_r2 = BodyMouth.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(102, 95).m_171480_().m_171488_(-6.5F, -1.0F, -1.9F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 348 */         PartPose.m_171423_(7.6933F, 16.8423F, -8.6939F, 0.2182F, 0.2182F, 1.309F));
/* 349 */     PartDefinition Body_r3 = BodyMouth.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(80, 47).m_171480_().m_171488_(-3.3F, -3.0F, -0.9F, 6.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 350 */         PartPose.m_171423_(8.1254F, 27.4739F, -8.8523F, 0.0F, 0.2618F, -0.7418F));
/* 351 */     PartDefinition Body_r4 = BodyMouth.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(97, 57).m_171480_().m_171488_(16.7F, -5.8F, -1.3F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 352 */         PartPose.m_171423_(3.9643F, 3.2739F, -7.75F, 0.3054F, 0.0F, 1.5708F));
/* 353 */     PartDefinition Body_r5 = BodyMouth.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(79, 7).m_171480_().m_171488_(10.1F, -1.0F, -1.2F, 8.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 354 */         PartPose.m_171423_(3.9643F, 3.2739F, -7.75F, 0.3054F, 0.0873F, 1.309F));
/* 355 */     PartDefinition Body_r6 = BodyMouth.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(21, 0).m_171480_().m_171488_(-3.2F, -2.1F, -0.2F, 11.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 356 */         PartPose.m_171423_(3.9643F, 3.2739F, -7.35F, 0.3054F, 0.1745F, 1.4835F));
/* 357 */     PartDefinition Body_r7 = BodyMouth.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(26, 102).m_171480_().m_171488_(-1.0F, -1.5F, -1.5F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 358 */         PartPose.m_171423_(5.4212F, -2.1635F, -4.1F, 0.3491F, 0.5236F, 1.8326F));
/* 359 */     PartDefinition Body_r8 = BodyMouth.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(21, 16).m_171480_().m_171488_(-0.8F, -1.3F, -1.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 360 */         PartPose.m_171423_(5.6453F, -3.0F, -4.0F, 0.1745F, 0.3054F, 1.1781F));
/* 361 */     PartDefinition Body_r9 = BodyMouth.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(49, 0).m_171480_().m_171488_(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 362 */         PartPose.m_171423_(5.202F, -3.0827F, -3.605F, 0.0F, 0.3927F, 0.3927F));
/* 363 */     PartDefinition Body_r10 = BodyMouth.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(21, 16).m_171488_(-1.2F, -1.3F, -1.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 364 */         PartPose.m_171423_(0.0F, -3.0F, -4.0F, 0.1745F, -0.3054F, -1.1781F));
/* 365 */     PartDefinition Body_r11 = BodyMouth.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(49, 0).m_171488_(-1.0F, -1.5F, -1.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 366 */         PartPose.m_171423_(0.4434F, -3.0827F, -3.605F, 0.0F, -0.3927F, -0.3927F));
/* 367 */     PartDefinition Body_r12 = BodyMouth.m_171599_("Body_r12", CubeListBuilder.m_171558_().m_171514_(26, 102).m_171488_(-4.0F, -1.5F, -1.5F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 368 */         PartPose.m_171423_(0.2241F, -2.1635F, -4.1F, 0.3491F, -0.5236F, -1.8326F));
/* 369 */     PartDefinition Body_r13 = BodyMouth.m_171599_("Body_r13", CubeListBuilder.m_171558_().m_171514_(112, 2).m_171488_(-2.5F, -1.0F, -1.5F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 370 */         PartPose.m_171423_(-4.1569F, 21.4739F, -7.0026F, 0.7418F, 0.0F, -1.7017F));
/* 371 */     PartDefinition Body_r14 = BodyMouth.m_171599_("Body_r14", CubeListBuilder.m_171558_().m_171514_(97, 57).m_171488_(-21.7F, -5.8F, -1.3F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 372 */         PartPose.m_171423_(1.6811F, 3.2739F, -7.75F, 0.3054F, 0.0F, -1.5708F));
/* 373 */     PartDefinition Body_r15 = BodyMouth.m_171599_("Body_r15", CubeListBuilder.m_171558_().m_171514_(80, 47).m_171488_(-2.7F, -3.0F, -0.9F, 6.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 374 */         PartPose.m_171423_(-2.48F, 27.4739F, -8.8523F, 0.0F, -0.2618F, 0.7418F));
/* 375 */     PartDefinition Body_r16 = BodyMouth.m_171599_("Body_r16", CubeListBuilder.m_171558_().m_171514_(79, 7).m_171488_(-18.1F, -1.0F, -1.2F, 8.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 376 */         PartPose.m_171423_(1.6811F, 3.2739F, -7.75F, 0.3054F, -0.0873F, -1.309F));
/* 377 */     PartDefinition Body_r17 = BodyMouth.m_171599_("Body_r17", CubeListBuilder.m_171558_().m_171514_(102, 95).m_171488_(3.5F, -1.0F, -1.9F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 378 */         PartPose.m_171423_(-2.048F, 16.8423F, -8.6939F, 0.2182F, -0.2182F, -1.309F));
/* 379 */     PartDefinition Body_r18 = BodyMouth.m_171599_("Body_r18", CubeListBuilder.m_171558_().m_171514_(21, 0).m_171488_(-7.8F, -2.1F, -0.2F, 11.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 380 */         PartPose.m_171423_(1.6811F, 3.2739F, -7.35F, 0.3054F, -0.1745F, -1.4835F));
/* 381 */     PartDefinition BodyMain = Body.m_171599_("BodyMain", CubeListBuilder.m_171558_().m_171514_(0, 63).m_171488_(-3.0F, -16.6F, -5.5F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 382 */     PartDefinition BodyMain_r1 = BodyMain.m_171599_("BodyMain_r1", CubeListBuilder.m_171558_().m_171514_(64, 14).m_171480_().m_171488_(-2.0F, 1.4752F, 0.2707F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 383 */         PartPose.m_171423_(2.5F, -20.9274F, 5.2423F, 0.7854F, 0.0F, -0.6545F));
/* 384 */     PartDefinition BodyMain_r2 = BodyMain.m_171599_("BodyMain_r2", CubeListBuilder.m_171558_().m_171514_(22, 16).m_171480_().m_171488_(-3.0F, 0.8071F, -6.42F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 385 */         PartPose.m_171423_(2.5F, -20.9274F, 5.2423F, 0.3927F, 0.0F, -0.6545F));
/* 386 */     PartDefinition BodyMain_r3 = BodyMain.m_171599_("BodyMain_r3", CubeListBuilder.m_171558_().m_171514_(28, 36).m_171480_().m_171488_(-4.0F, 2.9274F, -11.7423F, 7.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 387 */         PartPose.m_171423_(2.5F, -20.9274F, 5.2423F, 0.0F, 0.0F, -0.6545F));
/* 388 */     PartDefinition BodyMain_r4 = BodyMain.m_171599_("BodyMain_r4", CubeListBuilder.m_171558_().m_171514_(62, 66).m_171480_().m_171488_(-2.2F, -1.5F, -3.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 389 */         PartPose.m_171423_(4.0884F, -25.9164F, 8.7813F, 0.6545F, 0.3491F, -1.309F));
/* 390 */     PartDefinition BodyMain_r5 = BodyMain.m_171599_("BodyMain_r5", CubeListBuilder.m_171558_().m_171514_(67, 23).m_171480_().m_171488_(-3.0F, -1.4F, -4.0F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 391 */         PartPose.m_171423_(5.8715F, -23.1322F, 3.6483F, 0.3054F, 0.1309F, -1.309F));
/* 392 */     PartDefinition BodyMain_r6 = BodyMain.m_171599_("BodyMain_r6", CubeListBuilder.m_171558_().m_171514_(12, 45).m_171480_().m_171488_(-3.0961F, 2.0872F, -10.768F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 393 */         PartPose.m_171423_(3.84F, -23.9274F, 5.2423F, 0.0F, 0.1309F, -1.309F));
/* 394 */     PartDefinition BodyMain_r7 = BodyMain.m_171599_("BodyMain_r7", CubeListBuilder.m_171558_().m_171514_(36, 45).m_171480_().m_171488_(-3.0641F, 0.2282F, -8.5651F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 395 */         PartPose.m_171423_(5.153F, -27.7379F, 3.0624F, 0.0F, 0.1309F, -1.7453F));
/* 396 */     PartDefinition BodyMain_r8 = BodyMain.m_171599_("BodyMain_r8", CubeListBuilder.m_171558_().m_171514_(26, 63).m_171480_().m_171488_(-2.0F, -1.5F, -1.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 397 */         PartPose.m_171423_(2.8524F, -36.3336F, -5.3891F, 0.4363F, -0.1309F, -1.7017F));
/* 398 */     PartDefinition BodyMain_r9 = BodyMain.m_171599_("BodyMain_r9", CubeListBuilder.m_171558_().m_171514_(98, 26).m_171480_().m_171488_(-2.5F, -1.8F, -1.0F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 399 */         PartPose.m_171423_(2.7779F, -41.2339F, -3.7916F, 0.7418F, -0.3927F, -1.6144F));
/* 400 */     PartDefinition BodyMain_r10 = BodyMain.m_171599_("BodyMain_r10", CubeListBuilder.m_171558_().m_171514_(0, 57).m_171480_().m_171488_(-5.2187F, -0.1036F, -1.4348F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 401 */         PartPose.m_171423_(4.1263F, -33.7379F, -5.0629F, 1.2217F, -0.1309F, -1.9635F));
/* 402 */     PartDefinition BodyMain_r11 = BodyMain.m_171599_("BodyMain_r11", CubeListBuilder.m_171558_().m_171514_(30, 45).m_171480_().m_171488_(-2.0F, -1.8F, -0.8F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 403 */         PartPose.m_171423_(3.6956F, -39.7448F, -2.7024F, 1.2654F, -0.5236F, -1.6581F));
/* 404 */     PartDefinition BodyMain_r12 = BodyMain.m_171599_("BodyMain_r12", CubeListBuilder.m_171558_().m_171514_(94, 33).m_171480_().m_171488_(-2.3F, -2.0F, -1.1F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 405 */         PartPose.m_171423_(5.9488F, -25.6476F, -6.2161F, 0.6109F, -0.0436F, -1.7017F));
/* 406 */     PartDefinition BodyMain_r13 = BodyMain.m_171599_("BodyMain_r13", CubeListBuilder.m_171558_().m_171514_(82, 54).m_171480_().m_171488_(-6.0996F, -2.8414F, -0.9765F, 7.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 407 */         PartPose.m_171423_(4.1263F, -33.7379F, -5.0629F, 0.6109F, -0.1309F, -1.9635F));
/* 408 */     PartDefinition BodyMain_r14 = BodyMain.m_171599_("BodyMain_r14", CubeListBuilder.m_171558_().m_171514_(102, 101).m_171480_().m_171488_(-2.7511F, -0.8614F, -0.8993F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 409 */         PartPose.m_171423_(3.6542F, -40.5516F, -2.1316F, 1.5708F, 0.0873F, -1.7453F));
/* 410 */     PartDefinition BodyMain_r15 = BodyMain.m_171599_("BodyMain_r15", CubeListBuilder.m_171558_().m_171514_(90, 98).m_171480_().m_171488_(-2.6588F, -2.5845F, -1.2445F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 411 */         PartPose.m_171423_(4.3847F, -36.043F, -2.6333F, 1.2217F, -0.1309F, -1.789F));
/* 412 */     PartDefinition BodyMain_r16 = BodyMain.m_171599_("BodyMain_r16", CubeListBuilder.m_171558_().m_171514_(99, 10).m_171480_().m_171488_(-2.3412F, -0.4138F, -1.2367F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 413 */         PartPose.m_171423_(4.3847F, -36.043F, -2.6333F, 1.6581F, -0.1309F, -1.789F));
/* 414 */     PartDefinition BodyMain_r17 = BodyMain.m_171599_("BodyMain_r17", CubeListBuilder.m_171558_().m_171514_(94, 71).m_171480_().m_171488_(-5.2006F, -1.4743F, -0.8897F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 415 */         PartPose.m_171423_(5.2946F, -33.9639F, -1.4732F, 1.6581F, -0.1309F, -1.9635F));
/* 416 */     PartDefinition BodyMain_r18 = BodyMain.m_171599_("BodyMain_r18", CubeListBuilder.m_171558_().m_171514_(38, 98).m_171480_().m_171488_(-2.5F, -1.5F, -0.8F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 417 */         PartPose.m_171423_(3.9598F, -36.0763F, 0.3557F, 2.3998F, 0.0F, -1.8326F));
/* 418 */     PartDefinition BodyMain_r19 = BodyMain.m_171599_("BodyMain_r19", CubeListBuilder.m_171558_().m_171514_(0, 82).m_171480_().m_171488_(-3.0F, -1.5F, -1.0F, 6.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 419 */         PartPose.m_171423_(5.2329F, -31.8999F, -0.2837F, 2.2689F, 0.1745F, -1.9635F));
/* 420 */     PartDefinition BodyMain_r20 = BodyMain.m_171599_("BodyMain_r20", CubeListBuilder.m_171558_().m_171514_(60, 99).m_171480_().m_171488_(-2.0F, -1.5F, -1.4F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 421 */         PartPose.m_171423_(2.6406F, -43.2137F, -1.93F, 1.5708F, 0.0873F, -1.8762F));
/* 422 */     PartDefinition BodyMain_r21 = BodyMain.m_171599_("BodyMain_r21", CubeListBuilder.m_171558_().m_171514_(14, 75).m_171480_().m_171488_(-3.0961F, 0.6872F, 0.1223F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 423 */         PartPose.m_171423_(4.24F, -23.9274F, 5.2423F, 0.7854F, 0.1309F, -1.309F));
/* 424 */     PartDefinition BodyMain_r22 = BodyMain.m_171599_("BodyMain_r22", CubeListBuilder.m_171558_().m_171514_(42, 6).m_171480_().m_171488_(-0.5F, -1.5F, -2.9F, 1.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 425 */         PartPose.m_171423_(3.0F, -34.6506F, 1.6787F, -1.309F, -0.5672F, -0.2182F));
/* 426 */     PartDefinition BodyMain_r23 = BodyMain.m_171599_("BodyMain_r23", CubeListBuilder.m_171558_().m_171514_(49, 62).m_171480_().m_171488_(0.8076F, -0.0725F, -4.8592F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 427 */         PartPose.m_171423_(1.0702F, -41.5591F, 0.2334F, -1.1781F, -0.7418F, -0.3927F));
/* 428 */     PartDefinition BodyMain_r24 = BodyMain.m_171599_("BodyMain_r24", CubeListBuilder.m_171558_().m_171514_(54, 76).m_171480_().m_171488_(-2.0F, -1.0F, -0.7F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 429 */         PartPose.m_171423_(3.5624F, -39.9371F, 0.042F, 2.3126F, -0.0436F, -1.789F));
/* 430 */     PartDefinition BodyMain_r25 = BodyMain.m_171599_("BodyMain_r25", CubeListBuilder.m_171558_().m_171514_(82, 88).m_171480_().m_171488_(-2.5F, -3.0F, -0.7F, 5.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 431 */         PartPose.m_171423_(6.3386F, -26.7112F, 1.803F, 2.0944F, 0.1745F, -1.9635F));
/* 432 */     PartDefinition BodyMain_r26 = BodyMain.m_171599_("BodyMain_r26", CubeListBuilder.m_171558_().m_171514_(77, 79).m_171480_().m_171488_(-1.5F, -1.8F, -3.0F, 2.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 433 */         PartPose.m_171423_(4.7136F, -25.2467F, 5.2521F, -0.2618F, -0.0698F, 0.6109F));
/* 434 */     PartDefinition BodyMain_r27 = BodyMain.m_171599_("BodyMain_r27", CubeListBuilder.m_171558_().m_171514_(28, 70).m_171480_().m_171488_(-1.5F, -1.7F, -3.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 435 */         PartPose.m_171423_(2.8665F, -26.8102F, 4.8787F, -0.3927F, 0.0F, 0.3491F));
/* 436 */     PartDefinition BodyMain_r28 = BodyMain.m_171599_("BodyMain_r28", CubeListBuilder.m_171558_().m_171514_(78, 0).m_171480_().m_171488_(-3.3F, -1.5F, -2.1F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 437 */         PartPose.m_171423_(5.2198F, -23.5277F, 6.1221F, 0.3491F, 0.0F, -1.3963F));
/* 438 */     PartDefinition BodyMain_r29 = BodyMain.m_171599_("BodyMain_r29", CubeListBuilder.m_171558_().m_171514_(78, 0).m_171488_(-2.7F, -1.5F, -2.1F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 439 */         PartPose.m_171423_(-5.2198F, -23.5277F, 6.1221F, 0.3491F, 0.0F, 1.3963F));
/* 440 */     PartDefinition BodyMain_r30 = BodyMain.m_171599_("BodyMain_r30", CubeListBuilder.m_171558_().m_171514_(28, 70).m_171488_(-1.5F, -1.7F, -3.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), 
/* 441 */         PartPose.m_171423_(-2.8665F, -26.8102F, 4.8787F, -0.3927F, 0.0F, -0.3491F));
/* 442 */     PartDefinition BodyMain_r31 = BodyMain.m_171599_("BodyMain_r31", CubeListBuilder.m_171558_().m_171514_(77, 79).m_171488_(-0.5F, -1.8F, -3.0F, 2.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 443 */         PartPose.m_171423_(-4.7136F, -25.2467F, 5.2521F, -0.2618F, 0.0698F, -0.6109F));
/* 444 */     PartDefinition BodyMain_r32 = BodyMain.m_171599_("BodyMain_r32", CubeListBuilder.m_171558_().m_171514_(82, 88).m_171488_(-2.5F, -3.0F, -0.7F, 5.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 445 */         PartPose.m_171423_(-6.3386F, -26.7112F, 1.803F, 2.0944F, -0.1745F, 1.9635F));
/* 446 */     PartDefinition BodyMain_r33 = BodyMain.m_171599_("BodyMain_r33", CubeListBuilder.m_171558_().m_171514_(54, 76).m_171488_(-2.0F, -1.0F, -0.7F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 447 */         PartPose.m_171423_(-3.5624F, -39.9371F, 0.042F, 2.3126F, 0.0436F, 1.789F));
/* 448 */     PartDefinition BodyMain_r34 = BodyMain.m_171599_("BodyMain_r34", CubeListBuilder.m_171558_().m_171514_(49, 62).m_171488_(-1.8076F, -0.0725F, -4.8592F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 449 */         PartPose.m_171423_(-1.0702F, -41.5591F, 0.2334F, -1.1781F, 0.7418F, 0.3927F));
/* 450 */     PartDefinition BodyMain_r35 = BodyMain.m_171599_("BodyMain_r35", CubeListBuilder.m_171558_().m_171514_(42, 6).m_171488_(-0.5F, -1.5F, -2.9F, 1.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), 
/* 451 */         PartPose.m_171423_(-3.0F, -34.6506F, 1.6787F, -1.309F, 0.5672F, 0.2182F));
/* 452 */     PartDefinition BodyMain_r36 = BodyMain.m_171599_("BodyMain_r36", CubeListBuilder.m_171558_().m_171514_(14, 75).m_171488_(0.0961F, 0.6872F, 0.1223F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 453 */         PartPose.m_171423_(-4.24F, -23.9274F, 5.2423F, 0.7854F, -0.1309F, 1.309F));
/* 454 */     PartDefinition BodyMain_r37 = BodyMain.m_171599_("BodyMain_r37", CubeListBuilder.m_171558_().m_171514_(60, 99).m_171488_(-3.0F, -1.5F, -1.4F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 455 */         PartPose.m_171423_(-2.6406F, -43.2137F, -1.93F, 1.5708F, -0.0873F, 1.8762F));
/* 456 */     PartDefinition BodyMain_r38 = BodyMain.m_171599_("BodyMain_r38", CubeListBuilder.m_171558_().m_171514_(0, 82).m_171488_(-3.0F, -1.5F, -1.0F, 6.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 457 */         PartPose.m_171423_(-5.2329F, -31.8999F, -0.2837F, 2.2689F, -0.1745F, 1.9635F));
/* 458 */     PartDefinition BodyMain_r39 = BodyMain.m_171599_("BodyMain_r39", CubeListBuilder.m_171558_().m_171514_(38, 98).m_171488_(-2.5F, -1.5F, -0.8F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 459 */         PartPose.m_171423_(-3.9598F, -36.0763F, 0.3557F, 2.3998F, 0.0F, 1.8326F));
/* 460 */     PartDefinition BodyMain_r40 = BodyMain.m_171599_("BodyMain_r40", CubeListBuilder.m_171558_().m_171514_(94, 71).m_171488_(-0.7994F, -1.4743F, -0.8897F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 461 */         PartPose.m_171423_(-5.2946F, -33.9639F, -1.4732F, 1.6581F, 0.1309F, 1.9635F));
/* 462 */     PartDefinition BodyMain_r41 = BodyMain.m_171599_("BodyMain_r41", CubeListBuilder.m_171558_().m_171514_(99, 10).m_171488_(-2.6588F, -0.4138F, -1.2367F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 463 */         PartPose.m_171423_(-4.3847F, -36.043F, -2.6333F, 1.6581F, 0.1309F, 1.789F));
/* 464 */     PartDefinition BodyMain_r42 = BodyMain.m_171599_("BodyMain_r42", CubeListBuilder.m_171558_().m_171514_(90, 98).m_171488_(-2.3412F, -2.5845F, -1.2445F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 465 */         PartPose.m_171423_(-4.3847F, -36.043F, -2.6333F, 1.2217F, 0.1309F, 1.789F));
/* 466 */     PartDefinition BodyMain_r43 = BodyMain.m_171599_("BodyMain_r43", CubeListBuilder.m_171558_().m_171514_(102, 101).m_171488_(-1.2489F, -0.8614F, -0.8993F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 467 */         PartPose.m_171423_(-3.6542F, -40.5516F, -2.1316F, 1.5708F, -0.0873F, 1.7453F));
/* 468 */     PartDefinition BodyMain_r44 = BodyMain.m_171599_("BodyMain_r44", CubeListBuilder.m_171558_().m_171514_(82, 54).m_171488_(-0.9004F, -2.8414F, -0.9765F, 7.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 469 */         PartPose.m_171423_(-4.1263F, -33.7379F, -5.0629F, 0.6109F, 0.1309F, 1.9635F));
/* 470 */     PartDefinition BodyMain_r45 = BodyMain.m_171599_("BodyMain_r45", CubeListBuilder.m_171558_().m_171514_(94, 33).m_171488_(-2.7F, -2.0F, -1.1F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 471 */         PartPose.m_171423_(-5.9488F, -25.6476F, -6.2161F, 0.6109F, 0.0436F, 1.7017F));
/* 472 */     PartDefinition BodyMain_r46 = BodyMain.m_171599_("BodyMain_r46", CubeListBuilder.m_171558_().m_171514_(30, 45).m_171488_(-2.0F, -1.8F, -0.8F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 473 */         PartPose.m_171423_(-3.6956F, -39.7448F, -2.7024F, 1.2654F, 0.5236F, 1.6581F));
/* 474 */     PartDefinition BodyMain_r47 = BodyMain.m_171599_("BodyMain_r47", CubeListBuilder.m_171558_().m_171514_(0, 57).m_171488_(-0.7813F, -0.1036F, -1.4348F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 475 */         PartPose.m_171423_(-4.1263F, -33.7379F, -5.0629F, 1.2217F, 0.1309F, 1.9635F));
/* 476 */     PartDefinition BodyMain_r48 = BodyMain.m_171599_("BodyMain_r48", CubeListBuilder.m_171558_().m_171514_(98, 26).m_171488_(-2.5F, -1.8F, -1.0F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 477 */         PartPose.m_171423_(-2.7779F, -41.2339F, -3.7916F, 0.7418F, 0.3927F, 1.6144F));
/* 478 */     PartDefinition BodyMain_r49 = BodyMain.m_171599_("BodyMain_r49", CubeListBuilder.m_171558_().m_171514_(26, 63).m_171488_(-3.0F, -1.5F, -1.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 479 */         PartPose.m_171423_(-2.8524F, -36.3336F, -5.3891F, 0.4363F, 0.1309F, 1.7017F));
/* 480 */     PartDefinition BodyMain_r50 = BodyMain.m_171599_("BodyMain_r50", CubeListBuilder.m_171558_().m_171514_(36, 45).m_171488_(-2.9359F, 0.2282F, -8.5651F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 481 */         PartPose.m_171423_(-5.153F, -27.7379F, 3.0624F, 0.0F, -0.1309F, 1.7453F));
/* 482 */     PartDefinition BodyMain_r51 = BodyMain.m_171599_("BodyMain_r51", CubeListBuilder.m_171558_().m_171514_(12, 45).m_171488_(-2.9039F, 2.0872F, -10.768F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 483 */         PartPose.m_171423_(-3.84F, -23.9274F, 5.2423F, 0.0F, -0.1309F, 1.309F));
/* 484 */     PartDefinition BodyMain_r52 = BodyMain.m_171599_("BodyMain_r52", CubeListBuilder.m_171558_().m_171514_(67, 23).m_171488_(-3.0F, -1.4F, -4.0F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 485 */         PartPose.m_171423_(-5.8715F, -23.1322F, 3.6483F, 0.3054F, -0.1309F, 1.309F));
/* 486 */     PartDefinition BodyMain_r53 = BodyMain.m_171599_("BodyMain_r53", CubeListBuilder.m_171558_().m_171514_(62, 66).m_171488_(-0.8F, -1.5F, -3.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), 
/* 487 */         PartPose.m_171423_(-4.0884F, -25.9164F, 8.7813F, 0.6545F, -0.3491F, 1.309F));
/* 488 */     PartDefinition BodyMain_r54 = BodyMain.m_171599_("BodyMain_r54", CubeListBuilder.m_171558_().m_171514_(28, 36).m_171488_(-3.0F, 2.9274F, -11.7423F, 7.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), 
/* 489 */         PartPose.m_171423_(-2.5F, -20.9274F, 5.2423F, 0.0F, 0.0F, 0.6545F));
/* 490 */     PartDefinition BodyMain_r55 = BodyMain.m_171599_("BodyMain_r55", CubeListBuilder.m_171558_().m_171514_(22, 16).m_171488_(-3.0F, 0.8071F, -6.42F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 491 */         PartPose.m_171423_(-2.5F, -20.9274F, 5.2423F, 0.3927F, 0.0F, 0.6545F));
/* 492 */     PartDefinition BodyMain_r56 = BodyMain.m_171599_("BodyMain_r56", CubeListBuilder.m_171558_().m_171514_(64, 14).m_171488_(-3.0F, 1.4752F, 0.2707F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 493 */         PartPose.m_171423_(-2.5F, -20.9274F, 5.2423F, 0.7854F, 0.0F, 0.6545F));
/* 494 */     PartDefinition BodyMain_r57 = BodyMain.m_171599_("BodyMain_r57", CubeListBuilder.m_171558_().m_171514_(49, 28).m_171488_(-3.0F, -1.5F, 10.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 495 */         PartPose.m_171423_(0.0F, -13.2393F, 6.921F, 1.1781F, 0.0F, 0.0F));
/* 496 */     PartDefinition BodyMain_r58 = BodyMain.m_171599_("BodyMain_r58", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.0F, 10.5F, -2.0F, 6.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 497 */         PartPose.m_171423_(0.0F, -37.7191F, 13.3228F, -1.3963F, 0.0F, 0.0F));
/* 498 */     PartDefinition BodyMain_r59 = BodyMain.m_171599_("BodyMain_r59", CubeListBuilder.m_171558_().m_171514_(102, 46).m_171488_(-3.0F, -1.5F, -0.5F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 499 */         PartPose.m_171423_(0.0F, -46.3194F, -1.3787F, -1.8762F, 0.0F, 0.0F));
/* 500 */     PartDefinition BodyMain_r60 = BodyMain.m_171599_("BodyMain_r60", CubeListBuilder.m_171558_().m_171514_(0, 12).m_171488_(-4.5702F, -1.1749F, -4.5154F, 6.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 501 */         PartPose.m_171423_(1.5702F, -41.5591F, 0.2334F, -1.309F, 0.0F, 0.0F));
/* 502 */     PartDefinition BodyMain_r61 = BodyMain.m_171599_("BodyMain_r61", CubeListBuilder.m_171558_().m_171514_(77, 71).m_171488_(-3.0F, -0.8F, -6.3F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 503 */         PartPose.m_171423_(0.0F, -26.8332F, 9.3125F, -0.3054F, 0.0F, 0.0F));
/* 504 */     PartDefinition BodyMain_r62 = BodyMain.m_171599_("BodyMain_r62", CubeListBuilder.m_171558_().m_171514_(54, 0).m_171488_(-3.0F, -8.5F, 5.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 505 */         PartPose.m_171423_(0.0F, -17.3046F, 4.6002F, 0.3927F, 0.0F, 0.0F));
/* 506 */     PartDefinition BodyMain_r63 = BodyMain.m_171599_("BodyMain_r63", CubeListBuilder.m_171558_().m_171514_(34, 62).m_171488_(-3.0F, -0.5F, 5.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 507 */         PartPose.m_171423_(0.0F, -15.1866F, 3.2948F, 0.7854F, 0.0F, 0.0F));
/* 508 */     PartDefinition BodyMain_r64 = BodyMain.m_171599_("BodyMain_r64", CubeListBuilder.m_171558_().m_171514_(0, 34).m_171488_(-3.0F, -0.5F, -4.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 509 */         PartPose.m_171423_(0.0F, -17.5166F, 3.6215F, 0.3927F, 0.0F, 0.0F));
/* 510 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.8F, -14.7F, -2.0F));
/* 511 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(64, 14).m_171488_(-0.5167F, 0.5361F, 0.0541F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 512 */         PartPose.m_171423_(-5.1959F, 24.8676F, -1.617F, -0.2182F, -0.4363F, 0.0F));
/* 513 */     PartDefinition RightArm_r2 = RightArm.m_171599_("RightArm_r2", CubeListBuilder.m_171558_().m_171514_(41, 70).m_171488_(-0.5167F, 0.6296F, 0.7723F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 514 */         PartPose.m_171423_(-5.1959F, 24.8676F, -1.617F, -0.0436F, -0.4363F, 0.0F));
/* 515 */     PartDefinition RightArm_r3 = RightArm.m_171599_("RightArm_r3", CubeListBuilder.m_171558_().m_171514_(0, 71).m_171488_(-0.5167F, 0.4588F, -0.6714F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 516 */         PartPose.m_171423_(-5.1959F, 24.8676F, -1.617F, -0.3927F, -0.4363F, 0.0F));
/* 517 */     PartDefinition RightArm_r4 = RightArm.m_171599_("RightArm_r4", CubeListBuilder.m_171558_().m_171514_(73, 31).m_171488_(-0.5167F, -0.6783F, -1.7764F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 518 */         PartPose.m_171423_(-5.1959F, 24.8676F, -1.617F, -0.6109F, -0.4363F, 0.0F));
/* 519 */     PartDefinition RightArm_r5 = RightArm.m_171599_("RightArm_r5", 
/* 520 */         CubeListBuilder.m_171558_().m_171514_(47, 106).m_171488_(-0.6167F, -1.5266F, -1.1894F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(52, 97).m_171488_(-0.8167F, -10.5266F, -0.6894F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 521 */         PartPose.m_171423_(-5.1959F, 24.8676F, -1.617F, -0.0873F, -0.4363F, 0.0F));
/* 522 */     PartDefinition RightArm_r6 = RightArm.m_171599_("RightArm_r6", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(-1.6F, -2.5F, -2.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 523 */         PartPose.m_171423_(-4.6954F, 10.9111F, 2.2763F, -0.3927F, 0.0F, 0.0873F));
/* 524 */     PartDefinition RightArm_r7 = RightArm.m_171599_("RightArm_r7", CubeListBuilder.m_171558_().m_171514_(24, 106).m_171488_(-0.524F, -6.0077F, -0.8207F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 525 */         PartPose.m_171423_(-2.0291F, 3.4365F, 0.7207F, 0.3054F, 0.0F, 0.3491F));
/* 526 */     PartDefinition RightArm_r8 = RightArm.m_171599_("RightArm_r8", CubeListBuilder.m_171558_().m_171514_(72, 102).m_171488_(-0.8061F, -0.4573F, -0.9055F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 527 */         PartPose.m_171423_(-2.0291F, 3.4365F, 0.7207F, 0.2182F, 0.0436F, 0.5672F));
/* 528 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.8F, -14.7F, -2.0F));
/* 529 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", CubeListBuilder.m_171558_().m_171514_(60, 48).m_171488_(-0.4833F, 0.5361F, 0.0541F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 530 */         PartPose.m_171423_(5.1959F, 24.8676F, -1.617F, -0.2182F, 0.4363F, 0.0F));
/* 531 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", CubeListBuilder.m_171558_().m_171514_(0, 62).m_171488_(-0.4833F, 0.6296F, 0.7723F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 532 */         PartPose.m_171423_(5.1959F, 24.8676F, -1.617F, -0.0436F, 0.4363F, 0.0F));
/* 533 */     PartDefinition LeftArm_r3 = LeftArm.m_171599_("LeftArm_r3", CubeListBuilder.m_171558_().m_171514_(52, 62).m_171488_(-0.4833F, 0.4588F, -0.6714F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 534 */         PartPose.m_171423_(5.1959F, 24.8676F, -1.617F, -0.3927F, 0.4363F, 0.0F));
/* 535 */     PartDefinition LeftArm_r4 = LeftArm.m_171599_("LeftArm_r4", CubeListBuilder.m_171558_().m_171514_(18, 63).m_171488_(-0.4833F, -0.6783F, -1.7764F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 536 */         PartPose.m_171423_(5.1959F, 24.8676F, -1.617F, -0.6109F, 0.4363F, 0.0F));
/* 537 */     PartDefinition LeftArm_r5 = LeftArm.m_171599_("LeftArm_r5", 
/* 538 */         CubeListBuilder.m_171558_().m_171514_(32, 106).m_171488_(-0.3833F, -1.5266F, -1.1894F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(82, 96).m_171488_(-1.1833F, -10.5266F, -0.6894F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 539 */         PartPose.m_171423_(5.1959F, 24.8676F, -1.617F, -0.0873F, 0.4363F, 0.0F));
/* 540 */     PartDefinition LeftArm_r6 = LeftArm.m_171599_("LeftArm_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.4F, -2.5F, -2.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 541 */         PartPose.m_171423_(4.6954F, 10.9111F, 2.2763F, -0.3927F, 0.0F, -0.0873F));
/* 542 */     PartDefinition LeftArm_r7 = LeftArm.m_171599_("LeftArm_r7", CubeListBuilder.m_171558_().m_171514_(0, 34).m_171488_(-1.476F, -6.0077F, -0.8207F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 543 */         PartPose.m_171423_(2.0291F, 3.4365F, 0.7207F, 0.3054F, 0.0F, -0.3491F));
/* 544 */     PartDefinition LeftArm_r8 = LeftArm.m_171599_("LeftArm_r8", CubeListBuilder.m_171558_().m_171514_(0, 12).m_171488_(-1.1939F, -0.4573F, -0.9055F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 545 */         PartPose.m_171423_(2.0291F, 3.4365F, 0.7207F, 0.2182F, -0.0436F, -0.5672F));
/* 546 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_().m_171514_(93, 47).m_171488_(-1.0F, 18.0025F, -2.3453F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(-6.9F, 4.9975F, -0.5547F));
/* 547 */     PartDefinition RightLeg_r1 = RightLeg.m_171599_("RightLeg_r1", CubeListBuilder.m_171558_().m_171514_(91, 64).m_171488_(-3.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), 
/* 548 */         PartPose.m_171423_(0.1F, 18.0025F, -0.3453F, 0.0F, 0.3054F, 0.0F));
/* 549 */     PartDefinition RightLeg_r2 = RightLeg.m_171599_("RightLeg_r2", CubeListBuilder.m_171558_().m_171514_(91, 91).m_171488_(1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), 
/* 550 */         PartPose.m_171423_(0.0F, 18.0025F, -0.3453F, 0.0F, -0.3054F, 0.0F));
/* 551 */     PartDefinition RightLeg_r3 = RightLeg.m_171599_("RightLeg_r3", CubeListBuilder.m_171558_().m_171514_(10, 107).m_171488_(-4.0F, 7.5F, 1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 552 */         PartPose.m_171423_(3.0F, 5.3025F, -2.3453F, 0.1745F, 0.0F, 0.0F));
/* 553 */     PartDefinition RightLeg_r4 = RightLeg.m_171599_("RightLeg_r4", CubeListBuilder.m_171558_().m_171514_(58, 84).m_171488_(-4.0F, -9.5F, 7.0F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 554 */         PartPose.m_171423_(3.0F, 5.3025F, -2.3453F, -0.7854F, 0.0F, 0.0F));
/* 555 */     PartDefinition RightLeg_r5 = RightLeg.m_171599_("RightLeg_r5", CubeListBuilder.m_171558_().m_171514_(74, 88).m_171488_(-4.0F, -1.5F, 5.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.4F)), 
/* 556 */         PartPose.m_171423_(3.0F, 5.3025F, -2.3453F, 1.0472F, 0.0F, 0.0F));
/* 557 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_().m_171514_(38, 91).m_171488_(-1.0F, 18.0025F, -2.3453F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(6.9F, 4.9975F, -0.5547F));
/* 558 */     PartDefinition LeftLeg_r1 = LeftLeg.m_171599_("LeftLeg_r1", CubeListBuilder.m_171558_().m_171514_(89, 26).m_171488_(1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), 
/* 559 */         PartPose.m_171423_(-0.1F, 18.0025F, -0.3453F, 0.0F, -0.3054F, 0.0F));
/* 560 */     PartDefinition LeftLeg_r2 = LeftLeg.m_171599_("LeftLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 90).m_171488_(-3.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), 
/* 561 */         PartPose.m_171423_(0.0F, 18.0025F, -0.3453F, 0.0F, 0.3054F, 0.0F));
/* 562 */     PartDefinition LeftLeg_r3 = LeftLeg.m_171599_("LeftLeg_r3", CubeListBuilder.m_171558_().m_171514_(100, 106).m_171488_(2.0F, 7.5F, 1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 563 */         PartPose.m_171423_(-3.0F, 5.3025F, -2.3453F, 0.1745F, 0.0F, 0.0F));
/* 564 */     PartDefinition LeftLeg_r4 = LeftLeg.m_171599_("LeftLeg_r4", CubeListBuilder.m_171558_().m_171514_(16, 84).m_171488_(2.0F, -9.5F, 7.0F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 565 */         PartPose.m_171423_(-3.0F, 5.3025F, -2.3453F, -0.7854F, 0.0F, 0.0F));
/* 566 */     PartDefinition LeftLeg_r5 = LeftLeg.m_171599_("LeftLeg_r5", CubeListBuilder.m_171558_().m_171514_(66, 84).m_171488_(2.0F, -1.5F, 5.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.4F)), 
/* 567 */         PartPose.m_171423_(-3.0F, 5.3025F, -2.3453F, 1.0472F, 0.0F, 0.0F));
/* 568 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 573 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 574 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 575 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 576 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 577 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 578 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 582 */     this.RightArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 583 */     this.LeftLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 584 */     this.Head.f_104204_ = netHeadYaw / 57.295776F;
/* 585 */     this.Head.f_104203_ = headPitch / 57.295776F;
/* 586 */     this.LeftArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 587 */     this.RightLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */