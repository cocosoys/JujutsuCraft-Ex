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
/*     */ public class Modelcursedspirit3_10<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_10"), "main");
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart Head;
/*     */   
/*     */   public Modelcursedspirit3_10(ModelPart root) {
/*  33 */     this.RightLeg = root.m_171324_("RightLeg");
/*  34 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*  35 */     this.RightArm = root.m_171324_("RightArm");
/*  36 */     this.LeftArm = root.m_171324_("LeftArm");
/*  37 */     this.Head = root.m_171324_("Head");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  41 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  42 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  43 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-7.2825F, 16.1735F, 3.1094F));
/*  44 */     PartDefinition RightLeg_r1 = RightLeg.m_171599_("RightLeg_r1", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171480_().m_171488_(-3.6807F, -8.5791F, 5.3345F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  45 */         PartPose.m_171423_(6.078F, -0.4989F, 10.9941F, 3.1416F, -1.1781F, 1.5708F));
/*  46 */     PartDefinition RightLeg_r2 = RightLeg.m_171599_("RightLeg_r2", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171480_().m_171488_(-4.3113F, -8.9791F, 10.2782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/*  47 */         PartPose.m_171423_(10.2174F, 11.4421F, 10.0381F, -2.6616F, 0.0F, 1.5708F));
/*  48 */     PartDefinition RightLeg_r3 = RightLeg.m_171599_("RightLeg_r3", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171480_().m_171488_(-4.3113F, -8.4791F, 9.8782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F)).m_171555_(false), 
/*  49 */         PartPose.m_171423_(8.5706F, 11.4421F, 12.0561F, -2.8798F, 0.0F, 1.5708F));
/*  50 */     PartDefinition RightLeg_r4 = RightLeg.m_171599_("RightLeg_r4", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171480_().m_171488_(-4.3113F, -7.6791F, 9.5782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F)).m_171555_(false), 
/*  51 */         PartPose.m_171423_(6.525F, 11.4421F, 13.6222F, -3.098F, 0.0F, 1.5708F));
/*  52 */     PartDefinition RightLeg_r5 = RightLeg.m_171599_("RightLeg_r5", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171480_().m_171488_(-4.3113F, -6.7791F, 9.3782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F)).m_171555_(false), 
/*  53 */         PartPose.m_171423_(4.1884F, 11.4422F, 14.7253F, 2.9671F, 0.0F, 1.5708F));
/*  54 */     PartDefinition RightLeg_r6 = RightLeg.m_171599_("RightLeg_r6", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171480_().m_171488_(-4.3113F, -5.7791F, 9.2782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  55 */         PartPose.m_171423_(2.2137F, 11.3498F, 15.1746F, 2.7925F, 0.0F, 1.5708F));
/*  56 */     PartDefinition RightLeg_r7 = RightLeg.m_171599_("RightLeg_r7", CubeListBuilder.m_171558_().m_171514_(13, 18).m_171480_().m_171488_(-10.6807F, -8.2791F, 6.1345F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  57 */         PartPose.m_171423_(-8.6357F, 0.0143F, 10.7815F, 1.5708F, -1.1781F, 1.5708F));
/*  58 */     PartDefinition RightLeg_r8 = RightLeg.m_171599_("RightLeg_r8", CubeListBuilder.m_171558_().m_171514_(13, 18).m_171480_().m_171488_(-13.2836F, -8.5791F, 3.1673F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  59 */         PartPose.m_171423_(6.078F, -8.8349F, 5.0812F, 0.0F, -0.96F, -1.5708F));
/*  60 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.2825F, 16.1735F, 3.1094F));
/*  61 */     PartDefinition LeftLeg_r1 = LeftLeg.m_171599_("LeftLeg_r1", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171488_(2.6807F, -8.5791F, 5.3345F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.05F)), 
/*  62 */         PartPose.m_171423_(-6.078F, -0.4989F, 10.9941F, 3.1416F, 1.1781F, -1.5708F));
/*  63 */     PartDefinition LeftLeg_r2 = LeftLeg.m_171599_("LeftLeg_r2", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171488_(3.3113F, -8.9791F, 10.2782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), 
/*  64 */         PartPose.m_171423_(-10.2174F, 11.4421F, 10.0381F, -2.6616F, 0.0F, -1.5708F));
/*  65 */     PartDefinition LeftLeg_r3 = LeftLeg.m_171599_("LeftLeg_r3", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171488_(3.3113F, -8.4791F, 9.8782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F)), 
/*  66 */         PartPose.m_171423_(-8.5706F, 11.4421F, 12.0561F, -2.8798F, 0.0F, -1.5708F));
/*  67 */     PartDefinition LeftLeg_r4 = LeftLeg.m_171599_("LeftLeg_r4", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171488_(3.3113F, -7.6791F, 9.5782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F)), 
/*  68 */         PartPose.m_171423_(-6.525F, 11.4421F, 13.6222F, -3.098F, 0.0F, -1.5708F));
/*  69 */     PartDefinition LeftLeg_r5 = LeftLeg.m_171599_("LeftLeg_r5", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171488_(3.3113F, -6.7791F, 9.3782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F)), 
/*  70 */         PartPose.m_171423_(-4.1884F, 11.4422F, 14.7253F, 2.9671F, 0.0F, -1.5708F));
/*  71 */     PartDefinition LeftLeg_r6 = LeftLeg.m_171599_("LeftLeg_r6", CubeListBuilder.m_171558_().m_171514_(12, 17).m_171488_(3.3113F, -5.7791F, 9.2782F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F)), 
/*  72 */         PartPose.m_171423_(-2.2137F, 11.3498F, 15.1746F, 2.7925F, 0.0F, -1.5708F));
/*  73 */     PartDefinition LeftLeg_r7 = LeftLeg.m_171599_("LeftLeg_r7", CubeListBuilder.m_171558_().m_171514_(13, 18).m_171488_(3.6807F, -8.2791F, 6.1345F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  74 */         PartPose.m_171423_(8.6357F, 0.0143F, 10.7815F, 1.5708F, 1.1781F, -1.5708F));
/*  75 */     PartDefinition LeftLeg_r8 = LeftLeg.m_171599_("LeftLeg_r8", CubeListBuilder.m_171558_().m_171514_(13, 18).m_171488_(7.2836F, -8.5791F, 3.1673F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.05F)), 
/*  76 */         PartPose.m_171423_(-6.078F, -8.8349F, 5.0812F, 0.0F, 0.96F, 1.5708F));
/*  77 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-7.9151F, 13.7137F, -1.8405F));
/*  78 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(13, 19).m_171480_().m_171488_(-19.2354F, -11.1159F, 1.0325F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  79 */         PartPose.m_171423_(8.6596F, -4.4005F, 6.2951F, -0.1481F, -1.0061F, -1.5254F));
/*  80 */     PartDefinition RightArm_r2 = RightArm.m_171599_("RightArm_r2", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171480_().m_171488_(-22.1561F, -11.464F, 2.5703F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  81 */         PartPose.m_171423_(15.28F, 4.7437F, 6.1752F, -1.4751F, -1.1847F, -0.1714F));
/*  82 */     PartDefinition RightArm_r3 = RightArm.m_171599_("RightArm_r3", CubeListBuilder.m_171558_().m_171514_(11, 17).m_171480_().m_171488_(-21.9486F, -10.7668F, 1.0325F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  83 */         PartPose.m_171423_(8.1496F, -5.4113F, 5.3166F, -0.1306F, -0.9197F, -1.5466F));
/*  84 */     PartDefinition RightArm_r4 = RightArm.m_171599_("RightArm_r4", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171480_().m_171488_(-22.8146F, -11.2668F, 2.0325F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  85 */         PartPose.m_171423_(9.9575F, 5.5624F, 10.6809F, -1.1432F, -1.4839F, -0.5089F));
/*  86 */     PartDefinition RightArm_r5 = RightArm.m_171599_("RightArm_r5", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171480_().m_171488_(-22.1927F, -11.4851F, 1.4089F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  87 */         PartPose.m_171423_(3.029F, 6.6681F, 13.3109F, 1.4367F, -1.2984F, -3.0951F));
/*  88 */     PartDefinition RightArm_r6 = RightArm.m_171599_("RightArm_r6", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171480_().m_171488_(-23.4145F, -10.0066F, 0.533F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  89 */         PartPose.m_171423_(-0.7899F, -3.9742F, 9.3503F, 0.7256F, -0.7881F, -2.2958F));
/*  90 */     PartDefinition RightArm_r7 = RightArm.m_171599_("RightArm_r7", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171480_().m_171488_(-24.1267F, -13.2506F, -1.008F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  91 */         PartPose.m_171423_(0.1242F, 1.0427F, 13.4454F, 0.9129F, -0.938F, -2.5411F));
/*  92 */     PartDefinition RightArm_r8 = RightArm.m_171599_("RightArm_r8", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171480_().m_171488_(-24.3267F, -12.9506F, -1.008F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  93 */         PartPose.m_171423_(12.465F, 1.8998F, 9.2609F, -0.2024F, -1.2112F, -1.4339F));
/*  94 */     PartDefinition RightArm_r9 = RightArm.m_171599_("RightArm_r9", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171480_().m_171488_(-24.0267F, -12.3506F, -0.408F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  95 */         PartPose.m_171423_(18.4581F, 2.4809F, 1.5718F, -0.9452F, -0.948F, -0.6639F));
/*  96 */     PartDefinition RightArm_r10 = RightArm.m_171599_("RightArm_r10", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171480_().m_171488_(-23.3267F, -11.2506F, -0.308F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  97 */         PartPose.m_171423_(20.2521F, 4.5385F, -6.3935F, -1.291F, -0.5917F, -0.3472F));
/*  98 */     PartDefinition RightArm_r11 = RightArm.m_171599_("RightArm_r11", CubeListBuilder.m_171558_().m_171514_(13, 19).m_171480_().m_171488_(-15.4F, -13.7F, -0.7F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  99 */         PartPose.m_171423_(7.208F, -3.9281F, 12.3605F, 1.2322F, -0.2379F, -1.2691F));
/* 100 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.9151F, 13.7137F, -1.8405F));
/* 101 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", CubeListBuilder.m_171558_().m_171514_(13, 19).m_171488_(12.2354F, -11.1159F, 1.0325F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 102 */         PartPose.m_171423_(-8.6596F, -4.4005F, 6.2951F, -0.1481F, 1.0061F, 1.5254F));
/* 103 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171488_(20.1561F, -11.464F, 2.5703F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 104 */         PartPose.m_171423_(-15.28F, 4.7437F, 6.1752F, -1.4751F, 1.1847F, 0.1714F));
/* 105 */     PartDefinition LeftArm_r3 = LeftArm.m_171599_("LeftArm_r3", CubeListBuilder.m_171558_().m_171514_(11, 17).m_171488_(18.9486F, -10.7668F, 1.0325F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.1F)), 
/* 106 */         PartPose.m_171423_(-8.1496F, -5.4113F, 5.3166F, -0.1306F, 0.9197F, 1.5466F));
/* 107 */     PartDefinition LeftArm_r4 = LeftArm.m_171599_("LeftArm_r4", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171488_(18.8146F, -11.2668F, 2.0325F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 108 */         PartPose.m_171423_(-9.9575F, 5.5624F, 10.6809F, -1.1432F, 1.4839F, 0.5089F));
/* 109 */     PartDefinition LeftArm_r5 = LeftArm.m_171599_("LeftArm_r5", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171488_(20.1927F, -11.4851F, 1.4089F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 110 */         PartPose.m_171423_(-3.029F, 6.6681F, 13.3109F, 1.4367F, 1.2984F, 3.0951F));
/* 111 */     PartDefinition LeftArm_r6 = LeftArm.m_171599_("LeftArm_r6", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171488_(21.4145F, -10.0066F, 0.533F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 112 */         PartPose.m_171423_(0.7899F, -3.9742F, 9.3503F, 0.7256F, 0.7881F, 2.2958F));
/* 113 */     PartDefinition LeftArm_r7 = LeftArm.m_171599_("LeftArm_r7", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171488_(22.1267F, -13.2506F, -1.008F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 114 */         PartPose.m_171423_(-0.1242F, 1.0427F, 13.4454F, 0.9129F, 0.938F, 2.5411F));
/* 115 */     PartDefinition LeftArm_r8 = LeftArm.m_171599_("LeftArm_r8", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171488_(22.3267F, -12.9506F, -1.008F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 116 */         PartPose.m_171423_(-12.465F, 1.8998F, 9.2609F, -0.2024F, 1.2112F, 1.4339F));
/* 117 */     PartDefinition LeftArm_r9 = LeftArm.m_171599_("LeftArm_r9", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171488_(22.0267F, -12.3506F, -0.408F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 118 */         PartPose.m_171423_(-18.4581F, 2.4809F, 1.5718F, -0.9452F, 0.948F, 0.6639F));
/* 119 */     PartDefinition LeftArm_r10 = LeftArm.m_171599_("LeftArm_r10", CubeListBuilder.m_171558_().m_171514_(12, 18).m_171488_(21.3267F, -11.2506F, -0.308F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.05F)), 
/* 120 */         PartPose.m_171423_(-20.2521F, 4.5385F, -6.3935F, -1.291F, 0.5917F, 0.3472F));
/* 121 */     PartDefinition LeftArm_r11 = LeftArm.m_171599_("LeftArm_r11", CubeListBuilder.m_171558_().m_171514_(13, 19).m_171488_(7.4F, -13.7F, -0.7F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.05F)), 
/* 122 */         PartPose.m_171423_(-7.208F, -3.9281F, 12.3605F, 1.2322F, 0.2379F, 1.2691F));
/* 123 */     PartDefinition Head = partdefinition.m_171599_("Head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 15.1453F, -0.722F));
/* 124 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", 
/* 125 */         CubeListBuilder.m_171558_().m_171514_(10, 10).m_171488_(-4.0F, -6.0F, -7.5F, 8.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(10, 10).m_171488_(-4.0F, -6.0F, 4.5F, 8.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 126 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 1.5708F, -1.309F, -1.5708F));
/* 127 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(11, 11).m_171488_(-2.5F, -6.0F, 6.1F, 5.0F, 11.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 128 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3622F, -0.7519F, -0.2532F));
/* 129 */     PartDefinition Head_r3 = Head.m_171599_("Head_r3", CubeListBuilder.m_171558_().m_171514_(11, 11).m_171480_().m_171488_(-2.3F, -0.4F, 6.1F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 130 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.4499F, 0.4804F, 2.333F));
/* 131 */     PartDefinition Head_r4 = Head.m_171599_("Head_r4", CubeListBuilder.m_171558_().m_171514_(11, 11).m_171488_(-2.7F, -0.4F, 6.1F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 132 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.4499F, -0.4804F, -2.333F));
/* 133 */     PartDefinition Head_r5 = Head.m_171599_("Head_r5", CubeListBuilder.m_171558_().m_171514_(11, 11).m_171488_(-2.5F, 1.0F, 6.1F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(11, 11)
/* 134 */         .m_171488_(1.5F, -1.0F, 6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(11, 11).m_171488_(-2.5F, -6.0F, 6.1F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 135 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.7794F, -0.7519F, -2.8884F));
/* 136 */     PartDefinition Head_r6 = Head.m_171599_("Head_r6", CubeListBuilder.m_171558_().m_171514_(11, 11).m_171488_(-2.5F, 1.0F, 6.1F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(11, 11)
/* 137 */         .m_171488_(-2.5F, -1.0F, 6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(11, 11).m_171488_(-2.5F, -6.0F, 6.1F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 138 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 2.7794F, 0.7519F, 2.8884F));
/* 139 */     PartDefinition Head_r7 = Head.m_171599_("Head_r7", CubeListBuilder.m_171558_().m_171514_(11, 11).m_171488_(-2.5F, -6.0F, 6.1F, 5.0F, 11.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 140 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3622F, 0.7519F, 0.2532F));
/* 141 */     PartDefinition Head_r8 = Head.m_171599_("Head_r8", 
/* 142 */         CubeListBuilder.m_171558_().m_171514_(11, 11).m_171488_(-4.0F, -6.0F, 5.5F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(1, 1).m_171488_(-5.5F, 5.0341F, -5.7412F, 11.0F, 3.0F, 12.0F, new CubeDeformation(-1.0F)).m_171514_(1, 1)
/* 143 */         .m_171488_(-5.5F, 4.0341F, -5.7412F, 11.0F, 2.0F, 12.0F, new CubeDeformation(-0.1F)).m_171514_(6, 30).m_171488_(-4.5F, -8.0F, -7.5F, 9.0F, 6.0F, 15.0F, new CubeDeformation(0.15F)).m_171514_(29, 30)
/* 144 */         .m_171488_(-4.0F, -12.8F, -4.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(-1.0F)).m_171514_(12, 36).m_171488_(-4.5F, -11.5F, -4.5F, 9.0F, 6.0F, 9.0F, new CubeDeformation(0.15F)).m_171514_(8, 32)
/* 145 */         .m_171488_(-4.5F, -10.0F, -6.5F, 9.0F, 6.0F, 13.0F, new CubeDeformation(0.15F)).m_171514_(11, 11).m_171488_(-4.0F, -6.0F, -7.5F, 8.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(11, 11)
/* 146 */         .m_171488_(-4.0F, 1.0F, -7.5F, 8.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 147 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
/* 148 */     PartDefinition Head_r9 = Head.m_171599_("Head_r9", CubeListBuilder.m_171558_().m_171514_(8, 28).m_171488_(-2.5F, -3.0F, -8.5F, 5.0F, 6.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 149 */         PartPose.m_171423_(0.0F, -4.8297F, -1.2939F, 2.7794F, 0.7519F, 2.8884F));
/* 150 */     PartDefinition Head_r10 = Head.m_171599_("Head_r10", CubeListBuilder.m_171558_().m_171514_(8, 28).m_171488_(-2.5F, -3.0F, -8.5F, 5.0F, 6.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 151 */         PartPose.m_171423_(0.0F, -4.8297F, -1.2939F, 2.7794F, -0.7519F, -2.8884F));
/* 152 */     PartDefinition Head_r11 = Head.m_171599_("Head_r11", 
/* 153 */         CubeListBuilder.m_171558_().m_171514_(6, 30).m_171488_(-4.5F, -3.0F, -7.5F, 9.0F, 6.0F, 15.0F, new CubeDeformation(0.1F)).m_171514_(8, 32).m_171488_(-4.5F, -5.0F, -6.5F, 9.0F, 6.0F, 13.0F, new CubeDeformation(0.1F)), 
/* 154 */         PartPose.m_171423_(0.0F, -4.8297F, -1.2939F, 1.5708F, -1.309F, -1.5708F));
/* 155 */     PartDefinition Head_r12 = Head.m_171599_("Head_r12", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-5.1646F, -3.0F, -9.0646F, 10.0F, 6.0F, 6.0F, new CubeDeformation(-2.0F)), 
/* 156 */         PartPose.m_171423_(0.0F, 0.0715F, -0.2983F, 0.3622F, 0.7519F, 0.2532F));
/* 157 */     PartDefinition Head_r13 = Head.m_171599_("Head_r13", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-4.8354F, -3.0F, -9.0646F, 10.0F, 6.0F, 6.0F, new CubeDeformation(-2.0F)), 
/* 158 */         PartPose.m_171423_(0.0F, 0.0715F, -0.2983F, 0.3622F, -0.7519F, -0.2532F));
/* 159 */     PartDefinition Head_r14 = Head.m_171599_("Head_r14", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-5.0F, -3.0F, -9.0F, 10.0F, 6.0F, 6.0F, new CubeDeformation(-2.0F)), 
/* 160 */         PartPose.m_171423_(0.0F, 0.0768F, -0.3067F, 0.2618F, 0.0F, 0.0F));
/* 161 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 166 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 167 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 168 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 169 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 170 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 174 */     this.LeftLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
/* 175 */     this.RightArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 176 */     this.RightLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 177 */     this.LeftArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_10.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */