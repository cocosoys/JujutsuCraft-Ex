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
/*     */ public class Modelclothes_jogo<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_jogo"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart Body;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   public final ModelPart RightLeg2;
/*     */   public final ModelPart LeftLeg2;
/*     */   public final ModelPart bb_main;
/*     */   
/*     */   public Modelclothes_jogo(ModelPart root) {
/*  36 */     this.Head = root.m_171324_("Head");
/*  37 */     this.Body = root.m_171324_("Body");
/*  38 */     this.RightArm = root.m_171324_("RightArm");
/*  39 */     this.LeftArm = root.m_171324_("LeftArm");
/*  40 */     this.RightLeg = root.m_171324_("RightLeg");
/*  41 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*  42 */     this.RightLeg2 = root.m_171324_("RightLeg2");
/*  43 */     this.LeftLeg2 = root.m_171324_("LeftLeg2");
/*  44 */     this.bb_main = root.m_171324_("bb_main");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  48 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  49 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*     */     
/*  51 */     PartDefinition Head = partdefinition.m_171599_("Head", 
/*  52 */         CubeListBuilder.m_171558_().m_171514_(48, 64).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(40, 24).m_171488_(-2.0F, -10.57F, -1.9998F, 4.0F, 2.0F, 5.0F, new CubeDeformation(-0.7F))
/*  53 */         .m_171514_(24, 12).m_171488_(-2.0F, -10.87F, -2.4998F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)).m_171514_(24, 12).m_171488_(-2.0F, -10.87F, 1.0002F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.45F)), 
/*  54 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  55 */     PartDefinition head_r1 = Head.m_171599_("head_r1", CubeListBuilder.m_171558_().m_171514_(66, 42).m_171488_(-1.0F, -0.2681F, -1.346F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.45F)), 
/*  56 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, 0.0436F, 0.0F, 0.0F));
/*  57 */     PartDefinition head_r2 = Head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(40, 27).m_171488_(3.6F, 9.1F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/*  58 */         PartPose.m_171423_(0.2482F, -13.6856F, 1.424F, 0.0F, 0.0F, 0.0436F));
/*  59 */     PartDefinition head_r3 = Head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(40, 27).m_171480_().m_171488_(-4.6F, 9.1F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/*  60 */         PartPose.m_171423_(-0.2482F, -13.6856F, 1.424F, 0.0F, 0.0F, -0.0436F));
/*  61 */     PartDefinition head_r4 = Head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(0, 3).m_171488_(-0.5F, -0.2731F, -1.551F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/*  62 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, -0.2182F, 0.0F, 0.0F));
/*  63 */     PartDefinition head_r5 = Head.m_171599_("head_r5", 
/*  64 */         CubeListBuilder.m_171558_().m_171514_(72, 17).m_171488_(-1.95F, 0.0216F, -2.8792F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(72, 17).m_171488_(-1.85F, -0.4784F, -2.8792F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F))
/*  65 */         .m_171514_(70, 12).m_171488_(-1.75F, -1.8784F, -2.7792F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(72, 17).m_171480_().m_171488_(-0.05F, 0.0216F, -2.8792F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false)
/*  66 */         .m_171514_(72, 17).m_171480_().m_171488_(-0.15F, -0.4784F, -2.8792F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(70, 12).m_171480_()
/*  67 */         .m_171488_(-0.25F, -1.8784F, -2.7792F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false), 
/*  68 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, -0.1745F, 0.0F, 0.0F));
/*     */     
/*  70 */     PartDefinition head_r6 = Head.m_171599_("head_r6", 
/*  71 */         CubeListBuilder.m_171558_().m_171514_(72, 17).m_171488_(-0.9051F, 0.6452F, -2.8047F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(72, 17)
/*  72 */         .m_171488_(-0.8051F, 0.1452F, -2.8047F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(70, 12).m_171488_(-0.7051F, -1.2548F, -2.9047F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)), 
/*  73 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, -0.5661F, 1.1301F, -0.1954F));
/*  74 */     PartDefinition head_r7 = Head.m_171599_("head_r7", 
/*  75 */         CubeListBuilder.m_171558_().m_171514_(72, 17).m_171480_().m_171488_(-1.0949F, 0.6452F, -2.8047F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(72, 17).m_171480_()
/*  76 */         .m_171488_(-1.1949F, 0.1452F, -2.8047F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(70, 12).m_171480_().m_171488_(-1.2949F, -1.2548F, -2.9047F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false), 
/*  77 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, -0.5661F, -1.1301F, 0.1954F));
/*     */     
/*  79 */     PartDefinition head_r8 = Head.m_171599_("head_r8", 
/*  80 */         CubeListBuilder.m_171558_().m_171514_(72, 17).m_171488_(-3.2318F, 0.3236F, -1.7409F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(72, 17)
/*  81 */         .m_171488_(-3.1318F, -0.1764F, -1.7409F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(70, 12).m_171488_(-3.0318F, -1.5764F, -1.6409F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)), 
/*  82 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, 1.7969F, 1.3304F, 1.8536F));
/*  83 */     PartDefinition head_r9 = Head.m_171599_("head_r9", 
/*  84 */         CubeListBuilder.m_171558_().m_171514_(72, 17).m_171488_(-2.7504F, 0.4314F, -2.541F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(72, 17).m_171488_(-2.6504F, -0.0686F, -2.541F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F))
/*  85 */         .m_171514_(70, 12).m_171488_(-2.5504F, -1.4686F, -2.441F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(72, 17).m_171488_(-1.2582F, 0.2392F, -2.9843F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(72, 17)
/*  86 */         .m_171488_(-1.1582F, -0.2608F, -2.9843F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171514_(70, 12).m_171488_(-1.0582F, -1.6608F, -2.8843F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)), 
/*  87 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, 1.666F, 1.3304F, 1.8536F));
/*  88 */     PartDefinition head_r10 = Head.m_171599_("head_r10", 
/*  89 */         CubeListBuilder.m_171558_().m_171514_(72, 17).m_171480_().m_171488_(1.2318F, 0.3236F, -1.7409F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(72, 17).m_171480_()
/*  90 */         .m_171488_(1.1318F, -0.1764F, -1.7409F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(70, 12).m_171480_().m_171488_(1.0318F, -1.5764F, -1.6409F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false), 
/*  91 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, 1.7969F, -1.3304F, -1.8536F));
/*  92 */     PartDefinition head_r11 = Head.m_171599_("head_r11", 
/*  93 */         CubeListBuilder.m_171558_().m_171514_(72, 17).m_171480_().m_171488_(0.7504F, 0.4314F, -2.541F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(72, 17).m_171480_()
/*  94 */         .m_171488_(0.6504F, -0.0686F, -2.541F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(70, 12).m_171480_().m_171488_(0.5504F, -1.4686F, -2.441F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false)
/*  95 */         .m_171514_(72, 17).m_171480_().m_171488_(-0.7418F, 0.2392F, -2.9843F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(72, 17).m_171480_()
/*  96 */         .m_171488_(-0.8418F, -0.2608F, -2.9843F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false).m_171514_(70, 12).m_171480_().m_171488_(-0.9418F, -1.6608F, -2.8843F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.75F)).m_171555_(false), 
/*  97 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, 1.666F, -1.3304F, -1.8536F));
/*  98 */     PartDefinition head_r12 = Head.m_171599_("head_r12", CubeListBuilder.m_171558_().m_171514_(24, 12).m_171480_().m_171488_(-2.108F, -1.9903F, -2.5F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)).m_171555_(false), 
/*  99 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, 0.0F, 1.5708F, 0.0F));
/* 100 */     PartDefinition head_r13 = Head.m_171599_("head_r13", CubeListBuilder.m_171558_().m_171514_(24, 12).m_171488_(-1.892F, -1.9903F, -2.5F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.55F)), 
/* 101 */         PartPose.m_171423_(0.0F, -8.7797F, 0.1421F, 0.0F, -1.5708F, 0.0F));
/* 102 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_().m_171514_(56, 52).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 103 */     PartDefinition Body_r1 = Body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(42, 6).m_171480_().m_171488_(-4.9562F, 2.5912F, -1.8922F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.05F)).m_171555_(false), 
/* 104 */         PartPose.m_171423_(0.0F, 8.8377F, -1.3962F, -0.0894F, -0.0338F, 0.1265F));
/* 105 */     PartDefinition Body_r2 = Body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(66, 33).m_171480_().m_171488_(-2.7978F, 1.9477F, -0.3915F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/* 106 */         PartPose.m_171423_(-5.0285F, 8.9656F, -0.0367F, -3.1213F, -0.9168F, -2.9913F));
/* 107 */     PartDefinition Body_r3 = Body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(40, 58).m_171480_().m_171488_(-1.7978F, -7.3523F, 0.6085F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.75F)).m_171555_(false), 
/* 108 */         PartPose.m_171423_(-5.0285F, 8.9656F, -0.0367F, -3.1213F, -0.9168F, -2.9913F));
/* 109 */     PartDefinition Body_r4 = Body.m_171599_("Body_r4", 
/* 110 */         CubeListBuilder.m_171558_().m_171514_(49, 19).m_171488_(-2.0F, 1.9F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)).m_171514_(40, 57).m_171488_(-1.0F, -7.4F, -0.5F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.75F)), 
/* 111 */         PartPose.m_171423_(-4.3377F, 9.031F, 0.0F, 0.0F, 0.0F, 0.1669F));
/* 112 */     PartDefinition Body_r5 = Body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(66, 33).m_171488_(-0.0022F, 1.9477F, -1.6085F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), 
/* 113 */         PartPose.m_171423_(5.0285F, 8.9656F, 0.0367F, 3.1213F, -0.9168F, 2.9913F));
/* 114 */     PartDefinition Body_r6 = Body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(40, 58).m_171488_(-0.5F, -4.5F, 0.0F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.75F)), 
/* 115 */         PartPose.m_171423_(4.251F, 6.1866F, 1.4016F, 3.0721F, -0.8277F, 3.0529F));
/* 116 */     PartDefinition Body_r7 = Body.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(66, 33).m_171480_().m_171488_(-2.9978F, 1.9477F, -1.6085F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(-5.0285F, 8.9656F, 0.0367F, 3.1213F, 0.9168F, -2.9913F));
/* 118 */     PartDefinition Body_r8 = Body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(42, 45).m_171480_().m_171488_(-1.5994F, -7.275F, -0.9972F, 3.0F, 9.0F, 2.0F, new CubeDeformation(0.75F)).m_171555_(false), 
/* 119 */         PartPose.m_171423_(-1.9999F, 9.0377F, 1.1962F, 3.059F, 0.0494F, -3.0585F));
/* 120 */     PartDefinition Body_r9 = Body.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(42, 6).m_171480_().m_171488_(-2.3785F, 2.2723F, -1.9917F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.05F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(-1.9999F, 9.0377F, 1.1962F, 0.0784F, -0.0528F, 0.1266F));
/* 122 */     PartDefinition Body_r10 = Body.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(40, 58).m_171480_().m_171488_(-0.5F, -4.5F, 0.0F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.75F)).m_171555_(false), 
/* 123 */         PartPose.m_171423_(-4.251F, 6.1866F, 1.4016F, 3.0721F, 0.8277F, -3.0529F));
/* 124 */     PartDefinition Body_r11 = Body.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(42, 6).m_171488_(-2.6215F, 2.2723F, -1.9917F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.05F)), 
/* 125 */         PartPose.m_171423_(1.9999F, 9.0377F, 1.1962F, 0.0784F, 0.0528F, -0.1266F));
/* 126 */     PartDefinition Body_r12 = Body.m_171599_("Body_r12", CubeListBuilder.m_171558_().m_171514_(42, 45).m_171488_(-1.4006F, -7.275F, -0.9972F, 3.0F, 9.0F, 2.0F, new CubeDeformation(0.75F)), 
/* 127 */         PartPose.m_171423_(1.9999F, 9.0377F, 1.1962F, 3.059F, -0.0494F, 3.0585F));
/* 128 */     PartDefinition Body_r13 = Body.m_171599_("Body_r13", CubeListBuilder.m_171558_().m_171514_(66, 33).m_171488_(-0.2022F, 1.9477F, -0.3915F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), 
/* 129 */         PartPose.m_171423_(5.0285F, 8.9656F, -0.0367F, -3.1213F, 0.9168F, 2.9913F));
/* 130 */     PartDefinition Body_r14 = Body.m_171599_("Body_r14", CubeListBuilder.m_171558_().m_171514_(42, 6).m_171488_(-0.0438F, 2.5912F, -1.8922F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.05F)), 
/* 131 */         PartPose.m_171423_(0.0F, 8.8377F, -1.3962F, -0.0894F, 0.0338F, -0.1265F));
/* 132 */     PartDefinition Body_r15 = Body.m_171599_("Body_r15", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171488_(-1.7F, 1.0F, -4.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.55F)).m_171514_(23, 3)
/* 133 */         .m_171488_(0.7F, 1.0F, -4.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.55F)).m_171514_(10, 69).m_171488_(-1.0F, 0.0F, -5.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 134 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, -0.1309F, 0.0F, 0.0F));
/* 135 */     PartDefinition Body_r16 = Body.m_171599_("Body_r16", 
/* 136 */         CubeListBuilder.m_171558_().m_171514_(23, 3).m_171488_(-1.201F, 0.3979F, -2.4936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171514_(23, 3).m_171488_(-3.8625F, -0.9081F, -2.8839F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/* 137 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 1.7555F, -0.7058F, -2.4334F));
/* 138 */     PartDefinition Body_r17 = Body.m_171599_("Body_r17", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171488_(-2.7154F, -2.4685F, -3.2433F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/* 139 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 1.6187F, 0.5625F, -2.4404F));
/* 140 */     PartDefinition Body_r18 = Body.m_171599_("Body_r18", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171488_(0.1558F, -3.6073F, -2.2512F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/* 141 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 3.0272F, 0.6976F, -1.3189F));
/* 142 */     PartDefinition Body_r19 = Body.m_171599_("Body_r19", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171488_(1.7155F, -1.4115F, -4.8203F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/* 143 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 0.7803F, -0.2136F, -0.7936F));
/* 144 */     PartDefinition Body_r20 = Body.m_171599_("Body_r20", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171488_(-1.9145F, -4.195F, -1.004F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/* 145 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 1.8607F, 0.7035F, -2.8383F));
/* 146 */     PartDefinition Body_r21 = Body.m_171599_("Body_r21", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171488_(0.2877F, -2.0233F, -3.6298F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/* 147 */         PartPose.m_171423_(0.5F, 0.572F, 1.5181F, 0.7803F, -0.2136F, -0.7936F));
/* 148 */     PartDefinition Body_r22 = Body.m_171599_("Body_r22", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171488_(0.9835F, 0.0335F, -4.1209F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/* 149 */         PartPose.m_171423_(0.5F, 0.572F, 1.5181F, 0.3657F, -0.025F, -0.6104F));
/* 150 */     PartDefinition Body_r23 = Body.m_171599_("Body_r23", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171488_(-0.512F, -1.3231F, -1.377F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)), 
/* 151 */         PartPose.m_171423_(0.0F, 0.3084F, 2.0507F, 2.4167F, 0.5644F, -1.2768F));
/* 152 */     PartDefinition Body_r24 = Body.m_171599_("Body_r24", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171480_().m_171488_(-1.9835F, 0.0335F, -4.1209F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 153 */         PartPose.m_171423_(-0.5F, 0.572F, 1.5181F, 0.3657F, 0.025F, 0.6104F));
/* 154 */     PartDefinition Body_r25 = Body.m_171599_("Body_r25", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171480_().m_171488_(-1.2877F, -2.0233F, -3.6298F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 155 */         PartPose.m_171423_(-0.5F, 0.572F, 1.5181F, 0.7803F, 0.2136F, 0.7936F));
/* 156 */     PartDefinition Body_r26 = Body.m_171599_("Body_r26", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171480_().m_171488_(-2.7155F, -1.4115F, -4.8203F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 157 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 0.7803F, 0.2136F, 0.7936F));
/* 158 */     PartDefinition Body_r27 = Body.m_171599_("Body_r27", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171480_().m_171488_(0.8006F, -4.2388F, -1.4889F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 159 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 1.8607F, -0.7035F, 2.8383F));
/* 160 */     PartDefinition Body_r28 = Body.m_171599_("Body_r28", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171480_().m_171488_(2.8625F, -0.9081F, -2.8839F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false).m_171514_(23, 3).m_171480_()
/* 161 */         .m_171488_(0.201F, 0.3979F, -2.4936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 1.7555F, 0.7058F, 2.4334F));
/* 162 */     PartDefinition Body_r29 = Body.m_171599_("Body_r29", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171480_().m_171488_(1.7154F, -2.4685F, -3.2433F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 163 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 1.6187F, -0.5625F, 2.4404F));
/* 164 */     PartDefinition Body_r30 = Body.m_171599_("Body_r30", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171480_().m_171488_(-1.1558F, -3.6073F, -2.2512F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 165 */         PartPose.m_171423_(0.0F, 0.572F, 1.5181F, 3.0272F, -0.6976F, 1.3189F));
/* 166 */     PartDefinition Body_r31 = Body.m_171599_("Body_r31", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171480_().m_171488_(-0.5F, -4.037F, -0.2768F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 167 */         PartPose.m_171423_(0.0F, -2.9842F, 1.2442F, -2.7925F, 0.0F, 0.0F));
/* 168 */     PartDefinition Body_r32 = Body.m_171599_("Body_r32", CubeListBuilder.m_171558_().m_171514_(23, 3).m_171480_().m_171488_(-0.488F, -1.3231F, -1.377F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.45F)).m_171555_(false), 
/* 169 */         PartPose.m_171423_(0.0F, 0.3084F, 2.0507F, 2.4167F, -0.5644F, 1.2768F));
/* 170 */     PartDefinition Body_r33 = Body.m_171599_("Body_r33", CubeListBuilder.m_171558_().m_171514_(40, 58).m_171488_(0.7978F, -7.3523F, 0.6085F, 1.0F, 9.0F, 0.0F, new CubeDeformation(0.75F)), 
/* 171 */         PartPose.m_171423_(5.0285F, 8.9656F, -0.0367F, -3.1213F, 0.9168F, 2.9913F));
/* 172 */     PartDefinition Body_r34 = Body.m_171599_("Body_r34", CubeListBuilder.m_171558_().m_171514_(49, 19).m_171480_().m_171488_(-2.0F, 1.9F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)).m_171555_(false).m_171514_(40, 57).m_171480_()
/* 173 */         .m_171488_(-1.0F, -7.4F, -0.5F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.75F)).m_171555_(false), PartPose.m_171423_(4.3377F, 9.031F, 0.0F, 0.0F, 0.0F, -0.1669F));
/* 174 */     PartDefinition Body_r35 = Body.m_171599_("Body_r35", CubeListBuilder.m_171558_().m_171514_(32, 43).m_171480_().m_171488_(-0.2F, 3.0F, 1.6F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.65F)).m_171555_(false), 
/* 175 */         PartPose.m_171423_(0.2617F, -2.4943F, -2.1F, -0.0028F, 0.0447F, -0.0795F));
/* 176 */     PartDefinition Body_r36 = Body.m_171599_("Body_r36", CubeListBuilder.m_171558_().m_171514_(32, 43).m_171488_(-2.8F, 3.0F, 1.6F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.65F)), 
/* 177 */         PartPose.m_171423_(-0.2617F, -2.4943F, -2.1F, -0.0028F, -0.0447F, 0.0795F));
/* 178 */     PartDefinition Body_r37 = Body.m_171599_("Body_r37", CubeListBuilder.m_171558_().m_171514_(32, 45).m_171488_(-4.0897F, -7.0689F, -0.8809F, 3.0F, 9.0F, 2.0F, new CubeDeformation(0.75F)), 
/* 179 */         PartPose.m_171423_(0.0F, 8.8377F, -1.3962F, -0.0898F, -0.0376F, 0.083F));
/* 180 */     PartDefinition Body_r38 = Body.m_171599_("Body_r38", CubeListBuilder.m_171558_().m_171514_(42, 45).m_171488_(1.0897F, -7.0689F, -0.8809F, 3.0F, 9.0F, 2.0F, new CubeDeformation(0.75F)), 
/* 181 */         PartPose.m_171423_(0.0F, 8.8377F, -1.3962F, -0.0898F, 0.0376F, -0.083F));
/* 182 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_().m_171514_(64, 49).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(1, 2)
/* 183 */         .m_171488_(-3.5F, 8.2F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.05F)).m_171514_(40, 56).m_171488_(-2.0F, -1.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(1.35F)), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 184 */     PartDefinition head_r14 = RightArm.m_171599_("head_r14", CubeListBuilder.m_171558_().m_171514_(40, 57).m_171488_(-1.1F, -2.9F, -1.1F, 2.0F, 8.0F, 2.0F, new CubeDeformation(1.35F)), 
/* 185 */         PartPose.m_171423_(-1.0F, 2.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
/* 186 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", 
/* 187 */         CubeListBuilder.m_171558_().m_171514_(64, 49).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(1, 2).m_171480_()
/* 188 */         .m_171488_(-1.5F, 8.2F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.05F)).m_171555_(false).m_171514_(40, 56).m_171480_().m_171488_(0.0F, -1.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(1.35F)).m_171555_(false), 
/* 189 */         PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 190 */     PartDefinition head_r15 = LeftArm.m_171599_("head_r15", CubeListBuilder.m_171558_().m_171514_(40, 57).m_171480_().m_171488_(-0.9F, -2.9F, -1.1F, 2.0F, 8.0F, 2.0F, new CubeDeformation(1.35F)).m_171555_(false), 
/* 191 */         PartPose.m_171423_(1.0F, 2.0F, 0.0F, 0.0F, -3.1416F, 0.0F));
/* 192 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 193 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 194 */     PartDefinition RightLeg2 = partdefinition.m_171599_("RightLeg2", CubeListBuilder.m_171558_().m_171514_(16, 0).m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)), PartPose.m_171419_(-1.9F, 12.0F, 0.0F));
/* 195 */     PartDefinition LeftLeg2 = partdefinition.m_171599_("LeftLeg2", CubeListBuilder.m_171558_().m_171514_(16, 0).m_171480_().m_171488_(-2.0F, 10.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).m_171555_(false), 
/* 196 */         PartPose.m_171419_(1.9F, 12.0F, 0.0F));
/* 197 */     PartDefinition bb_main = partdefinition.m_171599_("bb_main", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -23.5F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 198 */     return LayerDefinition.m_171565_(meshdefinition, 80, 80);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 203 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 204 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 205 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 206 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 207 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 208 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 209 */     this.RightLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 210 */     this.LeftLeg2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 211 */     this.bb_main.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_jogo.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */