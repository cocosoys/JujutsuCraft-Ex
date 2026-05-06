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
/*     */ public class ModelDivineDogTotality<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_divine_dog_totality"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart Body;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   public final ModelPart Tail;
/*     */   
/*     */   public ModelDivineDogTotality(ModelPart root) {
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
/*  47 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_().m_171514_(44, 36).m_171480_().m_171488_(-1.5F, 1.2017F, -13.0126F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(8, 0).m_171488_(-0.4302F, 1.2036F, -13.0133F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), 
/*  48 */         PartPose.m_171419_(0.0F, 5.0F, -10.0F));
/*  49 */     PartDefinition HeadMain_r1 = Head.m_171599_("HeadMain_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-4.0F, -5.2F, -3.0F, 8.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), 
/*  50 */         PartPose.m_171423_(0.0F, 2.4032F, -3.4242F, 0.1745F, 0.0F, 0.0F));
/*  51 */     PartDefinition HeadMain_r2 = Head.m_171599_("HeadMain_r2", CubeListBuilder.m_171558_().m_171514_(54, 2).m_171488_(0.5F, -4.0F, -2.1F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  52 */         PartPose.m_171423_(4.9619F, 1.6462F, -4.527F, 0.2265F, 0.7604F, 0.1774F));
/*  53 */     PartDefinition HeadMain_r3 = Head.m_171599_("HeadMain_r3", CubeListBuilder.m_171558_().m_171514_(54, 2).m_171480_().m_171488_(-0.5F, -4.0F, -2.1F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  54 */         PartPose.m_171423_(-4.9619F, 1.6462F, -4.527F, 0.2265F, -0.7604F, -0.1774F));
/*  55 */     PartDefinition HeadMain_r4 = Head.m_171599_("HeadMain_r4", CubeListBuilder.m_171558_().m_171514_(46, 46).m_171480_().m_171488_(-2.0F, -1.5F, -3.6F, 2.0F, 3.0F, 7.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/*  56 */         PartPose.m_171423_(-0.5142F, 2.7017F, -8.9331F, 0.0F, -0.2618F, 0.0F));
/*  57 */     PartDefinition HeadMain_r5 = Head.m_171599_("HeadMain_r5", CubeListBuilder.m_171558_().m_171514_(0, 1).m_171488_(-1.0F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.31F)), 
/*  58 */         PartPose.m_171423_(-1.8942F, 0.6017F, -7.6465F, 0.0F, -0.2618F, 0.0873F));
/*  59 */     PartDefinition HeadMain_r6 = Head.m_171599_("HeadMain_r6", CubeListBuilder.m_171558_().m_171514_(0, 1).m_171480_().m_171488_(-1.0F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.31F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(1.8942F, 0.6017F, -7.6465F, 0.0F, 0.2618F, -0.0873F));
/*  61 */     PartDefinition HeadMain_r7 = Head.m_171599_("HeadMain_r7", CubeListBuilder.m_171558_().m_171514_(46, 46).m_171488_(0.0F, -1.5F, -3.6F, 2.0F, 3.0F, 7.0F, new CubeDeformation(-0.01F)), 
/*  62 */         PartPose.m_171423_(0.5142F, 2.7017F, -8.9331F, 0.0F, 0.2618F, 0.0F));
/*  63 */     PartDefinition HeadMain_r8 = Head.m_171599_("HeadMain_r8", CubeListBuilder.m_171558_().m_171514_(0, 8).m_171488_(-1.6F, -2.0F, -0.5F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  64 */         PartPose.m_171423_(3.377F, -2.732F, -4.957F, -0.6621F, -0.5528F, 0.7826F));
/*  65 */     PartDefinition HeadMain_r9 = Head.m_171599_("HeadMain_r9", CubeListBuilder.m_171558_().m_171514_(56, 2).m_171488_(-1.5F, -2.0F, -0.6F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  66 */         PartPose.m_171423_(3.0405F, -4.179F, -5.0113F, 2.3306F, -0.226F, 1.1656F));
/*  67 */     PartDefinition HeadMain_r10 = Head.m_171599_("HeadMain_r10", CubeListBuilder.m_171558_().m_171514_(56, 2).m_171480_().m_171488_(-1.5F, -2.0F, -0.6F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  68 */         PartPose.m_171423_(-3.0405F, -4.179F, -5.0113F, 2.3306F, 0.226F, -1.1656F));
/*  69 */     PartDefinition HeadMain_r11 = Head.m_171599_("HeadMain_r11", CubeListBuilder.m_171558_().m_171514_(0, 8).m_171480_().m_171488_(-1.4F, -2.0F, -0.5F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  70 */         PartPose.m_171423_(-3.377F, -2.732F, -4.957F, -0.6621F, 0.5528F, -0.7826F));
/*  71 */     PartDefinition HeadMain_r12 = Head.m_171599_("HeadMain_r12", 
/*  72 */         CubeListBuilder.m_171558_().m_171514_(4, 13).m_171488_(-2.0F, -1.5F, -3.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(7, 10).m_171488_(-2.0F, -1.5F, -0.25F, 4.0F, 0.0F, 3.0F, new CubeDeformation(0.01F)), 
/*  73 */         PartPose.m_171423_(0.0F, 0.6748F, -7.822F, 0.672F, 0.0F, 0.0F));
/*  74 */     PartDefinition HeadMain_r13 = Head.m_171599_("HeadMain_r13", CubeListBuilder.m_171558_().m_171514_(0, 50).m_171488_(-4.5F, -5.0F, -2.0F, 9.0F, 8.0F, 6.0F, new CubeDeformation(0.2F)), 
/*  75 */         PartPose.m_171423_(0.0F, 2.1452F, 0.712F, 0.1745F, 0.0F, 0.0F));
/*  76 */     PartDefinition Head2 = Head.m_171599_("Head2", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 4.518F, -5.5102F, -0.3927F, 0.0F, 0.0F));
/*  77 */     PartDefinition Head4_r1 = Head2.m_171599_("Head4_r1", CubeListBuilder.m_171558_().m_171514_(32, 0).m_171480_().m_171488_(-1.0F, -1.0F, -3.5F, 2.0F, 2.0F, 7.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/*  78 */         PartPose.m_171423_(1.4304F, 2.4772F, -1.6665F, 0.8897F, 0.1671F, 0.2024F));
/*  79 */     PartDefinition Head3_r1 = Head2.m_171599_("Head3_r1", CubeListBuilder.m_171558_().m_171514_(32, 0).m_171488_(-1.0F, -1.0F, -3.5F, 2.0F, 2.0F, 7.0F, new CubeDeformation(-0.01F)), 
/*  80 */         PartPose.m_171423_(-1.4304F, 2.4772F, -1.6665F, 0.8897F, -0.1671F, -0.2024F));
/*  81 */     PartDefinition Head3_r2 = Head2.m_171599_("Head3_r2", 
/*  82 */         CubeListBuilder.m_171558_().m_171514_(22, 9).m_171488_(-0.7F, -6.632F, 2.4306F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(12, 0).m_171488_(-1.2F, -6.132F, 1.4306F, 3.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), 
/*  83 */         PartPose.m_171423_(-0.3F, 9.6744F, -1.0064F, 0.8727F, 0.0F, 0.0F));
/*  84 */     PartDefinition Tooth2 = Head2.m_171599_("Tooth2", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.4304F, 2.4772F, -1.6665F));
/*  85 */     PartDefinition Tooth2_r1 = Tooth2.m_171599_("Tooth2_r1", CubeListBuilder.m_171558_().m_171514_(52, 63).m_171488_(-0.7F, -6.932F, 1.7306F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.01F)), 
/*  86 */         PartPose.m_171423_(-1.7304F, 7.1973F, 0.6601F, 0.8727F, 0.0F, 0.0F));
/*  87 */     PartDefinition Tooth2_r2 = Tooth2.m_171599_("Tooth2_r2", CubeListBuilder.m_171558_().m_171514_(46, 57).m_171480_().m_171488_(0.7F, -1.8F, -3.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.8897F, 0.1671F, 0.2024F));
/*  89 */     PartDefinition Tooth2_r3 = Tooth2.m_171599_("Tooth2_r3", CubeListBuilder.m_171558_().m_171514_(46, 57).m_171488_(-0.7F, -1.8F, -3.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.01F)), 
/*  90 */         PartPose.m_171423_(-2.8609F, 0.0F, 0.0F, 0.8897F, -0.1671F, -0.2024F));
/*  91 */     PartDefinition Tooth = Head.m_171599_("Tooth", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.4198F, -1.2078F, -15.1109F));
/*  92 */     PartDefinition Tooth_r1 = Tooth.m_171599_("Tooth_r1", CubeListBuilder.m_171558_().m_171514_(41, 57).m_171488_(0.1F, -0.5F, -3.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.01F)), 
/*  93 */         PartPose.m_171423_(2.0912F, 5.7095F, 4.3148F, 3.1416F, 0.2618F, 0.0F));
/*  94 */     PartDefinition Tooth_r2 = Tooth.m_171599_("Tooth_r2", CubeListBuilder.m_171558_().m_171514_(41, 57).m_171480_().m_171488_(-0.1F, -0.5F, -3.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/*  95 */         PartPose.m_171423_(-1.2516F, 5.7095F, 4.3148F, 3.1416F, -0.2618F, 0.0F));
/*  96 */     PartDefinition Tooth_r3 = Tooth.m_171599_("Tooth_r3", CubeListBuilder.m_171558_().m_171514_(52, 63).m_171480_().m_171488_(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/*  97 */         PartPose.m_171423_(0.4198F, 5.7095F, 2.4983F, 0.0F, 0.0F, -3.1416F));
/*  98 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.1F, 2.6423F, 11.5809F));
/*  99 */     PartDefinition Body_r1 = Body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(54, 2).m_171480_().m_171488_(3.3F, -4.0F, 0.0F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 100 */         PartPose.m_171423_(-7.3728F, 6.1275F, -26.5338F, -0.5589F, -0.7604F, -0.1774F));
/* 101 */     PartDefinition Body_r2 = Body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(54, 2).m_171488_(-3.3F, -4.0F, 0.0F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.01F)), 
/* 102 */         PartPose.m_171423_(5.1728F, 6.1275F, -26.5338F, -0.5589F, 0.7604F, 0.1774F));
/* 103 */     PartDefinition Body_r3 = Body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171488_(-0.4F, -4.0F, -4.4F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)), 
/* 104 */         PartPose.m_171423_(6.5123F, 1.1816F, -12.9253F, 0.1917F, 0.5469F, 0.1204F));
/* 105 */     PartDefinition Body_r4 = Body.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171480_().m_171488_(0.4F, -4.0F, -4.4F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 106 */         PartPose.m_171423_(-8.7123F, 1.1816F, -12.9253F, 0.1917F, -0.5469F, -0.1204F));
/* 107 */     PartDefinition Body_r5 = Body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171488_(5.2123F, -3.6F, -0.8F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)), 
/* 108 */         PartPose.m_171423_(-1.1F, 1.1816F, -12.9253F, -0.0699F, 0.9122F, -0.51F));
/* 109 */     PartDefinition Body_r6 = Body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171488_(0.0F, -2.7F, -4.0F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)), 
/* 110 */         PartPose.m_171423_(0.5738F, -3.8517F, -15.2241F, 0.4413F, 0.8127F, -0.6411F));
/* 111 */     PartDefinition Body_r7 = Body.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171480_().m_171488_(0.0F, -2.7F, -4.0F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 112 */         PartPose.m_171423_(-2.7738F, -3.8517F, -15.2241F, 0.4413F, -0.8127F, 0.6411F));
/* 113 */     PartDefinition Body_r8 = Body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171480_().m_171488_(-5.2123F, -3.6F, -0.8F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 114 */         PartPose.m_171423_(-1.1F, 1.1816F, -12.9253F, -0.0699F, -0.9122F, 0.51F));
/* 115 */     PartDefinition Body_r9 = Body.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171488_(0.0F, -2.7F, -4.0F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)), 
/* 116 */         PartPose.m_171423_(0.5738F, -1.8517F, -23.2241F, 0.4413F, 0.8127F, -0.6411F));
/* 117 */     PartDefinition Body_r10 = Body.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171480_().m_171488_(0.0F, -2.7F, -4.0F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(-2.7738F, -1.8517F, -23.2241F, 0.4413F, -0.8127F, 0.6411F));
/* 119 */     PartDefinition Body_r11 = Body.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171488_(5.2123F, -3.6F, -0.8F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)), 
/* 120 */         PartPose.m_171423_(-2.1F, 3.1816F, -20.9253F, -0.0699F, 0.9122F, -0.51F));
/* 121 */     PartDefinition Body_r12 = Body.m_171599_("Body_r12", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171480_().m_171488_(-5.2123F, -3.6F, -0.8F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 122 */         PartPose.m_171423_(-0.1F, 3.1816F, -20.9253F, -0.0699F, -0.9122F, 0.51F));
/* 123 */     PartDefinition Body_r13 = Body.m_171599_("Body_r13", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171480_().m_171488_(0.4F, -4.0F, -4.4F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(-7.7123F, 3.1816F, -20.9253F, 0.1917F, -0.5469F, -0.1204F));
/* 125 */     PartDefinition Body_r14 = Body.m_171599_("Body_r14", CubeListBuilder.m_171558_().m_171514_(48, 7).m_171488_(-0.4F, -4.0F, -4.4F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.01F)), 
/* 126 */         PartPose.m_171423_(5.5123F, 3.1816F, -20.9253F, 0.1917F, 0.5469F, 0.1204F));
/* 127 */     PartDefinition Body_r15 = Body.m_171599_("Body_r15", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-6.0F, -24.1739F, 26.3798F, 12.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 128 */         PartPose.m_171423_(-1.0802F, -28.7874F, -29.8501F, -1.6144F, 0.0F, 0.0F));
/* 129 */     PartDefinition Body_r16 = Body.m_171599_("Body_r16", CubeListBuilder.m_171558_().m_171514_(0, 47).m_171488_(-4.5F, -12.8475F, 23.0154F, 9.0F, 8.0F, 9.0F, new CubeDeformation(0.2F)), 
/* 130 */         PartPose.m_171423_(-1.0802F, -22.0765F, -32.4447F, -1.309F, 0.0F, 0.0F));
/* 131 */     PartDefinition Body_r17 = Body.m_171599_("Body_r17", CubeListBuilder.m_171558_().m_171514_(4, 47).m_171488_(-4.5F, -34.2355F, 2.9321F, 9.0F, 15.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 132 */         PartPose.m_171423_(-1.0802F, 12.6933F, 18.2972F, 1.4835F, 0.0F, 0.0F));
/* 133 */     PartDefinition Body_r18 = Body.m_171599_("Body_r18", CubeListBuilder.m_171558_().m_171514_(0, 50).m_171488_(-4.5F, -19.2401F, 4.8643F, 9.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 134 */         PartPose.m_171423_(-1.0802F, 10.5905F, 17.191F, 1.6144F, 0.0F, 0.0F));
/* 135 */     PartDefinition Body_r19 = Body.m_171599_("Body_r19", CubeListBuilder.m_171558_().m_171514_(0, 43).m_171488_(-4.5F, -26.3474F, 4.265F, 9.0F, 15.0F, 6.0F, new CubeDeformation(0.1F)), 
/* 136 */         PartPose.m_171423_(-1.0802F, 15.9106F, 15.2718F, 1.309F, 0.0F, 0.0F));
/* 137 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-5.563F, 6.7037F, -2.2139F));
/* 138 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-8.097F, -2.3564F, -14.4026F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(0, 27).m_171480_()
/* 139 */         .m_171488_(-8.6F, -6.3435F, -14.6022F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(3.0F, 28.0F, -14.0F, -1.6271F, 0.218F, 0.0166F));
/* 140 */     PartDefinition RightArm_r2 = RightArm.m_171599_("RightArm_r2", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171480_().m_171488_(0.2338F, 0.0821F, -0.7838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(0, 27).m_171480_()
/* 141 */         .m_171488_(0.2338F, -1.9179F, -0.7838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(-4.1869F, 15.331F, -13.9438F, -0.5798F, 0.218F, 0.0166F));
/* 142 */     PartDefinition RightArm_r3 = RightArm.m_171599_("RightArm_r3", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-0.1393F, -1.1049F, -0.7013F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 143 */         PartPose.m_171423_(-3.4579F, 14.5514F, -11.9746F, -1.8912F, 0.105F, -0.0809F));
/* 144 */     PartDefinition RightArm_r4 = RightArm.m_171599_("RightArm_r4", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171480_().m_171488_(-0.4F, 1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(0, 27).m_171480_()
/* 145 */         .m_171488_(-0.4F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(-4.9167F, 14.8269F, -13.4449F, -0.5967F, 0.4618F, -0.1104F));
/* 146 */     PartDefinition RightArm_r5 = RightArm.m_171599_("RightArm_r5", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-1.1072F, -0.9713F, -0.7694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 147 */         PartPose.m_171423_(-3.4579F, 14.5514F, -11.9746F, -1.9411F, 0.3212F, -0.3147F));
/* 148 */     PartDefinition RightArm_r6 = RightArm.m_171599_("RightArm_r6", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171480_().m_171488_(1.8941F, 0.2368F, -0.9519F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(0, 27).m_171480_()
/* 149 */         .m_171488_(1.8941F, -1.7632F, -0.9519F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(-4.1869F, 15.331F, -13.9438F, -0.4925F, -0.0962F, 0.0179F));
/* 150 */     PartDefinition RightArm_r7 = RightArm.m_171599_("RightArm_r7", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(0.7933F, -0.7726F, -0.8706F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 151 */         PartPose.m_171423_(-3.4579F, 14.5514F, -11.9746F, -1.8925F, -0.1166F, 0.1424F));
/* 152 */     PartDefinition RightArm_r8 = RightArm.m_171599_("RightArm_r8", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171480_().m_171488_(0.0F, 0.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(0, 27).m_171480_()
/* 153 */         .m_171488_(0.0F, -1.4F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(-6.3644F, 15.8582F, -12.783F, -0.6607F, 0.6279F, -0.1739F));
/* 154 */     PartDefinition RightArm_r9 = RightArm.m_171599_("RightArm_r9", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-1.9483F, -1.0621F, -0.7231F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 155 */         PartPose.m_171423_(-3.4579F, 14.5514F, -11.9746F, -2.0284F, 0.4876F, -0.535F));
/* 156 */     PartDefinition RightArm_r10 = RightArm.m_171599_("RightArm_r10", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171480_().m_171488_(-0.5F, -0.6F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(0, 27).m_171480_()
/* 157 */         .m_171488_(-0.5F, -2.6F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(-0.1391F, 15.9353F, -13.3166F, -0.5453F, -0.4452F, 0.0193F));
/* 158 */     PartDefinition RightArm_r11 = RightArm.m_171599_("RightArm_r11", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).m_171555_(false), 
/* 159 */         PartPose.m_171423_(-1.2176F, 14.794F, -11.0941F, -1.9765F, -0.4452F, 0.0193F));
/* 160 */     PartDefinition RightArm_r12 = RightArm.m_171599_("RightArm_r12", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-8.1F, -11.3186F, -9.0156F, 3.0F, 11.0F, 4.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/* 161 */         PartPose.m_171423_(3.9473F, 20.7595F, -3.1631F, -0.8029F, 0.0437F, 0.1047F));
/* 162 */     PartDefinition RightArm_r13 = RightArm.m_171599_("RightArm_r13", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171480_().m_171488_(-6.1F, -12.9468F, -8.4281F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 163 */         PartPose.m_171423_(5.2334F, 17.941F, 9.9158F, 0.0F, 0.0437F, 0.1047F));
/* 164 */     PartDefinition RightArm_r14 = RightArm.m_171599_("RightArm_r14", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171480_().m_171488_(0.0F, -1.0F, -2.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 165 */         PartPose.m_171423_(-2.0758F, 7.1713F, 3.3479F, -0.2618F, 0.0437F, 0.1047F));
/* 166 */     PartDefinition RightArm_r15 = RightArm.m_171599_("RightArm_r15", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-9.1F, -18.9468F, -11.4281F, 4.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 167 */         PartPose.m_171423_(5.2334F, 17.941F, 7.9158F, 0.0F, 0.0437F, 0.1047F));
/* 168 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(5.563F, 6.7037F, -2.2139F));
/* 169 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", 
/* 170 */         CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(5.097F, -2.3564F, -14.4026F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171514_(0, 27).m_171488_(4.6F, -6.3435F, -14.6022F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 171 */         PartPose.m_171423_(-3.0F, 28.0F, -14.0F, -1.6271F, -0.218F, -0.0166F));
/* 172 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", 
/* 173 */         CubeListBuilder.m_171558_().m_171514_(56, 59).m_171488_(-1.2338F, 0.0821F, -0.7838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(0, 27).m_171488_(-1.2338F, -1.9179F, -0.7838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)), 
/* 174 */         PartPose.m_171423_(4.1869F, 15.331F, -13.9438F, -0.5798F, -0.218F, -0.0166F));
/* 175 */     PartDefinition LeftArm_r3 = LeftArm.m_171599_("LeftArm_r3", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(-0.8607F, -1.1049F, -0.7013F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)), 
/* 176 */         PartPose.m_171423_(3.4579F, 14.5514F, -11.9746F, -1.8912F, -0.105F, 0.0809F));
/* 177 */     PartDefinition LeftArm_r4 = LeftArm.m_171599_("LeftArm_r4", 
/* 178 */         CubeListBuilder.m_171558_().m_171514_(56, 59).m_171488_(-0.6F, 1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(0, 27).m_171488_(-0.6F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)), 
/* 179 */         PartPose.m_171423_(4.9167F, 14.8269F, -13.4449F, -0.5967F, -0.4618F, 0.1104F));
/* 180 */     PartDefinition LeftArm_r5 = LeftArm.m_171599_("LeftArm_r5", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(0.1072F, -0.9713F, -0.7694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)), 
/* 181 */         PartPose.m_171423_(3.4579F, 14.5514F, -11.9746F, -1.9411F, -0.3212F, 0.3147F));
/* 182 */     PartDefinition LeftArm_r6 = LeftArm.m_171599_("LeftArm_r6", 
/* 183 */         CubeListBuilder.m_171558_().m_171514_(56, 59).m_171488_(-2.8941F, 0.2368F, -0.9519F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(0, 27).m_171488_(-2.8941F, -1.7632F, -0.9519F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)), 
/* 184 */         PartPose.m_171423_(4.1869F, 15.331F, -13.9438F, -0.4925F, 0.0962F, -0.0179F));
/* 185 */     PartDefinition LeftArm_r7 = LeftArm.m_171599_("LeftArm_r7", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(-1.7933F, -0.7726F, -0.8706F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)), 
/* 186 */         PartPose.m_171423_(3.4579F, 14.5514F, -11.9746F, -1.8925F, 0.1166F, -0.1424F));
/* 187 */     PartDefinition LeftArm_r8 = LeftArm.m_171599_("LeftArm_r8", 
/* 188 */         CubeListBuilder.m_171558_().m_171514_(56, 59).m_171488_(-1.0F, 0.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(0, 27).m_171488_(-1.0F, -1.4F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)), 
/* 189 */         PartPose.m_171423_(6.3644F, 15.8582F, -12.783F, -0.6607F, -0.6279F, 0.1739F));
/* 190 */     PartDefinition LeftArm_r9 = LeftArm.m_171599_("LeftArm_r9", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(0.9483F, -1.0621F, -0.7231F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)), 
/* 191 */         PartPose.m_171423_(3.4579F, 14.5514F, -11.9746F, -2.0284F, -0.4876F, 0.535F));
/* 192 */     PartDefinition LeftArm_r10 = LeftArm.m_171599_("LeftArm_r10", 
/* 193 */         CubeListBuilder.m_171558_().m_171514_(56, 59).m_171488_(-0.5F, -0.6F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171514_(0, 27).m_171488_(-0.5F, -2.6F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.3F)), 
/* 194 */         PartPose.m_171423_(0.1391F, 15.9353F, -13.3166F, -0.5453F, 0.4452F, -0.0193F));
/* 195 */     PartDefinition LeftArm_r11 = LeftArm.m_171599_("LeftArm_r11", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)), 
/* 196 */         PartPose.m_171423_(1.2176F, 14.794F, -11.0941F, -1.9765F, 0.4452F, -0.0193F));
/* 197 */     PartDefinition LeftArm_r12 = LeftArm.m_171599_("LeftArm_r12", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(5.1F, -11.3186F, -9.0156F, 3.0F, 11.0F, 4.0F, new CubeDeformation(-0.01F)), 
/* 198 */         PartPose.m_171423_(-3.9473F, 20.7595F, -3.1631F, -0.8029F, -0.0437F, -0.1047F));
/* 199 */     PartDefinition LeftArm_r13 = LeftArm.m_171599_("LeftArm_r13", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171488_(6.1F, -12.9468F, -8.4281F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.5F)), 
/* 200 */         PartPose.m_171423_(-5.2334F, 17.941F, 9.9158F, 0.0F, -0.0437F, -0.1047F));
/* 201 */     PartDefinition LeftArm_r14 = LeftArm.m_171599_("LeftArm_r14", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171488_(0.0F, -1.0F, -2.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.1F)), 
/* 202 */         PartPose.m_171423_(2.0758F, 7.1713F, 3.3479F, -0.2618F, -0.0437F, -0.1047F));
/* 203 */     PartDefinition LeftArm_r15 = LeftArm.m_171599_("LeftArm_r15", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(5.1F, -18.9468F, -11.4281F, 4.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 204 */         PartPose.m_171423_(-5.2334F, 17.941F, 7.9158F, 0.0F, -0.0437F, -0.1047F));
/* 205 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-5.2529F, 6.1541F, 13.3573F));
/* 206 */     PartDefinition RightArm_r16 = RightLeg.m_171599_("RightArm_r16", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171480_().m_171488_(-1.0F, -2.017F, -1.3706F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 207 */         PartPose.m_171423_(0.5964F, 8.6769F, 6.1213F, 0.1286F, 4.0E-4F, 0.1134F));
/* 208 */     PartDefinition RightArm_r17 = RightLeg.m_171599_("RightArm_r17", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171480_().m_171488_(1.0F, -2.8536F, -0.4876F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 209 */         PartPose.m_171423_(0.5964F, 8.6769F, 6.1213F, 0.3904F, 4.0E-4F, 0.1134F));
/* 210 */     PartDefinition RightLeg_r1 = RightLeg.m_171599_("RightLeg_r1", CubeListBuilder.m_171558_().m_171514_(56, 58).m_171480_().m_171488_(-7.47F, -7.0668F, 4.6905F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 211 */         PartPose.m_171423_(5.4411F, 20.1357F, 1.9816F, 2.0622F, 0.1388F, -0.001F));
/* 212 */     PartDefinition RightLeg_r2 = RightLeg.m_171599_("RightLeg_r2", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171480_().m_171488_(-7.4749F, -5.2871F, 4.5221F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 213 */         PartPose.m_171423_(5.371F, 21.0536F, 1.4727F, 1.8877F, 0.1388F, -0.001F));
/* 214 */     PartDefinition RightLeg_r3 = RightLeg.m_171599_("RightLeg_r3", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-7.4749F, -5.9712F, 5.477F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 215 */         PartPose.m_171423_(5.5836F, 23.3038F, 2.8266F, 1.5561F, 0.1388F, -0.001F));
/* 216 */     PartDefinition RightLeg_r4 = RightLeg.m_171599_("RightLeg_r4", CubeListBuilder.m_171558_().m_171514_(56, 58).m_171480_().m_171488_(-7.2705F, -7.1453F, 4.6786F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 217 */         PartPose.m_171423_(4.0779F, 20.0713F, -0.1922F, 2.0601F, 0.5228F, -0.0074F));
/* 218 */     PartDefinition RightLeg_r5 = RightLeg.m_171599_("RightLeg_r5", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171480_().m_171488_(-7.2691F, -5.2977F, 4.3733F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 219 */         PartPose.m_171423_(3.7844F, 20.8449F, -0.7114F, 1.8856F, 0.5228F, -0.0074F));
/* 220 */     PartDefinition RightLeg_r6 = RightLeg.m_171599_("RightLeg_r6", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-7.4691F, -5.9756F, 5.3663F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 221 */         PartPose.m_171423_(4.5247F, 23.1268F, 0.5052F, 1.554F, 0.5228F, -0.0074F));
/* 222 */     PartDefinition RightLeg_r7 = RightLeg.m_171599_("RightLeg_r7", CubeListBuilder.m_171558_().m_171514_(56, 58).m_171480_().m_171488_(-7.6477F, -6.8633F, 4.5886F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 223 */         PartPose.m_171423_(6.0072F, 20.2096F, 4.1516F, 2.0619F, -0.2451F, 0.0046F));
/* 224 */     PartDefinition RightLeg_r8 = RightLeg.m_171599_("RightLeg_r8", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171480_().m_171488_(-7.6262F, -5.0906F, 4.5631F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 225 */         PartPose.m_171423_(6.1127F, 21.2316F, 3.7105F, 1.8874F, -0.2451F, 0.0046F));
/* 226 */     PartDefinition RightLeg_r9 = RightLeg.m_171599_("RightLeg_r9", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-7.4262F, -5.7685F, 5.5561F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 227 */         PartPose.m_171423_(5.7981F, 23.4565F, 5.007F, 1.5558F, -0.2451F, 0.0046F));
/* 228 */     PartDefinition RightLeg_r10 = RightLeg.m_171599_("RightLeg_r10", CubeListBuilder.m_171558_().m_171514_(0, 50).m_171480_().m_171488_(-8.3F, -16.2611F, 7.4655F, 4.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 229 */         PartPose.m_171423_(4.3169F, 23.1307F, 0.2749F, 0.6632F, 0.1396F, 0.1047F));
/* 230 */     PartDefinition RightLeg_r11 = RightLeg.m_171599_("RightLeg_r11", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171480_().m_171488_(-7.8F, -8.5193F, 9.5513F, 3.0F, 9.0F, 3.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/* 231 */         PartPose.m_171423_(3.9406F, 14.8803F, -8.5252F, -0.2443F, 0.1396F, 0.1047F));
/* 232 */     PartDefinition RightLeg_r12 = RightLeg.m_171599_("RightLeg_r12", CubeListBuilder.m_171558_().m_171514_(0, 50).m_171480_().m_171488_(-8.8F, -18.9774F, 3.9074F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 233 */         PartPose.m_171423_(3.6492F, 18.2506F, -8.0807F, 0.0F, 0.1396F, 0.1047F));
/* 234 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_(), PartPose.m_171419_(5.2529F, 6.1541F, 13.3573F));
/* 235 */     PartDefinition LeftArm_r16 = LeftLeg.m_171599_("LeftArm_r16", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171488_(1.0F, -2.017F, -1.3706F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.1F)), 
/* 236 */         PartPose.m_171423_(-0.5964F, 8.6769F, 6.1213F, 0.1286F, -4.0E-4F, -0.1134F));
/* 237 */     PartDefinition LeftArm_r17 = LeftLeg.m_171599_("LeftArm_r17", CubeListBuilder.m_171558_().m_171514_(58, 0).m_171488_(-1.0F, -2.8536F, -0.4876F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.5F)), 
/* 238 */         PartPose.m_171423_(-0.5964F, 8.6769F, 6.1213F, 0.3904F, -4.0E-4F, -0.1134F));
/* 239 */     PartDefinition LeftLeg_r1 = LeftLeg.m_171599_("LeftLeg_r1", CubeListBuilder.m_171558_().m_171514_(56, 58).m_171488_(5.47F, -7.0668F, 4.6905F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.4F)), 
/* 240 */         PartPose.m_171423_(-5.4411F, 20.1357F, 1.9816F, 2.0622F, -0.1388F, 0.001F));
/* 241 */     PartDefinition LeftLeg_r2 = LeftLeg.m_171599_("LeftLeg_r2", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171488_(5.4749F, -5.2871F, 4.5221F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 242 */         PartPose.m_171423_(-5.371F, 21.0536F, 1.4727F, 1.8877F, -0.1388F, 0.001F));
/* 243 */     PartDefinition LeftLeg_r3 = LeftLeg.m_171599_("LeftLeg_r3", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(5.4749F, -5.9712F, 5.477F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.1F)), 
/* 244 */         PartPose.m_171423_(-5.5836F, 23.3038F, 2.8266F, 1.5561F, -0.1388F, 0.001F));
/* 245 */     PartDefinition LeftLeg_r4 = LeftLeg.m_171599_("LeftLeg_r4", CubeListBuilder.m_171558_().m_171514_(56, 58).m_171488_(5.2705F, -7.1453F, 4.6786F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.4F)), 
/* 246 */         PartPose.m_171423_(-4.0779F, 20.0713F, -0.1922F, 2.0601F, -0.5228F, 0.0074F));
/* 247 */     PartDefinition LeftLeg_r5 = LeftLeg.m_171599_("LeftLeg_r5", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171488_(5.2691F, -5.2977F, 4.3733F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 248 */         PartPose.m_171423_(-3.7844F, 20.8449F, -0.7114F, 1.8856F, -0.5228F, 0.0074F));
/* 249 */     PartDefinition LeftLeg_r6 = LeftLeg.m_171599_("LeftLeg_r6", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(5.4691F, -5.9756F, 5.3663F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.1F)), 
/* 250 */         PartPose.m_171423_(-4.5247F, 23.1268F, 0.5052F, 1.554F, -0.5228F, 0.0074F));
/* 251 */     PartDefinition LeftLeg_r7 = LeftLeg.m_171599_("LeftLeg_r7", CubeListBuilder.m_171558_().m_171514_(56, 58).m_171488_(5.6477F, -6.8633F, 4.5886F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.4F)), 
/* 252 */         PartPose.m_171423_(-6.0072F, 20.2096F, 4.1516F, 2.0619F, 0.2451F, -0.0046F));
/* 253 */     PartDefinition LeftLeg_r8 = LeftLeg.m_171599_("LeftLeg_r8", CubeListBuilder.m_171558_().m_171514_(56, 59).m_171488_(5.6262F, -5.0906F, 4.5631F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 254 */         PartPose.m_171423_(-6.1127F, 21.2316F, 3.7105F, 1.8874F, 0.2451F, -0.0046F));
/* 255 */     PartDefinition LeftLeg_r9 = LeftLeg.m_171599_("LeftLeg_r9", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(5.4262F, -5.7685F, 5.5561F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.1F)), 
/* 256 */         PartPose.m_171423_(-5.7981F, 23.4565F, 5.007F, 1.5558F, 0.2451F, -0.0046F));
/* 257 */     PartDefinition LeftLeg_r10 = LeftLeg.m_171599_("LeftLeg_r10", CubeListBuilder.m_171558_().m_171514_(0, 50).m_171488_(4.3F, -16.2611F, 7.4655F, 4.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 258 */         PartPose.m_171423_(-4.3169F, 23.1307F, 0.2749F, 0.6632F, -0.1396F, -0.1047F));
/* 259 */     PartDefinition LeftLeg_r11 = LeftLeg.m_171599_("LeftLeg_r11", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(4.8F, -8.5193F, 9.5513F, 3.0F, 9.0F, 3.0F, new CubeDeformation(-0.01F)), 
/* 260 */         PartPose.m_171423_(-3.9406F, 14.8803F, -8.5252F, -0.2443F, -0.1396F, -0.1047F));
/* 261 */     PartDefinition LeftLeg_r12 = LeftLeg.m_171599_("LeftLeg_r12", CubeListBuilder.m_171558_().m_171514_(0, 50).m_171488_(3.8F, -18.9774F, 3.9074F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 262 */         PartPose.m_171423_(-3.6492F, 18.2506F, -8.0807F, 0.0F, -0.1396F, -0.1047F));
/* 263 */     PartDefinition Tail = partdefinition.m_171599_("Tail", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.2F, 5.5F, 16.38F));
/* 264 */     PartDefinition Tail_r1 = Tail.m_171599_("Tail_r1", CubeListBuilder.m_171558_().m_171514_(1, 51).m_171488_(0.0F, 2.0F, -9.5F, 2.0F, 2.0F, 9.0F, new CubeDeformation(1.3F)), 
/* 265 */         PartPose.m_171423_(-0.8F, -5.5465F, 6.2411F, 0.2269F, 0.0F, 0.0F));
/* 266 */     PartDefinition Tail_r2 = Tail.m_171599_("Tail_r2", CubeListBuilder.m_171558_().m_171514_(36, 21).m_171480_().m_171488_(-3.7796F, -5.6728F, -3.5F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 267 */         PartPose.m_171423_(0.7F, -1.921F, 24.2434F, 1.5708F, -1.1257F, 3.1416F));
/* 268 */     PartDefinition Tail_r3 = Tail.m_171599_("Tail_r3", CubeListBuilder.m_171558_().m_171514_(37, 21).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 6.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 269 */         PartPose.m_171423_(-3.412F, -1.321F, 28.292F, 1.8379F, -1.1081F, 2.8448F));
/* 270 */     PartDefinition Tail_r4 = Tail.m_171599_("Tail_r4", CubeListBuilder.m_171558_().m_171514_(37, 21).m_171488_(-4.0F, 0.0F, -2.0F, 6.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 271 */         PartPose.m_171423_(3.812F, -1.321F, 28.292F, 1.8379F, 1.1081F, -2.8448F));
/* 272 */     PartDefinition Tail_r5 = Tail.m_171599_("Tail_r5", CubeListBuilder.m_171558_().m_171514_(36, 21).m_171488_(-2.2204F, -5.6728F, -3.5F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.1F)), 
/* 273 */         PartPose.m_171423_(-0.3F, -1.921F, 24.2434F, 1.5708F, 1.1257F, -3.1416F));
/* 274 */     PartDefinition Tail_r6 = Tail.m_171599_("Tail_r6", CubeListBuilder.m_171558_().m_171514_(36, 20).m_171488_(-4.5F, 0.0F, -4.5F, 5.0F, 0.0F, 7.0F, new CubeDeformation(0.1F)), 
/* 275 */         PartPose.m_171423_(1.2F, 0.629F, 18.8409F, -1.5708F, 1.1257F, -1.5708F));
/* 276 */     PartDefinition Tail_r7 = Tail.m_171599_("Tail_r7", CubeListBuilder.m_171558_().m_171514_(37, 20).m_171488_(-10.8F, -5.6F, -3.5F, 5.0F, 0.0F, 6.0F, new CubeDeformation(0.1F)), 
/* 277 */         PartPose.m_171423_(0.7F, 4.129F, 18.2409F, -1.5708F, 1.1257F, -1.5708F));
/* 278 */     PartDefinition Tail_r8 = Tail.m_171599_("Tail_r8", CubeListBuilder.m_171558_().m_171514_(37, 20).m_171488_(-10.8F, 5.6F, -3.5F, 5.0F, 0.0F, 6.0F, new CubeDeformation(0.1F)), 
/* 279 */         PartPose.m_171423_(0.7F, -5.629F, 18.8409F, 1.5708F, 1.1257F, 1.5708F));
/* 280 */     PartDefinition Tail_r9 = Tail.m_171599_("Tail_r9", CubeListBuilder.m_171558_().m_171514_(36, 20).m_171488_(-4.5F, 0.0F, -4.5F, 5.0F, 0.0F, 7.0F, new CubeDeformation(0.1F)), 
/* 281 */         PartPose.m_171423_(1.2F, -5.629F, 18.8409F, 1.5708F, 1.1257F, 1.5708F));
/* 282 */     PartDefinition Tail_r10 = Tail.m_171599_("Tail_r10", CubeListBuilder.m_171558_().m_171514_(0, 53).m_171488_(-1.0F, -0.2F, -4.8F, 2.0F, 2.0F, 9.0F, new CubeDeformation(1.8F)), 
/* 283 */         PartPose.m_171423_(0.2198F, -2.8427F, 20.6725F, -0.1658F, 0.0F, 0.0F));
/* 284 */     PartDefinition Tail_r11 = Tail.m_171599_("Tail_r11", CubeListBuilder.m_171558_().m_171514_(0, 53).m_171488_(-1.0F, 0.2F, -5.6F, 2.0F, 2.0F, 9.0F, new CubeDeformation(2.3F)), 
/* 285 */         PartPose.m_171423_(0.2198F, -3.9734F, 12.7623F, 0.0088F, 0.0F, 0.0F));
/* 286 */     PartDefinition Tail_r12 = Tail.m_171599_("Tail_r12", CubeListBuilder.m_171558_().m_171514_(0, 53).m_171488_(-1.0F, -0.8F, -6.5F, 2.0F, 2.0F, 9.0F, new CubeDeformation(1.3F)), 
/* 287 */         PartPose.m_171423_(0.2198F, -0.4733F, 28.8606F, -0.253F, 0.0F, 0.0F));
/* 288 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 293 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 294 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 295 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 296 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 297 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 298 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 299 */     this.Tail.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 303 */     this.RightArm.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 304 */     this.LeftLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 305 */     this.Head.f_104204_ = netHeadYaw / 57.295776F;
/* 306 */     this.Head.f_104203_ = headPitch / 57.295776F;
/* 307 */     this.LeftArm.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 308 */     this.RightLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelDivineDogTotality.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */