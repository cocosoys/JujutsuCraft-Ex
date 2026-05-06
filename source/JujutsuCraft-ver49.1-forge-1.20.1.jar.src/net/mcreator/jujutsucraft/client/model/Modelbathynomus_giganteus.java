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
/*     */ public class Modelbathynomus_giganteus<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelbathynomus_giganteus"), "main");
/*     */   public final ModelPart Body6;
/*     */   public final ModelPart Body7;
/*     */   public final ModelPart Body5;
/*     */   public final ModelPart Body4;
/*     */   public final ModelPart Body3;
/*     */   public final ModelPart Body2;
/*     */   public final ModelPart Head;
/*     */   public final ModelPart left_leg1;
/*     */   public final ModelPart left_leg2;
/*     */   public final ModelPart left_leg3;
/*     */   public final ModelPart left_leg4;
/*     */   public final ModelPart left_leg5;
/*     */   public final ModelPart left_leg6;
/*     */   public final ModelPart left_leg7;
/*     */   public final ModelPart right_leg1;
/*     */   public final ModelPart right_leg2;
/*     */   public final ModelPart right_leg3;
/*     */   public final ModelPart right_leg4;
/*     */   public final ModelPart right_leg5;
/*     */   public final ModelPart right_leg6;
/*     */   public final ModelPart right_leg7;
/*     */   
/*     */   public Modelbathynomus_giganteus(ModelPart root) {
/*  49 */     this.Body6 = root.m_171324_("Body6");
/*  50 */     this.Body7 = root.m_171324_("Body7");
/*  51 */     this.Body5 = root.m_171324_("Body5");
/*  52 */     this.Body4 = root.m_171324_("Body4");
/*  53 */     this.Body3 = root.m_171324_("Body3");
/*  54 */     this.Body2 = root.m_171324_("Body2");
/*  55 */     this.Head = root.m_171324_("Head");
/*  56 */     this.left_leg1 = root.m_171324_("left_leg1");
/*  57 */     this.left_leg2 = root.m_171324_("left_leg2");
/*  58 */     this.left_leg3 = root.m_171324_("left_leg3");
/*  59 */     this.left_leg4 = root.m_171324_("left_leg4");
/*  60 */     this.left_leg5 = root.m_171324_("left_leg5");
/*  61 */     this.left_leg6 = root.m_171324_("left_leg6");
/*  62 */     this.left_leg7 = root.m_171324_("left_leg7");
/*  63 */     this.right_leg1 = root.m_171324_("right_leg1");
/*  64 */     this.right_leg2 = root.m_171324_("right_leg2");
/*  65 */     this.right_leg3 = root.m_171324_("right_leg3");
/*  66 */     this.right_leg4 = root.m_171324_("right_leg4");
/*  67 */     this.right_leg5 = root.m_171324_("right_leg5");
/*  68 */     this.right_leg6 = root.m_171324_("right_leg6");
/*  69 */     this.right_leg7 = root.m_171324_("right_leg7");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  73 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  74 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  75 */     PartDefinition Body6 = partdefinition.m_171599_("Body6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -12.4264F, -26.0561F, 26.0F, 20.0F, 27.0F, new CubeDeformation(-1.35F)).m_171514_(0, 95).m_171480_()
/*  76 */         .m_171488_(-20.0F, 4.8706F, -22.9339F, 40.0F, 12.0F, 21.0F, new CubeDeformation(-1.4F)).m_171555_(false), PartPose.m_171423_(0.0F, 3.3794F, 89.9568F, -0.3927F, 0.0F, 0.0F));
/*  77 */     PartDefinition Body6_r1 = Body6.m_171599_("Body6_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-5.0F, -13.0F, -10.0F, 18.0F, 16.0F, 25.0F, new CubeDeformation(-1.35F)).m_171555_(false), 
/*  78 */         PartPose.m_171423_(-23.3891F, 14.1906F, -14.0561F, 0.0F, 0.0F, -0.1745F));
/*  79 */     PartDefinition Body5_r1 = Body6.m_171599_("Body5_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.5F, -1.0F, -15.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-1.35F)).m_171555_(false), 
/*  80 */         PartPose.m_171423_(-19.5F, -2.4264F, -10.0561F, 0.0F, 0.0F, -0.7854F));
/*  81 */     PartDefinition Body9_r1 = Body6.m_171599_("Body9_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -2.0F, -10.0F, 20.0F, 16.0F, 20.0F, new CubeDeformation(-1.35F)).m_171555_(false), 
/*  82 */         PartPose.m_171423_(0.0F, 0.4131F, 5.1378F, -1.5708F, 0.5946F, -1.5708F));
/*  83 */     PartDefinition Body8_r1 = Body6.m_171599_("Body8_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-14.0F, -8.0F, -10.0F, 18.0F, 16.0F, 20.0F, new CubeDeformation(-1.35F)).m_171555_(false), 
/*  84 */         PartPose.m_171423_(0.0F, 9.5719F, -1.2743F, -1.5708F, 1.4237F, -1.5708F));
/*  85 */     PartDefinition Body7_r1 = Body6.m_171599_("Body7_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-13.8194F, -5.4198F, -14.5F, 18.0F, 16.0F, 26.0F, new CubeDeformation(-1.35F)).m_171555_(false), 
/*  86 */         PartPose.m_171423_(-10.02F, 6.1941F, -3.5561F, -0.2661F, 0.9801F, -0.3171F));
/*  87 */     PartDefinition Body6_r2 = Body6.m_171599_("Body6_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-6.5722F, -8.8493F, -9.5F, 22.0F, 19.0F, 21.0F, new CubeDeformation(-1.35F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(-10.02F, 5.1941F, -2.5561F, -0.8375F, 0.639F, -1.0778F));
/*  89 */     PartDefinition Body6_r3 = Body6.m_171599_("Body6_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.1806F, -5.4198F, -14.5F, 18.0F, 16.0F, 26.0F, new CubeDeformation(-1.35F)), 
/*  90 */         PartPose.m_171423_(10.02F, 6.1941F, -3.5561F, -0.2661F, -0.9801F, 0.3171F));
/*  91 */     PartDefinition Body5_r2 = Body6.m_171599_("Body5_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-15.4278F, -8.8493F, -9.5F, 22.0F, 19.0F, 21.0F, new CubeDeformation(-1.35F)), 
/*  92 */         PartPose.m_171423_(10.02F, 5.1941F, -2.5561F, -0.8375F, -0.639F, 1.0778F));
/*  93 */     PartDefinition Body5_r3 = Body6.m_171599_("Body5_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -13.0F, -10.0F, 18.0F, 16.0F, 25.0F, new CubeDeformation(-1.35F)), 
/*  94 */         PartPose.m_171423_(23.3891F, 14.1906F, -14.0561F, 0.0F, 0.0F, 0.1745F));
/*  95 */     PartDefinition Body4_r1 = Body6.m_171599_("Body4_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-12.5F, -1.0F, -15.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-1.35F)), 
/*  96 */         PartPose.m_171423_(19.5F, -2.4264F, -10.0561F, 0.0F, 0.0F, 0.7854F));
/*  97 */     PartDefinition Body7 = partdefinition.m_171599_("Body7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -12.4264F, -26.0561F, 26.0F, 20.0F, 27.0F, new CubeDeformation(-0.75F)).m_171514_(0, 95).m_171480_()
/*  98 */         .m_171488_(-20.0F, 4.8706F, -22.9339F, 40.0F, 12.0F, 21.0F, new CubeDeformation(-0.8F)).m_171555_(false), PartPose.m_171423_(0.0F, -6.6206F, 72.9568F, -0.0873F, 0.0F, 0.0F));
/*  99 */     PartDefinition Body7_r2 = Body7.m_171599_("Body7_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-9.0F, -13.0F, -10.0F, 22.0F, 16.0F, 23.0F, new CubeDeformation(-0.75F)).m_171555_(false), 
/* 100 */         PartPose.m_171423_(-23.3891F, 14.1906F, -14.0561F, 0.0F, 0.0F, -0.1745F));
/* 101 */     PartDefinition Body6_r4 = Body7.m_171599_("Body6_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.5F, -1.0F, -15.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-0.75F)).m_171555_(false), 
/* 102 */         PartPose.m_171423_(-19.5F, -2.4264F, -10.0561F, 0.0F, 0.0F, -0.7854F));
/* 103 */     PartDefinition Body6_r5 = Body7.m_171599_("Body6_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -13.0F, -10.0F, 22.0F, 16.0F, 23.0F, new CubeDeformation(-0.75F)), 
/* 104 */         PartPose.m_171423_(23.3891F, 14.1906F, -14.0561F, 0.0F, 0.0F, 0.1745F));
/* 105 */     PartDefinition Body5_r4 = Body7.m_171599_("Body5_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-12.5F, -1.0F, -15.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-0.75F)), 
/* 106 */         PartPose.m_171423_(19.5F, -2.4264F, -10.0561F, 0.0F, 0.0F, 0.7854F));
/* 107 */     PartDefinition Body5 = partdefinition.m_171599_("Body5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -12.4264F, -0.9439F, 26.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)).m_171514_(0, 95).m_171480_()
/* 108 */         .m_171488_(-20.0F, 4.8706F, 1.9339F, 40.0F, 12.0F, 21.0F, new CubeDeformation(-0.05F)).m_171555_(false), PartPose.m_171419_(0.0F, -8.6206F, 31.0432F));
/* 109 */     PartDefinition Body8_r2 = Body5.m_171599_("Body8_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-10.0F, -13.0F, -13.0F, 23.0F, 16.0F, 23.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 110 */         PartPose.m_171423_(-23.3891F, 14.1906F, 14.0561F, 0.0F, 0.0F, -0.1745F));
/* 111 */     PartDefinition Body7_r3 = Body5.m_171599_("Body7_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.5F, -1.0F, -10.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 112 */         PartPose.m_171423_(-19.5F, -2.4264F, 10.0561F, 0.0F, 0.0F, -0.7854F));
/* 113 */     PartDefinition Body7_r4 = Body5.m_171599_("Body7_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -13.0F, -13.0F, 23.0F, 16.0F, 23.0F, new CubeDeformation(0.0F)), 
/* 114 */         PartPose.m_171423_(23.3891F, 14.1906F, 14.0561F, 0.0F, 0.0F, 0.1745F));
/* 115 */     PartDefinition Body6_r6 = Body5.m_171599_("Body6_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-12.5F, -1.0F, -10.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(0.0F)), 
/* 116 */         PartPose.m_171423_(19.5F, -2.4264F, 10.0561F, 0.0F, 0.0F, 0.7854F));
/* 117 */     PartDefinition Body4 = partdefinition.m_171599_("Body4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -12.4264F, -0.9439F, 26.0F, 20.0F, 27.0F, new CubeDeformation(-0.35F)).m_171514_(0, 95).m_171480_()
/* 118 */         .m_171488_(-20.0F, 4.8706F, 1.9339F, 40.0F, 12.0F, 21.0F, new CubeDeformation(-0.4F)).m_171555_(false), PartPose.m_171423_(0.0F, -7.6206F, 14.0432F, 0.0436F, 0.0F, 0.0F));
/* 119 */     PartDefinition Body7_r5 = Body4.m_171599_("Body7_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-9.0F, -13.0F, -13.0F, 22.0F, 16.0F, 23.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 120 */         PartPose.m_171423_(-23.3891F, 14.1906F, 14.0561F, 0.0F, 0.0F, -0.1745F));
/* 121 */     PartDefinition Body6_r7 = Body4.m_171599_("Body6_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.5F, -1.0F, -10.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/* 122 */         PartPose.m_171423_(-19.5F, -2.4264F, 10.0561F, 0.0F, 0.0F, -0.7854F));
/* 123 */     PartDefinition Body6_r8 = Body4.m_171599_("Body6_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -13.0F, -13.0F, 22.0F, 16.0F, 23.0F, new CubeDeformation(-0.35F)), 
/* 124 */         PartPose.m_171423_(23.3891F, 14.1906F, 14.0561F, 0.0F, 0.0F, 0.1745F));
/* 125 */     PartDefinition Body5_r5 = Body4.m_171599_("Body5_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-12.5F, -1.0F, -10.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-0.35F)), 
/* 126 */         PartPose.m_171423_(19.5F, -2.4264F, 10.0561F, 0.0F, 0.0F, 0.7854F));
/* 127 */     PartDefinition Body3 = partdefinition.m_171599_("Body3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -12.4264F, -0.9439F, 26.0F, 20.0F, 27.0F, new CubeDeformation(-0.75F)).m_171514_(0, 95).m_171480_()
/* 128 */         .m_171488_(-20.0F, 4.8706F, 1.9339F, 40.0F, 12.0F, 21.0F, new CubeDeformation(-0.8F)).m_171555_(false), PartPose.m_171423_(0.0F, -5.6206F, -3.9568F, 0.0873F, 0.0F, 0.0F));
/* 129 */     PartDefinition Body6_r9 = Body3.m_171599_("Body6_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -13.0F, -13.0F, 20.0F, 16.0F, 23.0F, new CubeDeformation(-0.75F)).m_171555_(false), 
/* 130 */         PartPose.m_171423_(-23.3891F, 14.1906F, 14.0561F, 0.0F, 0.0F, -0.1745F));
/* 131 */     PartDefinition Body5_r6 = Body3.m_171599_("Body5_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.5F, -1.0F, -10.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-0.75F)).m_171555_(false), 
/* 132 */         PartPose.m_171423_(-19.5F, -2.4264F, 10.0561F, 0.0F, 0.0F, -0.7854F));
/* 133 */     PartDefinition Body5_r7 = Body3.m_171599_("Body5_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -13.0F, -13.0F, 20.0F, 16.0F, 23.0F, new CubeDeformation(-0.75F)), 
/* 134 */         PartPose.m_171423_(23.3891F, 14.1906F, 14.0561F, 0.0F, 0.0F, 0.1745F));
/* 135 */     PartDefinition Body4_r2 = Body3.m_171599_("Body4_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-12.5F, -1.0F, -10.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-0.75F)), 
/* 136 */         PartPose.m_171423_(19.5F, -2.4264F, 10.0561F, 0.0F, 0.0F, 0.7854F));
/*     */     
/* 138 */     PartDefinition Body2 = partdefinition.m_171599_("Body2", 
/* 139 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -7.4264F, -7.9439F, 26.0F, 15.0F, 27.0F, new CubeDeformation(-1.95F)).m_171514_(0, 0)
/* 140 */         .m_171488_(-13.0F, -12.4264F, -0.9439F, 26.0F, 20.0F, 27.0F, new CubeDeformation(-1.35F)).m_171514_(0, 95).m_171480_().m_171488_(-20.0F, 4.8706F, 1.9339F, 40.0F, 12.0F, 21.0F, new CubeDeformation(-1.4F)).m_171555_(false), 
/* 141 */         PartPose.m_171423_(0.0F, 4.3794F, -19.9568F, 0.3927F, 0.0F, 0.0F));
/* 142 */     PartDefinition Body5_r8 = Body2.m_171599_("Body5_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-5.0F, -13.0F, -13.0F, 18.0F, 16.0F, 23.0F, new CubeDeformation(-1.35F)).m_171555_(false), 
/* 143 */         PartPose.m_171423_(-23.3891F, 14.1906F, 14.0561F, 0.0F, 0.0F, -0.1745F));
/* 144 */     PartDefinition Body5_r9 = Body2.m_171599_("Body5_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.5F, -1.0F, -10.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-1.35F)).m_171555_(false).m_171514_(0, 5).m_171480_()
/* 145 */         .m_171488_(-9.5F, 4.0F, -17.0F, 22.0F, 14.0F, 25.0F, new CubeDeformation(-1.95F)).m_171555_(false), PartPose.m_171423_(-19.5F, -2.4264F, 10.0561F, 0.0F, 0.0F, -0.7854F));
/* 146 */     PartDefinition Body4_r3 = Body2.m_171599_("Body4_r3", 
/* 147 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-12.5F, -1.0F, -10.0F, 20.0F, 19.0F, 25.0F, new CubeDeformation(-1.35F)).m_171514_(0, 5).m_171488_(-12.5F, 4.0F, -17.0F, 22.0F, 14.0F, 25.0F, new CubeDeformation(-1.95F)), 
/* 148 */         PartPose.m_171423_(19.5F, -2.4264F, 10.0561F, 0.0F, 0.0F, 0.7854F));
/* 149 */     PartDefinition Body4_r4 = Body2.m_171599_("Body4_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-13.0F, -13.0F, -13.0F, 18.0F, 16.0F, 23.0F, new CubeDeformation(-1.35F)), 
/* 150 */         PartPose.m_171423_(23.3891F, 14.1906F, 14.0561F, 0.0F, 0.0F, 0.1745F));
/* 151 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_().m_171514_(13, 13).m_171480_().m_171488_(-10.0F, -3.2907F, -6.5171F, 20.0F, 14.0F, 13.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 152 */         PartPose.m_171419_(0.0F, 3.2907F, -21.4062F));
/* 153 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(34, 116).m_171488_(-4.0F, -2.0F, -3.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(-0.5F)), 
/* 154 */         PartPose.m_171423_(5.3912F, 17.7354F, -10.3083F, 0.457F, 0.5228F, -0.1264F));
/* 155 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(34, 116).m_171480_().m_171488_(0.0F, -2.0F, -3.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(-0.5F)).m_171555_(false), 
/* 156 */         PartPose.m_171423_(-5.3912F, 17.7354F, -10.3083F, 0.457F, -0.5228F, 0.1264F));
/* 157 */     PartDefinition Head_r3 = Head.m_171599_("Head_r3", CubeListBuilder.m_171558_().m_171514_(26, 108).m_171480_().m_171488_(-3.0F, -2.0F, -11.0F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 158 */         PartPose.m_171423_(-3.0572F, 12.4762F, 3.5803F, 0.3927F, -0.0436F, 0.3491F));
/* 159 */     PartDefinition Head_r4 = Head.m_171599_("Head_r4", CubeListBuilder.m_171558_().m_171514_(16, 112).m_171480_().m_171488_(-3.0F, -2.0F, -3.0F, 4.0F, 4.0F, 12.0F, new CubeDeformation(1.0F)).m_171555_(false), 
/* 160 */         PartPose.m_171423_(-2.5572F, 12.4762F, 3.5803F, 0.3927F, -0.0436F, 0.3491F));
/* 161 */     PartDefinition Head_r5 = Head.m_171599_("Head_r5", CubeListBuilder.m_171558_().m_171514_(16, 112).m_171488_(-1.0F, -2.0F, -3.0F, 4.0F, 4.0F, 12.0F, new CubeDeformation(1.0F)), 
/* 162 */         PartPose.m_171423_(2.5572F, 12.4762F, 3.5803F, 0.3927F, 0.0436F, -0.3491F));
/* 163 */     PartDefinition Head_r6 = Head.m_171599_("Head_r6", CubeListBuilder.m_171558_().m_171514_(26, 108).m_171488_(-1.0F, -2.0F, -11.0F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), 
/* 164 */         PartPose.m_171423_(3.0572F, 12.4762F, 3.5803F, 0.3927F, 0.0436F, -0.3491F));
/* 165 */     PartDefinition Head_r7 = Head.m_171599_("Head_r7", CubeListBuilder.m_171558_().m_171514_(8, 7).m_171480_().m_171488_(-6.952F, -3.0F, -8.6544F, 8.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 166 */         PartPose.m_171423_(1.0F, 10.7093F, -4.2336F, 0.3927F, 0.2182F, 0.3491F));
/* 167 */     PartDefinition Head_r8 = Head.m_171599_("Head_r8", CubeListBuilder.m_171558_().m_171514_(8, 7).m_171488_(-1.048F, -3.0F, -8.6544F, 8.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), 
/* 168 */         PartPose.m_171423_(-1.0F, 10.7093F, -4.2336F, 0.3927F, -0.2182F, -0.3491F));
/* 169 */     PartDefinition Head_r9 = Head.m_171599_("Head_r9", CubeListBuilder.m_171558_().m_171514_(9, 9).m_171480_().m_171488_(-6.0F, 6.5F, -4.5F, 12.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 170 */         PartPose.m_171423_(0.0F, 3.5586F, -6.8075F, 0.3491F, 0.0F, 0.0F));
/* 171 */     PartDefinition Head_r10 = Head.m_171599_("Head_r10", CubeListBuilder.m_171558_().m_171514_(13, 13).m_171480_().m_171488_(-3.0F, -7.5F, -8.0F, 6.0F, 15.0F, 13.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 172 */         PartPose.m_171423_(0.0F, 3.8832F, -5.343F, -0.2182F, 0.0F, 0.0F));
/* 173 */     PartDefinition Head_r11 = Head.m_171599_("Head_r11", CubeListBuilder.m_171558_().m_171514_(-1, -1).m_171480_().m_171488_(-3.0F, -1.5F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 174 */         PartPose.m_171423_(-4.0967F, 1.482F, -7.0352F, -0.6654F, -0.8615F, 0.7518F));
/* 175 */     PartDefinition Head_r12 = Head.m_171599_("Head_r12", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171480_().m_171488_(-3.0F, -2.0F, -3.8F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 176 */         PartPose.m_171423_(-4.3571F, 3.9947F, -8.0569F, -0.3163F, -0.9924F, 0.7954F));
/* 177 */     PartDefinition Head_r13 = Head.m_171599_("Head_r13", CubeListBuilder.m_171558_().m_171514_(-1, -1).m_171488_(-3.0F, -1.5F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.1F)), 
/* 178 */         PartPose.m_171423_(4.0967F, 1.482F, -7.0352F, -0.6654F, 0.8615F, -0.7518F));
/* 179 */     PartDefinition Head_r14 = Head.m_171599_("Head_r14", CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-3.0F, -2.0F, -3.8F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 180 */         PartPose.m_171423_(4.3571F, 3.9947F, -8.0569F, -0.3163F, 0.9924F, -0.7954F));
/* 181 */     PartDefinition Head_r15 = Head.m_171599_("Head_r15", CubeListBuilder.m_171558_().m_171514_(13, 13).m_171480_().m_171488_(-6.2064F, -6.2296F, 0.2451F, 6.0F, 13.0F, 8.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 182 */         PartPose.m_171423_(1.0F, 3.9389F, -6.95F, -0.6826F, -0.8367F, 0.543F));
/* 183 */     PartDefinition Head_r16 = Head.m_171599_("Head_r16", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-3.98F, -1.8673F, 5.2159F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 184 */         PartPose.m_171423_(1.0F, -7.51F, -2.8632F, -1.2938F, -0.9283F, 0.8968F));
/* 185 */     PartDefinition Head_r17 = Head.m_171599_("Head_r17", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-4.6393F, -13.5905F, 5.0526F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 186 */         PartPose.m_171423_(1.0F, -7.51F, -2.7632F, -1.3465F, -0.5835F, 0.9724F));
/* 187 */     PartDefinition Head_r18 = Head.m_171599_("Head_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.5895F, -0.1608F, -0.4623F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 188 */         PartPose.m_171423_(-15.3928F, 7.29F, -7.2632F, -0.7862F, -1.1374F, -0.9501F));
/* 189 */     PartDefinition Head_r19 = Head.m_171599_("Head_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.6341F, -12.8314F, -0.5385F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 190 */         PartPose.m_171423_(-15.3928F, 7.29F, -7.2632F, -0.9002F, -0.4387F, -0.3907F));
/* 191 */     PartDefinition Head_r20 = Head.m_171599_("Head_r20", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.5895F, -0.1608F, -0.4623F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 192 */         PartPose.m_171423_(15.3928F, 7.29F, -7.2632F, -0.7862F, 1.1374F, 0.9501F));
/* 193 */     PartDefinition Head_r21 = Head.m_171599_("Head_r21", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.6341F, -12.8314F, -0.5385F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.25F)), 
/* 194 */         PartPose.m_171423_(15.3928F, 7.29F, -7.2632F, -0.9002F, 0.4387F, 0.3907F));
/* 195 */     PartDefinition Head_r22 = Head.m_171599_("Head_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(3.6393F, -13.5905F, 5.0526F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.25F)), 
/* 196 */         PartPose.m_171423_(-1.0F, -7.51F, -2.7632F, -1.3465F, 0.5835F, -0.9724F));
/* 197 */     PartDefinition Head_r23 = Head.m_171599_("Head_r23", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.98F, -1.8673F, 5.2159F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.5F)), 
/* 198 */         PartPose.m_171423_(-1.0F, -7.51F, -2.8632F, -1.2938F, 0.9283F, -0.8968F));
/* 199 */     PartDefinition Head_r24 = Head.m_171599_("Head_r24", CubeListBuilder.m_171558_().m_171514_(13, 13).m_171488_(0.2064F, -6.2296F, 0.2451F, 6.0F, 13.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 200 */         PartPose.m_171423_(-1.0F, 3.9389F, -6.95F, -0.6826F, 0.8367F, -0.543F));
/* 201 */     PartDefinition Head_r25 = Head.m_171599_("Head_r25", CubeListBuilder.m_171558_().m_171514_(13, 13).m_171480_().m_171488_(-9.0F, -1.7F, -6.5F, 18.0F, 7.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 202 */         PartPose.m_171423_(0.0F, -5.2907F, -0.0171F, 0.5672F, 0.0F, 0.0F));
/* 203 */     PartDefinition left_leg1 = partdefinition.m_171599_("left_leg1", CubeListBuilder.m_171558_(), PartPose.m_171419_(17.5362F, 5.761F, -6.3776F));
/* 204 */     PartDefinition left_leg1_r1 = left_leg1.m_171599_("left_leg1_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-3.7F, -13.5F, -7.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 205 */         PartPose.m_171423_(7.0F, 15.0F, -4.0F, 1.5708F, -0.5236F, 1.5708F));
/* 206 */     PartDefinition left_leg1_r2 = left_leg1.m_171599_("left_leg1_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-2.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)), 
/* 207 */         PartPose.m_171423_(0.8748F, 5.6205F, -1.5231F, -0.2618F, 0.0F, -0.2182F));
/* 208 */     PartDefinition left_leg2 = partdefinition.m_171599_("left_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(17.5362F, 4.761F, 5.6224F));
/* 209 */     PartDefinition left_leg2_r1 = left_leg2.m_171599_("left_leg2_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-3.7F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 210 */         PartPose.m_171423_(10.0F, 15.0F, -4.0F, 0.8727F, -0.5236F, 1.5708F));
/* 211 */     PartDefinition left_leg2_r2 = left_leg2.m_171599_("left_leg2_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-4.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)), 
/* 212 */         PartPose.m_171423_(3.8748F, 5.6205F, -1.5231F, -0.2161F, -0.149F, -0.8128F));
/* 213 */     PartDefinition left_leg3 = partdefinition.m_171599_("left_leg3", CubeListBuilder.m_171558_(), PartPose.m_171419_(15.5362F, 4.761F, 16.6224F));
/* 214 */     PartDefinition left_leg3_r1 = left_leg3.m_171599_("left_leg3_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-3.7F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 215 */         PartPose.m_171423_(10.0F, 15.0F, -4.0F, 0.8727F, -0.5236F, 1.5708F));
/* 216 */     PartDefinition left_leg3_r2 = left_leg3.m_171599_("left_leg3_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-4.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)), 
/* 217 */         PartPose.m_171423_(3.8748F, 5.6205F, -1.5231F, -0.2161F, -0.149F, -0.8128F));
/* 218 */     PartDefinition left_leg4 = partdefinition.m_171599_("left_leg4", CubeListBuilder.m_171558_(), PartPose.m_171419_(13.5362F, 4.761F, 27.6224F));
/* 219 */     PartDefinition left_leg4_r1 = left_leg4.m_171599_("left_leg4_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-3.7F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 220 */         PartPose.m_171423_(10.0F, 15.0F, -4.0F, 0.8727F, -0.5236F, 1.5708F));
/* 221 */     PartDefinition left_leg4_r2 = left_leg4.m_171599_("left_leg4_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-4.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)), 
/* 222 */         PartPose.m_171423_(3.8748F, 5.6205F, -1.5231F, -0.2161F, -0.149F, -0.8128F));
/* 223 */     PartDefinition left_leg5 = partdefinition.m_171599_("left_leg5", CubeListBuilder.m_171558_(), PartPose.m_171419_(9.5362F, 4.761F, 37.6224F));
/* 224 */     PartDefinition left_leg5_r1 = left_leg5.m_171599_("left_leg5_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-3.7F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 225 */         PartPose.m_171423_(10.0F, 15.0F, -4.0F, 0.8727F, -0.5236F, 1.5708F));
/* 226 */     PartDefinition left_leg5_r2 = left_leg5.m_171599_("left_leg5_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-4.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)), 
/* 227 */         PartPose.m_171423_(3.8748F, 5.6205F, -1.5231F, -0.2161F, -0.149F, -0.8128F));
/* 228 */     PartDefinition left_leg6 = partdefinition.m_171599_("left_leg6", CubeListBuilder.m_171558_(), PartPose.m_171419_(9.5362F, 4.761F, 46.6224F));
/* 229 */     PartDefinition left_leg6_r1 = left_leg6.m_171599_("left_leg6_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-3.7F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 230 */         PartPose.m_171423_(10.0F, 15.0F, -4.0F, 0.8727F, -0.5236F, 1.5708F));
/* 231 */     PartDefinition left_leg6_r2 = left_leg6.m_171599_("left_leg6_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-4.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)), 
/* 232 */         PartPose.m_171423_(3.8748F, 5.6205F, -1.5231F, -0.2161F, -0.149F, -0.8128F));
/* 233 */     PartDefinition left_leg7 = partdefinition.m_171599_("left_leg7", CubeListBuilder.m_171558_(), PartPose.m_171419_(9.5362F, 4.761F, 55.6224F));
/* 234 */     PartDefinition left_leg7_r1 = left_leg7.m_171599_("left_leg7_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-3.7F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 235 */         PartPose.m_171423_(10.0F, 15.0F, -4.0F, 0.8727F, -0.5236F, 1.5708F));
/* 236 */     PartDefinition left_leg7_r2 = left_leg7.m_171599_("left_leg7_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171488_(-4.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)), 
/* 237 */         PartPose.m_171423_(3.8748F, 5.6205F, -1.5231F, -0.2161F, -0.149F, -0.8128F));
/* 238 */     PartDefinition right_leg1 = partdefinition.m_171599_("right_leg1", CubeListBuilder.m_171558_(), PartPose.m_171419_(-17.5362F, 5.761F, -6.3776F));
/* 239 */     PartDefinition right_leg1_r1 = right_leg1.m_171599_("right_leg1_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(-0.3F, -13.5F, -7.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 240 */         PartPose.m_171423_(-7.0F, 15.0F, -4.0F, 1.5708F, 0.5236F, -1.5708F));
/* 241 */     PartDefinition right_leg1_r2 = right_leg1.m_171599_("right_leg1_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(-2.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 242 */         PartPose.m_171423_(-0.8748F, 5.6205F, -1.5231F, -0.2618F, 0.0F, 0.2182F));
/* 243 */     PartDefinition right_leg2 = partdefinition.m_171599_("right_leg2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-17.5362F, 4.761F, 5.6224F));
/* 244 */     PartDefinition right_leg3_r1 = right_leg2.m_171599_("right_leg3_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(-0.3F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 245 */         PartPose.m_171423_(-10.0F, 15.0F, -4.0F, 0.8727F, 0.5236F, -1.5708F));
/* 246 */     PartDefinition right_leg3_r2 = right_leg2.m_171599_("right_leg3_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(0.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 247 */         PartPose.m_171423_(-3.8748F, 5.6205F, -1.5231F, -0.2161F, 0.149F, 0.8128F));
/* 248 */     PartDefinition right_leg3 = partdefinition.m_171599_("right_leg3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-15.5362F, 4.761F, 16.6224F));
/* 249 */     PartDefinition right_leg4_r1 = right_leg3.m_171599_("right_leg4_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(-0.3F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 250 */         PartPose.m_171423_(-10.0F, 15.0F, -4.0F, 0.8727F, 0.5236F, -1.5708F));
/* 251 */     PartDefinition right_leg4_r2 = right_leg3.m_171599_("right_leg4_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(0.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 252 */         PartPose.m_171423_(-3.8748F, 5.6205F, -1.5231F, -0.2161F, 0.149F, 0.8128F));
/* 253 */     PartDefinition right_leg4 = partdefinition.m_171599_("right_leg4", CubeListBuilder.m_171558_(), PartPose.m_171419_(-13.5362F, 4.761F, 27.6224F));
/* 254 */     PartDefinition right_leg5_r1 = right_leg4.m_171599_("right_leg5_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(-0.3F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 255 */         PartPose.m_171423_(-10.0F, 15.0F, -4.0F, 0.8727F, 0.5236F, -1.5708F));
/* 256 */     PartDefinition right_leg5_r2 = right_leg4.m_171599_("right_leg5_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(0.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 257 */         PartPose.m_171423_(-3.8748F, 5.6205F, -1.5231F, -0.2161F, 0.149F, 0.8128F));
/* 258 */     PartDefinition right_leg5 = partdefinition.m_171599_("right_leg5", CubeListBuilder.m_171558_(), PartPose.m_171419_(-9.5362F, 4.761F, 37.6224F));
/* 259 */     PartDefinition right_leg6_r1 = right_leg5.m_171599_("right_leg6_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(-0.3F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 260 */         PartPose.m_171423_(-10.0F, 15.0F, -4.0F, 0.8727F, 0.5236F, -1.5708F));
/* 261 */     PartDefinition right_leg6_r2 = right_leg5.m_171599_("right_leg6_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(0.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 262 */         PartPose.m_171423_(-3.8748F, 5.6205F, -1.5231F, -0.2161F, 0.149F, 0.8128F));
/* 263 */     PartDefinition right_leg6 = partdefinition.m_171599_("right_leg6", CubeListBuilder.m_171558_(), PartPose.m_171419_(-9.5362F, 4.761F, 46.6224F));
/* 264 */     PartDefinition right_leg7_r1 = right_leg6.m_171599_("right_leg7_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(-0.3F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 265 */         PartPose.m_171423_(-10.0F, 15.0F, -4.0F, 0.8727F, 0.5236F, -1.5708F));
/* 266 */     PartDefinition right_leg7_r2 = right_leg6.m_171599_("right_leg7_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(0.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 267 */         PartPose.m_171423_(-3.8748F, 5.6205F, -1.5231F, -0.2161F, 0.149F, 0.8128F));
/* 268 */     PartDefinition right_leg7 = partdefinition.m_171599_("right_leg7", CubeListBuilder.m_171558_(), PartPose.m_171419_(-9.5362F, 4.761F, 55.6224F));
/* 269 */     PartDefinition right_leg8_r1 = right_leg7.m_171599_("right_leg8_r1", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(-0.3F, -12.5F, -3.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 270 */         PartPose.m_171423_(-10.0F, 15.0F, -4.0F, 0.8727F, 0.5236F, -1.5708F));
/* 271 */     PartDefinition right_leg8_r2 = right_leg7.m_171599_("right_leg8_r2", CubeListBuilder.m_171558_().m_171514_(21, 108).m_171480_().m_171488_(0.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 272 */         PartPose.m_171423_(-3.8748F, 5.6205F, -1.5231F, -0.2161F, 0.149F, 0.8128F));
/* 273 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 278 */     this.Body6.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 279 */     this.Body7.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 280 */     this.Body5.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 281 */     this.Body4.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 282 */     this.Body3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 283 */     this.Body2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 284 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 285 */     this.left_leg1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 286 */     this.left_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 287 */     this.left_leg3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 288 */     this.left_leg4.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 289 */     this.left_leg5.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 290 */     this.left_leg6.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 291 */     this.left_leg7.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 292 */     this.right_leg1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 293 */     this.right_leg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 294 */     this.right_leg3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 295 */     this.right_leg4.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 296 */     this.right_leg5.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 297 */     this.right_leg6.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 298 */     this.right_leg7.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 302 */     this.right_leg1.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 303 */     this.right_leg2.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 304 */     this.Head.f_104204_ = netHeadYaw / 57.295776F;
/* 305 */     this.Head.f_104203_ = headPitch / 57.295776F;
/* 306 */     this.right_leg7.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 307 */     this.left_leg1.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 308 */     this.left_leg2.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 309 */     this.right_leg5.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 310 */     this.left_leg3.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 311 */     this.right_leg6.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 312 */     this.left_leg4.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 313 */     this.right_leg3.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 314 */     this.left_leg5.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 315 */     this.right_leg4.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 316 */     this.left_leg6.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 317 */     this.left_leg7.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelbathynomus_giganteus.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */