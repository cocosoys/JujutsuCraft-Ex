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
/*     */ public class Modelcockroach_warm<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcockroach_warm"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart right_arm2;
/*     */   public final ModelPart right_arm3;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart left_arm2;
/*     */   public final ModelPart left_arm3;
/*     */   
/*     */   public Modelcockroach_warm(ModelPart root) {
/*  36 */     this.head = root.m_171324_("head");
/*  37 */     this.body = root.m_171324_("body");
/*  38 */     this.right_arm = root.m_171324_("right_arm");
/*  39 */     this.right_arm2 = root.m_171324_("right_arm2");
/*  40 */     this.right_arm3 = root.m_171324_("right_arm3");
/*  41 */     this.left_arm = root.m_171324_("left_arm");
/*  42 */     this.left_arm2 = root.m_171324_("left_arm2");
/*  43 */     this.left_arm3 = root.m_171324_("left_arm3");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  47 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  48 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  49 */     PartDefinition head = partdefinition.m_171599_("head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 19.6495F, -3.7131F));
/*  50 */     PartDefinition cube_r1 = head.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(2.0996F, -3.3241F, 1.1727F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false), 
/*  51 */         PartPose.m_171423_(0.0F, -1.3874F, -1.2161F, -2.3582F, 0.4658F, 2.8627F));
/*  52 */     PartDefinition cube_r2 = head.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(2.0996F, -3.1094F, 2.8351F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/*  53 */         PartPose.m_171423_(0.0F, -1.3874F, -1.2161F, -1.1801F, 0.4658F, 2.8627F));
/*  54 */     PartDefinition cube_r3 = head.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(2.0996F, -3.0611F, 3.7988F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.45F)).m_171555_(false), 
/*  55 */         PartPose.m_171423_(0.0F, -1.3874F, -1.2161F, -0.3947F, 0.4658F, 2.8627F));
/*  56 */     PartDefinition cube_r4 = head.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(4, 4).m_171488_(-1.5F, 1.0794F, -1.5809F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.2F)), 
/*  57 */         PartPose.m_171423_(0.0F, -1.5311F, -2.3161F, 2.7925F, 0.0F, 3.1416F));
/*  58 */     PartDefinition cube_r5 = head.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-3.0996F, -3.0611F, 3.7988F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.45F)), 
/*  59 */         PartPose.m_171423_(0.0F, -1.3874F, -1.2161F, -0.3947F, -0.4658F, -2.8627F));
/*  60 */     PartDefinition cube_r6 = head.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-3.0996F, -3.1094F, 2.8351F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4F)), 
/*  61 */         PartPose.m_171423_(0.0F, -1.3874F, -1.2161F, -1.1801F, -0.4658F, -2.8627F));
/*  62 */     PartDefinition cube_r7 = head.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-3.0996F, -3.3241F, 1.1727F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F)), 
/*  63 */         PartPose.m_171423_(0.0F, -1.3874F, -1.2161F, -2.3582F, -0.4658F, -2.8627F));
/*  64 */     PartDefinition cube_r8 = head.m_171599_("cube_r8", 
/*  65 */         CubeListBuilder.m_171558_().m_171514_(6, 6).m_171480_().m_171488_(0.2F, -1.05F, 1.3F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(6, 6).m_171480_().m_171488_(0.5F, -1.05F, 1.2F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F))
/*  66 */         .m_171555_(false).m_171514_(6, 6).m_171480_().m_171488_(0.8F, -1.05F, 1.1F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(6, 6).m_171488_(-0.2F, -1.05F, 1.3F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(6, 6)
/*  67 */         .m_171488_(-0.5F, -1.05F, 1.2F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(6, 6).m_171488_(-0.8F, -1.05F, 1.1F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(3, 3)
/*  68 */         .m_171488_(-1.5F, -0.55F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  69 */         PartPose.m_171423_(0.0F, 3.4582F, -1.9039F, 3.1416F, 0.0F, 3.1416F));
/*  70 */     PartDefinition cube_r9 = head.m_171599_("cube_r9", 
/*  71 */         CubeListBuilder.m_171558_().m_171514_(6, 6).m_171480_().m_171488_(0.2F, 0.5595F, 2.3722F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(6, 6).m_171480_()
/*  72 */         .m_171488_(0.5F, 0.5595F, 2.2722F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(6, 6).m_171480_().m_171488_(0.8F, 0.5595F, 2.1722F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(6, 6)
/*  73 */         .m_171488_(-0.2F, 0.5595F, 2.3722F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(6, 6).m_171488_(-0.5F, 0.5595F, 2.2722F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(2, 2)
/*  74 */         .m_171488_(-1.5F, -0.2405F, -1.5278F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.1F)).m_171514_(6, 6).m_171488_(-0.8F, 0.5595F, 2.1722F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(2, 2).m_171480_()
/*  75 */         .m_171488_(-2.0F, 0.2595F, -1.5278F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171488_(1.0F, 0.2595F, -1.5278F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  76 */         PartPose.m_171423_(0.0F, -0.309F, -1.8147F, 2.7925F, 0.0F, 3.1416F));
/*  77 */     PartDefinition cube_r10 = head.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(18, 21).m_171488_(-2.8062F, -0.4922F, 3.2219F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.1F)), 
/*  78 */         PartPose.m_171423_(0.0F, -1.3874F, -1.2161F, 3.1416F, 0.0F, -2.4435F));
/*  79 */     PartDefinition cube_r11 = head.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(18, 21).m_171480_().m_171488_(0.8062F, -0.4922F, 3.2219F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  80 */         PartPose.m_171423_(0.0F, -1.3874F, -1.2161F, 3.1416F, 0.0F, 2.4435F));
/*  81 */     PartDefinition cube_r12 = head.m_171599_("cube_r12", 
/*  82 */         CubeListBuilder.m_171558_().m_171514_(7, 1).m_171480_().m_171488_(0.7F, -0.616F, 2.4119F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(7, 1).m_171488_(-2.7F, -0.616F, 2.4119F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F))
/*  83 */         .m_171514_(4, 4).m_171488_(-2.0F, -1.616F, -1.2881F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(1, 1).m_171488_(-2.5F, -0.616F, -1.7881F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  84 */         PartPose.m_171423_(0.0F, -1.3874F, -1.2161F, 3.1416F, 0.0F, 3.1416F));
/*  85 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 21.9994F, 2.5657F));
/*  86 */     PartDefinition cube_r13 = body.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-2.5F, -6.9351F, -3.8067F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  87 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.6581F, 0.0F, 3.1416F));
/*  88 */     PartDefinition cube_r14 = body.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.0F, -6.6464F, -3.3536F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.2F)), 
/*  89 */         PartPose.m_171423_(0.0F, -0.7132F, 2.7841F, 1.6581F, 0.0F, 3.1416F));
/*  90 */     PartDefinition cube_r15 = body.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-2.0F, -3.0F, 0.5F, 4.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  91 */         PartPose.m_171423_(2.0F, -5.479F, -0.9293F, 1.6581F, -0.1745F, -2.8798F));
/*  92 */     PartDefinition cube_r16 = body.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(-2.0F, -3.0F, 0.5F, 4.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  93 */         PartPose.m_171423_(-2.0F, -5.479F, -0.9293F, 1.6581F, 0.1745F, 2.8798F));
/*  94 */     PartDefinition cube_r17 = body.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-2.5F, -0.4521F, -3.298F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.2F)), 
/*  95 */         PartPose.m_171423_(0.0F, -0.7132F, 2.7841F, 1.8326F, 0.0F, 3.1416F));
/*  96 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.9325F, 23.0843F, -2.7419F));
/*  97 */     PartDefinition cube_r18 = right_arm.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(-0.3F, -4.474F, 0.3358F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  98 */         PartPose.m_171423_(-3.5F, -0.6F, -0.5F, 1.6023F, 0.6621F, -0.8259F));
/*  99 */     PartDefinition cube_r19 = right_arm.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(-0.5F, -0.9092F, 0.2107F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F)).m_171555_(false), 
/* 100 */         PartPose.m_171423_(-3.4F, -0.6F, -0.5F, 0.4912F, 1.3157F, -0.7499F));
/* 101 */     PartDefinition right_arm2 = partdefinition.m_171599_("right_arm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.7325F, 22.9843F, 2.4581F));
/* 102 */     PartDefinition cube_r20 = right_arm2.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(-0.5F, -4.074F, 0.2358F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 103 */         PartPose.m_171423_(-3.7F, -0.5F, -0.7F, -2.8349F, 1.5448F, 1.0324F));
/* 104 */     PartDefinition cube_r21 = right_arm2.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(-0.5F, -0.9092F, 0.2107F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F)).m_171555_(false), 
/* 105 */         PartPose.m_171423_(-3.6F, -0.5F, -0.7F, 0.4912F, 1.3157F, -0.7499F));
/* 106 */     PartDefinition right_arm3 = partdefinition.m_171599_("right_arm3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.7325F, 23.2843F, 5.8419F));
/* 107 */     PartDefinition cube_r22 = right_arm3.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(-0.2F, -5.574F, -1.2358F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 108 */         PartPose.m_171423_(-4.0F, -1.0F, 0.4F, -1.6013F, -0.6185F, -0.8275F));
/* 109 */     PartDefinition cube_r23 = right_arm3.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171480_().m_171488_(-0.5F, -0.9092F, -1.2107F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 110 */         PartPose.m_171423_(-3.6F, -0.8F, 0.4F, -0.4912F, -1.3157F, -0.7499F));
/* 111 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.9325F, 23.0843F, -2.7419F));
/* 112 */     PartDefinition cube_r24 = left_arm.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-0.7F, -4.474F, 0.3358F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F)), 
/* 113 */         PartPose.m_171423_(3.5F, -0.6F, -0.5F, 1.6023F, -0.6621F, 0.8259F));
/* 114 */     PartDefinition cube_r25 = left_arm.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-0.5F, -0.9092F, 0.2107F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F)), 
/* 115 */         PartPose.m_171423_(3.4F, -0.6F, -0.5F, 0.4912F, -1.3157F, 0.7499F));
/* 116 */     PartDefinition left_arm2 = partdefinition.m_171599_("left_arm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.7325F, 22.9843F, 2.4581F));
/* 117 */     PartDefinition cube_r26 = left_arm2.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-0.5F, -4.074F, 0.2358F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F)), 
/* 118 */         PartPose.m_171423_(3.7F, -0.5F, -0.7F, -2.8349F, -1.5448F, -1.0324F));
/* 119 */     PartDefinition cube_r27 = left_arm2.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-0.5F, -0.9092F, 0.2107F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F)), 
/* 120 */         PartPose.m_171423_(3.6F, -0.5F, -0.7F, 0.4912F, -1.3157F, 0.7499F));
/* 121 */     PartDefinition left_arm3 = partdefinition.m_171599_("left_arm3", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.7325F, 23.2843F, 5.8419F));
/* 122 */     PartDefinition cube_r28 = left_arm3.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-0.8F, -5.574F, -1.2358F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 123 */         PartPose.m_171423_(4.0F, -1.0F, 0.4F, -1.6013F, 0.6185F, 0.8275F));
/* 124 */     PartDefinition cube_r29 = left_arm3.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(5, 5).m_171488_(-0.5F, -0.9092F, -1.2107F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.25F)), 
/* 125 */         PartPose.m_171423_(3.6F, -0.8F, 0.4F, -0.4912F, 1.3157F, 0.7499F));
/* 126 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 131 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 132 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 133 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 134 */     this.right_arm2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 135 */     this.right_arm3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 136 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 137 */     this.left_arm2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 138 */     this.left_arm3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 142 */     this.head.f_104204_ = netHeadYaw / 57.295776F;
/* 143 */     this.head.f_104203_ = headPitch / 57.295776F;
/* 144 */     this.right_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 145 */     this.left_arm3.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 146 */     this.left_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 147 */     this.left_arm2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 148 */     this.right_arm2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 149 */     this.right_arm3.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcockroach_warm.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */