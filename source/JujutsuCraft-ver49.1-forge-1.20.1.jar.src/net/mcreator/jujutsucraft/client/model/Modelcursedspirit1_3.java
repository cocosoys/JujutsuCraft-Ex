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
/*     */ public class Modelcursedspirit1_3<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_1_3"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   public final ModelPart Body2;
/*     */   public final ModelPart Body3;
/*     */   public final ModelPart Body4;
/*     */   public final ModelPart Body5;
/*     */   public final ModelPart Body6;
/*     */   
/*     */   public Modelcursedspirit1_3(ModelPart root) {
/*  38 */     this.Head = root.m_171324_("Head");
/*  39 */     this.RightArm = root.m_171324_("RightArm");
/*  40 */     this.LeftArm = root.m_171324_("LeftArm");
/*  41 */     this.RightLeg = root.m_171324_("RightLeg");
/*  42 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*  43 */     this.Body2 = root.m_171324_("Body2");
/*  44 */     this.Body3 = root.m_171324_("Body3");
/*  45 */     this.Body4 = root.m_171324_("Body4");
/*  46 */     this.Body5 = root.m_171324_("Body5");
/*  47 */     this.Body6 = root.m_171324_("Body6");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  51 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  52 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  53 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 2.2907F, -6.4062F));
/*  54 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(188, 31).m_171488_(-7.0F, -3.5F, -5.5F, 14.0F, 8.0F, 15.0F, new CubeDeformation(0.1F)), 
/*  55 */         PartPose.m_171423_(0.0F, -7.5287F, -23.3194F, 0.0F, 0.0F, 3.1416F));
/*  56 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(0, 147).m_171488_(-5.6F, -6.0F, -6.9F, 10.0F, 11.0F, 4.0F, new CubeDeformation(-1.9F)), 
/*  57 */         PartPose.m_171423_(-9.4958F, -5.264F, -15.8097F, 0.0F, 0.7854F, 0.0F));
/*  58 */     PartDefinition Head_r3 = Head.m_171599_("Head_r3", CubeListBuilder.m_171558_().m_171514_(0, 108).m_171488_(-12.1087F, -9.5F, -16.2981F, 19.0F, 19.0F, 19.0F, new CubeDeformation(-6.0F)), 
/*  59 */         PartPose.m_171423_(0.0F, -5.564F, -22.2768F, 0.0F, 1.1781F, 0.0F));
/*  60 */     PartDefinition Head_r4 = Head.m_171599_("Head_r4", CubeListBuilder.m_171558_().m_171514_(0, 147).m_171480_().m_171488_(-4.4F, -6.0F, -6.9F, 10.0F, 11.0F, 4.0F, new CubeDeformation(-1.9F)).m_171555_(false), 
/*  61 */         PartPose.m_171423_(9.4958F, -5.264F, -15.8097F, 0.0F, -0.7854F, 0.0F));
/*  62 */     PartDefinition Head_r5 = Head.m_171599_("Head_r5", CubeListBuilder.m_171558_().m_171514_(0, 108).m_171480_().m_171488_(-6.8913F, -9.5F, -16.2981F, 19.0F, 19.0F, 19.0F, new CubeDeformation(-6.0F)).m_171555_(false), 
/*  63 */         PartPose.m_171423_(0.0F, -5.564F, -22.2768F, 0.0F, -1.1781F, 0.0F));
/*  64 */     PartDefinition Head_r6 = Head.m_171599_("Head_r6", CubeListBuilder.m_171558_().m_171514_(220, 58).m_171488_(-4.0F, -11.0F, -34.7884F, 9.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  65 */         PartPose.m_171423_(0.5F, -7.064F, -13.3054F, 0.0F, 0.0F, 3.1416F));
/*  66 */     PartDefinition Head_r7 = Head.m_171599_("Head_r7", CubeListBuilder.m_171558_().m_171514_(189, 55).m_171488_(-5.0F, -8.0F, -32.7884F, 10.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  67 */         PartPose.m_171423_(0.0F, -7.564F, -13.3054F, 0.0F, 0.0F, 3.1416F));
/*  68 */     PartDefinition Head_r8 = Head.m_171599_("Head_r8", CubeListBuilder.m_171558_().m_171514_(102, 36).m_171488_(-8.0F, -7.0F, -34.7884F, 16.0F, 6.0F, 27.0F, new CubeDeformation(0.0F)), 
/*  69 */         PartPose.m_171423_(0.0F, -8.564F, -9.8054F, 0.0F, 0.0F, 3.1416F));
/*  70 */     PartDefinition Head_r9 = Head.m_171599_("Head_r9", CubeListBuilder.m_171558_().m_171514_(166, 197).m_171488_(-10.0F, -14.5F, -35.7884F, 19.0F, 4.0F, 26.0F, new CubeDeformation(0.0F)), 
/*  71 */         PartPose.m_171423_(-0.5F, -5.564F, -10.3054F, 0.0F, 0.0F, 3.1416F));
/*  72 */     PartDefinition Head_r10 = Head.m_171599_("Head_r10", 
/*  73 */         CubeListBuilder.m_171558_().m_171514_(83, 70).m_171488_(-10.0F, -15.0F, -35.7884F, 20.0F, 2.0F, 27.0F, new CubeDeformation(-0.1F)).m_171514_(0, 33).m_171488_(-11.0F, -14.0F, -36.7884F, 22.0F, 7.0F, 29.0F, new CubeDeformation(0.0F)), 
/*  74 */         PartPose.m_171423_(0.0F, -8.564F, -10.8054F, 0.0F, 0.0F, 3.1416F));
/*  75 */     PartDefinition Head_r11 = Head.m_171599_("Head_r11", CubeListBuilder.m_171558_().m_171514_(14, 77).m_171480_().m_171488_(-8.3F, -1.8F, -2.0F, 1.0F, 1.0F, 16.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  76 */         PartPose.m_171423_(-16.949F, 0.5948F, -35.1753F, 0.0F, -0.5236F, 0.3491F));
/*  77 */     PartDefinition Head_r12 = Head.m_171599_("Head_r12", CubeListBuilder.m_171558_().m_171514_(14, 77).m_171480_().m_171488_(-8.1F, -1.8F, -13.5F, 1.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  78 */         PartPose.m_171423_(-16.949F, 0.5948F, -35.1753F, 0.0F, -1.0472F, 0.3491F));
/*  79 */     PartDefinition Head_r13 = Head.m_171599_("Head_r13", CubeListBuilder.m_171558_().m_171514_(24, 87).m_171480_().m_171488_(-6.9F, -0.5F, -10.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  80 */         PartPose.m_171423_(-15.5993F, -0.2974F, -44.5071F, 0.0F, -2.0071F, 0.3491F));
/*  81 */     PartDefinition Head_r14 = Head.m_171599_("Head_r14", CubeListBuilder.m_171558_().m_171514_(14, 77).m_171488_(7.3F, -1.8F, -2.0F, 1.0F, 1.0F, 16.0F, new CubeDeformation(-0.1F)), 
/*  82 */         PartPose.m_171423_(16.949F, 0.5948F, -35.1753F, 0.0F, 0.5236F, -0.3491F));
/*  83 */     PartDefinition Head_r15 = Head.m_171599_("Head_r15", CubeListBuilder.m_171558_().m_171514_(24, 87).m_171488_(5.9F, -0.5F, -10.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F)), 
/*  84 */         PartPose.m_171423_(15.5993F, -0.2974F, -44.5071F, 0.0F, 2.0071F, -0.3491F));
/*  85 */     PartDefinition Head_r16 = Head.m_171599_("Head_r16", CubeListBuilder.m_171558_().m_171514_(14, 77).m_171488_(7.1F, -1.8F, -13.5F, 1.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), 
/*  86 */         PartPose.m_171423_(16.949F, 0.5948F, -35.1753F, 0.0F, 1.0472F, -0.3491F));
/*  87 */     PartDefinition Head_r17 = Head.m_171599_("Head_r17", CubeListBuilder.m_171558_().m_171514_(94, 0).m_171480_().m_171488_(-12.0F, -8.0F, -13.0F, 24.0F, 24.0F, 11.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(0.0F, -1.2907F, -4.0171F, -1.5708F, 0.0F, 0.0F));
/*  89 */     PartDefinition Head_r18 = Head.m_171599_("Head_r18", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -9.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/*  90 */         PartPose.m_171423_(-17.3891F, -1.7907F, -8.2493F, 0.3491F, -0.7854F, 0.0F));
/*  91 */     PartDefinition Head_r19 = Head.m_171599_("Head_r19", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/*  92 */         PartPose.m_171423_(-14.0602F, 0.8934F, -1.5783F, 0.3491F, -0.3927F, 0.0F));
/*  93 */     PartDefinition Head_r20 = Head.m_171599_("Head_r20", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  94 */         PartPose.m_171423_(14.0602F, 0.8934F, -1.5783F, 0.3491F, 0.3927F, 0.0F));
/*  95 */     PartDefinition Head_r21 = Head.m_171599_("Head_r21", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -9.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  96 */         PartPose.m_171423_(17.3891F, -1.7907F, -8.2493F, 0.3491F, 0.7854F, 0.0F));
/*  97 */     PartDefinition Head_r22 = Head.m_171599_("Head_r22", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(-6.5F, -8.0F, -9.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/*  98 */         PartPose.m_171423_(-13.5F, 3.2093F, -8.0171F, 0.0F, -0.7854F, 0.0F));
/*  99 */     PartDefinition Head_r23 = Head.m_171599_("Head_r23", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 100 */         PartPose.m_171423_(-6.2849F, -17.658F, 1.0801F, 0.0F, -0.7854F, 1.1781F));
/* 101 */     PartDefinition Head_r24 = Head.m_171599_("Head_r24", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 102 */         PartPose.m_171423_(6.2849F, -17.658F, 1.0801F, 0.0F, 0.7854F, -1.1781F));
/* 103 */     PartDefinition Head_r25 = Head.m_171599_("Head_r25", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 104 */         PartPose.m_171423_(-8.2849F, -13.658F, 7.0801F, -0.1745F, -0.7854F, 0.7854F));
/* 105 */     PartDefinition Head_r26 = Head.m_171599_("Head_r26", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 106 */         PartPose.m_171423_(8.2849F, -13.658F, 7.0801F, -0.1745F, 0.7854F, -0.7854F));
/* 107 */     PartDefinition Head_r27 = Head.m_171599_("Head_r27", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(6.5F, -8.0F, -9.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 108 */         PartPose.m_171423_(13.5F, 3.2093F, -8.0171F, 0.0F, 0.7854F, 0.0F));
/* 109 */     PartDefinition Head_r28 = Head.m_171599_("Head_r28", CubeListBuilder.m_171558_().m_171514_(0, 69).m_171480_().m_171488_(-13.0F, -8.0F, -17.0F, 26.0F, 24.0F, 15.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 110 */         PartPose.m_171423_(0.0F, 13.7093F, -4.0171F, -1.5708F, 0.0F, 0.0F));
/* 111 */     PartDefinition bone2 = Head.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 4.9654F, -15.8033F, 0.1309F, 0.0F, 0.0F));
/* 112 */     PartDefinition Head_r29 = bone2.m_171599_("Head_r29", 
/* 113 */         CubeListBuilder.m_171558_().m_171514_(165, 0).m_171488_(-6.0F, -5.1203F, -27.672F, 12.0F, 2.0F, 24.0F, new CubeDeformation(0.0F)).m_171514_(83, 70).m_171488_(-10.0F, -4.2203F, -31.672F, 20.0F, 2.0F, 27.0F, new CubeDeformation(-0.15F))
/* 114 */         .m_171514_(0, 0).m_171488_(-10.0F, -3.1203F, -31.672F, 20.0F, 6.0F, 27.0F, new CubeDeformation(-0.1F)).m_171514_(163, 226).m_171488_(-10.0F, -6.5196F, -30.7182F, 20.0F, 4.0F, 26.0F, new CubeDeformation(-0.2F)), 
/* 115 */         PartPose.m_171423_(0.0F, 3.0F, 1.0F, 0.1745F, 0.0F, 0.0F));
/* 116 */     PartDefinition left_horn = Head.m_171599_("left_horn", CubeListBuilder.m_171558_(), PartPose.m_171419_(20.8271F, -13.2937F, -7.798F));
/* 117 */     PartDefinition Head_r30 = left_horn.m_171599_("Head_r30", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.9115F, -2.4196F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.5F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.0452F, 0.9239F, 1.4296F));
/* 119 */     PartDefinition Head_r31 = left_horn.m_171599_("Head_r31", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(1.7471F, -6.3667F, -1.6084F, 4.0F, 8.0F, 4.0F, new CubeDeformation(-0.75F)).m_171555_(false), 
/* 120 */         PartPose.m_171423_(-1.4684F, -4.8764F, 9.72F, -1.2489F, 0.4604F, -0.2367F));
/* 121 */     PartDefinition Head_r32 = left_horn.m_171599_("Head_r32", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.1943F, -4.2712F, -1.6084F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.65F)).m_171555_(false), 
/* 122 */         PartPose.m_171423_(-1.4684F, -4.8764F, 9.72F, -0.2812F, 1.2714F, 0.8934F));
/* 123 */     PartDefinition Head_r33 = left_horn.m_171599_("Head_r33", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.4086F, -6.3045F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(-0.6F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.8516F, 0.4178F, 0.2569F));
/* 125 */     PartDefinition Head_r34 = left_horn.m_171599_("Head_r34", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-5.365F, 1.8265F, -2.201F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 126 */         PartPose.m_171423_(-3.193F, -1.2983F, 4.0905F, -1.2069F, 0.3614F, -0.1572F));
/* 127 */     PartDefinition Head_r35 = left_horn.m_171599_("Head_r35", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-6.6127F, -11.3185F, -1.2717F, 4.0F, 20.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false), 
/* 128 */         PartPose.m_171423_(-1.4684F, -4.8764F, 9.72F, -1.2432F, 0.248F, -0.2148F));
/* 129 */     PartDefinition right_horn = Head.m_171599_("right_horn", CubeListBuilder.m_171558_(), PartPose.m_171419_(-20.8271F, -13.2937F, -7.798F));
/* 130 */     PartDefinition Head_r36 = right_horn.m_171599_("Head_r36", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.0885F, -2.4196F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.5F)), 
/* 131 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.0452F, -0.9239F, -1.4296F));
/* 132 */     PartDefinition Head_r37 = right_horn.m_171599_("Head_r37", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.7471F, -6.3667F, -1.6084F, 4.0F, 8.0F, 4.0F, new CubeDeformation(-0.75F)), 
/* 133 */         PartPose.m_171423_(1.4684F, -4.8764F, 9.72F, -1.2489F, -0.4604F, 0.2367F));
/* 134 */     PartDefinition Head_r38 = right_horn.m_171599_("Head_r38", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.1943F, -4.2712F, -1.6084F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.65F)), 
/* 135 */         PartPose.m_171423_(1.4684F, -4.8764F, 9.72F, -0.2812F, -1.2714F, -0.8934F));
/* 136 */     PartDefinition Head_r39 = right_horn.m_171599_("Head_r39", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.5914F, -6.3045F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(-0.6F)), 
/* 137 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.8516F, -0.4178F, -0.2569F));
/* 138 */     PartDefinition Head_r40 = right_horn.m_171599_("Head_r40", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(1.365F, 1.8265F, -2.201F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 139 */         PartPose.m_171423_(3.193F, -1.2983F, 4.0905F, -1.2069F, -0.3614F, 0.1572F));
/* 140 */     PartDefinition Head_r41 = right_horn.m_171599_("Head_r41", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.6127F, -11.3185F, -1.2717F, 4.0F, 20.0F, 4.0F, new CubeDeformation(-0.25F)), 
/* 141 */         PartPose.m_171423_(1.4684F, -4.8764F, 9.72F, -1.2432F, -0.248F, 0.2148F));
/* 142 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-12.0928F, 0.9524F, 5.5226F));
/* 143 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-1.25F, -2.0F, -7.625F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 176).m_171480_()
/* 144 */         .m_171488_(-1.1F, -1.85F, -3.275F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(-25.4659F, 20.9688F, -11.6189F, 0.0F, 0.3927F, 0.0F));
/* 145 */     PartDefinition RightArm_r2 = RightArm.m_171599_("RightArm_r2", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-3.9306F, -1.775F, -10.518F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 176).m_171480_()
/* 146 */         .m_171488_(-3.7806F, -1.625F, -6.168F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(-17.7953F, 20.7438F, -11.5635F, 0.0F, 0.0873F, 0.0F));
/* 147 */     PartDefinition RightArm_r3 = RightArm.m_171599_("RightArm_r3", CubeListBuilder.m_171558_().m_171514_(0, 176).m_171480_().m_171488_(6.6807F, -1.625F, -5.8235F, 4.0F, 4.0F, 13.0F, new CubeDeformation(0.3F)).m_171555_(false).m_171514_(0, 194).m_171480_()
/* 148 */         .m_171488_(6.5307F, -1.775F, -10.1735F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171555_(false), PartPose.m_171423_(-17.7953F, 20.7438F, -11.5635F, 0.0F, -0.7854F, 0.0F));
/* 149 */     PartDefinition RightArm_r4 = RightArm.m_171599_("RightArm_r4", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(0.7807F, -1.775F, -10.4735F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 176).m_171480_()
/* 150 */         .m_171488_(0.9307F, -1.625F, -6.1235F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(-17.7953F, 20.7438F, -11.5635F, 0.0F, -0.1745F, 0.0F));
/* 151 */     PartDefinition RightArm_r5 = RightArm.m_171599_("RightArm_r5", CubeListBuilder.m_171558_().m_171514_(1, 175).m_171480_().m_171488_(-7.7511F, -3.325F, 0.4442F, 12.0F, 6.0F, 13.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 152 */         PartPose.m_171423_(-17.7953F, 20.7438F, -11.5635F, 0.0F, 0.1745F, 0.0F));
/* 153 */     PartDefinition RightArm_r6 = RightArm.m_171599_("RightArm_r6", CubeListBuilder.m_171558_().m_171514_(0, 175).m_171480_().m_171488_(-13.6F, -3.35F, -2.9F, 24.0F, 7.0F, 6.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 154 */         PartPose.m_171423_(-16.2171F, 7.2448F, 1.6665F, -0.4596F, -0.3452F, -1.3837F));
/* 155 */     PartDefinition RightArm_r7 = RightArm.m_171599_("RightArm_r7", CubeListBuilder.m_171558_().m_171514_(1, 176).m_171480_().m_171488_(-18.0F, -4.5F, -2.5F, 36.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 156 */         PartPose.m_171423_(-1.6494F, -0.7585F, -0.1955F, -1.937F, 0.3952F, 0.2284F));
/* 157 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(12.0928F, 0.9524F, 5.5226F));
/* 158 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", 
/* 159 */         CubeListBuilder.m_171558_().m_171514_(0, 194).m_171488_(-2.75F, -2.0F, -7.625F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171514_(0, 176).m_171488_(-2.9F, -1.85F, -3.275F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)), 
/* 160 */         PartPose.m_171423_(25.4659F, 20.9688F, -11.6189F, 0.0F, -0.3927F, 0.0F));
/* 161 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", 
/* 162 */         CubeListBuilder.m_171558_().m_171514_(0, 194).m_171488_(-0.0694F, -1.775F, -10.518F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171514_(0, 176).m_171488_(-0.2194F, -1.625F, -6.168F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)), 
/* 163 */         PartPose.m_171423_(17.7953F, 20.7438F, -11.5635F, 0.0F, -0.0873F, 0.0F));
/* 164 */     PartDefinition LeftArm_r3 = LeftArm.m_171599_("LeftArm_r3", 
/* 165 */         CubeListBuilder.m_171558_().m_171514_(0, 176).m_171488_(-10.6807F, -1.625F, -5.8235F, 4.0F, 4.0F, 13.0F, new CubeDeformation(0.3F)).m_171514_(0, 194).m_171488_(-10.5307F, -1.775F, -10.1735F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)), 
/* 166 */         PartPose.m_171423_(17.7953F, 20.7438F, -11.5635F, 0.0F, 0.7854F, 0.0F));
/* 167 */     PartDefinition LeftArm_r4 = LeftArm.m_171599_("LeftArm_r4", 
/* 168 */         CubeListBuilder.m_171558_().m_171514_(0, 194).m_171488_(-4.7807F, -1.775F, -10.4735F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171514_(0, 176).m_171488_(-4.9307F, -1.625F, -6.1235F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)), 
/* 169 */         PartPose.m_171423_(17.7953F, 20.7438F, -11.5635F, 0.0F, 0.1745F, 0.0F));
/* 170 */     PartDefinition LeftArm_r5 = LeftArm.m_171599_("LeftArm_r5", CubeListBuilder.m_171558_().m_171514_(1, 175).m_171488_(-4.2489F, -3.325F, 0.4442F, 12.0F, 6.0F, 13.0F, new CubeDeformation(-0.2F)), 
/* 171 */         PartPose.m_171423_(17.7953F, 20.7438F, -11.5635F, 0.0F, -0.1745F, 0.0F));
/* 172 */     PartDefinition LeftArm_r6 = LeftArm.m_171599_("LeftArm_r6", CubeListBuilder.m_171558_().m_171514_(0, 175).m_171488_(-10.4F, -3.35F, -2.9F, 24.0F, 7.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 173 */         PartPose.m_171423_(16.2171F, 7.2448F, 1.6665F, -0.4596F, 0.3452F, 1.3837F));
/* 174 */     PartDefinition LeftArm_r7 = LeftArm.m_171599_("LeftArm_r7", CubeListBuilder.m_171558_().m_171514_(1, 176).m_171488_(-18.0F, -4.5F, -2.5F, 36.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 175 */         PartPose.m_171423_(1.6494F, -0.7585F, -0.1955F, -1.937F, -0.3952F, -0.2284F));
/* 176 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_(), PartPose.m_171423_(-17.7473F, 4.9524F, 99.9161F, 0.0F, 0.2618F, 0.0F));
/* 177 */     PartDefinition RightLeg_r1 = RightLeg.m_171599_("RightLeg_r1", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-1.25F, -2.0F, -7.625F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 176).m_171480_()
/* 178 */         .m_171488_(-1.1F, -1.85F, -3.275F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(-25.4659F, 16.9688F, -6.6189F, 0.0F, 0.3927F, 0.0F));
/* 179 */     PartDefinition RightLeg_r2 = RightLeg.m_171599_("RightLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-3.9306F, -1.775F, -10.518F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 176).m_171480_()
/* 180 */         .m_171488_(-3.7806F, -1.625F, -6.168F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(-17.7953F, 16.7438F, -6.5635F, 0.0F, 0.0873F, 0.0F));
/* 181 */     PartDefinition RightLeg_r3 = RightLeg.m_171599_("RightLeg_r3", CubeListBuilder.m_171558_().m_171514_(0, 176).m_171480_().m_171488_(6.6807F, -1.625F, -5.8235F, 4.0F, 4.0F, 13.0F, new CubeDeformation(0.3F)).m_171555_(false).m_171514_(0, 194).m_171480_()
/* 182 */         .m_171488_(6.5307F, -1.775F, -10.1735F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171555_(false), PartPose.m_171423_(-17.7953F, 16.7438F, -6.5635F, 0.0F, -0.7854F, 0.0F));
/* 183 */     PartDefinition RightLeg_r4 = RightLeg.m_171599_("RightLeg_r4", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(0.7807F, -1.775F, -10.4735F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 176).m_171480_()
/* 184 */         .m_171488_(0.9307F, -1.625F, -6.1235F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(-17.7953F, 16.7438F, -6.5635F, 0.0F, -0.1745F, 0.0F));
/* 185 */     PartDefinition RightLeg_r5 = RightLeg.m_171599_("RightLeg_r5", CubeListBuilder.m_171558_().m_171514_(1, 175).m_171480_().m_171488_(-7.7511F, -3.325F, 0.4442F, 12.0F, 6.0F, 13.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 186 */         PartPose.m_171423_(-17.7953F, 16.7438F, -6.5635F, 0.0F, 0.1745F, 0.0F));
/* 187 */     PartDefinition RightLeg_r6 = RightLeg.m_171599_("RightLeg_r6", CubeListBuilder.m_171558_().m_171514_(0, 175).m_171480_().m_171488_(-13.6F, -3.35F, -2.9F, 24.0F, 7.0F, 6.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 188 */         PartPose.m_171423_(-16.2171F, 3.2448F, 6.6665F, -0.4596F, -0.3452F, -1.3837F));
/* 189 */     PartDefinition RightLeg_r7 = RightLeg.m_171599_("RightLeg_r7", CubeListBuilder.m_171558_().m_171514_(1, 176).m_171480_().m_171488_(-17.5F, -4.5F, -1.5F, 24.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 190 */         PartPose.m_171423_(-1.6494F, -2.7585F, 4.8045F, -1.8203F, 0.4751F, 0.3291F));
/* 191 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_(), PartPose.m_171423_(-0.1814F, 4.9524F, 95.2093F, 0.0F, 0.2618F, 0.0F));
/* 192 */     PartDefinition LeftLeg_r1 = LeftLeg.m_171599_("LeftLeg_r1", 
/* 193 */         CubeListBuilder.m_171558_().m_171514_(0, 194).m_171488_(-2.75F, -2.0F, -7.625F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171514_(0, 176).m_171488_(-2.9F, -1.85F, -3.275F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)), 
/* 194 */         PartPose.m_171423_(25.4659F, 16.9688F, -6.6189F, 0.0F, -0.3927F, 0.0F));
/* 195 */     PartDefinition LeftLeg_r2 = LeftLeg.m_171599_("LeftLeg_r2", 
/* 196 */         CubeListBuilder.m_171558_().m_171514_(0, 194).m_171488_(-0.0694F, -1.775F, -10.518F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171514_(0, 176).m_171488_(-0.2194F, -1.625F, -6.168F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)), 
/* 197 */         PartPose.m_171423_(17.7953F, 16.7438F, -6.5635F, 0.0F, -0.0873F, 0.0F));
/* 198 */     PartDefinition LeftLeg_r3 = LeftLeg.m_171599_("LeftLeg_r3", 
/* 199 */         CubeListBuilder.m_171558_().m_171514_(0, 176).m_171488_(-10.6807F, -1.625F, -5.8235F, 4.0F, 4.0F, 13.0F, new CubeDeformation(0.3F)).m_171514_(0, 194).m_171488_(-10.5307F, -1.775F, -10.1735F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)), 
/* 200 */         PartPose.m_171423_(17.7953F, 16.7438F, -6.5635F, 0.0F, 0.7854F, 0.0F));
/* 201 */     PartDefinition LeftLeg_r4 = LeftLeg.m_171599_("LeftLeg_r4", 
/* 202 */         CubeListBuilder.m_171558_().m_171514_(0, 194).m_171488_(-4.7807F, -1.775F, -10.4735F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171514_(0, 176).m_171488_(-4.9307F, -1.625F, -6.1235F, 4.0F, 4.0F, 13.0F, new CubeDeformation(-0.2F)), 
/* 203 */         PartPose.m_171423_(17.7953F, 16.7438F, -6.5635F, 0.0F, 0.1745F, 0.0F));
/* 204 */     PartDefinition LeftLeg_r5 = LeftLeg.m_171599_("LeftLeg_r5", CubeListBuilder.m_171558_().m_171514_(1, 175).m_171488_(-4.2489F, -3.325F, 0.4442F, 12.0F, 6.0F, 13.0F, new CubeDeformation(-0.2F)), 
/* 205 */         PartPose.m_171423_(17.7953F, 16.7438F, -6.5635F, 0.0F, -0.1745F, 0.0F));
/* 206 */     PartDefinition LeftLeg_r6 = LeftLeg.m_171599_("LeftLeg_r6", CubeListBuilder.m_171558_().m_171514_(0, 175).m_171488_(-10.4F, -3.35F, -2.9F, 24.0F, 7.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 207 */         PartPose.m_171423_(16.2171F, 3.2448F, 6.6665F, -0.4596F, 0.3452F, 1.3837F));
/* 208 */     PartDefinition LeftLeg_r7 = LeftLeg.m_171599_("LeftLeg_r7", CubeListBuilder.m_171558_().m_171514_(1, 176).m_171488_(-6.5F, -4.5F, -1.5F, 24.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 209 */         PartPose.m_171423_(1.6494F, -2.7585F, 4.8045F, -1.8203F, -0.4751F, -0.3291F));
/* 210 */     PartDefinition Body2 = partdefinition.m_171599_("Body2", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-12.375F, -8.5F, -11.25F, 26.0F, 26.0F, 36.0F, new CubeDeformation(-1.4F)).m_171555_(false), 
/* 211 */         PartPose.m_171419_(-0.625F, -2.25F, 5.2271F));
/* 212 */     PartDefinition Body2_r1 = Body2.m_171599_("Body2_r1", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 213 */         PartPose.m_171423_(1.625F, -10.1173F, -1.5532F, -1.7453F, -0.2618F, 3.1416F));
/* 214 */     PartDefinition Body2_r2 = Body2.m_171599_("Body2_r2", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 215 */         PartPose.m_171423_(-0.375F, -10.1173F, -1.5532F, -1.7453F, 0.2618F, -3.1416F));
/* 216 */     PartDefinition Body2_r3 = Body2.m_171599_("Body2_r3", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 217 */         PartPose.m_171423_(1.625F, -10.1173F, 13.4468F, -1.7453F, -0.2618F, 3.1416F));
/* 218 */     PartDefinition Body3_r1 = Body2.m_171599_("Body3_r1", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 219 */         PartPose.m_171423_(0.625F, -10.1173F, 7.4468F, -1.7453F, 0.0F, 3.1416F));
/* 220 */     PartDefinition Body2_r4 = Body2.m_171599_("Body2_r4", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 221 */         PartPose.m_171423_(-0.375F, -10.1173F, 13.4468F, -1.7453F, 0.2618F, -3.1416F));
/* 222 */     PartDefinition Body3 = partdefinition.m_171599_("Body3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-2.9409F, -12.3673F, 34.1551F));
/* 223 */     PartDefinition Body3_r2 = Body3.m_171599_("Body3_r2", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 224 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -1.7453F, 0.5236F, -3.1416F));
/* 225 */     PartDefinition Body3_r3 = Body3.m_171599_("Body3_r3", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-12.375F, -8.5F, -4.25F, 26.0F, 26.0F, 36.0F, new CubeDeformation(-1.8F)).m_171555_(false), 
/* 226 */         PartPose.m_171423_(2.0308F, 10.1173F, -6.1301F, 0.0F, -0.2618F, 0.0F));
/* 227 */     PartDefinition Body3_r4 = Body3.m_171599_("Body3_r4", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 228 */         PartPose.m_171423_(1.9319F, 0.0F, 0.5176F, -1.7453F, 0.0F, -3.1416F));
/* 229 */     PartDefinition Body3_r5 = Body3.m_171599_("Body3_r5", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 230 */         PartPose.m_171423_(-3.8823F, 0.0F, 14.4889F, -1.7453F, 0.5236F, -3.1416F));
/* 231 */     PartDefinition Body3_r6 = Body3.m_171599_("Body3_r6", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 232 */         PartPose.m_171423_(-1.9504F, 0.0F, 15.0065F, -1.7453F, 0.0F, -3.1416F));
/* 233 */     PartDefinition Body4_r1 = Body3.m_171599_("Body4_r1", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 234 */         PartPose.m_171423_(2.5188F, 0.0F, -5.5367F, -1.7453F, 0.2618F, 3.1416F));
/* 235 */     PartDefinition Body4_r2 = Body3.m_171599_("Body4_r2", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 236 */         PartPose.m_171423_(-1.3634F, 0.0F, 8.9522F, -1.7453F, 0.2618F, 3.1416F));
/* 237 */     PartDefinition Body4 = partdefinition.m_171599_("Body4", CubeListBuilder.m_171558_(), PartPose.m_171419_(-7.4553F, -2.25F, 50.1658F));
/* 238 */     PartDefinition Body4_r3 = Body4.m_171599_("Body4_r3", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-12.375F, -8.5F, 1.75F, 26.0F, 26.0F, 36.0F, new CubeDeformation(-2.2F)).m_171555_(false), 
/* 239 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -0.1745F, 0.0F));
/* 240 */     PartDefinition Body4_r4 = Body4.m_171599_("Body4_r4", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 241 */         PartPose.m_171423_(-0.9084F, -10.1173F, 14.5095F, -1.7453F, -0.0873F, 3.1416F));
/* 242 */     PartDefinition Body4_r5 = Body4.m_171599_("Body4_r5", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 243 */         PartPose.m_171423_(-2.878F, -10.1173F, 14.1622F, -1.7453F, 0.4363F, 3.1416F));
/* 244 */     PartDefinition Body4_r6 = Body4.m_171599_("Body4_r6", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 245 */         PartPose.m_171423_(-5.4827F, -10.1173F, 28.9343F, -1.7453F, 0.4363F, 3.1416F));
/* 246 */     PartDefinition Body4_r7 = Body4.m_171599_("Body4_r7", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 247 */         PartPose.m_171423_(-3.5131F, -10.1173F, 29.2816F, -1.7453F, -0.0873F, 3.1416F));
/* 248 */     PartDefinition Body5_r1 = Body4.m_171599_("Body5_r1", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 249 */         PartPose.m_171423_(-0.8513F, -10.1173F, 8.427F, -1.7453F, 0.1745F, 3.1416F));
/* 250 */     PartDefinition Body5_r2 = Body4.m_171599_("Body5_r2", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 251 */         PartPose.m_171423_(-3.456F, -10.1173F, 23.1991F, -1.7453F, 0.1745F, 3.1416F));
/* 252 */     PartDefinition Body5 = partdefinition.m_171599_("Body5", CubeListBuilder.m_171558_(), PartPose.m_171419_(-11.444F, -12.3673F, 92.1722F));
/* 253 */     PartDefinition Body5_r3 = Body5.m_171599_("Body5_r3", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 254 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -1.7453F, 0.0F, 3.1416F));
/* 255 */     PartDefinition Body6_r1 = Body5.m_171599_("Body6_r1", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 256 */         PartPose.m_171423_(3.2953F, 0.0F, 8.4345F, -1.7453F, -0.2618F, 3.1416F));
/* 257 */     PartDefinition Body6_r2 = Body5.m_171599_("Body6_r2", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 258 */         PartPose.m_171423_(-0.587F, 0.0F, -6.0544F, -1.7453F, -0.2618F, 3.1416F));
/* 259 */     PartDefinition Body5_r4 = Body5.m_171599_("Body5_r4", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 260 */         PartPose.m_171423_(1.9319F, 0.0F, -0.5176F, -1.7453F, -0.5236F, 3.1416F));
/* 261 */     PartDefinition Body5_r5 = Body5.m_171599_("Body5_r5", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 262 */         PartPose.m_171423_(3.8823F, 0.0F, 14.4889F, -1.7453F, 0.0F, 3.1416F));
/* 263 */     PartDefinition Body5_r6 = Body5.m_171599_("Body5_r6", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-12.375F, -8.5F, 8.75F, 26.0F, 26.0F, 36.0F, new CubeDeformation(-2.5F)).m_171555_(false), 
/* 264 */         PartPose.m_171423_(-4.9298F, 10.1173F, -19.8472F, 0.0F, 0.2618F, 0.0F));
/* 265 */     PartDefinition Body5_r7 = Body5.m_171599_("Body5_r7", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 266 */         PartPose.m_171423_(5.8141F, 0.0F, 13.9712F, -1.7453F, -0.5236F, 3.1416F));
/* 267 */     PartDefinition Body6 = partdefinition.m_171599_("Body6", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-13.0F, -12.1294F, -5.0661F, 26.0F, 26.0F, 36.0F, new CubeDeformation(-4.0F)).m_171555_(false), 
/* 268 */         PartPose.m_171423_(-4.9473F, 1.3794F, 112.5545F, 0.0F, 0.5236F, 0.0F));
/* 269 */     PartDefinition Body7_r1 = Body6.m_171599_("Body7_r1", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 270 */         PartPose.m_171423_(0.0F, -11.7467F, 15.6307F, 1.3963F, 3.1416F, 0.0F));
/* 271 */     PartDefinition Body7_r2 = Body6.m_171599_("Body7_r2", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 272 */         PartPose.m_171423_(0.0F, -13.7467F, 1.6307F, 1.3963F, 3.1416F, 0.0F));
/* 273 */     PartDefinition Body6_r3 = Body6.m_171599_("Body6_r3", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 274 */         PartPose.m_171423_(1.0F, -11.7467F, 21.6307F, 1.3963F, -2.8798F, 0.0F));
/* 275 */     PartDefinition Body6_r4 = Body6.m_171599_("Body6_r4", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 276 */         PartPose.m_171423_(-1.0F, -11.7467F, 21.6307F, 1.3963F, 2.8798F, 0.0F));
/* 277 */     PartDefinition Body6_r5 = Body6.m_171599_("Body6_r5", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 278 */         PartPose.m_171423_(1.0F, -13.7467F, 7.6307F, 1.3963F, -2.8798F, 0.0F));
/* 279 */     PartDefinition Body6_r6 = Body6.m_171599_("Body6_r6", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 280 */         PartPose.m_171423_(-1.0F, -13.7467F, 7.6307F, 1.3963F, 2.8798F, 0.0F));
/* 281 */     PartDefinition Body7 = Body6.m_171599_("Body7", CubeListBuilder.m_171558_().m_171514_(0, 194).m_171480_().m_171488_(-13.0F, -12.1294F, 13.9339F, 26.0F, 26.0F, 36.0F, new CubeDeformation(-8.5F)).m_171555_(false).m_171514_(0, 194).m_171480_()
/* 282 */         .m_171488_(-13.0F, -12.1294F, -6.0661F, 26.0F, 26.0F, 36.0F, new CubeDeformation(-6.5F)).m_171555_(false), PartPose.m_171423_(0.0F, 0.0F, 26.0F, 0.0F, -0.2618F, 0.0F));
/* 283 */     PartDefinition Body6_r7 = Body7.m_171599_("Body6_r7", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 284 */         PartPose.m_171423_(-1.0F, -9.7467F, 11.6307F, 1.3963F, 2.8798F, 0.0F));
/* 285 */     PartDefinition Body7_r3 = Body7.m_171599_("Body7_r3", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 286 */         PartPose.m_171423_(0.0F, -7.7467F, 22.6307F, 1.3963F, 3.1416F, 0.0F));
/* 287 */     PartDefinition Body7_r4 = Body7.m_171599_("Body7_r4", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 288 */         PartPose.m_171423_(0.0F, -9.7467F, 5.6307F, 1.3963F, 3.1416F, 0.0F));
/* 289 */     PartDefinition Body6_r8 = Body7.m_171599_("Body6_r8", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(0.0F, -8.0F, -7.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 290 */         PartPose.m_171423_(1.0F, -9.7467F, 11.6307F, 1.3963F, -2.8798F, 0.0F));
/* 291 */     PartDefinition Body7_r5 = Body7.m_171599_("Body7_r5", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(-0.9659F, -8.2241F, -7.3706F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 292 */         PartPose.m_171423_(0.0F, 5.2533F, 38.6307F, -1.0472F, -0.2618F, 0.0F));
/* 293 */     PartDefinition Body7_r6 = Body7.m_171599_("Body7_r6", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.9659F, -8.2241F, -7.3706F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 294 */         PartPose.m_171423_(0.0F, 5.2533F, 38.6307F, -1.0472F, 0.2618F, 0.0F));
/* 295 */     PartDefinition Body6_r9 = Body7.m_171599_("Body6_r9", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171480_().m_171488_(0.9659F, -8.2241F, -7.3706F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 296 */         PartPose.m_171423_(0.0F, -3.7467F, 39.6307F, 2.0944F, 2.8798F, 0.0F));
/* 297 */     PartDefinition Body6_r10 = Body7.m_171599_("Body6_r10", CubeListBuilder.m_171558_().m_171514_(226, 55).m_171488_(-0.9659F, -8.2241F, -7.3706F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.1F)), 
/* 298 */         PartPose.m_171423_(0.0F, -3.7467F, 39.6307F, 2.0944F, -2.8798F, 0.0F));
/* 299 */     return LayerDefinition.m_171565_(meshdefinition, 256, 256);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 304 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 305 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 306 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 307 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 308 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 309 */     this.Body2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 310 */     this.Body3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 311 */     this.Body4.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 312 */     this.Body5.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 313 */     this.Body6.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 317 */     this.RightArm.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 318 */     this.LeftLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 319 */     this.Head.f_104204_ = netHeadYaw / 57.295776F;
/* 320 */     this.Head.f_104203_ = headPitch / 57.295776F;
/* 321 */     this.Body6.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 322 */     this.LeftArm.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 323 */     this.RightLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit1_3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */