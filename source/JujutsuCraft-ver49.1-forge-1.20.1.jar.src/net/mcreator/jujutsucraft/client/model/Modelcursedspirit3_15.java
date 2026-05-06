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
/*     */ public class Modelcursedspirit3_15<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_15"), "main");
/*     */   public final ModelPart bone;
/*     */   public final ModelPart right_leg10;
/*     */   public final ModelPart right_leg9;
/*     */   public final ModelPart right_leg8;
/*     */   public final ModelPart right_leg7;
/*     */   public final ModelPart right_leg6;
/*     */   public final ModelPart right_leg5;
/*     */   public final ModelPart right_leg4;
/*     */   public final ModelPart right_leg3;
/*     */   public final ModelPart right_leg2;
/*     */   public final ModelPart right_leg1;
/*     */   public final ModelPart left_leg10;
/*     */   public final ModelPart left_leg9;
/*     */   public final ModelPart left_leg8;
/*     */   public final ModelPart left_leg7;
/*     */   public final ModelPart left_leg6;
/*     */   public final ModelPart left_leg5;
/*     */   public final ModelPart left_leg4;
/*     */   public final ModelPart left_leg3;
/*     */   public final ModelPart left_leg2;
/*     */   public final ModelPart left_leg1;
/*     */   
/*     */   public Modelcursedspirit3_15(ModelPart root) {
/*  49 */     this.bone = root.m_171324_("bone");
/*  50 */     this.right_leg10 = root.m_171324_("right_leg10");
/*  51 */     this.right_leg9 = root.m_171324_("right_leg9");
/*  52 */     this.right_leg8 = root.m_171324_("right_leg8");
/*  53 */     this.right_leg7 = root.m_171324_("right_leg7");
/*  54 */     this.right_leg6 = root.m_171324_("right_leg6");
/*  55 */     this.right_leg5 = root.m_171324_("right_leg5");
/*  56 */     this.right_leg4 = root.m_171324_("right_leg4");
/*  57 */     this.right_leg3 = root.m_171324_("right_leg3");
/*  58 */     this.right_leg2 = root.m_171324_("right_leg2");
/*  59 */     this.right_leg1 = root.m_171324_("right_leg1");
/*  60 */     this.left_leg10 = root.m_171324_("left_leg10");
/*  61 */     this.left_leg9 = root.m_171324_("left_leg9");
/*  62 */     this.left_leg8 = root.m_171324_("left_leg8");
/*  63 */     this.left_leg7 = root.m_171324_("left_leg7");
/*  64 */     this.left_leg6 = root.m_171324_("left_leg6");
/*  65 */     this.left_leg5 = root.m_171324_("left_leg5");
/*  66 */     this.left_leg4 = root.m_171324_("left_leg4");
/*  67 */     this.left_leg3 = root.m_171324_("left_leg3");
/*  68 */     this.left_leg2 = root.m_171324_("left_leg2");
/*  69 */     this.left_leg1 = root.m_171324_("left_leg1");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  73 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  74 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  75 */     PartDefinition bone = partdefinition.m_171599_("bone", 
/*  76 */         CubeListBuilder.m_171558_().m_171514_(0, 23).m_171488_(-3.0F, -6.5F, -16.0F, 6.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171514_(0, 23).m_171488_(-3.0F, -6.5F, 35.5F, 6.0F, 4.0F, 5.0F, new CubeDeformation(-0.5F)).m_171514_(0, 0)
/*  77 */         .m_171488_(-4.0F, -7.0F, -13.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.25F)).m_171514_(0, 11).m_171488_(-4.0F, -7.0F, -8.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  78 */         .m_171488_(-4.0F, -7.0F, -3.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.25F)).m_171514_(0, 11).m_171488_(-4.0F, -7.0F, 2.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(0, 11)
/*  79 */         .m_171488_(-4.0F, -7.0F, 12.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.1F)).m_171514_(0, 11).m_171488_(-4.0F, -7.0F, 22.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0)
/*  80 */         .m_171488_(-4.0F, -7.0F, 17.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.45F)).m_171514_(0, 0).m_171488_(-4.0F, -7.0F, 27.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.65F)).m_171514_(0, 11)
/*  81 */         .m_171488_(-4.0F, -7.0F, 31.5F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.5F)).m_171514_(0, 0).m_171488_(-4.0F, -7.0F, 7.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.25F)), 
/*  82 */         PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  83 */     PartDefinition cube_r1 = bone.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-3.0445F, -3.0179F, -1.3505F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/*  84 */         PartPose.m_171423_(0.0F, -4.0F, 41.0F, 1.4835F, 0.7854F, -2.9671F));
/*  85 */     PartDefinition cube_r2 = bone.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-0.9555F, -3.0179F, -1.3505F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F)), 
/*  86 */         PartPose.m_171423_(0.0F, -4.0F, 41.0F, 1.4835F, -0.7854F, 2.9671F));
/*  87 */     PartDefinition cube_r3 = bone.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(-1.0F, -5.0F, -16.0F, -1.4835F, -0.7854F, 0.1745F));
/*  89 */     PartDefinition cube_r4 = bone.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/*  90 */         PartPose.m_171423_(-0.1168F, -3.1148F, -15.9692F, -1.4835F, -0.5236F, 0.1745F));
/*  91 */     PartDefinition cube_r5 = bone.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F)), 
/*  92 */         PartPose.m_171423_(0.1168F, -3.1148F, -15.9692F, -1.4835F, 0.5236F, -0.1745F));
/*  93 */     PartDefinition cube_r6 = bone.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F)), 
/*  94 */         PartPose.m_171423_(1.0F, -5.0F, -16.0F, -1.4835F, 0.7854F, -0.1745F));
/*  95 */     PartDefinition right_leg10 = partdefinition.m_171599_("right_leg10", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, 35.4619F));
/*  96 */     PartDefinition cube_r7 = right_leg10.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  97 */         PartPose.m_171423_(1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/*  98 */     PartDefinition right_leg9 = partdefinition.m_171599_("right_leg9", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, 30.4619F));
/*  99 */     PartDefinition cube_r8 = right_leg9.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 100 */         PartPose.m_171423_(1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/* 101 */     PartDefinition right_leg8 = partdefinition.m_171599_("right_leg8", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, 25.4619F));
/* 102 */     PartDefinition cube_r9 = right_leg8.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 103 */         PartPose.m_171423_(1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/* 104 */     PartDefinition right_leg7 = partdefinition.m_171599_("right_leg7", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, 20.4619F));
/* 105 */     PartDefinition cube_r10 = right_leg7.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 106 */         PartPose.m_171423_(1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/* 107 */     PartDefinition right_leg6 = partdefinition.m_171599_("right_leg6", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, 15.4619F));
/* 108 */     PartDefinition cube_r11 = right_leg6.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 109 */         PartPose.m_171423_(1.8437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/* 110 */     PartDefinition right_leg5 = partdefinition.m_171599_("right_leg5", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, 10.4619F));
/* 111 */     PartDefinition cube_r12 = right_leg5.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 112 */         PartPose.m_171423_(2.1437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/* 113 */     PartDefinition right_leg4 = partdefinition.m_171599_("right_leg4", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, 5.4619F));
/* 114 */     PartDefinition cube_r13 = right_leg4.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 115 */         PartPose.m_171423_(2.1437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/* 116 */     PartDefinition right_leg3 = partdefinition.m_171599_("right_leg3", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, 0.4619F));
/* 117 */     PartDefinition cube_r14 = right_leg3.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 118 */         PartPose.m_171423_(2.1437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/* 119 */     PartDefinition right_leg2 = partdefinition.m_171599_("right_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, -4.5381F));
/* 120 */     PartDefinition cube_r15 = right_leg2.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 121 */         PartPose.m_171423_(2.1437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/* 122 */     PartDefinition right_leg1 = partdefinition.m_171599_("right_leg1", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.3563F, 21.2366F, -9.5381F));
/* 123 */     PartDefinition cube_r16 = right_leg1.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171488_(-2.2F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 124 */         PartPose.m_171423_(1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, -0.2618F));
/* 125 */     PartDefinition left_leg10 = partdefinition.m_171599_("left_leg10", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, 35.4619F));
/* 126 */     PartDefinition cube_r17 = left_leg10.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 127 */         PartPose.m_171423_(-1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 128 */     PartDefinition left_leg9 = partdefinition.m_171599_("left_leg9", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, 30.4619F));
/* 129 */     PartDefinition cube_r18 = left_leg9.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 130 */         PartPose.m_171423_(-1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 131 */     PartDefinition left_leg8 = partdefinition.m_171599_("left_leg8", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, 25.4619F));
/* 132 */     PartDefinition cube_r19 = left_leg8.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 133 */         PartPose.m_171423_(-1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 134 */     PartDefinition left_leg7 = partdefinition.m_171599_("left_leg7", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, 20.4619F));
/* 135 */     PartDefinition cube_r20 = left_leg7.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 136 */         PartPose.m_171423_(-1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 137 */     PartDefinition left_leg6 = partdefinition.m_171599_("left_leg6", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, 15.4619F));
/* 138 */     PartDefinition cube_r21 = left_leg6.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 139 */         PartPose.m_171423_(-1.8437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 140 */     PartDefinition left_leg5 = partdefinition.m_171599_("left_leg5", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, 10.4619F));
/* 141 */     PartDefinition cube_r22 = left_leg5.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 142 */         PartPose.m_171423_(-2.1437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 143 */     PartDefinition left_leg4 = partdefinition.m_171599_("left_leg4", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, 5.4619F));
/* 144 */     PartDefinition cube_r23 = left_leg4.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 145 */         PartPose.m_171423_(-2.1437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 146 */     PartDefinition left_leg3 = partdefinition.m_171599_("left_leg3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, 0.4619F));
/* 147 */     PartDefinition cube_r24 = left_leg3.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 148 */         PartPose.m_171423_(-2.1437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 149 */     PartDefinition left_leg2 = partdefinition.m_171599_("left_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, -4.5381F));
/* 150 */     PartDefinition cube_r25 = left_leg2.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 151 */         PartPose.m_171423_(-2.1437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 152 */     PartDefinition left_leg1 = partdefinition.m_171599_("left_leg1", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.3563F, 21.2366F, -9.5381F));
/* 153 */     PartDefinition cube_r26 = left_leg1.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(22, 27).m_171480_().m_171488_(-1.8F, -2.0F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/* 154 */         PartPose.m_171423_(-1.6437F, 0.7634F, -0.9619F, -0.3927F, 0.0F, 0.2618F));
/* 155 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 160 */     this.bone.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 161 */     this.right_leg10.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 162 */     this.right_leg9.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 163 */     this.right_leg8.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 164 */     this.right_leg7.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 165 */     this.right_leg6.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 166 */     this.right_leg5.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 167 */     this.right_leg4.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 168 */     this.right_leg3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 169 */     this.right_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 170 */     this.right_leg1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 171 */     this.left_leg10.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 172 */     this.left_leg9.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 173 */     this.left_leg8.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 174 */     this.left_leg7.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 175 */     this.left_leg6.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 176 */     this.left_leg5.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 177 */     this.left_leg4.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 178 */     this.left_leg3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 179 */     this.left_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 180 */     this.left_leg1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 184 */     this.right_leg10.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 185 */     this.right_leg1.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 186 */     this.right_leg2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 187 */     this.right_leg9.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 188 */     this.right_leg7.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 189 */     this.right_leg8.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 190 */     this.left_leg1.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 191 */     this.right_leg5.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 192 */     this.left_leg2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 193 */     this.right_leg6.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 194 */     this.left_leg3.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 195 */     this.right_leg3.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 196 */     this.left_leg4.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 197 */     this.right_leg4.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 198 */     this.left_leg5.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 199 */     this.left_leg6.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 200 */     this.left_leg7.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 201 */     this.left_leg8.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 202 */     this.left_leg9.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 203 */     this.left_leg10.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_15.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */