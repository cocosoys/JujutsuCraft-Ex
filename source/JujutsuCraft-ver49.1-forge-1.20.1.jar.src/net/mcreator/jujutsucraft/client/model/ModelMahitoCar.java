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
/*     */ public class ModelMahitoCar<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_mahito_car"), "main");
/*     */   public final ModelPart tire;
/*     */   public final ModelPart rot45;
/*     */   public final ModelPart rot0;
/*     */   public final ModelPart handle;
/*     */   
/*     */   public ModelMahitoCar(ModelPart root) {
/*  31 */     this.tire = root.m_171324_("tire");
/*  32 */     this.rot45 = root.m_171324_("rot45");
/*  33 */     this.rot0 = root.m_171324_("rot0");
/*  34 */     this.handle = root.m_171324_("handle");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  38 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  39 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  40 */     PartDefinition tire = partdefinition.m_171599_("tire", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  41 */     PartDefinition tire1 = tire.m_171599_("tire1", 
/*  42 */         CubeListBuilder.m_171558_().m_171514_(24, 62).m_171488_(1.0F, 4.5833F, -13.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62).m_171488_(-31.0F, 4.5833F, -13.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(25, 58)
/*  43 */         .m_171488_(2.0F, -2.4167F, -12.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(1.0F)).m_171514_(0, 0).m_171488_(-27.0F, -0.4167F, -10.0F, 28.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  44 */         .m_171488_(-27.0F, -0.4167F, 34.0F, 28.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(25, 58).m_171488_(-30.0F, -2.4167F, -12.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(1.0F)).m_171514_(0, 0)
/*  45 */         .m_171488_(-30.0F, -3.4167F, -12.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(24, 62).m_171488_(1.0F, -4.4167F, -13.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62)
/*  46 */         .m_171488_(-31.0F, -4.4167F, -13.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  47 */         PartPose.m_171419_(13.0F, -5.5833F, -18.0F));
/*  48 */     PartDefinition tire2_r1 = tire1.m_171599_("tire2_r1", 
/*  49 */         CubeListBuilder.m_171558_().m_171514_(24, 62).m_171488_(-18.0F, -5.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62).m_171488_(-18.0F, 4.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62)
/*  50 */         .m_171488_(14.0F, -5.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62).m_171488_(14.0F, 4.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  51 */         PartPose.m_171423_(-13.0F, 0.5833F, -9.0F, 1.5708F, 0.0F, 0.0F));
/*  52 */     PartDefinition tire2 = tire.m_171599_("tire2", 
/*  53 */         CubeListBuilder.m_171558_().m_171514_(24, 62).m_171488_(1.0F, 4.5833F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62).m_171488_(-31.0F, 4.5833F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(25, 58)
/*  54 */         .m_171488_(2.0F, -2.4167F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(1.0F)).m_171514_(24, 60).m_171488_(-17.0F, -15.4167F, 5.0F, 8.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(25, 58)
/*  55 */         .m_171488_(-30.0F, -2.4167F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(1.0F)).m_171514_(24, 62).m_171488_(1.0F, -4.4167F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62)
/*  56 */         .m_171488_(-31.0F, -4.4167F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 66).m_171488_(-17.0F, -16.4167F, 5.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(24, 59)
/*  57 */         .m_171488_(-18.0F, -15.4167F, 5.0F, 1.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(24, 59).m_171488_(-9.0F, -15.4167F, 5.0F, 1.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(24, 66)
/*  58 */         .m_171488_(-17.0F, -7.4167F, 5.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  59 */         PartPose.m_171419_(13.0F, -5.5833F, 17.0F));
/*  60 */     PartDefinition tire3_r1 = tire2.m_171599_("tire3_r1", 
/*  61 */         CubeListBuilder.m_171558_().m_171514_(24, 62).m_171488_(14.0F, -5.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62).m_171488_(14.0F, 4.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62)
/*  62 */         .m_171488_(-18.0F, 4.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(24, 62).m_171488_(-18.0F, -5.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  63 */         PartPose.m_171423_(-13.0F, 0.5833F, 0.0F, 1.5708F, 0.0F, 0.0F));
/*  64 */     PartDefinition rot45 = partdefinition.m_171599_("rot45", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, -18.0F));
/*  65 */     PartDefinition cube_r4_r1 = rot45.m_171599_("cube_r4_r1", 
/*  66 */         CubeListBuilder.m_171558_().m_171514_(48, 120).m_171488_(-19.0F, -12.5355F, -32.5355F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(48, 120).m_171488_(12.0F, -12.5355F, -32.5355F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  67 */         PartPose.m_171423_(0.0F, -22.6422F, 15.6629F, 0.7854F, 0.0F, 0.0F));
/*  68 */     PartDefinition cube_r3_r1 = rot45.m_171599_("cube_r3_r1", 
/*  69 */         CubeListBuilder.m_171558_().m_171514_(48, 120).m_171488_(-19.0F, -12.5355F, 11.5925F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(48, 120).m_171488_(12.0F, -12.5355F, 11.5925F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  70 */         PartPose.m_171423_(0.0F, 8.5611F, 28.5878F, 0.7854F, 0.0F, 0.0F));
/*  71 */     PartDefinition cube_r2_r1 = rot45.m_171599_("cube_r2_r1", 
/*  72 */         CubeListBuilder.m_171558_().m_171514_(48, 120).m_171488_(-19.0F, -14.5355F, -20.6635F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(48, 120).m_171488_(12.0F, -14.5355F, -20.6635F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  73 */         PartPose.m_171423_(0.0F, -15.6616F, 18.5544F, 0.7854F, 0.0F, 0.0F));
/*  74 */     PartDefinition cube_r1_r1 = rot45.m_171599_("cube_r1_r1", 
/*  75 */         CubeListBuilder.m_171558_().m_171514_(48, 120).m_171488_(-19.0F, -14.5355F, 23.3365F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(48, 120).m_171488_(12.0F, -14.5355F, 23.3365F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  76 */         PartPose.m_171423_(0.0F, 15.4511F, 31.4417F, 0.7854F, 0.0F, 0.0F));
/*  77 */     PartDefinition rot0 = partdefinition.m_171599_("rot0", 
/*  78 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.0F, -0.52F, -10.16F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-25.0F, 5.48F, 8.84F, 24.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)).m_171514_(25, 47)
/*  79 */         .m_171488_(-24.0F, 4.48F, 8.84F, 22.0F, 1.0F, 25.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-25.0F, -10.52F, 9.84F, 1.0F, 16.0F, 24.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  80 */         .m_171488_(-23.0F, -11.52F, 7.84F, 20.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-3.0F, -26.52F, 7.84F, 2.0F, 33.0F, 2.0F, new CubeDeformation(0.1F)).m_171514_(81, 51)
/*  81 */         .m_171488_(-3.0F, -10.52F, 8.84F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.11F)).m_171514_(81, 51).m_171480_().m_171488_(-24.0F, -10.52F, 8.84F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.11F)).m_171555_(false).m_171514_(0, 0)
/*  82 */         .m_171488_(-25.0F, -26.52F, 7.84F, 2.0F, 33.0F, 2.0F, new CubeDeformation(0.1F)).m_171514_(0, 0).m_171488_(-2.0F, -10.52F, 33.84F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  83 */         .m_171488_(-25.0F, -10.52F, 33.84F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-2.0F, -10.52F, 9.84F, 1.0F, 16.0F, 24.0F, new CubeDeformation(0.0F)).m_171514_(50, 26)
/*  84 */         .m_171488_(-2.0F, -10.52F, 9.84F, 0.0F, 16.0F, 24.0F, new CubeDeformation(0.01F)).m_171514_(50, 26).m_171480_().m_171488_(-24.0F, -10.52F, 9.84F, 0.0F, 16.0F, 24.0F, new CubeDeformation(0.01F)).m_171555_(false).m_171514_(0, 0)
/*  85 */         .m_171488_(-1.0F, -13.52F, 7.84F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(3, 43).m_171488_(-26.05F, -10.52F, -12.759F, 8.0F, 8.0F, 5.0F, new CubeDeformation(-1.5F)).m_171514_(3, 43).m_171480_()
/*  86 */         .m_171488_(-7.95F, -10.52F, -12.759F, 8.0F, 8.0F, 5.0F, new CubeDeformation(-1.5F)).m_171555_(false).m_171514_(0, 0).m_171488_(-29.0F, -13.52F, 7.84F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(48, 47)
/*  87 */         .m_171488_(-22.0F, 3.48F, 8.84F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(48, 47).m_171488_(-17.0F, 3.48F, 8.84F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(48, 47)
/*  88 */         .m_171488_(-8.0F, 3.48F, 8.84F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-6.0F, -26.52F, 34.84F, 5.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  89 */         .m_171488_(-25.0F, -26.52F, 34.84F, 5.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-20.0F, -17.52F, 34.84F, 14.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  90 */         .m_171488_(-20.0F, -26.52F, 34.84F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-25.0F, -9.52F, 33.84F, 24.0F, 15.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(51, 52)
/*  91 */         .m_171488_(-24.0F, -9.52F, 33.84F, 22.0F, 15.0F, 0.0F, new CubeDeformation(0.01F)).m_171514_(0, 0).m_171488_(-25.0F, -28.52F, 6.84F, 24.0F, 2.0F, 29.0F, new CubeDeformation(0.0F)).m_171514_(48, 47)
/*  92 */         .m_171488_(-23.0F, -5.52F, 18.84F, 20.0F, 10.0F, 12.0F, new CubeDeformation(0.0F)).m_171514_(48, 47).m_171488_(-23.0F, -17.52F, 30.84F, 20.0F, 22.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(0, 77)
/*  93 */         .m_171488_(-25.0F, -9.52F, -10.16F, 24.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)).m_171514_(0, 77).m_171488_(-25.0F, 4.48F, -10.16F, 24.0F, 2.0F, 19.0F, new CubeDeformation(0.0F)).m_171514_(0, 91)
/*  94 */         .m_171488_(-16.1F, 1.88F, -9.96F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 91).m_171480_().m_171488_(-12.9F, 1.88F, -9.96F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 91).m_171480_()
/*  95 */         .m_171488_(-12.9F, -5.88F, -9.96F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 91).m_171488_(-16.1F, -5.88F, -9.96F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 56)
/*  96 */         .m_171488_(-22.0F, -5.52F, -10.16F, 18.0F, 10.0F, 6.0F, new CubeDeformation(-0.01F)).m_171514_(13, 90).m_171488_(-25.0F, -5.52F, -10.16F, 3.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(13, 90).m_171480_()
/*  97 */         .m_171488_(-4.0F, -5.52F, -10.16F, 3.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(6, 83).m_171488_(-25.0F, -5.52F, -4.16F, 24.0F, 10.0F, 13.0F, new CubeDeformation(0.0F)).m_171514_(50, 51)
/*  98 */         .m_171488_(-25.0F, -11.52F, 8.84F, 24.0F, 16.0F, 0.0F, new CubeDeformation(0.01F)).m_171514_(0, 0).m_171488_(-32.0F, -0.52F, -10.16F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  99 */         .m_171488_(-1.0F, 2.712F, -14.016F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-32.0F, 2.712F, -14.016F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 100 */         .m_171488_(-1.0F, -0.52F, 33.936F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-32.0F, -0.52F, 33.936F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 101 */         .m_171488_(-1.0F, 6.016F, 0.408F, 7.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-32.0F, 6.016F, 0.408F, 7.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 102 */         .m_171488_(-1.0F, 3.016F, 30.408F, 7.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-32.0F, 3.016F, 30.408F, 7.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 103 */         .m_171488_(-1.0F, 3.016F, 43.408F, 7.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-32.0F, 3.016F, 43.408F, 7.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 104 */         .m_171488_(-1.0F, 3.016F, -0.592F, 7.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-32.0F, 3.016F, -0.592F, 7.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 105 */         PartPose.m_171419_(13.0F, 12.5F, -20.5F));
/* 106 */     PartDefinition rot4_r1 = rot0.m_171599_("rot4_r1", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171488_(-5.5082F, 1.07F, -4.8506F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 107 */         PartPose.m_171423_(-13.0F, -6.95F, -5.66F, 0.0F, 0.1745F, 0.0F));
/* 108 */     PartDefinition rot3_r1 = rot0.m_171599_("rot3_r1", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171488_(-7.8085F, 1.07F, -5.7331F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 109 */         PartPose.m_171423_(-13.0F, -6.95F, -5.66F, 0.0F, 0.3491F, 0.0F));
/* 110 */     PartDefinition rot4_r2 = rot0.m_171599_("rot4_r2", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171480_().m_171488_(4.8085F, 1.07F, -5.7331F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(-13.0F, -6.95F, -5.66F, 0.0F, -0.3491F, 0.0F));
/* 112 */     PartDefinition rot5_r1 = rot0.m_171599_("rot5_r1", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171480_().m_171488_(2.5082F, 1.07F, -4.8506F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 113 */         PartPose.m_171423_(-13.0F, -6.95F, -5.66F, 0.0F, -0.1745F, 0.0F));
/* 114 */     PartDefinition rot3_r2 = rot0.m_171599_("rot3_r2", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171480_().m_171488_(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 115 */         PartPose.m_171423_(-5.1111F, 3.38F, -8.8898F, 0.0F, -0.3491F, 0.0F));
/* 116 */     PartDefinition rot4_r3 = rot0.m_171599_("rot4_r3", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171480_().m_171488_(-3.1F, -1.5F, 0.2F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(-6.6F, 3.38F, -9.66F, 0.0F, -0.1745F, 0.0F));
/* 118 */     PartDefinition rot3_r3 = rot0.m_171599_("rot3_r3", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171488_(0.1F, -1.5F, 0.2F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 119 */         PartPose.m_171423_(-19.4F, 3.38F, -9.66F, 0.0F, 0.1745F, 0.0F));
/* 120 */     PartDefinition rot2_r1 = rot0.m_171599_("rot2_r1", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171488_(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 121 */         PartPose.m_171423_(-20.8889F, 3.38F, -8.8898F, 0.0F, 0.3491F, 0.0F));
/* 122 */     PartDefinition handle = partdefinition.m_171599_("handle", 
/* 123 */         CubeListBuilder.m_171558_().m_171514_(56, 49).m_171488_(-3.0F, -3.0033F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(51, 49).m_171488_(-2.0F, -3.0033F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(50, 49)
/* 124 */         .m_171488_(2.0F, -3.0033F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(56, 49).m_171488_(-2.0F, -0.4833F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)).m_171514_(55, 49)
/* 125 */         .m_171488_(-2.0F, 1.9967F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(57, 49).m_171488_(-0.5F, -2.0033F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 126 */         PartPose.m_171419_(0.0F, 1.9833F, -11.16F));
/* 127 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 132 */     this.tire.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 133 */     this.rot45.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 134 */     this.rot0.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 135 */     this.handle.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelMahitoCar.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */