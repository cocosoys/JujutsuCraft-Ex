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
/*     */ public class Modelcursedspirit3_20<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_20"), "main");
/*     */   public final ModelPart bone;
/*     */   public final ModelPart head;
/*     */   public final ModelPart torso;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart right_arm2;
/*     */   public final ModelPart left_arm2;
/*     */   public final ModelPart right_arm3;
/*     */   public final ModelPart left_arm3;
/*     */   
/*     */   public Modelcursedspirit3_20(ModelPart root) {
/*  37 */     this.bone = root.m_171324_("bone");
/*  38 */     this.head = this.bone.m_171324_("head");
/*  39 */     this.torso = this.bone.m_171324_("torso");
/*  40 */     this.right_arm = this.bone.m_171324_("right_arm");
/*  41 */     this.left_arm = this.bone.m_171324_("left_arm");
/*  42 */     this.right_arm2 = this.bone.m_171324_("right_arm2");
/*  43 */     this.left_arm2 = this.bone.m_171324_("left_arm2");
/*  44 */     this.right_arm3 = this.bone.m_171324_("right_arm3");
/*  45 */     this.left_arm3 = this.bone.m_171324_("left_arm3");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  49 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  50 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  51 */     PartDefinition bone = partdefinition.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, -3.9571F));
/*  52 */     PartDefinition head = bone.m_171599_("head", 
/*  53 */         CubeListBuilder.m_171558_().m_171514_(22, 12).m_171488_(-1.75F, 0.4142F, -3.8284F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)).m_171514_(22, 12).m_171480_().m_171488_(-2.25F, 1.5142F, -3.7284F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F))
/*  54 */         .m_171555_(false).m_171514_(0, 0).m_171488_(-3.0F, 0.4142F, -3.8284F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(2.0F, 0.4142F, -3.8284F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  55 */         PartPose.m_171419_(0.0F, -4.0F, -3.0F));
/*  56 */     PartDefinition cube_r1 = head.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.0F, 1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.m_171423_(0.0F, 1.0F, -1.0F, -0.7854F, 0.0F, 0.0F));
/*  57 */     PartDefinition cube_r2 = head.m_171599_("cube_r2", 
/*  58 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.0F, -2.0F, 1.0F, 6.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 12).m_171488_(-4.0F, -3.0F, -1.0F, 8.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  59 */         PartPose.m_171423_(0.0F, -1.0F, -1.0F, -0.7854F, 0.0F, 0.0F));
/*  60 */     PartDefinition torso = bone.m_171599_("torso", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  61 */     PartDefinition cube_r3 = torso.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.4825F, -3.5675F, 0.1496F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  62 */         PartPose.m_171423_(0.0F, -4.0F, 3.0216F, -1.4136F, -0.3614F, -0.4215F));
/*  63 */     PartDefinition cube_r4 = torso.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.1945F, -2.0F, 0.0303F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  64 */         PartPose.m_171423_(0.0F, -4.0F, 3.0216F, -1.5708F, 0.0F, -0.3927F));
/*  65 */     PartDefinition cube_r5 = torso.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.4825F, -0.4325F, 0.1496F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  66 */         PartPose.m_171423_(0.0F, -4.0F, 3.0216F, -1.728F, 0.3614F, -0.4215F));
/*  67 */     PartDefinition cube_r6 = torso.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.4825F, -3.5675F, 0.1496F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  68 */         PartPose.m_171423_(0.0F, -4.0F, 3.0216F, -1.4136F, 0.3614F, 0.4215F));
/*  69 */     PartDefinition cube_r7 = torso.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.4825F, -0.4325F, 0.1496F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  70 */         PartPose.m_171423_(0.0F, -4.0F, 3.0216F, -1.728F, -0.3614F, 0.4215F));
/*  71 */     PartDefinition cube_r8 = torso.m_171599_("cube_r8", 
/*  72 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, 4.5F, -2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-2.0F, 2.5F, -2.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  73 */         PartPose.m_171423_(-0.5F, -7.75F, 10.0F, 2.3562F, 0.0F, 0.0F));
/*  74 */     PartDefinition cube_r9 = torso.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(21, 14).m_171480_().m_171488_(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  75 */         PartPose.m_171423_(-3.0F, -9.1642F, 10.0F, -0.5299F, 0.7119F, -0.3655F));
/*  76 */     PartDefinition cube_r10 = torso.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(21, 14).m_171488_(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  77 */         PartPose.m_171423_(3.0F, -9.1642F, 10.0F, -0.5299F, -0.7119F, 0.3655F));
/*  78 */     PartDefinition cube_r11 = torso.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(0, 20).m_171488_(-3.5F, -3.5F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  79 */         PartPose.m_171423_(0.0F, -6.6893F, 9.6464F, -0.7854F, 0.0F, 0.0F));
/*  80 */     PartDefinition cube_r12 = torso.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -5.0216F, -1.5F, 5.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  81 */         PartPose.m_171423_(0.0F, -4.0F, 3.0216F, 1.5708F, 0.0F, 0.0F));
/*  82 */     PartDefinition cube_r13 = torso.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.1945F, -2.0F, 0.0303F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  83 */         PartPose.m_171423_(0.0F, -4.0F, 3.0216F, -1.5708F, 0.0F, 0.3927F));
/*  84 */     PartDefinition right_arm = bone.m_171599_("right_arm", CubeListBuilder.m_171558_(), PartPose.m_171423_(-3.0F, -3.75F, -1.0F, 0.0F, -0.3927F, 0.0F));
/*  85 */     PartDefinition cube_r14 = right_arm.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.25F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  86 */         PartPose.m_171423_(-6.0052F, -2.4874F, 0.0F, 0.0F, 0.0F, 1.5708F));
/*  87 */     PartDefinition cube_r15 = right_arm.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(22, 4).m_171488_(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  88 */         PartPose.m_171423_(-7.7041F, 3.5738F, 0.0F, 0.0F, 0.0F, 1.5708F));
/*  89 */     PartDefinition cube_r16 = right_arm.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(0.25F, 0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  90 */         PartPose.m_171423_(-6.4672F, -2.6788F, 0.0F, 0.0F, 0.0F, 0.3927F));
/*  91 */     PartDefinition cube_r17 = right_arm.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  92 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9635F));
/*  93 */     PartDefinition left_arm = bone.m_171599_("left_arm", CubeListBuilder.m_171558_(), PartPose.m_171423_(3.0F, -3.75F, -1.0F, 0.0F, 0.3927F, 0.0F));
/*  94 */     PartDefinition cube_r18 = left_arm.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.75F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  95 */         PartPose.m_171423_(6.0052F, -2.4874F, 0.0F, 0.0F, 0.0F, -1.5708F));
/*  96 */     PartDefinition cube_r19 = left_arm.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(22, 4).m_171480_().m_171488_(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  97 */         PartPose.m_171423_(7.7041F, 3.5738F, 0.0F, 0.0F, 0.0F, -1.5708F));
/*  98 */     PartDefinition cube_r20 = left_arm.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-1.25F, 0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/*  99 */         PartPose.m_171423_(6.4672F, -2.6788F, 0.0F, 0.0F, 0.0F, -0.3927F));
/* 100 */     PartDefinition cube_r21 = left_arm.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 101 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9635F));
/* 102 */     PartDefinition right_arm2 = bone.m_171599_("right_arm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.0F, -3.75F, 3.0F));
/* 103 */     PartDefinition cube_r22 = right_arm2.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.25F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 104 */         PartPose.m_171423_(-6.0052F, -2.4874F, 0.0F, 0.0F, 0.0F, 1.5708F));
/* 105 */     PartDefinition cube_r23 = right_arm2.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(22, 4).m_171488_(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 106 */         PartPose.m_171423_(-7.7041F, 3.5738F, 0.0F, 0.0F, 0.0F, 1.5708F));
/* 107 */     PartDefinition cube_r24 = right_arm2.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(0.25F, 0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 108 */         PartPose.m_171423_(-6.4672F, -2.6788F, 0.0F, 0.0F, 0.0F, 0.3927F));
/* 109 */     PartDefinition cube_r25 = right_arm2.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 110 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9635F));
/* 111 */     PartDefinition left_arm2 = bone.m_171599_("left_arm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.0F, -3.75F, 3.0F));
/* 112 */     PartDefinition cube_r26 = left_arm2.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.75F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 113 */         PartPose.m_171423_(6.0052F, -2.4874F, 0.0F, 0.0F, 0.0F, -1.5708F));
/* 114 */     PartDefinition cube_r27 = left_arm2.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(22, 4).m_171480_().m_171488_(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 115 */         PartPose.m_171423_(7.7041F, 3.5738F, 0.0F, 0.0F, 0.0F, -1.5708F));
/* 116 */     PartDefinition cube_r28 = left_arm2.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-1.25F, 0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 117 */         PartPose.m_171423_(6.4672F, -2.6788F, 0.0F, 0.0F, 0.0F, -0.3927F));
/* 118 */     PartDefinition cube_r29 = left_arm2.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 119 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9635F));
/* 120 */     PartDefinition right_arm3 = bone.m_171599_("right_arm3", CubeListBuilder.m_171558_(), PartPose.m_171423_(-4.0F, -3.75F, 7.0F, 0.0F, 0.3927F, 0.0F));
/* 121 */     PartDefinition cube_r30 = right_arm3.m_171599_("cube_r30", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.25F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 122 */         PartPose.m_171423_(-6.0052F, -2.4874F, 0.0F, 0.0F, 0.0F, 1.5708F));
/* 123 */     PartDefinition cube_r31 = right_arm3.m_171599_("cube_r31", CubeListBuilder.m_171558_().m_171514_(22, 4).m_171488_(-0.75F, 0.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 124 */         PartPose.m_171423_(-7.7041F, 3.5738F, 0.0F, 0.0F, 0.0F, 1.5708F));
/* 125 */     PartDefinition cube_r32 = right_arm3.m_171599_("cube_r32", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(0.25F, 0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 126 */         PartPose.m_171423_(-6.4672F, -2.6788F, 0.0F, 0.0F, 0.0F, 0.3927F));
/* 127 */     PartDefinition cube_r33 = right_arm3.m_171599_("cube_r33", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 128 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.9635F));
/* 129 */     PartDefinition left_arm3 = bone.m_171599_("left_arm3", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.0F, -3.75F, 7.0F, 0.0F, -0.3927F, 0.0F));
/* 130 */     PartDefinition cube_r34 = left_arm3.m_171599_("cube_r34", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.75F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 131 */         PartPose.m_171423_(6.0052F, -2.4874F, 0.0F, 0.0F, 0.0F, -1.5708F));
/* 132 */     PartDefinition cube_r35 = left_arm3.m_171599_("cube_r35", CubeListBuilder.m_171558_().m_171514_(22, 4).m_171480_().m_171488_(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 133 */         PartPose.m_171423_(7.7041F, 3.5738F, 0.0F, 0.0F, 0.0F, -1.5708F));
/* 134 */     PartDefinition cube_r36 = left_arm3.m_171599_("cube_r36", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-1.25F, 0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 135 */         PartPose.m_171423_(6.4672F, -2.6788F, 0.0F, 0.0F, 0.0F, -0.3927F));
/* 136 */     PartDefinition cube_r37 = left_arm3.m_171599_("cube_r37", CubeListBuilder.m_171558_().m_171514_(22, 0).m_171488_(-0.5F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 137 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.9635F));
/* 138 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 143 */     this.bone.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 147 */     this.head.f_104204_ = netHeadYaw / 57.295776F;
/* 148 */     this.head.f_104203_ = headPitch / 57.295776F;
/* 149 */     this.right_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 150 */     this.left_arm3.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 151 */     this.left_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 152 */     this.left_arm2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 153 */     this.right_arm2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 154 */     this.right_arm3.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_20.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */