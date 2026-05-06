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
/*     */ public class Modelcursedspirit3_5<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_5"), "main");
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart Mouth;
/*     */   public final ModelPart BodyMain;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   
/*     */   public Modelcursedspirit3_5(ModelPart root) {
/*  34 */     this.RightArm = root.m_171324_("RightArm");
/*  35 */     this.LeftArm = root.m_171324_("LeftArm");
/*  36 */     this.Mouth = root.m_171324_("Mouth");
/*  37 */     this.BodyMain = root.m_171324_("BodyMain");
/*  38 */     this.RightLeg = root.m_171324_("RightLeg");
/*  39 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  43 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  44 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  45 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-22.533F, -40.7585F, -0.2559F));
/*  46 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", 
/*  47 */         CubeListBuilder.m_171558_().m_171514_(73, 347).m_171488_(-7.8955F, -47.4189F, 14.8459F, 16.0F, 24.0F, 17.0F, new CubeDeformation(-1.56F)).m_171514_(362, 58).m_171488_(-7.9237F, -20.0013F, 14.5035F, 16.0F, 20.0F, 17.0F, new CubeDeformation(-1.52F))
/*  48 */         .m_171514_(0, 363).m_171488_(-8.0369F, -27.3908F, 14.6258F, 16.0F, 20.0F, 17.0F, new CubeDeformation(-0.84F)).m_171514_(250, 347).m_171488_(-8.0934F, -56.0704F, 14.6334F, 16.0F, 24.0F, 17.0F, new CubeDeformation(0.68F)), 
/*  49 */         PartPose.m_171423_(-23.0F, 41.0F, -14.0F, 0.2182F, 0.0F, 0.5672F));
/*  50 */     PartDefinition RightArm_r2 = RightArm.m_171599_("RightArm_r2", 
/*  51 */         CubeListBuilder.m_171558_().m_171514_(0, 406).m_171488_(-9.9284F, 3.5527F, -34.7681F, 10.0F, 10.0F, 13.0F, new CubeDeformation(-0.52F)).m_171514_(45, 388).m_171488_(-10.1809F, 2.7763F, -31.6548F, 10.0F, 10.0F, 21.0F, new CubeDeformation(-1.6F)), 
/*  52 */         PartPose.m_171423_(-23.0F, 41.0F, -14.0F, 0.3501F, 0.3435F, -0.0111F));
/*  53 */     PartDefinition RightArm_r3 = RightArm.m_171599_("RightArm_r3", 
/*  54 */         CubeListBuilder.m_171558_().m_171514_(94, 406).m_171488_(-15.4855F, 3.843F, -36.8456F, 10.0F, 10.0F, 13.0F, new CubeDeformation(-0.52F)).m_171514_(181, 274).m_171488_(-15.7381F, 3.0665F, -33.7323F, 10.0F, 10.0F, 35.0F, new CubeDeformation(-1.6F)), 
/*  55 */         PartPose.m_171423_(-23.0F, 41.0F, -14.0F, 0.4025F, 0.5565F, 0.0119F));
/*  56 */     PartDefinition RightArm_r4 = RightArm.m_171599_("RightArm_r4", 
/*  57 */         CubeListBuilder.m_171558_().m_171514_(328, 406).m_171488_(-6.9805F, 5.7377F, -30.6615F, 10.0F, 10.0F, 13.0F, new CubeDeformation(-0.52F)).m_171514_(236, 292).m_171488_(-7.2331F, 4.9612F, -27.5483F, 10.0F, 10.0F, 35.0F, new CubeDeformation(-1.6F)), 
/*  58 */         PartPose.m_171423_(-23.0F, 41.0F, -14.0F, 0.2628F, -0.0843F, -0.0226F));
/*  59 */     PartDefinition RightArm_r5 = RightArm.m_171599_("RightArm_r5", CubeListBuilder.m_171558_().m_171514_(320, 270).m_171488_(-14.8911F, 4.9612F, -15.037F, 22.0F, 10.0F, 22.0F, new CubeDeformation(-1.2F)), 
/*  60 */         PartPose.m_171423_(-23.0F, 41.0F, -14.0F, 0.2778F, 0.3367F, 0.0939F));
/*  61 */     PartDefinition RightArm_r6 = RightArm.m_171599_("RightArm_r6", CubeListBuilder.m_171558_().m_171514_(75, 302).m_171488_(-8.2349F, 3.4609F, -4.7849F, 16.0F, 16.0F, 29.0F, new CubeDeformation(-0.72F)), 
/*  62 */         PartPose.m_171423_(-23.0F, 41.0F, -14.0F, 0.8727F, 0.0F, 0.5672F));
/*  63 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(22.533F, -40.7585F, -0.2559F));
/*  64 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", 
/*  65 */         CubeListBuilder.m_171558_().m_171514_(73, 347).m_171480_().m_171488_(-8.1045F, -47.4189F, 14.8459F, 16.0F, 24.0F, 17.0F, new CubeDeformation(-1.56F)).m_171555_(false).m_171514_(362, 58).m_171480_()
/*  66 */         .m_171488_(-8.0763F, -20.0013F, 14.5035F, 16.0F, 20.0F, 17.0F, new CubeDeformation(-1.52F)).m_171555_(false).m_171514_(0, 363).m_171480_().m_171488_(-7.9631F, -27.3908F, 14.6258F, 16.0F, 20.0F, 17.0F, new CubeDeformation(-0.84F))
/*  67 */         .m_171555_(false).m_171514_(250, 347).m_171480_().m_171488_(-7.9066F, -56.0704F, 14.6334F, 16.0F, 24.0F, 17.0F, new CubeDeformation(0.68F)).m_171555_(false), 
/*  68 */         PartPose.m_171423_(23.0F, 41.0F, -14.0F, 0.2182F, 0.0F, -0.5672F));
/*  69 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", CubeListBuilder.m_171558_().m_171514_(0, 406).m_171480_().m_171488_(-0.0716F, 3.5527F, -34.7681F, 10.0F, 10.0F, 13.0F, new CubeDeformation(-0.52F)).m_171555_(false).m_171514_(45, 388)
/*  70 */         .m_171480_().m_171488_(0.1809F, 2.7763F, -31.6548F, 10.0F, 10.0F, 21.0F, new CubeDeformation(-1.6F)).m_171555_(false), PartPose.m_171423_(23.0F, 41.0F, -14.0F, 0.3501F, -0.3435F, 0.0111F));
/*  71 */     PartDefinition LeftArm_r3 = LeftArm.m_171599_("LeftArm_r3", CubeListBuilder.m_171558_().m_171514_(94, 406).m_171480_().m_171488_(5.4855F, 3.843F, -36.8456F, 10.0F, 10.0F, 13.0F, new CubeDeformation(-0.52F)).m_171555_(false).m_171514_(181, 274)
/*  72 */         .m_171480_().m_171488_(5.7381F, 3.0665F, -33.7323F, 10.0F, 10.0F, 35.0F, new CubeDeformation(-1.6F)).m_171555_(false), PartPose.m_171423_(23.0F, 41.0F, -14.0F, 0.4025F, -0.5565F, -0.0119F));
/*  73 */     PartDefinition LeftArm_r4 = LeftArm.m_171599_("LeftArm_r4", CubeListBuilder.m_171558_().m_171514_(328, 406).m_171480_().m_171488_(-3.0195F, 5.7377F, -30.6615F, 10.0F, 10.0F, 13.0F, new CubeDeformation(-0.52F)).m_171555_(false).m_171514_(236, 292)
/*  74 */         .m_171480_().m_171488_(-2.7669F, 4.9612F, -27.5483F, 10.0F, 10.0F, 35.0F, new CubeDeformation(-1.6F)).m_171555_(false), PartPose.m_171423_(23.0F, 41.0F, -14.0F, 0.2628F, 0.0843F, 0.0226F));
/*  75 */     PartDefinition LeftArm_r5 = LeftArm.m_171599_("LeftArm_r5", CubeListBuilder.m_171558_().m_171514_(320, 270).m_171480_().m_171488_(-7.1089F, 4.9612F, -15.037F, 22.0F, 10.0F, 22.0F, new CubeDeformation(-1.2F)).m_171555_(false), 
/*  76 */         PartPose.m_171423_(23.0F, 41.0F, -14.0F, 0.2778F, -0.3367F, -0.0939F));
/*  77 */     PartDefinition LeftArm_r6 = LeftArm.m_171599_("LeftArm_r6", CubeListBuilder.m_171558_().m_171514_(75, 302).m_171480_().m_171488_(-7.7651F, 3.4609F, -4.7849F, 16.0F, 16.0F, 29.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/*  78 */         PartPose.m_171423_(23.0F, 41.0F, -14.0F, 0.8727F, 0.0F, -0.5672F));
/*  79 */     PartDefinition Mouth = partdefinition.m_171599_("Mouth", 
/*  80 */         CubeListBuilder.m_171558_().m_171514_(15, 110).m_171488_(-0.2452F, -7.1974F, -41.8092F, 4.0F, 2.0F, 2.0F, new CubeDeformation(2.2F)).m_171514_(143, 134).m_171488_(-4.8748F, -7.1974F, -41.8092F, 4.0F, 2.0F, 2.0F, new CubeDeformation(2.2F)), 
/*  81 */         PartPose.m_171423_(-1.0F, -40.7566F, -2.9367F, 0.1745F, 0.0F, 0.0F));
/*  82 */     PartDefinition Mouth_r1 = Mouth.m_171599_("Mouth_r1", CubeListBuilder.m_171558_().m_171514_(144, 391).m_171488_(18.9049F, -7.9162F, 3.6282F, 3.0F, 8.0F, 2.0F, new CubeDeformation(1.64F)), 
/*  83 */         PartPose.m_171423_(2.7362F, 6.1951F, -21.7892F, 2.1238F, 0.4968F, 0.2861F));
/*  84 */     PartDefinition Mouth_r2 = Mouth.m_171599_("Mouth_r2", 
/*  85 */         CubeListBuilder.m_171558_().m_171514_(214, 224).m_171488_(16.0F, -6.12F, -0.2088F, 3.0F, 8.0F, 2.0F, new CubeDeformation(0.32F)).m_171514_(101, 110).m_171488_(-21.56F, -6.12F, -0.2088F, 3.0F, 8.0F, 2.0F, new CubeDeformation(0.32F)).m_171514_(221, 8)
/*  86 */         .m_171488_(-21.56F, -8.12F, -0.2088F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.56F)).m_171514_(224, 103).m_171488_(16.0F, -8.12F, -0.2088F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.56F)), 
/*  87 */         PartPose.m_171423_(2.28F, -2.1287F, -23.1506F, 2.4871F, 0.0F, 0.0F));
/*  88 */     PartDefinition Mouth_r3 = Mouth.m_171599_("Mouth_r3", CubeListBuilder.m_171558_().m_171514_(191, 0).m_171488_(-24.8335F, -6.0504F, 3.6282F, 3.0F, 8.0F, 2.0F, new CubeDeformation(1.64F)), 
/*  89 */         PartPose.m_171423_(2.7362F, 6.1951F, -21.7892F, 2.1238F, -0.4968F, -0.2861F));
/*  90 */     PartDefinition Mouth_r4 = Mouth.m_171599_("Mouth_r4", 
/*  91 */         CubeListBuilder.m_171558_().m_171514_(201, 17).m_171488_(-19.1746F, -5.5953F, -15.9261F, 13.0F, 2.0F, 2.0F, new CubeDeformation(1.64F)).m_171514_(139, 180).m_171488_(-17.7497F, -4.2135F, -15.9261F, 4.0F, 2.0F, 2.0F, new CubeDeformation(2.2F)), 
/*  92 */         PartPose.m_171423_(2.7362F, 6.1951F, -21.7892F, 0.7617F, -0.2143F, 0.2194F));
/*  93 */     PartDefinition Mouth_r5 = Mouth.m_171599_("Mouth_r5", 
/*  94 */         CubeListBuilder.m_171558_().m_171514_(116, 170).m_171488_(-7.611F, -6.7259F, -15.9261F, 4.0F, 2.0F, 2.0F, new CubeDeformation(2.2F)).m_171514_(0, 187).m_171488_(-2.9815F, -6.7259F, -15.9261F, 4.0F, 2.0F, 2.0F, new CubeDeformation(2.2F)), 
/*  95 */         PartPose.m_171423_(2.7362F, 6.1951F, -21.7892F, 0.7854F, 0.0F, 0.0F));
/*  96 */     PartDefinition Mouth_r6 = Mouth.m_171599_("Mouth_r6", 
/*  97 */         CubeListBuilder.m_171558_().m_171514_(201, 21).m_171488_(3.3587F, -6.4831F, -15.9261F, 13.0F, 2.0F, 2.0F, new CubeDeformation(1.64F)).m_171514_(101, 187).m_171488_(7.4623F, -6.1959F, -15.9261F, 4.0F, 2.0F, 2.0F, new CubeDeformation(2.2F)), 
/*  98 */         PartPose.m_171423_(2.7362F, 6.1951F, -21.7892F, 0.7617F, 0.2143F, -0.2194F));
/*  99 */     PartDefinition Mouth_r7 = Mouth.m_171599_("Mouth_r7", 
/* 100 */         CubeListBuilder.m_171558_().m_171514_(107, 0).m_171488_(-22.0162F, -10.1762F, 5.1022F, 3.0F, 8.0F, 2.0F, new CubeDeformation(1.16F)).m_171514_(322, 388).m_171488_(15.5437F, -10.1762F, 5.1022F, 3.0F, 8.0F, 2.0F, new CubeDeformation(1.16F)), 
/* 101 */         PartPose.m_171423_(2.7362F, 6.1951F, -21.7892F, 2.2689F, 0.0F, 0.0F));
/* 102 */     PartDefinition Mouth_r8 = Mouth.m_171599_("Mouth_r8", CubeListBuilder.m_171558_().m_171514_(107, 81).m_171488_(-19.0F, -5.12F, -0.2088F, 13.0F, 2.0F, 2.0F, new CubeDeformation(1.64F)), 
/* 103 */         PartPose.m_171423_(2.7127F, -0.9773F, -41.6004F, 0.0F, 0.0F, 0.3054F));
/* 104 */     PartDefinition Mouth_r9 = Mouth.m_171599_("Mouth_r9", CubeListBuilder.m_171558_().m_171514_(143, 151).m_171488_(-10.0F, -5.12F, -0.2088F, 4.0F, 2.0F, 2.0F, new CubeDeformation(2.2F)), 
/* 105 */         PartPose.m_171423_(-4.9273F, -1.9373F, -41.6004F, 0.0F, 0.0F, 0.3054F));
/* 106 */     PartDefinition Mouth_r10 = Mouth.m_171599_("Mouth_r10", CubeListBuilder.m_171558_().m_171514_(107, 27).m_171488_(6.0F, -5.12F, -0.2088F, 13.0F, 2.0F, 2.0F, new CubeDeformation(1.64F)), 
/* 107 */         PartPose.m_171423_(-0.1927F, -0.9773F, -41.6004F, 0.0F, 0.0F, -0.3054F));
/* 108 */     PartDefinition Mouth_r11 = Mouth.m_171599_("Mouth_r11", CubeListBuilder.m_171558_().m_171514_(15, 127).m_171488_(6.0F, -5.12F, -0.2088F, 4.0F, 2.0F, 2.0F, new CubeDeformation(2.2F)), 
/* 109 */         PartPose.m_171423_(3.8073F, -1.9373F, -41.6004F, 0.0F, 0.0F, -0.3054F));
/* 110 */     PartDefinition Mouth_r12 = Mouth.m_171599_("Mouth_r12", 
/* 111 */         CubeListBuilder.m_171558_().m_171514_(20, 65).m_171488_(16.0F, -6.12F, -0.2088F, 3.0F, 8.0F, 2.0F, new CubeDeformation(0.32F)).m_171514_(18, 20).m_171488_(-21.56F, -6.12F, -0.2088F, 3.0F, 8.0F, 2.0F, new CubeDeformation(0.32F)), 
/* 112 */         PartPose.m_171423_(2.28F, -3.24F, -20.96F, 1.7017F, 0.0F, 0.0F));
/* 113 */     PartDefinition Mouth_r13 = Mouth.m_171599_("Mouth_r13", CubeListBuilder.m_171558_().m_171514_(18, 75).m_171488_(16.0F, -11.12F, -0.2088F, 3.0F, 8.0F, 2.0F, new CubeDeformation(1.64F)), 
/* 114 */         PartPose.m_171423_(6.3461F, -1.4964F, -25.3275F, 0.9949F, 0.538F, -0.1893F));
/* 115 */     PartDefinition Mouth_r14 = Mouth.m_171599_("Mouth_r14", 
/* 116 */         CubeListBuilder.m_171558_().m_171514_(20, 55).m_171488_(16.0F, -11.12F, -0.2088F, 3.0F, 8.0F, 2.0F, new CubeDeformation(1.16F)).m_171514_(20, 0).m_171488_(-21.56F, -11.12F, -0.2088F, 3.0F, 8.0F, 2.0F, new CubeDeformation(1.16F)), 
/* 117 */         PartPose.m_171423_(2.28F, -3.24F, -24.48F, 1.4835F, 0.0F, 0.0F));
/* 118 */     PartDefinition Mouth_r15 = Mouth.m_171599_("Mouth_r15", 
/* 119 */         CubeListBuilder.m_171558_().m_171514_(214, 103).m_171488_(16.0F, -8.12F, -0.2088F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.56F)).m_171514_(101, 120).m_171488_(-21.56F, -8.12F, -0.2088F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.56F)), 
/* 120 */         PartPose.m_171423_(2.28F, -3.24F, -21.0F, 1.7017F, 0.0F, 0.0F));
/* 121 */     PartDefinition Mouth_r16 = Mouth.m_171599_("Mouth_r16", CubeListBuilder.m_171558_().m_171514_(20, 10).m_171488_(-19.0F, -11.12F, -0.2088F, 3.0F, 8.0F, 2.0F, new CubeDeformation(1.64F)), 
/* 122 */         PartPose.m_171423_(-4.3461F, -1.4964F, -25.3275F, 0.9949F, -0.538F, 0.1893F));
/* 123 */     PartDefinition BodyMain = partdefinition.m_171599_("BodyMain", CubeListBuilder.m_171558_(), PartPose.m_171419_(-1.0F, -9.3468F, 29.2322F));
/* 124 */     PartDefinition BodyMain_r1 = BodyMain.m_171599_("BodyMain_r1", 
/* 125 */         CubeListBuilder.m_171558_().m_171514_(234, 158).m_171488_(-18.0F, -13.04F, -10.0F, 19.0F, 14.0F, 22.0F, new CubeDeformation(-0.04F)).m_171514_(234, 158).m_171480_().m_171488_(1.0F, -13.04F, -10.0F, 19.0F, 14.0F, 22.0F, new CubeDeformation(-0.04F))
/* 126 */         .m_171555_(false).m_171514_(255, 114).m_171480_().m_171488_(0.75F, -13.04F, 10.0F, 19.0F, 16.0F, 6.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(386, 262).m_171480_()
/* 127 */         .m_171488_(1.0F, -13.04F, 10.0F, 19.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(386, 262).m_171488_(-18.0F, -13.04F, 10.0F, 19.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(255, 114)
/* 128 */         .m_171488_(-17.75F, -13.04F, 10.0F, 19.0F, 16.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 129 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
/* 130 */     PartDefinition BodyMain_r2 = BodyMain.m_171599_("BodyMain_r2", CubeListBuilder.m_171558_().m_171514_(401, 116).m_171488_(-9.0F, -12.9205F, -4.0105F, 18.0F, 14.0F, 11.0F, new CubeDeformation(-0.68F)), 
/* 131 */         PartPose.m_171423_(1.0F, 15.1678F, -1.0217F, 0.2618F, 0.0F, 0.0F));
/* 132 */     PartDefinition BodyMain_r3 = BodyMain.m_171599_("BodyMain_r3", 
/* 133 */         CubeListBuilder.m_171558_().m_171514_(188, 370).m_171488_(-12.0F, -13.04F, 4.0F, 25.0F, 14.0F, 3.0F, new CubeDeformation(-0.28F)).m_171514_(398, 165).m_171488_(-12.0F, -13.04F, 4.0F, 25.0F, 14.0F, 7.0F, new CubeDeformation(-0.52F)), 
/* 134 */         PartPose.m_171423_(0.5F, 10.0383F, 3.1916F, 0.2618F, 0.0F, 0.0F));
/* 135 */     PartDefinition BodyMain_r4 = BodyMain.m_171599_("BodyMain_r4", CubeListBuilder.m_171558_().m_171514_(330, 132).m_171488_(-12.0F, -13.04F, -8.0F, 25.0F, 14.0F, 19.0F, new CubeDeformation(-0.4F)), 
/* 136 */         PartPose.m_171423_(0.5F, 10.5384F, 0.3554F, 0.2618F, 0.0F, 0.0F));
/* 137 */     PartDefinition BodyMain_r5 = BodyMain.m_171599_("BodyMain_r5", CubeListBuilder.m_171558_().m_171514_(128, 134).m_171488_(-18.0F, -24.04F, -11.0F, 37.0F, 19.0F, 27.0F, new CubeDeformation(3.32F)), 
/* 138 */         PartPose.m_171423_(0.0F, -35.236F, -19.6836F, 1.4399F, 0.0F, 0.0F));
/* 139 */     PartDefinition BodyMain_r6 = BodyMain.m_171599_("BodyMain_r6", CubeListBuilder.m_171558_().m_171514_(113, 83).m_171488_(-18.0F, -29.04F, -11.0F, 37.0F, 24.0F, 27.0F, new CubeDeformation(3.48F)), 
/* 140 */         PartPose.m_171423_(0.0F, -30.2118F, -15.4671F, 1.4399F, 0.0F, 0.0F));
/* 141 */     PartDefinition BodyMain_r7 = BodyMain.m_171599_("BodyMain_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-18.0F, -27.04F, -17.0F, 37.0F, 22.0F, 33.0F, new CubeDeformation(3.76F)), 
/* 142 */         PartPose.m_171423_(0.0F, -32.3784F, -15.8491F, 1.4399F, 0.0F, 0.0F));
/* 143 */     PartDefinition BodyMain_r8 = BodyMain.m_171599_("BodyMain_r8", CubeListBuilder.m_171558_().m_171514_(0, 55).m_171488_(-18.0F, -27.04F, -17.0F, 37.0F, 22.0F, 33.0F, new CubeDeformation(3.92F)), 
/* 144 */         PartPose.m_171423_(0.0F, -36.1978F, -20.9092F, 1.4399F, 0.0F, 0.0F));
/* 145 */     PartDefinition BodyMain_r9 = BodyMain.m_171599_("BodyMain_r9", CubeListBuilder.m_171558_().m_171514_(214, 0).m_171488_(-18.0F, -25.04F, -3.0F, 37.0F, 20.0F, 25.0F, new CubeDeformation(-0.04F)), 
/* 146 */         PartPose.m_171423_(0.0F, -7.0013F, -17.1827F, 1.4399F, 0.0F, 0.0F));
/* 147 */     PartDefinition BodyMain_r10 = BodyMain.m_171599_("BodyMain_r10", CubeListBuilder.m_171558_().m_171514_(94, 351).m_171488_(-18.0F, -20.04F, 0.0F, 37.0F, 15.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 148 */         PartPose.m_171423_(0.0F, -8.8714F, -35.1402F, 1.4399F, 0.0F, 0.0F));
/* 149 */     PartDefinition BodyMain_r11 = BodyMain.m_171599_("BodyMain_r11", 
/* 150 */         CubeListBuilder.m_171558_().m_171514_(234, 336).m_171488_(-20.7362F, -12.25F, -13.7472F, 37.0F, 28.0F, 4.0F, new CubeDeformation(0.24F)).m_171514_(251, 451).m_171488_(-13.7363F, -12.7552F, -12.145F, 23.0F, 39.0F, 4.0F, new CubeDeformation(0.24F))
/* 151 */         .m_171514_(118, 224).m_171480_().m_171488_(12.2637F, -4.4288F, -10.0087F, 5.0F, 6.0F, 19.0F, new CubeDeformation(0.24F)).m_171555_(false).m_171514_(190, 334).m_171480_()
/* 152 */         .m_171488_(15.2637F, -6.7414F, -9.8571F, 2.0F, 6.0F, 19.0F, new CubeDeformation(0.24F)).m_171555_(false), 
/* 153 */         PartPose.m_171423_(2.7362F, -25.2147F, -53.958F, 1.4399F, 0.0F, 0.0F));
/* 154 */     PartDefinition BodyMain_r12 = BodyMain.m_171599_("BodyMain_r12", CubeListBuilder.m_171558_().m_171514_(118, 224).m_171480_().m_171488_(12.2637F, -2.697F, -11.6648F, 5.0F, 4.0F, 19.0F, new CubeDeformation(0.26F)).m_171555_(false).m_171514_(118, 224)
/* 155 */         .m_171488_(-20.7362F, -2.697F, -11.6648F, 5.0F, 4.0F, 19.0F, new CubeDeformation(0.26F)), PartPose.m_171423_(2.7362F, -25.2147F, -53.958F, 1.0472F, 0.0F, 0.0F));
/* 156 */     PartDefinition BodyMain_r13 = BodyMain.m_171599_("BodyMain_r13", CubeListBuilder.m_171558_().m_171514_(118, 224).m_171488_(-18.0F, -22.04F, 0.0F, 5.0F, 4.0F, 19.0F, new CubeDeformation(0.24F)), 
/* 157 */         PartPose.m_171423_(0.0F, -12.7319F, -35.8209F, 1.4399F, 0.0F, 0.0F));
/* 158 */     PartDefinition BodyMain_r14 = BodyMain.m_171599_("BodyMain_r14", 
/* 159 */         CubeListBuilder.m_171558_().m_171514_(214, 54).m_171480_().m_171488_(-1.0F, -13.04F, -11.0F, 19.0F, 14.0F, 27.0F, new CubeDeformation(0.4F)).m_171555_(false).m_171514_(104, 274).m_171480_()
/* 160 */         .m_171488_(-4.0F, -13.04F, 6.0F, 25.0F, 15.0F, 13.0F, new CubeDeformation(0.24F)).m_171555_(false).m_171514_(332, 204).m_171480_().m_171488_(-4.0F, -13.04F, 6.0F, 25.0F, 15.0F, 2.0F, new CubeDeformation(0.44F)).m_171555_(false)
/* 161 */         .m_171514_(332, 204).m_171488_(-23.0F, -13.04F, 6.0F, 25.0F, 15.0F, 2.0F, new CubeDeformation(0.44F)).m_171514_(104, 274).m_171488_(-23.0F, -13.04F, 6.0F, 25.0F, 15.0F, 13.0F, new CubeDeformation(0.24F)).m_171514_(214, 54)
/* 162 */         .m_171488_(-20.0F, -13.04F, -11.0F, 19.0F, 14.0F, 27.0F, new CubeDeformation(0.4F)), 
/* 163 */         PartPose.m_171423_(2.0F, -4.8825F, -1.7951F, 0.2618F, 0.0F, 0.0F));
/* 164 */     PartDefinition BodyMain_r15 = BodyMain.m_171599_("BodyMain_r15", 
/* 165 */         CubeListBuilder.m_171558_().m_171514_(113, 28).m_171480_().m_171488_(-1.0F, -25.04F, -11.0F, 19.0F, 26.0F, 27.0F, new CubeDeformation(1.56F)).m_171555_(false).m_171514_(124, 180).m_171480_()
/* 166 */         .m_171488_(-1.0F, -25.04F, -11.0F, 19.0F, 17.0F, 27.0F, new CubeDeformation(3.44F)).m_171555_(false).m_171514_(124, 180).m_171488_(-20.0F, -25.04F, -11.0F, 19.0F, 17.0F, 27.0F, new CubeDeformation(3.44F)).m_171514_(113, 28)
/* 167 */         .m_171488_(-20.0F, -25.04F, -11.0F, 19.0F, 26.0F, 27.0F, new CubeDeformation(1.56F)), 
/* 168 */         PartPose.m_171423_(2.0F, -14.4444F, -3.9948F, 0.5672F, 0.0F, 0.0F));
/* 169 */     PartDefinition BodyMain_r16 = BodyMain.m_171599_("BodyMain_r16", CubeListBuilder.m_171558_().m_171514_(236, 252).m_171480_().m_171488_(-2.0F, -25.04F, 2.0F, 21.0F, 26.0F, 14.0F, new CubeDeformation(2.48F)).m_171555_(false).m_171514_(236, 252)
/* 170 */         .m_171488_(-21.16F, -25.04F, 2.0F, 21.0F, 26.0F, 14.0F, new CubeDeformation(2.48F)), PartPose.m_171423_(2.08F, -9.001F, 0.7425F, 0.6109F, 0.0F, 0.0F));
/* 171 */     PartDefinition BodyMain_r17 = BodyMain.m_171599_("BodyMain_r17", 
/* 172 */         CubeListBuilder.m_171558_().m_171514_(0, 170).m_171480_().m_171488_(-2.0F, -25.04F, -7.0F, 21.0F, 26.0F, 23.0F, new CubeDeformation(2.56F)).m_171555_(false).m_171514_(276, 224)
/* 173 */         .m_171488_(-21.16F, -25.04F, -7.0F, 21.0F, 26.0F, 0.0F, new CubeDeformation(2.88F)).m_171514_(276, 224).m_171480_().m_171488_(-2.0F, -25.04F, -7.0F, 21.0F, 26.0F, 0.0F, new CubeDeformation(2.88F)).m_171555_(false).m_171514_(0, 170)
/* 174 */         .m_171488_(-21.16F, -25.04F, -7.0F, 21.0F, 26.0F, 23.0F, new CubeDeformation(2.56F)), 
/* 175 */         PartPose.m_171423_(2.08F, -14.3978F, -0.2091F, 0.2182F, 0.0F, 0.0F));
/* 176 */     PartDefinition BodyMain_r18 = BodyMain.m_171599_("BodyMain_r18", 
/* 177 */         CubeListBuilder.m_171558_().m_171514_(229, 111).m_171480_().m_171488_(-1.0F, -25.04F, -7.0F, 19.0F, 17.0F, 23.0F, new CubeDeformation(3.84F)).m_171555_(false).m_171514_(107, 0).m_171480_()
/* 178 */         .m_171488_(-1.0F, -25.04F, -7.0F, 19.0F, 17.0F, 10.0F, new CubeDeformation(4.4F)).m_171555_(false).m_171514_(107, 0).m_171488_(-20.0F, -25.04F, -7.0F, 19.0F, 17.0F, 10.0F, new CubeDeformation(4.4F)).m_171514_(229, 111)
/* 179 */         .m_171488_(-20.0F, -25.04F, -7.0F, 19.0F, 17.0F, 23.0F, new CubeDeformation(3.84F)), 
/* 180 */         PartPose.m_171423_(2.0F, -26.3493F, 0.4048F, 0.5672F, 0.0F, 0.0F));
/* 181 */     PartDefinition BodyMain_r19 = BodyMain.m_171599_("BodyMain_r19", CubeListBuilder.m_171558_().m_171514_(0, 110).m_171480_().m_171488_(-1.0F, -38.04F, -11.0F, 19.0F, 33.0F, 27.0F, new CubeDeformation(3.68F)).m_171555_(false).m_171514_(0, 110)
/* 182 */         .m_171488_(-20.0F, -38.04F, -11.0F, 19.0F, 33.0F, 27.0F, new CubeDeformation(3.68F)), PartPose.m_171423_(2.0F, -36.631F, -3.4796F, 1.4399F, 0.0F, 0.0F));
/* 183 */     PartDefinition BodyMain_r20 = BodyMain.m_171599_("BodyMain_r20", 
/* 184 */         CubeListBuilder.m_171558_().m_171514_(0, 269).m_171480_().m_171488_(-1.0F, -31.04F, -1.0F, 19.0F, 26.0F, 15.0F, new CubeDeformation(5.16F)).m_171555_(false).m_171514_(47, 470).m_171480_()
/* 185 */         .m_171488_(-1.0F, -31.04F, -1.0F, 19.0F, 26.0F, 0.0F, new CubeDeformation(5.48F)).m_171555_(false).m_171514_(47, 470).m_171488_(-20.48F, -31.04F, -1.0F, 19.0F, 26.0F, 0.0F, new CubeDeformation(5.48F)).m_171514_(0, 269)
/* 186 */         .m_171488_(-20.48F, -31.04F, -1.0F, 19.0F, 26.0F, 15.0F, new CubeDeformation(5.16F)), 
/* 187 */         PartPose.m_171423_(2.24F, -41.3329F, -0.0487F, 1.4399F, 0.0F, 0.0F));
/* 188 */     PartDefinition BodyMain_r21 = BodyMain.m_171599_("BodyMain_r21", CubeListBuilder.m_171558_().m_171514_(0, 469).m_171480_().m_171488_(-1.0F, -33.04F, 7.0F, 19.0F, 28.0F, 15.0F, new CubeDeformation(0.4F)).m_171555_(false).m_171514_(0, 469)
/* 189 */         .m_171488_(-20.0F, -33.04F, 7.0F, 19.0F, 28.0F, 15.0F, new CubeDeformation(0.4F)), PartPose.m_171423_(2.0F, -19.2854F, -40.3477F, 1.4399F, 0.0F, 0.0F));
/* 190 */     PartDefinition BodyMain_r22 = BodyMain.m_171599_("BodyMain_r22", 
/* 191 */         CubeListBuilder.m_171558_().m_171514_(346, 302).m_171480_().m_171488_(-1.0F, -33.04F, 0.0F, 19.0F, 28.0F, 3.0F, new CubeDeformation(0.92F)).m_171555_(false).m_171514_(0, 219).m_171480_()
/* 192 */         .m_171488_(-1.0F, -33.04F, 0.0F, 19.0F, 28.0F, 22.0F, new CubeDeformation(0.52F)).m_171555_(false).m_171514_(0, 219).m_171488_(-20.0F, -33.04F, 0.0F, 19.0F, 28.0F, 22.0F, new CubeDeformation(0.52F)).m_171514_(346, 302)
/* 193 */         .m_171488_(-20.0F, -33.04F, 0.0F, 19.0F, 28.0F, 3.0F, new CubeDeformation(0.92F)), 
/* 194 */         PartPose.m_171423_(2.0F, -33.3773F, -34.1404F, 1.4399F, 0.0F, 0.0F));
/* 195 */     PartDefinition BodyMain_r23 = BodyMain.m_171599_("BodyMain_r23", 
/* 196 */         CubeListBuilder.m_171558_().m_171514_(154, 337).m_171480_().m_171488_(-1.0F, -27.04F, -1.0F, 19.0F, 22.0F, 11.0F, new CubeDeformation(4.12F)).m_171555_(false).m_171514_(438, 490).m_171480_()
/* 197 */         .m_171488_(-1.0F, -27.04F, -1.0F, 19.0F, 22.0F, 0.0F, new CubeDeformation(4.68F)).m_171555_(false).m_171514_(338, 0).m_171480_().m_171488_(-1.0F, -27.04F, 3.0F, 19.0F, 22.0F, 10.0F, new CubeDeformation(4.36F)).m_171555_(false).m_171514_(338, 0)
/* 198 */         .m_171488_(-20.0F, -27.04F, 3.0F, 19.0F, 22.0F, 10.0F, new CubeDeformation(4.36F)).m_171514_(438, 490).m_171488_(-20.0F, -27.04F, -1.0F, 19.0F, 22.0F, 0.0F, new CubeDeformation(4.68F)).m_171514_(154, 337)
/* 199 */         .m_171488_(-20.0F, -27.04F, -1.0F, 19.0F, 22.0F, 11.0F, new CubeDeformation(4.12F)), 
/* 200 */         PartPose.m_171423_(2.0F, -41.1218F, -21.7774F, 1.4399F, 0.0F, 0.0F));
/* 201 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_().m_171514_(12, 187).m_171488_(-4.96F, 32.0F, -11.44F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.4F)).m_171514_(0, 22)
/* 202 */         .m_171488_(-6.56F, 31.08F, -3.44F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.32F)).m_171514_(124, 197).m_171488_(-4.96F, 32.0F, -9.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.28F)), PartPose.m_171419_(-15.12F, -10.28F, 30.52F));
/* 203 */     PartDefinition RightLeg_r1 = RightLeg.m_171599_("RightLeg_r1", 
/* 204 */         CubeListBuilder.m_171558_().m_171514_(101, 128).m_171488_(-1.96F, -5.0F, 0.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.28F)).m_171514_(0, 22).m_171488_(-1.96F, -5.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.44F)), 
/* 205 */         PartPose.m_171423_(1.48F, 37.0F, -7.88F, 0.0F, -0.2618F, 0.0F));
/* 206 */     PartDefinition RightLeg_r2 = RightLeg.m_171599_("RightLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 219).m_171488_(-4.96F, -14.0F, 0.0F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.24F)), 
/* 207 */         PartPose.m_171423_(-1.6F, 35.7986F, 0.8336F, 0.48F, 0.0F, 0.0F));
/* 208 */     PartDefinition RightLeg_r3 = RightLeg.m_171599_("RightLeg_r3", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171488_(-4.96F, -15.0F, 0.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.52F)), 
/* 209 */         PartPose.m_171423_(-1.6F, 32.4574F, -0.6408F, 0.48F, 0.0F, 0.0F));
/* 210 */     PartDefinition RightLeg_r4 = RightLeg.m_171599_("RightLeg_r4", CubeListBuilder.m_171558_().m_171514_(128, 134).m_171488_(-4.96F, -15.0F, 0.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.24F)), 
/* 211 */         PartPose.m_171423_(-1.6F, 32.0266F, 0.4008F, 0.48F, 0.0F, 0.0F));
/* 212 */     PartDefinition RightLeg_r5 = RightLeg.m_171599_("RightLeg_r5", CubeListBuilder.m_171558_().m_171514_(0, 127).m_171488_(-4.96F, -15.0F, 0.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 213 */         PartPose.m_171423_(-1.6F, 29.8803F, -2.1017F, 0.48F, 0.0F, 0.0F));
/* 214 */     PartDefinition RightLeg_r6 = RightLeg.m_171599_("RightLeg_r6", 
/* 215 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.96F, -28.0F, 0.0F, 5.0F, 17.0F, 5.0F, new CubeDeformation(1.04F)).m_171514_(0, 110).m_171488_(-4.96F, -28.0F, 0.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(1.8F)), 
/* 216 */         PartPose.m_171423_(-4.2441F, 26.2791F, -11.1824F, -0.3025F, 0.0226F, 0.2608F));
/* 217 */     PartDefinition RightLeg_r7 = RightLeg.m_171599_("RightLeg_r7", 
/* 218 */         CubeListBuilder.m_171558_().m_171514_(134, 199).m_171488_(-0.04F, -5.0F, 0.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.28F)).m_171514_(0, 26).m_171488_(-0.04F, -5.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.44F)), 
/* 219 */         PartPose.m_171423_(-9.4F, 37.0F, -7.88F, 0.0F, 0.2618F, 0.0F));
/* 220 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", 
/* 221 */         CubeListBuilder.m_171558_().m_171514_(12, 187).m_171480_().m_171488_(2.96F, 32.0F, -11.44F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.4F)).m_171555_(false).m_171514_(0, 22).m_171480_()
/* 222 */         .m_171488_(1.56F, 31.08F, -3.44F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.32F)).m_171555_(false).m_171514_(124, 197).m_171480_().m_171488_(2.96F, 32.0F, -9.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.28F)).m_171555_(false), 
/* 223 */         PartPose.m_171419_(15.12F, -10.28F, 30.52F));
/* 224 */     PartDefinition LeftLeg_r1 = LeftLeg.m_171599_("LeftLeg_r1", CubeListBuilder.m_171558_().m_171514_(101, 128).m_171480_().m_171488_(-0.04F, -5.0F, 0.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.28F)).m_171555_(false).m_171514_(0, 22).m_171480_()
/* 225 */         .m_171488_(-0.04F, -5.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.44F)).m_171555_(false), PartPose.m_171423_(-1.48F, 37.0F, -7.88F, 0.0F, 0.2618F, 0.0F));
/* 226 */     PartDefinition LeftLeg_r2 = LeftLeg.m_171599_("LeftLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 219).m_171480_().m_171488_(-0.04F, -14.0F, 0.0F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.24F)).m_171555_(false), 
/* 227 */         PartPose.m_171423_(1.6F, 35.7986F, 0.8336F, 0.48F, 0.0F, 0.0F));
/* 228 */     PartDefinition LeftLeg_r3 = LeftLeg.m_171599_("LeftLeg_r3", CubeListBuilder.m_171558_().m_171514_(0, 170).m_171480_().m_171488_(-0.04F, -15.0F, 0.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.52F)).m_171555_(false), 
/* 229 */         PartPose.m_171423_(1.6F, 32.4574F, -0.6408F, 0.48F, 0.0F, 0.0F));
/* 230 */     PartDefinition LeftLeg_r4 = LeftLeg.m_171599_("LeftLeg_r4", CubeListBuilder.m_171558_().m_171514_(128, 134).m_171480_().m_171488_(-0.04F, -15.0F, 0.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.24F)).m_171555_(false), 
/* 231 */         PartPose.m_171423_(1.6F, 32.0266F, 0.4008F, 0.48F, 0.0F, 0.0F));
/* 232 */     PartDefinition LeftLeg_r5 = LeftLeg.m_171599_("LeftLeg_r5", CubeListBuilder.m_171558_().m_171514_(0, 127).m_171480_().m_171488_(-0.04F, -15.0F, 0.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 233 */         PartPose.m_171423_(1.6F, 29.8803F, -2.1017F, 0.48F, 0.0F, 0.0F));
/* 234 */     PartDefinition LeftLeg_r6 = LeftLeg.m_171599_("LeftLeg_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.04F, -28.0F, 0.0F, 5.0F, 17.0F, 5.0F, new CubeDeformation(1.04F)).m_171555_(false).m_171514_(0, 110).m_171480_()
/* 235 */         .m_171488_(-0.04F, -28.0F, 0.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(1.8F)).m_171555_(false), PartPose.m_171423_(4.2441F, 26.2791F, -11.1824F, -0.3025F, -0.0226F, -0.2608F));
/* 236 */     PartDefinition LeftLeg_r7 = LeftLeg.m_171599_("LeftLeg_r7", CubeListBuilder.m_171558_().m_171514_(134, 199).m_171480_().m_171488_(-1.96F, -5.0F, 0.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.28F)).m_171555_(false).m_171514_(0, 26).m_171480_()
/* 237 */         .m_171488_(-1.96F, -5.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.44F)).m_171555_(false), PartPose.m_171423_(9.4F, 37.0F, -7.88F, 0.0F, -0.2618F, 0.0F));
/* 238 */     return LayerDefinition.m_171565_(meshdefinition, 512, 512);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 243 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 244 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 245 */     this.Mouth.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 246 */     this.BodyMain.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 247 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 248 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 252 */     this.RightArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 253 */     this.LeftLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 254 */     this.LeftArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 255 */     this.RightLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_5.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */