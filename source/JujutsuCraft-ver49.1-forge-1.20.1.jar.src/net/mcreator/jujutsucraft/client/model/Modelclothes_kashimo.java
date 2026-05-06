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
/*     */ public class Modelclothes_kashimo<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_kashimo"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart bone;
/*     */   public final ModelPart body;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart left_leg;
/*     */   public final ModelPart right_boot;
/*     */   public final ModelPart left_boot;
/*     */   public final ModelPart steve;
/*     */   
/*     */   public Modelclothes_kashimo(ModelPart root) {
/*  37 */     this.head = root.m_171324_("head");
/*  38 */     this.bone = this.head.m_171324_("bone");
/*  39 */     this.body = root.m_171324_("body");
/*  40 */     this.right_arm = root.m_171324_("right_arm");
/*  41 */     this.left_arm = root.m_171324_("left_arm");
/*  42 */     this.right_leg = root.m_171324_("right_leg");
/*  43 */     this.left_leg = root.m_171324_("left_leg");
/*  44 */     this.right_boot = root.m_171324_("right_boot");
/*  45 */     this.left_boot = root.m_171324_("left_boot");
/*  46 */     this.steve = root.m_171324_("steve");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  50 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  51 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  52 */     PartDefinition head = partdefinition.m_171599_("head", 
/*  53 */         CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.26F)).m_171514_(0, 0).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.05F)), 
/*  54 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  55 */     PartDefinition head_r1 = head.m_171599_("head_r1", CubeListBuilder.m_171558_().m_171514_(29, 20).m_171480_().m_171488_(-0.6F, 1.3F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/*  56 */         PartPose.m_171423_(-3.5F, -9.5F, -0.5F, 0.0F, 0.0F, -0.2618F));
/*  57 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(29, 20).m_171488_(-0.4F, 1.3F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.2F)), PartPose.m_171423_(3.5F, -9.5F, -0.5F, 0.0F, 0.0F, 0.2618F));
/*  58 */     PartDefinition head_r3 = head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(26, 26).m_171480_().m_171488_(-3.924F, -2.4175F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  59 */         PartPose.m_171423_(0.0F, -9.2809F, 0.0F, -0.2618F, 0.0F, -0.2618F));
/*  60 */     PartDefinition head_r4 = head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(26, 26).m_171488_(2.924F, -2.4175F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), 
/*  61 */         PartPose.m_171423_(0.0F, -9.2809F, 0.0F, -0.2618F, 0.0F, 0.2618F));
/*  62 */     PartDefinition bone = head.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -2.0F, 4.0F));
/*  63 */     PartDefinition head_r5 = bone.m_171599_("head_r5", CubeListBuilder.m_171558_().m_171514_(20, 23).m_171488_(1.0F, -4.0F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.26F)), 
/*  64 */         PartPose.m_171423_(-1.0F, 0.0F, 0.0F, 0.0F, -0.1745F, -0.3927F));
/*  65 */     PartDefinition head_r6 = bone.m_171599_("head_r6", CubeListBuilder.m_171558_().m_171514_(20, 23).m_171488_(-2.0F, -4.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.26F)), 
/*  66 */         PartPose.m_171423_(2.4319F, -3.139F, 0.6946F, 0.0F, -0.0436F, -0.7854F));
/*  67 */     PartDefinition head_r7 = bone.m_171599_("head_r7", CubeListBuilder.m_171558_().m_171514_(20, 23).m_171488_(-2.0F, -5.0F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.26F)), 
/*  68 */         PartPose.m_171423_(-0.2088F, -0.7855F, 1.7596F, 0.5472F, -0.5964F, -1.0004F));
/*  69 */     PartDefinition head_r8 = bone.m_171599_("head_r8", CubeListBuilder.m_171558_().m_171514_(20, 23).m_171488_(1.0F, -4.0F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.26F)), 
/*  70 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.2428F, -0.6501F, -0.4932F));
/*  71 */     PartDefinition head_r9 = bone.m_171599_("head_r9", CubeListBuilder.m_171558_().m_171514_(20, 23).m_171480_().m_171488_(-5.0F, -4.0F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.26F)).m_171555_(false), 
/*  72 */         PartPose.m_171423_(1.0F, 0.0F, 0.0F, 0.0F, 0.1745F, 0.3927F));
/*  73 */     PartDefinition head_r10 = bone.m_171599_("head_r10", CubeListBuilder.m_171558_().m_171514_(20, 23).m_171480_().m_171488_(-2.0F, -4.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.26F)).m_171555_(false), 
/*  74 */         PartPose.m_171423_(-2.4319F, -3.139F, 0.6946F, 0.0F, 0.0436F, 0.7854F));
/*  75 */     PartDefinition head_r11 = bone.m_171599_("head_r11", CubeListBuilder.m_171558_().m_171514_(20, 23).m_171480_().m_171488_(-2.0F, -5.0F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.26F)).m_171555_(false), 
/*  76 */         PartPose.m_171423_(0.2088F, -0.7855F, 1.7596F, 0.5472F, 0.5964F, 1.0004F));
/*  77 */     PartDefinition head_r12 = bone.m_171599_("head_r12", CubeListBuilder.m_171558_().m_171514_(20, 23).m_171480_().m_171488_(-5.0F, -4.0F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.26F)).m_171555_(false), 
/*  78 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.2428F, 0.6501F, 0.4932F));
/*  79 */     PartDefinition body = partdefinition.m_171599_("body", 
/*  80 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.261F)).m_171514_(12, 16).m_171480_().m_171488_(-3.0F, -0.5F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/*  81 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  82 */     PartDefinition Body_r1 = body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(18, 27).m_171488_(-3.5F, -3.0F, -0.5F, 7.0F, 5.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  83 */         PartPose.m_171423_(0.0F, 14.0F, 3.0F, 0.1745F, 0.0F, 0.0F));
/*  84 */     PartDefinition Body_r2 = body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(17, 27).m_171488_(-3.5F, -2.5F, 0.0F, 7.0F, 5.0F, 0.0F, new CubeDeformation(0.251F)), 
/*  85 */         PartPose.m_171423_(0.0F, 13.5944F, -2.4208F, -0.1745F, 0.0F, 0.0F));
/*  86 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)).m_171514_(0, 9)
/*  87 */         .m_171488_(-3.0F, 3.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.5F)).m_171514_(0, 16).m_171488_(-3.0F, 1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.38F)), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/*  88 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", 
/*  89 */         CubeListBuilder.m_171558_().m_171514_(0, 16).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.251F)).m_171555_(false).m_171514_(0, 9).m_171480_()
/*  90 */         .m_171488_(-1.0F, 3.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false).m_171514_(0, 16).m_171480_().m_171488_(-1.0F, 1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.38F)).m_171555_(false), 
/*  91 */         PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/*  92 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.0F, -0.0648F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.14F)), PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/*  93 */     PartDefinition right_leg_r1 = right_leg.m_171599_("right_leg_r1", CubeListBuilder.m_171558_().m_171514_(0, 26).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.5F)).m_171555_(false).m_171514_(0, 4).m_171480_()
/*  94 */         .m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).m_171555_(false), PartPose.m_171423_(0.0F, 5.5F, 0.0F, 0.0F, 0.0436F, 0.0F));
/*  95 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.0F, -0.0648F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.14F)), PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/*  96 */     PartDefinition left_leg_r1 = left_leg.m_171599_("left_leg_r1", 
/*  97 */         CubeListBuilder.m_171558_().m_171514_(0, 4).m_171488_(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).m_171514_(0, 26).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.5F)), 
/*  98 */         PartPose.m_171423_(0.0F, 5.5F, 0.0F, 0.0F, -0.0436F, 0.0F));
/*  99 */     PartDefinition right_boot = partdefinition.m_171599_("right_boot", CubeListBuilder.m_171558_().m_171514_(16, 0).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.3F)), PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 100 */     PartDefinition left_boot = partdefinition.m_171599_("left_boot", CubeListBuilder.m_171558_().m_171514_(16, 0).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 101 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 102 */     PartDefinition steve = partdefinition.m_171599_("steve", 
/* 103 */         CubeListBuilder.m_171558_().m_171514_(16, 16).m_171488_(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(40, 16).m_171480_().m_171488_(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 104 */         .m_171514_(40, 16).m_171488_(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 16).m_171480_().m_171488_(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 16)
/* 105 */         .m_171488_(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 106 */         PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 107 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 112 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 113 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 114 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 115 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 116 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 117 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 118 */     this.right_boot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 119 */     this.left_boot.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 120 */     this.steve.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_kashimo.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */