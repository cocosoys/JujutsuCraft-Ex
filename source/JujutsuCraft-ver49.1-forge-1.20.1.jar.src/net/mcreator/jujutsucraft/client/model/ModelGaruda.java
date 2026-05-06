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
/*     */ public class ModelGaruda<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_garuda"), "main");
/*     */   public final ModelPart BodyMain;
/*     */   
/*     */   public ModelGaruda(ModelPart root) {
/*  28 */     this.BodyMain = root.m_171324_("BodyMain");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition BodyMain = partdefinition.m_171599_("BodyMain", CubeListBuilder.m_171558_(), PartPose.m_171423_(-5.0F, 13.0F, 20.0F, -0.0894F, -0.2173F, 0.0193F));
/*  35 */     PartDefinition Head = BodyMain.m_171599_("Head", 
/*  36 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -2.3F, -6.3622F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(16, 0).m_171488_(-1.5F, -1.1F, -8.3622F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(22, 5)
/*  37 */         .m_171488_(-1.5F, -1.1F, -8.3622F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.05F)).m_171514_(0, 0).m_171488_(-2.9F, -1.3F, -4.3622F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171480_()
/*  38 */         .m_171488_(1.9F, -1.3F, -4.3622F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  39 */         PartPose.m_171419_(0.0F, -0.2F, -22.1378F));
/*  40 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -5.5328F, 27.7519F, 3.0F, 1.0F, 10.0F, new CubeDeformation(-0.4F)), 
/*  41 */         PartPose.m_171423_(0.0F, -0.1898F, 22.3716F, 2.9671F, 0.0F, 0.0F));
/*  42 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, 0.6049F, 28.2471F, 3.0F, 1.0F, 10.0F, new CubeDeformation(-0.4F)), 
/*  43 */         PartPose.m_171423_(0.0F, -0.1898F, 22.3716F, -3.0543F, 0.0F, 0.0F));
/*  44 */     PartDefinition Body1 = BodyMain.m_171599_("Body1", 
/*  45 */         CubeListBuilder.m_171558_().m_171514_(1, 24).m_171488_(-2.0F, -2.3483F, -0.8933F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-2.0F, -2.3483F, 2.6067F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  46 */         PartPose.m_171423_(0.0F, 0.3483F, -22.1067F, 0.0F, 0.0873F, 0.0F));
/*  47 */     PartDefinition Body1_r1 = Body1.m_171599_("Body1_r1", 
/*  48 */         CubeListBuilder.m_171558_().m_171514_(3, 18).m_171488_(4.664F, -20.6381F, -0.3651F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.41F)).m_171514_(0, 13).m_171488_(5.164F, -20.6381F, -1.3651F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.4F)), 
/*  49 */         PartPose.m_171423_(0.0F, -0.7381F, 22.3405F, 1.4278F, 0.2201F, -2.1539F));
/*  50 */     PartDefinition Body1_r2 = Body1.m_171599_("Body1_r2", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171480_().m_171488_(-7.164F, -20.6381F, -1.3651F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(3, 18).m_171480_()
/*  51 */         .m_171488_(-7.664F, -20.6381F, -0.3651F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.41F)).m_171555_(false), PartPose.m_171423_(0.0F, -0.7381F, 22.3405F, 1.4278F, -0.2201F, 2.1539F));
/*  52 */     PartDefinition Body1_r3 = Body1.m_171599_("Body1_r3", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.5F, -22.2338F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  53 */         PartPose.m_171423_(0.0F, -0.7381F, 22.3405F, 0.0F, 0.0F, 1.5708F));
/*  54 */     PartDefinition Body1_r4 = Body1.m_171599_("Body1_r4", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, 2.6102F, -21.996F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  55 */         PartPose.m_171423_(0.0F, -0.7381F, 22.3405F, -0.2618F, 0.0F, 0.0F));
/*  56 */     PartDefinition Body2 = Body1.m_171599_("Body2", 
/*  57 */         CubeListBuilder.m_171558_().m_171514_(1, 24).m_171488_(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-2.0F, -2.0F, 3.5F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  58 */         PartPose.m_171423_(0.0F, -0.3483F, 4.1067F, 0.0909F, 0.1722F, 0.023F));
/*  59 */     PartDefinition Body2_r1 = Body2.m_171599_("Body2_r1", 
/*  60 */         CubeListBuilder.m_171558_().m_171514_(3, 18).m_171488_(2.739F, 15.3357F, 1.6805F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.41F)).m_171514_(0, 13).m_171488_(3.239F, 15.3357F, 0.6805F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.4F)), 
/*  61 */         PartPose.m_171423_(0.0F, -0.3898F, 18.2338F, -1.4686F, 0.2415F, 1.845F));
/*  62 */     PartDefinition Body2_r2 = Body2.m_171599_("Body2_r2", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171480_().m_171488_(-5.239F, 15.3357F, 0.6805F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(3, 18).m_171480_()
/*  63 */         .m_171488_(-5.739F, 15.3357F, 1.6805F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.41F)).m_171555_(false), PartPose.m_171423_(0.0F, -0.3898F, 18.2338F, -1.4686F, -0.2415F, -1.845F));
/*  64 */     PartDefinition Body2_r3 = Body2.m_171599_("Body2_r3", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.5F, -17.7338F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  65 */         PartPose.m_171423_(0.0F, -0.3898F, 18.2338F, 0.0F, 0.0F, 1.5708F));
/*  66 */     PartDefinition Body2_r4 = Body2.m_171599_("Body2_r4", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, 1.3161F, -17.1664F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  67 */         PartPose.m_171423_(0.0F, -0.3898F, 18.2338F, -0.2618F, 0.0F, 0.0F));
/*  68 */     PartDefinition Body3 = Body2.m_171599_("Body3", 
/*  69 */         CubeListBuilder.m_171558_().m_171514_(1, 24).m_171488_(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-2.0F, -2.0F, 3.5F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(14, 11)
/*  70 */         .m_171488_(-2.0F, -2.0F, 8.5F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(1, 24).m_171488_(-2.0F, -2.0F, 5.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  71 */         PartPose.m_171423_(0.0F, 0.0F, 5.0F, 0.1843F, 0.2487F, 0.084F));
/*  72 */     PartDefinition Body3_r1 = Body3.m_171599_("Body3_r1", 
/*  73 */         CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -1.2721F, -7.5071F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)).m_171514_(24, 27).m_171488_(-0.5F, 0.022F, -12.3368F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  74 */         PartPose.m_171423_(0.0F, -0.3898F, 13.2338F, -0.2618F, 0.0F, 0.0F));
/*  75 */     PartDefinition Body3_r2 = Body3.m_171599_("Body3_r2", 
/*  76 */         CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.5F, -7.7338F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.2F)).m_171514_(24, 17).m_171488_(-0.1102F, -3.5F, -12.7338F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  77 */         PartPose.m_171423_(0.0F, -0.3898F, 13.2338F, 0.0F, 0.0F, 1.5708F));
/*  78 */     PartDefinition Body4 = Body3.m_171599_("Body4", 
/*  79 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-1.5F, -1.6156F, 1.154F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.5F, -1.6156F, 4.654F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  80 */         PartPose.m_171423_(0.0F, 0.1156F, 8.346F, 0.3043F, 0.2421F, 0.1251F));
/*  81 */     PartDefinition Body4_r1 = Body4.m_171599_("Body4_r1", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.0F, -3.2338F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  82 */         PartPose.m_171423_(0.0F, -0.5054F, 4.8878F, 0.0F, 0.0F, 1.5708F));
/*  83 */     PartDefinition Body4_r2 = Body4.m_171599_("Body4_r2", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -1.6299F, -3.2122F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  84 */         PartPose.m_171423_(0.0F, -0.5054F, 4.8878F, -0.2618F, 0.0F, 0.0F));
/*  85 */     PartDefinition Body5 = Body4.m_171599_("Body5", 
/*  86 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.5F, -1.5F, 3.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  87 */         PartPose.m_171423_(0.0F, -0.1156F, 6.154F, 0.2684F, 0.3042F, 0.0277F));
/*  88 */     PartDefinition Body5_r1 = Body5.m_171599_("Body5_r1", 
/*  89 */         CubeListBuilder.m_171558_().m_171514_(3, 17).m_171488_(1.3386F, 1.1819F, 5.6526F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.4F)).m_171514_(2, 17).m_171488_(1.3386F, 1.1819F, 1.6526F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.39F)), 
/*  90 */         PartPose.m_171423_(0.0F, -0.3898F, -1.2662F, 1.5708F, -1.1781F, -1.5708F));
/*  91 */     PartDefinition Body5_r2 = Body5.m_171599_("Body5_r2", CubeListBuilder.m_171558_().m_171514_(3, 17).m_171480_().m_171488_(-3.3386F, 1.1819F, 5.6526F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(2, 17).m_171480_()
/*  92 */         .m_171488_(-4.3386F, 1.1819F, 1.6526F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.39F)).m_171555_(false), PartPose.m_171423_(0.0F, -0.3898F, -1.2662F, 1.5708F, 1.1781F, 1.5708F));
/*  93 */     PartDefinition Body5_r3 = Body5.m_171599_("Body5_r3", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.0F, 1.7662F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  94 */         PartPose.m_171423_(0.0F, -0.3898F, -1.2662F, 0.0F, 0.0F, 1.5708F));
/*  95 */     PartDefinition Body5_r4 = Body5.m_171599_("Body5_r4", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -2.924F, 1.6174F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  96 */         PartPose.m_171423_(0.0F, -0.3898F, -1.2662F, -0.2618F, 0.0F, 0.0F));
/*  97 */     PartDefinition Body6 = Body5.m_171599_("Body6", 
/*  98 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.5F, -1.5F, 3.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  99 */         PartPose.m_171423_(0.0F, 0.0F, 5.1F, 0.2265F, 0.3476F, 0.0321F));
/* 100 */     PartDefinition Body6_r1 = Body6.m_171599_("Body6_r1", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.0F, 6.8662F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 101 */         PartPose.m_171423_(0.0F, -0.3898F, -6.3662F, 0.0F, 0.0F, 1.5708F));
/* 102 */     PartDefinition Body6_r2 = Body6.m_171599_("Body6_r2", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -4.244F, 6.5436F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 103 */         PartPose.m_171423_(0.0F, -0.3898F, -6.3662F, -0.2618F, 0.0F, 0.0F));
/* 104 */     PartDefinition Body7 = Body6.m_171599_("Body7", 
/* 105 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.5F, -1.5F, 3.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 106 */         PartPose.m_171423_(0.0F, 0.0F, 5.0F, 0.0083F, 0.3476F, 0.0321F));
/* 107 */     PartDefinition Body7_r1 = Body7.m_171599_("Body7_r1", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.0F, 11.8662F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 108 */         PartPose.m_171423_(0.0F, -0.3898F, -11.3662F, 0.0F, 0.0F, 1.5708F));
/* 109 */     PartDefinition Body7_r2 = Body7.m_171599_("Body7_r2", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -5.5381F, 11.3732F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 110 */         PartPose.m_171423_(0.0F, -0.3898F, -11.3662F, -0.2618F, 0.0F, 0.0F));
/* 111 */     PartDefinition Body8 = Body7.m_171599_("Body8", 
/* 112 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171488_(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.0F, -1.0F, 4.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 113 */         PartPose.m_171423_(0.0F, 0.0F, 4.4F, 0.001F, -0.2608F, -0.023F));
/* 114 */     PartDefinition Body8_r1 = Body8.m_171599_("Body8_r1", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -2.0F, 16.7662F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 115 */         PartPose.m_171423_(0.0F, -0.3898F, -15.7662F, 0.0F, 0.0F, 1.5708F));
/* 116 */     PartDefinition Body8_r2 = Body8.m_171599_("Body8_r2", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -6.48F, 16.4252F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 117 */         PartPose.m_171423_(0.0F, -0.3898F, -15.7662F, -0.2618F, 0.0F, 0.0F));
/* 118 */     PartDefinition Body9 = Body8.m_171599_("Body9", 
/* 119 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171488_(-1.0F, -1.0389F, 0.2914F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.0F, -1.0389F, 4.7914F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 120 */         PartPose.m_171423_(0.0F, 0.0389F, 5.7086F, 0.1542F, -0.5919F, -0.3002F));
/* 121 */     PartDefinition Body9_r1 = Body9.m_171599_("Body9_r1", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(10.7146F, -0.0324F, 18.5405F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.4F)), 
/* 122 */         PartPose.m_171423_(0.0F, -0.4287F, -21.4747F, 0.0F, -0.6109F, 0.0F));
/* 123 */     PartDefinition Body9_r2 = Body9.m_171599_("Body9_r2", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171480_().m_171488_(-12.7146F, -0.0324F, 18.5405F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(0.0F, -0.4287F, -21.4747F, 0.0F, 0.6109F, 0.0F));
/* 125 */     PartDefinition Body9_r3 = Body9.m_171599_("Body9_r3", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -2.0F, 22.7662F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 126 */         PartPose.m_171423_(0.0F, -0.4287F, -21.4747F, 0.0F, 0.0F, 1.5708F));
/* 127 */     PartDefinition Body9_r4 = Body9.m_171599_("Body9_r4", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -8.0329F, 22.2207F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 128 */         PartPose.m_171423_(0.0F, -0.4287F, -21.4747F, -0.2618F, 0.0F, 0.0F));
/* 129 */     PartDefinition Body10 = Body9.m_171599_("Body10", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -0.0389F, 6.2566F));
/* 130 */     PartDefinition Body10_r1 = Body10.m_171599_("Body10_r1", CubeListBuilder.m_171558_().m_171514_(1, 26).m_171480_().m_171488_(-2.2705F, -0.6102F, 31.1889F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(1, 26).m_171480_()
/* 131 */         .m_171488_(-2.4705F, -0.6102F, 27.6889F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(0.0F, -0.3898F, -27.7313F, 0.0F, 0.0873F, 0.0F));
/* 132 */     PartDefinition Body10_r2 = Body10.m_171599_("Body10_r2", 
/* 133 */         CubeListBuilder.m_171558_().m_171514_(1, 26).m_171488_(1.2705F, -0.6102F, 31.1889F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.25F)).m_171514_(1, 26).m_171488_(1.4705F, -0.6102F, 27.6889F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 134 */         PartPose.m_171423_(0.0F, -0.3898F, -27.7313F, 0.0F, -0.0873F, 0.0F));
/* 135 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 140 */     this.BodyMain.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 144 */     this.BodyMain.f_104204_ = netHeadYaw / 57.295776F;
/* 145 */     this.BodyMain.f_104203_ = headPitch / 57.295776F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelGaruda.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */