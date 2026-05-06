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
/*     */ public class ModelMahoraga_frog6<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_mahoraga_frog_6"), "main");
/*     */   public final ModelPart body;
/*     */   
/*     */   public ModelMahoraga_frog6(ModelPart root) {
/*  28 */     this.body = root.m_171324_("body");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 16.0F, -5.0F));
/*  35 */     PartDefinition head = body.m_171599_("head", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -4.0F, -7.0F, -0.2618F, 0.0F, 0.0F));
/*  36 */     PartDefinition head1 = head.m_171599_("head1", 
/*  37 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-6.9888F, -11.7558F, -6.6826F, 14.0F, 4.0F, 13.0F, new CubeDeformation(0.11F)).m_171555_(false).m_171514_(0, 0)
/*  38 */         .m_171488_(-12.0584F, -5.4743F, -6.6826F, 24.0F, 6.0F, 13.0F, new CubeDeformation(0.1F)).m_171514_(0, 0).m_171488_(-9.0584F, -2.4743F, -6.6826F, 18.0F, 3.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  39 */         PartPose.m_171419_(-0.0112F, -3.5376F, -5.3345F));
/*  40 */     PartDefinition head3_r1 = head1.m_171599_("head3_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-9.0F, -1.8F, 2.0F, 18.0F, 3.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  41 */         PartPose.m_171423_(-0.0584F, 2.417F, -4.6829F, 1.6581F, 0.0F, 0.0F));
/*  42 */     PartDefinition head3_r2 = head1.m_171599_("head3_r2", 
/*  43 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-9.0F, 0.7F, 0.1F, 18.0F, 2.0F, 0.0F, new CubeDeformation(0.2F)).m_171514_(0, 0).m_171488_(-9.0F, -2.6F, 0.1F, 18.0F, 3.0F, 0.0F, new CubeDeformation(0.2F)), 
/*  44 */         PartPose.m_171423_(-0.0584F, 2.4257F, -4.7826F, 0.0873F, 0.0F, 0.0F));
/*  45 */     PartDefinition head2_r1 = head1.m_171599_("head2_r1", 
/*  46 */         CubeListBuilder.m_171558_().m_171514_(0, 110).m_171488_(-8.6F, -24.9919F, -7.8341F, 17.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).m_171514_(0, 103).m_171488_(-11.6F, -28.9919F, -7.8341F, 23.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)), 
/*  47 */         PartPose.m_171423_(0.0112F, 27.7252F, 5.3158F, 0.0873F, 0.0F, 0.0F));
/*  48 */     PartDefinition head1_r1 = head1.m_171599_("head1_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.2948F, -32.5792F, -0.7984F, 5.0F, 9.0F, 8.0F, new CubeDeformation(0.1F)), 
/*  49 */         PartPose.m_171423_(11.6022F, 27.9308F, 6.7687F, 0.3334F, -0.9754F, -0.3962F));
/*  50 */     PartDefinition head1_r2 = head1.m_171599_("head1_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-6.6471F, -32.4186F, -1.9856F, 5.0F, 9.0F, 8.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  51 */         PartPose.m_171423_(-10.9177F, 27.6338F, 7.9047F, 0.3334F, 0.9754F, 0.3962F));
/*  52 */     PartDefinition head1_r3 = head1.m_171599_("head1_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(7.4F, -32.1784F, -16.1239F, 11.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  53 */         PartPose.m_171423_(12.9111F, -13.4042F, 22.4681F, 0.8726F, 0.0F, 3.1416F));
/*  54 */     PartDefinition head1_r4 = head1.m_171599_("head1_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-8.5314F, -1.1064F, -9.4649F, 9.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), 
/*  55 */         PartPose.m_171423_(-0.0029F, -2.7312F, -4.6131F, 0.07F, 0.6998F, -2.9297F));
/*  56 */     PartDefinition head1_r5 = head1.m_171599_("head1_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(13.3267F, -30.9997F, -16.0332F, 9.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  57 */         PartPose.m_171423_(14.9619F, -32.2909F, -11.1974F, -0.1138F, -0.6949F, -3.0686F));
/*  58 */     PartDefinition head1_r6 = head1.m_171599_("head1_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(3.0457F, -30.9997F, -15.1334F, 9.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), 
/*  59 */         PartPose.m_171423_(5.0474F, -33.6526F, 4.3623F, -0.1138F, 0.6949F, 3.0686F));
/*  60 */     PartDefinition head1_r7 = head1.m_171599_("head1_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.4542F, -32.3989F, -16.0301F, 9.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  61 */         PartPose.m_171423_(-8.6469F, -13.5308F, 21.5834F, 0.8461F, 0.6949F, 3.0686F));
/*  62 */     PartDefinition head1_r8 = head1.m_171599_("head1_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(13.9182F, -33.1361F, -16.5463F, 9.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  63 */         PartPose.m_171423_(28.6564F, -12.1692F, 6.0237F, 0.8461F, -0.6949F, -3.0686F));
/*  64 */     PartDefinition head1_r9 = head1.m_171599_("head1_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(7.3F, -30.9997F, -17.0721F, 11.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), 
/*  65 */         PartPose.m_171423_(12.8109F, -33.4553F, 2.1073F, -0.0873F, 0.0F, 3.1416F));
/*  66 */     PartDefinition head1_r10 = head1.m_171599_("head1_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(7.2941F, -42.495F, -12.0171F, 8.0F, 4.0F, 13.0F, new CubeDeformation(0.1F)), 
/*  67 */         PartPose.m_171423_(-30.1435F, 10.0115F, 5.3345F, 0.0F, 0.0F, 0.8727F));
/*  68 */     PartDefinition head1_r11 = head1.m_171599_("head1_r11", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-14.8219F, -43.5674F, -12.0171F, 8.0F, 4.0F, 13.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  69 */         PartPose.m_171423_(30.6839F, 11.0625F, 5.3345F, 0.0F, 0.0F, -0.8727F));
/*  70 */     PartDefinition head1_r12 = head1.m_171599_("head1_r12", 
/*  71 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.9405F, -34.4129F, 0.6972F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.1F)).m_171514_(0, 0).m_171488_(-7.0875F, -34.4129F, 0.6972F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  72 */         PartPose.m_171423_(0.0112F, 13.3937F, -17.1193F, -0.733F, 0.0F, 0.0F));
/*  73 */     PartDefinition head1_r13 = head1.m_171599_("head1_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-6.9405F, -34.1448F, 3.5904F, 14.0F, 4.0F, 11.0F, new CubeDeformation(0.1F)), 
/*  74 */         PartPose.m_171423_(-0.0483F, -11.1977F, -23.2198F, -1.5708F, 0.0F, 0.0F));
/*  75 */     PartDefinition head1_r14 = head1.m_171599_("head1_r14", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-12.2941F, -47.6075F, 2.3255F, 5.0F, 4.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  76 */         PartPose.m_171423_(34.0228F, 5.2673F, -12.744F, -0.5713F, -0.5724F, -0.7003F));
/*  77 */     PartDefinition head1_r15 = head1.m_171599_("head1_r15", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(7.2941F, -47.6075F, 2.3255F, 5.0F, 4.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  78 */         PartPose.m_171423_(-34.0005F, 5.2673F, -12.744F, -0.5713F, 0.5724F, 0.7003F));
/*  79 */     PartDefinition head1_r16 = head1.m_171599_("head1_r16", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(3.6956F, -37.3418F, -16.1143F, 4.0F, 4.0F, 7.0F, new CubeDeformation(0.1F)), 
/*  80 */         PartPose.m_171423_(-14.5815F, 1.2737F, 24.2963F, 0.8416F, -0.3346F, 0.2854F));
/*  81 */     PartDefinition head1_r17 = head1.m_171599_("head1_r17", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.8F, -2.0F, -0.8F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.09F)), 
/*  82 */         PartPose.m_171423_(9.1409F, -5.7259F, -5.98F, 1.2774F, -0.744F, -0.5135F));
/*  83 */     PartDefinition head1_r18 = head1.m_171599_("head1_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.2F, -2.0F, -0.8F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/*  84 */         PartPose.m_171423_(-9.1186F, -5.7259F, -5.98F, 1.2774F, 0.744F, 0.5135F));
/*  85 */     PartDefinition head1_r19 = head1.m_171599_("head1_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.6956F, -37.3418F, -16.1143F, 4.0F, 4.0F, 7.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  86 */         PartPose.m_171423_(14.6038F, 1.2737F, 24.2963F, 0.8416F, 0.3346F, -0.2854F));
/*  87 */     PartDefinition head1_r20 = head1.m_171599_("head1_r20", CubeListBuilder.m_171558_().m_171514_(112, 0).m_171480_().m_171488_(-2.7695F, -37.9789F, -16.3127F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(9.0368F, 7.6273F, 25.796F, 0.9716F, 0.3449F, 0.4597F));
/*  89 */     PartDefinition head1_r21 = head1.m_171599_("head1_r21", CubeListBuilder.m_171558_().m_171514_(112, 0).m_171488_(-0.4114F, -37.9789F, -15.5605F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.3F)), 
/*  90 */         PartPose.m_171423_(-7.6144F, 7.6273F, 25.796F, 0.9716F, -0.3449F, -0.4597F));
/*  91 */     PartDefinition head1_r22 = head1.m_171599_("head1_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.3887F, -37.4789F, -17.9143F, 9.0F, 4.0F, 9.0F, new CubeDeformation(0.1F)), 
/*  92 */         PartPose.m_171423_(-0.1001F, 4.5236F, 28.3094F, 0.8901F, 0.0F, 0.0F));
/*  93 */     PartDefinition head2_r2 = head1.m_171599_("head2_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.4086F, 0.5187F, -1.8513F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false).m_171514_(0, 87).m_171480_()
/*  94 */         .m_171488_(-1.4086F, -0.9813F, -1.8513F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-6.9556F, -10.7229F, -7.0158F, 0.9741F, 0.4322F, -0.0276F));
/*  95 */     PartDefinition head1_r23 = head1.m_171599_("head1_r23", CubeListBuilder.m_171558_().m_171514_(112, 0).m_171480_().m_171488_(-0.3654F, -1.0408F, 0.1487F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  96 */         PartPose.m_171423_(-6.9556F, -10.7229F, -7.0158F, 0.9848F, 0.396F, -0.001F));
/*  97 */     PartDefinition head1_r24 = head1.m_171599_("head1_r24", 
/*  98 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5914F, 0.5187F, -1.8513F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.5F)).m_171514_(0, 87).m_171488_(-2.5914F, -0.9813F, -1.8513F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  99 */         PartPose.m_171423_(6.9779F, -10.7229F, -7.0158F, 0.9741F, -0.4322F, 0.0276F));
/* 100 */     PartDefinition head1_r25 = head1.m_171599_("head1_r25", CubeListBuilder.m_171558_().m_171514_(112, 0).m_171488_(-1.6346F, -1.0408F, 0.1487F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.2F)), 
/* 101 */         PartPose.m_171423_(6.9779F, -10.7229F, -7.0158F, 0.9848F, -0.396F, 0.001F));
/* 102 */     PartDefinition mouth1 = head1.m_171599_("mouth1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(1.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.m_171419_(6.8416F, -1.4743F, -1.6826F));
/* 103 */     PartDefinition mouth2 = head1.m_171599_("mouth2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-5.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.1F)).m_171555_(false), PartPose.m_171419_(-6.8192F, -1.4743F, -1.6826F));
/* 104 */     PartDefinition head2 = head.m_171599_("head2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -1.7451F, -9.947F));
/* 105 */     PartDefinition head2_r3 = head2.m_171599_("head2_r3", CubeListBuilder.m_171558_().m_171514_(0, 103).m_171488_(-5.5F, -29.2997F, -15.972F, 11.0F, 4.0F, 21.0F, new CubeDeformation(0.01F)), 
/* 106 */         PartPose.m_171423_(0.0F, 26.0528F, 11.085F, 0.0873F, 0.0F, 0.0F));
/* 107 */     PartDefinition head2_r4 = head2.m_171599_("head2_r4", CubeListBuilder.m_171558_().m_171514_(0, 103).m_171480_().m_171488_(0.8543F, -29.2997F, -14.0333F, 9.0F, 4.0F, 12.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/* 108 */         PartPose.m_171423_(-4.1247F, 26.556F, 5.3362F, 0.1138F, -0.6949F, -0.073F));
/* 109 */     PartDefinition head2_r5 = head2.m_171599_("head2_r5", CubeListBuilder.m_171558_().m_171514_(0, 103).m_171480_().m_171488_(1.0182F, -31.4361F, -15.4463F, 9.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 110 */         PartPose.m_171423_(-17.5265F, 5.346F, 19.1976F, 1.0737F, -0.6949F, -0.073F));
/* 111 */     PartDefinition head2_r6 = head2.m_171599_("head2_r6", CubeListBuilder.m_171558_().m_171514_(0, 103).m_171488_(-10.0182F, -31.4361F, -15.4463F, 9.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 112 */         PartPose.m_171423_(17.5265F, 5.346F, 19.1976F, 1.0737F, 0.6949F, 0.073F));
/* 113 */     PartDefinition head4_r1 = head2.m_171599_("head4_r1", CubeListBuilder.m_171558_().m_171514_(0, 112).m_171480_().m_171488_(-4.5F, -1.0F, -6.0F, 9.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 114 */         PartPose.m_171423_(4.744F, -2.2987F, -0.2461F, 0.3165F, -0.6384F, -0.399F));
/* 115 */     PartDefinition head3_r3 = head2.m_171599_("head3_r3", CubeListBuilder.m_171558_().m_171514_(0, 112).m_171488_(-4.5F, -1.0F, -6.0F, 9.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), 
/* 116 */         PartPose.m_171423_(-4.744F, -2.2987F, -0.2461F, 0.3165F, 0.6384F, 0.399F));
/* 117 */     PartDefinition head2_r7 = head2.m_171599_("head2_r7", CubeListBuilder.m_171558_().m_171514_(0, 103).m_171488_(-9.4267F, -29.2997F, -14.9331F, 9.0F, 4.0F, 12.0F, new CubeDeformation(0.01F)), 
/* 118 */         PartPose.m_171423_(4.3756F, 26.4719F, 6.2967F, 0.1138F, 0.6949F, 0.073F));
/* 119 */     PartDefinition head2_r8 = head2.m_171599_("head2_r8", CubeListBuilder.m_171558_().m_171514_(0, 103).m_171488_(-5.5F, -30.4784F, -15.0239F, 11.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 120 */         PartPose.m_171423_(0.0F, 4.4699F, 26.8749F, 1.0472F, 0.0F, 0.0F));
/* 121 */     PartDefinition tong = head.m_171599_("tong", 
/* 122 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -10.85F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.8F)).m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -10.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(1.25F)), 
/* 123 */         PartPose.m_171419_(0.0F, -5.0F, -3.65F));
/* 124 */     PartDefinition torso = body.m_171599_("torso", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -9.0F, -3.0F, 0.9599F, 0.0F, 0.0F));
/* 125 */     PartDefinition torso_r1 = torso.m_171599_("torso_r1", CubeListBuilder.m_171558_().m_171514_(61, 88).m_171488_(-10.7F, -8.5013F, -8.75F, 17.0F, 16.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 126 */         PartPose.m_171423_(2.2F, 10.6013F, -0.35F, 0.2182F, 0.0F, 0.0F));
/* 127 */     PartDefinition torso_r2 = torso.m_171599_("torso_r2", CubeListBuilder.m_171558_().m_171514_(10, 37).m_171488_(-9.5F, -8.5F, -3.0F, 19.0F, 15.0F, 6.0F, new CubeDeformation(0.3F)), 
/* 128 */         PartPose.m_171423_(0.0F, 7.8801F, 8.7872F, 0.2182F, 0.0F, 0.0F));
/* 129 */     PartDefinition torso_r3 = torso.m_171599_("torso_r3", 
/* 130 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-10.6083F, -12.6013F, -0.75F, 22.0F, 18.0F, 14.0F, new CubeDeformation(0.0F)).m_171514_(0, 2).m_171480_().m_171488_(-17.6083F, -12.6013F, -0.75F, 23.0F, 18.0F, 14.0F, new CubeDeformation(0.0F))
/* 131 */         .m_171555_(false).m_171514_(11, 6).m_171480_().m_171488_(-13.6083F, 7.3987F, -0.75F, 21.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 102).m_171480_()
/* 132 */         .m_171488_(-14.6083F, -12.6013F, -2.75F, 23.0F, 22.0F, 4.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(4, 4).m_171480_().m_171488_(-15.6083F, -12.6013F, 1.25F, 25.0F, 22.0F, 14.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 133 */         PartPose.m_171423_(3.1082F, 12.6013F, -4.35F, 0.2182F, 0.0F, 0.0F));
/* 134 */     PartDefinition right_arm = body.m_171599_("right_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-11.0F, -13.0F, 0.0F));
/* 135 */     PartDefinition right_arm_r1 = right_arm.m_171599_("right_arm_r1", CubeListBuilder.m_171558_().m_171514_(1, 37).m_171480_().m_171488_(-13.5405F, -2.9663F, -1.3292F, 6.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 136 */         PartPose.m_171423_(10.0F, 3.9186F, -2.453F, -0.0272F, -0.147F, 0.3655F));
/* 137 */     PartDefinition right_arm2 = right_arm.m_171599_("right_arm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-2.7926F, 6.0716F, -2.2583F));
/* 138 */     PartDefinition right_arm_r2 = right_arm2.m_171599_("right_arm_r2", CubeListBuilder.m_171558_().m_171514_(0, 36).m_171480_().m_171488_(-3.0F, -5.0F, -2.0F, 6.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 139 */         PartPose.m_171423_(0.0974F, 6.7173F, -2.4998F, -0.3491F, 0.0F, 0.0F));
/* 140 */     PartDefinition right_arm_r3 = right_arm2.m_171599_("right_arm_r3", CubeListBuilder.m_171558_().m_171514_(1, 37).m_171480_().m_171488_(-1.5F, -1.3916F, -3.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)).m_171555_(false).m_171514_(1, 37).m_171480_()
/* 141 */         .m_171488_(-1.5F, -1.3916F, -2.5F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-3.4399F, 14.32F, -9.5943F, 0.0873F, 0.3491F, 0.0F));
/* 142 */     PartDefinition right_arm_r4 = right_arm2.m_171599_("right_arm_r4", CubeListBuilder.m_171558_().m_171514_(1, 37).m_171480_().m_171488_(-1.4977F, -1.1072F, -2.7722F, 3.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(1, 37)
/* 143 */         .m_171480_().m_171488_(-1.5023F, -1.1072F, -3.7278F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(0.3355F, 14.0356F, -10.8463F, 0.0873F, 0.0F, 0.0F));
/* 144 */     PartDefinition right_arm_r5 = right_arm2.m_171599_("right_arm_r5", CubeListBuilder.m_171558_().m_171514_(1, 37).m_171480_().m_171488_(-1.5F, -1.1598F, -2.5F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(1, 37).m_171480_()
/* 145 */         .m_171488_(-1.5F, -1.1598F, -3.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(4.1449F, 14.0882F, -9.7608F, 0.0873F, -0.3491F, 0.0F));
/* 146 */     PartDefinition left_arm = body.m_171599_("left_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(11.0F, -13.0F, 0.0F));
/* 147 */     PartDefinition left_arm_r1 = left_arm.m_171599_("left_arm_r1", CubeListBuilder.m_171558_().m_171514_(1, 37).m_171488_(7.5405F, -2.9663F, -1.3292F, 6.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 148 */         PartPose.m_171423_(-10.0F, 3.9186F, -2.453F, -0.0272F, 0.147F, -0.3655F));
/* 149 */     PartDefinition left_arm2 = left_arm.m_171599_("left_arm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(2.7926F, 6.0716F, -2.2583F));
/* 150 */     PartDefinition left_arm_r2 = left_arm2.m_171599_("left_arm_r2", CubeListBuilder.m_171558_().m_171514_(0, 36).m_171488_(-3.0F, -5.0F, -2.0F, 6.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 151 */         PartPose.m_171423_(-0.0974F, 6.7173F, -2.4998F, -0.3491F, 0.0F, 0.0F));
/* 152 */     PartDefinition left_arm_r3 = left_arm2.m_171599_("left_arm_r3", 
/* 153 */         CubeListBuilder.m_171558_().m_171514_(1, 37).m_171488_(-1.5F, -1.3916F, -3.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)).m_171514_(1, 37).m_171488_(-1.5F, -1.3916F, -2.5F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 154 */         PartPose.m_171423_(3.4399F, 14.32F, -9.5943F, 0.0873F, -0.3491F, 0.0F));
/* 155 */     PartDefinition left_arm_r4 = left_arm2.m_171599_("left_arm_r4", 
/* 156 */         CubeListBuilder.m_171558_().m_171514_(1, 37).m_171488_(-1.5023F, -1.1072F, -2.7722F, 3.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(1, 37).m_171488_(-1.4977F, -1.1072F, -3.7278F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)), 
/* 157 */         PartPose.m_171423_(-0.3355F, 14.0356F, -10.8463F, 0.0873F, 0.0F, 0.0F));
/* 158 */     PartDefinition left_arm_r5 = left_arm2.m_171599_("left_arm_r5", 
/* 159 */         CubeListBuilder.m_171558_().m_171514_(1, 37).m_171488_(-1.5F, -1.1598F, -2.5F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(1, 37).m_171488_(-1.5F, -1.1598F, -3.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)), 
/* 160 */         PartPose.m_171423_(-4.1449F, 14.0882F, -9.7608F, 0.0873F, 0.3491F, 0.0F));
/* 161 */     PartDefinition right_leg = body.m_171599_("right_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-10.6F, 5.0F, 17.0F));
/* 162 */     PartDefinition right_leg_r1 = right_leg.m_171599_("right_leg_r1", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171480_().m_171488_(-13.2481F, -20.9543F, 1.3822F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 163 */         PartPose.m_171423_(8.8311F, 3.3132F, -5.1193F, 0.9599F, 0.5236F, 0.0F));
/* 164 */     PartDefinition right_leg2 = right_leg.m_171599_("right_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-5.2091F, -10.8573F, -10.3042F));
/* 165 */     PartDefinition right_leg_r2 = right_leg2.m_171599_("right_leg_r2", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171480_().m_171488_(-15.9114F, -15.7316F, -0.9166F, 5.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 166 */         PartPose.m_171423_(13.1643F, 14.4989F, -3.7601F, 0.48F, 0.5236F, 0.0F));
/* 167 */     PartDefinition right_leg_r3 = right_leg2.m_171599_("right_leg_r3", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171480_().m_171488_(-1.5F, -1.0F, -2.5F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(22, 0).m_171480_()
/* 168 */         .m_171488_(-1.5F, -1.0F, -3.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(-4.0958F, 12.8573F, 1.5341F, 0.0873F, 1.0472F, 0.0F));
/* 169 */     PartDefinition right_leg_r4 = right_leg2.m_171599_("right_leg_r4", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171480_().m_171488_(-1.5F, -1.0957F, -2.75F, 3.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(22, 0).m_171480_()
/* 170 */         .m_171488_(-1.5F, -1.0957F, -3.75F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(-1.6288F, 12.9531F, -1.5739F, 0.0873F, 0.5236F, 0.0F));
/* 171 */     PartDefinition right_leg_r5 = right_leg2.m_171599_("right_leg_r5", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171480_().m_171488_(-1.5F, -1.2636F, -2.5F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(22, 0).m_171480_()
/* 172 */         .m_171488_(-1.5F, -1.2636F, -3.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(2.2256F, 13.1209F, -2.6334F, 0.0873F, 0.0F, 0.0F));
/* 173 */     PartDefinition left_leg = body.m_171599_("left_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(10.6F, 5.0F, 17.0F));
/* 174 */     PartDefinition left_leg_r1 = left_leg.m_171599_("left_leg_r1", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(6.2481F, -20.9543F, 1.3822F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F)), 
/* 175 */         PartPose.m_171423_(-8.8311F, 3.3132F, -5.1193F, 0.9599F, -0.5236F, 0.0F));
/* 176 */     PartDefinition left_leg2 = left_leg.m_171599_("left_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(5.2091F, -10.8573F, -10.3042F));
/* 177 */     PartDefinition left_leg_r2 = left_leg2.m_171599_("left_leg_r2", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(10.9114F, -15.7316F, -0.9166F, 5.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 178 */         PartPose.m_171423_(-13.1643F, 14.4989F, -3.7601F, 0.48F, -0.5236F, 0.0F));
/* 179 */     PartDefinition left_leg_r3 = left_leg2.m_171599_("left_leg_r3", 
/* 180 */         CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-1.5F, -1.0F, -2.5F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(22, 0).m_171488_(-1.5F, -1.0F, -3.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)), 
/* 181 */         PartPose.m_171423_(4.0958F, 12.8573F, 1.5341F, 0.0873F, -1.0472F, 0.0F));
/* 182 */     PartDefinition left_leg_r4 = left_leg2.m_171599_("left_leg_r4", 
/* 183 */         CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-1.5F, -1.0957F, -2.75F, 3.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(22, 0).m_171488_(-1.5F, -1.0957F, -3.75F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)), 
/* 184 */         PartPose.m_171423_(1.6288F, 12.9531F, -1.5739F, 0.0873F, -0.5236F, 0.0F));
/* 185 */     PartDefinition left_leg_r5 = left_leg2.m_171599_("left_leg_r5", 
/* 186 */         CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-1.5F, -1.2636F, -2.5F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(22, 0).m_171488_(-1.5F, -1.2636F, -3.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F)), 
/* 187 */         PartPose.m_171423_(-2.2256F, 13.1209F, -2.6334F, 0.0873F, 0.0F, 0.0F));
/* 188 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 193 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelMahoraga_frog6.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */