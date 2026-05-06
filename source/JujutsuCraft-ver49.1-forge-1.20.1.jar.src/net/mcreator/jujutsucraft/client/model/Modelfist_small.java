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
/*     */ public class Modelfist_small<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelfist_small"), "main");
/*     */   public final ModelPart bone;
/*     */   
/*     */   public Modelfist_small(ModelPart root) {
/*  28 */     this.bone = root.m_171324_("bone");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition bone = partdefinition.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.0068F, 17.4956F, 0.8324F));
/*  35 */     PartDefinition bone7 = bone.m_171599_("bone7", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.311F, 10.4938F, -5.0676F));
/*  36 */     PartDefinition cube_r1 = bone7.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171480_().m_171488_(-3.5006F, -2.9894F, 3.1447F, 7.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  37 */         PartPose.m_171423_(-0.4328F, -9.0433F, 5.1631F, 0.0F, -0.0873F, 0.0F));
/*  38 */     PartDefinition cube_r2 = bone7.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(12, 6).m_171480_().m_171488_(-3.5006F, -2.9894F, 3.6447F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  39 */         PartPose.m_171423_(-0.4328F, -9.5933F, 4.1631F, 0.0F, -0.0873F, 0.0F));
/*  40 */     PartDefinition cube_r3 = bone7.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(12, 6).m_171480_().m_171488_(-3.5006F, -2.9894F, 1.6447F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  41 */         .m_171488_(-3.5006F, -2.9894F, -2.3553F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-0.4328F, -10.0433F, 3.4131F, 0.0F, -0.0873F, 0.0F));
/*  42 */     PartDefinition cube_r4 = bone7.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-4.9465F, -2.4894F, 1.9868F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  43 */         PartPose.m_171423_(-0.4328F, -10.0433F, 3.4131F, 0.0F, 0.0873F, 0.0F));
/*  44 */     PartDefinition cube_r5 = bone7.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.8676F, -2.9137F, -0.4819F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  45 */         PartPose.m_171423_(-0.4328F, -10.0433F, 3.4131F, -0.0833F, -0.2617F, -0.0445F));
/*  46 */     PartDefinition cube_r6 = bone7.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(0, 1).m_171480_().m_171488_(-2.5006F, -2.0193F, 0.5248F, 6.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  47 */         .m_171488_(-3.9506F, -1.9693F, -0.0252F, 8.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171423_(-0.4328F, -10.0433F, 3.4131F, -0.3491F, -0.0873F, 0.0F));
/*  48 */     PartDefinition cube_r7 = bone7.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(1.9994F, -2.4894F, -1.8553F, 2.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  49 */         PartPose.m_171423_(-0.4328F, -10.0433F, 2.9131F, 0.0F, -0.0873F, 0.0F));
/*  50 */     PartDefinition cube_r8 = bone7.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(2.6628F, -2.4394F, -0.9691F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  51 */         PartPose.m_171423_(-0.4328F, -10.0433F, 3.4131F, 0.0F, -0.4363F, 0.0F));
/*  52 */     PartDefinition cube_r9 = bone7.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(3.6628F, -2.4394F, -0.4691F, 2.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  53 */         PartPose.m_171423_(-0.4328F, -10.2933F, 2.4131F, 0.0F, -0.4363F, 0.0F));
/*  54 */     PartDefinition bone2 = bone.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.2303F, 10.07F, -6.2435F));
/*  55 */     PartDefinition cube_r10 = bone2.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.85F, -1.5F, -1.4F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  56 */         PartPose.m_171423_(-0.195F, -11.7515F, 2.7324F, 0.0873F, 0.0436F, 0.0F));
/*  57 */     PartDefinition cube_r11 = bone2.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.9571F, -1.6705F, -0.8218F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  58 */         PartPose.m_171423_(2.8554F, -11.6915F, 3.3881F, -0.1745F, 0.2182F, 0.0F));
/*  59 */     PartDefinition cube_r12 = bone2.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-4.3575F, -3.0114F, -3.0321F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(3.1085F, -9.6195F, 4.589F, -0.0873F, 0.0436F, 0.0F));
/*  61 */     PartDefinition cube_r13 = bone2.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-4.0024F, -1.1811F, -0.5079F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  62 */         .m_171488_(-4.1513F, -1.2119F, -0.8402F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(3.1085F, -9.6195F, 4.589F, -2.3126F, 0.0F, 0.0F));
/*  63 */     PartDefinition cube_r14 = bone2.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-4.5513F, -2.7192F, -0.7065F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  64 */         .m_171488_(-4.0524F, -3.4524F, -0.5765F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(3.1085F, -9.6195F, 4.589F, 2.4435F, 0.0F, 0.0F));
/*  65 */     PartDefinition cube_r15 = bone2.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-4.9463F, -3.3522F, -1.8662F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  66 */         PartPose.m_171423_(3.1085F, -9.6195F, 4.589F, 1.1345F, -0.1309F, 0.0F));
/*  67 */     PartDefinition cube_r16 = bone2.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-4.5466F, -3.6141F, -1.9217F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  68 */         PartPose.m_171423_(3.1085F, -9.5195F, 4.389F, 1.1345F, -0.1309F, 0.0F));
/*  69 */     PartDefinition bone3 = bone.m_171599_("bone3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-1.2303F, 10.07F, -6.7435F));
/*  70 */     PartDefinition cube_r17 = bone3.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.0421F, -1.8423F, -2.7261F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  71 */         PartPose.m_171423_(0.8554F, -11.7915F, 4.4881F, 0.0873F, -0.0436F, 0.0F));
/*  72 */     PartDefinition cube_r18 = bone3.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.996F, -1.7042F, -1.0226F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  73 */         PartPose.m_171423_(0.8554F, -11.7915F, 4.4881F, -0.1745F, 0.0436F, 0.0F));
/*  74 */     PartDefinition cube_r19 = bone3.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.3094F, -3.0909F, -3.2659F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  75 */         PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, -0.0873F, 0.0436F, 0.0F));
/*  76 */     PartDefinition cube_r20 = bone3.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.9664F, -0.7424F, -0.5891F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  77 */         .m_171488_(-2.1153F, -0.8731F, -0.7215F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, -2.3126F, 0.0F, 0.0F));
/*  78 */     PartDefinition cube_r21 = bone3.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.4153F, -2.9274F, -0.4584F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  79 */         .m_171488_(-2.0164F, -3.4606F, -0.2285F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, 2.4435F, 0.0F, 0.0F));
/*  80 */     PartDefinition cube_r22 = bone3.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.87F, -3.884F, -1.9141F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  81 */         PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, 1.1345F, -0.1309F, 0.0F));
/*  82 */     PartDefinition cube_r23 = bone3.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5703F, -4.1459F, -1.9697F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  83 */         PartPose.m_171423_(1.1085F, -9.5195F, 4.889F, 1.1345F, -0.1309F, 0.0F));
/*  84 */     PartDefinition bone4 = bone.m_171599_("bone4", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.7697F, 10.07F, -7.1435F));
/*  85 */     PartDefinition cube_r24 = bone4.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.0421F, -1.8423F, -2.7261F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  86 */         PartPose.m_171423_(0.8554F, -11.7915F, 4.4881F, 0.0873F, -0.0436F, 0.0F));
/*  87 */     PartDefinition cube_r25 = bone4.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.996F, -1.7042F, -1.0226F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(0.8554F, -11.7915F, 4.4881F, -0.1745F, 0.0436F, 0.0F));
/*  89 */     PartDefinition cube_r26 = bone4.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.3094F, -3.0909F, -3.2659F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  90 */         PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, -0.0873F, 0.0436F, 0.0F));
/*  91 */     PartDefinition cube_r27 = bone4.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.9664F, -0.7424F, -0.5891F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  92 */         .m_171488_(-2.1153F, -0.8731F, -0.7215F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, -2.3126F, 0.0F, 0.0F));
/*  93 */     PartDefinition cube_r28 = bone4.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.4153F, -2.9274F, -0.4584F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  94 */         .m_171488_(-2.0164F, -3.4606F, -0.2285F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, 2.4435F, 0.0F, 0.0F));
/*  95 */     PartDefinition cube_r29 = bone4.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.87F, -3.884F, -1.9141F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  96 */         PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, 1.1345F, -0.1309F, 0.0F));
/*  97 */     PartDefinition cube_r30 = bone4.m_171599_("cube_r30", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5703F, -4.1459F, -1.9697F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  98 */         PartPose.m_171423_(1.1085F, -9.5195F, 4.889F, 1.1345F, -0.1309F, 0.0F));
/*  99 */     PartDefinition bone5 = bone.m_171599_("bone5", CubeListBuilder.m_171558_(), PartPose.m_171419_(2.7697F, 10.07F, -6.8435F));
/* 100 */     PartDefinition cube_r31 = bone5.m_171599_("cube_r31", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.0421F, -1.8423F, -2.7261F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 101 */         PartPose.m_171423_(0.8554F, -11.7915F, 4.4881F, 0.0873F, -0.0436F, 0.0F));
/* 102 */     PartDefinition cube_r32 = bone5.m_171599_("cube_r32", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.996F, -1.7042F, -1.0226F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 103 */         PartPose.m_171423_(0.8554F, -11.7915F, 4.4881F, -0.1745F, 0.0436F, 0.0F));
/* 104 */     PartDefinition cube_r33 = bone5.m_171599_("cube_r33", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.3094F, -3.0909F, -3.2659F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 105 */         PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, -0.0873F, 0.0436F, 0.0F));
/* 106 */     PartDefinition cube_r34 = bone5.m_171599_("cube_r34", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.9664F, -0.7424F, -0.5891F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 107 */         .m_171488_(-2.1153F, -0.8731F, -0.7215F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, -2.3126F, 0.0F, 0.0F));
/* 108 */     PartDefinition cube_r35 = bone5.m_171599_("cube_r35", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.4153F, -2.9274F, -0.4584F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 109 */         .m_171488_(-2.0164F, -3.4606F, -0.2285F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, 2.4435F, 0.0F, 0.0F));
/* 110 */     PartDefinition cube_r36 = bone5.m_171599_("cube_r36", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.87F, -3.884F, -1.9141F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(1.1085F, -9.6195F, 5.089F, 1.1345F, -0.1309F, 0.0F));
/* 112 */     PartDefinition cube_r37 = bone5.m_171599_("cube_r37", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.5703F, -4.1459F, -1.9697F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 113 */         PartPose.m_171423_(1.1085F, -9.5195F, 4.889F, 1.1345F, -0.1309F, 0.0F));
/* 114 */     PartDefinition bone6 = bone.m_171599_("bone6", CubeListBuilder.m_171558_(), PartPose.m_171423_(12.5997F, 6.1127F, -10.3235F, -2.3282F, -0.4851F, 1.3307F));
/* 115 */     PartDefinition cube_r38 = bone6.m_171599_("cube_r38", 
/* 116 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.2372F, -4.8305F, 0.2677F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 117 */         .m_171488_(0.4173F, -4.9597F, 0.3775F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-0.0316F, -5.1904F, 0.6452F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(-3.7004F, -15.9417F, 0.1415F, -2.4074F, -0.2936F, 0.0879F));
/* 119 */     PartDefinition cube_r39 = bone6.m_171599_("cube_r39", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.2316F, -5.1768F, -1.4165F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 120 */         .m_171488_(-0.6327F, -5.41F, -2.1865F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(-3.7004F, -15.9417F, 0.1415F, 2.3486F, -0.2936F, 0.0879F));
/* 121 */     PartDefinition cube_r40 = bone6.m_171599_("cube_r40", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.3316F, -5.2595F, -4.09F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 122 */         .m_171488_(0.4423F, -5.6177F, -4.435F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F)).m_171555_(false), PartPose.m_171423_(-3.7004F, -15.9417F, 0.1415F, 2.4795F, -0.2936F, 0.0879F));
/* 123 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 128 */     this.bone.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 132 */     this.bone.f_104204_ = netHeadYaw / 57.295776F;
/* 133 */     this.bone.f_104203_ = headPitch / 57.295776F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelfist_small.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */