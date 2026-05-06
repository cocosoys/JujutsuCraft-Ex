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
/*     */ public class Modelnaoya_cursed_spirit1<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelnaoya_cursed_spirit_1"), "main");
/*     */   public final ModelPart Body3;
/*     */   public final ModelPart Body2;
/*     */   public final ModelPart LeftArm3;
/*     */   public final ModelPart LeftArm2;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightArm3;
/*     */   public final ModelPart RightArm2;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart Head;
/*     */   
/*     */   public Modelnaoya_cursed_spirit1(ModelPart root) {
/*  37 */     this.Body3 = root.m_171324_("Body3");
/*  38 */     this.Body2 = root.m_171324_("Body2");
/*  39 */     this.LeftArm3 = root.m_171324_("LeftArm3");
/*  40 */     this.LeftArm2 = root.m_171324_("LeftArm2");
/*  41 */     this.LeftArm = root.m_171324_("LeftArm");
/*  42 */     this.RightArm3 = root.m_171324_("RightArm3");
/*  43 */     this.RightArm2 = root.m_171324_("RightArm2");
/*  44 */     this.RightArm = root.m_171324_("RightArm");
/*  45 */     this.Head = root.m_171324_("Head");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  49 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  50 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  51 */     PartDefinition Body3 = partdefinition.m_171599_("Body3", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -5.6206F, 12.0432F));
/*  52 */     PartDefinition Body3_r1 = Body3.m_171599_("Body3_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -7.8401F, -31.6886F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.8F)), 
/*  53 */         PartPose.m_171423_(0.0F, 3.5272F, -2.6832F, -3.0543F, 0.0F, 0.0F));
/*  54 */     PartDefinition Body3_r2 = Body3.m_171599_("Body3_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -8.1262F, -0.6515F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-1.8F)).m_171555_(false), 
/*  55 */         PartPose.m_171423_(0.0F, 3.5272F, -2.6832F, -0.1745F, 0.0F, 0.0F));
/*  56 */     PartDefinition Body3_r3 = Body3.m_171599_("Body3_r3", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -0.3786F, -3.7733F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.75F)), 
/*  57 */         PartPose.m_171423_(0.0F, 3.5272F, -2.6832F, 0.4363F, 0.0F, -3.1416F));
/*  58 */     PartDefinition Body4 = Body3.m_171599_("Body4", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 23.0F));
/*  59 */     PartDefinition Body4_r1 = Body4.m_171599_("Body4_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -9.5722F, -54.4874F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.2F)), 
/*  60 */         PartPose.m_171423_(0.0F, 3.5272F, -25.6832F, 3.0543F, 0.0F, 0.0F));
/*  61 */     PartDefinition Body4_r2 = Body4.m_171599_("Body4_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -12.3538F, 21.8188F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-2.2F)).m_171555_(false), 
/*  62 */         PartPose.m_171423_(0.0F, 3.5272F, -25.6832F, -0.3491F, 0.0F, 0.0F));
/*  63 */     PartDefinition Body4_r3 = Body4.m_171599_("Body4_r3", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, 9.5208F, 16.8371F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.15F)), 
/*  64 */         PartPose.m_171423_(0.0F, 3.5272F, -25.6832F, 0.6109F, 0.0F, -3.1416F));
/*  65 */     PartDefinition Body5 = Body4.m_171599_("Body5", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 23.0F));
/*  66 */     PartDefinition Body5_r1 = Body5.m_171599_("Body5_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -8.4018F, -31.9124F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.1F)), 
/*  67 */         PartPose.m_171423_(0.0F, 14.5272F, -4.6832F, -3.098F, 0.0F, 0.0F));
/*  68 */     PartDefinition Body5_r2 = Body5.m_171599_("Body5_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -7.6416F, -0.2899F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-2.1F)).m_171555_(false), 
/*  69 */         PartPose.m_171423_(0.0F, 14.5272F, -4.6832F, -0.2182F, 0.0F, 0.0F));
/*  70 */     PartDefinition Body5_r3 = Body5.m_171599_("Body5_r3", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -0.7531F, -3.2986F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.95F)), 
/*  71 */         PartPose.m_171423_(0.0F, 14.5272F, -4.6832F, 0.48F, 0.0F, -3.1416F));
/*  72 */     PartDefinition Body6 = Body5.m_171599_("Body6", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 24.0F));
/*  73 */     PartDefinition Body6_r1 = Body6.m_171599_("Body6_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -9.5749F, -23.3553F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.5F)), 
/*  74 */         PartPose.m_171423_(0.0F, 17.5272F, 0.3168F, -2.9234F, 0.0F, 0.0F));
/*  75 */     PartDefinition Body6_r2 = Body6.m_171599_("Body6_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -4.2937F, -8.2518F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-2.5F)).m_171555_(false), 
/*  76 */         PartPose.m_171423_(0.0F, 17.5272F, 0.3168F, -0.0436F, 0.0F, 0.0F));
/*  77 */     PartDefinition Body6_r3 = Body6.m_171599_("Body6_r3", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -6.0475F, -10.1227F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.35F)), 
/*  78 */         PartPose.m_171423_(0.0F, 17.5272F, 0.3168F, 0.3054F, 0.0F, -3.1416F));
/*  79 */     PartDefinition Body7 = Body6.m_171599_("Body7", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 19.0F));
/*  80 */     PartDefinition Body7_r1 = Body7.m_171599_("Body7_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -7.15F, -22.852F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-4.1F)), 
/*  81 */         PartPose.m_171423_(0.0F, 20.5272F, -0.6832F, -2.8362F, 0.0F, 0.0F));
/*  82 */     PartDefinition Body7_r2 = Body7.m_171599_("Body7_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -6.5057F, -9.3655F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-4.1F)).m_171555_(false), 
/*  83 */         PartPose.m_171423_(0.0F, 20.5272F, -0.6832F, 0.0436F, 0.0F, 0.0F));
/*  84 */     PartDefinition Body7_r3 = Body7.m_171599_("Body7_r3", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -4.1992F, -11.771F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-3.95F)), 
/*  85 */         PartPose.m_171423_(0.0F, 20.5272F, -0.6832F, 0.2182F, 0.0F, -3.1416F));
/*  86 */     PartDefinition Body2 = partdefinition.m_171599_("Body2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-14.375F, -4.5F, -1.25F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-1.4F)).m_171555_(false), 
/*  87 */         PartPose.m_171419_(-0.625F, -5.25F, -13.7729F));
/*  88 */     PartDefinition Body2_r1 = Body2.m_171599_("Body2_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -10.0F, -11.0F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.35F)), 
/*  89 */         PartPose.m_171423_(0.625F, -3.797F, 8.8722F, 0.2618F, 0.0F, -3.1416F));
/*  90 */     PartDefinition Body2_r2 = Body2.m_171599_("Body2_r2", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.375F, -10.0F, -11.25F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.4F)), 
/*  91 */         PartPose.m_171423_(1.0F, -3.75F, 18.5846F, -2.8798F, 0.0F, 0.0F));
/*  92 */     PartDefinition LeftArm3 = partdefinition.m_171599_("LeftArm3", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.0F, 9.8556F, 9.8729F));
/*  93 */     PartDefinition LeftArm_r1 = LeftArm3.m_171599_("LeftArm_r1", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-1.2217F, -3.5427F, -3.2219F, 5.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)), 
/*  94 */         PartPose.m_171423_(22.4883F, 14.1718F, -1.3733F, -1.8033F, 0.1353F, 0.6054F));
/*  95 */     PartDefinition LeftArm_r2 = LeftArm3.m_171599_("LeftArm_r2", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-0.6416F, -3.4404F, -2.1709F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  96 */         PartPose.m_171423_(22.4883F, 14.1718F, -1.3733F, -1.2233F, 0.5067F, 0.4383F));
/*  97 */     PartDefinition LeftArm_r3 = LeftArm3.m_171599_("LeftArm_r3", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-0.2458F, -1.4331F, -2.1402F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  98 */         PartPose.m_171423_(22.4883F, 14.1718F, -1.3733F, -1.2198F, 0.6506F, 0.3866F));
/*  99 */     PartDefinition LeftArm_r4 = LeftArm3.m_171599_("LeftArm_r4", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-0.635F, 0.5856F, -2.1572F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 100 */         PartPose.m_171423_(22.4883F, 14.1718F, -1.3733F, -1.0159F, 0.7647F, 0.6368F));
/* 101 */     PartDefinition LeftArm_r5 = LeftArm3.m_171599_("LeftArm_r5", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-2.0156F, 2.4193F, -2.0611F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 102 */         PartPose.m_171423_(22.4883F, 14.1718F, -1.3733F, -0.6133F, 1.0965F, 0.5826F));
/* 103 */     PartDefinition LeftArm_r6 = LeftArm3.m_171599_("LeftArm_r6", CubeListBuilder.m_171558_().m_171514_(131, 50).m_171488_(-3.9967F, -3.8575F, -2.4226F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 104 */         PartPose.m_171423_(22.4883F, 14.1718F, -1.3733F, -1.4158F, 0.6492F, 0.0623F));
/* 105 */     PartDefinition LeftArm_r7 = LeftArm3.m_171599_("LeftArm_r7", CubeListBuilder.m_171558_().m_171514_(130, 49).m_171488_(-8.1594F, -5.9151F, 0.1063F, 16.0F, 6.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 106 */         PartPose.m_171423_(14.762F, 7.8055F, -0.4659F, -1.1788F, 0.2782F, 0.724F));
/* 107 */     PartDefinition LeftArm_r8 = LeftArm3.m_171599_("LeftArm_r8", CubeListBuilder.m_171558_().m_171514_(129, 48).m_171488_(-20.6429F, -10.9391F, -3.4203F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 108 */         PartPose.m_171423_(14.762F, 8.8055F, -2.4659F, -1.7148F, -0.4436F, 0.6424F));
/* 109 */     PartDefinition LeftArm2 = partdefinition.m_171599_("LeftArm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(8.0F, 9.8556F, -2.6271F));
/* 110 */     PartDefinition LeftArm_r9 = LeftArm2.m_171599_("LeftArm_r9", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-1.3706F, -3.4679F, -3.1082F, 5.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)), 
/* 111 */         PartPose.m_171423_(19.3228F, 12.7456F, -6.6508F, -1.6893F, 0.193F, 0.8332F));
/* 112 */     PartDefinition LeftArm_r10 = LeftArm2.m_171599_("LeftArm_r10", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-0.7628F, -3.3424F, -2.1911F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 113 */         PartPose.m_171423_(19.3228F, 12.7456F, -6.6508F, -1.0908F, 0.5824F, 0.7156F));
/* 114 */     PartDefinition LeftArm_r11 = LeftArm2.m_171599_("LeftArm_r11", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-0.3622F, -1.387F, -2.1903F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 115 */         PartPose.m_171423_(19.3228F, 12.7456F, -6.6508F, -1.0651F, 0.7336F, 0.6933F));
/* 116 */     PartDefinition LeftArm_r12 = LeftArm2.m_171599_("LeftArm_r12", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-0.8342F, 0.3689F, -2.1538F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 117 */         PartPose.m_171423_(19.3228F, 12.7456F, -6.6508F, -0.7678F, 0.8192F, 1.0152F));
/* 118 */     PartDefinition LeftArm_r13 = LeftArm2.m_171599_("LeftArm_r13", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-2.4766F, 2.0817F, -1.7171F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 119 */         PartPose.m_171423_(19.3228F, 12.7456F, -6.6508F, -0.1037F, 1.1567F, 1.2323F));
/* 120 */     PartDefinition LeftArm_r14 = LeftArm2.m_171599_("LeftArm_r14", CubeListBuilder.m_171558_().m_171514_(131, 50).m_171488_(-4.1005F, -3.5791F, -2.3746F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 121 */         PartPose.m_171423_(19.3228F, 12.7456F, -6.6508F, -1.3484F, 0.7463F, 0.3149F));
/* 122 */     PartDefinition LeftArm_r15 = LeftArm2.m_171599_("LeftArm_r15", CubeListBuilder.m_171558_().m_171514_(130, 49).m_171488_(-15.2965F, -3.3362F, -2.4377F, 16.0F, 6.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 123 */         PartPose.m_171423_(17.2525F, 11.1356F, -3.8839F, -1.3484F, 0.7463F, 0.664F));
/* 124 */     PartDefinition LeftArm_r16 = LeftArm2.m_171599_("LeftArm_r16", CubeListBuilder.m_171558_().m_171514_(129, 48).m_171488_(-16.3218F, -9.7498F, -10.0062F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 125 */         PartPose.m_171423_(7.3F, 10.6202F, -3.9823F, -1.7821F, -0.3247F, 0.5839F));
/* 126 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(6.0928F, 8.9524F, -10.4774F));
/* 127 */     PartDefinition LeftArm_r17 = LeftArm.m_171599_("LeftArm_r17", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-1.4513F, -2.9647F, -2.7993F, 5.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)), 
/* 128 */         PartPose.m_171423_(14.0703F, 13.411F, -17.9441F, -0.6752F, 0.6652F, 1.2154F));
/* 129 */     PartDefinition LeftArm_r18 = LeftArm.m_171599_("LeftArm_r18", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-0.6571F, -2.7581F, -2.2424F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 130 */         PartPose.m_171423_(14.0703F, 13.411F, -17.9441F, 0.3004F, 0.9129F, 1.6753F));
/* 131 */     PartDefinition LeftArm_r19 = LeftArm.m_171599_("LeftArm_r19", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-0.1798F, -0.823F, -2.2517F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 132 */         PartPose.m_171423_(14.0703F, 13.411F, -17.9441F, 0.5399F, 0.9417F, 1.9249F));
/* 133 */     PartDefinition LeftArm_r20 = LeftArm.m_171599_("LeftArm_r20", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-0.5528F, 0.8779F, -2.2834F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 134 */         PartPose.m_171423_(14.0703F, 13.411F, -17.9441F, 0.7105F, 0.7146F, 2.0597F));
/* 135 */     PartDefinition LeftArm_r21 = LeftArm.m_171599_("LeftArm_r21", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171488_(-2.0379F, 2.4068F, -1.9558F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 136 */         PartPose.m_171423_(14.0703F, 13.411F, -17.9441F, 1.4601F, 0.6095F, 2.4936F));
/* 137 */     PartDefinition LeftArm_r22 = LeftArm.m_171599_("LeftArm_r22", CubeListBuilder.m_171558_().m_171514_(131, 50).m_171488_(-3.9598F, -3.0F, -2.3777F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 138 */         PartPose.m_171423_(14.0703F, 13.411F, -17.9441F, 0.657F, 1.2106F, 2.0866F));
/* 139 */     PartDefinition LeftArm_r23 = LeftArm.m_171599_("LeftArm_r23", CubeListBuilder.m_171558_().m_171514_(130, 49).m_171488_(-11.7681F, -5.5539F, -2.5768F, 16.0F, 6.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 140 */         PartPose.m_171423_(11.7853F, 9.7568F, -11.9908F, 0.2111F, 0.7574F, 1.5449F));
/* 141 */     PartDefinition LeftArm_r24 = LeftArm.m_171599_("LeftArm_r24", CubeListBuilder.m_171558_().m_171514_(129, 48).m_171488_(-16.9809F, -8.077F, -11.6116F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 142 */         PartPose.m_171423_(10.2853F, 7.1587F, -11.9908F, -1.9168F, 0.366F, 0.1199F));
/* 143 */     PartDefinition RightArm3 = partdefinition.m_171599_("RightArm3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-7.0F, 9.8556F, 9.8729F));
/* 144 */     PartDefinition RightArm_r1 = RightArm3.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-3.7783F, -3.5427F, -3.2219F, 5.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 145 */         PartPose.m_171423_(-22.4883F, 14.1718F, -1.3733F, -1.8033F, -0.1353F, -0.6054F));
/* 146 */     PartDefinition RightArm_r2 = RightArm3.m_171599_("RightArm_r2", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-4.3584F, -3.4404F, -2.1709F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 147 */         PartPose.m_171423_(-22.4883F, 14.1718F, -1.3733F, -1.2233F, -0.5067F, -0.4383F));
/* 148 */     PartDefinition RightArm_r3 = RightArm3.m_171599_("RightArm_r3", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-4.7542F, -1.4331F, -2.1402F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 149 */         PartPose.m_171423_(-22.4883F, 14.1718F, -1.3733F, -1.2198F, -0.6506F, -0.3866F));
/* 150 */     PartDefinition RightArm_r4 = RightArm3.m_171599_("RightArm_r4", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-4.365F, 0.5856F, -2.1572F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 151 */         PartPose.m_171423_(-22.4883F, 14.1718F, -1.3733F, -1.0159F, -0.7647F, -0.6368F));
/* 152 */     PartDefinition RightArm_r5 = RightArm3.m_171599_("RightArm_r5", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-2.9844F, 2.4193F, -2.0611F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 153 */         PartPose.m_171423_(-22.4883F, 14.1718F, -1.3733F, -0.6133F, -1.0965F, -0.5826F));
/* 154 */     PartDefinition RightArm_r6 = RightArm3.m_171599_("RightArm_r6", CubeListBuilder.m_171558_().m_171514_(131, 50).m_171480_().m_171488_(-1.0033F, -3.8575F, -2.4226F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 155 */         PartPose.m_171423_(-22.4883F, 14.1718F, -1.3733F, -1.4158F, -0.6492F, -0.0623F));
/* 156 */     PartDefinition RightArm_r7 = RightArm3.m_171599_("RightArm_r7", CubeListBuilder.m_171558_().m_171514_(130, 49).m_171480_().m_171488_(-7.8406F, -5.9151F, 0.1063F, 16.0F, 6.0F, 5.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 157 */         PartPose.m_171423_(-14.762F, 7.8055F, -0.4659F, -1.1788F, -0.2782F, -0.724F));
/* 158 */     PartDefinition RightArm_r8 = RightArm3.m_171599_("RightArm_r8", CubeListBuilder.m_171558_().m_171514_(129, 48).m_171480_().m_171488_(0.6429F, -10.9391F, -3.4203F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 159 */         PartPose.m_171423_(-14.762F, 8.8055F, -2.4659F, -1.7148F, 0.4436F, -0.6424F));
/* 160 */     PartDefinition RightArm2 = partdefinition.m_171599_("RightArm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-8.0F, 9.8556F, -2.6271F));
/* 161 */     PartDefinition RightArm_r9 = RightArm2.m_171599_("RightArm_r9", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-3.6294F, -3.4679F, -3.1082F, 5.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 162 */         PartPose.m_171423_(-19.3228F, 12.7456F, -6.6508F, -1.6893F, -0.193F, -0.8332F));
/* 163 */     PartDefinition RightArm_r10 = RightArm2.m_171599_("RightArm_r10", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-4.2372F, -3.3424F, -2.1911F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 164 */         PartPose.m_171423_(-19.3228F, 12.7456F, -6.6508F, -1.0908F, -0.5824F, -0.7156F));
/* 165 */     PartDefinition RightArm_r11 = RightArm2.m_171599_("RightArm_r11", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-4.6378F, -1.387F, -2.1903F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 166 */         PartPose.m_171423_(-19.3228F, 12.7456F, -6.6508F, -1.0651F, -0.7336F, -0.6933F));
/* 167 */     PartDefinition RightArm_r12 = RightArm2.m_171599_("RightArm_r12", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-4.1658F, 0.3689F, -2.1538F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 168 */         PartPose.m_171423_(-19.3228F, 12.7456F, -6.6508F, -0.7678F, -0.8192F, -1.0152F));
/* 169 */     PartDefinition RightArm_r13 = RightArm2.m_171599_("RightArm_r13", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-2.5234F, 2.0817F, -1.7171F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 170 */         PartPose.m_171423_(-19.3228F, 12.7456F, -6.6508F, -0.1037F, -1.1567F, -1.2323F));
/* 171 */     PartDefinition RightArm_r14 = RightArm2.m_171599_("RightArm_r14", CubeListBuilder.m_171558_().m_171514_(131, 50).m_171480_().m_171488_(-0.8995F, -3.5791F, -2.3746F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 172 */         PartPose.m_171423_(-19.3228F, 12.7456F, -6.6508F, -1.3484F, -0.7463F, -0.3149F));
/* 173 */     PartDefinition RightArm_r15 = RightArm2.m_171599_("RightArm_r15", CubeListBuilder.m_171558_().m_171514_(130, 49).m_171480_().m_171488_(-0.7035F, -3.3362F, -2.4377F, 16.0F, 6.0F, 5.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 174 */         PartPose.m_171423_(-17.2525F, 11.1356F, -3.8839F, -1.3484F, -0.7463F, -0.664F));
/* 175 */     PartDefinition RightArm_r16 = RightArm2.m_171599_("RightArm_r16", CubeListBuilder.m_171558_().m_171514_(129, 48).m_171480_().m_171488_(-3.6782F, -9.7498F, -10.0062F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 176 */         PartPose.m_171423_(-7.3F, 10.6202F, -3.9823F, -1.7821F, 0.3247F, -0.5839F));
/* 177 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-6.0928F, 8.9524F, -10.4774F));
/* 178 */     PartDefinition RightArm_r17 = RightArm.m_171599_("RightArm_r17", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-3.5487F, -2.9647F, -2.7993F, 5.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 179 */         PartPose.m_171423_(-14.0703F, 13.411F, -17.9441F, -0.6752F, -0.6652F, -1.2154F));
/* 180 */     PartDefinition RightArm_r18 = RightArm.m_171599_("RightArm_r18", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-4.3429F, -2.7581F, -2.2424F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 181 */         PartPose.m_171423_(-14.0703F, 13.411F, -17.9441F, 0.3004F, -0.9129F, -1.6753F));
/* 182 */     PartDefinition RightArm_r19 = RightArm.m_171599_("RightArm_r19", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-4.8202F, -0.823F, -2.2517F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 183 */         PartPose.m_171423_(-14.0703F, 13.411F, -17.9441F, 0.5399F, -0.9417F, -1.9249F));
/* 184 */     PartDefinition RightArm_r20 = RightArm.m_171599_("RightArm_r20", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-4.4472F, 0.8779F, -2.2834F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 185 */         PartPose.m_171423_(-14.0703F, 13.411F, -17.9441F, 0.7105F, -0.7146F, -2.0597F));
/* 186 */     PartDefinition RightArm_r21 = RightArm.m_171599_("RightArm_r21", CubeListBuilder.m_171558_().m_171514_(133, 52).m_171480_().m_171488_(-2.9621F, 2.4068F, -1.9558F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 187 */         PartPose.m_171423_(-14.0703F, 13.411F, -17.9441F, 1.4601F, -0.6095F, -2.4936F));
/* 188 */     PartDefinition RightArm_r22 = RightArm.m_171599_("RightArm_r22", CubeListBuilder.m_171558_().m_171514_(131, 50).m_171480_().m_171488_(-1.0402F, -3.0F, -2.3777F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 189 */         PartPose.m_171423_(-14.0703F, 13.411F, -17.9441F, 0.657F, -1.2106F, -2.0866F));
/* 190 */     PartDefinition RightArm_r23 = RightArm.m_171599_("RightArm_r23", CubeListBuilder.m_171558_().m_171514_(130, 49).m_171480_().m_171488_(-4.2319F, -5.5539F, -2.5768F, 16.0F, 6.0F, 5.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 191 */         PartPose.m_171423_(-11.7853F, 9.7568F, -11.9908F, 0.2111F, -0.7574F, -1.5449F));
/* 192 */     PartDefinition RightArm_r24 = RightArm.m_171599_("RightArm_r24", CubeListBuilder.m_171558_().m_171514_(129, 48).m_171480_().m_171488_(-3.0191F, -8.077F, -11.6116F, 20.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 193 */         PartPose.m_171423_(-10.2853F, 7.1587F, -11.9908F, -1.9168F, -0.366F, -0.1199F));
/* 194 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -4.7093F, -8.4062F));
/* 195 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(0, 94).m_171488_(-13.0F, -6.0F, -10.0F, 26.0F, 12.0F, 16.0F, new CubeDeformation(-0.25F)), 
/* 196 */         PartPose.m_171423_(0.0F, 5.1906F, -16.5302F, 1.7017F, 0.0F, 0.0F));
/* 197 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(13, 55).m_171488_(-13.0F, -6.0F, -13.0F, 26.0F, 12.0F, 19.0F, new CubeDeformation(-0.15F)), 
/* 198 */         PartPose.m_171423_(0.0F, -4.8684F, -16.9129F, 1.7017F, 0.0F, 3.1416F));
/* 199 */     PartDefinition Head_r3 = Head.m_171599_("Head_r3", CubeListBuilder.m_171558_().m_171514_(0, 94).m_171488_(-13.0F, -12.7169F, -8.8739F, 26.0F, 12.0F, 16.0F, new CubeDeformation(0.0F)), 
/* 200 */         PartPose.m_171423_(0.0F, -6.8008F, -18.3455F, -1.9635F, 0.0F, 3.1416F));
/* 201 */     PartDefinition Head_r4 = Head.m_171599_("Head_r4", CubeListBuilder.m_171558_().m_171514_(8, 7).m_171480_().m_171488_(-15.0F, -10.0F, -9.0F, 30.0F, 20.0F, 22.0F, new CubeDeformation(-4.1F)).m_171555_(false), 
/* 202 */         PartPose.m_171423_(0.0F, 7.7093F, -3.0171F, -1.9635F, 0.0F, 0.0F));
/* 203 */     PartDefinition Head_r5 = Head.m_171599_("Head_r5", CubeListBuilder.m_171558_().m_171514_(2, 52).m_171480_().m_171488_(-15.0F, -10.0F, -12.0F, 30.0F, 20.0F, 22.0F, new CubeDeformation(-4.1F)).m_171555_(false), 
/* 204 */         PartPose.m_171423_(0.0F, -9.2907F, -3.0171F, -1.1781F, 0.0F, 0.0F));
/* 205 */     PartDefinition Head_r6 = Head.m_171599_("Head_r6", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-15.0F, -10.0F, -25.0F, 30.0F, 19.0F, 22.0F, new CubeDeformation(-2.15F)).m_171555_(false), 
/* 206 */         PartPose.m_171423_(0.0F, 13.7093F, -4.0171F, -1.5708F, 0.0F, 0.0F));
/* 207 */     PartDefinition Head_r7 = Head.m_171599_("Head_r7", CubeListBuilder.m_171558_().m_171514_(129, 19).m_171488_(-6.0F, -2.0F, -6.5F, 12.0F, 3.0F, 12.0F, new CubeDeformation(-0.3F)).m_171514_(133, 35)
/* 208 */         .m_171488_(-3.0F, -3.0F, -4.5F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-0.3F)).m_171514_(133, 35).m_171488_(-3.0F, -4.3F, -4.5F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.2F)), 
/* 209 */         PartPose.m_171423_(-7.0F, 6.8225F, -22.3277F, 1.5708F, 0.1745F, -0.7854F));
/* 210 */     PartDefinition Head_r8 = Head.m_171599_("Head_r8", 
/* 211 */         CubeListBuilder.m_171558_().m_171514_(133, 35).m_171480_().m_171488_(-5.0F, -4.3F, -4.5F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.2F)).m_171555_(false).m_171514_(133, 35).m_171480_()
/* 212 */         .m_171488_(-5.0F, -3.0F, -4.5F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(129, 19).m_171480_().m_171488_(-6.0F, -2.0F, -6.5F, 12.0F, 3.0F, 12.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 213 */         PartPose.m_171423_(7.0F, 6.8225F, -22.3277F, 1.5708F, -0.1745F, 0.7854F));
/* 214 */     PartDefinition Head_r9 = Head.m_171599_("Head_r9", CubeListBuilder.m_171558_().m_171514_(133, 35).m_171488_(-3.1F, -3.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-0.3F)).m_171514_(133, 35)
/* 215 */         .m_171488_(-3.1F, -4.2F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.2F)).m_171514_(129, 19).m_171488_(-6.1F, -2.0F, -6.0F, 12.0F, 3.0F, 12.0F, new CubeDeformation(-0.3F)), 
/* 216 */         PartPose.m_171423_(-8.9347F, -3.8377F, -23.0097F, 1.5708F, 0.1309F, 0.1309F));
/* 217 */     PartDefinition Head_r10 = Head.m_171599_("Head_r10", 
/* 218 */         CubeListBuilder.m_171558_().m_171514_(133, 35).m_171480_().m_171488_(-4.9F, -4.2F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.2F)).m_171555_(false).m_171514_(133, 35).m_171480_()
/* 219 */         .m_171488_(-4.9F, -3.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(129, 19).m_171480_().m_171488_(-5.9F, -2.0F, -6.0F, 12.0F, 3.0F, 12.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 220 */         PartPose.m_171423_(8.9347F, -3.8377F, -23.0097F, 1.5708F, -0.1309F, -0.1309F));
/* 221 */     PartDefinition Head_r11 = Head.m_171599_("Head_r11", CubeListBuilder.m_171558_().m_171514_(133, 35).m_171488_(-3.0F, -3.7F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.2F)).m_171514_(133, 35)
/* 222 */         .m_171488_(-3.0F, -2.5F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-0.3F)).m_171514_(129, 19).m_171488_(-6.0F, -1.5F, -6.0F, 12.0F, 3.0F, 12.0F, new CubeDeformation(-0.3F)), 
/* 223 */         PartPose.m_171423_(0.0F, -11.2543F, -23.1616F, 1.5708F, 0.1309F, 1.5708F));
/* 224 */     PartDefinition Head_r12 = Head.m_171599_("Head_r12", 
/* 225 */         CubeListBuilder.m_171558_().m_171514_(140, 19).m_171488_(2.0F, -13.5F, 1.0F, 6.0F, 4.0F, 12.0F, new CubeDeformation(-0.3F)).m_171514_(133, 35).m_171488_(1.0F, -17.5F, 6.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-1.2F)).m_171514_(133, 35)
/* 226 */         .m_171488_(1.0F, -16.1F, 6.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(-0.3F)).m_171514_(128, 0).m_171488_(0.0F, -15.1F, 4.0F, 10.0F, 4.0F, 12.0F, new CubeDeformation(-0.3F)), 
/* 227 */         PartPose.m_171423_(-5.0F, 8.3623F, -11.3054F, 1.5708F, 0.0F, 0.0F));
/* 228 */     PartDefinition Head_r13 = Head.m_171599_("Head_r13", CubeListBuilder.m_171558_().m_171514_(0, 94).m_171488_(-13.0F, -7.0F, -9.5F, 26.0F, 12.0F, 16.0F, new CubeDeformation(-0.1F)), 
/* 229 */         PartPose.m_171423_(0.0F, 8.9654F, -13.3033F, -1.9635F, 0.0F, 0.0F));
/* 230 */     return LayerDefinition.m_171565_(meshdefinition, 256, 256);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 235 */     this.Body3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 236 */     this.Body2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 237 */     this.LeftArm3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 238 */     this.LeftArm2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 239 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 240 */     this.RightArm3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 241 */     this.RightArm2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 242 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 243 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 247 */     this.LeftArm3.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 248 */     this.RightArm2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 249 */     this.RightArm3.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 250 */     this.RightArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 251 */     this.LeftArm2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 252 */     this.LeftArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 253 */     this.Body3.f_104204_ = netHeadYaw / 57.295776F;
/* 254 */     this.Body3.f_104203_ = headPitch / 57.295776F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelnaoya_cursed_spirit1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */