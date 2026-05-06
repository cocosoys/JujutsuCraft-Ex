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
/*     */ public class Modelcursedspirit3_14<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_14"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart Body;
/*     */   public final ModelPart RightFeather;
/*     */   public final ModelPart LeftFeather;
/*     */   public final ModelPart RightArm1;
/*     */   public final ModelPart RightArm2;
/*     */   public final ModelPart RightArm3;
/*     */   public final ModelPart LeftArm1;
/*     */   public final ModelPart LeftArm2;
/*     */   public final ModelPart LeftArm3;
/*     */   
/*     */   public Modelcursedspirit3_14(ModelPart root) {
/*  38 */     this.Head = root.m_171324_("Head");
/*  39 */     this.Body = root.m_171324_("Body");
/*  40 */     this.RightFeather = root.m_171324_("RightFeather");
/*  41 */     this.LeftFeather = root.m_171324_("LeftFeather");
/*  42 */     this.RightArm1 = root.m_171324_("RightArm1");
/*  43 */     this.RightArm2 = root.m_171324_("RightArm2");
/*  44 */     this.RightArm3 = root.m_171324_("RightArm3");
/*  45 */     this.LeftArm1 = root.m_171324_("LeftArm1");
/*  46 */     this.LeftArm2 = root.m_171324_("LeftArm2");
/*  47 */     this.LeftArm3 = root.m_171324_("LeftArm3");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  51 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  52 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  53 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(-3.0F, -3.5F, -7.0F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(1, 1)
/*  54 */         .m_171488_(-4.0F, -2.5F, -8.0F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(8, 0).m_171488_(-3.0F, -2.5F, -9.0F, 6.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 7.0F, -3.0F));
/*  55 */     PartDefinition bone = Head.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.0F, -2.0F, -26.0F));
/*  56 */     PartDefinition Head_r10 = bone.m_171599_("Head_r10", CubeListBuilder.m_171558_().m_171514_(0, 57).m_171488_(-1.8F, 14.0815F, -2.3536F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 57).m_171480_()
/*  57 */         .m_171488_(-6.2F, 14.0815F, -2.3536F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(6.0F, -8.0F, 8.0F, 0.7854F, 0.0F, 0.0F));
/*  58 */     PartDefinition Head_r11_r1 = Head_r10.m_171599_("Head_r11_r1", CubeListBuilder.m_171558_().m_171514_(0, 57).m_171488_(0.6F, -0.2138F, -1.0042F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 57).m_171480_()
/*  59 */         .m_171488_(-2.6F, -0.2138F, -1.0042F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(-3.0F, 16.3133F, -3.5854F, 0.3491F, 0.0F, 0.0F));
/*  60 */     PartDefinition Head_r11 = bone.m_171599_("Head_r11", CubeListBuilder.m_171558_().m_171514_(0, 57).m_171488_(3.2114F, 12.554F, -2.0433F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  61 */         PartPose.m_171423_(4.7929F, -4.4645F, 6.5858F, 0.7854F, 0.0F, 0.3927F));
/*  62 */     PartDefinition Head_r12_r1 = Head_r11.m_171599_("Head_r12_r1", CubeListBuilder.m_171558_().m_171514_(0, 57).m_171488_(1.5769F, -0.1722F, -3.911F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  63 */         PartPose.m_171423_(2.3752F, 14.7314F, -0.0036F, 0.2182F, 0.0F, 0.0F));
/*  64 */     PartDefinition Head_r12 = bone.m_171599_("Head_r12", CubeListBuilder.m_171558_().m_171514_(0, 57).m_171480_().m_171488_(-4.2114F, 12.554F, -2.0433F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  65 */         PartPose.m_171423_(1.2071F, -4.4645F, 6.5858F, 0.7854F, 0.0F, -0.3927F));
/*  66 */     PartDefinition Head_r13_r1 = Head_r12.m_171599_("Head_r13_r1", CubeListBuilder.m_171558_().m_171514_(0, 57).m_171480_().m_171488_(-2.5769F, -0.1722F, -3.911F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  67 */         PartPose.m_171423_(-2.3752F, 14.7314F, -0.0036F, 0.2182F, 0.0F, 0.0F));
/*  68 */     PartDefinition eyes = Head.m_171599_("eyes", 
/*  69 */         CubeListBuilder.m_171558_().m_171514_(56, 0).m_171480_().m_171488_(3.4F, -19.0F, 13.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(56, 0).m_171488_(3.4F, -19.5F, 14.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.01F))
/*  70 */         .m_171514_(56, 0).m_171480_().m_171488_(-4.4F, -19.5F, 14.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.01F)).m_171555_(false).m_171514_(56, 0).m_171488_(-4.4F, -19.0F, 13.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  71 */         PartPose.m_171419_(0.0F, 17.0F, -20.0F));
/*  72 */     PartDefinition eyes_r2_r1 = eyes.m_171599_("eyes_r2_r1", 
/*  73 */         CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(-5.0F, -31.0F, -19.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.02F)).m_171514_(56, 0).m_171480_().m_171488_(2.8F, -31.0F, -19.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.02F)).m_171555_(false), 
/*  74 */         PartPose.m_171423_(0.6F, 0.4999F, -14.0001F, -1.5708F, 0.0F, 0.0F));
/*  75 */     PartDefinition Body = partdefinition.m_171599_("Body", 
/*  76 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -3.5145F, 1.0908F, 10.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-3.5F, -2.0F, -0.9053F, 7.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  77 */         .m_171488_(-2.5F, -3.0F, -0.9053F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.0F, -3.0F, 8.0947F, 8.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  78 */         .m_171488_(-6.0F, -4.0F, 11.0947F, 12.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.0F, -3.0F, 20.0947F, 8.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  79 */         .m_171488_(-2.0F, -1.5F, 23.0947F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-5.0F, -2.0F, 8.0947F, 10.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  80 */         PartPose.m_171419_(0.0F, 7.0F, -4.0F));
/*  81 */     PartDefinition RightFeather = partdefinition.m_171599_("RightFeather", CubeListBuilder.m_171558_(), PartPose.m_171419_(-1.3848F, 4.5093F, 0.3595F));
/*  82 */     PartDefinition cube_r1 = RightFeather.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(-4, 46).m_171488_(-19.5F, 1.0F, -2.0F, 19.0F, 0.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  83 */         PartPose.m_171423_(0.5F, -1.0F, -1.0F, 0.4532F, 0.4309F, 0.2787F));
/*  84 */     PartDefinition cube_r2 = RightFeather.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(-2, 42).m_171488_(-6.5F, 0.0F, -2.0F, 13.0F, 0.0F, 4.0F, new CubeDeformation(0.1F)), 
/*  85 */         PartPose.m_171423_(-6.5F, -1.0F, -1.0F, 0.1745F, 0.0F, 0.0F));
/*  86 */     PartDefinition LeftFeather = partdefinition.m_171599_("LeftFeather", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.3848F, 4.5093F, 0.3595F));
/*  87 */     PartDefinition cube_r3 = LeftFeather.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(-4, 46).m_171480_().m_171488_(0.5F, 1.0F, -2.0F, 19.0F, 0.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(-0.5F, -1.0F, -1.0F, 0.4532F, -0.4309F, -0.2787F));
/*  89 */     PartDefinition cube_r4 = LeftFeather.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(-2, 42).m_171480_().m_171488_(-6.5F, 0.0F, -2.0F, 13.0F, 0.0F, 4.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  90 */         PartPose.m_171423_(6.5F, -1.0F, -1.0F, 0.1745F, 0.0F, 0.0F));
/*  91 */     PartDefinition RightArm1 = partdefinition.m_171599_("RightArm1", CubeListBuilder.m_171558_(), PartPose.m_171423_(2.9172F, 10.3978F, -2.6618F, 0.0F, 0.0F, 0.0873F));
/*  92 */     PartDefinition Body_r19_r1 = RightArm1.m_171599_("Body_r19_r1", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171488_(1.541F, 7.2109F, 9.4823F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  93 */         PartPose.m_171423_(2.4357F, -10.5107F, -7.6864F, -0.2618F, 0.0F, 0.3927F));
/*  94 */     PartDefinition Body_r18_r1 = RightArm1.m_171599_("Body_r18_r1", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171488_(1.7452F, 2.5829F, 10.0089F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.1F)), 
/*  95 */         PartPose.m_171423_(4.1764F, -3.9733F, -9.3463F, -0.2618F, 0.0F, 0.0436F));
/*  96 */     PartDefinition Body_r17_r1 = RightArm1.m_171599_("Body_r17_r1", CubeListBuilder.m_171558_().m_171514_(42, 53).m_171488_(10.0985F, 4.0781F, 9.3002F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.25F)), 
/*  97 */         PartPose.m_171423_(4.1764F, -3.9733F, -9.3463F, -0.2756F, 0.0056F, 0.7525F));
/*  98 */     PartDefinition RightArm2 = partdefinition.m_171599_("RightArm2", CubeListBuilder.m_171558_(), PartPose.m_171423_(2.9172F, 10.3978F, -0.6618F, 0.1201F, -0.4205F, -0.2875F));
/*  99 */     PartDefinition Body_r20_r1 = RightArm2.m_171599_("Body_r20_r1", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171488_(0.9183F, 8.1891F, 8.9684F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 100 */         PartPose.m_171423_(3.3216F, -11.0225F, -6.9368F, -0.2618F, 0.0F, 0.3927F));
/* 101 */     PartDefinition Body_r19_r2 = RightArm2.m_171599_("Body_r19_r2", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171488_(0.8824F, 3.3081F, 9.4273F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.1F)), 
/* 102 */         PartPose.m_171423_(5.0623F, -4.4851F, -8.5967F, -0.2618F, 0.0F, 0.0436F));
/* 103 */     PartDefinition Body_r18_r2 = RightArm2.m_171599_("Body_r18_r2", CubeListBuilder.m_171558_().m_171514_(42, 53).m_171488_(11.4123F, 2.3313F, 8.8438F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.25F)), 
/* 104 */         PartPose.m_171423_(5.0623F, -4.4851F, -8.5967F, -0.2618F, 0.0873F, 1.0472F));
/* 105 */     PartDefinition RightArm3 = partdefinition.m_171599_("RightArm3", CubeListBuilder.m_171558_(), PartPose.m_171423_(2.9172F, 10.3978F, 3.3382F, 0.1946F, -0.3931F, -0.4752F));
/* 106 */     PartDefinition Body_r21_r1 = RightArm3.m_171599_("Body_r21_r1", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171488_(-1.1457F, 8.846F, 9.1445F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 107 */         PartPose.m_171423_(5.4888F, -10.8609F, -6.9368F, -0.2618F, 0.0F, 0.3927F));
/* 108 */     PartDefinition Body_r20_r2 = RightArm3.m_171599_("Body_r20_r2", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171488_(-1.2897F, 3.2435F, 9.41F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.1F)), 
/* 109 */         PartPose.m_171423_(7.2295F, -4.3235F, -8.5967F, -0.2618F, 0.0F, 0.0436F));
/* 110 */     PartDefinition Body_r19_r3 = RightArm3.m_171599_("Body_r19_r3", CubeListBuilder.m_171558_().m_171514_(42, 53).m_171488_(10.1934F, 4.0937F, 9.2056F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.25F)), 
/* 111 */         PartPose.m_171423_(7.2295F, -4.3235F, -8.5967F, -0.2618F, 0.0873F, 1.0472F));
/* 112 */     PartDefinition LeftArm1 = partdefinition.m_171599_("LeftArm1", CubeListBuilder.m_171558_(), PartPose.m_171423_(-2.9172F, 10.3978F, -2.6618F, 0.0F, 0.0F, -0.0873F));
/* 113 */     PartDefinition Body_r20_r3 = LeftArm1.m_171599_("Body_r20_r3", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171480_().m_171488_(-9.541F, 7.2109F, 9.4823F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 114 */         PartPose.m_171423_(-2.4357F, -10.5107F, -7.6864F, -0.2618F, 0.0F, -0.3927F));
/* 115 */     PartDefinition Body_r19_r4 = LeftArm1.m_171599_("Body_r19_r4", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171480_().m_171488_(-3.7452F, 2.5829F, 10.0089F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 116 */         PartPose.m_171423_(-4.1764F, -3.9733F, -9.3463F, -0.2618F, 0.0F, -0.0436F));
/* 117 */     PartDefinition Body_r18_r3 = LeftArm1.m_171599_("Body_r18_r3", CubeListBuilder.m_171558_().m_171514_(42, 53).m_171480_().m_171488_(-11.0985F, 4.0781F, 9.3002F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(-4.1764F, -3.9733F, -9.3463F, -0.2756F, -0.0056F, -0.7525F));
/* 119 */     PartDefinition LeftArm2 = partdefinition.m_171599_("LeftArm2", CubeListBuilder.m_171558_(), PartPose.m_171423_(-2.9172F, 10.3978F, -0.6618F, 0.1201F, 0.4205F, 0.2875F));
/* 120 */     PartDefinition Body_r21_r2 = LeftArm2.m_171599_("Body_r21_r2", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171480_().m_171488_(-8.9183F, 8.1891F, 8.9684F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(-3.3216F, -11.0225F, -6.9368F, -0.2618F, 0.0F, -0.3927F));
/* 122 */     PartDefinition Body_r20_r4 = LeftArm2.m_171599_("Body_r20_r4", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171480_().m_171488_(-2.8824F, 3.3081F, 9.4273F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 123 */         PartPose.m_171423_(-5.0623F, -4.4851F, -8.5967F, -0.2618F, 0.0F, -0.0436F));
/* 124 */     PartDefinition Body_r19_r5 = LeftArm2.m_171599_("Body_r19_r5", CubeListBuilder.m_171558_().m_171514_(42, 53).m_171480_().m_171488_(-12.4123F, 2.3313F, 8.8438F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 125 */         PartPose.m_171423_(-5.0623F, -4.4851F, -8.5967F, -0.2618F, -0.0873F, -1.0472F));
/* 126 */     PartDefinition LeftArm3 = partdefinition.m_171599_("LeftArm3", CubeListBuilder.m_171558_(), PartPose.m_171423_(-2.9172F, 10.3978F, 3.3382F, 0.1946F, 0.3931F, 0.4752F));
/* 127 */     PartDefinition Body_r22_r1 = LeftArm3.m_171599_("Body_r22_r1", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171480_().m_171488_(-6.8543F, 8.846F, 9.1445F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 128 */         PartPose.m_171423_(-5.4888F, -10.8609F, -6.9368F, -0.2618F, 0.0F, -0.3927F));
/* 129 */     PartDefinition Body_r21_r3 = LeftArm3.m_171599_("Body_r21_r3", CubeListBuilder.m_171558_().m_171514_(43, 53).m_171480_().m_171488_(-0.7103F, 3.2435F, 9.41F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 130 */         PartPose.m_171423_(-7.2295F, -4.3235F, -8.5967F, -0.2618F, 0.0F, -0.0436F));
/* 131 */     PartDefinition Body_r20_r5 = LeftArm3.m_171599_("Body_r20_r5", CubeListBuilder.m_171558_().m_171514_(42, 53).m_171480_().m_171488_(-11.1934F, 4.0937F, 9.2056F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 132 */         PartPose.m_171423_(-7.2295F, -4.3235F, -8.5967F, -0.2618F, -0.0873F, -1.0472F));
/* 133 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 138 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 139 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 140 */     this.RightFeather.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 141 */     this.LeftFeather.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 142 */     this.RightArm1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 143 */     this.RightArm2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 144 */     this.RightArm3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 145 */     this.LeftArm1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 146 */     this.LeftArm2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 147 */     this.LeftArm3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 151 */     this.Head.f_104204_ = netHeadYaw / 57.295776F;
/* 152 */     this.Head.f_104203_ = headPitch / 57.295776F;
/* 153 */     this.RightFeather.f_104205_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 154 */     this.LeftFeather.f_104205_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_14.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */