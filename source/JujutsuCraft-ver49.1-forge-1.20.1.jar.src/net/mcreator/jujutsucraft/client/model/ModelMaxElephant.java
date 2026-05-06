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
/*     */ public class ModelMaxElephant<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_max_elephant"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart Body;
/*     */   public final ModelPart RL_F;
/*     */   public final ModelPart LL_F;
/*     */   public final ModelPart RL_B;
/*     */   public final ModelPart LL_B;
/*     */   
/*     */   public ModelMaxElephant(ModelPart root) {
/*  34 */     this.Head = root.m_171324_("Head");
/*  35 */     this.Body = root.m_171324_("Body");
/*  36 */     this.RL_F = root.m_171324_("RL_F");
/*  37 */     this.LL_F = root.m_171324_("LL_F");
/*  38 */     this.RL_B = root.m_171324_("RL_B");
/*  39 */     this.LL_B = root.m_171324_("LL_B");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  43 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  44 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  45 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_().m_171514_(0, 77).m_171488_(-15.0F, -10.5F, -17.7F, 30.0F, 23.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, -19.0F, -13.8F));
/*  46 */     PartDefinition Body_r1 = Head.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(63, 37).m_171488_(-16.0F, -1.0F, -9.0F, 30.0F, 17.0F, 20.0F, new CubeDeformation(0.0F)), 
/*  47 */         PartPose.m_171423_(1.0F, -8.7854F, 1.7354F, -0.4102F, 0.0F, 0.0F));
/*  48 */     PartDefinition mimi2 = Head.m_171599_("mimi2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-15.0F, 1.0F, -6.0F));
/*  49 */     PartDefinition Body_r3 = mimi2.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(172, 193).m_171480_().m_171488_(-7.6319F, -7.9293F, -6.4053F, 17.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(192, 39).m_171480_()
/*  50 */         .m_171488_(-9.6319F, -4.9293F, -6.4053F, 19.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-6.8224F, -5.421F, 1.4341F, 0.0873F, 0.1745F, 0.2182F));
/*  51 */     PartDefinition Body_r6_r1 = Body_r3.m_171599_("Body_r6_r1", CubeListBuilder.m_171558_().m_171514_(91, 166).m_171480_().m_171488_(3.4022F, -7.852F, -6.4053F, 6.0F, 5.0F, 3.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/*  52 */         PartPose.m_171423_(-17.9949F, -2.6538F, 0.0F, 0.0F, 0.0F, -0.0873F));
/*  53 */     PartDefinition Body_r5_r1 = Body_r3.m_171599_("Body_r5_r1", CubeListBuilder.m_171558_().m_171514_(30, 170).m_171480_().m_171488_(-3.5596F, -7.7313F, -6.4053F, 13.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  54 */         PartPose.m_171423_(-4.8107F, -4.4184F, 0.0F, 0.0F, 0.0F, -0.2182F));
/*  55 */     PartDefinition Body_r4_r1 = Body_r3.m_171599_("Body_r4_r1", CubeListBuilder.m_171558_().m_171514_(208, 0).m_171480_().m_171488_(-0.15F, -8.403F, -6.4053F, 9.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  56 */         PartPose.m_171423_(-2.8338F, -7.7129F, 0.0F, 0.0F, 0.0F, 0.7418F));
/*  57 */     PartDefinition Body_r5_r2 = Body_r3.m_171599_("Body_r5_r2", CubeListBuilder.m_171558_().m_171514_(0, 23).m_171480_().m_171488_(-3.0978F, -7.852F, -6.4053F, 5.0F, 12.0F, 3.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/*  58 */         PartPose.m_171423_(-10.9045F, 2.892F, 0.0F, 0.0F, 0.0F, -0.0873F));
/*  59 */     PartDefinition Body_r5_r3 = Body_r3.m_171599_("Body_r5_r3", CubeListBuilder.m_171558_().m_171514_(118, 0).m_171480_().m_171488_(0.957F, -7.6484F, -6.4053F, 4.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 91).m_171480_()
/*  60 */         .m_171488_(-3.043F, -7.6484F, -6.4053F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.02F)).m_171555_(false), PartPose.m_171423_(-9.4728F, 1.7192F, 0.0F, 0.0F, 0.0F, -0.3054F));
/*  61 */     PartDefinition Body_r5_r4 = Body_r3.m_171599_("Body_r5_r4", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171480_().m_171488_(-2.244F, 0.1053F, -6.4053F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/*  62 */         PartPose.m_171423_(-11.2424F, -2.551F, 0.0F, 0.0F, 0.0F, -1.1345F));
/*  63 */     PartDefinition Body_r4 = mimi2.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(172, 193).m_171480_().m_171488_(-7.6319F, -8.2707F, -6.8053F, 17.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  64 */         PartPose.m_171423_(-6.2145F, 6.2962F, 1.6589F, -0.0873F, 0.1745F, -0.2618F));
/*  65 */     PartDefinition Body_r6_r2 = Body_r4.m_171599_("Body_r6_r2", CubeListBuilder.m_171558_().m_171514_(36, 204).m_171480_().m_171488_(-3.2454F, -5.393F, -6.4053F, 5.0F, 19.0F, 3.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/*  66 */         PartPose.m_171423_(-8.7996F, -6.0747F, -0.4344F, 0.0F, 0.0F, -0.2182F));
/*  67 */     PartDefinition mimi3 = Head.m_171599_("mimi3", CubeListBuilder.m_171558_(), PartPose.m_171419_(15.0F, 1.0F, -6.0F));
/*  68 */     PartDefinition Body_r2 = mimi3.m_171599_("Body_r2", 
/*  69 */         CubeListBuilder.m_171558_().m_171514_(172, 193).m_171488_(-9.3681F, -7.9293F, -6.4053F, 17.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(192, 39).m_171488_(-9.3681F, -4.9293F, -6.4053F, 19.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  70 */         PartPose.m_171423_(6.8224F, -5.421F, 1.4341F, 0.0873F, -0.1745F, -0.2182F));
/*  71 */     PartDefinition Body_r7_r1 = Body_r2.m_171599_("Body_r7_r1", CubeListBuilder.m_171558_().m_171514_(91, 166).m_171488_(-9.4022F, -7.852F, -6.4053F, 6.0F, 5.0F, 3.0F, new CubeDeformation(0.02F)), 
/*  72 */         PartPose.m_171423_(17.9949F, -2.6538F, 0.0F, 0.0F, 0.0F, 0.0873F));
/*  73 */     PartDefinition Body_r6_r3 = Body_r2.m_171599_("Body_r6_r3", CubeListBuilder.m_171558_().m_171514_(30, 170).m_171488_(-9.4404F, -7.7313F, -6.4053F, 13.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  74 */         PartPose.m_171423_(4.8107F, -4.4184F, 0.0F, 0.0F, 0.0F, 0.2182F));
/*  75 */     PartDefinition Body_r5_r5 = Body_r2.m_171599_("Body_r5_r5", CubeListBuilder.m_171558_().m_171514_(208, 0).m_171488_(-8.85F, -8.403F, -6.4053F, 9.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  76 */         PartPose.m_171423_(2.8338F, -7.7129F, 0.0F, 0.0F, 0.0F, -0.7418F));
/*  77 */     PartDefinition Body_r6_r4 = Body_r2.m_171599_("Body_r6_r4", CubeListBuilder.m_171558_().m_171514_(0, 23).m_171488_(-1.9022F, -7.852F, -6.4053F, 5.0F, 12.0F, 3.0F, new CubeDeformation(0.02F)), 
/*  78 */         PartPose.m_171423_(10.9045F, 2.892F, 0.0F, 0.0F, 0.0F, 0.0873F));
/*  79 */     PartDefinition Body_r6_r5 = Body_r2.m_171599_("Body_r6_r5", 
/*  80 */         CubeListBuilder.m_171558_().m_171514_(118, 0).m_171488_(-4.957F, -7.6484F, -6.4053F, 4.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(0, 91).m_171488_(-2.957F, -7.6484F, -6.4053F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.02F)), 
/*  81 */         PartPose.m_171423_(9.4728F, 1.7192F, 0.0F, 0.0F, 0.0F, 0.3054F));
/*  82 */     PartDefinition Body_r6_r6 = Body_r2.m_171599_("Body_r6_r6", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171488_(-3.756F, 0.1053F, -6.4053F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.02F)), 
/*  83 */         PartPose.m_171423_(11.2424F, -2.551F, 0.0F, 0.0F, 0.0F, 1.1345F));
/*  84 */     PartDefinition Body_r24 = mimi3.m_171599_("Body_r24", CubeListBuilder.m_171558_().m_171514_(172, 193).m_171488_(-9.3681F, -8.2707F, -6.8053F, 17.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  85 */         PartPose.m_171423_(6.2145F, 6.2962F, 1.6589F, -0.0873F, -0.1745F, 0.2618F));
/*  86 */     PartDefinition Body_r7_r2 = Body_r24.m_171599_("Body_r7_r2", CubeListBuilder.m_171558_().m_171514_(36, 204).m_171488_(-1.7546F, -5.393F, -6.4053F, 5.0F, 19.0F, 3.0F, new CubeDeformation(0.02F)), 
/*  87 */         PartPose.m_171423_(8.7996F, -6.0747F, -0.4344F, 0.0F, 0.0F, 0.2182F));
/*  88 */     PartDefinition kiba = Head.m_171599_("kiba", CubeListBuilder.m_171558_(), PartPose.m_171419_(10.0F, 9.5F, -22.7F));
/*  89 */     PartDefinition Body_r5 = kiba.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(192, 54).m_171488_(-2.0F, -1.6864F, -1.217F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  90 */         PartPose.m_171423_(0.0F, 0.0F, 1.0F, 0.5672F, 0.0F, 0.0F));
/*  91 */     PartDefinition Body_r6 = kiba.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(129, 153).m_171488_(-1.0F, -0.1862F, -6.8303F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  92 */         PartPose.m_171423_(1.0F, 4.7668F, -6.1931F, -0.6981F, 0.0F, 0.0F));
/*  93 */     PartDefinition Body_r7 = kiba.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(0, 118).m_171488_(-1.5F, -2.4359F, -4.981F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  94 */         PartPose.m_171423_(1.0F, 5.1031F, -3.1522F, 0.0873F, 0.0F, 0.0F));
/*  95 */     PartDefinition Body_r8 = kiba.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(165, 167).m_171488_(-1.0F, -0.6864F, -7.217F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  96 */         PartPose.m_171423_(0.0F, -1.0F, 2.0F, 0.5672F, 0.0F, 0.0F));
/*  97 */     PartDefinition kiba2 = Head.m_171599_("kiba2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-10.0F, 9.5F, -22.7F));
/*  98 */     PartDefinition Body_r9 = kiba2.m_171599_("Body_r9", 
/*  99 */         CubeListBuilder.m_171558_().m_171514_(192, 54).m_171480_().m_171488_(-4.0F, -1.6864F, -1.217F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(64, 244).m_171480_()
/* 100 */         .m_171488_(-4.6F, -2.0864F, 1.783F, 7.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(219, 248).m_171480_().m_171488_(-4.6F, -2.0864F, 2.783F, 7.0F, 7.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false)
/* 101 */         .m_171514_(219, 248).m_171488_(17.6F, -2.0864F, 2.783F, 7.0F, 7.0F, 1.0F, new CubeDeformation(0.02F)).m_171514_(64, 244).m_171488_(17.6F, -2.0864F, 1.783F, 7.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 102 */         PartPose.m_171423_(0.0F, 0.0F, 1.0F, 0.5672F, 0.0F, 0.0F));
/* 103 */     PartDefinition Body_r10 = kiba2.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(129, 153).m_171480_().m_171488_(-1.0F, -0.1862F, -6.8303F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 104 */         PartPose.m_171423_(-1.0F, 4.7668F, -6.1931F, -0.6981F, 0.0F, 0.0F));
/* 105 */     PartDefinition Body_r11 = kiba2.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(0, 118).m_171480_().m_171488_(-1.5F, -2.4359F, -4.981F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 106 */         PartPose.m_171423_(-1.0F, 5.1031F, -3.1522F, 0.0873F, 0.0F, 0.0F));
/* 107 */     PartDefinition Body_r12 = kiba2.m_171599_("Body_r12", CubeListBuilder.m_171558_().m_171514_(165, 167).m_171480_().m_171488_(-3.0F, -0.6864F, -7.217F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 108 */         PartPose.m_171423_(0.0F, -1.0F, 2.0F, 0.5672F, 0.0F, 0.0F));
/* 109 */     PartDefinition hana = Head.m_171599_("hana", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.1667F, 24.968F, -39.8917F));
/* 110 */     PartDefinition Body_r13 = hana.m_171599_("Body_r13", 
/* 111 */         CubeListBuilder.m_171558_().m_171514_(182, 141).m_171488_(-2.0F, 2.5763F, -12.2704F, 4.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(246, 250).m_171488_(-2.0F, 2.5763F, -11.2704F, 4.0F, 5.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 112 */         PartPose.m_171423_(-0.1667F, -3.84F, 8.9671F, 0.2182F, 0.0F, 0.0F));
/* 113 */     PartDefinition Body_r15_r1 = Body_r13.m_171599_("Body_r15_r1", 
/* 114 */         CubeListBuilder.m_171558_().m_171514_(244, 249).m_171488_(-1.4F, -1.5201F, -5.8773F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.02F)).m_171514_(182, 141).m_171488_(-1.4F, -1.5201F, -8.8773F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 115 */         PartPose.m_171423_(0.0F, 5.4967F, -7.4069F, -0.2618F, 0.0F, 0.0F));
/* 116 */     PartDefinition bone2 = Body_r13.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.6612F, 4.8508F, -10.1238F));
/* 117 */     PartDefinition Body_r16_r1 = bone2.m_171599_("Body_r16_r1", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171480_().m_171488_(-1.4F, -2.6F, -1.0F, 3.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(1.114F, -0.3279F, -5.7353F, -0.1733F, -0.3542F, -1.1034F));
/* 119 */     PartDefinition Body_r16_r2 = bone2.m_171599_("Body_r16_r2", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171488_(-1.6F, -2.6F, -1.0F, 3.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 120 */         PartPose.m_171423_(-2.4364F, -0.3279F, -5.7353F, -0.1733F, 0.3542F, 1.1034F));
/* 121 */     PartDefinition Body_r21_r1 = bone2.m_171599_("Body_r21_r1", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171480_().m_171488_(-0.0352F, -2.9757F, -6.4241F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 122 */         PartPose.m_171423_(0.832F, 2.271F, -0.9407F, 0.0361F, 0.3911F, 1.6652F));
/* 123 */     PartDefinition Body_r21_r2 = bone2.m_171599_("Body_r21_r2", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171488_(-1.9648F, -2.9757F, -6.4241F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 124 */         PartPose.m_171423_(-2.1544F, 2.271F, -0.9407F, 0.0361F, -0.3911F, -1.6652F));
/* 125 */     PartDefinition Body_r19_r3 = bone2.m_171599_("Body_r19_r3", CubeListBuilder.m_171558_().m_171514_(250, 97).m_171488_(0.6111F, 0.3979F, -5.2495F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 126 */         PartPose.m_171423_(-1.8426F, 0.4732F, -1.4968F, -0.2333F, 0.3189F, 0.9223F));
/* 127 */     PartDefinition Body_r17_r3 = bone2.m_171599_("Body_r17_r3", CubeListBuilder.m_171558_().m_171514_(250, 97).m_171480_().m_171488_(-1.6111F, 0.3979F, -5.2495F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 128 */         PartPose.m_171423_(0.5203F, 0.4732F, -1.4968F, -0.2333F, -0.3189F, -0.9223F));
/* 129 */     PartDefinition Body_r19_r4 = bone2.m_171599_("Body_r19_r4", CubeListBuilder.m_171558_().m_171514_(250, 97).m_171480_().m_171488_(-0.6358F, -0.0426F, -5.813F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 130 */         PartPose.m_171423_(0.0875F, -0.6715F, -0.4127F, -0.3883F, -0.0599F, -0.1453F));
/* 131 */     PartDefinition Body_r18_r3 = bone2.m_171599_("Body_r18_r3", CubeListBuilder.m_171558_().m_171514_(250, 97).m_171488_(-0.3642F, -0.0426F, -5.813F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 132 */         PartPose.m_171423_(-1.4098F, -0.6715F, -0.4127F, -0.3883F, 0.0599F, 0.1453F));
/* 133 */     PartDefinition Body_r15_r3 = bone2.m_171599_("Body_r15_r3", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171480_().m_171488_(-1.0164F, 0.1978F, -6.4241F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 134 */         PartPose.m_171423_(-0.2657F, -3.0837F, 1.2773F, -0.3214F, -0.2296F, -0.5997F));
/* 135 */     PartDefinition Body_r16_r4 = bone2.m_171599_("Body_r16_r4", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171480_().m_171488_(-0.8461F, 0.2961F, -6.4241F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 136 */         PartPose.m_171423_(0.1745F, -2.3793F, 0.9855F, -0.363F, -0.1532F, -0.382F));
/* 137 */     PartDefinition Body_r17_r4 = bone2.m_171599_("Body_r17_r4", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171480_().m_171488_(-1.6731F, -0.6494F, -6.4241F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 138 */         PartPose.m_171423_(0.4421F, -1.5951F, 0.6607F, -0.3856F, -0.0764F, -0.1858F));
/* 139 */     PartDefinition Body_r16_r5 = bone2.m_171599_("Body_r16_r5", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171488_(-0.3269F, -0.6494F, -6.4241F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 140 */         PartPose.m_171423_(-1.7645F, -1.5951F, 0.6607F, -0.3856F, 0.0764F, 0.1858F));
/* 141 */     PartDefinition Body_r15_r4 = bone2.m_171599_("Body_r15_r4", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171488_(-0.1539F, 0.2961F, -6.4241F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 142 */         PartPose.m_171423_(-1.4968F, -2.3793F, 0.9855F, -0.363F, 0.1532F, 0.382F));
/* 143 */     PartDefinition Body_r14_r1 = bone2.m_171599_("Body_r14_r1", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171488_(0.0164F, 0.1978F, -6.4241F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 144 */         PartPose.m_171423_(-1.0567F, -3.0837F, 1.2773F, -0.3214F, 0.2296F, 0.5997F));
/* 145 */     PartDefinition Body_r13_r1 = bone2.m_171599_("Body_r13_r1", CubeListBuilder.m_171558_().m_171514_(147, 76).m_171488_(-0.5F, -5.5699F, -4.4061F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 146 */         PartPose.m_171423_(-0.6612F, 1.4459F, -2.7831F, -0.3927F, 0.0F, 0.0F));
/* 147 */     PartDefinition Body_r14 = hana.m_171599_("Body_r14", CubeListBuilder.m_171558_().m_171514_(78, 77).m_171488_(-3.0F, -3.279F, -10.1704F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 148 */         PartPose.m_171423_(-0.1667F, -3.84F, 8.9671F, 0.829F, 0.0F, 0.0F));
/* 149 */     PartDefinition Body_r15 = hana.m_171599_("Body_r15", 
/* 150 */         CubeListBuilder.m_171558_().m_171514_(0, 204).m_171488_(-5.0F, -6.3477F, -8.0969F, 10.0F, 11.0F, 8.0F, new CubeDeformation(-1.0F)).m_171514_(0, 204).m_171488_(-5.0F, -6.3477F, -2.9969F, 10.0F, 11.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 151 */         PartPose.m_171423_(-0.1667F, -4.84F, 8.9671F, 1.1781F, 0.0F, 0.0F));
/* 152 */     PartDefinition Body_r16 = hana.m_171599_("Body_r16", CubeListBuilder.m_171558_(), PartPose.m_171423_(-0.1667F, -4.84F, 8.9671F, 0.9163F, 0.0F, 0.0F));
/* 153 */     PartDefinition Body_r16_r6 = Body_r16.m_171599_("Body_r16_r6", CubeListBuilder.m_171558_().m_171514_(192, 18).m_171488_(-7.0F, -9.558F, -6.2409F, 14.0F, 13.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 154 */         PartPose.m_171423_(0.0F, 0.7433F, 9.1159F, 0.1745F, 0.0F, 0.0F));
/* 155 */     PartDefinition Body_r17 = hana.m_171599_("Body_r17", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-8.0F, -12.7043F, 5.6405F, 16.0F, 14.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 156 */         PartPose.m_171423_(-0.1667F, -4.84F, 8.9671F, 0.5672F, 0.0F, 0.0F));
/* 157 */     PartDefinition Body_r18 = hana.m_171599_("Body_r18", CubeListBuilder.m_171558_(), PartPose.m_171423_(-0.1667F, -23.168F, 17.1917F, 0.6545F, 0.0F, 0.0F));
/* 158 */     PartDefinition Body_r23_r1 = Body_r18.m_171599_("Body_r23_r1", 
/* 159 */         CubeListBuilder.m_171558_().m_171514_(214, 239).m_171488_(7.0F, -10.1131F, -8.1315F, 1.0F, 14.0F, 2.0F, new CubeDeformation(0.02F)).m_171514_(214, 239).m_171480_().m_171488_(-8.0F, -10.1131F, -8.1315F, 1.0F, 14.0F, 2.0F, new CubeDeformation(0.02F))
/* 160 */         .m_171555_(false).m_171514_(214, 239).m_171480_().m_171488_(-10.0F, -4.1131F, -8.1315F, 17.0F, 10.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(214, 239).m_171480_()
/* 161 */         .m_171488_(-10.0F, -10.1131F, -8.1315F, 3.0F, 16.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(214, 239).m_171488_(7.0F, -10.1131F, -8.1315F, 3.0F, 16.0F, 1.0F, new CubeDeformation(0.02F)).m_171514_(214, 239)
/* 162 */         .m_171488_(-10.0F, -10.1131F, -10.6315F, 20.0F, 16.0F, 1.0F, new CubeDeformation(0.02F)).m_171514_(30, 91).m_171488_(-10.0F, -10.1131F, -12.4315F, 20.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)), 
/* 163 */         PartPose.m_171423_(0.0F, 9.0F, 6.0F, -0.2182F, 0.0F, 0.0F));
/* 164 */     PartDefinition bone = Head.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -10.3178F, -1.0391F, 0.3491F, 0.0F, 0.0F));
/* 165 */     PartDefinition Body_r25 = bone.m_171599_("Body_r25", CubeListBuilder.m_171558_().m_171514_(113, 85).m_171480_().m_171488_(-1.3276F, 0.5753F, -6.3846F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 166 */         PartPose.m_171423_(-11.1066F, -0.7078F, 0.889F, -0.9788F, -0.0287F, -0.4918F));
/* 167 */     PartDefinition Body_r26 = bone.m_171599_("Body_r26", CubeListBuilder.m_171558_().m_171514_(89, 101).m_171488_(-12.0F, 0.0438F, -9.9668F, 22.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 168 */         PartPose.m_171423_(1.0F, 1.9712F, 2.3192F, -1.0036F, 0.0F, 0.0F));
/* 169 */     PartDefinition Body_r27 = bone.m_171599_("Body_r27", CubeListBuilder.m_171558_().m_171514_(113, 85).m_171488_(-2.6724F, 0.5753F, -6.3846F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 170 */         PartPose.m_171423_(11.1066F, -0.7078F, 0.889F, -0.9788F, 0.0287F, 0.4918F));
/* 171 */     PartDefinition bone7 = Head.m_171599_("bone7", 
/* 172 */         CubeListBuilder.m_171558_().m_171514_(148, 133).m_171488_(1.7187F, -24.5697F, -37.0449F, 30.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(148, 133)
/* 173 */         .m_171488_(5.7187F, -26.5697F, -37.0449F, 22.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(217, 233).m_171488_(9.8831F, -26.8962F, -37.1518F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3F)), 
/* 174 */         PartPose.m_171419_(-16.7187F, 11.2784F, 22.9255F));
/* 175 */     PartDefinition Body_r28 = bone7.m_171599_("Body_r28", CubeListBuilder.m_171558_().m_171514_(0, 77).m_171480_().m_171488_(7.0F, -1.5F, -3.5F, 3.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 176 */         PartPose.m_171423_(18.4667F, -15.8279F, -44.2087F, 1.62F, -0.0179F, 0.3486F));
/* 177 */     PartDefinition Body_r29 = bone7.m_171599_("Body_r29", CubeListBuilder.m_171558_().m_171514_(117, 166).m_171480_().m_171488_(-2.5F, -1.5F, -2.5F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 178 */         PartPose.m_171423_(28.5426F, -15.9077F, -42.0158F, 0.852F, -0.9657F, 0.6238F));
/* 179 */     PartDefinition Body_r30 = bone7.m_171599_("Body_r30", CubeListBuilder.m_171558_().m_171514_(0, 127).m_171480_().m_171488_(-3.5F, -1.5F, -2.5F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 180 */         PartPose.m_171423_(29.6593F, -17.9473F, -39.5358F, 0.444F, -0.5103F, 0.7987F));
/* 181 */     PartDefinition Body_r31 = bone7.m_171599_("Body_r31", CubeListBuilder.m_171558_().m_171514_(74, 166).m_171480_().m_171488_(-1.5F, -4.0F, -5.5F, 3.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 182 */         PartPose.m_171423_(27.6684F, -9.4354F, -41.1905F, 1.6285F, 0.5486F, 0.3796F));
/* 183 */     PartDefinition Body_r32 = bone7.m_171599_("Body_r32", CubeListBuilder.m_171558_().m_171514_(74, 166).m_171488_(-1.5F, -4.0F, -5.5F, 3.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)), 
/* 184 */         PartPose.m_171423_(5.769F, -9.4354F, -41.1905F, 1.6285F, -0.5486F, -0.3796F));
/* 185 */     PartDefinition Body_r33 = bone7.m_171599_("Body_r33", CubeListBuilder.m_171558_().m_171514_(0, 77).m_171488_(-10.0F, -1.5F, -3.5F, 3.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 186 */         PartPose.m_171423_(14.9707F, -15.8279F, -44.2087F, 1.62F, 0.0179F, -0.3486F));
/* 187 */     PartDefinition Body_r34 = bone7.m_171599_("Body_r34", 
/* 188 */         CubeListBuilder.m_171558_().m_171514_(241, 248).m_171480_().m_171488_(8.0F, -1.0F, -2.5F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(241, 248)
/* 189 */         .m_171488_(-7.0F, -1.0F, -2.5F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.02F)).m_171514_(162, 144).m_171488_(-9.0F, -1.0F, -2.5F, 20.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 190 */         PartPose.m_171423_(15.7187F, -12.2356F, -44.5211F, 1.6232F, 0.0F, 0.0F));
/* 191 */     PartDefinition Body_r35 = bone7.m_171599_("Body_r35", CubeListBuilder.m_171558_().m_171514_(244, 248).m_171480_().m_171488_(-0.5F, -1.5F, -1.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 192 */         PartPose.m_171423_(24.2187F, -15.5387F, -43.6929F, 1.1868F, 0.0F, 0.0F));
/* 193 */     PartDefinition Body_r36 = bone7.m_171599_("Body_r36", CubeListBuilder.m_171558_().m_171514_(244, 248).m_171480_().m_171488_(-0.5F, -1.5F, -1.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 194 */         PartPose.m_171423_(24.7608F, -16.2112F, -43.4212F, 1.2135F, 0.1439F, 0.3667F));
/* 195 */     PartDefinition Body_r37 = bone7.m_171599_("Body_r37", CubeListBuilder.m_171558_().m_171514_(221, 248).m_171480_().m_171488_(-0.5F, -1.5F, -7.5715F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(221, 248).m_171480_()
/* 196 */         .m_171488_(-0.5F, -1.5F, -5.1715F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.02F)).m_171555_(false), PartPose.m_171423_(19.2187F, -19.6729F, -40.884F, 1.1582F, -0.8338F, -1.0369F));
/* 197 */     PartDefinition Body_r38 = bone7.m_171599_("Body_r38", CubeListBuilder.m_171558_().m_171514_(117, 166).m_171488_(-3.5F, -1.5F, -2.5F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 198 */         PartPose.m_171423_(4.8948F, -15.9077F, -42.0158F, 0.852F, 0.9657F, -0.6238F));
/* 199 */     PartDefinition Body_r39 = bone7.m_171599_("Body_r39", CubeListBuilder.m_171558_().m_171514_(244, 248).m_171488_(-0.5F, -1.5F, -1.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 200 */         PartPose.m_171423_(9.2187F, -15.5387F, -43.6929F, 1.1868F, 0.0F, 0.0F));
/* 201 */     PartDefinition Body_r40 = bone7.m_171599_("Body_r40", CubeListBuilder.m_171558_().m_171514_(244, 248).m_171488_(-0.5F, -1.5F, -1.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.02F)), 
/* 202 */         PartPose.m_171423_(8.6766F, -16.2112F, -43.4212F, 1.2135F, -0.1439F, -0.3667F));
/* 203 */     PartDefinition Body_r41 = bone7.m_171599_("Body_r41", CubeListBuilder.m_171558_().m_171514_(156, 114).m_171488_(-13.0F, -1.0F, -2.5F, 24.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 204 */         PartPose.m_171423_(17.7187F, -16.6232F, -43.7869F, 1.1868F, 0.0F, 0.0F));
/* 205 */     PartDefinition Body_r42 = bone7.m_171599_("Body_r42", CubeListBuilder.m_171558_().m_171514_(0, 127).m_171488_(-0.5F, -1.5F, -2.5F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 206 */         PartPose.m_171423_(3.7781F, -17.9473F, -39.5358F, 0.444F, 0.5103F, -0.7987F));
/* 207 */     PartDefinition Body_r43 = bone7.m_171599_("Body_r43", CubeListBuilder.m_171558_().m_171514_(221, 248).m_171480_().m_171488_(-0.5F, -1.5F, -5.1715F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 208 */         PartPose.m_171423_(23.0818F, -22.0077F, -37.8957F, 0.6674F, -0.103F, -0.0809F));
/* 209 */     PartDefinition Body_r44 = bone7.m_171599_("Body_r44", CubeListBuilder.m_171558_().m_171514_(221, 248).m_171488_(-0.5F, -1.5F, -5.1715F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.02F)), 
/* 210 */         PartPose.m_171423_(10.3556F, -22.0077F, -37.8957F, 0.6674F, 0.103F, 0.0809F));
/* 211 */     PartDefinition Body_r45 = bone7.m_171599_("Body_r45", CubeListBuilder.m_171558_().m_171514_(221, 248).m_171488_(-0.5F, -1.5F, -7.5715F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.02F)).m_171514_(221, 248)
/* 212 */         .m_171488_(-0.5F, -1.5F, -6.0715F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.02F)).m_171514_(221, 248).m_171488_(-0.5F, -1.5F, -5.1715F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.02F)), 
/* 213 */         PartPose.m_171423_(14.2187F, -19.6729F, -40.884F, 1.1582F, 0.8338F, 1.0369F));
/* 214 */     PartDefinition Body_r46 = bone7.m_171599_("Body_r46", 
/* 215 */         CubeListBuilder.m_171558_().m_171514_(0, 248).m_171488_(-13.0F, -1.0F, -2.5F, 24.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(156, 107).m_171488_(-16.0F, -1.0F, 1.5F, 30.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 216 */         PartPose.m_171423_(17.7187F, -20.0669F, -41.1919F, 0.6632F, 0.0F, 0.0F));
/* 217 */     PartDefinition Body_r47 = bone7.m_171599_("Body_r47", CubeListBuilder.m_171558_().m_171514_(156, 107).m_171488_(-16.0F, -1.0F, 2.0F, 30.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 218 */         PartPose.m_171423_(17.7187F, -20.0877F, -41.1573F, 0.6632F, 0.0F, 0.0F));
/* 219 */     PartDefinition Body_r48 = bone7.m_171599_("Body_r48", CubeListBuilder.m_171558_().m_171514_(125, 59).m_171480_().m_171488_(-11.5F, -2.5F, -4.0F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(125, 59).m_171480_()
/* 220 */         .m_171488_(-11.0F, -2.5F, -4.0F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(36.7649F, -19.042F, -33.0449F, 0.0F, 0.0F, 0.48F));
/* 221 */     PartDefinition Body_r49 = bone7.m_171599_("Body_r49", 
/* 222 */         CubeListBuilder.m_171558_().m_171514_(125, 59).m_171488_(7.0F, -2.5F, -4.0F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(125, 59).m_171488_(7.5F, -2.5F, -4.0F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 223 */         PartPose.m_171423_(-3.3276F, -19.042F, -33.0449F, 0.0F, 0.0F, -0.48F));
/* 224 */     PartDefinition Body_r50 = bone7.m_171599_("Body_r50", CubeListBuilder.m_171558_().m_171514_(113, 85).m_171480_().m_171488_(-2.0F, -2.5F, -5.5F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 225 */         PartPose.m_171423_(5.6121F, -22.5764F, -36.3084F, 0.9788F, 0.0287F, -0.4918F));
/* 226 */     PartDefinition Body_r51 = bone7.m_171599_("Body_r51", CubeListBuilder.m_171558_().m_171514_(113, 85).m_171488_(-2.0F, -2.5F, -5.5F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 227 */         PartPose.m_171423_(27.8253F, -22.5764F, -36.3084F, 0.9788F, -0.0287F, 0.4918F));
/* 228 */     PartDefinition Body_r52 = bone7.m_171599_("Body_r52", 
/* 229 */         CubeListBuilder.m_171558_().m_171514_(235, 247).m_171488_(-0.9F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.02F)).m_171514_(235, 247).m_171488_(-1.5F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.02F)), 
/* 230 */         PartPose.m_171423_(8.7068F, -24.4006F, -35.4625F, 1.1821F, -0.4242F, -0.7879F));
/* 231 */     PartDefinition Body_r53 = bone7.m_171599_("Body_r53", 
/* 232 */         CubeListBuilder.m_171558_().m_171514_(235, 247).m_171480_().m_171488_(7.0F, -3.0F, -2.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(235, 247)
/* 233 */         .m_171488_(-6.0F, -3.0F, -2.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.02F)).m_171514_(113, 85).m_171488_(-10.0F, -3.0F, -2.0F, 22.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 234 */         PartPose.m_171423_(15.7187F, -19.8974F, -37.7385F, 1.0036F, 0.0F, 0.0F));
/* 235 */     PartDefinition Body_r54 = bone7.m_171599_("Body_r54", CubeListBuilder.m_171558_().m_171514_(235, 247).m_171480_().m_171488_(-0.5F, -2.5F, 1.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 236 */         PartPose.m_171423_(22.1516F, -21.0558F, -37.5935F, 1.241F, 0.4703F, 0.9239F));
/* 237 */     PartDefinition Body_r55 = bone7.m_171599_("Body_r55", CubeListBuilder.m_171558_().m_171514_(235, 247).m_171480_().m_171488_(-1.1F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(235, 247).m_171480_()
/* 238 */         .m_171488_(-0.5F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.02F)).m_171555_(false), PartPose.m_171423_(24.7306F, -24.4006F, -35.4625F, 1.1821F, 0.4242F, 0.7879F));
/* 239 */     PartDefinition Body_r56 = bone7.m_171599_("Body_r56", CubeListBuilder.m_171558_().m_171514_(219, 229).m_171480_().m_171488_(0.2F, -2.5F, -5.3F, 1.0F, 5.0F, 11.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/* 240 */         PartPose.m_171423_(19.8794F, -24.0762F, -33.8415F, 0.0F, -0.7854F, 0.0F));
/* 241 */     PartDefinition Body_r57 = bone7.m_171599_("Body_r57", CubeListBuilder.m_171558_().m_171514_(235, 247).m_171488_(-0.5F, -2.5F, 1.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.02F)), 
/* 242 */         PartPose.m_171423_(11.2858F, -21.0558F, -37.5935F, 1.241F, -0.4703F, -0.9239F));
/* 243 */     PartDefinition Body_r58 = bone7.m_171599_("Body_r58", CubeListBuilder.m_171558_().m_171514_(219, 229).m_171488_(-1.2F, -2.5F, -5.3F, 1.0F, 5.0F, 11.0F, new CubeDeformation(0.02F)), 
/* 244 */         PartPose.m_171423_(13.558F, -24.0762F, -33.8415F, 0.0F, 0.7854F, 0.0F));
/* 245 */     PartDefinition Body_r19 = Head.m_171599_("Body_r19", CubeListBuilder.m_171558_().m_171514_(96, 77).m_171488_(-16.0F, 0.0138F, -10.3303F, 32.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 246 */         PartPose.m_171423_(0.0F, 7.5699F, 4.189F, -0.6981F, 0.0F, 0.0F));
/* 247 */     PartDefinition Body = partdefinition.m_171599_("Body", 
/* 248 */         CubeListBuilder.m_171558_().m_171514_(118, 18).m_171488_(-14.0F, -23.5429F, 28.7094F, 28.0F, 23.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(78, 133).m_171488_(-14.0F, -27.9F, 17.0F, 28.0F, 6.0F, 14.0F, new CubeDeformation(0.0F))
/* 249 */         .m_171514_(57, 219).m_171488_(-14.0F, -26.9F, -15.8F, 28.0F, 6.0F, 31.0F, new CubeDeformation(0.0F)).m_171514_(79, 107).m_171488_(-15.0F, -1.1557F, 0.6255F, 30.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 250 */         .m_171488_(-17.0F, -24.0F, -16.0F, 34.0F, 27.0F, 50.0F, new CubeDeformation(0.0F)), 
/* 251 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 252 */     PartDefinition Body_r59 = Body.m_171599_("Body_r59", CubeListBuilder.m_171558_().m_171514_(23, 181).m_171480_().m_171488_(-2.5F, -3.0F, -7.0F, 3.0F, 6.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(121, 195).m_171480_()
/* 253 */         .m_171488_(-2.5F, -3.0F, -7.0F, 5.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-13.1418F, -24.0903F, 24.0F, 0.0F, 0.0F, -0.9163F));
/* 254 */     PartDefinition Body_r60 = Body.m_171599_("Body_r60", CubeListBuilder.m_171558_().m_171514_(27, 23).m_171488_(-1.5F, -3.0F, -4.0F, 3.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 255 */         PartPose.m_171423_(13.0791F, -23.0166F, 32.5981F, -0.4465F, 0.3768F, 0.6552F));
/* 256 */     PartDefinition Body_r61 = Body.m_171599_("Body_r61", CubeListBuilder.m_171558_().m_171514_(27, 23).m_171480_().m_171488_(-1.5F, -3.0F, -4.0F, 3.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 257 */         PartPose.m_171423_(-13.0791F, -23.0166F, 32.5981F, -0.4465F, -0.3768F, -0.6552F));
/* 258 */     PartDefinition Body_r62 = Body.m_171599_("Body_r62", CubeListBuilder.m_171558_().m_171514_(138, 153).m_171488_(-14.0F, -3.0F, -9.0F, 28.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 259 */         PartPose.m_171423_(0.0F, -20.4822F, 36.9141F, -0.576F, 0.0F, 0.0F));
/* 260 */     PartDefinition Body_r63 = Body.m_171599_("Body_r63", 
/* 261 */         CubeListBuilder.m_171558_().m_171514_(0, 23).m_171488_(-15.0F, -4.5F, -8.5F, 5.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)).m_171514_(47, 166).m_171488_(-14.8F, -4.5F, -8.5F, 5.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 262 */         PartPose.m_171423_(16.7187F, -7.7216F, 9.1255F, 0.0F, 0.0F, -1.1694F));
/* 263 */     PartDefinition Body_r64 = Body.m_171599_("Body_r64", CubeListBuilder.m_171558_().m_171514_(47, 166).m_171480_().m_171488_(10.0F, -4.5F, -8.5F, 5.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 23).m_171480_()
/* 264 */         .m_171488_(9.8F, -4.5F, -8.5F, 5.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-16.7187F, -7.7216F, 9.1255F, 0.0F, 0.0F, 1.1694F));
/* 265 */     PartDefinition Body_r65 = Body.m_171599_("Body_r65", CubeListBuilder.m_171558_().m_171514_(91, 166).m_171480_().m_171488_(-2.5F, -3.0F, -9.0F, 4.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(91, 166).m_171480_()
/* 266 */         .m_171488_(-3.0F, -3.0F, -9.0F, 4.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-12.666F, -22.4611F, 9.1969F, 0.1823F, 0.2128F, -0.8531F));
/* 267 */     PartDefinition Body_r66 = Body.m_171599_("Body_r66", CubeListBuilder.m_171558_().m_171514_(0, 118).m_171488_(-14.0F, -3.0F, -9.0F, 28.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)), 
/* 268 */         PartPose.m_171423_(0.0F, -22.5355F, 9.1756F, 0.2793F, 0.0F, 0.0F));
/* 269 */     PartDefinition Body_r67 = Body.m_171599_("Body_r67", 
/* 270 */         CubeListBuilder.m_171558_().m_171514_(91, 166).m_171488_(-1.5F, -3.0F, -9.0F, 4.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)).m_171514_(91, 166).m_171488_(-1.0F, -3.0F, -9.0F, 4.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)), 
/* 271 */         PartPose.m_171423_(12.666F, -22.4611F, 9.1969F, 0.1823F, -0.2128F, 0.8531F));
/* 272 */     PartDefinition Body_r68 = Body.m_171599_("Body_r68", CubeListBuilder.m_171558_().m_171514_(53, 15).m_171480_().m_171488_(-1.5F, -3.0F, -38.4F, 4.0F, 6.0F, 34.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(53, 15).m_171480_()
/* 273 */         .m_171488_(-1.7F, -3.0F, -38.4F, 4.0F, 6.0F, 34.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-13.8164F, -22.9992F, 22.4F, 0.0F, 0.0F, -0.7418F));
/* 274 */     PartDefinition Body_r69 = Body.m_171599_("Body_r69", 
/* 275 */         CubeListBuilder.m_171558_().m_171514_(62, 0).m_171488_(-2.3F, -3.0F, -38.4F, 4.0F, 6.0F, 34.0F, new CubeDeformation(0.0F)).m_171514_(62, 0).m_171488_(-2.5F, -3.0F, -38.4F, 4.0F, 6.0F, 34.0F, new CubeDeformation(0.0F)), 
/* 276 */         PartPose.m_171423_(13.8164F, -22.9992F, 22.4F, 0.0F, 0.0F, 0.7418F));
/* 277 */     PartDefinition Body_r70 = Body.m_171599_("Body_r70", 
/* 278 */         CubeListBuilder.m_171558_().m_171514_(23, 181).m_171488_(-0.5F, -3.0F, -7.0F, 3.0F, 6.0F, 17.0F, new CubeDeformation(0.0F)).m_171514_(121, 195).m_171488_(-2.5F, -3.0F, -7.0F, 5.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 279 */         PartPose.m_171423_(13.1418F, -24.0903F, 24.0F, 0.0F, 0.0F, 0.9163F));
/* 280 */     PartDefinition Body_r71 = Body.m_171599_("Body_r71", 
/* 281 */         CubeListBuilder.m_171558_().m_171514_(64, 153).m_171488_(-15.0F, -10.1F, -4.5F, 28.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(64, 153).m_171488_(-15.0F, -11.5F, -4.5F, 28.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 282 */         PartPose.m_171423_(1.0F, 4.9922F, 26.6702F, -0.733F, 0.0F, 0.0F));
/* 283 */     PartDefinition Body_r72 = Body.m_171599_("Body_r72", CubeListBuilder.m_171558_().m_171514_(145, 195).m_171480_().m_171488_(-2.0F, -2.0F, -4.5F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(145, 195).m_171480_()
/* 284 */         .m_171488_(-2.0F, -0.5F, -4.5F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-12.4344F, -2.1807F, 32.9014F, -0.8847F, -0.526F, 0.55F));
/* 285 */     PartDefinition Body_r73 = Body.m_171599_("Body_r73", 
/* 286 */         CubeListBuilder.m_171558_().m_171514_(145, 195).m_171488_(-2.0F, -0.5F, -4.5F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(145, 195).m_171488_(-2.0F, -2.0F, -4.5F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 287 */         PartPose.m_171423_(12.4344F, -2.1807F, 32.9014F, -0.8847F, 0.526F, -0.55F));
/* 288 */     PartDefinition Body_r74 = Body.m_171599_("Body_r74", CubeListBuilder.m_171558_().m_171514_(54, 195).m_171480_().m_171488_(-1.5F, -11.5F, 6.5F, 3.0F, 23.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(54, 195).m_171480_()
/* 289 */         .m_171488_(0.3F, -11.5F, 6.5F, 3.0F, 23.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(2.8982F, -12.0429F, 26.7892F, 0.0F, 0.8901F, 0.0F));
/* 290 */     PartDefinition Body_r75 = Body.m_171599_("Body_r75", 
/* 291 */         CubeListBuilder.m_171558_().m_171514_(54, 195).m_171488_(-3.3F, -11.5F, -4.5F, 3.0F, 23.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(54, 195).m_171488_(-1.5F, -11.5F, -4.5F, 3.0F, 23.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 292 */         PartPose.m_171423_(-11.4468F, -12.0429F, 33.7117F, 0.0F, -0.8901F, 0.0F));
/* 293 */     PartDefinition Body_r20 = Body.m_171599_("Body_r20", CubeListBuilder.m_171558_().m_171514_(79, 107).m_171488_(-15.0F, -7.7941F, -29.8296F, 30.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 294 */         PartPose.m_171423_(0.0F, -1.041F, 46.1266F, 0.2618F, 0.0F, 0.0F));
/* 295 */     PartDefinition Body_r24_r1 = Body_r20.m_171599_("Body_r24_r1", CubeListBuilder.m_171558_().m_171514_(0, 23).m_171480_().m_171488_(8.8088F, -5.0056F, -13.3296F, 5.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 296 */         PartPose.m_171423_(-16.7187F, -13.0659F, -16.5F, 0.0F, 0.0F, 1.1694F));
/* 297 */     PartDefinition Body_r23_r2 = Body_r20.m_171599_("Body_r23_r2", CubeListBuilder.m_171558_().m_171514_(0, 23).m_171488_(-13.8088F, -5.0056F, -13.3296F, 5.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 298 */         PartPose.m_171423_(16.7187F, -13.0659F, -16.5F, 0.0F, 0.0F, -1.1694F));
/* 299 */     PartDefinition Body_r21 = Body.m_171599_("Body_r21", CubeListBuilder.m_171558_().m_171514_(79, 107).m_171488_(-15.0F, -5.2059F, -29.8296F, 30.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 300 */         PartPose.m_171423_(0.0F, 7.5F, 14.0F, -0.2618F, 0.0F, 0.0F));
/* 301 */     PartDefinition Body_r23_r3 = Body_r21.m_171599_("Body_r23_r3", CubeListBuilder.m_171558_().m_171514_(0, 23).m_171480_().m_171488_(11.1912F, -3.9944F, -13.3296F, 5.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 302 */         PartPose.m_171423_(-16.7187F, -13.0658F, -16.5F, 0.0F, 0.0F, 1.1694F));
/* 303 */     PartDefinition Body_r22_r1 = Body_r21.m_171599_("Body_r22_r1", CubeListBuilder.m_171558_().m_171514_(0, 23).m_171488_(-16.1912F, -3.9944F, -13.3296F, 5.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 304 */         PartPose.m_171423_(16.7187F, -13.0658F, -16.5F, 0.0F, 0.0F, -1.1694F));
/* 305 */     PartDefinition Body_r22 = Body.m_171599_("Body_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.0F, 5.3474F, -6.6572F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 306 */         PartPose.m_171423_(0.0F, -10.5F, 44.0F, 0.1309F, 0.0F, 0.0F));
/* 307 */     PartDefinition Body_r23 = Body.m_171599_("Body_r23", CubeListBuilder.m_171558_().m_171514_(168, 50).m_171488_(-1.0F, -8.7941F, -7.3296F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 308 */         PartPose.m_171423_(0.0F, -10.5F, 44.0F, 0.2618F, 0.0F, 0.0F));
/* 309 */     PartDefinition RL_F = partdefinition.m_171599_("RL_F", CubeListBuilder.m_171558_(), PartPose.m_171423_(-12.9F, -2.0F, -4.0F, -0.1309F, 0.0F, 0.0F));
/* 310 */     PartDefinition RL_F_r1 = RL_F.m_171599_("RL_F_r1", 
/* 311 */         CubeListBuilder.m_171558_().m_171514_(81, 190).m_171480_().m_171488_(-18.1F, -16.0F, -13.7F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(98, 77)
/* 312 */         .m_171488_(-14.6F, -2.98F, -17.7F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(98, 77).m_171488_(-10.6F, -2.98F, -17.7F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(98, 77)
/* 313 */         .m_171488_(-18.6F, -2.98F, -17.7F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(52, 142).m_171488_(-18.1F, -5.0F, -15.7F, 10.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 314 */         PartPose.m_171423_(12.9F, 26.0F, 4.0F, 0.1309F, 0.0F, 0.0F));
/* 315 */     PartDefinition bone3 = RL_F.m_171599_("bone3", CubeListBuilder.m_171558_(), PartPose.m_171423_(12.9F, 26.2F, -4.0F, -0.3927F, 0.0F, 0.0F));
/* 316 */     PartDefinition LeftLeg_r5 = bone3.m_171599_("LeftLeg_r5", 
/* 317 */         CubeListBuilder.m_171558_().m_171514_(175, 167).m_171480_().m_171488_(-18.0F, -7.1319F, -9.9241F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.15F)).m_171555_(false).m_171514_(206, 230).m_171480_()
/* 318 */         .m_171488_(-18.0F, 0.8681F, -9.9241F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.17F)).m_171555_(false).m_171514_(206, 230).m_171480_().m_171488_(-18.0F, 7.1681F, -9.9241F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.17F)).m_171555_(false)
/* 319 */         .m_171514_(206, 230).m_171480_().m_171488_(-13.45F, 7.9681F, -9.9241F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.17F)).m_171555_(false), 
/* 320 */         PartPose.m_171423_(-0.1F, -22.1102F, -6.1868F, 0.3491F, 0.0F, 0.0F));
/* 321 */     PartDefinition LeftLeg_r6 = bone3.m_171599_("LeftLeg_r6", 
/* 322 */         CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-18.0F, -6.3137F, -8.3781F, 10.0F, 18.0F, 10.0F, new CubeDeformation(0.1F)).m_171514_(216, 245)
/* 323 */         .m_171488_(-18.0F, 1.8863F, -8.3781F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.12F)).m_171514_(216, 245).m_171488_(-18.0F, 6.8863F, -8.3781F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.12F)), 
/* 324 */         PartPose.m_171423_(-0.1F, -22.1102F, -1.6868F, -0.3054F, 0.0F, 0.0F));
/* 325 */     PartDefinition LL_F = partdefinition.m_171599_("LL_F", CubeListBuilder.m_171558_(), PartPose.m_171423_(12.9F, -2.0F, -4.0F, -0.1309F, 0.0F, 0.0F));
/* 326 */     PartDefinition RL_F_r2 = LL_F.m_171599_("RL_F_r2", 
/* 327 */         CubeListBuilder.m_171558_().m_171514_(81, 190).m_171488_(8.1F, -16.0F, -13.7F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(98, 77).m_171480_().m_171488_(11.6F, -2.98F, -17.7F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 328 */         .m_171514_(98, 77).m_171480_().m_171488_(7.6F, -2.98F, -17.7F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(98, 77).m_171480_().m_171488_(15.6F, -2.98F, -17.7F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
/* 329 */         .m_171555_(false).m_171514_(52, 142).m_171480_().m_171488_(8.1F, -5.0F, -15.7F, 10.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 330 */         PartPose.m_171423_(-12.9F, 26.0F, 4.0F, 0.1309F, 0.0F, 0.0F));
/* 331 */     PartDefinition bone4 = LL_F.m_171599_("bone4", CubeListBuilder.m_171558_(), PartPose.m_171423_(-12.9F, 26.2F, -4.0F, -0.3927F, 0.0F, 0.0F));
/* 332 */     PartDefinition LeftLeg_r7 = bone4.m_171599_("LeftLeg_r7", 
/* 333 */         CubeListBuilder.m_171558_().m_171514_(175, 167).m_171488_(8.0F, -7.1319F, -9.9241F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.15F)).m_171514_(206, 230)
/* 334 */         .m_171488_(8.0F, 0.8681F, -9.9241F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.17F)).m_171514_(206, 230).m_171488_(8.0F, 7.1681F, -9.9241F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.17F)), 
/* 335 */         PartPose.m_171423_(0.1F, -22.1102F, -6.1868F, 0.3491F, 0.0F, 0.0F));
/* 336 */     PartDefinition LeftLeg_r8 = bone4.m_171599_("LeftLeg_r8", 
/* 337 */         CubeListBuilder.m_171558_().m_171514_(0, 170).m_171480_().m_171488_(8.0F, -6.3137F, -8.3781F, 10.0F, 18.0F, 10.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(216, 245).m_171480_()
/* 338 */         .m_171488_(8.0F, 1.8863F, -8.3781F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.12F)).m_171555_(false).m_171514_(216, 245).m_171480_().m_171488_(8.0F, 6.8863F, -8.3781F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.12F)).m_171555_(false), 
/* 339 */         PartPose.m_171423_(0.1F, -22.1102F, -1.6868F, -0.3054F, 0.0F, 0.0F));
/* 340 */     PartDefinition RL_B = partdefinition.m_171599_("RL_B", CubeListBuilder.m_171558_(), PartPose.m_171423_(14.6F, -2.0F, 22.8F, -0.1309F, 0.0F, 0.0F));
/* 341 */     PartDefinition RL_F_r3 = RL_B.m_171599_("RL_F_r3", 
/* 342 */         CubeListBuilder.m_171558_().m_171514_(81, 190).m_171488_(8.1F, -16.0F, -15.8F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(98, 77).m_171480_().m_171488_(11.6F, -2.98F, -19.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 343 */         .m_171514_(98, 77).m_171480_().m_171488_(7.6F, -2.98F, -19.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(98, 77).m_171480_().m_171488_(15.6F, -2.98F, -19.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
/* 344 */         .m_171555_(false).m_171514_(52, 142).m_171480_().m_171488_(8.1F, -5.0F, -17.8F, 10.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 345 */         PartPose.m_171423_(-12.9F, 26.0513F, 11.2168F, 0.1309F, 0.0F, 0.0F));
/* 346 */     PartDefinition bone6 = RL_B.m_171599_("bone6", CubeListBuilder.m_171558_(), PartPose.m_171423_(-12.9F, 26.2513F, 3.2168F, -0.3054F, 0.0F, 0.0F));
/* 347 */     PartDefinition LeftLeg_r4 = bone6.m_171599_("LeftLeg_r4", 
/* 348 */         CubeListBuilder.m_171558_().m_171514_(175, 167).m_171488_(8.0F, -13.4947F, -10.7779F, 10.0F, 22.0F, 10.0F, new CubeDeformation(0.15F)).m_171514_(196, 230)
/* 349 */         .m_171488_(8.0F, 7.5053F, -10.7779F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.17F)).m_171514_(196, 230).m_171488_(8.0F, 2.6053F, -10.7779F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.17F)), 
/* 350 */         PartPose.m_171423_(0.1F, -22.1102F, -6.1868F, 0.3491F, 0.0F, 0.0F));
/* 351 */     PartDefinition LeftLeg_r9 = bone6.m_171599_("LeftLeg_r9", 
/* 352 */         CubeListBuilder.m_171558_().m_171514_(24, 91).m_171480_().m_171488_(8.0F, -9.0817F, -9.2763F, 10.0F, 21.0F, 10.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(197, 245).m_171480_()
/* 353 */         .m_171488_(8.0F, 7.6183F, -9.2763F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.12F)).m_171555_(false).m_171514_(197, 245).m_171480_().m_171488_(8.0F, 3.7183F, -9.2763F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.12F)).m_171555_(false)
/* 354 */         .m_171514_(0, 170).m_171480_().m_171488_(8.0F, -9.0817F, -13.4763F, 10.0F, 14.0F, 10.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 355 */         PartPose.m_171423_(0.1F, -22.1102F, -1.6868F, -0.3054F, 0.0F, 0.0F));
/* 356 */     PartDefinition LL_B = partdefinition.m_171599_("LL_B", CubeListBuilder.m_171558_(), PartPose.m_171423_(-14.6F, -2.0F, 22.8F, -0.1309F, 0.0F, 0.0F));
/* 357 */     PartDefinition RL_F_r4 = LL_B.m_171599_("RL_F_r4", 
/* 358 */         CubeListBuilder.m_171558_().m_171514_(81, 190).m_171480_().m_171488_(-18.1F, -16.0F, -15.8F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(98, 77)
/* 359 */         .m_171488_(-14.6F, -2.98F, -19.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(98, 77).m_171488_(-10.6F, -2.98F, -19.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(98, 77)
/* 360 */         .m_171488_(-18.6F, -2.98F, -19.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(52, 142).m_171488_(-18.1F, -5.0F, -17.8F, 10.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 361 */         PartPose.m_171423_(12.9F, 24.9045F, 12.7147F, 0.1309F, 0.0F, 0.0F));
/* 362 */     PartDefinition bone5 = LL_B.m_171599_("bone5", CubeListBuilder.m_171558_(), PartPose.m_171423_(12.9F, 25.1045F, 4.7147F, -0.3054F, 0.0F, 0.0F));
/* 363 */     PartDefinition LeftLeg_r2 = bone5.m_171599_("LeftLeg_r2", 
/* 364 */         CubeListBuilder.m_171558_().m_171514_(175, 167).m_171480_().m_171488_(-18.0F, -13.4947F, -10.7779F, 10.0F, 22.0F, 10.0F, new CubeDeformation(0.15F)).m_171555_(false).m_171514_(196, 230).m_171480_()
/* 365 */         .m_171488_(-18.0F, 7.5053F, -10.7779F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.17F)).m_171555_(false).m_171514_(196, 230).m_171480_().m_171488_(-18.0F, 2.6053F, -10.7779F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.17F)).m_171555_(false), 
/* 366 */         PartPose.m_171423_(-0.1F, -22.1102F, -6.1868F, 0.3491F, 0.0F, 0.0F));
/* 367 */     PartDefinition LeftLeg_r3 = bone5.m_171599_("LeftLeg_r3", 
/* 368 */         CubeListBuilder.m_171558_().m_171514_(24, 91).m_171488_(-18.0F, -9.0817F, -9.2763F, 10.0F, 21.0F, 10.0F, new CubeDeformation(0.1F)).m_171514_(197, 245).m_171488_(-18.0F, 7.6183F, -9.2763F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.12F))
/* 369 */         .m_171514_(197, 245).m_171488_(-18.0F, 3.7183F, -9.2763F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.12F)).m_171514_(0, 170).m_171488_(-18.0F, -9.0817F, -13.4763F, 10.0F, 14.0F, 10.0F, new CubeDeformation(0.1F)), 
/* 370 */         PartPose.m_171423_(-0.1F, -22.1102F, -1.6868F, -0.3054F, 0.0F, 0.0F));
/* 371 */     return LayerDefinition.m_171565_(meshdefinition, 256, 256);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 376 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 377 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 378 */     this.RL_F.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 379 */     this.LL_F.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 380 */     this.RL_B.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 381 */     this.LL_B.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 385 */     this.LL_B.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 386 */     this.Head.f_104204_ = netHeadYaw / 57.295776F;
/* 387 */     this.Head.f_104203_ = headPitch / 57.295776F;
/* 388 */     this.LL_F.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 389 */     this.RL_F.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 390 */     this.RL_B.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelMaxElephant.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */