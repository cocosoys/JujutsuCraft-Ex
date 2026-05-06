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
/*     */ public class ModelWombProfusion<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_womb_profusion"), "main");
/*     */   public final ModelPart human;
/*     */   public final ModelPart humna_tree;
/*     */   public final ModelPart tree;
/*     */   public final ModelPart face;
/*     */   
/*     */   public ModelWombProfusion(ModelPart root) {
/*  31 */     this.human = root.m_171324_("human");
/*  32 */     this.humna_tree = root.m_171324_("humna_tree");
/*  33 */     this.tree = root.m_171324_("tree");
/*  34 */     this.face = root.m_171324_("face");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  38 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  39 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  40 */     PartDefinition human = partdefinition.m_171599_("human", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  41 */     PartDefinition human1 = human.m_171599_("human1", 
/*  42 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-4.0F, -22.0F, -19.65F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(5, 57).m_171488_(-5.5F, -19.0F, -19.65F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171514_(5, 57).m_171480_()
/*  43 */         .m_171488_(2.5F, -19.0F, -19.65F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(32, 48).m_171488_(-5.0F, -8.0F, -13.5257F, 10.0F, 9.0F, 6.0F, new CubeDeformation(0.2F)), 
/*  44 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
/*  45 */     PartDefinition human1_r1 = human1.m_171599_("human1_r1", CubeListBuilder.m_171558_().m_171514_(0, 64).m_171480_().m_171488_(-5.5187F, -2.0762F, -2.1673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(0, 72).m_171480_()
/*  46 */         .m_171488_(0.4813F, -2.5762F, -1.6673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171555_(false), PartPose.m_171423_(7.1812F, -11.6213F, -13.6878F, 0.0853F, 0.0987F, 1.4039F));
/*  47 */     PartDefinition human1_r2 = human1.m_171599_("human1_r2", CubeListBuilder.m_171558_().m_171514_(0, 72).m_171480_().m_171488_(-4.0F, -1.75F, -2.25F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 72).m_171480_()
/*  48 */         .m_171488_(-1.0F, -2.25F, -1.75F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false), PartPose.m_171423_(6.3301F, -9.4316F, -16.5206F, -0.5102F, -0.1648F, 1.2431F));
/*  49 */     PartDefinition human1_r3 = human1.m_171599_("human1_r3", CubeListBuilder.m_171558_().m_171514_(2, 64).m_171488_(-1.5F, -0.2F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  50 */         PartPose.m_171423_(3.3947F, -11.8199F, -18.4835F, -0.2058F, -1.1894F, -3.126F));
/*  51 */     PartDefinition human1_r4 = human1.m_171599_("human1_r4", 
/*  52 */         CubeListBuilder.m_171558_().m_171514_(0, 64).m_171488_(-1.4813F, -2.0762F, -2.1673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171514_(0, 72).m_171488_(-7.4813F, -2.5762F, -1.6673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)), 
/*  53 */         PartPose.m_171423_(-7.1812F, -11.6213F, -13.6878F, 0.0853F, -0.0987F, -1.4039F));
/*  54 */     PartDefinition human1_r5 = human1.m_171599_("human1_r5", 
/*  55 */         CubeListBuilder.m_171558_().m_171514_(0, 72).m_171488_(-3.0F, -1.75F, -2.25F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171514_(0, 72).m_171488_(-6.0F, -2.25F, -1.75F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)), 
/*  56 */         PartPose.m_171423_(-6.3301F, -9.4316F, -16.5206F, -0.5102F, 0.1648F, -1.2431F));
/*  57 */     PartDefinition human1_r6 = human1.m_171599_("human1_r6", CubeListBuilder.m_171558_().m_171514_(2, 64).m_171480_().m_171488_(-1.5F, -0.2F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  58 */         PartPose.m_171423_(-3.3947F, -11.8199F, -18.4835F, -0.2058F, 1.1894F, 3.126F));
/*  59 */     PartDefinition human1_r7 = human1.m_171599_("human1_r7", CubeListBuilder.m_171558_().m_171514_(2, 88).m_171480_().m_171488_(0.0F, 4.75F, -5.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(-2.5F, -5.9979F, -19.6395F, 0.0F, 0.3927F, 0.0F));
/*  61 */     PartDefinition human1_r8 = human1.m_171599_("human1_r8", CubeListBuilder.m_171558_().m_171514_(2, 88).m_171488_(-3.0F, 4.75F, -5.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  62 */         PartPose.m_171423_(2.5F, -5.9979F, -19.6395F, 0.0F, -0.3927F, 0.0F));
/*  63 */     PartDefinition human1_r9 = human1.m_171599_("human1_r9", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171480_().m_171488_(-2.5F, -6.0F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  64 */         PartPose.m_171423_(2.0F, -5.2967F, -18.6341F, -0.2256F, -0.2555F, 0.0579F));
/*  65 */     PartDefinition human1_r10 = human1.m_171599_("human1_r10", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171488_(-2.5F, -6.0F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  66 */         PartPose.m_171423_(-2.0F, -5.2967F, -18.6341F, -0.2256F, 0.2555F, -0.0579F));
/*  67 */     PartDefinition human1_r11 = human1.m_171599_("human1_r11", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171488_(-3.2F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  68 */         PartPose.m_171423_(-2.0F, -5.8457F, -14.6758F, 0.3927F, -0.0873F, 0.0F));
/*  69 */     PartDefinition human1_r12 = human1.m_171599_("human1_r12", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171480_().m_171488_(-2.8F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  70 */         PartPose.m_171423_(2.0F, -5.8457F, -14.6758F, 0.3927F, 0.0873F, 0.0F));
/*  71 */     PartDefinition human1_r13 = human1.m_171599_("human1_r13", CubeListBuilder.m_171558_().m_171514_(32, 48).m_171488_(-5.0F, -6.0761F, 0.6173F, 10.0F, 10.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  72 */         PartPose.m_171423_(0.0F, -9.0F, -14.9F, 0.3927F, 0.0F, 0.0F));
/*  73 */     PartDefinition human2 = human.m_171599_("human2", 
/*  74 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-4.0F, -22.0F, -19.65F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(5, 57).m_171488_(-5.5F, -19.0F, -19.65F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171514_(5, 57).m_171480_()
/*  75 */         .m_171488_(2.5F, -19.0F, -19.65F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(32, 48).m_171488_(-5.0F, -8.0F, -13.5257F, 10.0F, 9.0F, 6.0F, new CubeDeformation(0.2F)), 
/*  76 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, -0.7854F, 3.1416F));
/*  77 */     PartDefinition human2_r1 = human2.m_171599_("human2_r1", CubeListBuilder.m_171558_().m_171514_(0, 64).m_171480_().m_171488_(-5.5187F, -2.0762F, -2.1673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(0, 72).m_171480_()
/*  78 */         .m_171488_(0.4813F, -2.5762F, -1.6673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171555_(false), PartPose.m_171423_(7.1812F, -11.6213F, -13.6878F, 0.0853F, 0.0987F, 1.4039F));
/*  79 */     PartDefinition human2_r2 = human2.m_171599_("human2_r2", CubeListBuilder.m_171558_().m_171514_(0, 72).m_171480_().m_171488_(-4.0F, -1.75F, -2.25F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 72).m_171480_()
/*  80 */         .m_171488_(-1.0F, -2.25F, -1.75F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false), PartPose.m_171423_(6.3301F, -9.4316F, -16.5206F, -0.5102F, -0.1648F, 1.2431F));
/*  81 */     PartDefinition human2_r3 = human2.m_171599_("human2_r3", CubeListBuilder.m_171558_().m_171514_(2, 64).m_171488_(-1.5F, -0.2F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  82 */         PartPose.m_171423_(3.3947F, -11.8199F, -18.4835F, -0.2058F, -1.1894F, -3.126F));
/*  83 */     PartDefinition human2_r4 = human2.m_171599_("human2_r4", 
/*  84 */         CubeListBuilder.m_171558_().m_171514_(0, 64).m_171488_(-1.4813F, -2.0762F, -2.1673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171514_(0, 72).m_171488_(-7.4813F, -2.5762F, -1.6673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)), 
/*  85 */         PartPose.m_171423_(-7.1812F, -11.6213F, -13.6878F, 0.0853F, -0.0987F, -1.4039F));
/*  86 */     PartDefinition human2_r5 = human2.m_171599_("human2_r5", 
/*  87 */         CubeListBuilder.m_171558_().m_171514_(0, 72).m_171488_(-3.0F, -1.75F, -2.25F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171514_(0, 72).m_171488_(-6.0F, -2.25F, -1.75F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)), 
/*  88 */         PartPose.m_171423_(-6.3301F, -9.4316F, -16.5206F, -0.5102F, 0.1648F, -1.2431F));
/*  89 */     PartDefinition human2_r6 = human2.m_171599_("human2_r6", CubeListBuilder.m_171558_().m_171514_(2, 64).m_171480_().m_171488_(-1.5F, -0.2F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  90 */         PartPose.m_171423_(-3.3947F, -11.8199F, -18.4835F, -0.2058F, 1.1894F, 3.126F));
/*  91 */     PartDefinition human2_r7 = human2.m_171599_("human2_r7", CubeListBuilder.m_171558_().m_171514_(2, 88).m_171480_().m_171488_(0.0F, 4.75F, -5.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  92 */         PartPose.m_171423_(-2.5F, -5.9979F, -19.6395F, 0.0F, 0.3927F, 0.0F));
/*  93 */     PartDefinition human2_r8 = human2.m_171599_("human2_r8", CubeListBuilder.m_171558_().m_171514_(2, 88).m_171488_(-3.0F, 4.75F, -5.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  94 */         PartPose.m_171423_(2.5F, -5.9979F, -19.6395F, 0.0F, -0.3927F, 0.0F));
/*  95 */     PartDefinition human2_r9 = human2.m_171599_("human2_r9", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171480_().m_171488_(-2.5F, -6.0F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  96 */         PartPose.m_171423_(2.0F, -5.2967F, -18.6341F, -0.2256F, -0.2555F, 0.0579F));
/*  97 */     PartDefinition human2_r10 = human2.m_171599_("human2_r10", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171488_(-2.5F, -6.0F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  98 */         PartPose.m_171423_(-2.0F, -5.2967F, -18.6341F, -0.2256F, 0.2555F, -0.0579F));
/*  99 */     PartDefinition human2_r11 = human2.m_171599_("human2_r11", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171488_(-3.2F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 100 */         PartPose.m_171423_(-2.0F, -5.8457F, -14.6758F, 0.3927F, -0.0873F, 0.0F));
/* 101 */     PartDefinition human2_r12 = human2.m_171599_("human2_r12", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171480_().m_171488_(-2.8F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 102 */         PartPose.m_171423_(2.0F, -5.8457F, -14.6758F, 0.3927F, 0.0873F, 0.0F));
/* 103 */     PartDefinition human2_r13 = human2.m_171599_("human2_r13", CubeListBuilder.m_171558_().m_171514_(32, 48).m_171488_(-5.0F, -6.0761F, 0.6173F, 10.0F, 10.0F, 6.0F, new CubeDeformation(0.1F)), 
/* 104 */         PartPose.m_171423_(0.0F, -9.0F, -14.9F, 0.3927F, 0.0F, 0.0F));
/* 105 */     PartDefinition human3 = human.m_171599_("human3", 
/* 106 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-4.0F, -22.0F, -19.65F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(5, 57).m_171488_(-5.5F, -19.0F, -19.65F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171514_(5, 57).m_171480_()
/* 107 */         .m_171488_(2.5F, -19.0F, -19.65F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(32, 48).m_171488_(-5.0F, -8.0F, -13.5257F, 10.0F, 9.0F, 6.0F, new CubeDeformation(0.2F)), 
/* 108 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, 0.7854F, 3.1416F));
/* 109 */     PartDefinition human3_r1 = human3.m_171599_("human3_r1", CubeListBuilder.m_171558_().m_171514_(0, 64).m_171480_().m_171488_(-5.5187F, -2.0762F, -2.1673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(0, 72).m_171480_()
/* 110 */         .m_171488_(0.4813F, -2.5762F, -1.6673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171555_(false), PartPose.m_171423_(7.1812F, -11.6213F, -13.6878F, 0.0853F, 0.0987F, 1.4039F));
/* 111 */     PartDefinition human3_r2 = human3.m_171599_("human3_r2", CubeListBuilder.m_171558_().m_171514_(0, 72).m_171480_().m_171488_(-4.0F, -1.75F, -2.25F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 72).m_171480_()
/* 112 */         .m_171488_(-1.0F, -2.25F, -1.75F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false), PartPose.m_171423_(6.3301F, -9.4316F, -16.5206F, -0.5102F, -0.1648F, 1.2431F));
/* 113 */     PartDefinition human3_r3 = human3.m_171599_("human3_r3", CubeListBuilder.m_171558_().m_171514_(2, 64).m_171488_(-1.5F, -0.2F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 114 */         PartPose.m_171423_(3.3947F, -11.8199F, -18.4835F, -0.2058F, -1.1894F, -3.126F));
/* 115 */     PartDefinition human3_r4 = human3.m_171599_("human3_r4", 
/* 116 */         CubeListBuilder.m_171558_().m_171514_(0, 64).m_171488_(-1.4813F, -2.0762F, -2.1673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171514_(0, 72).m_171488_(-7.4813F, -2.5762F, -1.6673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)), 
/* 117 */         PartPose.m_171423_(-7.1812F, -11.6213F, -13.6878F, 0.0853F, -0.0987F, -1.4039F));
/* 118 */     PartDefinition human3_r5 = human3.m_171599_("human3_r5", 
/* 119 */         CubeListBuilder.m_171558_().m_171514_(0, 72).m_171488_(-3.0F, -1.75F, -2.25F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171514_(0, 72).m_171488_(-6.0F, -2.25F, -1.75F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)), 
/* 120 */         PartPose.m_171423_(-6.3301F, -9.4316F, -16.5206F, -0.5102F, 0.1648F, -1.2431F));
/* 121 */     PartDefinition human3_r6 = human3.m_171599_("human3_r6", CubeListBuilder.m_171558_().m_171514_(2, 64).m_171480_().m_171488_(-1.5F, -0.2F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 122 */         PartPose.m_171423_(-3.3947F, -11.8199F, -18.4835F, -0.2058F, 1.1894F, 3.126F));
/* 123 */     PartDefinition human3_r7 = human3.m_171599_("human3_r7", CubeListBuilder.m_171558_().m_171514_(2, 88).m_171480_().m_171488_(0.0F, 4.75F, -5.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(-2.5F, -5.9979F, -19.6395F, 0.0F, 0.3927F, 0.0F));
/* 125 */     PartDefinition human3_r8 = human3.m_171599_("human3_r8", CubeListBuilder.m_171558_().m_171514_(2, 88).m_171488_(-3.0F, 4.75F, -5.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 126 */         PartPose.m_171423_(2.5F, -5.9979F, -19.6395F, 0.0F, -0.3927F, 0.0F));
/* 127 */     PartDefinition human3_r9 = human3.m_171599_("human3_r9", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171480_().m_171488_(-2.5F, -6.0F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 128 */         PartPose.m_171423_(2.0F, -5.2967F, -18.6341F, -0.2256F, -0.2555F, 0.0579F));
/* 129 */     PartDefinition human3_r10 = human3.m_171599_("human3_r10", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171488_(-2.5F, -6.0F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 130 */         PartPose.m_171423_(-2.0F, -5.2967F, -18.6341F, -0.2256F, 0.2555F, -0.0579F));
/* 131 */     PartDefinition human3_r11 = human3.m_171599_("human3_r11", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171488_(-3.2F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 132 */         PartPose.m_171423_(-2.0F, -5.8457F, -14.6758F, 0.3927F, -0.0873F, 0.0F));
/* 133 */     PartDefinition human3_r12 = human3.m_171599_("human3_r12", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171480_().m_171488_(-2.8F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 134 */         PartPose.m_171423_(2.0F, -5.8457F, -14.6758F, 0.3927F, 0.0873F, 0.0F));
/* 135 */     PartDefinition human3_r13 = human3.m_171599_("human3_r13", CubeListBuilder.m_171558_().m_171514_(32, 48).m_171488_(-5.0F, -6.0761F, 0.6173F, 10.0F, 10.0F, 6.0F, new CubeDeformation(0.1F)), 
/* 136 */         PartPose.m_171423_(0.0F, -9.0F, -14.9F, 0.3927F, 0.0F, 0.0F));
/* 137 */     PartDefinition human4 = human.m_171599_("human4", 
/* 138 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-4.0F, -22.0F, -19.65F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(5, 57).m_171488_(-5.5F, -19.0F, -19.65F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171514_(5, 57).m_171480_()
/* 139 */         .m_171488_(2.5F, -19.0F, -19.65F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(32, 48).m_171488_(-5.0F, -8.0F, -13.5257F, 10.0F, 9.0F, 6.0F, new CubeDeformation(0.2F)), 
/* 140 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
/* 141 */     PartDefinition human4_r1 = human4.m_171599_("human4_r1", CubeListBuilder.m_171558_().m_171514_(0, 64).m_171480_().m_171488_(-5.5187F, -2.0762F, -2.1673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(0, 72).m_171480_()
/* 142 */         .m_171488_(0.4813F, -2.5762F, -1.6673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171555_(false), PartPose.m_171423_(7.1812F, -11.6213F, -13.6878F, 0.0853F, 0.0987F, 1.4039F));
/* 143 */     PartDefinition human4_r2 = human4.m_171599_("human4_r2", CubeListBuilder.m_171558_().m_171514_(0, 72).m_171480_().m_171488_(-4.0F, -1.75F, -2.25F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171555_(false).m_171514_(0, 72).m_171480_()
/* 144 */         .m_171488_(-1.0F, -2.25F, -1.75F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false), PartPose.m_171423_(6.3301F, -9.4316F, -16.5206F, -0.5102F, -0.1648F, 1.2431F));
/* 145 */     PartDefinition human4_r3 = human4.m_171599_("human4_r3", CubeListBuilder.m_171558_().m_171514_(2, 64).m_171488_(-1.5F, -0.2F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 146 */         PartPose.m_171423_(3.3947F, -11.8199F, -18.4835F, -0.2058F, -1.1894F, -3.126F));
/* 147 */     PartDefinition human4_r4 = human4.m_171599_("human4_r4", 
/* 148 */         CubeListBuilder.m_171558_().m_171514_(0, 64).m_171488_(-1.4813F, -2.0762F, -2.1673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)).m_171514_(0, 72).m_171488_(-7.4813F, -2.5762F, -1.6673F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)), 
/* 149 */         PartPose.m_171423_(-7.1812F, -11.6213F, -13.6878F, 0.0853F, -0.0987F, -1.4039F));
/* 150 */     PartDefinition human4_r5 = human4.m_171599_("human4_r5", 
/* 151 */         CubeListBuilder.m_171558_().m_171514_(0, 72).m_171488_(-3.0F, -1.75F, -2.25F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)).m_171514_(0, 72).m_171488_(-6.0F, -2.25F, -1.75F, 7.0F, 4.0F, 4.0F, new CubeDeformation(-0.25F)), 
/* 152 */         PartPose.m_171423_(-6.3301F, -9.4316F, -16.5206F, -0.5102F, 0.1648F, -1.2431F));
/* 153 */     PartDefinition human4_r6 = human4.m_171599_("human4_r6", CubeListBuilder.m_171558_().m_171514_(2, 64).m_171480_().m_171488_(-1.5F, -0.2F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 154 */         PartPose.m_171423_(-3.3947F, -11.8199F, -18.4835F, -0.2058F, 1.1894F, 3.126F));
/* 155 */     PartDefinition human4_r7 = human4.m_171599_("human4_r7", CubeListBuilder.m_171558_().m_171514_(2, 88).m_171480_().m_171488_(0.0F, 4.75F, -5.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 156 */         PartPose.m_171423_(-2.5F, -5.9979F, -19.6395F, 0.0F, 0.3927F, 0.0F));
/* 157 */     PartDefinition human4_r8 = human4.m_171599_("human4_r8", CubeListBuilder.m_171558_().m_171514_(2, 88).m_171488_(-3.0F, 4.75F, -5.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 158 */         PartPose.m_171423_(2.5F, -5.9979F, -19.6395F, 0.0F, -0.3927F, 0.0F));
/* 159 */     PartDefinition human4_r9 = human4.m_171599_("human4_r9", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171480_().m_171488_(-2.5F, -6.0F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 160 */         PartPose.m_171423_(2.0F, -5.2967F, -18.6341F, -0.2256F, -0.2555F, 0.0579F));
/* 161 */     PartDefinition human4_r10 = human4.m_171599_("human4_r10", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171488_(-2.5F, -6.0F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 162 */         PartPose.m_171423_(-2.0F, -5.2967F, -18.6341F, -0.2256F, 0.2555F, -0.0579F));
/* 163 */     PartDefinition human4_r11 = human4.m_171599_("human4_r11", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171488_(-3.2F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 164 */         PartPose.m_171423_(-2.0F, -5.8457F, -14.6758F, 0.3927F, -0.0873F, 0.0F));
/* 165 */     PartDefinition human4_r12 = human4.m_171599_("human4_r12", CubeListBuilder.m_171558_().m_171514_(0, 80).m_171480_().m_171488_(-2.8F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 166 */         PartPose.m_171423_(2.0F, -5.8457F, -14.6758F, 0.3927F, 0.0873F, 0.0F));
/* 167 */     PartDefinition human4_r13 = human4.m_171599_("human4_r13", CubeListBuilder.m_171558_().m_171514_(32, 48).m_171488_(-5.0F, -6.0761F, 0.6173F, 10.0F, 10.0F, 6.0F, new CubeDeformation(0.1F)), 
/* 168 */         PartPose.m_171423_(0.0F, -9.0F, -14.9F, 0.3927F, 0.0F, 0.0F));
/* 169 */     PartDefinition humna_tree = partdefinition.m_171599_("humna_tree", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 170 */     PartDefinition human_tree1 = humna_tree.m_171599_("human_tree1", CubeListBuilder.m_171558_().m_171514_(35, 48).m_171480_().m_171488_(-3.5F, -62.5976F, 14.241F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(22, 76).m_171480_()
/* 171 */         .m_171488_(-2.0F, -64.5976F, 15.241F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
/* 172 */     PartDefinition human_tree1_r1 = human_tree1.m_171599_("human_tree1_r1", CubeListBuilder.m_171558_().m_171514_(32, 48).m_171480_().m_171488_(-4.0F, -3.5F, -3.5F, 8.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 173 */         PartPose.m_171423_(0.0F, -56.0009F, 16.0969F, -2.6616F, 0.0F, 3.1416F));
/* 174 */     PartDefinition human_tree1_r2 = human_tree1.m_171599_("human_tree1_r2", CubeListBuilder.m_171558_().m_171514_(22, 70).m_171488_(-9.5F, -1.5F, -0.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)), 
/* 175 */         PartPose.m_171423_(-4.7136F, -61.3335F, 16.3515F, -0.2432F, -0.7074F, 0.1336F));
/* 176 */     PartDefinition human_tree1_r3 = human_tree1.m_171599_("human_tree1_r3", CubeListBuilder.m_171558_().m_171514_(22, 64).m_171488_(-3.5F, -1.5F, -1.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 177 */         PartPose.m_171423_(-4.7136F, -61.3335F, 16.3515F, -0.1851F, -0.4105F, 0.0329F));
/* 178 */     PartDefinition human_tree1_r4 = human_tree1.m_171599_("human_tree1_r4", CubeListBuilder.m_171558_().m_171514_(22, 70).m_171480_().m_171488_(2.5F, -1.5F, -0.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 179 */         PartPose.m_171423_(4.7136F, -61.3335F, 16.3515F, -0.2432F, 0.7074F, -0.1336F));
/* 180 */     PartDefinition human_tree1_r5 = human_tree1.m_171599_("human_tree1_r5", CubeListBuilder.m_171558_().m_171514_(22, 64).m_171480_().m_171488_(-3.5F, -1.5F, -1.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 181 */         PartPose.m_171423_(4.7136F, -61.3335F, 16.3515F, -0.1851F, 0.4105F, -0.0329F));
/* 182 */     PartDefinition human_tree1_r6 = human_tree1.m_171599_("human_tree1_r6", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-0.918F, -1.054F, -1.9047F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.3F)), 
/* 183 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -0.8422F, -0.6892F, 1.676F));
/* 184 */     PartDefinition human_tree1_r7 = human_tree1.m_171599_("human_tree1_r7", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171480_().m_171488_(0.0F, -8.0F, -8.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 185 */         PartPose.m_171423_(-2.8894F, -73.763F, 23.995F, -1.1203F, -0.7272F, 0.2887F));
/* 186 */     PartDefinition human_tree1_r8 = human_tree1.m_171599_("human_tree1_r8", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171480_().m_171488_(0.0F, -8.0F, -8.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 187 */         PartPose.m_171423_(-7.3867F, -79.641F, 30.7198F, -1.5433F, 0.8329F, -2.1868F));
/* 188 */     PartDefinition human_tree1_r9 = human_tree1.m_171599_("human_tree1_r9", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171480_().m_171488_(-1.5275F, -9.0294F, -2.452F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 189 */         PartPose.m_171423_(-0.4628F, -72.747F, 21.9268F, -0.9981F, 0.6845F, -1.5425F));
/* 190 */     PartDefinition human_tree1_r10 = human_tree1.m_171599_("human_tree1_r10", CubeListBuilder.m_171558_().m_171514_(35, 48).m_171480_().m_171488_(-3.5F, -5.3F, -5.1F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 191 */         PartPose.m_171423_(0.0F, -51.0446F, 12.7603F, -0.9599F, 0.0F, 0.0F));
/* 192 */     PartDefinition human_tree1_r11 = human_tree1.m_171599_("human_tree1_r11", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-1.0F, -7.0F, -4.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(-0.35F)), 
/* 193 */         PartPose.m_171423_(4.6248F, -74.4922F, 24.8275F, -1.5653F, -0.6845F, 1.5425F));
/* 194 */     PartDefinition human_tree1_r12 = human_tree1.m_171599_("human_tree1_r12", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-0.4725F, 0.8614F, -3.3897F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 195 */         PartPose.m_171423_(8.8698F, -76.2585F, 26.0095F, -0.5181F, -0.6845F, 1.5425F));
/* 196 */     PartDefinition human_tree1_r13 = human_tree1.m_171599_("human_tree1_r13", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0279F, -13.1932F, -7.9004F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)), 
/* 197 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -0.8943F, -0.6814F, 1.6206F));
/* 198 */     PartDefinition human_tree1_r14 = human_tree1.m_171599_("human_tree1_r14", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(-0.0989F, -3.1932F, -8.03F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)), 
/* 199 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -1.1515F, 0.8458F, -0.0783F));
/* 200 */     PartDefinition human_tree1_r15 = human_tree1.m_171599_("human_tree1_r15", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-1.0F, -3.0F, 0.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.25F)), 
/* 201 */         PartPose.m_171423_(0.0F, -68.4991F, 17.7809F, -0.3927F, 0.0F, 0.0F));
/* 202 */     PartDefinition human_tree2 = humna_tree.m_171599_("human_tree2", CubeListBuilder.m_171558_().m_171514_(35, 48).m_171480_().m_171488_(-3.5F, -62.5976F, 14.241F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(22, 76).m_171480_()
/* 203 */         .m_171488_(-2.0F, -64.5976F, 15.241F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
/* 204 */     PartDefinition human_tree2_r1 = human_tree2.m_171599_("human_tree2_r1", CubeListBuilder.m_171558_().m_171514_(32, 48).m_171480_().m_171488_(-4.0F, -3.5F, -3.5F, 8.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 205 */         PartPose.m_171423_(0.0F, -56.0009F, 16.0969F, -2.6616F, 0.0F, 3.1416F));
/* 206 */     PartDefinition human_tree2_r2 = human_tree2.m_171599_("human_tree2_r2", CubeListBuilder.m_171558_().m_171514_(22, 70).m_171488_(-9.5F, -1.5F, -0.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)), 
/* 207 */         PartPose.m_171423_(-4.7136F, -61.3335F, 16.3515F, -0.2432F, -0.7074F, 0.1336F));
/* 208 */     PartDefinition human_tree2_r3 = human_tree2.m_171599_("human_tree2_r3", CubeListBuilder.m_171558_().m_171514_(22, 64).m_171488_(-3.5F, -1.5F, -1.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 209 */         PartPose.m_171423_(-4.7136F, -61.3335F, 16.3515F, -0.1851F, -0.4105F, 0.0329F));
/* 210 */     PartDefinition human_tree2_r4 = human_tree2.m_171599_("human_tree2_r4", CubeListBuilder.m_171558_().m_171514_(22, 70).m_171480_().m_171488_(2.5F, -1.5F, -0.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 211 */         PartPose.m_171423_(4.7136F, -61.3335F, 16.3515F, -0.2432F, 0.7074F, -0.1336F));
/* 212 */     PartDefinition human_tree2_r5 = human_tree2.m_171599_("human_tree2_r5", CubeListBuilder.m_171558_().m_171514_(22, 64).m_171480_().m_171488_(-3.5F, -1.5F, -1.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 213 */         PartPose.m_171423_(4.7136F, -61.3335F, 16.3515F, -0.1851F, 0.4105F, -0.0329F));
/* 214 */     PartDefinition human_tree2_r6 = human_tree2.m_171599_("human_tree2_r6", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-0.918F, -1.054F, -1.9047F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.3F)), 
/* 215 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -0.8422F, -0.6892F, 1.676F));
/* 216 */     PartDefinition human_tree2_r7 = human_tree2.m_171599_("human_tree2_r7", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171480_().m_171488_(0.0F, -8.0F, -8.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 217 */         PartPose.m_171423_(-2.8894F, -73.763F, 23.995F, -1.1203F, -0.7272F, 0.2887F));
/* 218 */     PartDefinition human_tree2_r8 = human_tree2.m_171599_("human_tree2_r8", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171480_().m_171488_(0.0F, -8.0F, -8.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 219 */         PartPose.m_171423_(-7.3867F, -79.641F, 30.7198F, -1.5433F, 0.8329F, -2.1868F));
/* 220 */     PartDefinition human_tree2_r9 = human_tree2.m_171599_("human_tree2_r9", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171480_().m_171488_(-1.5275F, -9.0294F, -2.452F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 221 */         PartPose.m_171423_(-0.4628F, -72.747F, 21.9268F, -0.9981F, 0.6845F, -1.5425F));
/* 222 */     PartDefinition human_tree2_r10 = human_tree2.m_171599_("human_tree2_r10", CubeListBuilder.m_171558_().m_171514_(35, 48).m_171480_().m_171488_(-3.5F, -5.3F, -5.1F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 223 */         PartPose.m_171423_(0.0F, -51.0446F, 12.7603F, -0.9599F, 0.0F, 0.0F));
/* 224 */     PartDefinition human_tree2_r11 = human_tree2.m_171599_("human_tree2_r11", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-1.0F, -7.0F, -4.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(-0.35F)), 
/* 225 */         PartPose.m_171423_(4.6248F, -74.4922F, 24.8275F, -1.5653F, -0.6845F, 1.5425F));
/* 226 */     PartDefinition human_tree2_r12 = human_tree2.m_171599_("human_tree2_r12", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-0.4725F, 0.8614F, -3.3897F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 227 */         PartPose.m_171423_(8.8698F, -76.2585F, 26.0095F, -0.5181F, -0.6845F, 1.5425F));
/* 228 */     PartDefinition human_tree2_r13 = human_tree2.m_171599_("human_tree2_r13", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0279F, -13.1932F, -7.9004F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)), 
/* 229 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -0.8943F, -0.6814F, 1.6206F));
/* 230 */     PartDefinition human_tree2_r14 = human_tree2.m_171599_("human_tree2_r14", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(-0.0989F, -3.1932F, -8.03F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)), 
/* 231 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -1.1515F, 0.8458F, -0.0783F));
/* 232 */     PartDefinition human_tree2_r15 = human_tree2.m_171599_("human_tree2_r15", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-1.0F, -3.0F, 0.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.25F)), 
/* 233 */         PartPose.m_171423_(0.0F, -68.4991F, 17.7809F, -0.3927F, 0.0F, 0.0F));
/* 234 */     PartDefinition human_tree3 = humna_tree.m_171599_("human_tree3", CubeListBuilder.m_171558_().m_171514_(35, 48).m_171480_().m_171488_(-3.5F, -62.5976F, 14.241F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(22, 76).m_171480_()
/* 235 */         .m_171488_(-2.0F, -64.5976F, 15.241F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 236 */     PartDefinition human_tree3_r1 = human_tree3.m_171599_("human_tree3_r1", CubeListBuilder.m_171558_().m_171514_(32, 48).m_171480_().m_171488_(-4.0F, -3.5F, -3.5F, 8.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 237 */         PartPose.m_171423_(0.0F, -56.0009F, 16.0969F, -2.6616F, 0.0F, 3.1416F));
/* 238 */     PartDefinition human_tree3_r2 = human_tree3.m_171599_("human_tree3_r2", CubeListBuilder.m_171558_().m_171514_(22, 70).m_171488_(-9.5F, -1.5F, -0.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)), 
/* 239 */         PartPose.m_171423_(-4.7136F, -61.3335F, 16.3515F, -0.2432F, -0.7074F, 0.1336F));
/* 240 */     PartDefinition human_tree3_r3 = human_tree3.m_171599_("human_tree3_r3", CubeListBuilder.m_171558_().m_171514_(22, 64).m_171488_(-3.5F, -1.5F, -1.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 241 */         PartPose.m_171423_(-4.7136F, -61.3335F, 16.3515F, -0.1851F, -0.4105F, 0.0329F));
/* 242 */     PartDefinition human_tree3_r4 = human_tree3.m_171599_("human_tree3_r4", CubeListBuilder.m_171558_().m_171514_(22, 70).m_171480_().m_171488_(2.5F, -1.5F, -0.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 243 */         PartPose.m_171423_(4.7136F, -61.3335F, 16.3515F, -0.2432F, 0.7074F, -0.1336F));
/* 244 */     PartDefinition human_tree3_r5 = human_tree3.m_171599_("human_tree3_r5", CubeListBuilder.m_171558_().m_171514_(22, 64).m_171480_().m_171488_(-3.5F, -1.5F, -1.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 245 */         PartPose.m_171423_(4.7136F, -61.3335F, 16.3515F, -0.1851F, 0.4105F, -0.0329F));
/* 246 */     PartDefinition human_tree3_r6 = human_tree3.m_171599_("human_tree3_r6", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-0.918F, -1.054F, -1.9047F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.3F)), 
/* 247 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -0.8422F, -0.6892F, 1.676F));
/* 248 */     PartDefinition human_tree3_r7 = human_tree3.m_171599_("human_tree3_r7", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171480_().m_171488_(0.0F, -8.0F, -8.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 249 */         PartPose.m_171423_(-2.8894F, -73.763F, 23.995F, -1.1203F, -0.7272F, 0.2887F));
/* 250 */     PartDefinition human_tree3_r8 = human_tree3.m_171599_("human_tree3_r8", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171480_().m_171488_(0.0F, -8.0F, -8.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 251 */         PartPose.m_171423_(-7.3867F, -79.641F, 30.7198F, -1.5433F, 0.8329F, -2.1868F));
/* 252 */     PartDefinition human_tree3_r9 = human_tree3.m_171599_("human_tree3_r9", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171480_().m_171488_(-1.5275F, -9.0294F, -2.452F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 253 */         PartPose.m_171423_(-0.4628F, -72.747F, 21.9268F, -0.9981F, 0.6845F, -1.5425F));
/* 254 */     PartDefinition human_tree3_r10 = human_tree3.m_171599_("human_tree3_r10", CubeListBuilder.m_171558_().m_171514_(35, 48).m_171480_().m_171488_(-3.5F, -5.3F, -5.1F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 255 */         PartPose.m_171423_(0.0F, -51.0446F, 12.7603F, -0.9599F, 0.0F, 0.0F));
/* 256 */     PartDefinition human_tree3_r11 = human_tree3.m_171599_("human_tree3_r11", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-1.0F, -7.0F, -4.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(-0.35F)), 
/* 257 */         PartPose.m_171423_(4.6248F, -74.4922F, 24.8275F, -1.5653F, -0.6845F, 1.5425F));
/* 258 */     PartDefinition human_tree3_r12 = human_tree3.m_171599_("human_tree3_r12", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-0.4725F, 0.8614F, -3.3897F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 259 */         PartPose.m_171423_(8.8698F, -76.2585F, 26.0095F, -0.5181F, -0.6845F, 1.5425F));
/* 260 */     PartDefinition human_tree3_r13 = human_tree3.m_171599_("human_tree3_r13", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0279F, -13.1932F, -7.9004F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)), 
/* 261 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -0.8943F, -0.6814F, 1.6206F));
/* 262 */     PartDefinition human_tree3_r14 = human_tree3.m_171599_("human_tree3_r14", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(-0.0989F, -3.1932F, -8.03F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)), 
/* 263 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -1.1515F, 0.8458F, -0.0783F));
/* 264 */     PartDefinition human_tree3_r15 = human_tree3.m_171599_("human_tree3_r15", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-1.0F, -3.0F, 0.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.25F)), 
/* 265 */         PartPose.m_171423_(0.0F, -68.4991F, 17.7809F, -0.3927F, 0.0F, 0.0F));
/* 266 */     PartDefinition human_tree4 = humna_tree.m_171599_("human_tree4", CubeListBuilder.m_171558_().m_171514_(35, 48).m_171480_().m_171488_(-3.5F, -62.5976F, 14.241F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(22, 76).m_171480_()
/* 267 */         .m_171488_(-2.0F, -64.5976F, 15.241F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
/* 268 */     PartDefinition human_tree4_r1 = human_tree4.m_171599_("human_tree4_r1", CubeListBuilder.m_171558_().m_171514_(32, 48).m_171480_().m_171488_(-4.0F, -3.5F, -3.5F, 8.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 269 */         PartPose.m_171423_(0.0F, -56.0009F, 16.0969F, -2.6616F, 0.0F, 3.1416F));
/* 270 */     PartDefinition human_tree4_r2 = human_tree4.m_171599_("human_tree4_r2", CubeListBuilder.m_171558_().m_171514_(22, 70).m_171488_(-9.5F, -1.5F, -0.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)), 
/* 271 */         PartPose.m_171423_(-4.7136F, -61.3335F, 16.3515F, -0.2432F, -0.7074F, 0.1336F));
/* 272 */     PartDefinition human_tree4_r3 = human_tree4.m_171599_("human_tree4_r3", CubeListBuilder.m_171558_().m_171514_(22, 64).m_171488_(-3.5F, -1.5F, -1.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 273 */         PartPose.m_171423_(-4.7136F, -61.3335F, 16.3515F, -0.1851F, -0.4105F, 0.0329F));
/* 274 */     PartDefinition human_tree4_r4 = human_tree4.m_171599_("human_tree4_r4", CubeListBuilder.m_171558_().m_171514_(22, 70).m_171480_().m_171488_(2.5F, -1.5F, -0.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 275 */         PartPose.m_171423_(4.7136F, -61.3335F, 16.3515F, -0.2432F, 0.7074F, -0.1336F));
/* 276 */     PartDefinition human_tree4_r5 = human_tree4.m_171599_("human_tree4_r5", CubeListBuilder.m_171558_().m_171514_(22, 64).m_171480_().m_171488_(-3.5F, -1.5F, -1.5F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 277 */         PartPose.m_171423_(4.7136F, -61.3335F, 16.3515F, -0.1851F, 0.4105F, -0.0329F));
/* 278 */     PartDefinition human_tree4_r6 = human_tree4.m_171599_("human_tree4_r6", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-0.918F, -1.054F, -1.9047F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.3F)), 
/* 279 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -0.8422F, -0.6892F, 1.676F));
/* 280 */     PartDefinition human_tree4_r7 = human_tree4.m_171599_("human_tree4_r7", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171480_().m_171488_(0.0F, -8.0F, -8.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 281 */         PartPose.m_171423_(-2.8894F, -73.763F, 23.995F, -1.1203F, -0.7272F, 0.2887F));
/* 282 */     PartDefinition human_tree4_r8 = human_tree4.m_171599_("human_tree4_r8", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171480_().m_171488_(0.0F, -8.0F, -8.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 283 */         PartPose.m_171423_(-7.3867F, -79.641F, 30.7198F, -1.5433F, 0.8329F, -2.1868F));
/* 284 */     PartDefinition human_tree4_r9 = human_tree4.m_171599_("human_tree4_r9", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171480_().m_171488_(-1.5275F, -9.0294F, -2.452F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 285 */         PartPose.m_171423_(-0.4628F, -72.747F, 21.9268F, -0.9981F, 0.6845F, -1.5425F));
/* 286 */     PartDefinition human_tree4_r10 = human_tree4.m_171599_("human_tree4_r10", CubeListBuilder.m_171558_().m_171514_(35, 48).m_171480_().m_171488_(-3.5F, -5.3F, -5.1F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 287 */         PartPose.m_171423_(0.0F, -51.0446F, 12.7603F, -0.9599F, 0.0F, 0.0F));
/* 288 */     PartDefinition human_tree4_r11 = human_tree4.m_171599_("human_tree4_r11", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-1.0F, -7.0F, -4.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(-0.35F)), 
/* 289 */         PartPose.m_171423_(4.6248F, -74.4922F, 24.8275F, -1.5653F, -0.6845F, 1.5425F));
/* 290 */     PartDefinition human_tree4_r12 = human_tree4.m_171599_("human_tree4_r12", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-0.4725F, 0.8614F, -3.3897F, 2.0F, 12.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 291 */         PartPose.m_171423_(8.8698F, -76.2585F, 26.0095F, -0.5181F, -0.6845F, 1.5425F));
/* 292 */     PartDefinition human_tree4_r13 = human_tree4.m_171599_("human_tree4_r13", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0279F, -13.1932F, -7.9004F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)), 
/* 293 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -0.8943F, -0.6814F, 1.6206F));
/* 294 */     PartDefinition human_tree4_r14 = human_tree4.m_171599_("human_tree4_r14", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(-0.0989F, -3.1932F, -8.03F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.1F)), 
/* 295 */         PartPose.m_171423_(16.145F, -79.0296F, 30.9237F, -1.1515F, 0.8458F, -0.0783F));
/* 296 */     PartDefinition human_tree4_r15 = human_tree4.m_171599_("human_tree4_r15", CubeListBuilder.m_171558_().m_171514_(65, 1).m_171488_(-1.0F, -3.0F, 0.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.25F)), 
/* 297 */         PartPose.m_171423_(0.0F, -68.4991F, 17.7809F, -0.3927F, 0.0F, 0.0F));
/* 298 */     PartDefinition tree = partdefinition.m_171599_("tree", 
/* 299 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -32.0F, -7.0F, 14.0F, 16.0F, 14.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-7.0F, -16.0F, -7.0F, 14.0F, 16.0F, 14.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 300 */         .m_171488_(-7.0F, -48.5F, -7.0F, 14.0F, 16.0F, 14.0F, new CubeDeformation(1.0F)).m_171514_(0, 0).m_171488_(-7.0F, -67.0F, -7.0F, 14.0F, 16.0F, 14.0F, new CubeDeformation(2.0F)).m_171514_(0, 0)
/* 301 */         .m_171488_(-7.0F, -84.5F, -7.0F, 14.0F, 16.0F, 14.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-7.0F, -100.5F, -7.0F, 14.0F, 16.0F, 14.0F, new CubeDeformation(1.0F)).m_171514_(0, 0)
/* 302 */         .m_171488_(-7.0F, -119.5F, -7.0F, 14.0F, 16.0F, 14.0F, new CubeDeformation(2.0F)).m_171514_(0, 0).m_171488_(-7.0F, -139.5F, -7.0F, 14.0F, 16.0F, 14.0F, new CubeDeformation(2.0F)), 
/* 303 */         PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 304 */     PartDefinition tree_r1 = tree.m_171599_("tree_r1", CubeListBuilder.m_171558_().m_171514_(64, 80).m_171480_().m_171488_(-18.3349F, -25.9006F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 305 */         PartPose.m_171423_(0.0F, -55.5F, 0.0F, 2.4279F, -0.3614F, -1.9584F));
/* 306 */     PartDefinition tree_r2 = tree.m_171599_("tree_r2", CubeListBuilder.m_171558_().m_171514_(64, 80).m_171488_(2.3349F, -25.9006F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 307 */         PartPose.m_171423_(0.0F, -55.5F, 0.0F, -2.4279F, -0.3614F, 1.9584F));
/* 308 */     PartDefinition tree_r3 = tree.m_171599_("tree_r3", CubeListBuilder.m_171558_().m_171514_(64, 80).m_171480_().m_171488_(-18.3349F, -25.9006F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 309 */         PartPose.m_171423_(0.0F, -55.5F, 0.0F, 0.7137F, -0.3614F, -1.1832F));
/* 310 */     PartDefinition tree_r4 = tree.m_171599_("tree_r4", CubeListBuilder.m_171558_().m_171514_(64, 80).m_171488_(2.3349F, -25.9006F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 311 */         PartPose.m_171423_(0.0F, -55.5F, 0.0F, -0.7137F, -0.3614F, 1.1832F));
/* 312 */     PartDefinition tree_r5 = tree.m_171599_("tree_r5", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0F, -16.0F, -47.0F, 0.0F, 32.0F, 32.0F, new CubeDeformation(0.1F)), 
/* 313 */         PartPose.m_171423_(0.0F, -104.0F, 0.0F, -3.1416F, 1.1781F, 3.1416F));
/*     */     
/* 315 */     PartDefinition tree_r6 = tree.m_171599_("tree_r6", 
/* 316 */         CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0F, -16.0F, -47.0F, 0.0F, 32.0F, 32.0F, new CubeDeformation(0.1F)).m_171514_(64, 96).m_171480_()
/* 317 */         .m_171488_(-47.0F, -20.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(64, 96).m_171488_(15.0F, 0.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 318 */         PartPose.m_171423_(0.0F, -120.0F, 0.0F, 0.0F, -1.1781F, 0.0F));
/* 319 */     PartDefinition tree_r7 = tree.m_171599_("tree_r7", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0F, -16.0F, -47.0F, 0.0F, 32.0F, 32.0F, new CubeDeformation(0.1F)), 
/* 320 */         PartPose.m_171423_(0.0F, -104.0F, 0.0F, -3.1416F, 0.3927F, 3.1416F));
/*     */     
/* 322 */     PartDefinition tree_r8 = tree.m_171599_("tree_r8", 
/* 323 */         CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0F, -22.0F, -47.0F, 0.0F, 32.0F, 32.0F, new CubeDeformation(0.1F)).m_171514_(64, 96).m_171480_()
/* 324 */         .m_171488_(-47.0F, -20.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(64, 96).m_171488_(15.0F, 0.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 325 */         PartPose.m_171423_(0.0F, -120.0F, 0.0F, 0.0F, -0.3927F, 0.0F));
/* 326 */     PartDefinition tree_r9 = tree.m_171599_("tree_r9", CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0F, -16.0F, -47.0F, 0.0F, 32.0F, 32.0F, new CubeDeformation(0.1F)), 
/* 327 */         PartPose.m_171423_(0.0F, -129.0F, 0.0F, -3.1416F, 0.7854F, 3.1416F));
/*     */     
/* 329 */     PartDefinition tree_r10 = tree.m_171599_("tree_r10", 
/* 330 */         CubeListBuilder.m_171558_().m_171514_(64, 64).m_171488_(0.0F, -5.0F, -47.0F, 0.0F, 32.0F, 32.0F, new CubeDeformation(0.1F)).m_171514_(64, 96).m_171480_()
/* 331 */         .m_171488_(-47.0F, -5.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(64, 96).m_171488_(15.0F, -32.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 332 */         PartPose.m_171423_(0.0F, -113.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
/* 333 */     PartDefinition face = partdefinition.m_171599_("face", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 334 */     PartDefinition face1 = face.m_171599_("face1", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.2364F, -48.5F, -0.3478F));
/* 335 */     PartDefinition face_r1 = face1.m_171599_("face_r1", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, 0.8938F, -4.432F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 336 */         PartPose.m_171423_(-0.2364F, 24.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 337 */     PartDefinition face_r2 = face1.m_171599_("face_r2", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, -6.9886F, -2.7385F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 338 */         PartPose.m_171423_(-0.2364F, 23.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 339 */     PartDefinition face_r3 = face1.m_171599_("face_r3", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-8.0021F, -4.0862F, -3.9858F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 340 */         PartPose.m_171423_(0.2636F, 24.1258F, -6.6102F, 0.0873F, 0.3927F, 0.0F));
/* 341 */     PartDefinition face_r4 = face1.m_171599_("face_r4", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -1.0977F, -4.2472F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 342 */         PartPose.m_171423_(-0.7364F, 24.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 343 */     PartDefinition face_r5 = face1.m_171599_("face_r5", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -9.0672F, -3.55F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 344 */         PartPose.m_171423_(-0.7364F, 23.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 345 */     PartDefinition face_r6 = face1.m_171599_("face_r6", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-8.0021F, -4.0862F, -3.9858F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 346 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -1.1781F, 0.0F));
/* 347 */     PartDefinition face_r7 = face1.m_171599_("face_r7", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, -6.9886F, -2.7385F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 348 */         PartPose.m_171423_(6.2216F, 23.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 349 */     PartDefinition face_r8 = face1.m_171599_("face_r8", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, 0.8938F, -4.432F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 350 */         PartPose.m_171423_(6.2216F, 24.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 351 */     PartDefinition face_r9 = face1.m_171599_("face_r9", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -9.0672F, -3.55F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 352 */         PartPose.m_171423_(7.2216F, 23.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 353 */     PartDefinition face_r10 = face1.m_171599_("face_r10", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -1.0977F, -4.2472F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 354 */         PartPose.m_171423_(7.2216F, 24.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 355 */     PartDefinition face_r11 = face1.m_171599_("face_r11", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-8.0021F, -4.0862F, -3.9858F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 356 */         PartPose.m_171423_(-7.1944F, 24.1258F, -0.1522F, -3.0543F, 1.1781F, 3.1416F));
/* 357 */     PartDefinition face_r12 = face1.m_171599_("face_r12", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, -6.9886F, -2.7385F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 358 */         PartPose.m_171423_(-6.6944F, 23.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 359 */     PartDefinition face_r13 = face1.m_171599_("face_r13", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, 0.8938F, -4.432F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 360 */         PartPose.m_171423_(-6.6944F, 24.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 361 */     PartDefinition face_r14 = face1.m_171599_("face_r14", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -9.0672F, -3.55F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 362 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 363 */     PartDefinition face_r15 = face1.m_171599_("face_r15", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -1.0977F, -4.2472F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 364 */         PartPose.m_171423_(-7.6944F, 24.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 365 */     PartDefinition face_r16 = face1.m_171599_("face_r16", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -9.0672F, -3.55F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 366 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 367 */     PartDefinition face_r17 = face1.m_171599_("face_r17", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -1.0977F, -4.2472F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 368 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 369 */     PartDefinition face_r18 = face1.m_171599_("face_r18", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-8.0021F, -4.0862F, -3.9858F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 370 */         PartPose.m_171423_(-0.7364F, 24.1258F, 6.8058F, -3.0543F, -0.3927F, 3.1416F));
/* 371 */     PartDefinition face_r19 = face1.m_171599_("face_r19", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, -6.9886F, -2.7385F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 372 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 373 */     PartDefinition face_r20 = face1.m_171599_("face_r20", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, 0.8938F, -4.432F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 374 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 375 */     PartDefinition face2 = face.m_171599_("face2", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.2364F, -66.5F, -0.3478F, 0.0F, -0.3054F, 0.0F));
/* 376 */     PartDefinition face_r21 = face2.m_171599_("face_r21", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, 0.312F, -11.0826F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 377 */         PartPose.m_171423_(-0.2364F, 24.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 378 */     PartDefinition face_r22 = face2.m_171599_("face_r22", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-11.9409F, 4.987F, -3.541F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 379 */         PartPose.m_171423_(-2.3413F, 20.1258F, -12.7862F, 0.0873F, 0.7418F, 0.0F));
/* 380 */     PartDefinition face_r23 = face2.m_171599_("face_r23", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, -7.5704F, -9.3891F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 381 */         PartPose.m_171423_(-0.2364F, 23.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 382 */     PartDefinition face_r24 = face2.m_171599_("face_r24", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 383 */         PartPose.m_171423_(0.2636F, 24.1258F, -6.6102F, 0.0873F, 0.3927F, 0.0F));
/* 384 */     PartDefinition face_r25 = face2.m_171599_("face_r25", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-0.9653F, -1.6771F, -10.8698F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 385 */         PartPose.m_171423_(-0.7364F, 24.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 386 */     PartDefinition face_r26 = face2.m_171599_("face_r26", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-0.9653F, -9.6466F, -10.1726F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 387 */         PartPose.m_171423_(-0.7364F, 23.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 388 */     PartDefinition face_r27 = face2.m_171599_("face_r27", 
/* 389 */         CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-0.3755F, 3.289F, -0.0029F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)).m_171514_(104, 14).m_171488_(-2.113F, -6.9483F, -2.2785F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 390 */         PartPose.m_171423_(-9.1797F, 23.1258F, 11.2804F, -3.0543F, 0.7854F, 3.1416F));
/* 391 */     PartDefinition face_r28 = face2.m_171599_("face_r28", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-2.1566F, -3.9532F, -2.4647F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 392 */         PartPose.m_171423_(9.8985F, 32.1701F, 7.5183F, 0.0873F, -2.2689F, 0.0F));
/* 393 */     PartDefinition face_r29 = face2.m_171599_("face_r29", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(0.791F, 3.9795F, -15.5653F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 394 */         PartPose.m_171423_(-0.2364F, 23.1258F, 0.3478F, 0.0873F, -1.4835F, 0.0F));
/* 395 */     PartDefinition face_r30 = face2.m_171599_("face_r30", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-3.5508F, -4.2575F, -17.9253F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 396 */         PartPose.m_171423_(-0.2364F, 23.1258F, 0.3478F, 0.0873F, -1.9635F, 0.0F));
/* 397 */     PartDefinition face_r31 = face2.m_171599_("face_r31", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-5.5914F, 3.3288F, -11.021F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 398 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -0.6981F, 0.0F));
/* 399 */     PartDefinition face_r32 = face2.m_171599_("face_r32", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 400 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -1.1781F, 0.0F));
/* 401 */     PartDefinition face_r33 = face2.m_171599_("face_r33", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, -7.5704F, -9.3891F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 402 */         PartPose.m_171423_(6.2216F, 23.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 403 */     PartDefinition face_r34 = face2.m_171599_("face_r34", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, 0.312F, -11.0826F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 404 */         PartPose.m_171423_(6.2216F, 24.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 405 */     PartDefinition face_r35 = face2.m_171599_("face_r35", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.2576F, -1.7395F, -5.8468F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(104, 14).m_171480_()
/* 406 */         .m_171488_(-1.2576F, -8.7129F, -5.2367F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(5.2628F, 22.6693F, -9.2488F, -3.0543F, -2.138F, -3.1416F));
/* 407 */     PartDefinition face_r36 = face2.m_171599_("face_r36", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(5.3128F, -9.5369F, -8.9183F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 408 */         PartPose.m_171423_(7.2216F, 23.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 409 */     PartDefinition face_r37 = face2.m_171599_("face_r37", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(5.3128F, -1.5673F, -9.6155F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 410 */         PartPose.m_171423_(7.2216F, 24.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 411 */     PartDefinition face_r38 = face2.m_171599_("face_r38", 
/* 412 */         CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -12.6636F, -10.2354F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 413 */         PartPose.m_171423_(-7.1944F, 24.1258F, -0.1522F, -3.0543F, 1.1781F, 3.1416F));
/* 414 */     PartDefinition face_r39 = face2.m_171599_("face_r39", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, -7.5704F, -9.3891F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 415 */         PartPose.m_171423_(-6.6944F, 23.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 416 */     PartDefinition face_r40 = face2.m_171599_("face_r40", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, 0.312F, -11.0826F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 417 */         PartPose.m_171423_(-6.6944F, 24.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 418 */     PartDefinition face_r41 = face2.m_171599_("face_r41", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-0.2228F, -7.8718F, -12.8337F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 419 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 0.5236F, 0.0F));
/* 420 */     PartDefinition face_r42 = face2.m_171599_("face_r42", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -9.5238F, -8.7691F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 421 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 422 */     PartDefinition face_r43 = face2.m_171599_("face_r43", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -1.5543F, -9.4664F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 423 */         PartPose.m_171423_(-7.6944F, 24.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 424 */     PartDefinition face_r44 = face2.m_171599_("face_r44", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -9.5238F, -8.7691F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 425 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 426 */     PartDefinition face_r45 = face2.m_171599_("face_r45", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -1.5543F, -9.4664F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 427 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 428 */     PartDefinition face_r46 = face2.m_171599_("face_r46", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 429 */         PartPose.m_171423_(-0.7364F, 24.1258F, 6.8058F, -3.0543F, -0.3927F, 3.1416F));
/* 430 */     PartDefinition face_r47 = face2.m_171599_("face_r47", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-4.8042F, -7.4873F, -8.4391F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 431 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 432 */     PartDefinition face_r48 = face2.m_171599_("face_r48", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-4.8558F, 0.6707F, -6.9827F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 433 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 434 */     PartDefinition face3 = face.m_171599_("face3", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.2364F, -84.5F, -0.3478F, 0.0F, -0.6109F, 0.0F));
/* 435 */     PartDefinition face_r49 = face3.m_171599_("face_r49", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.9021F, 0.6445F, -7.2822F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 436 */         PartPose.m_171423_(-0.2364F, 24.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 437 */     PartDefinition face_r50 = face3.m_171599_("face_r50", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.3007F, -7.0717F, -4.6886F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 438 */         PartPose.m_171423_(-0.2364F, 23.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 439 */     PartDefinition face_r51 = face3.m_171599_("face_r51", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.8278F, -4.2599F, -5.9706F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 440 */         PartPose.m_171423_(0.2636F, 24.1258F, -6.6102F, 0.0873F, 0.3927F, 0.0F));
/* 441 */     PartDefinition face_r52 = face3.m_171599_("face_r52", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(1.6058F, -1.41F, -7.8173F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 442 */         PartPose.m_171423_(-0.7364F, 24.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 443 */     PartDefinition face_r53 = face3.m_171599_("face_r53", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.2486F, -9.3128F, -6.3569F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 444 */         PartPose.m_171423_(-0.7364F, 23.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 445 */     PartDefinition face_r54 = face3.m_171599_("face_r54", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.8278F, -4.2599F, -5.9706F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 446 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -1.1781F, 0.0F));
/* 447 */     PartDefinition face_r55 = face3.m_171599_("face_r55", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-4.5551F, -7.1286F, -4.3391F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 448 */         PartPose.m_171423_(6.2216F, 23.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 449 */     PartDefinition face_r56 = face3.m_171599_("face_r56", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.9021F, 0.6445F, -7.2822F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 450 */         PartPose.m_171423_(6.2216F, 24.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 451 */     PartDefinition face_r57 = face3.m_171599_("face_r57", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.8914F, -9.246F, -5.5938F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 452 */         PartPose.m_171423_(7.2216F, 23.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 453 */     PartDefinition face_r58 = face3.m_171599_("face_r58", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.2486F, -1.3432F, -7.0542F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 454 */         PartPose.m_171423_(7.2216F, 24.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 455 */     PartDefinition face_r59 = face3.m_171599_("face_r59", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.8278F, -4.2599F, -5.9706F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 456 */         PartPose.m_171423_(-7.1944F, 24.1258F, -0.1522F, -3.0543F, 1.1781F, 3.1416F));
/* 457 */     PartDefinition face_r60 = face3.m_171599_("face_r60", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.6014F, -7.1548F, -4.6387F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 458 */         PartPose.m_171423_(-6.6944F, 23.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 459 */     PartDefinition face_r61 = face3.m_171599_("face_r61", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.9021F, 0.6445F, -7.2822F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 460 */         PartPose.m_171423_(-6.6944F, 24.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 461 */     PartDefinition face_r62 = face3.m_171599_("face_r62", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(1.4826F, -9.2568F, -5.7166F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 462 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 463 */     PartDefinition face_r63 = face3.m_171599_("face_r63", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(1.4826F, -1.2872F, -6.4138F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 464 */         PartPose.m_171423_(-7.6944F, 24.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 465 */     PartDefinition face_r64 = face3.m_171599_("face_r64", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(0.8398F, -9.3235F, -6.4797F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 466 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 467 */     PartDefinition face_r65 = face3.m_171599_("face_r65", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(1.4826F, -1.2872F, -6.4138F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 468 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 469 */     PartDefinition face_r66 = face3.m_171599_("face_r66", 
/* 470 */         CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.8278F, 4.7059F, -6.755F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(104, 14).m_171488_(-7.8278F, -4.2599F, -5.9706F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 471 */         PartPose.m_171423_(-0.7364F, 24.1258F, 6.8058F, -3.0543F, -0.3927F, 3.1416F));
/* 472 */     PartDefinition face_r67 = face3.m_171599_("face_r67", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.3007F, -7.0717F, -3.6886F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 473 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 474 */     PartDefinition face_r68 = face3.m_171599_("face_r68", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.6014F, 0.7276F, -6.3321F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 475 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 476 */     PartDefinition face4 = face.m_171599_("face4", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.2364F, -101.5F, -0.3478F));
/* 477 */     PartDefinition face_r69 = face4.m_171599_("face_r69", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, 0.8938F, -4.432F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 478 */         PartPose.m_171423_(-0.2364F, 24.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 479 */     PartDefinition face_r70 = face4.m_171599_("face_r70", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, -6.9886F, -2.7385F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 480 */         PartPose.m_171423_(-0.2364F, 23.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 481 */     PartDefinition face_r71 = face4.m_171599_("face_r71", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-8.0021F, -4.0862F, -3.9858F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 482 */         PartPose.m_171423_(0.2636F, 24.1258F, -6.6102F, 0.0873F, 0.3927F, 0.0F));
/* 483 */     PartDefinition face_r72 = face4.m_171599_("face_r72", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -1.0977F, -4.2472F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 484 */         PartPose.m_171423_(-0.7364F, 24.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 485 */     PartDefinition face_r73 = face4.m_171599_("face_r73", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -9.0672F, -3.55F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 486 */         PartPose.m_171423_(-0.7364F, 23.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 487 */     PartDefinition face_r74 = face4.m_171599_("face_r74", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-8.0021F, -4.0862F, -3.9858F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 488 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -1.1781F, 0.0F));
/* 489 */     PartDefinition face_r75 = face4.m_171599_("face_r75", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, -6.9886F, -2.7385F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 490 */         PartPose.m_171423_(6.2216F, 23.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 491 */     PartDefinition face_r76 = face4.m_171599_("face_r76", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, 0.8938F, -4.432F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 492 */         PartPose.m_171423_(6.2216F, 24.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 493 */     PartDefinition face_r77 = face4.m_171599_("face_r77", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -9.0672F, -3.55F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 494 */         PartPose.m_171423_(7.2216F, 23.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 495 */     PartDefinition face_r78 = face4.m_171599_("face_r78", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -1.0977F, -4.2472F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 496 */         PartPose.m_171423_(7.2216F, 24.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 497 */     PartDefinition face_r79 = face4.m_171599_("face_r79", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-8.0021F, -4.0862F, -3.9858F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 498 */         PartPose.m_171423_(-7.1944F, 24.1258F, -0.1522F, -3.0543F, 1.1781F, 3.1416F));
/* 499 */     PartDefinition face_r80 = face4.m_171599_("face_r80", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, -6.9886F, -2.7385F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 500 */         PartPose.m_171423_(-6.6944F, 23.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 501 */     PartDefinition face_r81 = face4.m_171599_("face_r81", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, 0.8938F, -4.432F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 502 */         PartPose.m_171423_(-6.6944F, 24.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 503 */     PartDefinition face_r82 = face4.m_171599_("face_r82", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -9.0672F, -3.55F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 504 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 505 */     PartDefinition face_r83 = face4.m_171599_("face_r83", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -1.0977F, -4.2472F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 506 */         PartPose.m_171423_(-7.6944F, 24.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 507 */     PartDefinition face_r84 = face4.m_171599_("face_r84", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -9.0672F, -3.55F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 508 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 509 */     PartDefinition face_r85 = face4.m_171599_("face_r85", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.0021F, -1.0977F, -4.2472F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 510 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 511 */     PartDefinition face_r86 = face4.m_171599_("face_r86", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-8.0021F, -4.0862F, -3.9858F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 512 */         PartPose.m_171423_(-0.7364F, 24.1258F, 6.8058F, -3.0543F, -0.3927F, 3.1416F));
/* 513 */     PartDefinition face_r87 = face4.m_171599_("face_r87", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, -6.9886F, -2.7385F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 514 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 515 */     PartDefinition face_r88 = face4.m_171599_("face_r88", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, 0.8938F, -4.432F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 516 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 517 */     PartDefinition face5 = face.m_171599_("face5", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.2364F, -119.5F, -0.3478F, 0.0F, -0.3054F, 0.0F));
/* 518 */     PartDefinition face_r89 = face5.m_171599_("face_r89", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, 0.312F, -11.0826F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 519 */         PartPose.m_171423_(-0.2364F, 24.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 520 */     PartDefinition face_r90 = face5.m_171599_("face_r90", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-11.9409F, 4.987F, -3.541F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 521 */         PartPose.m_171423_(-2.3413F, 20.1258F, -12.7862F, 0.0873F, 0.7418F, 0.0F));
/* 522 */     PartDefinition face_r91 = face5.m_171599_("face_r91", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, -7.5704F, -9.3891F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 523 */         PartPose.m_171423_(-0.2364F, 23.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 524 */     PartDefinition face_r92 = face5.m_171599_("face_r92", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 525 */         PartPose.m_171423_(0.2636F, 24.1258F, -6.6102F, 0.0873F, 0.3927F, 0.0F));
/* 526 */     PartDefinition face_r93 = face5.m_171599_("face_r93", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-0.9653F, -1.6771F, -10.8698F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 527 */         PartPose.m_171423_(-0.7364F, 24.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 528 */     PartDefinition face_r94 = face5.m_171599_("face_r94", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-0.9653F, -9.6466F, -10.1726F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 529 */         PartPose.m_171423_(-0.7364F, 23.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 530 */     PartDefinition face_r95 = face5.m_171599_("face_r95", 
/* 531 */         CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-0.3755F, 3.289F, -0.0029F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)).m_171514_(104, 14).m_171488_(-2.113F, -6.9483F, -2.2785F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 532 */         PartPose.m_171423_(-9.1797F, 23.1258F, 11.2804F, -3.0543F, 0.7854F, 3.1416F));
/* 533 */     PartDefinition face_r96 = face5.m_171599_("face_r96", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-2.1566F, -3.9532F, -2.4647F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 534 */         PartPose.m_171423_(9.8985F, 32.1701F, 7.5183F, 0.0873F, -2.2689F, 0.0F));
/* 535 */     PartDefinition face_r97 = face5.m_171599_("face_r97", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(0.791F, 3.9795F, -15.5653F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 536 */         PartPose.m_171423_(-0.2364F, 23.1258F, 0.3478F, 0.0873F, -1.4835F, 0.0F));
/* 537 */     PartDefinition face_r98 = face5.m_171599_("face_r98", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-3.5508F, -4.2575F, -17.9253F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 538 */         PartPose.m_171423_(-0.2364F, 23.1258F, 0.3478F, 0.0873F, -1.9635F, 0.0F));
/* 539 */     PartDefinition face_r99 = face5.m_171599_("face_r99", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-5.5914F, 3.3288F, -11.021F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 540 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -0.6981F, 0.0F));
/* 541 */     PartDefinition face_r100 = face5.m_171599_("face_r100", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 542 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -1.1781F, 0.0F));
/* 543 */     PartDefinition face_r101 = face5.m_171599_("face_r101", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, -7.5704F, -9.3891F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 544 */         PartPose.m_171423_(6.2216F, 23.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 545 */     PartDefinition face_r102 = face5.m_171599_("face_r102", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, 0.312F, -11.0826F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 546 */         PartPose.m_171423_(6.2216F, 24.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 547 */     PartDefinition face_r103 = face5.m_171599_("face_r103", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.2576F, -1.7395F, -5.8468F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(104, 14).m_171480_()
/* 548 */         .m_171488_(-1.2576F, -8.7129F, -5.2367F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(5.2628F, 22.6693F, -9.2488F, -3.0543F, -2.138F, -3.1416F));
/* 549 */     PartDefinition face_r104 = face5.m_171599_("face_r104", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(5.3128F, -9.5369F, -8.9183F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 550 */         PartPose.m_171423_(7.2216F, 23.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 551 */     PartDefinition face_r105 = face5.m_171599_("face_r105", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(5.3128F, -1.5673F, -9.6155F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 552 */         PartPose.m_171423_(7.2216F, 24.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 553 */     PartDefinition face_r106 = face5.m_171599_("face_r106", 
/* 554 */         CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -12.6636F, -10.2354F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 555 */         PartPose.m_171423_(-7.1944F, 24.1258F, -0.1522F, -3.0543F, 1.1781F, 3.1416F));
/* 556 */     PartDefinition face_r107 = face5.m_171599_("face_r107", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, -7.5704F, -9.3891F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 557 */         PartPose.m_171423_(-6.6944F, 23.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 558 */     PartDefinition face_r108 = face5.m_171599_("face_r108", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, 0.312F, -11.0826F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 559 */         PartPose.m_171423_(-6.6944F, 24.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 560 */     PartDefinition face_r109 = face5.m_171599_("face_r109", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-0.2228F, -7.8718F, -12.8337F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 561 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 0.5236F, 0.0F));
/* 562 */     PartDefinition face_r110 = face5.m_171599_("face_r110", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -9.5238F, -8.7691F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 563 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 564 */     PartDefinition face_r111 = face5.m_171599_("face_r111", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -1.5543F, -9.4664F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 565 */         PartPose.m_171423_(-7.6944F, 24.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 566 */     PartDefinition face_r112 = face5.m_171599_("face_r112", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -9.5238F, -8.7691F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 567 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 568 */     PartDefinition face_r113 = face5.m_171599_("face_r113", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -1.5543F, -9.4664F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 569 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 570 */     PartDefinition face_r114 = face5.m_171599_("face_r114", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 571 */         PartPose.m_171423_(-0.7364F, 24.1258F, 6.8058F, -3.0543F, -0.3927F, 3.1416F));
/* 572 */     PartDefinition face_r115 = face5.m_171599_("face_r115", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-4.8042F, -7.4873F, -8.4391F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 573 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 574 */     PartDefinition face_r116 = face5.m_171599_("face_r116", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-4.8558F, 0.6707F, -6.9827F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 575 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 576 */     PartDefinition face6 = face.m_171599_("face6", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.2364F, -138.5F, -0.3478F, 0.0F, -1.0908F, 0.0F));
/* 577 */     PartDefinition face_r117 = face6.m_171599_("face_r117", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, 0.312F, -11.0826F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 578 */         PartPose.m_171423_(-0.2364F, 24.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 579 */     PartDefinition face_r118 = face6.m_171599_("face_r118", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-11.9409F, 4.987F, -3.541F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 580 */         PartPose.m_171423_(-2.3413F, 20.1258F, -12.7862F, 0.0873F, 0.7418F, 0.0F));
/* 581 */     PartDefinition face_r119 = face6.m_171599_("face_r119", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, -7.5704F, -9.3891F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 582 */         PartPose.m_171423_(-0.2364F, 23.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 583 */     PartDefinition face_r120 = face6.m_171599_("face_r120", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 584 */         PartPose.m_171423_(0.2636F, 24.1258F, -6.6102F, 0.0873F, 0.3927F, 0.0F));
/* 585 */     PartDefinition face_r121 = face6.m_171599_("face_r121", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-0.9653F, -1.6771F, -10.8698F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 586 */         PartPose.m_171423_(-0.7364F, 24.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 587 */     PartDefinition face_r122 = face6.m_171599_("face_r122", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-0.9653F, -9.6466F, -10.1726F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 588 */         PartPose.m_171423_(-0.7364F, 23.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 589 */     PartDefinition face_r123 = face6.m_171599_("face_r123", 
/* 590 */         CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-0.3755F, 3.289F, -0.0029F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)).m_171514_(104, 14).m_171488_(-2.113F, -6.9483F, -2.2785F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 591 */         PartPose.m_171423_(-9.1797F, 23.1258F, 11.2804F, -3.0543F, 0.7854F, 3.1416F));
/* 592 */     PartDefinition face_r124 = face6.m_171599_("face_r124", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-2.1566F, -3.9532F, -2.4647F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 593 */         PartPose.m_171423_(9.8985F, 32.1701F, 7.5183F, 0.0873F, -2.2689F, 0.0F));
/* 594 */     PartDefinition face_r125 = face6.m_171599_("face_r125", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(0.791F, 3.9795F, -15.5653F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 595 */         PartPose.m_171423_(-0.2364F, 23.1258F, 0.3478F, 0.0873F, -1.4835F, 0.0F));
/* 596 */     PartDefinition face_r126 = face6.m_171599_("face_r126", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-3.5508F, -4.2575F, -17.9253F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 597 */         PartPose.m_171423_(-0.2364F, 23.1258F, 0.3478F, 0.0873F, -1.9635F, 0.0F));
/* 598 */     PartDefinition face_r127 = face6.m_171599_("face_r127", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-5.5914F, 3.3288F, -11.021F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 599 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -0.6981F, 0.0F));
/* 600 */     PartDefinition face_r128 = face6.m_171599_("face_r128", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 601 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -1.1781F, 0.0F));
/* 602 */     PartDefinition face_r129 = face6.m_171599_("face_r129", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, -7.5704F, -9.3891F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 603 */         PartPose.m_171423_(6.2216F, 23.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 604 */     PartDefinition face_r130 = face6.m_171599_("face_r130", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, 0.312F, -11.0826F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 605 */         PartPose.m_171423_(6.2216F, 24.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 606 */     PartDefinition face_r131 = face6.m_171599_("face_r131", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.2576F, -1.7395F, -5.8468F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(104, 14).m_171480_()
/* 607 */         .m_171488_(-1.2576F, -8.7129F, -5.2367F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(5.2628F, 22.6693F, -9.2488F, -3.0543F, -2.138F, -3.1416F));
/* 608 */     PartDefinition face_r132 = face6.m_171599_("face_r132", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(5.3128F, -9.5369F, -8.9183F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 609 */         PartPose.m_171423_(7.2216F, 23.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 610 */     PartDefinition face_r133 = face6.m_171599_("face_r133", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(5.3128F, -1.5673F, -9.6155F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 611 */         PartPose.m_171423_(7.2216F, 24.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 612 */     PartDefinition face_r134 = face6.m_171599_("face_r134", 
/* 613 */         CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -12.6636F, -10.2354F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 614 */         PartPose.m_171423_(-7.1944F, 24.1258F, -0.1522F, -3.0543F, 1.1781F, 3.1416F));
/* 615 */     PartDefinition face_r135 = face6.m_171599_("face_r135", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, -7.5704F, -9.3891F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 616 */         PartPose.m_171423_(-6.6944F, 23.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 617 */     PartDefinition face_r136 = face6.m_171599_("face_r136", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-5.1049F, 0.312F, -11.0826F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 618 */         PartPose.m_171423_(-6.6944F, 24.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 619 */     PartDefinition face_r137 = face6.m_171599_("face_r137", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-0.2228F, -7.8718F, -12.8337F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 620 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 0.5236F, 0.0F));
/* 621 */     PartDefinition face_r138 = face6.m_171599_("face_r138", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -9.5238F, -8.7691F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 622 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 623 */     PartDefinition face_r139 = face6.m_171599_("face_r139", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -1.5543F, -9.4664F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 624 */         PartPose.m_171423_(-7.6944F, 24.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 625 */     PartDefinition face_r140 = face6.m_171599_("face_r140", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -9.5238F, -8.7691F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 626 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 627 */     PartDefinition face_r141 = face6.m_171599_("face_r141", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(-1.0886F, -1.5543F, -9.4664F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 628 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 629 */     PartDefinition face_r142 = face6.m_171599_("face_r142", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.392F, -4.694F, -10.9326F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 630 */         PartPose.m_171423_(-0.7364F, 24.1258F, 6.8058F, -3.0543F, -0.3927F, 3.1416F));
/* 631 */     PartDefinition face_r143 = face6.m_171599_("face_r143", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-4.8042F, -7.4873F, -8.4391F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 632 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 633 */     PartDefinition face_r144 = face6.m_171599_("face_r144", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-4.8558F, 0.6707F, -6.9827F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 634 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 635 */     PartDefinition face7 = face.m_171599_("face7", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.2364F, -155.5F, -0.3478F, 0.0F, 0.3927F, 0.0F));
/* 636 */     PartDefinition face_r145 = face7.m_171599_("face_r145", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.9021F, 0.6445F, -7.2822F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 637 */         PartPose.m_171423_(-0.2364F, 24.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 638 */     PartDefinition face_r146 = face7.m_171599_("face_r146", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.3007F, -7.0717F, -3.6886F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 639 */         PartPose.m_171423_(-0.2364F, 23.1258F, -6.1102F, 0.0873F, 0.0F, 0.0F));
/* 640 */     PartDefinition face_r147 = face7.m_171599_("face_r147", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.8278F, -4.2599F, -5.9706F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 641 */         PartPose.m_171423_(0.2636F, 24.1258F, -6.6102F, 0.0873F, 0.3927F, 0.0F));
/* 642 */     PartDefinition face_r148 = face7.m_171599_("face_r148", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(1.6058F, -1.41F, -7.8173F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 643 */         PartPose.m_171423_(-0.7364F, 24.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 644 */     PartDefinition face_r149 = face7.m_171599_("face_r149", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.2486F, -9.3128F, -6.3569F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 645 */         PartPose.m_171423_(-0.7364F, 23.1258F, -6.1102F, 0.0873F, -0.3927F, 0.0F));
/* 646 */     PartDefinition face_r150 = face7.m_171599_("face_r150", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.8278F, -4.2599F, -5.9706F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 647 */         PartPose.m_171423_(7.2216F, 24.1258F, 0.8478F, 0.0873F, -1.1781F, 0.0F));
/* 648 */     PartDefinition face_r151 = face7.m_171599_("face_r151", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-4.5551F, -7.1286F, -4.3391F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 649 */         PartPose.m_171423_(6.2216F, 23.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 650 */     PartDefinition face_r152 = face7.m_171599_("face_r152", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.9021F, 0.6445F, -7.2822F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 651 */         PartPose.m_171423_(6.2216F, 24.1258F, 0.3478F, 0.0F, -1.5708F, 0.0873F));
/* 652 */     PartDefinition face_r153 = face7.m_171599_("face_r153", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.8914F, -9.246F, -5.5938F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 653 */         PartPose.m_171423_(7.2216F, 23.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 654 */     PartDefinition face_r154 = face7.m_171599_("face_r154", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(2.2486F, -1.3432F, -7.0542F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 655 */         PartPose.m_171423_(7.2216F, 24.1258F, -0.1522F, -3.0543F, -1.1781F, -3.1416F));
/* 656 */     PartDefinition face_r155 = face7.m_171599_("face_r155", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.8278F, -4.2599F, -5.9706F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 657 */         PartPose.m_171423_(-7.1944F, 24.1258F, -0.1522F, -3.0543F, 1.1781F, 3.1416F));
/* 658 */     PartDefinition face_r156 = face7.m_171599_("face_r156", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.6014F, -7.1548F, -4.6387F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 659 */         PartPose.m_171423_(-6.6944F, 23.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 660 */     PartDefinition face_r157 = face7.m_171599_("face_r157", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.9021F, 0.6445F, -7.2822F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 661 */         PartPose.m_171423_(-6.6944F, 24.1258F, 0.3478F, 0.0F, 1.5708F, -0.0873F));
/* 662 */     PartDefinition face_r158 = face7.m_171599_("face_r158", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(1.4826F, -9.2568F, -5.7166F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 663 */         PartPose.m_171423_(-7.6944F, 23.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 664 */     PartDefinition face_r159 = face7.m_171599_("face_r159", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(1.4826F, -1.2872F, -6.4138F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 665 */         PartPose.m_171423_(-7.6944F, 24.1258F, 0.3478F, 0.0873F, 1.1781F, 0.0F));
/* 666 */     PartDefinition face_r160 = face7.m_171599_("face_r160", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(0.8398F, -9.3235F, -6.4797F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 667 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 668 */     PartDefinition face_r161 = face7.m_171599_("face_r161", CubeListBuilder.m_171558_().m_171514_(104, 14).m_171480_().m_171488_(1.4826F, -1.2872F, -6.4138F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 669 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.3927F, -3.1416F));
/* 670 */     PartDefinition face_r162 = face7.m_171599_("face_r162", 
/* 671 */         CubeListBuilder.m_171558_().m_171514_(104, 14).m_171488_(-7.8278F, 4.7059F, -6.755F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(104, 14).m_171488_(-7.8278F, -4.2599F, -5.9706F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 672 */         PartPose.m_171423_(-0.7364F, 24.1258F, 6.8058F, -3.0543F, -0.3927F, 3.1416F));
/* 673 */     PartDefinition face_r163 = face7.m_171599_("face_r163", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.3007F, -7.0717F, -3.6886F, 6.0F, 8.0F, 6.0F, new CubeDeformation(1.0F)), 
/* 674 */         PartPose.m_171423_(-0.2364F, 23.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 675 */     PartDefinition face_r164 = face7.m_171599_("face_r164", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.6014F, 0.7276F, -6.3321F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 676 */         PartPose.m_171423_(-0.2364F, 24.1258F, 6.8058F, -3.0543F, 0.0F, 3.1416F));
/* 677 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 682 */     this.human.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 683 */     this.humna_tree.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 684 */     this.tree.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 685 */     this.face.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelWombProfusion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */