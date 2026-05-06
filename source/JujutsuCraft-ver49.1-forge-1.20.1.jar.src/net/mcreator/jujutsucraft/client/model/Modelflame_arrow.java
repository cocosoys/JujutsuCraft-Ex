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
/*     */ public class Modelflame_arrow<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelflame_arrow"), "main");
/*     */   public final ModelPart Body;
/*     */   
/*     */   public Modelflame_arrow(ModelPart root) {
/*  28 */     this.Body = root.m_171324_("Body");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 22.0F, 0.0F));
/*  35 */     PartDefinition boneMain = Body.m_171599_("boneMain", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -10.5F));
/*  36 */     PartDefinition bone1 = boneMain.m_171599_("bone1", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  37 */     PartDefinition bone1_r1 = bone1.m_171599_("bone1_r1", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-0.5F, -0.1F, -1.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/*  38 */         PartPose.m_171423_(0.0F, -1.1688F, 3.0303F, 0.0873F, 0.0F, 0.0F));
/*  39 */     PartDefinition bone1_r2 = bone1.m_171599_("bone1_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1F, 0.3F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.18F)), 
/*  40 */         PartPose.m_171423_(0.0F, -1.0066F, 2.0385F, 0.2618F, 0.0F, 0.0F));
/*  41 */     PartDefinition bone1_r3 = bone1.m_171599_("bone1_r3", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.17F)), 
/*  42 */         PartPose.m_171423_(0.0F, -1.9244F, 4.6913F, 0.4363F, 0.0F, 0.0F));
/*  43 */     PartDefinition bone1_r4 = bone1.m_171599_("bone1_r4", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -1.0F, -2.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), 
/*  44 */         PartPose.m_171423_(0.0F, -2.346F, 5.2721F, 0.6109F, 0.0F, 0.0F));
/*  45 */     PartDefinition bone1_r5 = bone1.m_171599_("bone1_r5", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.3F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), 
/*  46 */         PartPose.m_171423_(0.0F, -1.0F, 1.5F, 0.3927F, 0.0F, 0.0F));
/*  47 */     PartDefinition bone2 = boneMain.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));
/*  48 */     PartDefinition bone2_r1 = bone2.m_171599_("bone2_r1", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-0.5F, -0.1F, -1.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/*  49 */         PartPose.m_171423_(0.0F, -1.1688F, 3.0303F, 0.0873F, 0.0F, 0.0F));
/*  50 */     PartDefinition bone2_r2 = bone2.m_171599_("bone2_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1F, 0.3F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.18F)), 
/*  51 */         PartPose.m_171423_(0.0F, -1.0066F, 2.0385F, 0.2618F, 0.0F, 0.0F));
/*  52 */     PartDefinition bone2_r3 = bone2.m_171599_("bone2_r3", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.17F)), 
/*  53 */         PartPose.m_171423_(0.0F, -1.9244F, 4.6913F, 0.4363F, 0.0F, 0.0F));
/*  54 */     PartDefinition bone2_r4 = bone2.m_171599_("bone2_r4", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -1.0F, -2.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), 
/*  55 */         PartPose.m_171423_(0.0F, -2.346F, 5.2721F, 0.6109F, 0.0F, 0.0F));
/*  56 */     PartDefinition bone2_r5 = bone2.m_171599_("bone2_r5", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.3F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), 
/*  57 */         PartPose.m_171423_(0.0F, -1.0F, 1.5F, 0.3927F, 0.0F, 0.0F));
/*  58 */     PartDefinition bone3 = boneMain.m_171599_("bone3", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.5708F));
/*  59 */     PartDefinition bone3_r1 = bone3.m_171599_("bone3_r1", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-0.5F, -0.1F, -1.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/*  60 */         PartPose.m_171423_(0.0F, -1.1688F, 3.0303F, 0.0873F, 0.0F, 0.0F));
/*  61 */     PartDefinition bone3_r2 = bone3.m_171599_("bone3_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1F, 0.3F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.18F)), 
/*  62 */         PartPose.m_171423_(0.0F, -1.0066F, 2.0385F, 0.2618F, 0.0F, 0.0F));
/*  63 */     PartDefinition bone3_r3 = bone3.m_171599_("bone3_r3", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.17F)), 
/*  64 */         PartPose.m_171423_(0.0F, -1.9244F, 4.6913F, 0.4363F, 0.0F, 0.0F));
/*  65 */     PartDefinition bone3_r4 = bone3.m_171599_("bone3_r4", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -1.0F, -2.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), 
/*  66 */         PartPose.m_171423_(0.0F, -2.346F, 5.2721F, 0.6109F, 0.0F, 0.0F));
/*  67 */     PartDefinition bone3_r5 = bone3.m_171599_("bone3_r5", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.3F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), 
/*  68 */         PartPose.m_171423_(0.0F, -1.0F, 1.5F, 0.3927F, 0.0F, 0.0F));
/*  69 */     PartDefinition bone4 = boneMain.m_171599_("bone4", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.3562F));
/*  70 */     PartDefinition bone2_r6 = bone4.m_171599_("bone2_r6", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-0.5F, -0.1F, -1.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/*  71 */         PartPose.m_171423_(0.0F, -1.1688F, 3.0303F, 0.0873F, 0.0F, 0.0F));
/*  72 */     PartDefinition bone2_r7 = bone4.m_171599_("bone2_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1F, 0.3F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.18F)), 
/*  73 */         PartPose.m_171423_(0.0F, -1.0066F, 2.0385F, 0.2618F, 0.0F, 0.0F));
/*  74 */     PartDefinition bone2_r8 = bone4.m_171599_("bone2_r8", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.17F)), 
/*  75 */         PartPose.m_171423_(0.0F, -1.9244F, 4.6913F, 0.4363F, 0.0F, 0.0F));
/*  76 */     PartDefinition bone2_r9 = bone4.m_171599_("bone2_r9", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -1.0F, -2.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), 
/*  77 */         PartPose.m_171423_(0.0F, -2.346F, 5.2721F, 0.6109F, 0.0F, 0.0F));
/*  78 */     PartDefinition bone2_r10 = bone4.m_171599_("bone2_r10", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.3F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), 
/*  79 */         PartPose.m_171423_(0.0F, -1.0F, 1.5F, 0.3927F, 0.0F, 0.0F));
/*  80 */     PartDefinition bone5 = boneMain.m_171599_("bone5", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -3.1416F));
/*  81 */     PartDefinition bone3_r6 = bone5.m_171599_("bone3_r6", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-0.5F, -0.1F, -1.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/*  82 */         PartPose.m_171423_(0.0F, -1.1688F, 3.0303F, 0.0873F, 0.0F, 0.0F));
/*  83 */     PartDefinition bone3_r7 = bone5.m_171599_("bone3_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1F, 0.3F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.18F)), 
/*  84 */         PartPose.m_171423_(0.0F, -1.0066F, 2.0385F, 0.2618F, 0.0F, 0.0F));
/*  85 */     PartDefinition bone3_r8 = bone5.m_171599_("bone3_r8", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.17F)), 
/*  86 */         PartPose.m_171423_(0.0F, -1.9244F, 4.6913F, 0.4363F, 0.0F, 0.0F));
/*  87 */     PartDefinition bone3_r9 = bone5.m_171599_("bone3_r9", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -1.0F, -2.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), 
/*  88 */         PartPose.m_171423_(0.0F, -2.346F, 5.2721F, 0.6109F, 0.0F, 0.0F));
/*  89 */     PartDefinition bone3_r10 = bone5.m_171599_("bone3_r10", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.3F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), 
/*  90 */         PartPose.m_171423_(0.0F, -1.0F, 1.5F, 0.3927F, 0.0F, 0.0F));
/*  91 */     PartDefinition bone6 = boneMain.m_171599_("bone6", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));
/*  92 */     PartDefinition bone4_r1 = bone6.m_171599_("bone4_r1", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-0.5F, -0.1F, -1.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/*  93 */         PartPose.m_171423_(0.0F, -1.1688F, 3.0303F, 0.0873F, 0.0F, 0.0F));
/*  94 */     PartDefinition bone4_r2 = bone6.m_171599_("bone4_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1F, 0.3F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.18F)), 
/*  95 */         PartPose.m_171423_(0.0F, -1.0066F, 2.0385F, 0.2618F, 0.0F, 0.0F));
/*  96 */     PartDefinition bone4_r3 = bone6.m_171599_("bone4_r3", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.17F)), 
/*  97 */         PartPose.m_171423_(0.0F, -1.9244F, 4.6913F, 0.4363F, 0.0F, 0.0F));
/*  98 */     PartDefinition bone4_r4 = bone6.m_171599_("bone4_r4", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -1.0F, -2.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), 
/*  99 */         PartPose.m_171423_(0.0F, -2.346F, 5.2721F, 0.6109F, 0.0F, 0.0F));
/* 100 */     PartDefinition bone4_r5 = bone6.m_171599_("bone4_r5", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.3F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), 
/* 101 */         PartPose.m_171423_(0.0F, -1.0F, 1.5F, 0.3927F, 0.0F, 0.0F));
/* 102 */     PartDefinition bone7 = boneMain.m_171599_("bone7", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
/* 103 */     PartDefinition bone5_r1 = bone7.m_171599_("bone5_r1", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-0.5F, -0.1F, -1.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 104 */         PartPose.m_171423_(0.0F, -1.1688F, 3.0303F, 0.0873F, 0.0F, 0.0F));
/* 105 */     PartDefinition bone5_r2 = bone7.m_171599_("bone5_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1F, 0.3F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.18F)), 
/* 106 */         PartPose.m_171423_(0.0F, -1.0066F, 2.0385F, 0.2618F, 0.0F, 0.0F));
/* 107 */     PartDefinition bone5_r3 = bone7.m_171599_("bone5_r3", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.17F)), 
/* 108 */         PartPose.m_171423_(0.0F, -1.9244F, 4.6913F, 0.4363F, 0.0F, 0.0F));
/* 109 */     PartDefinition bone5_r4 = bone7.m_171599_("bone5_r4", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -1.0F, -2.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), 
/* 110 */         PartPose.m_171423_(0.0F, -2.346F, 5.2721F, 0.6109F, 0.0F, 0.0F));
/* 111 */     PartDefinition bone5_r5 = bone7.m_171599_("bone5_r5", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.3F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), 
/* 112 */         PartPose.m_171423_(0.0F, -1.0F, 1.5F, 0.3927F, 0.0F, 0.0F));
/* 113 */     PartDefinition bone8 = boneMain.m_171599_("bone8", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
/* 114 */     PartDefinition bone6_r1 = bone8.m_171599_("bone6_r1", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-0.5F, -0.1F, -1.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 115 */         PartPose.m_171423_(0.0F, -1.1688F, 3.0303F, 0.0873F, 0.0F, 0.0F));
/* 116 */     PartDefinition bone6_r2 = bone8.m_171599_("bone6_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1F, 0.3F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.18F)), 
/* 117 */         PartPose.m_171423_(0.0F, -1.0066F, 2.0385F, 0.2618F, 0.0F, 0.0F));
/* 118 */     PartDefinition bone6_r3 = bone8.m_171599_("bone6_r3", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.17F)), 
/* 119 */         PartPose.m_171423_(0.0F, -1.9244F, 4.6913F, 0.4363F, 0.0F, 0.0F));
/* 120 */     PartDefinition bone6_r4 = bone8.m_171599_("bone6_r4", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -1.0F, -2.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), 
/* 121 */         PartPose.m_171423_(0.0F, -2.346F, 5.2721F, 0.6109F, 0.0F, 0.0F));
/* 122 */     PartDefinition bone6_r5 = bone8.m_171599_("bone6_r5", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-0.5F, -0.3F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), 
/* 123 */         PartPose.m_171423_(0.0F, -1.0F, 1.5F, 0.3927F, 0.0F, 0.0F));
/* 124 */     PartDefinition stick = Body.m_171599_("stick", 
/* 125 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -0.5F, 13.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171488_(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
/* 126 */         .m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 7.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.1F)).m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -0.5F, 1.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 127 */         PartPose.m_171419_(0.0F, 0.0F, -10.5F));
/* 128 */     return LayerDefinition.m_171565_(meshdefinition, 14, 14);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 133 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 137 */     this.Body.f_104204_ = netHeadYaw / 57.295776F;
/* 138 */     this.Body.f_104203_ = headPitch / 57.295776F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelflame_arrow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */