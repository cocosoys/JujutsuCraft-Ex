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
/*     */ public class Modelcursedspirit3_13<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_13"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart left_leg1;
/*     */   public final ModelPart left_leg2;
/*     */   public final ModelPart left_leg3;
/*     */   public final ModelPart right_leg1;
/*     */   public final ModelPart right_leg2;
/*     */   public final ModelPart right_leg3;
/*     */   public final ModelPart body;
/*     */   
/*     */   public Modelcursedspirit3_13(ModelPart root) {
/*  36 */     this.head = root.m_171324_("head");
/*  37 */     this.left_leg1 = root.m_171324_("left_leg1");
/*  38 */     this.left_leg2 = root.m_171324_("left_leg2");
/*  39 */     this.left_leg3 = root.m_171324_("left_leg3");
/*  40 */     this.right_leg1 = root.m_171324_("right_leg1");
/*  41 */     this.right_leg2 = root.m_171324_("right_leg2");
/*  42 */     this.right_leg3 = root.m_171324_("right_leg3");
/*  43 */     this.body = root.m_171324_("body");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  47 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  48 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  49 */     PartDefinition head = partdefinition.m_171599_("head", 
/*  50 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -6.0F, -7.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(32, 30).m_171488_(-4.0F, -0.75F, -7.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(-0.3F)).m_171514_(6, 6)
/*  51 */         .m_171488_(-4.0F, -1.25F, -7.75F, 8.0F, 2.0F, 2.0F, new CubeDeformation(-0.5F)).m_171514_(24, 4).m_171488_(-4.0F, -0.5F, -7.25F, 8.0F, 2.0F, 2.0F, new CubeDeformation(-0.5F)).m_171514_(4, 4)
/*  52 */         .m_171488_(-5.0F, -1.25F, -7.75F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.55F)).m_171514_(4, 4).m_171480_().m_171488_(2.0F, -1.25F, -7.75F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.55F)).m_171555_(false), 
/*  53 */         PartPose.m_171419_(0.0F, -12.0F, -14.0F));
/*  54 */     PartDefinition cube_r1 = head.m_171599_("cube_r1", 
/*  55 */         CubeListBuilder.m_171558_().m_171514_(3, 3).m_171480_().m_171488_(-4.5F, -0.75F, -2.25F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(3, 3).m_171488_(1.5F, -0.75F, -2.25F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.75F)), 
/*  56 */         PartPose.m_171423_(0.0F, 1.2574F, 0.0074F, -1.9199F, 0.0F, 0.0F));
/*  57 */     PartDefinition cube_r2 = head.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, 1.5F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(-1.0F)), 
/*  58 */         PartPose.m_171423_(0.0F, 1.5237F, -3.2164F, 0.6109F, 0.0F, 0.0F));
/*  59 */     PartDefinition cube_r3 = head.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(24, 4).m_171488_(-3.0F, -0.5F, 1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(-0.5F)), PartPose.m_171423_(0.0F, 4.5F, -6.25F, 0.6109F, 0.0F, 0.0F));
/*  60 */     PartDefinition cube_r4 = head.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(34, 32).m_171488_(-3.0F, -0.5F, -2.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(-0.3F)), 
/*  61 */         PartPose.m_171423_(0.0F, 3.75F, -3.0F, 0.6109F, 0.0F, 0.0F));
/*  62 */     PartDefinition left_leg1 = partdefinition.m_171599_("left_leg1", CubeListBuilder.m_171558_(), PartPose.m_171419_(6.0F, -9.0F, -11.0F));
/*  63 */     PartDefinition cube_r5 = left_leg1.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(21, 22).m_171488_(-1.5F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.5F)), 
/*  64 */         PartPose.m_171423_(15.6157F, 31.5851F, -15.704F, -0.9599F, 0.0F, 0.0F));
/*  65 */     PartDefinition cube_r6 = left_leg1.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(3.7693F, -4.204F, 2.2334F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.3F)), 
/*  66 */         PartPose.m_171423_(8.9758F, 15.9773F, -8.1645F, -0.5727F, 1.2422F, -0.743F));
/*  67 */     PartDefinition cube_r7 = left_leg1.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(4.7597F, -4.204F, -0.8355F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.35F)), 
/*  68 */         PartPose.m_171423_(8.9758F, 15.9773F, -8.1645F, -0.2329F, 0.711F, -0.3486F));
/*  69 */     PartDefinition cube_r8 = left_leg1.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(40, 18).m_171488_(-4.2304F, -19.5815F, -8.109F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.4F)), 
/*  70 */         PartPose.m_171423_(8.9758F, 15.9773F, -8.1645F, -1.3712F, -0.9708F, 0.5192F));
/*  71 */     PartDefinition cube_r9 = left_leg1.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(4.0472F, -19.5815F, -5.8145F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.4F)), 
/*  72 */         PartPose.m_171423_(8.9758F, 15.9773F, -8.1645F, -0.6079F, -0.2499F, -0.6408F));
/*  73 */     PartDefinition cube_r10 = left_leg1.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(40, 17).m_171488_(4.1386F, -4.5874F, -1.8355F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.35F)), 
/*  74 */         PartPose.m_171423_(8.9758F, 15.9773F, -8.1645F, -0.4575F, 0.6062F, -0.7126F));
/*  75 */     PartDefinition cube_r11 = left_leg1.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(5.9733F, -19.5815F, -0.8355F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.45F)), 
/*  76 */         PartPose.m_171423_(8.9758F, 15.9773F, -8.1645F, -0.6439F, 0.3979F, -1.0942F));
/*  77 */     PartDefinition left_leg2 = partdefinition.m_171599_("left_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(6.0F, -8.0F, -7.0F));
/*  78 */     PartDefinition cube_r12 = left_leg2.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(21, 22).m_171488_(0.7632F, 7.2806F, 5.3431F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)), 
/*  79 */         PartPose.m_171423_(13.7568F, 20.541F, 3.6444F, -0.5616F, -0.1306F, 0.3776F));
/*  80 */     PartDefinition cube_r13 = left_leg2.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-0.5076F, -10.7905F, -0.3899F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.3F)), 
/*  81 */         PartPose.m_171423_(13.7568F, 20.541F, 3.6444F, 0.09F, 0.4519F, 0.163F));
/*  82 */     PartDefinition cube_r14 = left_leg2.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-0.2568F, -10.7905F, -0.75F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.35F)), 
/*  83 */         PartPose.m_171423_(13.7568F, 20.541F, 3.6444F, 0.0815F, -0.1133F, 0.1144F));
/*  84 */     PartDefinition cube_r15 = left_leg2.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(40, 18).m_171488_(-2.0F, -6.5F, -1.25F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.4F)), 
/*  85 */         PartPose.m_171423_(4.2486F, 3.0695F, 0.6946F, 2.3802F, -1.235F, 2.8537F));
/*  86 */     PartDefinition cube_r16 = left_leg2.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-1.2266F, -6.5F, -0.8943F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.4F)), 
/*  87 */         PartPose.m_171423_(4.2486F, 3.0695F, 0.6946F, 0.2926F, -0.6627F, -1.2039F));
/*  88 */     PartDefinition cube_r17 = left_leg2.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(40, 17).m_171488_(1.3349F, -12.3775F, -1.75F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.35F)), 
/*  89 */         PartPose.m_171423_(13.7568F, 20.541F, 3.6444F, 0.1118F, -0.0836F, -0.1911F));
/*  90 */     PartDefinition cube_r18 = left_leg2.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-1.2349F, -6.5F, -1.0855F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.45F)), 
/*  91 */         PartPose.m_171423_(4.2486F, 3.0695F, 0.6946F, 0.2305F, 0.0989F, -0.9974F));
/*  92 */     PartDefinition left_leg3 = partdefinition.m_171599_("left_leg3", CubeListBuilder.m_171558_(), PartPose.m_171419_(6.0F, 0.0F, 13.0F));
/*  93 */     PartDefinition cube_r19 = left_leg3.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(21, 22).m_171488_(7.3135F, 11.4776F, 8.1774F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)), 
/*  94 */         PartPose.m_171423_(12.9758F, 6.9773F, 2.8355F, -0.6109F, -0.2618F, 0.0F));
/*  95 */     PartDefinition cube_r20 = left_leg3.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(3.7693F, -4.204F, 2.2334F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.3F)), 
/*  96 */         PartPose.m_171423_(12.9758F, 6.9773F, 2.8355F, 0.0705F, 0.3132F, -0.2315F));
/*  97 */     PartDefinition cube_r21 = left_leg3.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(4.7597F, -4.204F, -0.8355F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.35F)), 
/*  98 */         PartPose.m_171423_(12.9758F, 6.9773F, 2.8355F, 0.0692F, -0.2527F, -0.2706F));
/*  99 */     PartDefinition cube_r22 = left_leg3.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(40, 18).m_171488_(-2.0F, -6.5F, -1.25F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.4F)), 
/* 100 */         PartPose.m_171423_(3.5541F, 0.5695F, 1.3736F, 2.7177F, -1.0292F, 1.8689F));
/* 101 */     PartDefinition cube_r23 = left_leg3.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-1.2266F, -6.5F, -0.8943F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.4F)), 
/* 102 */         PartPose.m_171423_(3.5541F, 0.5695F, 1.3736F, 0.3515F, -0.9075F, -1.923F));
/* 103 */     PartDefinition cube_r24 = left_leg3.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(40, 17).m_171488_(4.1386F, -4.5874F, -1.8355F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.35F)), 
/* 104 */         PartPose.m_171423_(12.9758F, 6.9773F, 2.8355F, 0.143F, -0.2201F, -0.5831F));
/* 105 */     PartDefinition cube_r25 = left_leg3.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-1.2349F, -6.5F, -1.0855F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.45F)), 
/* 106 */         PartPose.m_171423_(3.5541F, 0.5695F, 1.3736F, 0.2161F, -0.149F, -1.6743F));
/* 107 */     PartDefinition right_leg1 = partdefinition.m_171599_("right_leg1", CubeListBuilder.m_171558_(), PartPose.m_171419_(-6.0F, -9.0F, -11.0F));
/* 108 */     PartDefinition cube_r26 = right_leg1.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(21, 22).m_171480_().m_171488_(-2.5F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 109 */         PartPose.m_171423_(-15.6157F, 31.5851F, -15.704F, -0.9599F, 0.0F, 0.0F));
/* 110 */     PartDefinition cube_r27 = right_leg1.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-5.7693F, -4.204F, 2.2334F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(-8.9758F, 15.9773F, -8.1645F, -0.5727F, -1.2422F, 0.743F));
/* 112 */     PartDefinition cube_r28 = right_leg1.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-6.7597F, -4.204F, -0.8355F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.35F)).m_171555_(false), 
/* 113 */         PartPose.m_171423_(-8.9758F, 15.9773F, -8.1645F, -0.2329F, -0.711F, 0.3486F));
/* 114 */     PartDefinition cube_r29 = right_leg1.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(40, 18).m_171480_().m_171488_(0.2304F, -19.5815F, -8.109F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.4F)).m_171555_(false), 
/* 115 */         PartPose.m_171423_(-8.9758F, 15.9773F, -8.1645F, -1.3712F, 0.9708F, -0.5192F));
/* 116 */     PartDefinition cube_r30 = right_leg1.m_171599_("cube_r30", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-6.0472F, -19.5815F, -5.8145F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.4F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(-8.9758F, 15.9773F, -8.1645F, -0.6079F, 0.2499F, 0.6408F));
/* 118 */     PartDefinition cube_r31 = right_leg1.m_171599_("cube_r31", CubeListBuilder.m_171558_().m_171514_(40, 17).m_171480_().m_171488_(-8.1386F, -4.5874F, -1.8355F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.35F)).m_171555_(false), 
/* 119 */         PartPose.m_171423_(-8.9758F, 15.9773F, -8.1645F, -0.4575F, -0.6062F, 0.7126F));
/* 120 */     PartDefinition cube_r32 = right_leg1.m_171599_("cube_r32", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-7.9733F, -19.5815F, -0.8355F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(-8.9758F, 15.9773F, -8.1645F, -0.6439F, -0.3979F, 1.0942F));
/* 122 */     PartDefinition right_leg2 = partdefinition.m_171599_("right_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-6.0F, -8.0F, -7.0F));
/* 123 */     PartDefinition cube_r33 = right_leg2.m_171599_("cube_r33", CubeListBuilder.m_171558_().m_171514_(21, 22).m_171480_().m_171488_(-4.7632F, 7.2806F, 5.3431F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(-13.7568F, 20.541F, 3.6444F, -0.5616F, 0.1306F, -0.3776F));
/* 125 */     PartDefinition cube_r34 = right_leg2.m_171599_("cube_r34", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-1.4924F, -10.7905F, -0.3899F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 126 */         PartPose.m_171423_(-13.7568F, 20.541F, 3.6444F, 0.09F, -0.4519F, -0.163F));
/* 127 */     PartDefinition cube_r35 = right_leg2.m_171599_("cube_r35", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-1.7432F, -10.7905F, -0.75F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.35F)).m_171555_(false), 
/* 128 */         PartPose.m_171423_(-13.7568F, 20.541F, 3.6444F, 0.0815F, 0.1133F, -0.1144F));
/* 129 */     PartDefinition cube_r36 = right_leg2.m_171599_("cube_r36", CubeListBuilder.m_171558_().m_171514_(40, 18).m_171480_().m_171488_(-2.0F, -6.5F, -1.25F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.4F)).m_171555_(false), 
/* 130 */         PartPose.m_171423_(-4.2486F, 3.0695F, 0.6946F, 2.3802F, 1.235F, -2.8537F));
/* 131 */     PartDefinition cube_r37 = right_leg2.m_171599_("cube_r37", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-0.7734F, -6.5F, -0.8943F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.4F)).m_171555_(false), 
/* 132 */         PartPose.m_171423_(-4.2486F, 3.0695F, 0.6946F, 0.2926F, 0.6627F, 1.2039F));
/* 133 */     PartDefinition cube_r38 = right_leg2.m_171599_("cube_r38", CubeListBuilder.m_171558_().m_171514_(40, 17).m_171480_().m_171488_(-5.3349F, -12.3775F, -1.75F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.35F)).m_171555_(false), 
/* 134 */         PartPose.m_171423_(-13.7568F, 20.541F, 3.6444F, 0.1118F, 0.0836F, 0.1911F));
/* 135 */     PartDefinition cube_r39 = right_leg2.m_171599_("cube_r39", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-0.7651F, -6.5F, -1.0855F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 136 */         PartPose.m_171423_(-4.2486F, 3.0695F, 0.6946F, 0.2305F, -0.0989F, 0.9974F));
/* 137 */     PartDefinition right_leg3 = partdefinition.m_171599_("right_leg3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-6.0F, 0.0F, 13.0F));
/* 138 */     PartDefinition cube_r40 = right_leg3.m_171599_("cube_r40", CubeListBuilder.m_171558_().m_171514_(21, 22).m_171480_().m_171488_(-11.3135F, 11.4776F, 8.1774F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 139 */         PartPose.m_171423_(-12.9758F, 6.9773F, 2.8355F, -0.6109F, 0.2618F, 0.0F));
/* 140 */     PartDefinition cube_r41 = right_leg3.m_171599_("cube_r41", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-5.7693F, -4.204F, 2.2334F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 141 */         PartPose.m_171423_(-12.9758F, 6.9773F, 2.8355F, 0.0705F, -0.3132F, 0.2315F));
/* 142 */     PartDefinition cube_r42 = right_leg3.m_171599_("cube_r42", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-6.7597F, -4.204F, -0.8355F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.35F)).m_171555_(false), 
/* 143 */         PartPose.m_171423_(-12.9758F, 6.9773F, 2.8355F, 0.0692F, 0.2527F, 0.2706F));
/* 144 */     PartDefinition cube_r43 = right_leg3.m_171599_("cube_r43", CubeListBuilder.m_171558_().m_171514_(40, 18).m_171480_().m_171488_(-2.0F, -6.5F, -1.25F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.4F)).m_171555_(false), 
/* 145 */         PartPose.m_171423_(-3.5541F, 0.5695F, 1.3736F, 2.7177F, 1.0292F, -1.8689F));
/* 146 */     PartDefinition cube_r44 = right_leg3.m_171599_("cube_r44", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-0.7734F, -6.5F, -0.8943F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.4F)).m_171555_(false), 
/* 147 */         PartPose.m_171423_(-3.5541F, 0.5695F, 1.3736F, 0.3515F, 0.9075F, 1.923F));
/* 148 */     PartDefinition cube_r45 = right_leg3.m_171599_("cube_r45", CubeListBuilder.m_171558_().m_171514_(40, 17).m_171480_().m_171488_(-8.1386F, -4.5874F, -1.8355F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.35F)).m_171555_(false), 
/* 149 */         PartPose.m_171423_(-12.9758F, 6.9773F, 2.8355F, 0.143F, 0.2201F, 0.5831F));
/* 150 */     PartDefinition cube_r46 = right_leg3.m_171599_("cube_r46", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-0.7651F, -6.5F, -1.0855F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 151 */         PartPose.m_171423_(-3.5541F, 0.5695F, 1.3736F, 0.2161F, 0.149F, 1.6743F));
/* 152 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 1.0F, -15.0F));
/* 153 */     PartDefinition cube_r47 = body.m_171599_("cube_r47", 
/* 154 */         CubeListBuilder.m_171558_().m_171514_(16, 16).m_171488_(-2.0F, -8.0F, 3.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(16, 16).m_171488_(-4.0F, -6.0F, 1.25F, 8.0F, 12.0F, 4.0F, new CubeDeformation(1.2F)), 
/* 155 */         PartPose.m_171423_(0.0F, -4.0F, 6.0F, 1.0908F, 0.0F, 0.0F));
/* 156 */     PartDefinition cube_r48 = body.m_171599_("cube_r48", CubeListBuilder.m_171558_().m_171514_(40, 18).m_171480_().m_171488_(-4.0F, -2.5F, -2.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(1.21F)).m_171555_(false), 
/* 157 */         PartPose.m_171423_(-3.0F, 0.0957F, 26.8521F, 1.4066F, -0.0594F, -0.3442F));
/* 158 */     PartDefinition cube_r49 = body.m_171599_("cube_r49", CubeListBuilder.m_171558_().m_171514_(40, 18).m_171488_(-4.0F, -2.5F, -2.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(1.2F)), 
/* 159 */         PartPose.m_171423_(3.0F, 0.0957F, 26.8521F, 1.4066F, 0.0594F, 0.3442F));
/* 160 */     PartDefinition cube_r50 = body.m_171599_("cube_r50", 
/* 161 */         CubeListBuilder.m_171558_().m_171514_(16, 23).m_171488_(-4.0F, 9.5F, -1.25F, 8.0F, 5.0F, 4.0F, new CubeDeformation(1.0F)).m_171514_(40, 18).m_171488_(-4.0F, 4.5F, -1.25F, 8.0F, 5.0F, 4.0F, new CubeDeformation(0.8F)), 
/* 162 */         PartPose.m_171423_(0.0F, -4.7385F, 9.303F, 1.2217F, 0.0F, 0.0F));
/* 163 */     PartDefinition cube_r51 = body.m_171599_("cube_r51", CubeListBuilder.m_171558_().m_171514_(40, 18).m_171488_(-4.0F, -2.5F, -1.25F, 8.0F, 5.0F, 4.0F, new CubeDeformation(1.0F)), 
/* 164 */         PartPose.m_171423_(0.0F, -5.1331F, 10.2259F, 1.2217F, 0.0F, 0.0F));
/* 165 */     PartDefinition cube_r52 = body.m_171599_("cube_r52", 
/* 166 */         CubeListBuilder.m_171558_().m_171514_(16, 16).m_171488_(-3.25F, 13.75F, -1.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(1.19F)).m_171514_(16, 16).m_171488_(-5.25F, -7.25F, -2.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(1.19F)), 
/* 167 */         PartPose.m_171423_(0.0F, -6.8828F, 7.5007F, 1.0577F, 0.3463F, -0.189F));
/* 168 */     PartDefinition cube_r53 = body.m_171599_("cube_r53", CubeListBuilder.m_171558_().m_171514_(16, 16).m_171480_().m_171488_(1.25F, 13.75F, -1.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(1.19F)).m_171555_(false).m_171514_(16, 16).m_171480_()
/* 169 */         .m_171488_(3.25F, -7.25F, -2.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(1.19F)).m_171555_(false), PartPose.m_171423_(0.0F, -6.8828F, 7.5007F, 1.0577F, -0.3463F, 0.189F));
/* 170 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 175 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 176 */     this.left_leg1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 177 */     this.left_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 178 */     this.left_leg3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 179 */     this.right_leg1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 180 */     this.right_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 181 */     this.right_leg3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 182 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 186 */     this.head.f_104204_ = netHeadYaw / 57.295776F;
/* 187 */     this.head.f_104203_ = headPitch / 57.295776F;
/* 188 */     this.right_leg1.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 189 */     this.right_leg2.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 190 */     this.left_leg1.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 191 */     this.left_leg2.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 192 */     this.left_leg3.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 193 */     this.right_leg3.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_13.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */