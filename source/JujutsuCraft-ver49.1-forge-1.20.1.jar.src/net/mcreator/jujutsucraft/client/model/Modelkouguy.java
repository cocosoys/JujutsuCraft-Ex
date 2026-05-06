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
/*     */ public class Modelkouguy<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelkouguy"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart left_arm1;
/*     */   public final ModelPart left_arm2;
/*     */   public final ModelPart right_arm1;
/*     */   public final ModelPart right_arm2;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart left_leg;
/*     */   
/*     */   public Modelkouguy(ModelPart root) {
/*  36 */     this.head = root.m_171324_("head");
/*  37 */     this.body = root.m_171324_("body");
/*  38 */     this.left_arm1 = root.m_171324_("left_arm1");
/*  39 */     this.left_arm2 = root.m_171324_("left_arm2");
/*  40 */     this.right_arm1 = root.m_171324_("right_arm1");
/*  41 */     this.right_arm2 = root.m_171324_("right_arm2");
/*  42 */     this.right_leg = root.m_171324_("right_leg");
/*  43 */     this.left_leg = root.m_171324_("left_leg");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  47 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  48 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  49 */     PartDefinition head = partdefinition.m_171599_("head", 
/*  50 */         CubeListBuilder.m_171558_().m_171514_(48, 49).m_171488_(-2.0172F, -2.9573F, -2.8452F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.12F)).m_171514_(49, 32).m_171488_(-2.0172F, -4.1173F, -2.8452F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
/*  51 */         .m_171514_(60, 1).m_171488_(-1.4572F, -3.5973F, -3.0852F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.04F)).m_171514_(23, 9).m_171488_(-1.0172F, -0.2773F, -2.8452F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.08F)), 
/*  52 */         PartPose.m_171419_(-0.0028F, -2.2427F, -4.1548F));
/*  53 */     PartDefinition head_r1 = head.m_171599_("head_r1", 
/*  54 */         CubeListBuilder.m_171558_().m_171514_(115, 8).m_171488_(1.12F, -3.5583F, -3.96F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F)).m_171514_(114, 16).m_171488_(1.12F, -2.1583F, -3.96F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.12F)), 
/*  55 */         PartPose.m_171423_(-0.3772F, -0.3573F, 0.7948F, 0.0F, 0.0873F, -0.0436F));
/*  56 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(115, 8).m_171480_().m_171488_(-3.12F, -3.5583F, -3.96F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F)).m_171555_(false).m_171514_(114, 16).m_171480_()
/*  57 */         .m_171488_(-3.12F, -2.1583F, -3.96F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.12F)).m_171555_(false), PartPose.m_171423_(0.3828F, -0.3573F, 0.7948F, 0.0F, -0.0873F, 0.0436F));
/*  58 */     PartDefinition head_r3 = head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(10, 65).m_171488_(-1.92F, -0.8F, -0.52F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F)), 
/*  59 */         PartPose.m_171423_(0.4628F, -3.3573F, -2.8852F, -0.0436F, 0.0F, 0.0F));
/*  60 */     PartDefinition head_r4 = head.m_171599_("head_r4", 
/*  61 */         CubeListBuilder.m_171558_().m_171514_(78, 53).m_171488_(-1.92F, -0.8F, -0.52F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).m_171514_(0, 37).m_171488_(-1.92F, 0.2F, -0.44F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.08F)), 
/*  62 */         PartPose.m_171423_(0.4628F, -1.0271F, -2.926F, 0.0873F, 0.0F, 0.0F));
/*  63 */     PartDefinition head_r5 = head.m_171599_("head_r5", CubeListBuilder.m_171558_().m_171514_(23, 14).m_171488_(-1.4F, -2.4F, 0.08F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.32F)), 
/*  64 */         PartPose.m_171423_(1.7564F, -4.0107F, -2.9252F, 0.0F, 0.0F, 0.2182F));
/*  65 */     PartDefinition head_r6 = head.m_171599_("head_r6", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(-1.4F, -2.4F, 0.08F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.36F)), 
/*  66 */         PartPose.m_171423_(2.2135F, -5.9311F, -2.9252F, 0.0F, 0.0F, 0.5672F));
/*  67 */     PartDefinition head_r7 = head.m_171599_("head_r7", CubeListBuilder.m_171558_().m_171514_(23, 14).m_171488_(0.4F, -2.4F, 0.08F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.32F)), 
/*  68 */         PartPose.m_171423_(-1.7507F, -4.0107F, -2.9252F, 0.0F, 0.0F, -0.2182F));
/*  69 */     PartDefinition head_r8 = head.m_171599_("head_r8", CubeListBuilder.m_171558_().m_171514_(0, 27).m_171488_(0.4F, -2.4F, 0.08F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.36F)), 
/*  70 */         PartPose.m_171423_(-2.2078F, -5.9311F, -2.9252F, 0.0F, 0.0F, -0.5672F));
/*  71 */     PartDefinition head_r9 = head.m_171599_("head_r9", CubeListBuilder.m_171558_().m_171514_(84, 89).m_171488_(0.1756F, -1.9529F, -3.76F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.08F)), 
/*  72 */         PartPose.m_171423_(0.5903F, 3.2017F, 1.1548F, 0.0F, 0.0F, 0.0873F));
/*  73 */     PartDefinition head_r10 = head.m_171599_("head_r10", CubeListBuilder.m_171558_().m_171514_(21, 0).m_171488_(-3.36F, 0.76F, -0.68F, 3.0F, 0.0F, 2.0F, new CubeDeformation(0.56F)), 
/*  74 */         PartPose.m_171423_(-0.3365F, 1.9227F, -2.2852F, 1.5708F, 1.0908F, 1.5708F));
/*  75 */     PartDefinition head_r11 = head.m_171599_("head_r11", CubeListBuilder.m_171558_().m_171514_(23, 2).m_171488_(-3.12F, -3.36F, -0.68F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.52F)), 
/*  76 */         PartPose.m_171423_(-0.3365F, 1.9227F, -2.2852F, -1.5708F, 1.5272F, -1.5708F));
/*  77 */     PartDefinition head_r12 = head.m_171599_("head_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.48F, 0.76F, 0.2F, 0.0F, 0.0F, 1.0F, new CubeDeformation(0.56F)), 
/*  78 */         PartPose.m_171423_(-0.3365F, 1.9227F, -2.2852F, 0.7696F, 0.8452F, 0.6272F));
/*  79 */     PartDefinition head_r13 = head.m_171599_("head_r13", CubeListBuilder.m_171558_().m_171514_(116, 16).m_171488_(0.72F, -0.32F, -0.12F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.08F)), 
/*  80 */         PartPose.m_171423_(-0.7765F, 2.0252F, -3.0887F, 0.48F, 0.0F, 0.0F));
/*  81 */     PartDefinition head_r14 = head.m_171599_("head_r14", 
/*  82 */         CubeListBuilder.m_171558_().m_171514_(115, 8).m_171488_(0.32F, -0.24F, 1.04F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.16F)).m_171514_(115, 8).m_171488_(0.32F, -0.24F, 0.52F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.16F)), 
/*  83 */         PartPose.m_171423_(-0.0165F, 1.7851F, -2.6274F, 0.2863F, 1.0509F, 0.041F));
/*  84 */     PartDefinition head_r15 = head.m_171599_("head_r15", 
/*  85 */         CubeListBuilder.m_171558_().m_171514_(115, 8).m_171488_(0.32F, -0.24F, 1.04F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.16F)).m_171514_(115, 8).m_171488_(0.28F, -0.24F, 0.92F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.16F)), 
/*  86 */         PartPose.m_171423_(-0.7765F, 2.0252F, -3.0887F, 0.2863F, 1.0509F, 0.041F));
/*  87 */     PartDefinition head_r16 = head.m_171599_("head_r16", 
/*  88 */         CubeListBuilder.m_171558_().m_171514_(115, 8).m_171488_(-0.32F, -0.24F, 1.04F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.16F)).m_171514_(115, 8).m_171488_(-0.32F, -0.24F, 0.52F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.16F)), 
/*  89 */         PartPose.m_171423_(-0.0978F, 1.7851F, -2.6274F, 0.2863F, -1.0509F, -0.041F));
/*  90 */     PartDefinition head_r17 = head.m_171599_("head_r17", 
/*  91 */         CubeListBuilder.m_171558_().m_171514_(115, 8).m_171488_(-0.32F, -0.24F, 1.04F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.16F)).m_171514_(115, 8).m_171488_(-0.28F, -0.24F, 0.92F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.16F)), 
/*  92 */         PartPose.m_171423_(0.6622F, 2.0252F, -3.0887F, 0.2863F, -1.0509F, -0.041F));
/*  93 */     PartDefinition head_r18 = head.m_171599_("head_r18", 
/*  94 */         CubeListBuilder.m_171558_().m_171514_(115, 8).m_171488_(-2.9078F, -26.7286F, -3.518F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.12F)).m_171514_(115, 8).m_171488_(-2.9078F, -26.8886F, -4.038F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.12F)), 
/*  95 */         PartPose.m_171423_(-0.0165F, 26.9061F, 4.9117F, 0.4839F, 0.9192F, 0.6119F));
/*  96 */     PartDefinition head_r19 = head.m_171599_("head_r19", 
/*  97 */         CubeListBuilder.m_171558_().m_171514_(115, 8).m_171488_(-2.9078F, -27.2486F, -3.518F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.12F)).m_171514_(115, 8).m_171488_(-2.9478F, -26.8886F, -3.638F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.12F)), 
/*  98 */         PartPose.m_171423_(-0.7765F, 27.0624F, 4.4158F, 0.4839F, 0.9192F, 0.6119F));
/*  99 */     PartDefinition head_r20 = head.m_171599_("head_r20", 
/* 100 */         CubeListBuilder.m_171558_().m_171514_(115, 8).m_171488_(2.9078F, -26.6486F, -3.518F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.12F)).m_171514_(115, 8).m_171488_(2.9078F, -26.8886F, -4.038F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.12F)), 
/* 101 */         PartPose.m_171423_(-0.0978F, 26.9061F, 4.9117F, 0.4839F, -0.9192F, -0.6119F));
/* 102 */     PartDefinition head_r21 = head.m_171599_("head_r21", 
/* 103 */         CubeListBuilder.m_171558_().m_171514_(115, 8).m_171488_(2.9078F, -27.2486F, -3.518F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.12F)).m_171514_(115, 8).m_171488_(2.9478F, -26.8486F, -3.638F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.12F)), 
/* 104 */         PartPose.m_171423_(0.6622F, 27.0624F, 4.4158F, 0.4839F, -0.9192F, -0.6119F));
/* 105 */     PartDefinition head_r22 = head.m_171599_("head_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.48F, 0.76F, 0.2F, 0.0F, 0.0F, 1.0F, new CubeDeformation(0.6F)), 
/* 106 */         PartPose.m_171423_(-0.263F, 2.0165F, -2.5521F, 0.7696F, 0.8452F, 0.6272F));
/* 107 */     PartDefinition head_r23 = head.m_171599_("head_r23", CubeListBuilder.m_171558_().m_171514_(56, 57).m_171488_(-0.48F, 0.76F, 0.2F, 0.0F, 0.0F, 1.0F, new CubeDeformation(0.6F)), 
/* 108 */         PartPose.m_171423_(0.2228F, 2.0165F, -2.5521F, 0.7696F, -0.8452F, -0.6272F));
/* 109 */     PartDefinition head_r24 = head.m_171599_("head_r24", CubeListBuilder.m_171558_().m_171514_(27, 16).m_171488_(-5.32F, -14.68F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.04F)), 
/* 110 */         PartPose.m_171423_(0.4628F, 14.5627F, 1.4348F, 0.0F, 0.0F, 0.2182F));
/* 111 */     PartDefinition head_r25 = head.m_171599_("head_r25", CubeListBuilder.m_171558_().m_171514_(91, 2).m_171488_(-1.0956F, 0.6471F, -4.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 112 */         PartPose.m_171423_(-1.3772F, -0.6773F, 1.4348F, 0.0114F, -0.0865F, -0.1314F));
/* 113 */     PartDefinition head_r26 = head.m_171599_("head_r26", CubeListBuilder.m_171558_().m_171514_(73, 89).m_171488_(-0.8556F, -0.5129F, -4.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.04F)), 
/* 114 */         PartPose.m_171423_(-1.3772F, -0.6773F, 1.4348F, -0.0076F, -0.0869F, 0.0876F));
/* 115 */     PartDefinition head_r27 = head.m_171599_("head_r27", CubeListBuilder.m_171558_().m_171514_(87, 23).m_171488_(0.0956F, 0.6471F, -4.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 116 */         PartPose.m_171423_(1.4228F, -0.6773F, 1.4348F, 0.0114F, 0.0865F, 0.1314F));
/* 117 */     PartDefinition head_r28 = head.m_171599_("head_r28", CubeListBuilder.m_171558_().m_171514_(26, 33).m_171488_(-0.1444F, -0.5129F, -4.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.04F)), 
/* 118 */         PartPose.m_171423_(1.4228F, -0.6773F, 1.4348F, -0.0076F, 0.0869F, -0.0876F));
/* 119 */     PartDefinition head_r29 = head.m_171599_("head_r29", CubeListBuilder.m_171558_().m_171514_(89, 18).m_171488_(-0.0644F, -0.3529F, -4.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.04F)), 
/* 120 */         PartPose.m_171423_(0.9428F, -0.6773F, 1.4348F, 0.0F, 0.0F, -0.0873F));
/* 121 */     PartDefinition head_r30 = head.m_171599_("head_r30", CubeListBuilder.m_171558_().m_171514_(61, 90).m_171488_(-1.1756F, -1.3929F, -4.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.08F)), 
/* 122 */         PartPose.m_171423_(-0.6247F, 2.0817F, 1.4348F, 0.0F, 0.0F, -0.0873F));
/* 123 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.32F, 24.0F, 0.0F));
/* 124 */     PartDefinition body_r1 = body.m_171599_("body_r1", CubeListBuilder.m_171558_().m_171514_(46, 5).m_171488_(-2.48F, -18.64F, -4.0F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.08F)), 
/* 125 */         PartPose.m_171423_(-1.32F, -10.56F, 4.32F, 0.2618F, 0.0F, 0.0F));
/* 126 */     PartDefinition body_r2 = body.m_171599_("body_r2", CubeListBuilder.m_171558_().m_171514_(52, 57).m_171488_(-2.48F, -18.08F, -8.84F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 127 */         PartPose.m_171423_(-1.32F, -10.56F, 4.32F, -0.0436F, 0.0F, 0.0F));
/* 128 */     PartDefinition body_r3 = body.m_171599_("body_r3", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-3.0F, -18.64F, -1.0F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.24F)), 
/* 129 */         PartPose.m_171423_(-1.32F, -8.7356F, -6.6074F, -0.3054F, 0.0F, 0.0F));
/* 130 */     PartDefinition body_r4 = body.m_171599_("body_r4", CubeListBuilder.m_171558_().m_171514_(43, 16).m_171488_(-3.0F, -18.64F, -2.0F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.4F)), 
/* 131 */         PartPose.m_171423_(-1.32F, -13.2267F, -12.7324F, -0.9599F, 0.0F, 0.0F));
/* 132 */     PartDefinition body_r5 = body.m_171599_("body_r5", 
/* 133 */         CubeListBuilder.m_171558_().m_171514_(23, 0).m_171488_(-3.0F, -18.64F, -2.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.64F)).m_171514_(0, 0).m_171488_(-3.0F, -17.48F, -6.0F, 6.0F, 3.0F, 11.0F, new CubeDeformation(0.6F)), 
/* 134 */         PartPose.m_171423_(-1.32F, -14.5826F, -13.3647F, -1.309F, 0.0F, 0.0F));
/* 135 */     PartDefinition body_r6 = body.m_171599_("body_r6", 
/* 136 */         CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-3.0F, -18.64F, -2.0F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.48F)).m_171514_(33, 36).m_171488_(-3.0F, -17.76F, -0.84F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.36F)), 
/* 137 */         PartPose.m_171423_(-1.32F, -21.3797F, -11.8911F, -2.0508F, 0.0F, 0.0F));
/* 138 */     PartDefinition body_r7 = body.m_171599_("body_r7", CubeListBuilder.m_171558_().m_171514_(59, 13).m_171488_(-2.0F, -18.64F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.4F)).m_171514_(10, 59)
/* 139 */         .m_171488_(-2.0F, -18.64F, -0.76F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.2F)).m_171514_(61, 77).m_171488_(-0.88F, -18.64F, 0.52F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 140 */         PartPose.m_171423_(-1.32F, -28.024F, -3.6126F, -2.8798F, 0.0F, 0.0F));
/* 141 */     PartDefinition body_r8 = body.m_171599_("body_r8", CubeListBuilder.m_171558_().m_171514_(64, 9).m_171488_(-2.48F, -18.64F, -4.0F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.16F)), 
/* 142 */         PartPose.m_171423_(-1.32F, -9.8424F, -8.105F, -0.5672F, 0.0F, 0.0F));
/* 143 */     PartDefinition body_r9 = body.m_171599_("body_r9", CubeListBuilder.m_171558_().m_171514_(11, 115).m_171488_(-3.0F, -18.64F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.68F)), 
/* 144 */         PartPose.m_171423_(-1.32F, -8.7356F, -4.2474F, -0.3054F, 0.0F, 0.0F));
/* 145 */     PartDefinition body_r10 = body.m_171599_("body_r10", CubeListBuilder.m_171558_().m_171514_(11, 115).m_171488_(-3.0F, -18.64F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.64F)), 
/* 146 */         PartPose.m_171423_(-1.32F, -13.2267F, -10.3724F, -0.9599F, 0.0F, 0.0F));
/* 147 */     PartDefinition body_r11 = body.m_171599_("body_r11", CubeListBuilder.m_171558_().m_171514_(73, 104).m_171488_(0.0F, -19.96F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.64F)), 
/* 148 */         PartPose.m_171423_(-2.6176F, -13.2011F, -10.2913F, -0.9624F, 0.1248F, -0.0396F));
/* 149 */     PartDefinition body_r12 = body.m_171599_("body_r12", CubeListBuilder.m_171558_().m_171514_(73, 104).m_171488_(0.0F, -19.96F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.6F)), 
/* 150 */         PartPose.m_171423_(-2.312F, -11.7683F, -8.3088F, -1.3987F, 0.1248F, -0.0396F));
/* 151 */     PartDefinition body_r13 = body.m_171599_("body_r13", CubeListBuilder.m_171558_().m_171514_(73, 104).m_171480_().m_171488_(-3.0F, -19.96F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.64F)).m_171555_(false), 
/* 152 */         PartPose.m_171423_(-1.0224F, -13.2011F, -10.2913F, -0.9624F, -0.1248F, 0.0396F));
/* 153 */     PartDefinition body_r14 = body.m_171599_("body_r14", CubeListBuilder.m_171558_().m_171514_(73, 104).m_171480_().m_171488_(-3.0F, -19.96F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.6F)).m_171555_(false), 
/* 154 */         PartPose.m_171423_(-1.328F, -11.7683F, -8.3088F, -1.3987F, -0.1248F, 0.0396F));
/* 155 */     PartDefinition body_r15 = body.m_171599_("body_r15", CubeListBuilder.m_171558_().m_171514_(73, 104).m_171480_().m_171488_(-0.16F, -21.0F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.6F)).m_171555_(false), 
/* 156 */         PartPose.m_171423_(-1.328F, -11.7683F, -8.3088F, -1.3935F, -0.1172F, -0.0037F));
/* 157 */     PartDefinition body_r16 = body.m_171599_("body_r16", CubeListBuilder.m_171558_().m_171514_(73, 104).m_171480_().m_171488_(-0.16F, -21.0F, -2.0F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.6F)).m_171555_(false), 
/* 158 */         PartPose.m_171423_(-1.0987F, -13.7224F, -10.318F, -1.0008F, -0.1172F, -0.0037F));
/* 159 */     PartDefinition body_r17 = body.m_171599_("body_r17", CubeListBuilder.m_171558_().m_171514_(11, 115).m_171488_(-3.0F, -18.64F, -2.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.88F)), 
/* 160 */         PartPose.m_171423_(-1.32F, -14.5826F, -11.0047F, -1.309F, 0.0F, 0.0F));
/* 161 */     PartDefinition body_r18 = body.m_171599_("body_r18", CubeListBuilder.m_171558_().m_171514_(11, 115).m_171488_(-3.0F, -18.64F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.72F)), 
/* 162 */         PartPose.m_171423_(-1.32F, -21.3797F, -9.5311F, -2.0508F, 0.0F, 0.0F));
/* 163 */     PartDefinition body_r19 = body.m_171599_("body_r19", CubeListBuilder.m_171558_().m_171514_(11, 115).m_171488_(-2.0F, -18.64F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.64F)).m_171514_(11, 115)
/* 164 */         .m_171488_(-2.0F, -18.64F, -0.76F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.44F)).m_171514_(11, 115).m_171488_(-0.88F, -18.64F, 0.52F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.24F)), 
/* 165 */         PartPose.m_171423_(-1.32F, -28.024F, -1.2526F, -2.8798F, 0.0F, 0.0F));
/* 166 */     PartDefinition left_arm1 = partdefinition.m_171599_("left_arm1", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.36F, -1.839F, 0.2995F));
/* 167 */     PartDefinition left_arm1_r1 = left_arm1.m_171599_("left_arm1_r1", 
/* 168 */         CubeListBuilder.m_171558_().m_171514_(38, 57).m_171488_(4.0F, -8.16F, -4.2F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.84F)).m_171514_(18, 77).m_171488_(4.0F, -6.0F, -3.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.64F)).m_171514_(29, 73)
/* 169 */         .m_171488_(4.0F, -4.4F, -3.8F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.32F)).m_171514_(74, 0).m_171488_(4.0F, -3.08F, -3.8F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.08F)), 
/* 170 */         PartPose.m_171423_(-6.0F, 7.0F, -2.0F, 1.3963F, 0.0F, 0.0F));
/* 171 */     PartDefinition left_arm1_r2 = left_arm1.m_171599_("left_arm1_r2", CubeListBuilder.m_171558_().m_171514_(62, 63).m_171488_(4.0F, -6.12F, 2.08F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.12F)), 
/* 172 */         PartPose.m_171423_(-6.0F, 7.0F, -2.0F, 2.2689F, 0.0F, 0.0F));
/* 173 */     PartDefinition left_arm1_r3 = left_arm1.m_171599_("left_arm1_r3", CubeListBuilder.m_171558_().m_171514_(48, 63).m_171488_(4.0F, -6.12F, 2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.16F)), 
/* 174 */         PartPose.m_171423_(-4.0967F, 7.3257F, -1.7267F, 2.221F, 0.2751F, -0.3431F));
/* 175 */     PartDefinition left_arm1_r4 = left_arm1.m_171599_("left_arm1_r4", CubeListBuilder.m_171558_().m_171514_(89, 10).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 176 */         PartPose.m_171423_(-6.0F, 6.6832F, -8.545F, 1.3963F, 0.0F, 0.0F));
/* 177 */     PartDefinition left_arm1_r5 = left_arm1.m_171599_("left_arm1_r5", CubeListBuilder.m_171558_().m_171514_(56, 88).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 178 */         PartPose.m_171423_(-4.5167F, 6.9945F, -6.7796F, 1.3521F, 0.6429F, -0.1325F));
/* 179 */     PartDefinition left_arm1_r6 = left_arm1.m_171599_("left_arm1_r6", CubeListBuilder.m_171558_().m_171514_(88, 48).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 180 */         PartPose.m_171423_(-6.0F, 7.2993F, -8.8354F, 1.3963F, 0.0F, 0.0F));
/* 181 */     PartDefinition left_arm1_r7 = left_arm1.m_171599_("left_arm1_r7", CubeListBuilder.m_171558_().m_171514_(48, 88).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 182 */         PartPose.m_171423_(-4.5167F, 7.6106F, -7.07F, 1.3521F, 0.6429F, -0.1325F));
/* 183 */     PartDefinition left_arm1_r8 = left_arm1.m_171599_("left_arm1_r8", CubeListBuilder.m_171558_().m_171514_(40, 88).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 184 */         PartPose.m_171423_(-6.0F, 8.1031F, -8.7443F, 1.3963F, 0.0F, 0.0F));
/* 185 */     PartDefinition left_arm1_r9 = left_arm1.m_171599_("left_arm1_r9", CubeListBuilder.m_171558_().m_171514_(32, 88).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 186 */         PartPose.m_171423_(-4.5167F, 8.4144F, -6.9788F, 1.3521F, 0.6429F, -0.1325F));
/* 187 */     PartDefinition left_arm1_r10 = left_arm1.m_171599_("left_arm1_r10", CubeListBuilder.m_171558_().m_171514_(24, 88).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.76F)), 
/* 188 */         PartPose.m_171423_(-6.0F, 8.4351F, -8.8488F, 1.5708F, 0.0F, 0.0F));
/* 189 */     PartDefinition left_arm1_r11 = left_arm1.m_171599_("left_arm1_r11", CubeListBuilder.m_171558_().m_171514_(16, 88).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.76F)), 
/* 190 */         PartPose.m_171423_(-4.5167F, 8.4351F, -7.0561F, 1.5708F, 0.6545F, 0.0F));
/* 191 */     PartDefinition left_arm1_r12 = left_arm1.m_171599_("left_arm1_r12", CubeListBuilder.m_171558_().m_171514_(32, 26).m_171488_(4.0F, -2.08F, -8.04F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.04F)), 
/* 192 */         PartPose.m_171423_(-6.0F, 1.4285F, 1.35F, 1.0908F, 0.0F, 0.0F));
/* 193 */     PartDefinition left_arm1_r13 = left_arm1.m_171599_("left_arm1_r13", CubeListBuilder.m_171558_().m_171514_(74, 74).m_171488_(4.0F, -2.64F, -2.28F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.04F)), 
/* 194 */         PartPose.m_171423_(-6.0F, 1.4285F, 1.35F, 0.2618F, 0.0F, 0.0F));
/* 195 */     PartDefinition left_arm2 = partdefinition.m_171599_("left_arm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.1969F, 1.9839F, 3.0335F));
/* 196 */     PartDefinition left_arm2_r1 = left_arm2.m_171599_("left_arm2_r1", 
/* 197 */         CubeListBuilder.m_171558_().m_171514_(72, 40).m_171488_(4.0F, -3.08F, -3.8F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.08F)).m_171514_(72, 31).m_171488_(4.0F, -4.4F, -3.8F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.32F)).m_171514_(0, 54)
/* 198 */         .m_171488_(4.0F, -8.16F, -4.2F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.84F)).m_171514_(77, 10).m_171488_(4.0F, -6.0F, -3.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.64F)), 
/* 199 */         PartPose.m_171423_(-3.0F, 8.0F, -4.0F, 2.6425F, 0.0992F, -0.3806F));
/* 200 */     PartDefinition left_arm2_r2 = left_arm2.m_171599_("left_arm2_r2", CubeListBuilder.m_171558_().m_171514_(62, 44).m_171488_(4.0F, -6.12F, 2.08F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.12F)), 
/* 201 */         PartPose.m_171423_(-3.0F, 8.0F, -4.0F, -2.768F, 0.0992F, -0.3806F));
/* 202 */     PartDefinition left_arm2_r3 = left_arm2.m_171599_("left_arm2_r3", CubeListBuilder.m_171558_().m_171514_(8, 88).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 203 */         PartPose.m_171423_(-0.9527F, 13.7535F, -6.3757F, 2.6425F, 0.0992F, -0.3806F));
/* 204 */     PartDefinition left_arm2_r4 = left_arm2.m_171599_("left_arm2_r4", CubeListBuilder.m_171558_().m_171514_(0, 88).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 205 */         PartPose.m_171423_(-0.0882F, 11.7122F, -5.6688F, 2.793F, 0.3774F, 0.232F));
/* 206 */     PartDefinition left_arm2_r5 = left_arm2.m_171599_("left_arm2_r5", CubeListBuilder.m_171558_().m_171514_(87, 84).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 207 */         PartPose.m_171423_(-0.7323F, 14.1734F, -5.8867F, 2.6425F, 0.0992F, -0.3806F));
/* 208 */     PartDefinition left_arm2_r6 = left_arm2.m_171599_("left_arm2_r6", CubeListBuilder.m_171558_().m_171514_(87, 77).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 209 */         PartPose.m_171423_(0.1323F, 12.1321F, -5.1798F, 2.793F, 0.3774F, 0.232F));
/* 210 */     PartDefinition left_arm2_r7 = left_arm2.m_171599_("left_arm2_r7", CubeListBuilder.m_171558_().m_171514_(68, 87).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 211 */         PartPose.m_171423_(-0.5964F, 14.3021F, -5.0997F, 2.6425F, 0.0992F, -0.3806F));
/* 212 */     PartDefinition left_arm2_r8 = left_arm2.m_171599_("left_arm2_r8", CubeListBuilder.m_171558_().m_171514_(87, 34).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)), 
/* 213 */         PartPose.m_171423_(0.2681F, 12.2608F, -4.3928F, 2.793F, 0.3774F, 0.232F));
/* 214 */     PartDefinition left_arm2_r9 = left_arm2.m_171599_("left_arm2_r9", CubeListBuilder.m_171558_().m_171514_(79, 86).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.76F)), 
/* 215 */         PartPose.m_171423_(-0.4944F, 14.482F, -4.8197F, 2.817F, 0.0992F, -0.3806F));
/* 216 */     PartDefinition left_arm2_r10 = left_arm2.m_171599_("left_arm2_r10", CubeListBuilder.m_171558_().m_171514_(86, 56).m_171488_(4.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.76F)), 
/* 217 */         PartPose.m_171423_(0.2973F, 12.3351F, -4.3978F, 2.9413F, 0.2752F, 0.2623F));
/* 218 */     PartDefinition left_arm2_r11 = left_arm2.m_171599_("left_arm2_r11", CubeListBuilder.m_171558_().m_171514_(0, 62).m_171488_(4.0F, -6.12F, 2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.16F)), 
/* 219 */         PartPose.m_171423_(-1.2628F, 7.1378F, -3.7946F, -2.7144F, 0.5021F, -0.2037F));
/* 220 */     PartDefinition left_arm2_r12 = left_arm2.m_171599_("left_arm2_r12", CubeListBuilder.m_171558_().m_171514_(13, 31).m_171488_(4.0F, -2.08F, -8.04F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.04F)), 
/* 221 */         PartPose.m_171423_(-4.0694F, 3.8295F, 1.5888F, 1.0717F, 0.0992F, -0.3806F));
/* 222 */     PartDefinition left_arm2_r13 = left_arm2.m_171599_("left_arm2_r13", CubeListBuilder.m_171558_().m_171514_(9, 73).m_171488_(4.0F, -2.64F, -2.28F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.24F)), 
/* 223 */         PartPose.m_171423_(-4.0694F, 3.8295F, 1.5888F, 0.2427F, 0.0992F, -0.3806F));
/* 224 */     PartDefinition right_arm1 = partdefinition.m_171599_("right_arm1", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.36F, -1.839F, 0.2995F));
/* 225 */     PartDefinition right_arm1_r1 = right_arm1.m_171599_("right_arm1_r1", 
/* 226 */         CubeListBuilder.m_171558_().m_171514_(38, 57).m_171480_().m_171488_(-7.0F, -8.16F, -4.2F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.84F)).m_171555_(false).m_171514_(18, 77).m_171480_()
/* 227 */         .m_171488_(-7.0F, -6.0F, -3.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.64F)).m_171555_(false).m_171514_(29, 73).m_171480_().m_171488_(-7.0F, -4.4F, -3.8F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.32F)).m_171555_(false).m_171514_(74, 0)
/* 228 */         .m_171480_().m_171488_(-7.0F, -3.08F, -3.8F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.08F)).m_171555_(false), 
/* 229 */         PartPose.m_171423_(6.0F, 7.0F, -2.0F, 1.3963F, 0.0F, 0.0F));
/* 230 */     PartDefinition right_arm1_r2 = right_arm1.m_171599_("right_arm1_r2", CubeListBuilder.m_171558_().m_171514_(62, 63).m_171480_().m_171488_(-7.0F, -6.12F, 2.08F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.12F)).m_171555_(false), 
/* 231 */         PartPose.m_171423_(6.0F, 7.0F, -2.0F, 2.2689F, 0.0F, 0.0F));
/* 232 */     PartDefinition right_arm1_r3 = right_arm1.m_171599_("right_arm1_r3", CubeListBuilder.m_171558_().m_171514_(48, 63).m_171480_().m_171488_(-7.0F, -6.12F, 2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.16F)).m_171555_(false), 
/* 233 */         PartPose.m_171423_(4.0967F, 7.3257F, -1.7267F, 2.221F, -0.2751F, 0.3431F));
/* 234 */     PartDefinition right_arm1_r4 = right_arm1.m_171599_("right_arm1_r4", CubeListBuilder.m_171558_().m_171514_(89, 10).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 235 */         PartPose.m_171423_(6.0F, 6.6832F, -8.545F, 1.3963F, 0.0F, 0.0F));
/* 236 */     PartDefinition right_arm1_r5 = right_arm1.m_171599_("right_arm1_r5", CubeListBuilder.m_171558_().m_171514_(56, 88).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 237 */         PartPose.m_171423_(4.5167F, 6.9945F, -6.7796F, 1.3521F, -0.6429F, 0.1325F));
/* 238 */     PartDefinition right_arm1_r6 = right_arm1.m_171599_("right_arm1_r6", CubeListBuilder.m_171558_().m_171514_(88, 48).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 239 */         PartPose.m_171423_(6.0F, 7.2993F, -8.8354F, 1.3963F, 0.0F, 0.0F));
/* 240 */     PartDefinition right_arm1_r7 = right_arm1.m_171599_("right_arm1_r7", CubeListBuilder.m_171558_().m_171514_(48, 88).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 241 */         PartPose.m_171423_(4.5167F, 7.6106F, -7.07F, 1.3521F, -0.6429F, 0.1325F));
/* 242 */     PartDefinition right_arm1_r8 = right_arm1.m_171599_("right_arm1_r8", CubeListBuilder.m_171558_().m_171514_(40, 88).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 243 */         PartPose.m_171423_(6.0F, 8.1031F, -8.7443F, 1.3963F, 0.0F, 0.0F));
/* 244 */     PartDefinition right_arm1_r9 = right_arm1.m_171599_("right_arm1_r9", CubeListBuilder.m_171558_().m_171514_(32, 88).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 245 */         PartPose.m_171423_(4.5167F, 8.4144F, -6.9788F, 1.3521F, -0.6429F, 0.1325F));
/* 246 */     PartDefinition right_arm1_r10 = right_arm1.m_171599_("right_arm1_r10", CubeListBuilder.m_171558_().m_171514_(24, 88).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.76F)).m_171555_(false), 
/* 247 */         PartPose.m_171423_(6.0F, 8.4351F, -8.8488F, 1.5708F, 0.0F, 0.0F));
/* 248 */     PartDefinition right_arm1_r11 = right_arm1.m_171599_("right_arm1_r11", CubeListBuilder.m_171558_().m_171514_(16, 88).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.76F)).m_171555_(false), 
/* 249 */         PartPose.m_171423_(4.5167F, 8.4351F, -7.0561F, 1.5708F, -0.6545F, 0.0F));
/* 250 */     PartDefinition right_arm1_r12 = right_arm1.m_171599_("right_arm1_r12", CubeListBuilder.m_171558_().m_171514_(32, 26).m_171480_().m_171488_(-7.0F, -2.08F, -8.04F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.04F)).m_171555_(false), 
/* 251 */         PartPose.m_171423_(6.0F, 1.4285F, 1.35F, 1.0908F, 0.0F, 0.0F));
/* 252 */     PartDefinition right_arm1_r13 = right_arm1.m_171599_("right_arm1_r13", CubeListBuilder.m_171558_().m_171514_(74, 74).m_171480_().m_171488_(-7.0F, -2.64F, -2.28F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.04F)).m_171555_(false), 
/* 253 */         PartPose.m_171423_(6.0F, 1.4285F, 1.35F, 0.2618F, 0.0F, 0.0F));
/* 254 */     PartDefinition right_arm2 = partdefinition.m_171599_("right_arm2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.1969F, 1.9839F, 3.0335F));
/* 255 */     PartDefinition right_arm2_r1 = right_arm2.m_171599_("right_arm2_r1", 
/* 256 */         CubeListBuilder.m_171558_().m_171514_(72, 40).m_171480_().m_171488_(-7.0F, -3.08F, -3.8F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.08F)).m_171555_(false).m_171514_(72, 31).m_171480_()
/* 257 */         .m_171488_(-7.0F, -4.4F, -3.8F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.32F)).m_171555_(false).m_171514_(0, 54).m_171480_().m_171488_(-7.0F, -8.16F, -4.2F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.84F)).m_171555_(false).m_171514_(77, 10)
/* 258 */         .m_171480_().m_171488_(-7.0F, -6.0F, -3.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.64F)).m_171555_(false), 
/* 259 */         PartPose.m_171423_(3.0F, 8.0F, -4.0F, 2.6425F, -0.0992F, 0.3806F));
/* 260 */     PartDefinition right_arm2_r2 = right_arm2.m_171599_("right_arm2_r2", CubeListBuilder.m_171558_().m_171514_(62, 44).m_171480_().m_171488_(-7.0F, -6.12F, 2.08F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.12F)).m_171555_(false), 
/* 261 */         PartPose.m_171423_(3.0F, 8.0F, -4.0F, -2.768F, -0.0992F, 0.3806F));
/* 262 */     PartDefinition right_arm2_r3 = right_arm2.m_171599_("right_arm2_r3", CubeListBuilder.m_171558_().m_171514_(8, 88).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 263 */         PartPose.m_171423_(0.9527F, 13.7535F, -6.3757F, 2.6425F, -0.0992F, 0.3806F));
/* 264 */     PartDefinition right_arm2_r4 = right_arm2.m_171599_("right_arm2_r4", CubeListBuilder.m_171558_().m_171514_(0, 88).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 265 */         PartPose.m_171423_(0.0882F, 11.7122F, -5.6688F, 2.793F, -0.3774F, -0.232F));
/* 266 */     PartDefinition right_arm2_r5 = right_arm2.m_171599_("right_arm2_r5", CubeListBuilder.m_171558_().m_171514_(87, 84).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 267 */         PartPose.m_171423_(0.7323F, 14.1734F, -5.8867F, 2.6425F, -0.0992F, 0.3806F));
/* 268 */     PartDefinition right_arm2_r6 = right_arm2.m_171599_("right_arm2_r6", CubeListBuilder.m_171558_().m_171514_(87, 77).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 269 */         PartPose.m_171423_(-0.1323F, 12.1321F, -5.1798F, 2.793F, -0.3774F, -0.232F));
/* 270 */     PartDefinition right_arm2_r7 = right_arm2.m_171599_("right_arm2_r7", CubeListBuilder.m_171558_().m_171514_(68, 87).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 271 */         PartPose.m_171423_(0.5964F, 14.3021F, -5.0997F, 2.6425F, -0.0992F, 0.3806F));
/* 272 */     PartDefinition right_arm2_r8 = right_arm2.m_171599_("right_arm2_r8", CubeListBuilder.m_171558_().m_171514_(87, 34).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.72F)).m_171555_(false), 
/* 273 */         PartPose.m_171423_(-0.2681F, 12.2608F, -4.3928F, 2.793F, -0.3774F, -0.232F));
/* 274 */     PartDefinition right_arm2_r9 = right_arm2.m_171599_("right_arm2_r9", CubeListBuilder.m_171558_().m_171514_(79, 86).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.76F)).m_171555_(false), 
/* 275 */         PartPose.m_171423_(0.4944F, 14.482F, -4.8197F, 2.817F, -0.0992F, 0.3806F));
/* 276 */     PartDefinition right_arm2_r10 = right_arm2.m_171599_("right_arm2_r10", CubeListBuilder.m_171558_().m_171514_(86, 56).m_171480_().m_171488_(-6.4F, -2.7885F, -1.373F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.76F)).m_171555_(false), 
/* 277 */         PartPose.m_171423_(-0.2973F, 12.3351F, -4.3978F, 2.9413F, -0.2752F, -0.2623F));
/* 278 */     PartDefinition right_arm2_r11 = right_arm2.m_171599_("right_arm2_r11", CubeListBuilder.m_171558_().m_171514_(0, 62).m_171480_().m_171488_(-7.0F, -6.12F, 2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.16F)).m_171555_(false), 
/* 279 */         PartPose.m_171423_(1.2628F, 7.1378F, -3.7946F, -2.7144F, -0.5021F, 0.2037F));
/* 280 */     PartDefinition right_arm2_r12 = right_arm2.m_171599_("right_arm2_r12", CubeListBuilder.m_171558_().m_171514_(13, 31).m_171480_().m_171488_(-7.0F, -2.08F, -8.04F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.04F)).m_171555_(false), 
/* 281 */         PartPose.m_171423_(4.0694F, 3.8295F, 1.5888F, 1.0717F, -0.0992F, 0.3806F));
/* 282 */     PartDefinition right_arm2_r13 = right_arm2.m_171599_("right_arm2_r13", CubeListBuilder.m_171558_().m_171514_(9, 73).m_171480_().m_171488_(-7.0F, -2.64F, -2.28F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.24F)).m_171555_(false), 
/* 283 */         PartPose.m_171423_(4.0694F, 3.8295F, 1.5888F, 0.2427F, -0.0992F, 0.3806F));
/* 284 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.76F, 8.911F, 3.6424F));
/* 285 */     PartDefinition right_leg_r1 = right_leg.m_171599_("right_leg_r1", CubeListBuilder.m_171558_().m_171514_(75, 58).m_171488_(-5.92F, -7.28F, -14.44F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.6F)), 
/* 286 */         PartPose.m_171423_(5.0F, 0.0F, -9.0F, 2.3562F, 0.0F, 0.0F));
/* 287 */     PartDefinition right_leg_r2 = right_leg.m_171599_("right_leg_r2", 
/* 288 */         CubeListBuilder.m_171558_().m_171514_(10, 81).m_171488_(-5.92F, -5.8F, -13.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.68F)).m_171514_(0, 0).m_171488_(-5.92F, -7.28F, -13.44F, 3.0F, 8.0F, 2.0F, new CubeDeformation(-0.52F)), 
/* 289 */         PartPose.m_171423_(5.0F, 2.1668F, -0.934F, 1.5708F, 0.0F, 0.0F));
/* 290 */     PartDefinition right_leg_r3 = right_leg.m_171599_("right_leg_r3", CubeListBuilder.m_171558_().m_171514_(81, 28).m_171488_(-5.92F, -7.28F, -13.44F, 3.0F, 4.0F, 2.0F, new CubeDeformation(-0.56F)), 
/* 291 */         PartPose.m_171423_(5.0F, 0.4902F, -6.0255F, 1.9635F, 0.0F, 0.0F));
/* 292 */     PartDefinition right_leg_r4 = right_leg.m_171599_("right_leg_r4", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171488_(-5.92F, -5.76F, -12.56F, 3.0F, 4.0F, 9.0F, new CubeDeformation(-0.48F)), 
/* 293 */         PartPose.m_171423_(5.0F, 2.1668F, -0.934F, 1.789F, 0.0F, 0.0F));
/* 294 */     PartDefinition right_leg_r5 = right_leg.m_171599_("right_leg_r5", 
/* 295 */         CubeListBuilder.m_171558_().m_171514_(37, 77).m_171488_(-5.44F, -1.68F, -6.52F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.12F)).m_171514_(20, 41).m_171488_(-5.44F, -2.68F, -5.92F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.24F)), 
/* 296 */         PartPose.m_171423_(5.0F, 2.1668F, -0.934F, 1.2217F, 0.0F, 0.0F));
/* 297 */     PartDefinition right_leg_r6 = right_leg.m_171599_("right_leg_r6", CubeListBuilder.m_171558_().m_171514_(32, 65).m_171488_(-5.64F, 7.96F, 11.2F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.64F)), 
/* 298 */         PartPose.m_171423_(5.0F, 10.762F, -15.3165F, 1.2217F, 0.0F, 0.0F));
/* 299 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.76F, 8.911F, 3.6424F));
/* 300 */     PartDefinition left_leg_r1 = left_leg.m_171599_("left_leg_r1", CubeListBuilder.m_171558_().m_171514_(75, 58).m_171480_().m_171488_(2.92F, -7.28F, -14.44F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.6F)).m_171555_(false), 
/* 301 */         PartPose.m_171423_(-5.0F, 0.0F, -9.0F, 2.3562F, 0.0F, 0.0F));
/* 302 */     PartDefinition left_leg_r2 = left_leg.m_171599_("left_leg_r2", CubeListBuilder.m_171558_().m_171514_(10, 81).m_171480_().m_171488_(2.92F, -5.8F, -13.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.68F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 303 */         .m_171488_(2.92F, -7.28F, -13.44F, 3.0F, 8.0F, 2.0F, new CubeDeformation(-0.52F)).m_171555_(false), PartPose.m_171423_(-5.0F, 2.1668F, -0.934F, 1.5708F, 0.0F, 0.0F));
/* 304 */     PartDefinition left_leg_r3 = left_leg.m_171599_("left_leg_r3", CubeListBuilder.m_171558_().m_171514_(81, 28).m_171480_().m_171488_(2.92F, -7.28F, -13.44F, 3.0F, 4.0F, 2.0F, new CubeDeformation(-0.56F)).m_171555_(false), 
/* 305 */         PartPose.m_171423_(-5.0F, 0.4902F, -6.0255F, 1.9635F, 0.0F, 0.0F));
/* 306 */     PartDefinition left_leg_r4 = left_leg.m_171599_("left_leg_r4", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171480_().m_171488_(2.92F, -5.76F, -12.56F, 3.0F, 4.0F, 9.0F, new CubeDeformation(-0.48F)).m_171555_(false), 
/* 307 */         PartPose.m_171423_(-5.0F, 2.1668F, -0.934F, 1.789F, 0.0F, 0.0F));
/* 308 */     PartDefinition left_leg_r5 = left_leg.m_171599_("left_leg_r5", CubeListBuilder.m_171558_().m_171514_(37, 77).m_171480_().m_171488_(3.44F, -1.68F, -6.52F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.12F)).m_171555_(false).m_171514_(20, 41).m_171480_()
/* 309 */         .m_171488_(3.44F, -2.68F, -5.92F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.24F)).m_171555_(false), PartPose.m_171423_(-5.0F, 2.1668F, -0.934F, 1.2217F, 0.0F, 0.0F));
/* 310 */     PartDefinition left_leg_r6 = left_leg.m_171599_("left_leg_r6", CubeListBuilder.m_171558_().m_171514_(32, 65).m_171480_().m_171488_(3.64F, 7.96F, 11.2F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.64F)).m_171555_(false), 
/* 311 */         PartPose.m_171423_(-5.0F, 10.762F, -15.3165F, 1.2217F, 0.0F, 0.0F));
/* 312 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 317 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 318 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 319 */     this.left_arm1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 320 */     this.left_arm2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 321 */     this.right_arm1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 322 */     this.right_arm2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 323 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 324 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 328 */     this.head.f_104204_ = netHeadYaw / 57.295776F;
/* 329 */     this.head.f_104203_ = headPitch / 57.295776F;
/* 330 */     this.left_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 331 */     this.left_arm2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 332 */     this.right_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 333 */     this.left_arm1.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 334 */     this.right_arm2.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 335 */     this.right_arm1.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelkouguy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */