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
/*     */ public class Modelcursedspirit3_6<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_6"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body1;
/*     */   public final ModelPart body2;
/*     */   public final ModelPart body3;
/*     */   public final ModelPart body4;
/*     */   public final ModelPart body5;
/*     */   public final ModelPart body6;
/*     */   public final ModelPart body7;
/*     */   public final ModelPart left_leg7;
/*     */   public final ModelPart right_leg7;
/*     */   public final ModelPart body8;
/*     */   public final ModelPart right_leg8;
/*     */   public final ModelPart left_leg8;
/*     */   public final ModelPart body9;
/*     */   public final ModelPart left_leg9;
/*     */   public final ModelPart right_leg9;
/*     */   public final ModelPart body10;
/*     */   public final ModelPart right_leg10;
/*     */   public final ModelPart left_leg10;
/*     */   public final ModelPart body11;
/*     */   public final ModelPart left_legs11;
/*     */   public final ModelPart right_legs11;
/*     */   public final ModelPart body12;
/*     */   public final ModelPart right_legs12;
/*     */   public final ModelPart left_legs12;
/*     */   public final ModelPart body13;
/*     */   
/*     */   public Modelcursedspirit3_6(ModelPart root) {
/*  54 */     this.head = root.m_171324_("head");
/*  55 */     this.body1 = root.m_171324_("body1");
/*  56 */     this.body2 = root.m_171324_("body2");
/*  57 */     this.body3 = root.m_171324_("body3");
/*  58 */     this.body4 = root.m_171324_("body4");
/*  59 */     this.body5 = root.m_171324_("body5");
/*  60 */     this.body6 = root.m_171324_("body6");
/*  61 */     this.body7 = root.m_171324_("body7");
/*  62 */     this.left_leg7 = root.m_171324_("left_leg7");
/*  63 */     this.right_leg7 = root.m_171324_("right_leg7");
/*  64 */     this.body8 = root.m_171324_("body8");
/*  65 */     this.right_leg8 = root.m_171324_("right_leg8");
/*  66 */     this.left_leg8 = root.m_171324_("left_leg8");
/*  67 */     this.body9 = root.m_171324_("body9");
/*  68 */     this.left_leg9 = root.m_171324_("left_leg9");
/*  69 */     this.right_leg9 = root.m_171324_("right_leg9");
/*  70 */     this.body10 = root.m_171324_("body10");
/*  71 */     this.right_leg10 = root.m_171324_("right_leg10");
/*  72 */     this.left_leg10 = root.m_171324_("left_leg10");
/*  73 */     this.body11 = root.m_171324_("body11");
/*  74 */     this.left_legs11 = root.m_171324_("left_legs11");
/*  75 */     this.right_legs11 = root.m_171324_("right_legs11");
/*  76 */     this.body12 = root.m_171324_("body12");
/*  77 */     this.right_legs12 = root.m_171324_("right_legs12");
/*  78 */     this.left_legs12 = root.m_171324_("left_legs12");
/*  79 */     this.body13 = root.m_171324_("body13");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  83 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  84 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  85 */     PartDefinition head = partdefinition.m_171599_("head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -22.4222F, -29.3099F));
/*  86 */     PartDefinition head_r1 = head.m_171599_("head_r1", 
/*  87 */         CubeListBuilder.m_171558_().m_171514_(0, 20).m_171488_(-4.2F, 3.25F, -2.9767F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(0, 20).m_171488_(-5.0F, 1.15F, -2.5767F, 1.0F, 3.0F, 10.0F, new CubeDeformation(-0.1F)).m_171514_(0, 20).m_171480_()
/*  88 */         .m_171488_(3.2F, 3.25F, -2.9767F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 20).m_171480_().m_171488_(4.0F, 1.15F, -2.5767F, 1.0F, 3.0F, 10.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(0, 0)
/*  89 */         .m_171480_().m_171488_(4.0F, -2.75F, -1.9767F, 2.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171488_(-6.0F, -2.75F, -1.9767F, 2.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(42, 5)
/*  90 */         .m_171488_(-3.5F, -1.75F, -4.0767F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.01F)).m_171514_(0, 0).m_171488_(-4.5F, -4.25F, 7.0233F, 9.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 20)
/*  91 */         .m_171488_(-3.5F, 2.75F, 6.5233F, 7.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)).m_171514_(0, 20).m_171488_(-3.5F, 4.25F, -3.9767F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  92 */         .m_171488_(-5.0F, -4.25F, -3.4767F, 10.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.0F, -5.25F, -2.4767F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  93 */         .m_171488_(-4.5F, -3.75F, -4.9767F, 9.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  94 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 0.5236F, 0.0F, 0.0F));
/*  95 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171480_().m_171488_(7.1935F, -5.343F, 1.5519F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  96 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 2.0839F, 0.1886F, 3.0312F));
/*  97 */     PartDefinition head_r3 = head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(7, 58).m_171480_().m_171488_(4.2717F, 0.1476F, -7.3773F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  98 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 2.0642F, 0.6591F, 2.6779F));
/*  99 */     PartDefinition head_r4 = head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171480_().m_171488_(7.2345F, -3.0397F, -3.2656F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 100 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 2.7821F, 0.1886F, 3.0312F));
/* 101 */     PartDefinition head_r5 = head.m_171599_("head_r5", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171488_(-8.1935F, -5.343F, 1.5519F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), 
/* 102 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 2.0839F, -0.1886F, -3.0312F));
/* 103 */     PartDefinition head_r6 = head.m_171599_("head_r6", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171488_(-8.2345F, -3.0397F, -3.2656F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), 
/* 104 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 2.7821F, -0.1886F, -3.0312F));
/* 105 */     PartDefinition head_r7 = head.m_171599_("head_r7", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-9.3944F, 7.6726F, -1.8216F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 106 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 1.3439F, -0.3378F, -0.2042F));
/* 107 */     PartDefinition head_r8 = head.m_171599_("head_r8", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-9.2233F, 0.3533F, -13.6658F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 108 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 1.3963F, 1.0472F, 1.5708F));
/* 109 */     PartDefinition head_r9 = head.m_171599_("head_r9", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(8.3944F, 7.6726F, -1.8216F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 110 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 1.3439F, 0.3378F, 0.2042F));
/* 111 */     PartDefinition head_r10 = head.m_171599_("head_r10", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(8.2233F, 0.3533F, -13.6658F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 112 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 1.3963F, -1.0472F, -1.5708F));
/* 113 */     PartDefinition head_r11 = head.m_171599_("head_r11", CubeListBuilder.m_171558_().m_171514_(7, 58).m_171488_(-5.2717F, 0.1476F, -7.3773F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), 
/* 114 */         PartPose.m_171423_(0.0F, 3.7722F, -7.7134F, 2.0642F, -0.6591F, -2.6779F));
/* 115 */     PartDefinition head_r12 = head.m_171599_("head_r12", 
/* 116 */         CubeListBuilder.m_171558_().m_171514_(6, 24).m_171480_().m_171488_(-5.0F, -4.25F, -3.0767F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(12, 27).m_171480_()
/* 117 */         .m_171488_(-3.0F, -3.75F, -5.3767F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(12, 30).m_171480_().m_171488_(-3.0F, -4.25F, -3.8767F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(12, 27)
/* 118 */         .m_171488_(1.0F, -3.75F, -5.3767F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)).m_171514_(12, 30).m_171488_(1.0F, -4.25F, -3.8767F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).m_171514_(6, 24)
/* 119 */         .m_171488_(1.0F, -4.25F, -3.0767F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.2F)), 
/* 120 */         PartPose.m_171423_(0.5F, 3.4722F, -7.7134F, 0.5236F, 0.0F, 0.0F));
/* 121 */     PartDefinition mouse = head.m_171599_("mouse", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.5F, 0.6222F, -12.6901F));
/* 122 */     PartDefinition mouse_r1 = mouse.m_171599_("mouse_r1", 
/* 123 */         CubeListBuilder.m_171558_().m_171514_(48, 0).m_171488_(-3.0F, -1.75F, -5.9767F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(48, 0).m_171488_(1.0F, -2.25F, -5.4767F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(48, 0).m_171480_()
/* 124 */         .m_171488_(-4.5F, -1.75F, -3.9767F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(48, 0).m_171488_(2.5F, -1.75F, -3.9767F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(48, 0)
/* 125 */         .m_171488_(3.0F, -0.25F, -3.4767F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(48, 0).m_171488_(2.5F, 1.25F, -3.9767F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(48, 0)
/* 126 */         .m_171488_(2.0F, 2.25F, -4.9767F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(48, 0).m_171480_().m_171488_(-4.0F, -2.25F, -5.4767F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(48, 0).m_171480_()
/* 127 */         .m_171488_(-5.0F, -0.25F, -3.4767F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(48, 0).m_171480_().m_171488_(-4.0F, 2.25F, -4.9767F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(48, 0)
/* 128 */         .m_171480_().m_171488_(-4.5F, 1.25F, -3.9767F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(48, 0).m_171488_(-3.0F, 3.25F, -5.9767F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 129 */         PartPose.m_171423_(0.5F, 3.15F, 4.9767F, 0.5236F, 0.0F, 0.0F));
/* 130 */     PartDefinition mouse_r2 = mouse.m_171599_("mouse_r2", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171480_().m_171488_(-2.0563F, -0.8978F, -1.7544F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 131 */         PartPose.m_171423_(0.5F, 4.7602F, 1.6421F, 0.7589F, 0.7574F, 0.5775F));
/* 132 */     PartDefinition mouse_r3 = mouse.m_171599_("mouse_r3", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171480_().m_171488_(-1.5327F, -0.7978F, -1.3405F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 133 */         PartPose.m_171423_(0.5F, 4.7602F, 1.6421F, 0.588F, 0.4478F, 0.281F));
/* 134 */     PartDefinition mouse_r4 = mouse.m_171599_("mouse_r4", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171480_().m_171488_(-0.9575F, -0.7022F, -1.0129F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 135 */         PartPose.m_171423_(0.5F, 4.7602F, 1.6421F, 0.5253F, 0.0756F, 0.0437F));
/* 136 */     PartDefinition mouse_r5 = mouse.m_171599_("mouse_r5", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171488_(-0.0425F, -0.7022F, -1.0129F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 137 */         PartPose.m_171423_(0.5F, 4.7602F, 1.6421F, 0.5253F, -0.0756F, -0.0437F));
/* 138 */     PartDefinition mouse_r6 = mouse.m_171599_("mouse_r6", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171488_(0.5327F, -0.7978F, -1.3405F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 139 */         PartPose.m_171423_(0.5F, 4.7602F, 1.6421F, 0.588F, -0.4478F, -0.281F));
/* 140 */     PartDefinition mouse_r7 = mouse.m_171599_("mouse_r7", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171488_(1.0563F, -0.8978F, -1.7544F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 141 */         PartPose.m_171423_(0.5F, 4.7602F, 1.6421F, 0.7589F, -0.7574F, -0.5775F));
/* 142 */     PartDefinition mouse_r8 = mouse.m_171599_("mouse_r8", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171488_(-0.9426F, -1.0F, -0.6386F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 143 */         PartPose.m_171423_(2.1286F, 7.173F, 3.9534F, 0.588F, -0.4478F, -0.281F));
/* 144 */     PartDefinition mouse_r9 = mouse.m_171599_("mouse_r9", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171488_(-0.0381F, -1.1F, -0.5413F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 145 */         PartPose.m_171423_(2.1286F, 7.173F, 3.9534F, 0.7589F, -0.7574F, -0.5775F));
/* 146 */     PartDefinition mouse_r10 = mouse.m_171599_("mouse_r10", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171480_().m_171488_(-0.0574F, -1.0F, -0.6386F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 147 */         PartPose.m_171423_(-1.1286F, 7.173F, 3.9534F, 0.588F, 0.4478F, 0.281F));
/* 148 */     PartDefinition mouse_r11 = mouse.m_171599_("mouse_r11", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171480_().m_171488_(-0.9619F, -1.1F, -0.5413F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 149 */         PartPose.m_171423_(-1.1286F, 7.173F, 3.9534F, 0.7589F, 0.7574F, 0.5775F));
/* 150 */     PartDefinition mouse_r12 = mouse.m_171599_("mouse_r12", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171480_().m_171488_(-0.6849F, 2.25F, -4.1284F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 151 */         PartPose.m_171423_(0.5F, 2.95F, 4.9767F, 0.5253F, 0.0756F, 0.0437F));
/* 152 */     PartDefinition mouse_r13 = mouse.m_171599_("mouse_r13", CubeListBuilder.m_171558_().m_171514_(43, 0).m_171488_(-0.3151F, 2.25F, -4.1284F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 153 */         PartPose.m_171423_(0.5F, 2.95F, 4.9767F, 0.5253F, -0.0756F, -0.0437F));
/* 154 */     PartDefinition body1 = partdefinition.m_171599_("body1", CubeListBuilder.m_171558_(), PartPose.m_171419_(-11.6209F, -24.867F, -21.6362F));
/* 155 */     PartDefinition body_r1 = body1.m_171599_("body_r1", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-2.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 156 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5054F, 0.691F, 1.741F));
/* 157 */     PartDefinition body_r2 = body1.m_171599_("body_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(1.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 158 */         PartPose.m_171423_(23.2418F, 0.0F, 0.0F, 1.5054F, -0.691F, -1.741F));
/* 159 */     PartDefinition body_r3 = body1.m_171599_("body_r3", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(1.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 160 */         PartPose.m_171423_(23.2418F, 0.0F, 0.0F, 1.6751F, 0.1671F, 0.2024F));
/* 161 */     PartDefinition body_r4 = body1.m_171599_("body_r4", 
/* 162 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(4.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171514_(2, 22).m_171480_().m_171488_(-3.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false)
/* 163 */         .m_171514_(0, 0).m_171480_().m_171488_(-4.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 2).m_171480_().m_171488_(-3.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F))
/* 164 */         .m_171555_(false).m_171514_(2, 2).m_171480_().m_171488_(-5.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 165 */         PartPose.m_171423_(10.6209F, 1.2298F, 17.2927F, 0.3491F, 0.0F, 0.0F));
/* 166 */     PartDefinition body_r5 = body1.m_171599_("body_r5", CubeListBuilder.m_171558_().m_171514_(2, 0).m_171480_().m_171488_(-6.6F, -12.0F, -15.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 167 */         PartPose.m_171423_(13.1209F, 1.9138F, 15.4133F, 0.3491F, 0.0F, 0.0F));
/* 168 */     PartDefinition body_r6 = body1.m_171599_("body_r6", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-2.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 169 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.6751F, -0.1671F, -0.2024F));
/* 170 */     PartDefinition body2 = partdefinition.m_171599_("body2", 
/* 171 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(2.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171514_(2, 22).m_171480_().m_171488_(-5.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false)
/* 172 */         .m_171514_(0, 0).m_171480_().m_171488_(-6.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 0).m_171480_().m_171488_(-6.1F, -12.0F, -17.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F))
/* 173 */         .m_171555_(false).m_171514_(2, 2).m_171480_().m_171488_(-5.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_().m_171488_(-7.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F))
/* 174 */         .m_171555_(false), 
/* 175 */         PartPose.m_171419_(1.0F, -17.9202F, 3.8969F));
/* 176 */     PartDefinition body_r7 = body2.m_171599_("body_r7", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(1.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 177 */         PartPose.m_171423_(10.6209F, -7.07F, -15.8292F, 1.3241F, 0.2261F, 0.1332F));
/* 178 */     PartDefinition body_r8 = body2.m_171599_("body_r8", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(1.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 179 */         PartPose.m_171423_(10.6209F, -7.07F, -15.8292F, 1.6186F, -1.0326F, -1.8283F));
/* 180 */     PartDefinition body_r9 = body2.m_171599_("body_r9", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-2.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 181 */         PartPose.m_171423_(-12.6209F, -7.07F, -15.8292F, 1.6186F, 1.0326F, 1.8283F));
/* 182 */     PartDefinition body_r10 = body2.m_171599_("body_r10", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-2.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 183 */         PartPose.m_171423_(-12.6209F, -7.07F, -15.8292F, 1.3241F, -0.2261F, -0.1332F));
/* 184 */     PartDefinition body3 = partdefinition.m_171599_("body3", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.0F, -6.3058F, 6.5791F));
/* 185 */     PartDefinition body_r11 = body3.m_171599_("body_r11", 
/* 186 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171480_().m_171488_(-7.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_()
/* 187 */         .m_171488_(-5.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-6.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 22)
/* 188 */         .m_171480_().m_171488_(-5.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171488_(2.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)), 
/* 189 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.5236F, 0.0F, 0.0F));
/* 190 */     PartDefinition body_r12 = body3.m_171599_("body_r12", CubeListBuilder.m_171558_().m_171514_(2, 0).m_171480_().m_171488_(-6.6F, -12.0F, -15.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 191 */         PartPose.m_171423_(0.5F, -1.0F, -1.7321F, -0.5236F, 0.0F, 0.0F));
/* 192 */     PartDefinition body_r13 = body3.m_171599_("body_r13", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(1.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 193 */         PartPose.m_171423_(10.6209F, -14.0374F, -10.1735F, 0.7854F, 0.2618F, 0.0F));
/* 194 */     PartDefinition body_r14 = body3.m_171599_("body_r14", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(1.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 195 */         PartPose.m_171423_(10.6209F, -14.0374F, -10.1735F, 2.9671F, -1.4399F, 3.1416F));
/* 196 */     PartDefinition body_r15 = body3.m_171599_("body_r15", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-2.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 197 */         PartPose.m_171423_(-12.6209F, -14.0374F, -10.1735F, 2.9671F, 1.4399F, -3.1416F));
/* 198 */     PartDefinition body_r16 = body3.m_171599_("body_r16", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-2.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 199 */         PartPose.m_171423_(-12.6209F, -14.0374F, -10.1735F, 0.7854F, -0.2618F, 0.0F));
/* 200 */     PartDefinition body4 = partdefinition.m_171599_("body4", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.0F, 5.7315F, -3.7988F));
/* 201 */     PartDefinition body_r17 = body4.m_171599_("body_r17", 
/* 202 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171480_().m_171488_(-7.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_()
/* 203 */         .m_171488_(-5.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 22).m_171480_().m_171488_(-5.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 204 */         .m_171488_(-6.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 2).m_171488_(2.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)), 
/* 205 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -1.309F, 0.0F, 0.0F));
/* 206 */     PartDefinition body_r18 = body4.m_171599_("body_r18", CubeListBuilder.m_171558_().m_171514_(2, 0).m_171480_().m_171488_(-6.6F, -12.0F, -15.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 207 */         PartPose.m_171423_(0.5F, -1.9319F, -0.5176F, -1.309F, 0.0F, 0.0F));
/* 208 */     PartDefinition body_r19 = body4.m_171599_("body_r19", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(12.8305F, 1.9239F, -6.0431F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 209 */         PartPose.m_171423_(-1.0F, -17.1197F, 2.7322F, 0.425F, 0.2457F, -0.0914F));
/* 210 */     PartDefinition body_r20 = body4.m_171599_("body_r20", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(0.0124F, -0.467F, -15.2327F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 211 */         PartPose.m_171423_(-1.0F, -17.1197F, 2.7322F, -2.0897F, -1.1989F, 1.9382F));
/* 212 */     PartDefinition body_r21 = body4.m_171599_("body_r21", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-1.0124F, -0.467F, -15.2327F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 213 */         PartPose.m_171423_(-1.0F, -17.1197F, 2.7322F, -2.0897F, 1.1989F, -1.9382F));
/* 214 */     PartDefinition body_r22 = body4.m_171599_("body_r22", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-13.8305F, 1.9239F, -6.0431F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 215 */         PartPose.m_171423_(-1.0F, -17.1197F, 2.7322F, 0.425F, -0.2457F, 0.0914F));
/* 216 */     PartDefinition body5 = partdefinition.m_171599_("body5", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.0F, 6.9049F, -19.6487F));
/* 217 */     PartDefinition body_r23 = body5.m_171599_("body_r23", 
/* 218 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171480_().m_171488_(-7.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_()
/* 219 */         .m_171488_(-5.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-6.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 22)
/* 220 */         .m_171480_().m_171488_(-5.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171488_(2.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)), 
/* 221 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -2.0944F, 0.0F, 0.0F));
/* 222 */     PartDefinition body_r24 = body5.m_171599_("body_r24", CubeListBuilder.m_171558_().m_171514_(2, 0).m_171480_().m_171488_(-6.6F, -12.0F, -15.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 223 */         PartPose.m_171423_(0.5F, -1.7321F, 1.0F, -2.0944F, 0.0F, 0.0F));
/* 224 */     PartDefinition body_r25 = body5.m_171599_("body_r25", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(12.8305F, 1.9239F, -6.0431F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 225 */         PartPose.m_171423_(-1.0F, -10.1735F, 14.0374F, 0.5148F, 0.2527F, -0.0692F));
/* 226 */     PartDefinition body_r26 = body5.m_171599_("body_r26", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(0.0124F, -0.467F, -15.2327F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 227 */         PartPose.m_171423_(-1.0F, -10.1735F, 14.0374F, -2.1986F, -1.2788F, 2.0414F));
/* 228 */     PartDefinition body_r27 = body5.m_171599_("body_r27", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-1.0124F, -0.467F, -15.2327F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 229 */         PartPose.m_171423_(-1.0F, -10.1735F, 14.0374F, -2.1986F, 1.2788F, -2.0414F));
/* 230 */     PartDefinition body_r28 = body5.m_171599_("body_r28", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-13.8305F, 1.9239F, -6.0431F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 231 */         PartPose.m_171423_(-1.0F, -10.1735F, 14.0374F, 0.5148F, -0.2527F, 0.0692F));
/* 232 */     PartDefinition body6 = partdefinition.m_171599_("body6", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.0F, 21.6419F, -16.2736F));
/* 233 */     PartDefinition body_r29 = body6.m_171599_("body_r29", 
/* 234 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171480_().m_171488_(-7.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_()
/* 235 */         .m_171488_(-5.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-6.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 22)
/* 236 */         .m_171480_().m_171488_(-5.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171488_(2.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)), 
/* 237 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -1.7017F, 0.0F, 0.0F));
/* 238 */     PartDefinition body_r30 = body6.m_171599_("body_r30", CubeListBuilder.m_171558_().m_171514_(2, 0).m_171480_().m_171488_(-6.6F, -12.0F, -15.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 239 */         PartPose.m_171423_(0.5F, -1.9829F, 0.2611F, -1.7017F, 0.0F, 0.0F));
/* 240 */     PartDefinition body_r31 = body6.m_171599_("body_r31", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(12.8305F, 1.9239F, -6.0431F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 241 */         PartPose.m_171423_(-1.0F, -14.771F, 9.0757F, 0.7854F, 0.2618F, 0.0F));
/* 242 */     PartDefinition body_r32 = body6.m_171599_("body_r32", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(0.0124F, -0.467F, -15.2327F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 243 */         PartPose.m_171423_(-1.0F, -14.771F, 9.0757F, 2.9671F, -1.4399F, 3.1416F));
/* 244 */     PartDefinition body_r33 = body6.m_171599_("body_r33", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-1.0124F, -0.467F, -15.2327F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 245 */         PartPose.m_171423_(-1.0F, -14.771F, 9.0757F, 2.9671F, 1.4399F, -3.1416F));
/* 246 */     PartDefinition body_r34 = body6.m_171599_("body_r34", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-13.8305F, 1.9239F, -6.0431F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 247 */         PartPose.m_171423_(-1.0F, -14.771F, 9.0757F, 0.7854F, -0.2618F, 0.0F));
/* 248 */     PartDefinition body7 = partdefinition.m_171599_("body7", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.0F, 32.3403F, 2.7031F));
/* 249 */     PartDefinition body_r35 = body7.m_171599_("body_r35", 
/* 250 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171480_().m_171488_(-7.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_()
/* 251 */         .m_171488_(-5.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-6.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 22)
/* 252 */         .m_171480_().m_171488_(-5.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171488_(2.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)), 
/* 253 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.9163F, 0.0F, 0.0F));
/* 254 */     PartDefinition body_r36 = body7.m_171599_("body_r36", CubeListBuilder.m_171558_().m_171514_(2, 0).m_171480_().m_171488_(-6.6F, -12.0F, -15.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 255 */         PartPose.m_171423_(0.5F, -1.5867F, -1.2175F, -0.9163F, 0.0F, 0.0F));
/* 256 */     PartDefinition left_leg7 = partdefinition.m_171599_("left_leg7", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.6209F, 14.2606F, 0.2627F, -0.9163F, 0.0F, 0.0F));
/* 257 */     PartDefinition right_leg8_r1 = left_leg7.m_171599_("right_leg8_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(12.8305F, 1.9239F, -6.0431F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 258 */         PartPose.m_171423_(-4.6209F, 2.0F, 0.0F, 1.933F, 0.1096F, 0.2382F));
/* 259 */     PartDefinition right_leg8_r2 = left_leg7.m_171599_("right_leg8_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(0.0124F, -0.467F, -15.2327F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 260 */         PartPose.m_171423_(-4.6209F, 2.0F, 0.0F, 1.4571F, -0.4323F, -1.715F));
/* 261 */     PartDefinition right_leg7 = partdefinition.m_171599_("right_leg7", CubeListBuilder.m_171558_(), PartPose.m_171423_(-4.6209F, 14.2606F, 0.2627F, -0.9163F, 0.0F, 0.0F));
/* 262 */     PartDefinition right_leg7_r1 = right_leg7.m_171599_("right_leg7_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-13.8305F, 1.9239F, -6.0431F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 263 */         PartPose.m_171423_(4.6209F, 2.0F, 0.0F, 1.933F, -0.1096F, -0.2382F));
/* 264 */     PartDefinition right_leg7_r2 = right_leg7.m_171599_("right_leg7_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-1.0124F, -0.467F, -15.2327F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 265 */         PartPose.m_171423_(4.6209F, 2.0F, 0.0F, 1.4571F, 0.4323F, 1.715F));
/* 266 */     PartDefinition body8 = partdefinition.m_171599_("body8", CubeListBuilder.m_171558_(), PartPose.m_171419_(1.0F, 25.8238F, 24.0693F));
/* 267 */     PartDefinition body_r37 = body8.m_171599_("body_r37", 
/* 268 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171480_().m_171488_(-7.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_()
/* 269 */         .m_171488_(-5.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-6.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 22)
/* 270 */         .m_171480_().m_171488_(-5.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171488_(2.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)), 
/* 271 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.1309F, 0.0F, 0.0F));
/* 272 */     PartDefinition body_r38 = body8.m_171599_("body_r38", CubeListBuilder.m_171558_().m_171514_(2, 0).m_171480_().m_171488_(-6.6F, -12.0F, -15.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 273 */         PartPose.m_171423_(0.5F, -0.2611F, -1.9829F, -0.1309F, 0.0F, 0.0F));
/* 274 */     PartDefinition right_leg8 = partdefinition.m_171599_("right_leg8", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.6209F, 14.7652F, 9.5594F, -0.1309F, 0.0F, 0.0F));
/* 275 */     PartDefinition left_leg9_r1 = right_leg8.m_171599_("left_leg9_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(7.66F, 1.4369F, -8.9795F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 276 */         PartPose.m_171423_(1.0F, 0.0F, 0.0F, 1.3241F, 0.2261F, 0.1332F));
/* 277 */     PartDefinition left_leg9_r2 = right_leg8.m_171599_("left_leg9_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(-0.2454F, 0.2483F, -9.3152F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 278 */         PartPose.m_171423_(1.0F, 0.0F, 0.0F, 1.6186F, -1.0326F, -1.8283F));
/* 279 */     PartDefinition left_leg8 = partdefinition.m_171599_("left_leg8", CubeListBuilder.m_171558_(), PartPose.m_171423_(-4.6209F, 14.7652F, 9.5594F, -0.1309F, 0.0F, 0.0F));
/* 280 */     PartDefinition left_leg8_r1 = left_leg8.m_171599_("left_leg8_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-8.66F, 1.4369F, -8.9795F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 281 */         PartPose.m_171423_(-1.0F, 0.0F, 0.0F, 1.3241F, -0.2261F, -0.1332F));
/* 282 */     PartDefinition left_leg8_r2 = left_leg8.m_171599_("left_leg8_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-0.7546F, 0.2483F, -9.3152F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 283 */         PartPose.m_171423_(-1.0F, 0.0F, 0.0F, 1.6186F, 1.0326F, 1.8283F));
/* 284 */     PartDefinition body9 = partdefinition.m_171599_("body9", 
/* 285 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(2.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171514_(2, 22).m_171480_().m_171488_(-5.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false)
/* 286 */         .m_171514_(0, 0).m_171480_().m_171488_(-6.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 0).m_171480_().m_171488_(-6.1F, -12.0F, -17.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F))
/* 287 */         .m_171555_(false).m_171514_(2, 2).m_171480_().m_171488_(-5.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_().m_171488_(-7.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F))
/* 288 */         .m_171555_(false), 
/* 289 */         PartPose.m_171419_(1.0F, 23.8897F, 35.2249F));
/* 290 */     PartDefinition left_leg9 = partdefinition.m_171599_("left_leg9", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.6209F, 14.8197F, 19.3956F));
/* 291 */     PartDefinition right_leg10_r1 = left_leg9.m_171599_("right_leg10_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(1.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 292 */         PartPose.m_171423_(7.0F, 2.0F, 0.0F, 1.3241F, 0.2261F, 0.1332F));
/* 293 */     PartDefinition right_leg10_r2 = left_leg9.m_171599_("right_leg10_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(1.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 294 */         PartPose.m_171423_(7.0F, 2.0F, 0.0F, 1.6186F, -1.0326F, -1.8283F));
/* 295 */     PartDefinition right_leg9 = partdefinition.m_171599_("right_leg9", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.6209F, 14.8197F, 19.3956F));
/* 296 */     PartDefinition right_leg9_r1 = right_leg9.m_171599_("right_leg9_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-2.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 297 */         PartPose.m_171423_(-7.0F, 2.0F, 0.0F, 1.3241F, -0.2261F, -0.1332F));
/* 298 */     PartDefinition right_leg9_r2 = right_leg9.m_171599_("right_leg9_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-2.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 299 */         PartPose.m_171423_(-7.0F, 2.0F, 0.0F, 1.6186F, 1.0326F, 1.8283F));
/* 300 */     PartDefinition body10 = partdefinition.m_171599_("body10", 
/* 301 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171488_(2.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171514_(2, 22).m_171480_().m_171488_(-5.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false)
/* 302 */         .m_171514_(0, 0).m_171480_().m_171488_(-6.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 0).m_171480_().m_171488_(-6.1F, -12.0F, -17.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F))
/* 303 */         .m_171555_(false).m_171514_(2, 2).m_171480_().m_171488_(-5.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_().m_171488_(-7.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F))
/* 304 */         .m_171555_(false), 
/* 305 */         PartPose.m_171419_(1.0F, 23.8897F, 45.2249F));
/* 306 */     PartDefinition right_leg10 = partdefinition.m_171599_("right_leg10", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.6209F, 14.8197F, 29.3956F));
/* 307 */     PartDefinition left_leg11_r1 = right_leg10.m_171599_("left_leg11_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(1.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 308 */         PartPose.m_171423_(7.0F, 2.0F, 0.0F, 1.3241F, 0.2261F, 0.1332F));
/* 309 */     PartDefinition left_leg11_r2 = right_leg10.m_171599_("left_leg11_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(1.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 310 */         PartPose.m_171423_(7.0F, 2.0F, 0.0F, 1.6186F, -1.0326F, -1.8283F));
/* 311 */     PartDefinition left_leg10 = partdefinition.m_171599_("left_leg10", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.6209F, 14.8197F, 29.3956F));
/* 312 */     PartDefinition left_leg10_r1 = left_leg10.m_171599_("left_leg10_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-2.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 313 */         PartPose.m_171423_(-7.0F, 2.0F, 0.0F, 1.3241F, -0.2261F, -0.1332F));
/* 314 */     PartDefinition left_leg10_r2 = left_leg10.m_171599_("left_leg10_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-2.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 315 */         PartPose.m_171423_(-7.0F, 2.0F, 0.0F, 1.6186F, 1.0326F, 1.8283F));
/* 316 */     PartDefinition body11 = partdefinition.m_171599_("body11", 
/* 317 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171480_().m_171488_(-5.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_()
/* 318 */         .m_171488_(-3.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 0).m_171480_().m_171488_(-4.1F, -12.0F, -17.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(0, 0)
/* 319 */         .m_171480_().m_171488_(-4.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 22).m_171480_().m_171488_(-3.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false)
/* 320 */         .m_171514_(2, 2).m_171488_(4.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)), 
/* 321 */         PartPose.m_171419_(-1.0F, 23.8897F, 55.2249F));
/* 322 */     PartDefinition left_legs11 = partdefinition.m_171599_("left_legs11", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.6209F, 14.8197F, 39.3956F));
/* 323 */     PartDefinition right_legs12_r1 = left_legs11.m_171599_("right_legs12_r1", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(1.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 324 */         PartPose.m_171423_(7.0F, 2.0F, 0.0F, 1.6186F, -1.0326F, -1.8283F));
/* 325 */     PartDefinition right_legs12_r2 = left_legs11.m_171599_("right_legs12_r2", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(1.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 326 */         PartPose.m_171423_(7.0F, 2.0F, 0.0F, 1.3241F, 0.2261F, 0.1332F));
/* 327 */     PartDefinition right_legs11 = partdefinition.m_171599_("right_legs11", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.6209F, 14.8197F, 39.3956F));
/* 328 */     PartDefinition right_legs11_r1 = right_legs11.m_171599_("right_legs11_r1", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-2.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 329 */         PartPose.m_171423_(-7.0F, 2.0F, 0.0F, 1.6186F, 1.0326F, 1.8283F));
/* 330 */     PartDefinition right_legs11_r2 = right_legs11.m_171599_("right_legs11_r2", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-2.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 331 */         PartPose.m_171423_(-7.0F, 2.0F, 0.0F, 1.3241F, -0.2261F, -0.1332F));
/* 332 */     PartDefinition body12 = partdefinition.m_171599_("body12", 
/* 333 */         CubeListBuilder.m_171558_().m_171514_(2, 2).m_171480_().m_171488_(-5.1F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171480_()
/* 334 */         .m_171488_(-3.1F, -12.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 0).m_171480_().m_171488_(-4.1F, -12.0F, -17.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(2, 0)
/* 335 */         .m_171480_().m_171488_(-3.1F, -11.0F, -14.1F, 8.2F, 5.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-4.1F, -12.0F, -26.1F, 10.2F, 7.2F, 3.2F, new CubeDeformation(-0.1F)).m_171555_(false)
/* 336 */         .m_171514_(2, 22).m_171480_().m_171488_(-3.1F, -5.5F, -25.1F, 8.2F, 1.2F, 10.2F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 2).m_171488_(4.9F, -11.4F, -25.1F, 2.2F, 6.2F, 10.2F, new CubeDeformation(0.0F)), 
/* 337 */         PartPose.m_171419_(-1.0F, 23.8897F, 65.2249F));
/* 338 */     PartDefinition right_legs12 = partdefinition.m_171599_("right_legs12", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.6209F, 14.8197F, 49.3956F));
/* 339 */     PartDefinition left_legs13_r1 = right_legs12.m_171599_("left_legs13_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(1.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)), 
/* 340 */         PartPose.m_171423_(7.0F, 2.0F, 0.0F, 1.3241F, 0.2261F, 0.1332F));
/* 341 */     PartDefinition left_legs13_r2 = right_legs12.m_171599_("left_legs13_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171488_(1.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)), 
/* 342 */         PartPose.m_171423_(7.0F, 2.0F, 0.0F, 1.6186F, -1.0326F, -1.8283F));
/* 343 */     PartDefinition left_legs12 = partdefinition.m_171599_("left_legs12", CubeListBuilder.m_171558_(), PartPose.m_171419_(-4.6209F, 14.8197F, 49.3956F));
/* 344 */     PartDefinition left_legs12_r1 = left_legs12.m_171599_("left_legs12_r1", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171480_().m_171488_(-2.6056F, -0.2029F, -8.1699F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 345 */         PartPose.m_171423_(-7.0F, 2.0F, 0.0F, 1.3241F, -0.2261F, -0.1332F));
/* 346 */     PartDefinition left_legs12_r2 = left_legs12.m_171599_("left_legs12_r2", CubeListBuilder.m_171558_().m_171514_(2, 53).m_171480_().m_171488_(-2.5292F, -2.4677F, -3.8862F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 347 */         PartPose.m_171423_(-7.0F, 2.0F, 0.0F, 1.6186F, 1.0326F, 1.8283F));
/* 348 */     PartDefinition body13 = partdefinition.m_171599_("body13", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 10.6556F, 58.4444F));
/* 349 */     PartDefinition body_r39 = body13.m_171599_("body_r39", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171480_().m_171488_(5.3003F, 0.4436F, 0.3669F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 350 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.5733F, 0.218F, 3.1319F));
/* 351 */     PartDefinition body_r40 = body13.m_171599_("body_r40", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171480_().m_171488_(5.3413F, 0.6314F, -7.8928F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 352 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.0118F, 0.218F, 3.1319F));
/* 353 */     PartDefinition body_r41 = body13.m_171599_("body_r41", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171480_().m_171488_(7.6849F, -3.6895F, -11.6034F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 354 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -2.3017F, -0.1166F, 2.9568F));
/* 355 */     PartDefinition body_r42 = body13.m_171599_("body_r42", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171488_(-6.3003F, 0.4436F, 0.3669F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), 
/* 356 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.5733F, -0.218F, -3.1319F));
/* 357 */     PartDefinition body_r43 = body13.m_171599_("body_r43", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171488_(-6.3413F, 0.6314F, -7.8928F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), 
/* 358 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -3.0118F, -0.218F, -3.1319F));
/* 359 */     PartDefinition body_r44 = body13.m_171599_("body_r44", CubeListBuilder.m_171558_().m_171514_(4, 55).m_171488_(-8.6849F, -3.6895F, -11.6034F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), 
/* 360 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -2.3017F, 0.1166F, -2.9568F));
/* 361 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 366 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 367 */     this.body1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 368 */     this.body2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 369 */     this.body3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 370 */     this.body4.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 371 */     this.body5.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 372 */     this.body6.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 373 */     this.body7.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 374 */     this.left_leg7.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 375 */     this.right_leg7.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 376 */     this.body8.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 377 */     this.right_leg8.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 378 */     this.left_leg8.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 379 */     this.body9.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 380 */     this.left_leg9.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 381 */     this.right_leg9.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 382 */     this.body10.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 383 */     this.right_leg10.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 384 */     this.left_leg10.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 385 */     this.body11.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 386 */     this.left_legs11.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 387 */     this.right_legs11.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 388 */     this.body12.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 389 */     this.right_legs12.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 390 */     this.left_legs12.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 391 */     this.body13.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 395 */     this.right_leg10.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 396 */     this.left_legs11.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 397 */     this.left_legs12.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 398 */     this.right_legs11.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 399 */     this.right_legs12.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 400 */     this.head.f_104204_ = netHeadYaw / 57.295776F;
/* 401 */     this.head.f_104203_ = headPitch / 57.295776F;
/* 402 */     this.right_leg9.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 403 */     this.right_leg7.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 404 */     this.right_leg8.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 405 */     this.left_leg7.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 406 */     this.left_leg8.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 407 */     this.left_leg9.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 408 */     this.left_leg10.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_6.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */