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
/*     */ public class Modelcursedspirit1_2<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_1_2"), "main");
/*     */   public final ModelPart eye_head;
/*     */   public final ModelPart eye_head6;
/*     */   public final ModelPart eye_head2;
/*     */   public final ModelPart eye_head3;
/*     */   public final ModelPart eye_head4;
/*     */   public final ModelPart eye_head5;
/*     */   public final ModelPart upper_body;
/*     */   public final ModelPart lower_body;
/*     */   public final ModelPart bone7;
/*     */   public final ModelPart bone8;
/*     */   
/*     */   public Modelcursedspirit1_2(ModelPart root) {
/*  37 */     this.eye_head = root.m_171324_("eye_head");
/*  38 */     this.eye_head6 = root.m_171324_("eye_head6");
/*  39 */     this.eye_head2 = root.m_171324_("eye_head2");
/*  40 */     this.eye_head3 = root.m_171324_("eye_head3");
/*  41 */     this.eye_head4 = root.m_171324_("eye_head4");
/*  42 */     this.eye_head5 = root.m_171324_("eye_head5");
/*  43 */     this.upper_body = root.m_171324_("upper_body");
/*  44 */     this.lower_body = root.m_171324_("lower_body");
/*  45 */     this.bone7 = root.m_171324_("bone7");
/*  46 */     this.bone8 = root.m_171324_("bone8");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  50 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  51 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  52 */     PartDefinition eye_head = partdefinition.m_171599_("eye_head", CubeListBuilder.m_171558_(), PartPose.m_171419_(5.3351F, -38.25F, -10.4113F));
/*  53 */     PartDefinition cube_r1 = eye_head.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171488_(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.5F)), 
/*  54 */         PartPose.m_171423_(0.0F, -1.0F, 0.0F, 0.0F, -0.1745F, 0.0F));
/*  55 */     PartDefinition eye_head6 = partdefinition.m_171599_("eye_head6", CubeListBuilder.m_171558_(), PartPose.m_171419_(-5.3351F, -38.25F, -10.4113F));
/*  56 */     PartDefinition cube_r2 = eye_head6.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171480_().m_171488_(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/*  57 */         PartPose.m_171423_(0.0F, -1.0F, 0.0F, 0.0F, 0.1745F, 0.0F));
/*  58 */     PartDefinition eye_head2 = partdefinition.m_171599_("eye_head2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-10.966F, -28.5F, -6.1408F));
/*  59 */     PartDefinition cube_r3 = eye_head2.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171480_().m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0128F, 0.8126F, 0.2553F));
/*  61 */     PartDefinition eye_head3 = partdefinition.m_171599_("eye_head3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-6.015F, -18.5F, -10.1222F));
/*  62 */     PartDefinition cube_r4 = eye_head3.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171480_().m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/*  63 */         PartPose.m_171423_(-1.2663F, -2.0F, 0.0618F, -0.0026F, 0.7703F, 0.2444F));
/*  64 */     PartDefinition eye_head4 = partdefinition.m_171599_("eye_head4", CubeListBuilder.m_171558_(), PartPose.m_171419_(10.966F, -28.5F, -6.1408F));
/*  65 */     PartDefinition cube_r5 = eye_head4.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.5F)), 
/*  66 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0128F, -0.8126F, -0.2553F));
/*  67 */     PartDefinition eye_head5 = partdefinition.m_171599_("eye_head5", CubeListBuilder.m_171558_(), PartPose.m_171419_(6.015F, -18.5F, -10.1222F));
/*  68 */     PartDefinition cube_r6 = eye_head5.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.5F)), 
/*  69 */         PartPose.m_171423_(1.2663F, -2.0F, 0.0618F, -0.0026F, -0.7703F, -0.2444F));
/*  70 */     PartDefinition upper_body = partdefinition.m_171599_("upper_body", 
/*  71 */         CubeListBuilder.m_171558_().m_171514_(24, 46).m_171488_(-5.0F, -73.75F, -17.0F, 10.0F, 8.0F, 10.0F, new CubeDeformation(-2.0F)).m_171514_(24, 46).m_171488_(-5.0F, -72.0F, -17.0F, 10.0F, 8.0F, 10.0F, new CubeDeformation(-2.1F)).m_171514_(34, 50)
/*  72 */         .m_171488_(-2.0F, -63.5F, -14.05F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.01F)).m_171514_(50, 5).m_171488_(-1.5F, -66.5F, -14.45F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).m_171514_(0, 0).m_171480_()
/*  73 */         .m_171488_(-5.0F, -54.0F, -12.0F, 10.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-5.0F, -54.0F, 11.0F, 10.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)).m_171555_(false).m_171514_(0, 0)
/*  74 */         .m_171480_().m_171488_(-5.0F, -67.35F, 11.0F, 10.0F, 12.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-5.0F, -68.75F, -12.0F, 10.0F, 14.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false)
/*  75 */         .m_171514_(42, 16).m_171480_().m_171488_(-2.0F, -68.75F, -12.0F, 4.0F, 14.0F, 1.0F, new CubeDeformation(0.6F)).m_171555_(false).m_171514_(42, 16).m_171480_().m_171488_(-2.0F, -54.0F, -12.0F, 4.0F, 14.0F, 1.0F, new CubeDeformation(1.1F))
/*  76 */         .m_171555_(false).m_171514_(0, 6).m_171480_().m_171488_(-5.0F, -73.75F, 10.75F, 10.0F, 6.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  77 */         .m_171488_(-5.0F, -73.75F, -11.5F, 10.0F, 6.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0).m_171488_(-13.0F, -73.75F, -4.0F, 1.0F, 6.0F, 8.0F, new CubeDeformation(0.25F)).m_171514_(0, 0).m_171480_()
/*  78 */         .m_171488_(12.0F, -73.75F, -4.0F, 1.0F, 6.0F, 8.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(7.5F, -77.5F, -4.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0)
/*  79 */         .m_171488_(-11.5F, -77.5F, -4.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.25F)).m_171514_(0, 0).m_171480_().m_171488_(-5.0F, -77.5F, -10.25F, 10.0F, 4.0F, 4.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0)
/*  80 */         .m_171488_(-5.0F, -80.6617F, -3.4901F, 5.0F, 2.0F, 7.0F, new CubeDeformation(0.25F)).m_171514_(0, 0).m_171480_().m_171488_(0.0F, -80.6617F, -3.4901F, 5.0F, 2.0F, 7.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 6).m_171480_()
/*  81 */         .m_171488_(-5.0F, -77.5F, 6.25F, 10.0F, 4.0F, 4.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/*  82 */         PartPose.m_171419_(0.0F, 29.0F, 0.0F));
/*  83 */     PartDefinition cube_r7 = upper_body.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(9, 35).m_171480_().m_171488_(-8.4F, -7.2F, -2.6F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  84 */         PartPose.m_171423_(-6.5034F, -47.0F, -9.2826F, 0.1563F, 0.7741F, 0.2418F));
/*  85 */     PartDefinition cube_r8 = upper_body.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(9, 35).m_171480_().m_171488_(-2.0F, -3.4F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  86 */         PartPose.m_171423_(-6.5034F, -46.4F, -9.9826F, 0.1563F, 0.7741F, 0.2418F));
/*  87 */     PartDefinition cube_r9 = upper_body.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(9, 35).m_171488_(5.4F, -7.2F, -2.6F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  88 */         PartPose.m_171423_(6.5034F, -47.0F, -9.2826F, 0.1563F, -0.7741F, -0.2418F));
/*  89 */     PartDefinition cube_r10 = upper_body.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(9, 35).m_171488_(-1.0F, -3.4F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  90 */         PartPose.m_171423_(6.5034F, -46.4F, -9.9826F, 0.1563F, -0.7741F, -0.2418F));
/*  91 */     PartDefinition cube_r11 = upper_body.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -5.0F, -2.0F, 10.0F, 7.0F, 4.0F, new CubeDeformation(0.25F)), 
/*  92 */         PartPose.m_171423_(0.0F, -76.6617F, 7.5099F, 1.1345F, 0.0F, 0.0F));
/*  93 */     PartDefinition cube_r12 = upper_body.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -5.0F, -2.0F, 10.0F, 7.0F, 4.0F, new CubeDeformation(0.25F)), 
/*  94 */         PartPose.m_171423_(0.0F, -76.6617F, -7.5099F, -1.1345F, 0.0F, 0.0F));
/*  95 */     PartDefinition cube_r13 = upper_body.m_171599_("cube_r13", 
/*  96 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-13.0F, -3.0F, -1.5F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.24F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  97 */         .m_171488_(-12.0F, -4.1F, -1.25F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.24F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-14.0F, 0.75F, 3.0F, 10.0F, 6.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  98 */         .m_171488_(-14.0F, 7.15F, 3.5F, 10.0F, 12.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-14.0F, 20.5F, 3.5F, 10.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)).m_171555_(false), 
/*  99 */         PartPose.m_171423_(0.0F, -74.5F, 11.5F, 0.0F, -0.7854F, 0.0F));
/* 100 */     PartDefinition cube_r14 = upper_body.m_171599_("cube_r14", 
/* 101 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(5.0F, -3.0F, -1.5F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.24F)).m_171514_(0, 0).m_171488_(6.0F, -4.1F, -1.25F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.24F)).m_171514_(0, 0)
/* 102 */         .m_171488_(4.0F, 0.75F, 3.0F, 10.0F, 6.0F, 1.0F, new CubeDeformation(0.25F)).m_171514_(0, 0).m_171488_(4.0F, 7.15F, 3.5F, 10.0F, 12.0F, 1.0F, new CubeDeformation(0.5F)).m_171514_(0, 0)
/* 103 */         .m_171488_(4.0F, 20.5F, 3.5F, 10.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)), 
/* 104 */         PartPose.m_171423_(0.0F, -74.5F, 11.5F, 0.0F, 0.7854F, 0.0F));
/* 105 */     PartDefinition cube_r15 = upper_body.m_171599_("cube_r15", 
/* 106 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-13.0F, -3.0F, -2.5F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.24F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 107 */         .m_171488_(-12.0F, -4.1F, -0.75F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.24F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-14.0F, 0.75F, -4.0F, 10.0F, 6.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 108 */         .m_171488_(-14.0F, 7.15F, -4.5F, 10.0F, 12.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-14.0F, 20.5F, -4.5F, 10.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)).m_171555_(false), 
/* 109 */         PartPose.m_171423_(0.0F, -74.5F, -11.5F, 0.0F, 0.7854F, 0.0F));
/* 110 */     PartDefinition cube_r16 = upper_body.m_171599_("cube_r16", 
/* 111 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(6.0F, -4.1F, -0.75F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.24F)).m_171514_(0, 0).m_171488_(5.0F, -3.0F, -2.5F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.24F)).m_171514_(0, 0)
/* 112 */         .m_171488_(4.0F, 0.75F, -4.0F, 10.0F, 6.0F, 1.0F, new CubeDeformation(0.25F)).m_171514_(0, 0).m_171488_(4.0F, 7.15F, -4.5F, 10.0F, 12.0F, 1.0F, new CubeDeformation(0.5F)).m_171514_(0, 0)
/* 113 */         .m_171488_(4.0F, 20.5F, -4.5F, 10.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)), 
/* 114 */         PartPose.m_171423_(0.0F, -74.5F, -11.5F, 0.0F, -0.7854F, 0.0F));
/* 115 */     PartDefinition cube_r17 = upper_body.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.0F, -5.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.25F)), 
/* 116 */         PartPose.m_171423_(-8.7599F, -76.6617F, 0.0F, 0.0F, 0.0F, 1.1345F));
/* 117 */     PartDefinition cube_r18 = upper_body.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.0F, -5.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(8.7599F, -76.6617F, 0.0F, 0.0F, 0.0F, -1.1345F));
/* 119 */     PartDefinition cube_r19 = upper_body.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-12.0F, -19.3F, -3.5F, 8.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 120 */         .m_171488_(-12.0F, -6.4F, -4.2F, 8.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)).m_171555_(false), PartPose.m_171423_(-9.1924F, -47.6F, -7.9645F, 0.0F, 1.5708F, 0.0F));
/* 121 */     PartDefinition cube_r20 = upper_body.m_171599_("cube_r20", 
/* 122 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(4.0F, -19.3F, -3.5F, 8.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)).m_171514_(0, 0).m_171488_(4.0F, -6.4F, -4.2F, 8.0F, 14.0F, 1.0F, new CubeDeformation(1.0F)), 
/* 123 */         PartPose.m_171423_(9.1924F, -47.6F, -7.9645F, 0.0F, -1.5708F, 0.0F));
/* 124 */     PartDefinition cube_r21 = upper_body.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(-1, -1).m_171480_().m_171488_(-1.0F, -2.9F, -0.5F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.099F)).m_171555_(false), 
/* 125 */         PartPose.m_171423_(-0.0803F, -68.6385F, -14.75F, 0.0F, 0.0F, -1.6581F));
/* 126 */     PartDefinition cube_r22 = upper_body.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(-1, -1).m_171488_(-1.0F, -2.9F, -0.5F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.11F)), 
/* 127 */         PartPose.m_171423_(0.0803F, -68.6385F, -14.75F, 0.0F, 0.0F, 1.6581F));
/* 128 */     PartDefinition cube_r23 = upper_body.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(60, 52).m_171488_(-0.5F, -0.75F, -3.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 129 */         PartPose.m_171423_(0.0F, -66.0F, -12.0F, -0.5236F, 0.0F, 0.0F));
/* 130 */     PartDefinition cube_r24 = upper_body.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(44, 41).m_171488_(-3.0F, -2.7612F, -1.261F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.2F)).m_171514_(44, 41).m_171480_()
/* 131 */         .m_171488_(1.0F, -2.7612F, -1.261F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(0.0F, -64.2388F, -13.039F, 0.3054F, 0.0F, 0.0F));
/* 132 */     PartDefinition cube_r25 = upper_body.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(36, 39).m_171488_(-2.0F, -1.3646F, -2.0421F, 4.0F, 2.0F, 3.0F, new CubeDeformation(-0.72F)), 
/* 133 */         PartPose.m_171423_(0.0F, -64.2388F, -13.039F, 0.4363F, 0.0F, 0.0F));
/* 134 */     PartDefinition cube_r26 = upper_body.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(36, 41).m_171488_(-1.5F, -2.7667F, -3.0852F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.85F)), 
/* 135 */         PartPose.m_171423_(0.0F, -63.8455F, -13.1392F, 1.5272F, 0.0F, 0.0F));
/* 136 */     PartDefinition cube_r27 = upper_body.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(36, 39).m_171488_(-2.0F, -1.9547F, -2.3531F, 4.0F, 2.0F, 3.0F, new CubeDeformation(-0.8F)), 
/* 137 */         PartPose.m_171423_(0.0F, -63.7591F, -13.3807F, 1.0908F, 0.0F, 0.0F));
/* 138 */     PartDefinition lower_body = partdefinition.m_171599_("lower_body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 29.0F, 0.0F));
/* 139 */     PartDefinition cube_r28 = lower_body.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(-2.0F, -3.2701F, -1.7232F, 4.0F, 3.0F, 4.0F, new CubeDeformation(1.0F)), 
/* 140 */         PartPose.m_171423_(-2.1997F, -19.7474F, -17.9181F, -0.5137F, 0.1253F, -0.0376F));
/* 141 */     PartDefinition cube_r29 = lower_body.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(-2.0F, -1.8946F, -0.8752F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 142 */         PartPose.m_171423_(-2.1997F, -19.7474F, -17.9181F, -3.1317F, 0.1253F, -0.0376F));
/* 143 */     PartDefinition cube_r30 = lower_body.m_171599_("cube_r30", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(-2.0F, -3.2701F, -1.7232F, 4.0F, 3.0F, 4.0F, new CubeDeformation(1.0F)), 
/* 144 */         PartPose.m_171423_(-10.1997F, -12.4974F, -16.9181F, -0.3504F, 0.314F, -0.4651F));
/* 145 */     PartDefinition cube_r31 = lower_body.m_171599_("cube_r31", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(-2.0F, -1.8946F, -0.8752F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 146 */         PartPose.m_171423_(-10.1997F, -12.4974F, -16.9181F, -2.9684F, 0.314F, -0.4651F));
/* 147 */     PartDefinition cube_r32 = lower_body.m_171599_("cube_r32", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171480_().m_171488_(-2.0F, -3.2701F, -1.7232F, 4.0F, 3.0F, 4.0F, new CubeDeformation(1.0F)).m_171555_(false), 
/* 148 */         PartPose.m_171423_(12.1997F, -12.4974F, -16.9181F, -0.3504F, -0.314F, 0.4651F));
/* 149 */     PartDefinition cube_r33 = lower_body.m_171599_("cube_r33", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171480_().m_171488_(-2.0F, -1.8946F, -0.8752F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 150 */         PartPose.m_171423_(12.1997F, -12.4974F, -16.9181F, -2.9684F, -0.314F, 0.4651F));
/* 151 */     PartDefinition cube_r34 = lower_body.m_171599_("cube_r34", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(6.2819F, 1.9975F, -5.1805F, 4.0F, 3.0F, 4.0F, new CubeDeformation(1.0F)), 
/* 152 */         PartPose.m_171423_(0.5F, -17.7299F, 16.7232F, 2.7588F, 0.5072F, -2.9821F));
/* 153 */     PartDefinition cube_r35 = lower_body.m_171599_("cube_r35", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171480_().m_171488_(-11.323F, -0.897F, 3.6387F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 154 */         PartPose.m_171423_(0.5F, -24.7299F, 15.2232F, 0.1408F, -0.5072F, 2.9821F));
/* 155 */     PartDefinition cube_r36 = lower_body.m_171599_("cube_r36", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(6.2819F, -4.7278F, 4.7527F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 156 */         PartPose.m_171423_(0.5F, -17.7299F, 16.7232F, 0.1408F, 0.5072F, -2.9821F));
/* 157 */     PartDefinition cube_r37 = lower_body.m_171599_("cube_r37", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171480_().m_171488_(-11.323F, -1.877F, -6.1312F, 4.0F, 3.0F, 4.0F, new CubeDeformation(1.0F)).m_171555_(false), 
/* 158 */         PartPose.m_171423_(0.5F, -24.7299F, 15.2232F, 2.7588F, -0.5072F, 2.9821F));
/* 159 */     PartDefinition cube_r38 = lower_body.m_171599_("cube_r38", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171480_().m_171488_(-3.0F, -26.0F, -22.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(1.0F)).m_171555_(false), 
/* 160 */         PartPose.m_171423_(-14.4407F, 1.5001F, -0.7433F, -0.3828F, 0.5072F, 0.1595F));
/* 161 */     PartDefinition cube_r39 = lower_body.m_171599_("cube_r39", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171480_().m_171488_(-2.0F, -0.2F, -2.4F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 162 */         PartPose.m_171423_(-16.6105F, -25.9603F, -10.3886F, -3.0008F, 0.5072F, 0.1595F));
/* 163 */     PartDefinition cube_r40 = lower_body.m_171599_("cube_r40", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(-1.0F, -26.0F, -22.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(1.0F)), 
/* 164 */         PartPose.m_171423_(8.4407F, -2.4999F, -5.7433F, -0.3828F, -0.5072F, -0.1595F));
/* 165 */     PartDefinition cube_r41 = lower_body.m_171599_("cube_r41", CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(-2.0F, -0.2F, -2.4F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 166 */         PartPose.m_171423_(10.6105F, -29.9603F, -15.3886F, -3.0008F, -0.5072F, -0.1595F));
/* 167 */     PartDefinition cube_r42 = lower_body.m_171599_("cube_r42", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-5.0F, -1.0F, -1.0F, 3.0F, 11.0F, 2.0F, new CubeDeformation(5.35F)), 
/* 168 */         PartPose.m_171423_(11.2218F, -16.6812F, 6.9303F, 0.1309F, 0.7854F, 0.0F));
/* 169 */     PartDefinition cube_r43 = lower_body.m_171599_("cube_r43", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(2.0F, -1.0F, -1.0F, 3.0F, 11.0F, 2.0F, new CubeDeformation(5.35F)).m_171555_(false), 
/* 170 */         PartPose.m_171423_(-11.2218F, -16.6812F, 6.9303F, 0.1309F, -0.7854F, 0.0F));
/* 171 */     PartDefinition cube_r44 = lower_body.m_171599_("cube_r44", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(1.0F, -1.0F, -1.0F, 3.0F, 11.0F, 2.0F, new CubeDeformation(5.35F)).m_171555_(false), 
/* 172 */         PartPose.m_171423_(-11.2218F, -16.6812F, -6.9303F, -0.1309F, 0.7854F, 0.0F));
/* 173 */     PartDefinition cube_r45 = lower_body.m_171599_("cube_r45", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-4.0F, -1.0F, -1.0F, 3.0F, 11.0F, 2.0F, new CubeDeformation(5.35F)), 
/* 174 */         PartPose.m_171423_(11.2218F, -16.6812F, -6.9303F, -0.1309F, -0.7854F, 0.0F));
/* 175 */     PartDefinition cube_r46 = lower_body.m_171599_("cube_r46", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-12.5F, -3.0F, -13.5F, 7.0F, 11.0F, 2.0F, new CubeDeformation(5.35F)).m_171555_(false), 
/* 176 */         PartPose.m_171423_(0.0F, -13.25F, -8.5F, -0.1309F, 1.5708F, 0.0F));
/* 177 */     PartDefinition cube_r47 = lower_body.m_171599_("cube_r47", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(5.5F, -3.0F, -13.5F, 7.0F, 11.0F, 2.0F, new CubeDeformation(5.35F)), 
/* 178 */         PartPose.m_171423_(0.0F, -13.25F, -8.5F, -0.1309F, -1.5708F, 0.0F));
/* 179 */     PartDefinition cube_r48 = lower_body.m_171599_("cube_r48", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-4.0F, -4.0F, -4.5F, 8.0F, 11.0F, 2.0F, new CubeDeformation(5.35F)), 
/* 180 */         PartPose.m_171423_(0.0F, -13.25F, -8.5F, -0.1309F, 0.0F, 0.0F));
/* 181 */     PartDefinition cube_r49 = lower_body.m_171599_("cube_r49", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-3.0F, -4.0F, 2.5F, 6.0F, 11.0F, 2.0F, new CubeDeformation(5.35F)), 
/* 182 */         PartPose.m_171423_(0.0F, -13.25F, 8.5F, 0.1309F, 0.0F, 0.0F));
/* 183 */     PartDefinition cube_r50 = lower_body.m_171599_("cube_r50", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-6.0F, -1.0F, -1.0F, 6.0F, 11.0F, 2.0F, new CubeDeformation(3.0F)), 
/* 184 */         PartPose.m_171423_(11.2218F, -35.4312F, 6.9303F, 0.1309F, 0.7854F, 0.0F));
/* 185 */     PartDefinition cube_r51 = lower_body.m_171599_("cube_r51", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(0.0F, -1.0F, -1.0F, 6.0F, 11.0F, 2.0F, new CubeDeformation(3.0F)).m_171555_(false), 
/* 186 */         PartPose.m_171423_(-11.2218F, -35.4312F, 6.9303F, 0.1309F, -0.7854F, 0.0F));
/* 187 */     PartDefinition cube_r52 = lower_body.m_171599_("cube_r52", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(0.0F, -1.0F, -1.0F, 6.0F, 11.0F, 2.0F, new CubeDeformation(3.0F)).m_171555_(false), 
/* 188 */         PartPose.m_171423_(-11.2218F, -35.4312F, -6.9303F, -0.1309F, 0.7854F, 0.0F));
/* 189 */     PartDefinition cube_r53 = lower_body.m_171599_("cube_r53", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-6.0F, -1.0F, -1.0F, 6.0F, 11.0F, 2.0F, new CubeDeformation(3.0F)), 
/* 190 */         PartPose.m_171423_(11.2218F, -35.4312F, -6.9303F, -0.1309F, -0.7854F, 0.0F));
/* 191 */     PartDefinition cube_r54 = lower_body.m_171599_("cube_r54", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-13.5F, -3.0F, -13.5F, 10.0F, 11.0F, 2.0F, new CubeDeformation(3.0F)).m_171555_(false), 
/* 192 */         PartPose.m_171423_(0.0F, -32.0F, -8.5F, -0.1309F, 1.5708F, 0.0F));
/* 193 */     PartDefinition cube_r55 = lower_body.m_171599_("cube_r55", CubeListBuilder.m_171558_().m_171514_(0, 1).m_171480_().m_171488_(0.0F, -8.0F, -7.25F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 194 */         PartPose.m_171423_(-21.7227F, -42.5216F, 0.0F, -1.1772F, 1.5624F, -0.8713F));
/* 195 */     PartDefinition cube_r56 = lower_body.m_171599_("cube_r56", CubeListBuilder.m_171558_().m_171514_(0, 1).m_171488_(0.0F, -8.0F, -7.25F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 196 */         PartPose.m_171423_(21.7227F, -42.5216F, 0.0F, -1.1772F, -1.5624F, 0.8713F));
/* 197 */     PartDefinition cube_r57 = lower_body.m_171599_("cube_r57", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(3.5F, -3.0F, -13.5F, 10.0F, 11.0F, 2.0F, new CubeDeformation(3.0F)), 
/* 198 */         PartPose.m_171423_(0.0F, -32.0F, -8.5F, -0.1309F, -1.5708F, 0.0F));
/* 199 */     PartDefinition cube_r58 = lower_body.m_171599_("cube_r58", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-5.0F, -4.0F, -4.5F, 10.0F, 11.0F, 2.0F, new CubeDeformation(3.0F)), 
/* 200 */         PartPose.m_171423_(0.0F, -32.0F, -8.5F, -0.1309F, 0.0F, 0.0F));
/* 201 */     PartDefinition cube_r59 = lower_body.m_171599_("cube_r59", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-5.0F, -4.0F, 2.5F, 10.0F, 11.0F, 2.0F, new CubeDeformation(3.0F)), 
/* 202 */         PartPose.m_171423_(0.0F, -32.0F, 8.5F, 0.1309F, 0.0F, 0.0F));
/* 203 */     PartDefinition bone7 = partdefinition.m_171599_("bone7", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 204 */     PartDefinition bone3 = bone7.m_171599_("bone3", CubeListBuilder.m_171558_(), PartPose.m_171423_(-2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0873F));
/* 205 */     PartDefinition cube_r60 = bone3.m_171599_("cube_r60", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(3.2688F, 9.2908F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 206 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.5123F, 0.2061F, 1.0421F));
/* 207 */     PartDefinition cube_r61 = bone3.m_171599_("cube_r61", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(-1.4654F, -3.1676F, 0.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 208 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.3702F, 0.4149F, 0.5868F));
/* 209 */     PartDefinition cube_r62 = bone3.m_171599_("cube_r62", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(-2.3751F, -13.5346F, 0.0F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 210 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.4733F, 0.2888F, 0.8836F));
/* 211 */     PartDefinition cube_r63 = bone3.m_171599_("cube_r63", 
/* 212 */         CubeListBuilder.m_171558_().m_171514_(48, 8).m_171488_(-1.2F, -1.1F, -1.85F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)).m_171514_(0, 57).m_171488_(-1.2F, -1.1F, -0.85F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.3F)), 
/* 213 */         PartPose.m_171423_(39.3607F, -37.4883F, -22.571F, -0.6265F, 0.0179F, 1.1071F));
/* 214 */     PartDefinition bone5 = bone7.m_171599_("bone5", CubeListBuilder.m_171558_(), PartPose.m_171423_(-6.0F, 8.0F, 3.0F, 0.0814F, -0.2947F, -0.2739F));
/* 215 */     PartDefinition cube_r64 = bone5.m_171599_("cube_r64", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(3.2688F, 9.2908F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 216 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.5123F, 0.2061F, 1.0421F));
/* 217 */     PartDefinition cube_r65 = bone5.m_171599_("cube_r65", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(-1.4654F, -3.1676F, 0.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 218 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.3702F, 0.4149F, 0.5868F));
/* 219 */     PartDefinition cube_r66 = bone5.m_171599_("cube_r66", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(-2.3751F, -13.5346F, 0.0F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 220 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.4733F, 0.2888F, 0.8836F));
/* 221 */     PartDefinition cube_r67 = bone5.m_171599_("cube_r67", 
/* 222 */         CubeListBuilder.m_171558_().m_171514_(48, 8).m_171488_(-1.2F, -1.1F, -1.85F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)).m_171514_(0, 57).m_171488_(-1.2F, -1.1F, -0.85F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.3F)), 
/* 223 */         PartPose.m_171423_(39.3607F, -37.4883F, -22.571F, -0.6265F, 0.0179F, 1.1071F));
/* 224 */     PartDefinition bone4 = bone7.m_171599_("bone4", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.1464F, -0.3651F, 0.4215F));
/* 225 */     PartDefinition cube_r68 = bone4.m_171599_("cube_r68", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(3.2688F, 9.2908F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 226 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.5123F, 0.2061F, 1.0421F));
/* 227 */     PartDefinition cube_r69 = bone4.m_171599_("cube_r69", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(-1.4654F, -3.1676F, 0.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 228 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.3702F, 0.4149F, 0.5868F));
/* 229 */     PartDefinition cube_r70 = bone4.m_171599_("cube_r70", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(-2.3751F, -13.5346F, 0.0F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 230 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.4733F, 0.2888F, 0.8836F));
/* 231 */     PartDefinition cube_r71 = bone4.m_171599_("cube_r71", 
/* 232 */         CubeListBuilder.m_171558_().m_171514_(48, 8).m_171488_(-1.2F, -1.1F, -1.85F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)).m_171514_(0, 57).m_171488_(-1.2F, -1.1F, -0.85F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.3F)), 
/* 233 */         PartPose.m_171423_(39.3607F, -37.4883F, -22.571F, -0.6265F, 0.0179F, 1.1071F));
/* 234 */     PartDefinition bone6 = bone7.m_171599_("bone6", CubeListBuilder.m_171558_(), PartPose.m_171423_(-2.0F, 2.0F, 3.0F, 0.2925F, -0.7838F, -0.3348F));
/* 235 */     PartDefinition cube_r72 = bone6.m_171599_("cube_r72", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(3.2688F, 9.2908F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 236 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.5123F, 0.2061F, 1.0421F));
/* 237 */     PartDefinition cube_r73 = bone6.m_171599_("cube_r73", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(-1.4654F, -3.1676F, 0.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 238 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.3702F, 0.4149F, 0.5868F));
/* 239 */     PartDefinition cube_r74 = bone6.m_171599_("cube_r74", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171488_(-2.3751F, -13.5346F, 0.0F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 240 */         PartPose.m_171423_(30.5328F, -25.3891F, -16.5253F, 0.4733F, 0.2888F, 0.8836F));
/* 241 */     PartDefinition cube_r75 = bone6.m_171599_("cube_r75", 
/* 242 */         CubeListBuilder.m_171558_().m_171514_(48, 8).m_171488_(-1.2F, -1.1F, -1.85F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)).m_171514_(0, 57).m_171488_(-1.2F, -1.1F, -0.85F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.3F)), 
/* 243 */         PartPose.m_171423_(39.3607F, -37.4883F, -22.571F, -0.6265F, 0.0179F, 1.1071F));
/* 244 */     PartDefinition bone8 = partdefinition.m_171599_("bone8", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 245 */     PartDefinition bone9 = bone8.m_171599_("bone9", CubeListBuilder.m_171558_(), PartPose.m_171423_(2.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.0873F));
/* 246 */     PartDefinition cube_r76 = bone9.m_171599_("cube_r76", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(-4.2688F, 9.2908F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 247 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.5123F, -0.2061F, -1.0421F));
/* 248 */     PartDefinition cube_r77 = bone9.m_171599_("cube_r77", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(0.4654F, -3.1676F, 0.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 249 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.3702F, -0.4149F, -0.5868F));
/* 250 */     PartDefinition cube_r78 = bone9.m_171599_("cube_r78", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(1.3751F, -13.5346F, 0.0F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 251 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.4733F, -0.2888F, -0.8836F));
/* 252 */     PartDefinition cube_r79 = bone9.m_171599_("cube_r79", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171480_().m_171488_(-2.8F, -1.1F, -1.85F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(0, 57).m_171480_()
/* 253 */         .m_171488_(-2.8F, -1.1F, -0.85F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(-39.3607F, -37.4883F, -22.571F, -0.6265F, -0.0179F, -1.1071F));
/* 254 */     PartDefinition bone10 = bone8.m_171599_("bone10", CubeListBuilder.m_171558_(), PartPose.m_171423_(6.0F, 8.0F, 3.0F, 0.0814F, 0.2947F, 0.2739F));
/* 255 */     PartDefinition cube_r80 = bone10.m_171599_("cube_r80", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(-4.2688F, 9.2908F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 256 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.5123F, -0.2061F, -1.0421F));
/* 257 */     PartDefinition cube_r81 = bone10.m_171599_("cube_r81", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(0.4654F, -3.1676F, 0.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 258 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.3702F, -0.4149F, -0.5868F));
/* 259 */     PartDefinition cube_r82 = bone10.m_171599_("cube_r82", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(1.3751F, -13.5346F, 0.0F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 260 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.4733F, -0.2888F, -0.8836F));
/* 261 */     PartDefinition cube_r83 = bone10.m_171599_("cube_r83", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171480_().m_171488_(-2.8F, -1.1F, -1.85F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(0, 57).m_171480_()
/* 262 */         .m_171488_(-2.8F, -1.1F, -0.85F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(-39.3607F, -37.4883F, -22.571F, -0.6265F, -0.0179F, -1.1071F));
/* 263 */     PartDefinition bone11 = bone8.m_171599_("bone11", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.1464F, 0.3651F, -0.4215F));
/* 264 */     PartDefinition cube_r84 = bone11.m_171599_("cube_r84", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(-4.2688F, 9.2908F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 265 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.5123F, -0.2061F, -1.0421F));
/* 266 */     PartDefinition cube_r85 = bone11.m_171599_("cube_r85", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(0.4654F, -3.1676F, 0.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 267 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.3702F, -0.4149F, -0.5868F));
/* 268 */     PartDefinition cube_r86 = bone11.m_171599_("cube_r86", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(1.3751F, -13.5346F, 0.0F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 269 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.4733F, -0.2888F, -0.8836F));
/* 270 */     PartDefinition cube_r87 = bone11.m_171599_("cube_r87", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171480_().m_171488_(-2.8F, -1.1F, -1.85F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(0, 57).m_171480_()
/* 271 */         .m_171488_(-2.8F, -1.1F, -0.85F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(-39.3607F, -37.4883F, -22.571F, -0.6265F, -0.0179F, -1.1071F));
/* 272 */     PartDefinition bone12 = bone8.m_171599_("bone12", CubeListBuilder.m_171558_(), PartPose.m_171423_(2.0F, 2.0F, 3.0F, 0.2925F, 0.7838F, 0.3348F));
/* 273 */     PartDefinition cube_r88 = bone12.m_171599_("cube_r88", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(-4.2688F, 9.2908F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 274 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.5123F, -0.2061F, -1.0421F));
/* 275 */     PartDefinition cube_r89 = bone12.m_171599_("cube_r89", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(0.4654F, -3.1676F, 0.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 276 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.3702F, -0.4149F, -0.5868F));
/* 277 */     PartDefinition cube_r90 = bone12.m_171599_("cube_r90", CubeListBuilder.m_171558_().m_171514_(1, 38).m_171480_().m_171488_(1.3751F, -13.5346F, 0.0F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 278 */         PartPose.m_171423_(-30.5328F, -25.3891F, -16.5253F, 0.4733F, -0.2888F, -0.8836F));
/* 279 */     PartDefinition cube_r91 = bone12.m_171599_("cube_r91", CubeListBuilder.m_171558_().m_171514_(48, 8).m_171480_().m_171488_(-2.8F, -1.1F, -1.85F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(0, 57).m_171480_()
/* 280 */         .m_171488_(-2.8F, -1.1F, -0.85F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(-39.3607F, -37.4883F, -22.571F, -0.6265F, -0.0179F, -1.1071F));
/* 281 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 286 */     this.eye_head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 287 */     this.eye_head6.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 288 */     this.eye_head2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 289 */     this.eye_head3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 290 */     this.eye_head4.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 291 */     this.eye_head5.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 292 */     this.upper_body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 293 */     this.lower_body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 294 */     this.bone7.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 295 */     this.bone8.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 299 */     this.eye_head6.f_104204_ = netHeadYaw / 57.295776F;
/* 300 */     this.eye_head6.f_104203_ = headPitch / 57.295776F;
/* 301 */     this.eye_head.f_104204_ = netHeadYaw / 57.295776F;
/* 302 */     this.eye_head.f_104203_ = headPitch / 57.295776F;
/* 303 */     this.eye_head2.f_104204_ = netHeadYaw / 57.295776F;
/* 304 */     this.eye_head2.f_104203_ = headPitch / 57.295776F;
/* 305 */     this.eye_head3.f_104204_ = netHeadYaw / 57.295776F;
/* 306 */     this.eye_head3.f_104203_ = headPitch / 57.295776F;
/* 307 */     this.eye_head4.f_104204_ = netHeadYaw / 57.295776F;
/* 308 */     this.eye_head4.f_104203_ = headPitch / 57.295776F;
/* 309 */     this.eye_head5.f_104204_ = netHeadYaw / 57.295776F;
/* 310 */     this.eye_head5.f_104203_ = headPitch / 57.295776F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit1_2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */