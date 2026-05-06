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
/*     */ public class Modeljogo2<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modeljogo_2"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart right_leg;
/*     */   public final ModelPart left_leg;
/*     */   
/*     */   public Modeljogo2(ModelPart root) {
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
/*  46 */         CubeListBuilder.m_171558_().m_171514_(100, 78).m_171480_().m_171488_(0.38F, -0.8683F, -2.2518F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(103, 14).m_171480_()
/*  47 */         .m_171488_(-0.12F, -1.3683F, -2.7518F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(100, 78).m_171488_(-3.38F, -0.8683F, -2.2518F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).m_171514_(103, 14)
/*  48 */         .m_171488_(-2.88F, -1.3683F, -2.7518F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)).m_171514_(50, 0).m_171488_(-3.0F, -5.4883F, -3.6318F, 6.0F, 5.0F, 5.0F, new CubeDeformation(-1.1F)).m_171514_(60, 10)
/*  49 */         .m_171488_(-1.1F, -3.1883F, -4.5318F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.7F)).m_171514_(60, 10).m_171480_().m_171488_(-2.9F, -3.1883F, -4.5318F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.7F)).m_171555_(false).m_171514_(60, 23).m_171480_()
/*  50 */         .m_171488_(-3.0F, -3.2883F, -3.5318F, 4.0F, 5.0F, 5.0F, new CubeDeformation(-1.0F)).m_171555_(false).m_171514_(60, 23).m_171488_(-1.0F, -3.2883F, -3.5318F, 4.0F, 5.0F, 5.0F, new CubeDeformation(-1.0F)).m_171514_(72, 0)
/*  51 */         .m_171488_(-3.0F, -3.2883F, -4.6318F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.9F)).m_171514_(58, 38).m_171488_(-2.5F, -0.7883F, -4.5318F, 5.0F, 2.0F, 5.0F, new CubeDeformation(-0.6F)).m_171514_(80, 112)
/*  52 */         .m_171488_(-0.28F, -5.0033F, -0.9228F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.2F)).m_171514_(98, 75).m_171488_(-0.28F, -3.8033F, -0.9228F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)).m_171514_(80, 112)
/*  53 */         .m_171488_(-1.58F, -5.0033F, -0.9228F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.2F)).m_171514_(98, 75).m_171488_(-1.58F, -3.8033F, -0.9228F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)).m_171514_(80, 112)
/*  54 */         .m_171488_(-2.68F, -5.0033F, -0.9228F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.2F)).m_171514_(98, 75).m_171488_(-2.68F, -3.8033F, -0.9228F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)), 
/*  55 */         PartPose.m_171419_(0.0F, -2.0717F, -0.0266F));
/*  56 */     PartDefinition head_r1 = head.m_171599_("head_r1", 
/*  57 */         CubeListBuilder.m_171558_().m_171514_(59, 33).m_171488_(-1.5F, 0.02F, -2.26F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).m_171514_(59, 33).m_171488_(-1.5F, 0.02F, 1.24F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).m_171514_(50, 57).m_171480_()
/*  58 */         .m_171488_(1.2F, 0.12F, -1.96F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(50, 57).m_171488_(-2.2F, 0.12F, -1.96F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), 
/*  59 */         PartPose.m_171423_(0.0F, -5.1F, -1.1F, -0.2618F, 0.0F, 0.0F));
/*  60 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(80, 112).m_171480_().m_171488_(-2.611F, -1.9101F, -2.2803F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.2F)).m_171555_(false).m_171514_(98, 75).m_171480_()
/*  61 */         .m_171488_(-2.6074F, -0.942F, -2.3856F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)).m_171555_(false), PartPose.m_171423_(-1.2199F, -3.4911F, -1.1134F, -1.7502F, 1.4406F, -1.5836F));
/*  62 */     PartDefinition head_r3 = head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(80, 112).m_171480_().m_171488_(-1.311F, -1.8101F, -2.2803F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.2F)).m_171555_(false).m_171514_(98, 75).m_171480_()
/*  63 */         .m_171488_(-1.3074F, -0.842F, -2.3856F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)).m_171555_(false), PartPose.m_171423_(-1.2098F, -3.514F, -0.915F, -1.7502F, 1.4406F, -1.5836F));
/*  64 */     PartDefinition head_r4 = head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(80, 112).m_171480_().m_171488_(-0.011F, -1.8101F, -2.2803F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.2F)).m_171555_(false).m_171514_(98, 75).m_171480_()
/*  65 */         .m_171488_(-0.0074F, -0.842F, -2.3856F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)).m_171555_(false), PartPose.m_171423_(-1.2002F, -3.7124F, -0.9385F, -1.7502F, 1.4406F, -1.5836F));
/*  66 */     PartDefinition head_r5 = head.m_171599_("head_r5", 
/*  67 */         CubeListBuilder.m_171558_().m_171514_(80, 112).m_171488_(-0.389F, -1.9101F, -2.2803F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.2F)).m_171514_(98, 75).m_171488_(-0.3926F, -0.942F, -2.3856F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F))
/*  68 */         .m_171514_(80, 112).m_171488_(-1.689F, -1.8101F, -2.2803F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.2F)).m_171514_(80, 112).m_171488_(-2.989F, -1.8101F, -2.2803F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.2F)).m_171514_(98, 75)
/*  69 */         .m_171488_(-2.9926F, -0.842F, -2.3856F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)).m_171514_(98, 75).m_171488_(-1.6926F, -0.842F, -2.3856F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)), 
/*  70 */         PartPose.m_171423_(1.2098F, -3.514F, -1.215F, -1.7502F, -1.4406F, 1.5836F));
/*  71 */     PartDefinition head_r6 = head.m_171599_("head_r6", 
/*  72 */         CubeListBuilder.m_171558_().m_171514_(98, 75).m_171488_(-2.68F, 0.72F, -5.16F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)).m_171514_(80, 112).m_171488_(-2.68F, -0.28F, -5.16F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-1.2F)).m_171514_(98, 75)
/*  73 */         .m_171488_(-1.48F, 0.72F, -5.16F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)).m_171514_(80, 112).m_171488_(-1.48F, -0.28F, -5.16F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-1.2F)).m_171514_(98, 75)
/*  74 */         .m_171488_(-0.28F, 0.72F, -5.16F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-1.1F)).m_171514_(80, 112).m_171488_(-0.28F, -0.28F, -5.16F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-1.2F)), 
/*  75 */         PartPose.m_171423_(0.0F, -3.7018F, 0.7558F, -0.48F, 0.0F, 0.0F));
/*  76 */     PartDefinition head_r7 = head.m_171599_("head_r7", CubeListBuilder.m_171558_().m_171514_(9, 25).m_171488_(-1.4F, 3.16F, -0.6F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  77 */         PartPose.m_171423_(0.0F, -6.0376F, -1.3532F, -0.0873F, 0.0F, 0.0F));
/*  78 */     PartDefinition head_r8 = head.m_171599_("head_r8", CubeListBuilder.m_171558_().m_171514_(17, 13).m_171488_(-2.0F, 0.76F, -1.3F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F)), 
/*  79 */         PartPose.m_171423_(0.0F, -5.2F, -1.0F, -0.5236F, 0.0F, 0.0F));
/*  80 */     PartDefinition head_r9 = head.m_171599_("head_r9", CubeListBuilder.m_171558_().m_171514_(60, 10).m_171488_(-0.8F, -2.06F, -2.5F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.7F)), 
/*  81 */         PartPose.m_171423_(0.0F, -1.0283F, -2.0318F, 0.0061F, -0.0075F, 0.1314F));
/*  82 */     PartDefinition head_r10 = head.m_171599_("head_r10", CubeListBuilder.m_171558_().m_171514_(60, 10).m_171480_().m_171488_(-3.2F, -2.06F, -2.5F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.7F)).m_171555_(false), 
/*  83 */         PartPose.m_171423_(0.0F, -1.0283F, -2.0318F, 0.0061F, 0.0075F, -0.1314F));
/*  84 */     PartDefinition head_r11 = head.m_171599_("head_r11", 
/*  85 */         CubeListBuilder.m_171558_().m_171514_(73, 19).m_171488_(-2.5F, -23.06F, -3.39F, 5.0F, 3.0F, 4.0F, new CubeDeformation(-1.1F)).m_171514_(73, 19).m_171488_(-2.5F, -23.36F, -3.39F, 5.0F, 3.0F, 4.0F, new CubeDeformation(-1.2F)).m_171514_(73, 8)
/*  86 */         .m_171488_(-2.5F, -22.26F, -3.39F, 5.0F, 3.0F, 4.0F, new CubeDeformation(-1.1F)).m_171514_(15, 46).m_171480_().m_171488_(-0.4F, -22.86F, -2.6F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.6F)).m_171555_(false).m_171514_(15, 46)
/*  87 */         .m_171488_(-2.6F, -22.86F, -2.6F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.6F)), 
/*  88 */         PartPose.m_171423_(0.0F, 20.4054F, 1.6844F, 0.1745F, 0.0F, 0.0F));
/*  89 */     PartDefinition head_r12 = head.m_171599_("head_r12", CubeListBuilder.m_171558_().m_171514_(65, 83).m_171488_(-1.5F, -23.46F, -8.09F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.25F)), 
/*  90 */         PartPose.m_171423_(0.0F, 19.6284F, 6.0909F, 0.1745F, 0.0F, 0.0F));
/*  91 */     PartDefinition head_r13 = head.m_171599_("head_r13", 
/*  92 */         CubeListBuilder.m_171558_().m_171514_(73, 36).m_171488_(-2.6F, -0.66F, -3.4F, 4.0F, 3.0F, 4.0F, new CubeDeformation(-1.2F)).m_171514_(31, 14).m_171488_(-3.2F, -0.76F, -3.2F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.2F)), 
/*  93 */         PartPose.m_171423_(0.2865F, 0.2225F, -2.2459F, -0.1741F, 0.1591F, 0.1493F));
/*  94 */     PartDefinition head_r14 = head.m_171599_("head_r14", CubeListBuilder.m_171558_().m_171514_(31, 14).m_171480_().m_171488_(0.2F, -0.76F, -3.2F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.2F)).m_171555_(false).m_171514_(73, 36).m_171480_()
/*  95 */         .m_171488_(-1.4F, -0.66F, -3.4F, 4.0F, 3.0F, 4.0F, new CubeDeformation(-1.2F)).m_171555_(false), PartPose.m_171423_(-0.2865F, 0.2225F, -2.2459F, -0.1741F, -0.1591F, -0.1493F));
/*  96 */     PartDefinition head_r15 = head.m_171599_("head_r15", CubeListBuilder.m_171558_().m_171514_(0, 74).m_171488_(-3.2F, -0.86F, -0.1F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.9F)), 
/*  97 */         PartPose.m_171423_(0.0F, -2.2788F, -5.4023F, -0.2214F, 0.1704F, -0.0381F));
/*  98 */     PartDefinition head_r16 = head.m_171599_("head_r16", CubeListBuilder.m_171558_().m_171514_(0, 74).m_171480_().m_171488_(0.1F, -0.86F, -0.1F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.9F)).m_171555_(false), 
/*  99 */         PartPose.m_171423_(0.0F, -2.2788F, -5.4023F, -0.2214F, -0.1704F, 0.0381F));
/* 100 */     PartDefinition head_r17 = head.m_171599_("head_r17", CubeListBuilder.m_171558_().m_171514_(70, 53).m_171488_(-2.1F, -0.96F, -0.5F, 4.0F, 3.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 101 */         PartPose.m_171423_(0.0F, -2.0283F, -5.0318F, -0.2618F, 0.0F, 0.0F));
/* 102 */     PartDefinition head_r18 = head.m_171599_("head_r18", 
/* 103 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171488_(-2.3F, -1.843F, -1.7101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171514_(0, 25).m_171488_(-2.6F, -1.943F, -1.3101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171514_(0, 25)
/* 104 */         .m_171480_().m_171488_(-0.4F, -1.943F, -1.3101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171555_(false).m_171514_(0, 25).m_171480_().m_171488_(-0.7F, -1.843F, -1.7101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171555_(false)
/* 105 */         .m_171514_(0, 25).m_171488_(-1.9F, -1.743F, -1.8101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171514_(0, 25).m_171488_(-1.5F, -1.743F, -1.8101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171514_(0, 25)
/* 106 */         .m_171488_(-1.1F, -1.743F, -1.8101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)), 
/* 107 */         PartPose.m_171423_(0.0F, 1.4717F, -3.7318F, -0.1309F, 0.0F, 0.0F));
/* 108 */     PartDefinition head_r19 = head.m_171599_("head_r19", 
/* 109 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171488_(-2.2F, -1.257F, -1.5101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171514_(0, 25).m_171488_(-1.9F, -1.257F, -1.8101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171514_(0, 25)
/* 110 */         .m_171480_().m_171488_(-0.8F, -1.257F, -1.5101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171555_(false).m_171514_(0, 25).m_171480_().m_171488_(-1.1F, -1.257F, -1.8101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(0.0F, 1.5717F, -3.6318F, 0.3491F, 0.0F, 0.0F));
/* 112 */     PartDefinition head_r20 = head.m_171599_("head_r20", CubeListBuilder.m_171558_().m_171514_(0, 25).m_171488_(-1.5F, -0.257F, -5.4101F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.31F)), 
/* 113 */         PartPose.m_171423_(0.0F, -0.5863F, -0.5498F, 0.3491F, 0.0F, 0.0F));
/* 114 */     PartDefinition head_r21 = head.m_171599_("head_r21", CubeListBuilder.m_171558_().m_171514_(70, 67).m_171488_(-2.1F, -1.86F, -0.4F, 4.0F, 3.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 115 */         PartPose.m_171423_(0.0F, -2.0283F, -5.0318F, -0.3054F, 0.0F, 0.0F));
/* 116 */     PartDefinition head_r22 = head.m_171599_("head_r22", CubeListBuilder.m_171558_().m_171514_(73, 28).m_171488_(-2.0F, -0.64F, -3.1F, 4.0F, 3.0F, 4.6F, new CubeDeformation(-1.1F)).m_171514_(73, 28)
/* 117 */         .m_171488_(-2.0F, -0.64F, -0.7F, 4.0F, 3.0F, 4.6F, new CubeDeformation(-1.1F)).m_171514_(63, 95).m_171488_(-2.0F, -1.14F, -2.6F, 4.0F, 3.0F, 4.6F, new CubeDeformation(-1.3F)), 
/* 118 */         PartPose.m_171423_(0.0F, 0.9622F, -2.6989F, 0.5236F, 0.0F, 0.0F));
/* 119 */     PartDefinition head_r23 = head.m_171599_("head_r23", CubeListBuilder.m_171558_().m_171514_(50, 10).m_171488_(-1.52F, 0.37F, -1.26F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 120 */         PartPose.m_171423_(-0.3953F, 0.7597F, -2.9635F, 0.361F, -0.344F, 0.9338F));
/* 121 */     PartDefinition head_r24 = head.m_171599_("head_r24", CubeListBuilder.m_171558_().m_171514_(48, 38).m_171488_(-1.02F, 0.36F, -1.26F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/* 122 */         PartPose.m_171423_(-0.3953F, 0.7597F, -2.9635F, 0.3047F, 0.2871F, 0.9724F));
/* 123 */     PartDefinition head_r25 = head.m_171599_("head_r25", CubeListBuilder.m_171558_().m_171514_(48, 38).m_171480_().m_171488_(-1.98F, 0.36F, -1.26F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(0.3953F, 0.7597F, -2.9635F, 0.3047F, -0.2871F, -0.9724F));
/* 125 */     PartDefinition head_r26 = head.m_171599_("head_r26", CubeListBuilder.m_171558_().m_171514_(50, 10).m_171480_().m_171488_(-1.48F, 0.37F, -1.26F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 126 */         PartPose.m_171423_(0.3953F, 0.7597F, -2.9635F, 0.361F, 0.344F, -0.9338F));
/* 127 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.1F, -1.3584F));
/* 128 */     PartDefinition body_r1 = body.m_171599_("body_r1", CubeListBuilder.m_171558_().m_171514_(1, 94).m_171488_(-5.0F, -14.06F, 3.9F, 10.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 129 */         PartPose.m_171423_(0.0F, 18.8F, -0.4F, 0.1745F, 0.0F, 0.0F));
/* 130 */     PartDefinition body_r2 = body.m_171599_("body_r2", CubeListBuilder.m_171558_().m_171514_(29, 109).m_171488_(-5.0F, -20.06F, 2.1F, 10.0F, 11.0F, 4.0F, new CubeDeformation(-0.1F)), 
/* 131 */         PartPose.m_171423_(0.0F, 18.8F, -0.4F, 0.0436F, 0.0F, 0.0F));
/* 132 */     PartDefinition body_r3 = body.m_171599_("body_r3", CubeListBuilder.m_171558_().m_171514_(23, 36).m_171488_(-4.5F, -13.76F, 1.1F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 133 */         PartPose.m_171423_(0.5F, 18.8F, -0.4F, -0.3054F, 0.0F, 0.0F));
/* 134 */     PartDefinition body_r4 = body.m_171599_("body_r4", CubeListBuilder.m_171558_().m_171514_(101, 34).m_171488_(-5.4F, -0.16F, 1.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 135 */         PartPose.m_171423_(0.4F, -1.2F, -0.2F, 0.0F, 0.0F, 0.0436F));
/* 136 */     PartDefinition body_r5 = body.m_171599_("body_r5", CubeListBuilder.m_171558_().m_171514_(101, 34).m_171480_().m_171488_(0.4F, -0.16F, 1.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 137 */         PartPose.m_171423_(-0.4F, -1.2F, -0.2F, 0.0F, 0.0F, -0.0436F));
/* 138 */     PartDefinition body_r6 = body.m_171599_("body_r6", CubeListBuilder.m_171558_().m_171514_(28, 0).m_171488_(-4.0F, 0.14F, 3.4F, 8.0F, 11.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.m_171423_(0.0F, -1.2F, 0.0F, 0.2618F, 0.0F, 0.0F));
/* 139 */     PartDefinition body_r7 = body.m_171599_("body_r7", 
/* 140 */         CubeListBuilder.m_171558_().m_171514_(63, 45).m_171488_(-5.04F, -3.18F, 0.12F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171514_(63, 45).m_171488_(-2.48F, -2.76F, 3.4F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171514_(63, 45)
/* 141 */         .m_171488_(-3.6F, -2.12F, 2.44F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171514_(63, 45).m_171488_(-2.96F, -2.76F, 0.6F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171514_(63, 45)
/* 142 */         .m_171488_(-4.56F, -2.92F, 1.24F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171514_(63, 45).m_171488_(-2.88F, -2.6F, -1.8F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)), 
/* 143 */         PartPose.m_171423_(-0.6F, 0.2F, 1.1F, 0.8727F, 0.0F, 0.0F));
/* 144 */     PartDefinition body_r8 = body.m_171599_("body_r8", 
/* 145 */         CubeListBuilder.m_171558_().m_171514_(63, 45).m_171480_().m_171488_(0.64F, -2.44F, -0.82F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171555_(false).m_171514_(63, 45).m_171488_(-5.44F, -2.44F, -0.82F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)), 
/* 146 */         PartPose.m_171423_(0.6F, 0.2F, 1.1F, 1.2217F, 0.0F, 0.0F));
/* 147 */     PartDefinition body_r9 = body.m_171599_("body_r9", 
/* 148 */         CubeListBuilder.m_171558_().m_171514_(63, 45).m_171480_().m_171488_(0.64F, -1.94F, -2.12F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171555_(false).m_171514_(63, 45).m_171488_(-5.84F, -1.94F, -2.12F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F))
/* 149 */         .m_171514_(63, 45).m_171480_().m_171488_(-0.2F, -2.76F, -3.18F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171555_(false).m_171514_(63, 45).m_171480_().m_171488_(-1.5F, -2.06F, -2.78F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F))
/* 150 */         .m_171555_(false).m_171514_(63, 45).m_171488_(-3.3F, -2.36F, -2.78F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171514_(63, 45).m_171488_(-4.6F, -2.76F, -3.18F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)), 
/* 151 */         PartPose.m_171423_(0.6F, 0.2F, 1.1F, 1.6144F, 0.0F, 0.0F));
/* 152 */     PartDefinition body_r10 = body.m_171599_("body_r10", 
/* 153 */         CubeListBuilder.m_171558_().m_171514_(63, 45).m_171480_().m_171488_(-0.72F, -2.9F, -1.8F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171555_(false).m_171514_(63, 45).m_171480_()
/* 154 */         .m_171488_(0.96F, -3.22F, 1.24F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171555_(false).m_171514_(63, 45).m_171480_().m_171488_(-0.64F, -3.06F, 0.6F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171555_(false).m_171514_(63, 45)
/* 155 */         .m_171480_().m_171488_(0.0F, -2.42F, 2.44F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171555_(false).m_171514_(63, 45).m_171480_().m_171488_(-1.12F, -3.06F, 3.1F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171555_(false)
/* 156 */         .m_171514_(63, 45).m_171480_().m_171488_(-2.32F, -1.06F, 2.4F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.7F)).m_171555_(false).m_171514_(63, 45).m_171480_().m_171488_(-2.82F, -3.66F, 2.8F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F))
/* 157 */         .m_171555_(false).m_171514_(63, 45).m_171480_().m_171488_(1.44F, -3.68F, 0.12F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.8F)).m_171555_(false), 
/* 158 */         PartPose.m_171423_(0.6F, 0.6F, 1.1F, 0.8727F, 0.0F, 0.0F));
/* 159 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.386F, -0.9582F, 3.2912F));
/* 160 */     PartDefinition right_arm_r1 = right_arm.m_171599_("right_arm_r1", 
/* 161 */         CubeListBuilder.m_171558_().m_171514_(21, 20).m_171488_(-1.7758F, -1.0901F, -3.4682F, 6.0F, 10.0F, 5.0F, new CubeDeformation(-1.1F)).m_171514_(21, 20).m_171488_(-1.7758F, -1.0901F, -3.5682F, 6.0F, 10.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 162 */         PartPose.m_171423_(-0.2427F, -0.16F, 0.0668F, -0.0199F, -0.0132F, 0.5663F));
/* 163 */     PartDefinition right_arm_r2 = right_arm.m_171599_("right_arm_r2", CubeListBuilder.m_171558_().m_171514_(21, 20).m_171488_(-1.7758F, -1.0901F, -3.6682F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 164 */         PartPose.m_171423_(-0.2427F, -0.16F, 0.0668F, -0.0199F, -0.0132F, 0.5663F));
/* 165 */     PartDefinition right_arm_r3 = right_arm.m_171599_("right_arm_r3", CubeListBuilder.m_171558_().m_171514_(1, 33).m_171488_(-1.5808F, -0.2901F, -1.5969F, 7.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 166 */         PartPose.m_171423_(-0.2427F, -0.16F, 0.0668F, 0.2408F, -0.1748F, 0.5416F));
/* 167 */     PartDefinition right_arm_r4 = right_arm.m_171599_("right_arm_r4", CubeListBuilder.m_171558_().m_171514_(45, 79).m_171480_().m_171488_(-3.312F, 4.9467F, -0.7682F, 2.0F, 10.0F, 2.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(80, 80)
/* 168 */         .m_171480_().m_171488_(-3.212F, 13.4467F, -0.7682F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)).m_171555_(false), PartPose.m_171423_(-0.2427F, -1.16F, 0.0668F, -0.1422F, 0.0029F, 0.1747F));
/* 169 */     PartDefinition right_arm_r5 = right_arm.m_171599_("right_arm_r5", 
/* 170 */         CubeListBuilder.m_171558_().m_171514_(1, 14).m_171480_().m_171488_(-5.8572F, 13.9445F, 0.7318F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).m_171555_(false).m_171514_(1, 14).m_171480_()
/* 171 */         .m_171488_(-5.8572F, 14.5445F, 0.1318F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false).m_171514_(1, 14).m_171480_().m_171488_(-5.8572F, 14.5445F, -0.5682F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false)
/* 172 */         .m_171514_(1, 14).m_171480_().m_171488_(-5.8572F, 14.4445F, -1.2682F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 173 */         PartPose.m_171423_(-0.2427F, -1.16F, 0.0668F, -0.1406F, -0.0217F, 0.0019F));
/* 174 */     PartDefinition right_arm_r6 = right_arm.m_171599_("right_arm_r6", CubeListBuilder.m_171558_().m_171514_(1, 14).m_171480_().m_171488_(-8.9217F, 12.0534F, -1.2682F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 175 */         PartPose.m_171423_(-0.2427F, -1.16F, 0.0668F, -0.1277F, -0.0629F, -0.3011F));
/* 176 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.386F, -0.9582F, 3.2912F));
/* 177 */     PartDefinition left_arm_r1 = left_arm.m_171599_("left_arm_r1", CubeListBuilder.m_171558_().m_171514_(21, 20).m_171480_().m_171488_(-4.2242F, -1.0901F, -3.4682F, 6.0F, 10.0F, 5.0F, new CubeDeformation(-1.1F)).m_171555_(false).m_171514_(21, 20)
/* 178 */         .m_171480_().m_171488_(-4.2242F, -1.0901F, -3.5682F, 6.0F, 10.0F, 5.0F, new CubeDeformation(-0.2F)).m_171555_(false), PartPose.m_171423_(0.2427F, -0.16F, 0.0668F, -0.0199F, 0.0132F, -0.5663F));
/* 179 */     PartDefinition left_arm_r2 = left_arm.m_171599_("left_arm_r2", CubeListBuilder.m_171558_().m_171514_(21, 20).m_171480_().m_171488_(-4.2242F, -1.0901F, -3.6682F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 180 */         PartPose.m_171423_(0.2427F, -0.16F, 0.0668F, -0.0199F, 0.0132F, -0.5663F));
/* 181 */     PartDefinition left_arm_r3 = left_arm.m_171599_("left_arm_r3", CubeListBuilder.m_171558_().m_171514_(1, 33).m_171480_().m_171488_(-5.4192F, -0.2901F, -1.5969F, 7.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 182 */         PartPose.m_171423_(0.2427F, -0.16F, 0.0668F, 0.2408F, 0.1748F, -0.5416F));
/* 183 */     PartDefinition left_arm_r4 = left_arm.m_171599_("left_arm_r4", 
/* 184 */         CubeListBuilder.m_171558_().m_171514_(45, 79).m_171488_(1.312F, 4.9467F, -0.7682F, 2.0F, 10.0F, 2.0F, new CubeDeformation(-0.1F)).m_171514_(80, 80).m_171488_(2.212F, 13.4467F, -0.7682F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)), 
/* 185 */         PartPose.m_171423_(0.2427F, -1.16F, 0.0668F, -0.1422F, -0.0029F, -0.1747F));
/* 186 */     PartDefinition left_arm_r5 = left_arm.m_171599_("left_arm_r5", 
/* 187 */         CubeListBuilder.m_171558_().m_171514_(1, 14).m_171488_(4.8572F, 13.9445F, 0.7318F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).m_171514_(1, 14).m_171488_(4.8572F, 14.5445F, 0.1318F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(1, 14)
/* 188 */         .m_171488_(4.8572F, 14.5445F, -0.5682F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(1, 14).m_171488_(4.8572F, 14.4445F, -1.2682F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), 
/* 189 */         PartPose.m_171423_(0.2427F, -1.16F, 0.0668F, -0.1406F, 0.0217F, -0.0019F));
/* 190 */     PartDefinition left_arm_r6 = left_arm.m_171599_("left_arm_r6", CubeListBuilder.m_171558_().m_171514_(1, 14).m_171488_(7.9217F, 12.0534F, -1.2682F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), 
/* 191 */         PartPose.m_171423_(0.2427F, -1.16F, 0.0668F, -0.1277F, 0.0629F, 0.3011F));
/* 192 */     PartDefinition right_leg = partdefinition.m_171599_("right_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-2.8933F, 8.3752F, 4.9156F));
/* 193 */     PartDefinition right_leg_r1 = right_leg.m_171599_("right_leg_r1", CubeListBuilder.m_171558_().m_171514_(51, 72).m_171488_(-4.6F, -6.36F, 2.8F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 194 */         PartPose.m_171423_(0.0F, 13.0F, -6.0F, 0.3924F, 0.3287F, 0.1567F));
/* 195 */     PartDefinition right_leg_r2 = right_leg.m_171599_("right_leg_r2", CubeListBuilder.m_171558_().m_171514_(106, 56).m_171488_(-4.6F, -4.76F, 1.6F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-1.1F)), 
/* 196 */         PartPose.m_171423_(0.0F, 12.6F, -5.3F, 0.3942F, 0.3437F, 0.0714F));
/* 197 */     PartDefinition right_leg_r3 = right_leg.m_171599_("right_leg_r3", CubeListBuilder.m_171558_().m_171514_(44, 28).m_171488_(-2.3069F, -2.4765F, -6.0716F, 4.0F, 3.0F, 7.0F, new CubeDeformation(-1.0F)), 
/* 198 */         PartPose.m_171423_(-0.638F, 14.9757F, 0.0967F, 0.2551F, 0.35F, 0.024F));
/* 199 */     PartDefinition right_leg_r4 = right_leg.m_171599_("right_leg_r4", CubeListBuilder.m_171558_().m_171514_(1, 14).m_171488_(-2.331F, -1.1769F, -6.314F, 4.0F, 3.0F, 8.0F, new CubeDeformation(-0.9F)), 
/* 200 */         PartPose.m_171423_(-0.638F, 14.9757F, 0.0967F, -0.0067F, 0.35F, 0.024F));
/* 201 */     PartDefinition right_leg_r5 = right_leg.m_171599_("right_leg_r5", CubeListBuilder.m_171558_().m_171514_(0, 62).m_171488_(-5.4F, -12.76F, 1.6F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.2F)), 
/* 202 */         PartPose.m_171423_(-0.663F, 11.6286F, -9.379F, -0.3585F, 0.3507F, 0.0954F));
/* 203 */     PartDefinition left_leg = partdefinition.m_171599_("left_leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(2.8933F, 8.3752F, 4.9156F));
/* 204 */     PartDefinition left_leg_r1 = left_leg.m_171599_("left_leg_r1", CubeListBuilder.m_171558_().m_171514_(51, 72).m_171480_().m_171488_(0.6F, -6.36F, 2.8F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 205 */         PartPose.m_171423_(0.0F, 13.0F, -6.0F, 0.3924F, -0.3287F, -0.1567F));
/* 206 */     PartDefinition left_leg_r2 = left_leg.m_171599_("left_leg_r2", CubeListBuilder.m_171558_().m_171514_(106, 56).m_171480_().m_171488_(0.6F, -4.76F, 1.6F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-1.1F)).m_171555_(false), 
/* 207 */         PartPose.m_171423_(0.0F, 12.6F, -5.3F, 0.3942F, -0.3437F, -0.0714F));
/* 208 */     PartDefinition left_leg_r3 = left_leg.m_171599_("left_leg_r3", CubeListBuilder.m_171558_().m_171514_(44, 28).m_171480_().m_171488_(-1.6931F, -2.4765F, -6.0716F, 4.0F, 3.0F, 7.0F, new CubeDeformation(-1.0F)).m_171555_(false), 
/* 209 */         PartPose.m_171423_(0.638F, 14.9757F, 0.0967F, 0.2551F, -0.35F, -0.024F));
/* 210 */     PartDefinition left_leg_r4 = left_leg.m_171599_("left_leg_r4", CubeListBuilder.m_171558_().m_171514_(1, 14).m_171480_().m_171488_(-1.669F, -1.1769F, -6.314F, 4.0F, 3.0F, 8.0F, new CubeDeformation(-0.9F)).m_171555_(false), 
/* 211 */         PartPose.m_171423_(0.638F, 14.9757F, 0.0967F, -0.0067F, -0.35F, -0.024F));
/* 212 */     PartDefinition left_leg_r5 = left_leg.m_171599_("left_leg_r5", CubeListBuilder.m_171558_().m_171514_(0, 62).m_171480_().m_171488_(0.4F, -12.76F, 1.6F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 213 */         PartPose.m_171423_(0.663F, 11.6286F, -9.379F, -0.3585F, -0.3507F, -0.0954F));
/* 214 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 219 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 220 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 221 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 222 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 223 */     this.right_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 224 */     this.left_leg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 228 */     this.head.f_104204_ = netHeadYaw / 57.295776F;
/* 229 */     this.head.f_104203_ = headPitch / 57.295776F;
/* 230 */     this.right_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 231 */     this.left_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 232 */     this.left_arm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 233 */     this.right_leg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modeljogo2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */