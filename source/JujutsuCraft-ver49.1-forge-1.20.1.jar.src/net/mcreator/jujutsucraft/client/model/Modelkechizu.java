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
/*     */ public class Modelkechizu<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelkechizu"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart left_leg;
/*     */   
/*     */   public Modelkechizu(ModelPart root) {
/*  34 */     this.head = root.m_171324_("head");
/*  35 */     this.body = root.m_171324_("body");
/*  36 */     this.right_arm = root.m_171324_("right_arm");
/*  37 */     this.left_arm = root.m_171324_("left_arm");
/*  38 */     this.right_leg = root.m_171324_("right_leg");
/*  39 */     this.left_leg = root.m_171324_("left_leg");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  43 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  44 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  45 */     PartDefinition head = partdefinition.m_171599_("head", 
/*  46 */         CubeListBuilder.m_171558_().m_171514_(65, 73).m_171488_(-1.2728F, -3.0456F, -7.1752F, 5.0F, 8.0F, 9.0F, new CubeDeformation(-1.36F)).m_171514_(65, 73).m_171480_().m_171488_(-3.5528F, -3.0456F, -7.1752F, 5.0F, 8.0F, 9.0F, new CubeDeformation(-1.36F))
/*  47 */         .m_171555_(false).m_171514_(94, 96).m_171488_(-3.9376F, -4.4072F, -6.7728F, 8.0F, 6.0F, 8.0F, new CubeDeformation(-1.4F)).m_171514_(69, 21).m_171488_(-3.6096F, -3.0952F, -7.1256F, 8.0F, 8.0F, 9.0F, new CubeDeformation(-1.44F))
/*  48 */         .m_171514_(69, 21).m_171488_(-4.1696F, -3.0952F, -7.1256F, 8.0F, 8.0F, 9.0F, new CubeDeformation(-1.44F)).m_171514_(0, 0).m_171480_().m_171488_(-4.0952F, -2.9832F, -7.1256F, 9.0F, 4.0F, 9.0F, new CubeDeformation(-1.44F)).m_171555_(false), 
/*  49 */         PartPose.m_171419_(0.0F, -1.56F, -4.0F));
/*  50 */     PartDefinition head_r1 = head.m_171599_("head_r1", CubeListBuilder.m_171558_().m_171514_(121, 122).m_171488_(0.1136F, -4.8568F, -11.0016F, 7.0F, 4.0F, 6.0F, new CubeDeformation(-1.64F)), 
/*  51 */         PartPose.m_171423_(1.4044F, 5.9014F, 4.0F, 0.0F, 0.0F, -1.5708F));
/*  52 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(0, 109).m_171488_(-1.8864F, -3.372F, -11.0016F, 9.0F, 4.0F, 6.0F, new CubeDeformation(-1.64F)), 
/*  53 */         PartPose.m_171423_(0.3676F, 5.9014F, 4.0F, 0.0F, 0.0F, -1.6144F));
/*  54 */     PartDefinition head_r3 = head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(125, 6).m_171488_(-1.1792F, -4.4736F, -10.9768F, 6.0F, 4.0F, 6.0F, new CubeDeformation(-1.68F)), 
/*  55 */         PartPose.m_171423_(0.3676F, 5.9014F, 4.0F, 0.0F, 0.0F, -0.9163F));
/*  56 */     PartDefinition head_r4 = head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(102, 132).m_171488_(-4.1192F, -1.9256F, -11.0016F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.68F)), 
/*  57 */         PartPose.m_171423_(0.1792F, 3.4992F, 4.0F, 0.0F, 0.0F, -0.2182F));
/*  58 */     PartDefinition head_r5 = head.m_171599_("head_r5", CubeListBuilder.m_171558_().m_171514_(141, 118).m_171488_(-4.0544F, -3.6008F, -11.0264F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.6F)), 
/*  59 */         PartPose.m_171423_(1.005F, 4.109F, 4.0F, 0.0F, 0.0F, -0.7418F));
/*  60 */     PartDefinition head_r6 = head.m_171599_("head_r6", CubeListBuilder.m_171558_().m_171514_(141, 108).m_171488_(-4.1192F, -3.6008F, -11.0264F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.6F)), 
/*  61 */         PartPose.m_171423_(1.3968F, 5.2876F, 4.0F, 0.0F, 0.0F, -0.5236F));
/*  62 */     PartDefinition head_r7 = head.m_171599_("head_r7", CubeListBuilder.m_171558_().m_171514_(34, 140).m_171488_(-4.1192F, -3.6008F, -11.0264F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.6F)), 
/*  63 */         PartPose.m_171423_(1.2312F, 6.9235F, 4.0F, 0.0F, 0.0F, -0.1309F));
/*  64 */     PartDefinition head_r8 = head.m_171599_("head_r8", CubeListBuilder.m_171558_().m_171514_(137, 80).m_171488_(-4.1192F, -2.8232F, -11.0264F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.6F)), 
/*  65 */         PartPose.m_171423_(1.4044F, 5.9014F, 4.0F, 0.0F, 0.0F, -0.48F));
/*  66 */     PartDefinition head_r9 = head.m_171599_("head_r9", CubeListBuilder.m_171558_().m_171514_(137, 80).m_171480_().m_171488_(0.1192F, -2.8232F, -11.0264F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.6F)).m_171555_(false), 
/*  67 */         PartPose.m_171423_(-1.2844F, 5.9014F, 4.0F, 0.0F, 0.0F, 0.48F));
/*  68 */     PartDefinition head_r10 = head.m_171599_("head_r10", CubeListBuilder.m_171558_().m_171514_(95, 122).m_171488_(-6.6256F, -4.8568F, -11.0016F, 7.0F, 4.0F, 6.0F, new CubeDeformation(-1.6F)), 
/*  69 */         PartPose.m_171423_(-1.2556F, 5.9662F, 4.0F, 0.0F, 0.0F, 1.5708F));
/*  70 */     PartDefinition head_r11 = head.m_171599_("head_r11", CubeListBuilder.m_171558_().m_171514_(52, 106).m_171488_(-7.0056F, -3.372F, -11.0016F, 9.0F, 4.0F, 6.0F, new CubeDeformation(-1.6F)), 
/*  71 */         PartPose.m_171423_(-0.2188F, 5.9662F, 4.0F, 0.0F, 0.0F, 1.6144F));
/*  72 */     PartDefinition head_r12 = head.m_171599_("head_r12", CubeListBuilder.m_171558_().m_171514_(24, 123).m_171488_(-5.0024F, -4.4984F, -10.9768F, 6.0F, 4.0F, 6.0F, new CubeDeformation(-1.64F)), 
/*  73 */         PartPose.m_171423_(-0.2188F, 5.9662F, 4.0F, 0.0F, 0.0F, 0.9163F));
/*  74 */     PartDefinition head_r13 = head.m_171599_("head_r13", CubeListBuilder.m_171558_().m_171514_(132, 16).m_171488_(0.3272F, -2.8856F, -11.0016F, 4.0F, 5.0F, 6.0F, new CubeDeformation(-1.64F)), 
/*  75 */         PartPose.m_171423_(0.0096F, 3.564F, 4.0F, 0.0F, 0.0F, 0.2182F));
/*  76 */     PartDefinition head_r14 = head.m_171599_("head_r14", CubeListBuilder.m_171558_().m_171514_(132, 16).m_171480_().m_171488_(-4.3272F, -3.8856F, -11.0016F, 4.0F, 6.0F, 6.0F, new CubeDeformation(-1.64F)).m_171555_(false), 
/*  77 */         PartPose.m_171423_(0.3645F, 3.2472F, 3.9352F, 0.0F, 0.0F, -0.2182F));
/*  78 */     PartDefinition head_r15 = head.m_171599_("head_r15", CubeListBuilder.m_171558_().m_171514_(136, 32).m_171488_(0.352F, -3.6008F, -11.0264F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.56F)), 
/*  79 */         PartPose.m_171423_(-0.8562F, 4.1738F, 4.0F, 0.0F, 0.0F, 0.7418F));
/*  80 */     PartDefinition head_r16 = head.m_171599_("head_r16", CubeListBuilder.m_171558_().m_171514_(136, 136).m_171488_(0.4168F, -3.6008F, -11.0264F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.56F)), 
/*  81 */         PartPose.m_171423_(-1.248F, 5.3524F, 4.0F, 0.0F, 0.0F, 0.5236F));
/*  82 */     PartDefinition head_r17 = head.m_171599_("head_r17", CubeListBuilder.m_171558_().m_171514_(136, 68).m_171488_(0.4168F, -3.6008F, -11.0264F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.56F)), 
/*  83 */         PartPose.m_171423_(-1.0824F, 6.9883F, 4.0F, 0.0F, 0.0F, 0.1309F));
/*  84 */     PartDefinition head_r18 = head.m_171599_("head_r18", CubeListBuilder.m_171558_().m_171514_(136, 53).m_171488_(0.2568F, -2.8232F, -11.0264F, 4.0F, 4.0F, 6.0F, new CubeDeformation(-1.56F)), 
/*  85 */         PartPose.m_171423_(-1.2556F, 5.9662F, 4.0F, 0.0F, 0.0F, 0.48F));
/*  86 */     PartDefinition head_r19 = head.m_171599_("head_r19", 
/*  87 */         CubeListBuilder.m_171558_().m_171514_(82, 132).m_171488_(-1.7808F, -4.0856F, -11.0512F, 4.0F, 6.0F, 6.0F, new CubeDeformation(-1.56F)).m_171514_(122, 92)
/*  88 */         .m_171488_(-1.1856F, -4.1104F, -9.0176F, 8.0F, 6.0F, 4.0F, new CubeDeformation(-1.6F)).m_171514_(62, 132).m_171488_(-2.0952F, -4.16F, -10.9768F, 4.0F, 6.0F, 6.0F, new CubeDeformation(-1.68F)), 
/*  89 */         PartPose.m_171423_(1.1452F, 6.4846F, 4.0F, 0.0F, 0.0F, -1.5708F));
/*  90 */     PartDefinition head_r20 = head.m_171599_("head_r20", 
/*  91 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34)
/*  92 */         .m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.376F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/*  93 */         PartPose.m_171423_(1.1052F, 6.1454F, 4.0F, 0.0F, 0.0F, -1.5708F));
/*  94 */     PartDefinition head_r21 = head.m_171599_("head_r21", 
/*  95 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/*  96 */         PartPose.m_171423_(6.354F, 6.0806F, 0.8896F, -0.7854F, 0.0F, -1.5708F));
/*  97 */     PartDefinition head_r22 = head.m_171599_("head_r22", 
/*  98 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-2.3392F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-2.3392F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/*  99 */         PartPose.m_171423_(-6.35F, 6.0806F, 0.8896F, -0.7854F, 0.0F, 1.5708F));
/* 100 */     PartDefinition head_r23 = head.m_171599_("head_r23", 
/* 101 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34)
/* 102 */         .m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.376F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 103 */         PartPose.m_171423_(1.1052F, 5.9246F, 4.0F, 0.0F, 0.0F, -1.5708F));
/* 104 */     PartDefinition head_r24 = head.m_171599_("head_r24", 
/* 105 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 106 */         PartPose.m_171423_(6.354F, 5.8598F, 0.8896F, -0.7854F, 0.0F, -1.5708F));
/* 107 */     PartDefinition head_r25 = head.m_171599_("head_r25", 
/* 108 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-2.3392F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-2.3392F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 109 */         PartPose.m_171423_(-6.35F, 5.8598F, 0.8896F, -0.7854F, 0.0F, 1.5708F));
/* 110 */     PartDefinition head_r26 = head.m_171599_("head_r26", 
/* 111 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34)
/* 112 */         .m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.376F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 113 */         PartPose.m_171423_(1.1452F, 4.3022F, 4.0F, 0.0F, 0.0F, -1.5708F));
/* 114 */     PartDefinition head_r27 = head.m_171599_("head_r27", 
/* 115 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34)
/* 116 */         .m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.376F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 117 */         PartPose.m_171423_(1.1452F, 4.1022F, 4.0F, 0.0F, 0.0F, -1.5708F));
/* 118 */     PartDefinition head_r28 = head.m_171599_("head_r28", 
/* 119 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 120 */         PartPose.m_171423_(6.394F, 4.2374F, 0.8896F, -0.7854F, 0.0F, -1.5708F));
/* 121 */     PartDefinition head_r29 = head.m_171599_("head_r29", 
/* 122 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-2.3392F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-2.3392F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 123 */         PartPose.m_171423_(-6.31F, 4.2374F, 0.8896F, -0.7854F, 0.0F, 1.5708F));
/* 124 */     PartDefinition head_r30 = head.m_171599_("head_r30", 
/* 125 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -3.376F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-2.0F)).m_171514_(165, 34)
/* 126 */         .m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-2.0F)).m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-2.0F)), 
/* 127 */         PartPose.m_171423_(1.1452F, 4.3214F, 4.0F, 0.0F, 0.0F, -1.5708F));
/* 128 */     PartDefinition head_r31 = head.m_171599_("head_r31", 
/* 129 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-2.0F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-2.0F)), 
/* 130 */         PartPose.m_171423_(6.394F, 4.2566F, 0.8896F, -0.7854F, 0.0F, -1.5708F));
/* 131 */     PartDefinition head_r32 = head.m_171599_("head_r32", 
/* 132 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-2.3392F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-2.0F)).m_171514_(165, 34).m_171488_(-2.3392F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-2.0F)), 
/* 133 */         PartPose.m_171423_(-6.31F, 4.2566F, 0.8896F, -0.7854F, 0.0F, 1.5708F));
/* 134 */     PartDefinition head_r33 = head.m_171599_("head_r33", 
/* 135 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34)
/* 136 */         .m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.376F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 137 */         PartPose.m_171423_(1.1452F, 4.5158F, 4.0F, 0.0F, 0.0F, -1.5708F));
/* 138 */     PartDefinition head_r34 = head.m_171599_("head_r34", 
/* 139 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-1.5616F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-1.5616F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 140 */         PartPose.m_171423_(6.394F, 4.451F, 0.8896F, -0.7854F, 0.0F, -1.5708F));
/* 141 */     PartDefinition head_r35 = head.m_171599_("head_r35", 
/* 142 */         CubeListBuilder.m_171558_().m_171514_(165, 34).m_171488_(-2.3392F, -2.728F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)).m_171514_(165, 34).m_171488_(-2.3392F, -3.052F, -10.9272F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.88F)), 
/* 143 */         PartPose.m_171423_(-6.31F, 4.451F, 0.8896F, -0.7854F, 0.0F, 1.5708F));
/* 144 */     PartDefinition head_r36 = head.m_171599_("head_r36", CubeListBuilder.m_171558_().m_171514_(28, 99).m_171488_(-2.3456F, -4.1104F, -4.2872F, 9.0F, 6.0F, 6.0F, new CubeDeformation(-1.96F)), 
/* 145 */         PartPose.m_171423_(1.1452F, 6.7043F, -2.0058F, 0.0F, -0.6981F, -1.5708F));
/* 146 */     PartDefinition head_r37 = head.m_171599_("head_r37", CubeListBuilder.m_171558_().m_171514_(44, 0).m_171488_(-1.8104F, -4.1352F, -4.2624F, 12.0F, 6.0F, 7.0F, new CubeDeformation(-1.64F)), 
/* 147 */         PartPose.m_171423_(1.1452F, 6.7043F, -2.0058F, 0.0F, -1.0908F, -1.5708F));
/* 148 */     PartDefinition head_r38 = head.m_171599_("head_r38", CubeListBuilder.m_171558_().m_171514_(92, 83).m_171488_(-1.5904F, -4.3944F, -5.8824F, 10.0F, 6.0F, 7.0F, new CubeDeformation(-1.64F)), 
/* 149 */         PartPose.m_171423_(1.0156F, 6.7043F, -2.0058F, -0.7256F, -0.9056F, -0.7256F));
/* 150 */     PartDefinition head_r39 = head.m_171599_("head_r39", CubeListBuilder.m_171558_().m_171514_(92, 50).m_171488_(-8.6816F, -4.2F, -5.8824F, 10.0F, 6.0F, 7.0F, new CubeDeformation(-1.64F)), 
/* 151 */         PartPose.m_171423_(-0.5428F, 6.7043F, -2.0058F, -0.7256F, 0.9056F, 0.7256F));
/* 152 */     PartDefinition head_r40 = head.m_171599_("head_r40", CubeListBuilder.m_171558_().m_171514_(143, 42).m_171488_(-1.1864F, -2.4088F, -11.2744F, 3.0F, 5.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 153 */         PartPose.m_171423_(-0.12F, 3.0648F, 4.0F, -0.1745F, 0.0F, 0.0F));
/* 154 */     PartDefinition head_r41 = head.m_171599_("head_r41", CubeListBuilder.m_171558_().m_171514_(52, 83).m_171488_(-1.5752F, 0.3688F, -13.348F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.2F)), 
/* 155 */         PartPose.m_171423_(6.6753F, 3.0358F, 3.8694F, -0.2643F, 0.5944F, -0.1504F));
/* 156 */     PartDefinition head_r42 = head.m_171599_("head_r42", CubeListBuilder.m_171558_().m_171514_(17, 119).m_171488_(-1.2512F, 0.3688F, -13.348F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.2F)), 
/* 157 */         PartPose.m_171423_(-6.4617F, 3.0358F, 3.8694F, -0.2643F, -0.5944F, 0.1504F));
/* 158 */     PartDefinition head_r43 = head.m_171599_("head_r43", 
/* 159 */         CubeListBuilder.m_171558_().m_171514_(115, 122).m_171488_(-1.1616F, 0.3936F, -11.364F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.16F)).m_171514_(75, 170).m_171488_(-1.1616F, -0.1896F, -11.364F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 160 */         PartPose.m_171423_(-0.12F, 3.9072F, 3.9352F, -0.3054F, 0.0F, 0.0F));
/* 161 */     PartDefinition head_r44 = head.m_171599_("head_r44", CubeListBuilder.m_171558_().m_171514_(73, 4).m_171488_(-7.2424F, -6.4F, -10.4776F, 8.0F, 8.0F, 9.0F, new CubeDeformation(-1.44F)), 
/* 162 */         PartPose.m_171423_(-0.1575F, 3.1752F, 4.828F, 0.0F, -0.3927F, 0.0F));
/* 163 */     PartDefinition head_r45 = head.m_171599_("head_r45", CubeListBuilder.m_171558_().m_171514_(65, 40).m_171488_(-1.0216F, -6.4F, -10.4776F, 8.0F, 8.0F, 9.0F, new CubeDeformation(-1.44F)), 
/* 164 */         PartPose.m_171423_(0.9999F, 3.3048F, 4.9576F, 0.0F, 0.3927F, 0.0F));
/* 165 */     PartDefinition bone9 = head.m_171599_("bone9", CubeListBuilder.m_171558_(), PartPose.m_171423_(2.2436F, 5.9014F, 4.0F, 0.0F, 0.0F, -0.9163F));
/* 166 */     PartDefinition bone8 = head.m_171599_("bone8", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.4292F, 5.9014F, 4.0F));
/* 167 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(60, 90).m_171488_(-4.5552F, 4.5316F, -1.1689F, 9.0F, 8.0F, 8.0F, new CubeDeformation(-1.2F)), PartPose.m_171419_(0.1944F, 1.7448F, 0.0F));
/* 168 */     PartDefinition body_r1 = body.m_171599_("body_r1", 
/* 169 */         CubeListBuilder.m_171558_().m_171514_(154, 0).m_171488_(-4.7864F, 7.1192F, 2.4152F, 6.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)).m_171514_(119, 86).m_171488_(-4.7368F, 7.1688F, 2.6344F, 6.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)), 
/* 170 */         PartPose.m_171423_(1.7067F, -0.3605F, 1.3359F, -1.5272F, 0.0F, 0.0F));
/* 171 */     PartDefinition body_r2 = body.m_171599_("body_r2", 
/* 172 */         CubeListBuilder.m_171558_().m_171514_(96, 132).m_171488_(-4.3736F, 7.1688F, 2.7544F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)).m_171514_(76, 132).m_171488_(-4.324F, 7.1192F, 2.4152F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)), 
/* 173 */         PartPose.m_171423_(-3.605F, 0.77F, -5.3006F, -0.3712F, -0.1188F, -1.0429F));
/* 174 */     PartDefinition body_r3 = body.m_171599_("body_r3", 
/* 175 */         CubeListBuilder.m_171558_().m_171514_(132, 28).m_171488_(-4.324F, 7.1192F, 2.4152F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)).m_171514_(56, 128).m_171488_(-4.3736F, 7.1688F, 2.7544F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)), 
/* 176 */         PartPose.m_171423_(-1.5461F, -1.8172F, -4.3158F, -0.2805F, -0.5387F, -0.9297F));
/* 177 */     PartDefinition body_r4 = body.m_171599_("body_r4", CubeListBuilder.m_171558_().m_171514_(125, 16).m_171488_(-4.3736F, 7.1688F, 2.7544F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)), 
/* 178 */         PartPose.m_171423_(-3.1627F, -0.9595F, -3.7781F, -0.1354F, -0.5746F, -1.4308F));
/* 179 */     PartDefinition body_r5 = body.m_171599_("body_r5", 
/* 180 */         CubeListBuilder.m_171558_().m_171514_(24, 111).m_171488_(-4.324F, 7.1192F, 2.4152F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)).m_171514_(93, 0).m_171488_(-4.3736F, 7.1688F, 2.7544F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)), 
/* 181 */         PartPose.m_171423_(-3.704F, 5.3908F, -5.0221F, 0.5038F, -0.764F, -2.8146F));
/* 182 */     PartDefinition body_r6 = body.m_171599_("body_r6", 
/* 183 */         CubeListBuilder.m_171558_().m_171514_(94, 26).m_171488_(-4.324F, 7.1192F, 2.4152F, 7.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)).m_171514_(75, 0).m_171488_(-4.3736F, 7.1688F, 2.7544F, 7.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)).m_171514_(54, 144)
/* 184 */         .m_171488_(-4.324F, 4.1192F, 2.4152F, 7.0F, 5.0F, 2.0F, new CubeDeformation(-0.64F)).m_171514_(33, 0).m_171488_(-4.3736F, 4.1688F, 2.7544F, 7.0F, 5.0F, 2.0F, new CubeDeformation(-0.56F)), 
/* 185 */         PartPose.m_171423_(-2.8119F, 7.3235F, 0.3894F, -2.1861F, 0.9073F, 2.2629F));
/* 186 */     PartDefinition body_r7 = body.m_171599_("body_r7", 
/* 187 */         CubeListBuilder.m_171558_().m_171514_(177, 78).m_171488_(0.3736F, 7.1688F, 2.7544F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)).m_171514_(177, 33).m_171488_(0.324F, 7.1192F, 2.4152F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)), 
/* 188 */         PartPose.m_171423_(3.7762F, 0.77F, -5.3006F, -0.3712F, 0.1188F, 1.0429F));
/* 189 */     PartDefinition body_r8 = body.m_171599_("body_r8", 
/* 190 */         CubeListBuilder.m_171558_().m_171514_(175, 172).m_171488_(0.324F, 7.1192F, 2.4152F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)).m_171514_(174, 67).m_171488_(0.3736F, 7.1688F, 2.7544F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)), 
/* 191 */         PartPose.m_171423_(1.7173F, -1.8172F, -4.3158F, -0.2805F, 0.5387F, 0.9297F));
/* 192 */     PartDefinition body_r9 = body.m_171599_("body_r9", CubeListBuilder.m_171558_().m_171514_(48, 140).m_171488_(0.3736F, 7.1688F, 2.7544F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)), 
/* 193 */         PartPose.m_171423_(3.3339F, -0.9595F, -3.7781F, -0.1354F, 0.5746F, 1.4308F));
/* 194 */     PartDefinition body_r10 = body.m_171599_("body_r10", 
/* 195 */         CubeListBuilder.m_171558_().m_171514_(136, 42).m_171488_(0.324F, 7.1192F, 2.4152F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)).m_171514_(134, 118).m_171488_(0.3736F, 7.1688F, 2.7544F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F)), 
/* 196 */         PartPose.m_171423_(3.8752F, 5.3908F, -5.0221F, 0.5038F, 0.764F, 2.8146F));
/* 197 */     PartDefinition body_r11 = body.m_171599_("body_r11", 
/* 198 */         CubeListBuilder.m_171558_().m_171514_(64, 116).m_171488_(-2.676F, 7.1192F, 2.4152F, 7.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)).m_171514_(76, 106).m_171488_(-2.6264F, 7.1688F, 2.7544F, 7.0F, 2.0F, 2.0F, new CubeDeformation(-0.52F))
/* 199 */         .m_171514_(90, 144).m_171488_(-2.676F, 4.1192F, 2.4152F, 7.0F, 5.0F, 2.0F, new CubeDeformation(-0.64F)).m_171514_(72, 144).m_171488_(-2.6264F, 4.1688F, 2.7544F, 7.0F, 5.0F, 2.0F, new CubeDeformation(-0.56F)), 
/* 200 */         PartPose.m_171423_(2.9831F, 7.3235F, 0.3894F, -2.1861F, -0.9073F, -2.2629F));
/* 201 */     PartDefinition body_r12 = body.m_171599_("body_r12", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(1.0816F, -9.416F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 202 */         PartPose.m_171423_(-2.6007F, 7.1307F, 1.0249F, 2.2976F, -0.7092F, -0.9023F));
/* 203 */     PartDefinition body_r13 = body.m_171599_("body_r13", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(0.4984F, -9.416F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 204 */         PartPose.m_171423_(-2.0551F, 6.1757F, 2.2008F, 2.2148F, -0.5739F, -0.7645F));
/* 205 */     PartDefinition body_r14 = body.m_171599_("body_r14", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(0.4984F, -9.416F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 206 */         PartPose.m_171423_(-2.6383F, 5.8471F, 1.4961F, 2.0804F, -0.5006F, -0.5255F));
/* 207 */     PartDefinition body_r15 = body.m_171599_("body_r15", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(1.0816F, -9.416F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 208 */         PartPose.m_171423_(-3.4801F, 6.6278F, 0.3672F, 2.1386F, -0.6505F, -0.6321F));
/* 209 */     PartDefinition body_r16 = body.m_171599_("body_r16", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.908F, -9.416F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 210 */         PartPose.m_171423_(2.8599F, 7.1307F, 1.0249F, 2.2976F, 0.7092F, 0.9023F));
/* 211 */     PartDefinition body_r17 = body.m_171599_("body_r17", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.3248F, -9.416F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 212 */         PartPose.m_171423_(2.3143F, 6.1757F, 2.2008F, 2.2148F, 0.5739F, 0.7645F));
/* 213 */     PartDefinition body_r18 = body.m_171599_("body_r18", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.3248F, -9.416F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 214 */         PartPose.m_171423_(2.8975F, 5.8471F, 1.4961F, 2.0804F, 0.5006F, 0.5255F));
/* 215 */     PartDefinition body_r19 = body.m_171599_("body_r19", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.908F, -9.416F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 216 */         PartPose.m_171423_(3.7393F, 6.6278F, 0.3672F, 2.1386F, 0.6505F, 0.6321F));
/* 217 */     PartDefinition body_r20 = body.m_171599_("body_r20", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.8832F, -9.3912F, 0.3648F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 218 */         PartPose.m_171423_(3.7381F, 5.1863F, 1.1173F, 2.1147F, 0.2879F, 0.5282F));
/* 219 */     PartDefinition body_r21 = body.m_171599_("body_r21", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.3F, -9.3912F, 0.3648F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 220 */         PartPose.m_171423_(2.6383F, 4.3907F, 1.7462F, 2.0955F, 0.1375F, 0.4374F));
/* 221 */     PartDefinition body_r22 = body.m_171599_("body_r22", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(1.1064F, -9.3912F, 0.3648F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 222 */         PartPose.m_171423_(-3.2845F, 5.1863F, 1.1173F, 2.1147F, -0.2879F, -0.5282F));
/* 223 */     PartDefinition body_r23 = body.m_171599_("body_r23", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(0.5232F, -9.3912F, 0.3648F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 224 */         PartPose.m_171423_(-2.1847F, 4.3907F, 1.7462F, 2.0955F, -0.1375F, -0.4374F));
/* 225 */     PartDefinition body_r24 = body.m_171599_("body_r24", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(1.0816F, 6.5896F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 226 */         PartPose.m_171423_(-2.6007F, -0.0055F, -5.6416F, -0.4783F, -0.9527F, -0.6239F));
/* 227 */     PartDefinition body_r25 = body.m_171599_("body_r25", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(0.4984F, 6.5896F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 228 */         PartPose.m_171423_(-2.0551F, -0.6677F, -4.2792F, -0.6659F, -0.8576F, -0.3861F));
/* 229 */     PartDefinition body_r26 = body.m_171599_("body_r26", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(0.4984F, 6.5896F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 230 */         PartPose.m_171423_(-2.6383F, 0.1099F, -4.2792F, -0.7018F, -0.6456F, -0.317F));
/* 231 */     PartDefinition body_r27 = body.m_171599_("body_r27", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(1.0816F, 6.5896F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 232 */         PartPose.m_171423_(-3.4801F, 0.803F, -5.4638F, -0.5842F, -0.7506F, -0.4993F));
/* 233 */     PartDefinition body_r28 = body.m_171599_("body_r28", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.3248F, 6.5896F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 234 */         PartPose.m_171423_(2.3143F, -0.6677F, -4.2792F, -0.6659F, 0.8576F, 0.3861F));
/* 235 */     PartDefinition body_r29 = body.m_171599_("body_r29", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.908F, 6.5896F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 236 */         PartPose.m_171423_(2.8599F, -0.0055F, -5.6416F, -0.4783F, 0.9527F, 0.6239F));
/* 237 */     PartDefinition body_r30 = body.m_171599_("body_r30", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.3248F, 6.5896F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 238 */         PartPose.m_171423_(2.8975F, 0.1099F, -4.2792F, -0.7018F, 0.6456F, 0.317F));
/* 239 */     PartDefinition body_r31 = body.m_171599_("body_r31", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.908F, 6.5896F, 0.3896F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 240 */         PartPose.m_171423_(3.7393F, 0.803F, -5.4638F, -0.5842F, 0.7506F, 0.4993F));
/* 241 */     PartDefinition body_r32 = body.m_171599_("body_r32", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.8832F, 6.6144F, 0.3648F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 242 */         PartPose.m_171423_(3.7381F, 1.1213F, -3.3867F, -0.8824F, 0.5919F, 0.064F));
/* 243 */     PartDefinition body_r33 = body.m_171599_("body_r33", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(-3.3F, 6.6144F, 0.3648F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 244 */         PartPose.m_171423_(2.6383F, 0.8875F, -2.4F, -0.944F, 0.4536F, -0.0591F));
/* 245 */     PartDefinition body_r34 = body.m_171599_("body_r34", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(1.1064F, 6.6144F, 0.3648F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 246 */         PartPose.m_171423_(-3.2845F, 1.1213F, -3.3867F, -0.8824F, -0.5919F, -0.064F));
/* 247 */     PartDefinition body_r35 = body.m_171599_("body_r35", CubeListBuilder.m_171558_().m_171514_(154, 47).m_171488_(0.5232F, 6.6144F, 0.3648F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 248 */         PartPose.m_171423_(-2.1847F, 0.8875F, -2.4F, -0.944F, -0.4536F, 0.0591F));
/* 249 */     PartDefinition body_r36 = body.m_171599_("body_r36", 
/* 250 */         CubeListBuilder.m_171558_().m_171514_(122, 68).m_171488_(-4.1168F, 5.1688F, 2.7544F, 7.0F, 4.0F, 2.0F, new CubeDeformation(-0.52F)).m_171514_(123, 0).m_171488_(-4.1664F, 5.1192F, 2.4152F, 7.0F, 4.0F, 2.0F, new CubeDeformation(-0.6F)), 
/* 251 */         PartPose.m_171423_(0.972F, 0.9852F, -1.2313F, -0.9163F, 0.0F, 0.0F));
/* 252 */     PartDefinition body_r37 = body.m_171599_("body_r37", 
/* 253 */         CubeListBuilder.m_171558_().m_171514_(0, 131).m_171488_(-2.648F, 0.4424F, -0.3728F, 6.0F, 8.0F, 4.0F, new CubeDeformation(-0.96F)).m_171514_(71, 120).m_171488_(-3.4856F, 0.4672F, 0.4752F, 8.0F, 8.0F, 4.0F, new CubeDeformation(-0.92F)), 
/* 254 */         PartPose.m_171423_(0.0F, 1.5684F, -0.8425F, -0.829F, 0.0F, 0.0F));
/* 255 */     PartDefinition body_r38 = body.m_171599_("body_r38", CubeListBuilder.m_171558_().m_171514_(82, 110).m_171488_(-4.54F, -2.0304F, 1.992F, 10.0F, 6.0F, 4.0F, new CubeDeformation(-0.44F)), 
/* 256 */         PartPose.m_171423_(0.0F, 1.5684F, -0.8425F, -1.176F, 0.0F, 0.0F));
/* 257 */     PartDefinition body_r39 = body.m_171599_("body_r39", CubeListBuilder.m_171558_().m_171514_(0, 22).m_171488_(-4.5152F, -3.7968F, -1.7264F, 9.0F, 8.0F, 11.0F, new CubeDeformation(-0.88F)), 
/* 258 */         PartPose.m_171423_(0.0F, 1.5684F, -0.8425F, -0.3054F, 0.0F, 0.0F));
/* 259 */     PartDefinition body_r40 = body.m_171599_("body_r40", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.416F, -9.1096F, -6.6856F, 11.0F, 11.0F, 11.0F, new CubeDeformation(-0.76F)), 
/* 260 */         PartPose.m_171423_(0.0F, 1.5684F, -0.8425F, -1.1781F, 0.0F, 0.0F));
/* 261 */     PartDefinition body_r41 = body.m_171599_("body_r41", 
/* 262 */         CubeListBuilder.m_171558_().m_171514_(0, 143).m_171488_(-4.5064F, -10.3776F, -1.7576F, 9.0F, 5.0F, 2.0F, new CubeDeformation(-0.64F)).m_171514_(101, 15).m_171488_(-4.5064F, -10.3776F, -6.4376F, 9.0F, 5.0F, 6.0F, new CubeDeformation(-0.64F)), 
/* 263 */         PartPose.m_171423_(0.0F, 1.4865F, -1.7434F, -1.6316F, 0.0F, 0.0F));
/* 264 */     PartDefinition body_r42 = body.m_171599_("body_r42", CubeListBuilder.m_171558_().m_171514_(98, 0).m_171488_(-4.5064F, -10.3776F, -6.4376F, 9.0F, 5.0F, 7.0F, new CubeDeformation(-0.64F)), 
/* 265 */         PartPose.m_171423_(0.0F, 1.9398F, 0.3963F, -0.9599F, 0.0F, 0.0F));
/* 266 */     PartDefinition body_r43 = body.m_171599_("body_r43", CubeListBuilder.m_171558_().m_171514_(29, 65).m_171488_(-4.5064F, -9.1776F, -6.4376F, 9.0F, 9.0F, 9.0F, new CubeDeformation(-0.64F)), 
/* 267 */         PartPose.m_171423_(0.0F, 0.3567F, 5.0185F, 0.2182F, 0.0F, 0.0F));
/* 268 */     PartDefinition body_r44 = body.m_171599_("body_r44", CubeListBuilder.m_171558_().m_171514_(90, 65).m_171488_(-3.804F, -8.2752F, -5.8808F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-1.12F)), 
/* 269 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));
/* 270 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-5.7288F, -2.1797F, -1.4764F));
/* 271 */     PartDefinition right_arm_r1 = right_arm.m_171599_("right_arm_r1", CubeListBuilder.m_171558_().m_171514_(143, 0).m_171488_(-1.3882F, -2.5144F, -1.2828F, 3.0F, 5.0F, 5.0F, new CubeDeformation(-1.16F)), 
/* 272 */         PartPose.m_171423_(-3.0F, 14.0F, 0.0F, -1.5773F, -0.0657F, 0.2969F));
/* 273 */     PartDefinition right_arm_r2 = right_arm.m_171599_("right_arm_r2", CubeListBuilder.m_171558_().m_171514_(144, 149).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.24F)), 
/* 274 */         PartPose.m_171423_(-2.8198F, 13.573F, -0.4152F, -1.5773F, -0.0657F, 0.2969F));
/* 275 */     PartDefinition right_arm_r3 = right_arm.m_171599_("right_arm_r3", CubeListBuilder.m_171558_().m_171514_(151, 175).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.24F)), 
/* 276 */         PartPose.m_171423_(-4.7424F, 16.0711F, -0.5072F, -1.5289F, -0.051F, -0.4898F));
/* 277 */     PartDefinition right_arm_r4 = right_arm.m_171599_("right_arm_r4", CubeListBuilder.m_171558_().m_171514_(133, 146).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.36F)), 
/* 278 */         PartPose.m_171423_(-2.8673F, 13.5898F, 0.1827F, -1.5773F, -0.0657F, 0.2969F));
/* 279 */     PartDefinition right_arm_r5 = right_arm.m_171599_("right_arm_r5", CubeListBuilder.m_171558_().m_171514_(14, 174).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.36F)), 
/* 280 */         PartPose.m_171423_(-4.8023F, 15.9587F, 0.0882F, -1.5289F, -0.051F, -0.4898F));
/* 281 */     PartDefinition right_arm_r6 = right_arm.m_171599_("right_arm_r6", CubeListBuilder.m_171558_().m_171514_(103, 147).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.24F)), 
/* 282 */         PartPose.m_171423_(-2.905F, 13.9663F, -1.1958F, -1.5773F, -0.0657F, 0.2969F));
/* 283 */     PartDefinition right_arm_r7 = right_arm.m_171599_("right_arm_r7", CubeListBuilder.m_171558_().m_171514_(56, 175).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.24F)), 
/* 284 */         PartPose.m_171423_(-4.8276F, 16.4644F, -1.2877F, -1.5289F, -0.051F, -0.4898F));
/* 285 */     PartDefinition right_arm_r8 = right_arm.m_171599_("right_arm_r8", CubeListBuilder.m_171558_().m_171514_(147, 23).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.24F)), 
/* 286 */         PartPose.m_171423_(-2.7492F, 13.6799F, -1.9781F, -1.5773F, -0.0657F, 0.2969F));
/* 287 */     PartDefinition right_arm_r9 = right_arm.m_171599_("right_arm_r9", CubeListBuilder.m_171558_().m_171514_(42, 175).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.24F)), 
/* 288 */         PartPose.m_171423_(-4.6718F, 16.178F, -2.0701F, -1.5289F, -0.051F, -0.4898F));
/* 289 */     PartDefinition right_arm_r10 = right_arm.m_171599_("right_arm_r10", 
/* 290 */         CubeListBuilder.m_171558_().m_171514_(28, 175).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.12F)).m_171514_(174, 26).m_171488_(-1.3882F, -2.5144F, 0.8772F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.12F)), 
/* 291 */         PartPose.m_171423_(-2.4621F, 12.6869F, -1.0442F, -2.0572F, -0.0858F, 0.3019F));
/* 292 */     PartDefinition right_arm_r11 = right_arm.m_171599_("right_arm_r11", CubeListBuilder.m_171558_().m_171514_(174, 71).m_171488_(-1.3882F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.2F)), 
/* 293 */         PartPose.m_171423_(-4.1085F, 14.5909F, -2.4007F, -1.8669F, -0.4005F, -0.4442F));
/* 294 */     PartDefinition right_arm_r12 = right_arm.m_171599_("right_arm_r12", CubeListBuilder.m_171558_().m_171514_(0, 119).m_171488_(-8.736F, -2.1096F, -0.8056F, 5.0F, 5.0F, 7.0F, new CubeDeformation(-1.28F)), 
/* 295 */         PartPose.m_171423_(3.174F, 8.8142F, 0.6366F, -1.5544F, -0.0639F, -0.053F));
/* 296 */     PartDefinition right_arm_r13 = right_arm.m_171599_("right_arm_r13", 
/* 297 */         CubeListBuilder.m_171558_().m_171514_(119, 41).m_171488_(-8.736F, -2.1096F, -0.8056F, 5.0F, 5.0F, 7.0F, new CubeDeformation(-1.36F)).m_171514_(119, 56).m_171488_(-8.736F, -2.1096F, -2.6856F, 5.0F, 5.0F, 7.0F, new CubeDeformation(-1.0F)), 
/* 298 */         PartPose.m_171423_(4.0668F, 6.4211F, 0.6633F, -1.5715F, -0.066F, 0.2094F));
/* 299 */     PartDefinition right_arm_r14 = right_arm.m_171599_("right_arm_r14", 
/* 300 */         CubeListBuilder.m_171558_().m_171514_(20, 133).m_171488_(-8.856F, -2.1096F, -6.6856F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.44F)).m_171514_(119, 74).m_171488_(-8.856F, -2.1096F, -6.6856F, 5.0F, 5.0F, 7.0F, new CubeDeformation(-0.8F)), 
/* 301 */         PartPose.m_171423_(4.0668F, 6.4211F, 0.6633F, -1.5801F, -0.0653F, 0.3406F));
/* 302 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(5.7288F, -2.1797F, -1.4764F));
/* 303 */     PartDefinition left_arm_r1 = left_arm.m_171599_("left_arm_r1", CubeListBuilder.m_171558_().m_171514_(143, 0).m_171480_().m_171488_(-1.6118F, -2.5144F, -1.2828F, 3.0F, 5.0F, 5.0F, new CubeDeformation(-1.16F)).m_171555_(false), 
/* 304 */         PartPose.m_171423_(3.0F, 14.0F, 0.0F, -1.5773F, 0.0657F, -0.2969F));
/* 305 */     PartDefinition left_arm_r2 = left_arm.m_171599_("left_arm_r2", CubeListBuilder.m_171558_().m_171514_(144, 149).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.24F)).m_171555_(false), 
/* 306 */         PartPose.m_171423_(2.8198F, 13.573F, -0.4152F, -1.5773F, 0.0657F, -0.2969F));
/* 307 */     PartDefinition left_arm_r3 = left_arm.m_171599_("left_arm_r3", CubeListBuilder.m_171558_().m_171514_(151, 175).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.24F)).m_171555_(false), 
/* 308 */         PartPose.m_171423_(4.7424F, 16.0711F, -0.5072F, -1.5289F, 0.051F, 0.4898F));
/* 309 */     PartDefinition left_arm_r4 = left_arm.m_171599_("left_arm_r4", CubeListBuilder.m_171558_().m_171514_(133, 146).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.36F)).m_171555_(false), 
/* 310 */         PartPose.m_171423_(2.8673F, 13.5898F, 0.1827F, -1.5773F, 0.0657F, -0.2969F));
/* 311 */     PartDefinition left_arm_r5 = left_arm.m_171599_("left_arm_r5", CubeListBuilder.m_171558_().m_171514_(14, 174).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.36F)).m_171555_(false), 
/* 312 */         PartPose.m_171423_(4.8023F, 15.9587F, 0.0882F, -1.5289F, 0.051F, 0.4898F));
/* 313 */     PartDefinition left_arm_r6 = left_arm.m_171599_("left_arm_r6", CubeListBuilder.m_171558_().m_171514_(103, 147).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.24F)).m_171555_(false), 
/* 314 */         PartPose.m_171423_(2.905F, 13.9663F, -1.1958F, -1.5773F, 0.0657F, -0.2969F));
/* 315 */     PartDefinition left_arm_r7 = left_arm.m_171599_("left_arm_r7", CubeListBuilder.m_171558_().m_171514_(56, 175).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.24F)).m_171555_(false), 
/* 316 */         PartPose.m_171423_(4.8276F, 16.4644F, -1.2877F, -1.5289F, 0.051F, 0.4898F));
/* 317 */     PartDefinition left_arm_r8 = left_arm.m_171599_("left_arm_r8", CubeListBuilder.m_171558_().m_171514_(147, 23).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-1.24F)).m_171555_(false), 
/* 318 */         PartPose.m_171423_(2.7492F, 13.6799F, -1.9781F, -1.5773F, 0.0657F, -0.2969F));
/* 319 */     PartDefinition left_arm_r9 = left_arm.m_171599_("left_arm_r9", CubeListBuilder.m_171558_().m_171514_(42, 175).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.24F)).m_171555_(false), 
/* 320 */         PartPose.m_171423_(4.6718F, 16.178F, -2.0701F, -1.5289F, 0.051F, 0.4898F));
/* 321 */     PartDefinition left_arm_r10 = left_arm.m_171599_("left_arm_r10", CubeListBuilder.m_171558_().m_171514_(28, 175).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.12F)).m_171555_(false).m_171514_(174, 26)
/* 322 */         .m_171480_().m_171488_(-1.6118F, -2.5144F, 0.8772F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.12F)).m_171555_(false), PartPose.m_171423_(2.4621F, 12.6869F, -1.0442F, -2.0572F, 0.0858F, -0.3019F));
/* 323 */     PartDefinition left_arm_r11 = left_arm.m_171599_("left_arm_r11", CubeListBuilder.m_171558_().m_171514_(174, 71).m_171480_().m_171488_(-1.6118F, -2.5144F, 0.3172F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-1.2F)).m_171555_(false), 
/* 324 */         PartPose.m_171423_(4.1085F, 14.5909F, -2.4007F, -1.8669F, 0.4005F, 0.4442F));
/* 325 */     PartDefinition left_arm_r12 = left_arm.m_171599_("left_arm_r12", CubeListBuilder.m_171558_().m_171514_(0, 119).m_171480_().m_171488_(3.736F, -2.1096F, -0.8056F, 5.0F, 5.0F, 7.0F, new CubeDeformation(-1.28F)).m_171555_(false), 
/* 326 */         PartPose.m_171423_(-3.174F, 8.8142F, 0.6366F, -1.5544F, 0.0639F, 0.053F));
/* 327 */     PartDefinition left_arm_r13 = left_arm.m_171599_("left_arm_r13", CubeListBuilder.m_171558_().m_171514_(119, 41).m_171480_().m_171488_(3.736F, -2.1096F, -0.8056F, 5.0F, 5.0F, 7.0F, new CubeDeformation(-1.36F)).m_171555_(false).m_171514_(119, 56)
/* 328 */         .m_171480_().m_171488_(3.736F, -2.1096F, -2.6856F, 5.0F, 5.0F, 7.0F, new CubeDeformation(-1.0F)).m_171555_(false), PartPose.m_171423_(-4.0668F, 6.4211F, 0.6633F, -1.5715F, 0.066F, -0.2094F));
/* 329 */     PartDefinition left_arm_r14 = left_arm.m_171599_("left_arm_r14", CubeListBuilder.m_171558_().m_171514_(20, 133).m_171480_().m_171488_(3.856F, -2.1096F, -6.6856F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.44F)).m_171555_(false).m_171514_(119, 74)
/* 330 */         .m_171480_().m_171488_(3.856F, -2.1096F, -6.6856F, 5.0F, 5.0F, 7.0F, new CubeDeformation(-0.8F)).m_171555_(false), PartPose.m_171423_(-4.0668F, 6.4211F, 0.6633F, -1.5801F, 0.0653F, -0.3406F));
/* 331 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.8665F, 11.1485F, 2.0775F));
/* 332 */     PartDefinition right_leg_r1 = right_leg.m_171599_("right_leg_r1", CubeListBuilder.m_171558_().m_171514_(32, 33).m_171488_(-17.6848F, -8.2368F, -7.8864F, 13.0F, 8.0F, 8.0F, new CubeDeformation(-2.52F)), 
/* 333 */         PartPose.m_171423_(-4.2056F, -3.92F, -3.4054F, 1.3068F, 0.5307F, -1.6297F));
/* 334 */     PartDefinition right_leg_r2 = right_leg.m_171599_("right_leg_r2", CubeListBuilder.m_171558_().m_171514_(0, 91).m_171488_(-18.9648F, -4.3968F, -7.8864F, 6.0F, 10.0F, 8.0F, new CubeDeformation(-2.52F)), 
/* 335 */         PartPose.m_171423_(-4.2056F, -3.92F, -3.4054F, 1.3425F, 0.1071F, -1.5185F));
/* 336 */     PartDefinition right_leg_r3 = right_leg.m_171599_("right_leg_r3", 
/* 337 */         CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-9.3648F, 2.9632F, -4.0864F, 11.0F, 8.0F, 8.0F, new CubeDeformation(-2.44F)).m_171514_(0, 75)
/* 338 */         .m_171488_(-4.4448F, 2.9632F, -4.0864F, 9.0F, 8.0F, 8.0F, new CubeDeformation(-1.72F)).m_171514_(30, 49).m_171488_(-6.4448F, 2.9632F, -4.0864F, 11.0F, 8.0F, 8.0F, new CubeDeformation(-2.04F)), 
/* 339 */         PartPose.m_171423_(-3.6056F, -3.92F, -1.7254F, 0.441F, -0.9346F, -1.0543F));
/* 340 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.7865F, 11.1485F, 2.0775F));
/* 341 */     PartDefinition left_leg_r1 = left_leg.m_171599_("left_leg_r1", CubeListBuilder.m_171558_().m_171514_(36, 14).m_171488_(4.6848F, -8.2368F, -7.8864F, 13.0F, 8.0F, 8.0F, new CubeDeformation(-2.52F)), 
/* 342 */         PartPose.m_171423_(4.2056F, -3.92F, -3.4054F, 1.3068F, -0.5307F, 1.6297F));
/* 343 */     PartDefinition left_leg_r2 = left_leg.m_171599_("left_leg_r2", CubeListBuilder.m_171558_().m_171514_(95, 30).m_171488_(12.9648F, -4.3968F, -7.8864F, 6.0F, 10.0F, 8.0F, new CubeDeformation(-2.52F)), 
/* 344 */         PartPose.m_171423_(4.2056F, -3.92F, -3.4054F, 1.3425F, -0.1071F, 1.5185F));
/* 345 */     PartDefinition left_leg_r3 = left_leg.m_171599_("left_leg_r3", 
/* 346 */         CubeListBuilder.m_171558_().m_171514_(0, 57).m_171488_(-1.6352F, 2.9632F, -4.0864F, 11.0F, 8.0F, 8.0F, new CubeDeformation(-2.44F)).m_171514_(26, 83)
/* 347 */         .m_171488_(-4.5552F, 2.9632F, -4.0864F, 9.0F, 8.0F, 8.0F, new CubeDeformation(-1.72F)).m_171514_(60, 57).m_171488_(-4.5552F, 2.9632F, -4.0864F, 11.0F, 8.0F, 8.0F, new CubeDeformation(-2.04F)), 
/* 348 */         PartPose.m_171423_(3.6056F, -3.92F, -1.7254F, 0.441F, 0.9346F, 1.0543F));
/* 349 */     return LayerDefinition.m_171565_(meshdefinition, 192, 192);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 354 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 355 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 356 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 357 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 358 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 359 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 363 */     this.right_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 364 */     this.left_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 365 */     this.left_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 366 */     this.right_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelkechizu.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */