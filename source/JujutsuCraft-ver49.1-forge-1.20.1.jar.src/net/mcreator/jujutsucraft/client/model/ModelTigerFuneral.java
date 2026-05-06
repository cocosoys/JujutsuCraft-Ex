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
/*     */ public class ModelTigerFuneral<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_tiger_funeral"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart Body;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   public final ModelPart Tail;
/*     */   
/*     */   public ModelTigerFuneral(ModelPart root) {
/*  35 */     this.Head = root.m_171324_("Head");
/*  36 */     this.Body = root.m_171324_("Body");
/*  37 */     this.RightArm = root.m_171324_("RightArm");
/*  38 */     this.LeftArm = root.m_171324_("LeftArm");
/*  39 */     this.RightLeg = root.m_171324_("RightLeg");
/*  40 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*  41 */     this.Tail = root.m_171324_("Tail");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  45 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  46 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  47 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 2.0F, -18.0F));
/*  48 */     PartDefinition HeadMain_r1 = Head.m_171599_("HeadMain_r1", CubeListBuilder.m_171558_().m_171514_(18, 0).m_171488_(-3.3F, -1.5F, -1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  49 */         PartPose.m_171423_(0.4F, 1.7716F, -7.9971F, 0.2009F, 0.5148F, 0.0999F));
/*  50 */     PartDefinition HeadMain_r2 = Head.m_171599_("HeadMain_r2", CubeListBuilder.m_171558_().m_171514_(18, 0).m_171480_().m_171488_(1.3F, -1.5F, -1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  51 */         PartPose.m_171423_(-0.4F, 1.7716F, -7.9971F, 0.2009F, -0.5148F, -0.0999F));
/*  52 */     PartDefinition HeadMain_r3 = Head.m_171599_("HeadMain_r3", 
/*  53 */         CubeListBuilder.m_171558_().m_171514_(60, 0).m_171488_(-2.6F, -2.0F, -2.2F, 5.0F, 2.0F, 5.0F, new CubeDeformation(-0.99F)).m_171514_(22, 0).m_171488_(-1.5F, -1.0F, -2.2F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  54 */         PartPose.m_171423_(0.0F, 1.3086F, -8.272F, 0.9163F, 0.0F, 0.0F));
/*  55 */     PartDefinition HeadMain_r4 = Head.m_171599_("HeadMain_r4", 
/*  56 */         CubeListBuilder.m_171558_().m_171514_(58, 0).m_171488_(-1.0F, -0.3F, -8.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(1, 0).m_171488_(-2.0F, -1.2F, -8.0F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  57 */         PartPose.m_171423_(0.0F, 2.4032F, -2.9242F, 0.1745F, 0.0F, 0.0F));
/*  58 */     PartDefinition HeadMain_r5 = Head.m_171599_("HeadMain_r5", CubeListBuilder.m_171558_().m_171514_(24, 8).m_171488_(-2.3F, -1.5F, -2.2F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  59 */         PartPose.m_171423_(-0.8025F, 3.5832F, -7.8886F, 0.1886F, -0.3864F, -0.0718F));
/*  60 */     PartDefinition HeadMain_r6 = Head.m_171599_("HeadMain_r6", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-3.5F, -2.2F, -3.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(-1.9F)), 
/*  61 */         PartPose.m_171423_(-3.3308F, 5.0344F, -9.7616F, 0.3586F, -0.2635F, -0.6097F));
/*  62 */     PartDefinition HeadMain_r7 = Head.m_171599_("HeadMain_r7", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171488_(-3.5F, -2.0F, -3.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(-1.9F)), 
/*  63 */         PartPose.m_171423_(-3.1884F, 5.1996F, -9.2205F, 0.5641F, 0.2154F, -0.6277F));
/*  64 */     PartDefinition HeadMain_r8 = Head.m_171599_("HeadMain_r8", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171480_().m_171488_(-3.5F, -2.0F, -3.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(-1.9F)).m_171555_(false), 
/*  65 */         PartPose.m_171423_(3.1884F, 5.1996F, -9.2205F, 0.5641F, -0.2154F, 0.6277F));
/*  66 */     PartDefinition HeadMain_r9 = Head.m_171599_("HeadMain_r9", CubeListBuilder.m_171558_().m_171514_(0, 24).m_171480_().m_171488_(-3.5F, -2.2F, -3.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(-1.9F)).m_171555_(false), 
/*  67 */         PartPose.m_171423_(3.3308F, 5.0344F, -9.7616F, 0.3586F, 0.2635F, 0.6097F));
/*  68 */     PartDefinition HeadMain_r10 = Head.m_171599_("HeadMain_r10", CubeListBuilder.m_171558_().m_171514_(24, 8).m_171480_().m_171488_(0.0F, -1.5F, -2.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  69 */         PartPose.m_171423_(1.0031F, 3.6352F, -8.1836F, 0.1886F, 0.3864F, 0.0718F));
/*  70 */     PartDefinition HeadMain_r11 = Head.m_171599_("HeadMain_r11", CubeListBuilder.m_171558_().m_171514_(110, 110).m_171488_(-2.0F, -0.4F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/*  71 */         PartPose.m_171423_(0.0F, 5.6233F, -7.9413F, -0.1745F, 0.0F, -3.1416F));
/*  72 */     PartDefinition HeadMain_r12 = Head.m_171599_("HeadMain_r12", CubeListBuilder.m_171558_().m_171514_(124, 108).m_171488_(1.0F, -0.6034F, -0.5259F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.19F)), 
/*  73 */         PartPose.m_171423_(0.2F, 5.4257F, -9.8834F, -0.3491F, 0.0F, -3.1416F));
/*  74 */     PartDefinition HeadMain_r13 = Head.m_171599_("HeadMain_r13", CubeListBuilder.m_171558_().m_171514_(124, 108).m_171488_(1.0F, -1.3898F, -0.5776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.29F)), 
/*  75 */         PartPose.m_171423_(0.2F, 5.4257F, -9.8834F, -0.6109F, 0.0F, -3.1416F));
/*  76 */     PartDefinition HeadMain_r14 = Head.m_171599_("HeadMain_r14", CubeListBuilder.m_171558_().m_171514_(124, 108).m_171480_().m_171488_(-2.0F, -0.6034F, -0.5259F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.19F)).m_171555_(false), 
/*  77 */         PartPose.m_171423_(-0.2F, 5.4257F, -9.8834F, -0.3491F, 0.0F, -3.1416F));
/*  78 */     PartDefinition HeadMain_r15 = Head.m_171599_("HeadMain_r15", CubeListBuilder.m_171558_().m_171514_(124, 108).m_171480_().m_171488_(-2.0F, -1.3898F, -0.5776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.29F)).m_171555_(false), 
/*  79 */         PartPose.m_171423_(-0.2F, 5.4257F, -9.8834F, -0.6109F, 0.0F, -3.1416F));
/*  80 */     PartDefinition HeadMain_r16 = Head.m_171599_("HeadMain_r16", CubeListBuilder.m_171558_().m_171514_(0, 8).m_171488_(-4.0F, -4.2F, -5.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  81 */         PartPose.m_171423_(0.0F, 2.4032F, -2.4242F, 0.1745F, 0.0F, 0.0F));
/*  82 */     PartDefinition HeadMain_r17 = Head.m_171599_("HeadMain_r17", CubeListBuilder.m_171558_().m_171514_(36, 14).m_171488_(3.1471F, -1.5F, 2.6013F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), 
/*  83 */         PartPose.m_171423_(0.0F, 4.883F, -1.2113F, -0.3492F, 0.886F, -0.2749F));
/*  84 */     PartDefinition HeadMain_r18 = Head.m_171599_("HeadMain_r18", CubeListBuilder.m_171558_().m_171514_(36, 14).m_171480_().m_171488_(-3.1471F, -1.5F, 2.6013F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  85 */         PartPose.m_171423_(0.0F, 4.883F, -1.2113F, -0.3492F, -0.886F, 0.2749F));
/*  86 */     PartDefinition HeadMain_r19 = Head.m_171599_("HeadMain_r19", CubeListBuilder.m_171558_().m_171514_(36, 14).m_171480_().m_171488_(-0.6F, -1.5F, -1.2F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  87 */         PartPose.m_171423_(-4.0F, 5.276F, -5.4717F, 0.2009F, -0.5148F, -0.0999F));
/*  88 */     PartDefinition HeadMain_r20 = Head.m_171599_("HeadMain_r20", CubeListBuilder.m_171558_().m_171514_(36, 14).m_171480_().m_171488_(0.0F, -1.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  89 */         PartPose.m_171423_(-2.8696F, 7.983F, -3.7113F, -1.2889F, -0.8967F, -0.2226F));
/*  90 */     PartDefinition HeadMain_r21 = Head.m_171599_("HeadMain_r21", CubeListBuilder.m_171558_().m_171514_(36, 14).m_171480_().m_171488_(0.0F, -1.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  91 */         PartPose.m_171423_(-3.7696F, 6.583F, -4.5113F, -0.5162F, -0.5834F, -0.2307F));
/*  92 */     PartDefinition HeadMain_r22 = Head.m_171599_("HeadMain_r22", CubeListBuilder.m_171558_().m_171514_(36, 14).m_171488_(0.0F, -1.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), 
/*  93 */         PartPose.m_171423_(2.8696F, 7.983F, -3.7113F, -1.2889F, 0.8967F, 0.2226F));
/*  94 */     PartDefinition HeadMain_r23 = Head.m_171599_("HeadMain_r23", CubeListBuilder.m_171558_().m_171514_(36, 14).m_171488_(0.0F, -1.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), 
/*  95 */         PartPose.m_171423_(3.7696F, 6.583F, -4.5113F, -0.5162F, 0.5834F, 0.2307F));
/*  96 */     PartDefinition HeadMain_r24 = Head.m_171599_("HeadMain_r24", CubeListBuilder.m_171558_().m_171514_(36, 14).m_171488_(0.6F, -1.5F, -1.2F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), 
/*  97 */         PartPose.m_171423_(4.0F, 5.276F, -5.4717F, 0.2009F, 0.5148F, 0.0999F));
/*  98 */     PartDefinition HeadMain_r25 = Head.m_171599_("HeadMain_r25", CubeListBuilder.m_171558_().m_171514_(39, 0).m_171480_().m_171488_(-1.1F, -2.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  99 */         PartPose.m_171423_(-3.3167F, -0.792F, -4.0095F, -0.1821F, 0.4219F, -0.5208F));
/* 100 */     PartDefinition HeadMain_r26 = Head.m_171599_("HeadMain_r26", CubeListBuilder.m_171558_().m_171514_(39, 0).m_171488_(-1.9F, -2.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 101 */         PartPose.m_171423_(3.3167F, -0.792F, -4.0095F, -0.1821F, -0.4219F, 0.5208F));
/* 102 */     PartDefinition Head2 = Head.m_171599_("Head2", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 5.518F, -4.5102F, 0.2182F, 0.0F, 0.0F));
/* 103 */     PartDefinition HeadMain_r27 = Head2.m_171599_("HeadMain_r27", CubeListBuilder.m_171558_().m_171514_(110, 110).m_171488_(-2.0F, -2.0F, -2.5F, 4.0F, 2.0F, 5.0F, new CubeDeformation(-0.2F)).m_171514_(36, 8)
/* 104 */         .m_171488_(-2.0F, 0.9F, -2.5F, 4.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)).m_171514_(42, 0).m_171488_(-2.0F, -1.0F, -2.5F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 105 */         PartPose.m_171423_(0.0F, 0.9165F, -1.7727F, 0.7854F, 0.0F, 0.0F));
/* 106 */     PartDefinition HeadMain_r28 = Head2.m_171599_("HeadMain_r28", CubeListBuilder.m_171558_().m_171514_(124, 108).m_171480_().m_171488_(-0.5F, -0.6034F, -0.5259F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.19F)).m_171555_(false), 
/* 107 */         PartPose.m_171423_(-1.3F, 1.6077F, -3.8733F, 0.7854F, 0.3927F, 0.0F));
/* 108 */     PartDefinition HeadMain_r29 = Head2.m_171599_("HeadMain_r29", CubeListBuilder.m_171558_().m_171514_(124, 108).m_171480_().m_171488_(-0.5F, -1.3898F, -0.5776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.29F)).m_171555_(false), 
/* 109 */         PartPose.m_171423_(-1.3F, 1.6077F, -3.8733F, 0.5236F, 0.3927F, 0.0F));
/* 110 */     PartDefinition HeadMain_r30 = Head2.m_171599_("HeadMain_r30", CubeListBuilder.m_171558_().m_171514_(124, 108).m_171488_(-0.5F, -1.3898F, -0.5776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.29F)), 
/* 111 */         PartPose.m_171423_(1.3F, 1.6077F, -3.8733F, 0.5236F, -0.3491F, 0.0F));
/* 112 */     PartDefinition HeadMain_r31 = Head2.m_171599_("HeadMain_r31", CubeListBuilder.m_171558_().m_171514_(124, 108).m_171488_(-0.5F, -0.6034F, -0.5259F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.19F)), 
/* 113 */         PartPose.m_171423_(1.3F, 1.6077F, -3.8733F, 0.7854F, -0.3491F, 0.0F));
/* 114 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.1F, 1.6423F, 7.5809F));
/* 115 */     PartDefinition Body_r1 = Body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(0, 47).m_171488_(-3.5F, -4.2F, -6.3F, 7.0F, 8.0F, 9.0F, new CubeDeformation(0.2F)), 
/* 116 */         PartPose.m_171423_(-1.1F, 4.1328F, -20.6389F, -0.2618F, 0.0F, 0.0F));
/* 117 */     PartDefinition Body_r2 = Body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(0, 102).m_171488_(-5.5F, -7.5F, 3.3F, 11.0F, 10.0F, 15.0F, new CubeDeformation(-0.5F)), 
/* 118 */         PartPose.m_171423_(-1.1F, 6.4429F, -12.0196F, -0.0873F, 0.0F, 0.0F));
/* 119 */     PartDefinition Body_r3 = Body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(0, 102).m_171488_(-5.5F, -7.5F, -10.0F, 11.0F, 11.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 120 */         PartPose.m_171423_(-1.1F, 6.4429F, -12.0196F, 0.0873F, 0.0F, 0.0F));
/* 121 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_().m_171514_(109, 30).m_171480_().m_171488_(-0.9855F, 15.0549F, -1.7261F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 122 */         PartPose.m_171419_(-4.563F, 6.7037F, -11.2139F));
/* 123 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(112, 17).m_171480_().m_171488_(-1.5F, -4.5F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(0.5097F, 10.918F, 1.6757F, -0.1309F, 0.0F, 0.0F));
/* 125 */     PartDefinition RightArm_r2 = RightArm.m_171599_("RightArm_r2", CubeListBuilder.m_171558_().m_171514_(106, 0).m_171480_().m_171488_(-2.0F, -5.5F, -3.0F, 5.0F, 11.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 126 */         PartPose.m_171423_(0.3456F, 2.6213F, 0.7905F, 0.2182F, 0.0F, 0.0F));
/* 127 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_().m_171514_(109, 30).m_171488_(-3.0145F, 15.0549F, -1.7261F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.m_171419_(4.563F, 6.7037F, -11.2139F));
/* 128 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", CubeListBuilder.m_171558_().m_171514_(112, 17).m_171488_(-2.5F, -4.5F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(-0.01F)), 
/* 129 */         PartPose.m_171423_(-0.5097F, 10.918F, 1.6757F, -0.1309F, 0.0F, 0.0F));
/* 130 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", CubeListBuilder.m_171558_().m_171514_(106, 0).m_171488_(-3.0F, -5.5F, -3.0F, 5.0F, 11.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 131 */         PartPose.m_171423_(-0.3456F, 2.6213F, 0.7905F, 0.2182F, 0.0F, 0.0F));
/* 132 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_().m_171514_(106, 37).m_171480_().m_171488_(-1.4819F, -2.1936F, -3.3638F, 5.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(109, 30)
/* 133 */         .m_171480_().m_171488_(-0.8594F, 15.8459F, -2.415F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171419_(-4.2529F, 6.1541F, 11.3573F));
/* 134 */     PartDefinition RightLeg_r1 = RightLeg.m_171599_("RightLeg_r1", CubeListBuilder.m_171558_().m_171514_(88, 0).m_171480_().m_171488_(-2.0F, -2.4F, -2.5F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 135 */         PartPose.m_171423_(1.0169F, 9.008F, 0.0726F, 0.2618F, 0.0F, 0.0F));
/* 136 */     PartDefinition RightLeg_r2 = RightLeg.m_171599_("RightLeg_r2", CubeListBuilder.m_171558_().m_171514_(89, 10).m_171480_().m_171488_(-1.5F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.21F)).m_171555_(false), 
/* 137 */         PartPose.m_171423_(0.6406F, 13.5459F, 0.985F, -0.0873F, 0.0F, 0.0F));
/* 138 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", 
/* 139 */         CubeListBuilder.m_171558_().m_171514_(106, 37).m_171488_(-3.5181F, -2.1936F, -3.3638F, 5.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(109, 30).m_171488_(-3.1406F, 15.8459F, -2.415F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 140 */         PartPose.m_171419_(4.2529F, 6.1541F, 11.3573F));
/* 141 */     PartDefinition LeftLeg_r1 = LeftLeg.m_171599_("LeftLeg_r1", CubeListBuilder.m_171558_().m_171514_(88, 0).m_171488_(-2.0F, -2.4F, -2.5F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 142 */         PartPose.m_171423_(-1.0169F, 9.008F, 0.0726F, 0.2618F, 0.0F, 0.0F));
/* 143 */     PartDefinition LeftLeg_r2 = LeftLeg.m_171599_("LeftLeg_r2", CubeListBuilder.m_171558_().m_171514_(89, 10).m_171488_(-1.5F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.21F)), 
/* 144 */         PartPose.m_171423_(-1.6406F, 13.5459F, 0.985F, -0.0873F, 0.0F, 0.0F));
/* 145 */     PartDefinition Tail = partdefinition.m_171599_("Tail", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.2F, 4.5F, 14.38F));
/* 146 */     PartDefinition Tail_r1 = Tail.m_171599_("Tail_r1", CubeListBuilder.m_171558_().m_171514_(106, 117).m_171488_(-1.5F, -1.5F, -4.0F, 3.0F, 3.0F, 8.0F, new CubeDeformation(-0.2F)), 
/* 147 */         PartPose.m_171423_(0.2F, 4.554F, 14.4989F, 0.3927F, 0.0F, 0.0F));
/* 148 */     PartDefinition Tail_r2 = Tail.m_171599_("Tail_r2", CubeListBuilder.m_171558_().m_171514_(106, 117).m_171488_(-1.5F, -0.5583F, -4.3243F, 3.0F, 3.0F, 8.0F, new CubeDeformation(-0.1F)), 
/* 149 */         PartPose.m_171423_(0.2F, 4.2855F, 8.411F, -0.1745F, 0.0F, 0.0F));
/* 150 */     PartDefinition Tail_r3 = Tail.m_171599_("Tail_r3", CubeListBuilder.m_171558_().m_171514_(106, 117).m_171488_(-1.5F, 1.1727F, -10.5127F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 151 */         PartPose.m_171423_(0.2F, 4.2855F, 8.411F, -0.6981F, 0.0F, 0.0F));
/* 152 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 157 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 158 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 159 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 160 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 161 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 162 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 163 */     this.Tail.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 167 */     this.RightArm.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 168 */     this.LeftLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 169 */     this.Head.f_104204_ = netHeadYaw / 57.295776F;
/* 170 */     this.Head.f_104203_ = headPitch / 57.295776F;
/* 171 */     this.LeftArm.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 172 */     this.RightLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelTigerFuneral.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */