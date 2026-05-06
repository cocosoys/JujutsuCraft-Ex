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
/*     */ public class Modelcursedspirit3_3<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_3"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart Tail;
/*     */   public final ModelPart FinDorsal;
/*     */   public final ModelPart FinVentral;
/*     */   public final ModelPart BodyMain;
/*     */   
/*     */   public Modelcursedspirit3_3(ModelPart root) {
/*  33 */     this.Head = root.m_171324_("Head");
/*  34 */     this.Tail = root.m_171324_("Tail");
/*  35 */     this.FinDorsal = root.m_171324_("FinDorsal");
/*  36 */     this.FinVentral = root.m_171324_("FinVentral");
/*  37 */     this.BodyMain = root.m_171324_("BodyMain");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  41 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  42 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  43 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 8.1707F, -4.037F));
/*  44 */     PartDefinition HeadMain = Head.m_171599_("HeadMain", 
/*  45 */         CubeListBuilder.m_171558_().m_171514_(7, 24).m_171480_().m_171488_(-1.0F, 1.4054F, -6.5612F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(7, 24).m_171480_()
/*  46 */         .m_171488_(-1.0F, -0.2F, -8.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(7, 24).m_171480_().m_171488_(-0.5F, -0.2F, -11.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(7, 24).m_171480_()
/*  47 */         .m_171488_(-0.5F, 1.4175F, -9.1891F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(7, 24).m_171480_().m_171488_(-0.5F, 1.4175F, -10.1891F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/*  48 */         PartPose.m_171419_(0.0F, 0.085F, -0.3209F));
/*  49 */     PartDefinition HeadMain_r1 = HeadMain.m_171599_("HeadMain_r1", 
/*  50 */         CubeListBuilder.m_171558_().m_171514_(7, 24).m_171480_().m_171488_(-2.0F, -1.5F, -3.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(7, 24).m_171480_().m_171488_(-1.0F, -1.5F, -8.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
/*  51 */         .m_171555_(false).m_171514_(7, 24).m_171480_().m_171488_(-1.0F, -1.5F, -8.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(7, 24).m_171480_().m_171488_(-1.5F, -1.5F, -5.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
/*  52 */         .m_171555_(false), 
/*  53 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/*  54 */     PartDefinition HeadMain_r2 = HeadMain.m_171599_("HeadMain_r2", CubeListBuilder.m_171558_().m_171514_(7, 24).m_171488_(-0.0733F, -0.4976F, -2.412F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), 
/*  55 */         PartPose.m_171423_(0.0F, 1.915F, -6.6791F, 0.0F, 0.1745F, 0.0F));
/*  56 */     PartDefinition HeadMain_r3 = HeadMain.m_171599_("HeadMain_r3", CubeListBuilder.m_171558_().m_171514_(7, 24).m_171480_().m_171488_(-0.9267F, -0.4976F, -2.412F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/*  57 */         PartPose.m_171423_(0.0F, 1.915F, -6.6791F, 0.0F, -0.1745F, 0.0F));
/*  58 */     PartDefinition HeadMain_r4 = HeadMain.m_171599_("HeadMain_r4", CubeListBuilder.m_171558_().m_171514_(7, 24).m_171488_(-0.7F, -0.9F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  59 */         PartPose.m_171423_(-1.0F, -0.1495F, -4.0284F, 0.0873F, -0.2618F, 0.0F));
/*  60 */     PartDefinition HeadMain_r5 = HeadMain.m_171599_("HeadMain_r5", CubeListBuilder.m_171558_().m_171514_(7, 24).m_171480_().m_171488_(-0.3F, -0.9F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  61 */         PartPose.m_171423_(1.0F, -0.1495F, -4.0284F, 0.0873F, 0.2618F, 0.0F));
/*  62 */     PartDefinition HeadMain_r6 = HeadMain.m_171599_("HeadMain_r6", CubeListBuilder.m_171558_().m_171514_(7, 24).m_171480_().m_171488_(-0.6F, -0.5F, -1.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  63 */         PartPose.m_171423_(-0.2075F, -0.0773F, -9.4692F, 0.0873F, -0.1309F, 0.0F));
/*  64 */     PartDefinition HeadMain_r7 = HeadMain.m_171599_("HeadMain_r7", CubeListBuilder.m_171558_().m_171514_(7, 24).m_171488_(-0.4F, -0.5F, -1.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), 
/*  65 */         PartPose.m_171423_(0.2075F, -0.0773F, -9.4692F, 0.0873F, 0.1309F, 0.0F));
/*  66 */     PartDefinition HeadMain_r8 = HeadMain.m_171599_("HeadMain_r8", CubeListBuilder.m_171558_().m_171514_(7, 24).m_171480_().m_171488_(-1.5F, -0.4F, -1.3F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  67 */         PartPose.m_171423_(0.0F, 1.9054F, -2.4612F, -0.0873F, 0.0F, 0.0F));
/*  68 */     PartDefinition HeadMain_r9 = HeadMain.m_171599_("HeadMain_r9", CubeListBuilder.m_171558_().m_171514_(7, 24).m_171480_().m_171488_(-1.0F, -0.5F, -5.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  69 */         PartPose.m_171423_(-0.5F, 1.3275F, -0.567F, -0.3927F, 0.0F, 0.0F));
/*  70 */     PartDefinition HeadMain_r10 = HeadMain.m_171599_("HeadMain_r10", CubeListBuilder.m_171558_().m_171514_(7, 24).m_171480_().m_171488_(-1.0F, -0.5F, -1.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  71 */         PartPose.m_171423_(-0.5F, 0.7578F, -1.6346F, -0.2618F, 0.0F, 0.0F));
/*  72 */     PartDefinition Eye = Head.m_171599_("Eye", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.3F, 0.085F, -0.6209F));
/*  73 */     PartDefinition Eye_r1 = Eye.m_171599_("Eye_r1", CubeListBuilder.m_171558_().m_171514_(24, 4).m_171480_().m_171488_(-3.0F, -0.5F, -1.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  74 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0873F, 0.4363F));
/*  75 */     PartDefinition Eye_r2 = Eye.m_171599_("Eye_r2", CubeListBuilder.m_171558_().m_171514_(24, 4).m_171488_(1.0F, -0.5F, -1.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)), PartPose.m_171423_(-0.6F, 0.0F, 0.0F, 0.0F, -0.0873F, -0.4363F));
/*  76 */     PartDefinition Tail = partdefinition.m_171599_("Tail", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 9.0F, 5.0F));
/*  77 */     PartDefinition Tail1 = Tail.m_171599_("Tail1", CubeListBuilder.m_171558_().m_171514_(6, 23).m_171480_().m_171488_(-2.0F, -2.0F, -1.0F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171419_(0.0F, -0.25F, 0.5F));
/*  78 */     PartDefinition Tail1_r1 = Tail1.m_171599_("Tail1_r1", CubeListBuilder.m_171558_().m_171514_(22, -2).m_171480_().m_171488_(0.0F, 6.0F, -0.8F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  79 */         PartPose.m_171423_(0.0F, -4.75F, -2.5F, 0.3927F, 0.0F, 0.0F));
/*  80 */     PartDefinition Tail2 = Tail1.m_171599_("Tail2", CubeListBuilder.m_171558_().m_171514_(9, 26).m_171480_().m_171488_(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(16, 16).m_171480_()
/*  81 */         .m_171488_(-1.0F, -1.5F, 1.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171419_(0.0F, -0.25F, 3.5F));
/*  82 */     PartDefinition FinCaudal = Tail2.m_171599_("FinCaudal", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.175F, 2.5584F));
/*  83 */     PartDefinition FinCaudal_r1 = FinCaudal.m_171599_("FinCaudal_r1", CubeListBuilder.m_171558_().m_171514_(0, -3).m_171480_().m_171488_(0.0F, -1.5895F, -3.134F, 0.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  84 */         PartPose.m_171423_(0.0F, 1.7653F, 2.7195F, -1.0908F, 0.0F, 0.0F));
/*  85 */     PartDefinition FinCaudal_r2 = FinCaudal.m_171599_("FinCaudal_r2", CubeListBuilder.m_171558_().m_171514_(0, -3).m_171488_(0.8767F, -2.7412F, -3.1761F, 0.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  86 */         PartPose.m_171423_(0.0F, 1.7653F, 2.7195F, -0.5236F, 0.2182F, -0.3927F));
/*  87 */     PartDefinition FinCaudal_r3 = FinCaudal.m_171599_("FinCaudal_r3", CubeListBuilder.m_171558_().m_171514_(0, -3).m_171480_().m_171488_(-0.8767F, -2.7412F, -3.1761F, 0.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(0.0F, 1.7653F, 2.7195F, -0.5236F, -0.2182F, 0.3927F));
/*  89 */     PartDefinition FinCaudal_r4 = FinCaudal.m_171599_("FinCaudal_r4", CubeListBuilder.m_171558_().m_171514_(0, -3).m_171488_(0.8767F, -2.2588F, -3.1761F, 0.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  90 */         PartPose.m_171423_(0.0F, -1.7653F, 2.7195F, 0.5236F, 0.2182F, 0.3927F));
/*  91 */     PartDefinition FinCaudal_r5 = FinCaudal.m_171599_("FinCaudal_r5", CubeListBuilder.m_171558_().m_171514_(0, -3).m_171480_().m_171488_(0.0F, -3.4105F, -3.134F, 0.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  92 */         PartPose.m_171423_(0.0F, -1.7653F, 2.7195F, 1.0908F, 0.0F, 0.0F));
/*  93 */     PartDefinition FinCaudal_r6 = FinCaudal.m_171599_("FinCaudal_r6", CubeListBuilder.m_171558_().m_171514_(0, -3).m_171480_().m_171488_(-0.8767F, -2.2588F, -3.1761F, 0.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  94 */         PartPose.m_171423_(0.0F, -1.7653F, 2.7195F, 0.5236F, -0.2182F, -0.3927F));
/*  95 */     PartDefinition FinDorsal = partdefinition.m_171599_("FinDorsal", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.5F, 6.3381F, -0.0315F));
/*  96 */     PartDefinition FinDorsal_r1 = FinDorsal.m_171599_("FinDorsal_r1", CubeListBuilder.m_171558_().m_171514_(6, -9).m_171480_().m_171488_(0.0F, -2.5F, -4.5F, 0.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  97 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2182F, -0.3927F));
/*  98 */     PartDefinition FinDorsal_r2 = FinDorsal.m_171599_("FinDorsal_r2", CubeListBuilder.m_171558_().m_171514_(6, -9).m_171480_().m_171488_(0.0F, -2.5F, -4.5F, 0.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  99 */         PartPose.m_171423_(0.5F, -2.2304F, -0.9239F, 0.9163F, 0.0F, 0.0F));
/* 100 */     PartDefinition FinDorsal_r3 = FinDorsal.m_171599_("FinDorsal_r3", CubeListBuilder.m_171558_().m_171514_(6, -9).m_171488_(0.0F, -2.5F, -4.5F, 0.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 101 */         PartPose.m_171423_(1.0F, 0.0F, 0.0F, 0.3927F, 0.2182F, 0.3927F));
/* 102 */     PartDefinition FinVentral = partdefinition.m_171599_("FinVentral", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.0F, 25.5F, 3.0F));
/* 103 */     PartDefinition RightFinVentral = FinVentral.m_171599_("RightFinVentral", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.2154F, -14.9618F, -5.6485F));
/* 104 */     PartDefinition RightFinVentral_r1 = RightFinVentral.m_171599_("RightFinVentral_r1", CubeListBuilder.m_171558_().m_171514_(24, -4).m_171488_(0.0267F, -2.6016F, -2.1649F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 105 */         PartPose.m_171423_(-1.4998F, -2.0E-4F, 0.9976F, -0.3491F, -0.7854F, 0.0F));
/* 106 */     PartDefinition RightFinVentral_r2 = RightFinVentral.m_171599_("RightFinVentral_r2", CubeListBuilder.m_171558_().m_171514_(24, -4).m_171488_(-0.0563F, -1.5252F, -1.5984F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 107 */         PartPose.m_171423_(-1.4998F, -2.0E-4F, 0.9976F, -0.7418F, -1.0036F, -0.0436F));
/* 108 */     PartDefinition LeftFinVentral = FinVentral.m_171599_("LeftFinVentral", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.2154F, -14.9618F, -5.6485F));
/* 109 */     PartDefinition LeftFinVentral_r1 = LeftFinVentral.m_171599_("LeftFinVentral_r1", CubeListBuilder.m_171558_().m_171514_(24, -4).m_171480_().m_171488_(-0.0267F, -2.6016F, -2.1649F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 110 */         PartPose.m_171423_(1.4998F, -2.0E-4F, 0.9976F, -0.3491F, 0.7854F, 0.0F));
/* 111 */     PartDefinition LeftFinVentral_r2 = LeftFinVentral.m_171599_("LeftFinVentral_r2", CubeListBuilder.m_171558_().m_171514_(24, -4).m_171480_().m_171488_(0.0563F, -1.5252F, -1.5984F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 112 */         PartPose.m_171423_(1.4998F, -2.0E-4F, 0.9976F, -0.7418F, 1.0036F, 0.0436F));
/* 113 */     PartDefinition BodyMain = partdefinition.m_171599_("BodyMain", CubeListBuilder.m_171558_().m_171514_(0, 18).m_171480_().m_171488_(-3.5F, -19.5F, -6.5F, 5.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 114 */         PartPose.m_171419_(1.0F, 26.0F, 3.0F));
/* 115 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 120 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 121 */     this.Tail.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 122 */     this.FinDorsal.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 123 */     this.FinVentral.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 124 */     this.BodyMain.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 128 */     this.Tail.f_104204_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */