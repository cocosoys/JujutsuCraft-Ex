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
/*     */ public class Modelball_maximum<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelball_maximum"), "main");
/*     */   public final ModelPart BallMain;
/*     */   
/*     */   public Modelball_maximum(ModelPart root) {
/*  28 */     this.BallMain = root.m_171324_("BallMain");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition BallMain = partdefinition.m_171599_("BallMain", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  35 */     PartDefinition Circle1 = BallMain.m_171599_("Circle1", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-64.0F, -96.0F, -128.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.4F)), PartPose.m_171419_(16.0F, 48.0F, -112.0F));
/*  36 */     PartDefinition Circle1_r1 = Circle1.m_171599_("Circle1_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.6606F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.4F)), 
/*  37 */         PartPose.m_171423_(-16.0F, -48.4865F, 111.4482F, -2.7489F, 0.0F, 0.0F));
/*  38 */     PartDefinition Circle1_r2 = Circle1.m_171599_("Circle1_r2", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.232F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.4F)), 
/*  39 */         PartPose.m_171423_(-16.0F, -48.0608F, 111.7327F, -2.3562F, 0.0F, 0.0F));
/*  40 */     PartDefinition Circle1_r3 = Circle1.m_171599_("Circle1_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.768F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.4F)), 
/*  41 */         PartPose.m_171423_(-16.0F, -47.7763F, 112.1584F, -1.9635F, 0.0F, 0.0F));
/*  42 */     PartDefinition Circle1_r4 = Circle1.m_171599_("Circle1_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.2511F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.4F)), 
/*  43 */         PartPose.m_171423_(-16.0F, -47.8578F, 111.7871F, -1.1781F, 0.0F, 0.0F));
/*  44 */     PartDefinition Circle1_r5 = Circle1.m_171599_("Circle1_r5", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -47.7489F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.4F)), 
/*  45 */         PartPose.m_171423_(-16.0F, -48.1422F, 112.2129F, -0.7854F, 0.0F, 0.0F));
/*  46 */     PartDefinition Circle1_r6 = Circle1.m_171599_("Circle1_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.0F, -128.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.4F)), 
/*  47 */         PartPose.m_171423_(-16.0F, -90.8605F, 8.5255F, -0.3927F, 0.0F, 0.0F));
/*  48 */     PartDefinition Circle2 = BallMain.m_171599_("Circle2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.0F, -240.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.3F)), 
/*  49 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -0.3927F, 0.0F));
/*  50 */     PartDefinition Circle2_r1 = Circle2.m_171599_("Circle2_r1", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.6606F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.3F)), 
/*  51 */         PartPose.m_171423_(0.0F, -0.4865F, -0.5518F, -2.7489F, 0.0F, 0.0F));
/*  52 */     PartDefinition Circle2_r2 = Circle2.m_171599_("Circle2_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.232F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.3F)), 
/*  53 */         PartPose.m_171423_(0.0F, -0.0608F, -0.2673F, -2.3562F, 0.0F, 0.0F));
/*  54 */     PartDefinition Circle2_r3 = Circle2.m_171599_("Circle2_r3", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -47.768F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.3F)), 
/*  55 */         PartPose.m_171423_(0.0F, 0.2237F, 0.1584F, -1.9635F, 0.0F, 0.0F));
/*  56 */     PartDefinition Circle2_r4 = Circle2.m_171599_("Circle2_r4", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.2511F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.3F)), 
/*  57 */         PartPose.m_171423_(0.0F, 0.1422F, -0.2129F, -1.1781F, 0.0F, 0.0F));
/*  58 */     PartDefinition Circle2_r5 = Circle2.m_171599_("Circle2_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.7489F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.3F)), 
/*  59 */         PartPose.m_171423_(0.0F, -0.1422F, 0.2129F, -0.7854F, 0.0F, 0.0F));
/*  60 */     PartDefinition Circle2_r6 = Circle2.m_171599_("Circle2_r6", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.0F, -128.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.3F)), 
/*  61 */         PartPose.m_171423_(0.0F, -42.8605F, -103.4745F, -0.3927F, 0.0F, 0.0F));
/*  62 */     PartDefinition Circle3 = BallMain.m_171599_("Circle3", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.0F, -240.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.2F)), 
/*  63 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
/*  64 */     PartDefinition Circle3_r1 = Circle3.m_171599_("Circle3_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.6606F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.2F)), 
/*  65 */         PartPose.m_171423_(0.0F, -0.4865F, -0.5518F, -2.7489F, 0.0F, 0.0F));
/*  66 */     PartDefinition Circle3_r2 = Circle3.m_171599_("Circle3_r2", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.232F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.2F)), 
/*  67 */         PartPose.m_171423_(0.0F, -0.0608F, -0.2673F, -2.3562F, 0.0F, 0.0F));
/*  68 */     PartDefinition Circle3_r3 = Circle3.m_171599_("Circle3_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.768F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.2F)), 
/*  69 */         PartPose.m_171423_(0.0F, 0.2237F, 0.1584F, -1.9635F, 0.0F, 0.0F));
/*  70 */     PartDefinition Circle3_r4 = Circle3.m_171599_("Circle3_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.2511F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.2F)), 
/*  71 */         PartPose.m_171423_(0.0F, 0.1422F, -0.2129F, -1.1781F, 0.0F, 0.0F));
/*  72 */     PartDefinition Circle3_r5 = Circle3.m_171599_("Circle3_r5", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -47.7489F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.2F)), 
/*  73 */         PartPose.m_171423_(0.0F, -0.1422F, 0.2129F, -0.7854F, 0.0F, 0.0F));
/*  74 */     PartDefinition Circle3_r6 = Circle3.m_171599_("Circle3_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.0F, -128.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.2F)), 
/*  75 */         PartPose.m_171423_(0.0F, -42.8605F, -103.4745F, -0.3927F, 0.0F, 0.0F));
/*  76 */     PartDefinition Circle4 = BallMain.m_171599_("Circle4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.0F, -240.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.1F)), 
/*  77 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -1.1781F, 0.0F));
/*  78 */     PartDefinition Circle4_r1 = Circle4.m_171599_("Circle4_r1", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.6606F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.1F)), 
/*  79 */         PartPose.m_171423_(0.0F, -0.4865F, -0.5518F, -2.7489F, 0.0F, 0.0F));
/*  80 */     PartDefinition Circle4_r2 = Circle4.m_171599_("Circle4_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.232F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.1F)), 
/*  81 */         PartPose.m_171423_(0.0F, -0.0608F, -0.2673F, -2.3562F, 0.0F, 0.0F));
/*  82 */     PartDefinition Circle4_r3 = Circle4.m_171599_("Circle4_r3", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -47.768F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.1F)), 
/*  83 */         PartPose.m_171423_(0.0F, 0.2237F, 0.1584F, -1.9635F, 0.0F, 0.0F));
/*  84 */     PartDefinition Circle4_r4 = Circle4.m_171599_("Circle4_r4", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.2511F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.1F)), 
/*  85 */         PartPose.m_171423_(0.0F, 0.1422F, -0.2129F, -1.1781F, 0.0F, 0.0F));
/*  86 */     PartDefinition Circle4_r5 = Circle4.m_171599_("Circle4_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.7489F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.1F)), 
/*  87 */         PartPose.m_171423_(0.0F, -0.1422F, 0.2129F, -0.7854F, 0.0F, 0.0F));
/*  88 */     PartDefinition Circle4_r6 = Circle4.m_171599_("Circle4_r6", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.0F, -128.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.1F)), 
/*  89 */         PartPose.m_171423_(0.0F, -42.8605F, -103.4745F, -0.3927F, 0.0F, 0.0F));
/*  90 */     PartDefinition Circle5 = BallMain.m_171599_("Circle5", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.0F, -240.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.1F)), 
/*  91 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
/*  92 */     PartDefinition Circle5_r1 = Circle5.m_171599_("Circle5_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.6606F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.1F)), 
/*  93 */         PartPose.m_171423_(0.0F, -0.4865F, -0.5518F, -2.7489F, 0.0F, 0.0F));
/*  94 */     PartDefinition Circle5_r2 = Circle5.m_171599_("Circle5_r2", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.232F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.1F)), 
/*  95 */         PartPose.m_171423_(0.0F, -0.0608F, -0.2673F, -2.3562F, 0.0F, 0.0F));
/*  96 */     PartDefinition Circle5_r3 = Circle5.m_171599_("Circle5_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.3394F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(0.0F)), 
/*  97 */         PartPose.m_171423_(0.0F, 0.3236F, 0.6606F, -1.5708F, 0.0F, 0.0F));
/*  98 */     PartDefinition Circle5_r4 = Circle5.m_171599_("Circle5_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.768F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.1F)), 
/*  99 */         PartPose.m_171423_(0.0F, 0.2237F, 0.1584F, -1.9635F, 0.0F, 0.0F));
/* 100 */     PartDefinition Circle5_r5 = Circle5.m_171599_("Circle5_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.2511F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.1F)), 
/* 101 */         PartPose.m_171423_(0.0F, 0.1422F, -0.2129F, -1.1781F, 0.0F, 0.0F));
/* 102 */     PartDefinition Circle5_r6 = Circle5.m_171599_("Circle5_r6", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -47.7489F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.1F)), 
/* 103 */         PartPose.m_171423_(0.0F, -0.1422F, 0.2129F, -0.7854F, 0.0F, 0.0F));
/* 104 */     PartDefinition Circle5_r7 = Circle5.m_171599_("Circle5_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.0F, -128.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.1F)), 
/* 105 */         PartPose.m_171423_(0.0F, -42.8605F, -103.4745F, -0.3927F, 0.0F, 0.0F));
/* 106 */     PartDefinition Circle6 = BallMain.m_171599_("Circle6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.0F, -240.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.2F)), 
/* 107 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, -1.1781F, 3.1416F));
/* 108 */     PartDefinition Circle6_r1 = Circle6.m_171599_("Circle6_r1", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.6606F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.2F)), 
/* 109 */         PartPose.m_171423_(0.0F, -0.4865F, -0.5518F, -2.7489F, 0.0F, 0.0F));
/* 110 */     PartDefinition Circle6_r2 = Circle6.m_171599_("Circle6_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.232F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.2F)), 
/* 111 */         PartPose.m_171423_(0.0F, -0.0608F, -0.2673F, -2.3562F, 0.0F, 0.0F));
/* 112 */     PartDefinition Circle6_r3 = Circle6.m_171599_("Circle6_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.3394F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.2F)), 
/* 113 */         PartPose.m_171423_(0.0F, 0.3236F, 0.6606F, -1.5708F, 0.0F, 0.0F));
/* 114 */     PartDefinition Circle6_r4 = Circle6.m_171599_("Circle6_r4", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -47.768F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.2F)), 
/* 115 */         PartPose.m_171423_(0.0F, 0.2237F, 0.1584F, -1.9635F, 0.0F, 0.0F));
/* 116 */     PartDefinition Circle6_r5 = Circle6.m_171599_("Circle6_r5", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.2511F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.2F)), 
/* 117 */         PartPose.m_171423_(0.0F, 0.1422F, -0.2129F, -1.1781F, 0.0F, 0.0F));
/* 118 */     PartDefinition Circle6_r6 = Circle6.m_171599_("Circle6_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.7489F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.2F)), 
/* 119 */         PartPose.m_171423_(0.0F, -0.1422F, 0.2129F, -0.7854F, 0.0F, 0.0F));
/* 120 */     PartDefinition Circle6_r7 = Circle6.m_171599_("Circle6_r7", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.0F, -128.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.2F)), 
/* 121 */         PartPose.m_171423_(0.0F, -42.8605F, -103.4745F, -0.3927F, 0.0F, 0.0F));
/* 122 */     PartDefinition Circle7 = BallMain.m_171599_("Circle7", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.0F, -240.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.3F)), 
/* 123 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, -0.7854F, 3.1416F));
/* 124 */     PartDefinition Circle7_r1 = Circle7.m_171599_("Circle7_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.6606F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.3F)), 
/* 125 */         PartPose.m_171423_(0.0F, -0.4865F, -0.5518F, -2.7489F, 0.0F, 0.0F));
/* 126 */     PartDefinition Circle7_r2 = Circle7.m_171599_("Circle7_r2", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.232F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.3F)), 
/* 127 */         PartPose.m_171423_(0.0F, -0.0608F, -0.2673F, -2.3562F, 0.0F, 0.0F));
/* 128 */     PartDefinition Circle7_r3 = Circle7.m_171599_("Circle7_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.3394F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.3F)), 
/* 129 */         PartPose.m_171423_(0.0F, 0.3236F, 0.6606F, -1.5708F, 0.0F, 0.0F));
/* 130 */     PartDefinition Circle7_r4 = Circle7.m_171599_("Circle7_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.768F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.3F)), 
/* 131 */         PartPose.m_171423_(0.0F, 0.2237F, 0.1584F, -1.9635F, 0.0F, 0.0F));
/* 132 */     PartDefinition Circle7_r5 = Circle7.m_171599_("Circle7_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.2511F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.3F)), 
/* 133 */         PartPose.m_171423_(0.0F, 0.1422F, -0.2129F, -1.1781F, 0.0F, 0.0F));
/* 134 */     PartDefinition Circle7_r6 = Circle7.m_171599_("Circle7_r6", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -47.7489F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.3F)), 
/* 135 */         PartPose.m_171423_(0.0F, -0.1422F, 0.2129F, -0.7854F, 0.0F, 0.0F));
/* 136 */     PartDefinition Circle7_r7 = Circle7.m_171599_("Circle7_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.0F, -128.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.3F)), 
/* 137 */         PartPose.m_171423_(0.0F, -42.8605F, -103.4745F, -0.3927F, 0.0F, 0.0F));
/* 138 */     PartDefinition Circle8 = BallMain.m_171599_("Circle8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.0F, -240.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.4F)), 
/* 139 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.1416F, -0.3927F, 3.1416F));
/* 140 */     PartDefinition Circle8_r1 = Circle8.m_171599_("Circle8_r1", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.6606F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.4F)), 
/* 141 */         PartPose.m_171423_(0.0F, -0.4865F, -0.5518F, -2.7489F, 0.0F, 0.0F));
/* 142 */     PartDefinition Circle8_r2 = Circle8.m_171599_("Circle8_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -48.232F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.4F)), 
/* 143 */         PartPose.m_171423_(0.0F, -0.0608F, -0.2673F, -2.3562F, 0.0F, 0.0F));
/* 144 */     PartDefinition Circle8_r3 = Circle8.m_171599_("Circle8_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.3394F, -240.3236F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.4F)), 
/* 145 */         PartPose.m_171423_(0.0F, 0.3236F, 0.6606F, -1.5708F, 0.0F, 0.0F));
/* 146 */     PartDefinition Circle8_r4 = Circle8.m_171599_("Circle8_r4", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -47.768F, -240.146F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.4F)), 
/* 147 */         PartPose.m_171423_(0.0F, 0.2237F, 0.1584F, -1.9635F, 0.0F, 0.0F));
/* 148 */     PartDefinition Circle8_r5 = Circle8.m_171599_("Circle8_r5", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.2511F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.4F)), 
/* 149 */         PartPose.m_171423_(0.0F, 0.1422F, -0.2129F, -1.1781F, 0.0F, 0.0F));
/* 150 */     PartDefinition Circle8_r6 = Circle8.m_171599_("Circle8_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-48.0F, -47.7489F, -240.0499F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.4F)), 
/* 151 */         PartPose.m_171423_(0.0F, -0.1422F, 0.2129F, -0.7854F, 0.0F, 0.0F));
/* 152 */     PartDefinition Circle8_r7 = Circle8.m_171599_("Circle8_r7", CubeListBuilder.m_171558_().m_171514_(0, 624).m_171488_(-48.0F, -48.0F, -128.0F, 96.0F, 96.0F, 480.0F, new CubeDeformation(-0.4F)), 
/* 153 */         PartPose.m_171423_(0.0F, -42.8605F, -103.4745F, -0.3927F, 0.0F, 0.0F));
/* 154 */     return LayerDefinition.m_171565_(meshdefinition, 1200, 1200);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 159 */     this.BallMain.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelball_maximum.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */