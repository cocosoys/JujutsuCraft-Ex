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
/*     */ public class Modeltoad2<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modeltoad_2"), "main");
/*     */   public final ModelPart bone;
/*     */   public final ModelPart bone2;
/*     */   public final ModelPart bone3;
/*     */   
/*     */   public Modeltoad2(ModelPart root) {
/*  30 */     this.bone = root.m_171324_("bone");
/*  31 */     this.bone2 = root.m_171324_("bone2");
/*  32 */     this.bone3 = root.m_171324_("bone3");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  36 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  37 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  38 */     PartDefinition bone = partdefinition.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 27.0F, 1.0F));
/*  39 */     PartDefinition cube_r1_r1 = bone.m_171599_("cube_r1_r1", 
/*  40 */         CubeListBuilder.m_171558_().m_171514_(86, 0).m_171488_(5.0F, -3.4296F, 9.962F, 4.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(0, 33).m_171488_(-5.0F, -3.4296F, -5.038F, 10.0F, 7.0F, 21.0F, new CubeDeformation(0.0F)).m_171514_(43, 42)
/*  41 */         .m_171488_(-4.0F, -9.4296F, -4.038F, 8.0F, 7.0F, 19.0F, new CubeDeformation(0.0F)).m_171514_(0, 82).m_171488_(-9.0F, -3.4296F, 9.962F, 4.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  42 */         .m_171488_(-6.0F, -7.4296F, -6.038F, 12.0F, 10.0F, 23.0F, new CubeDeformation(0.0F)), 
/*  43 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.7854F, 0.0F, 0.0F));
/*  44 */     PartDefinition cube_r2_r1_r1 = bone.m_171599_("cube_r2_r1_r1", CubeListBuilder.m_171558_().m_171514_(47, 0).m_171488_(-4.0F, 2.8502F, -6.9732F, 8.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  45 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -1.4835F, 0.0F, 0.0F));
/*  46 */     PartDefinition cube_r2_r2_r1 = bone.m_171599_("cube_r2_r2_r1", CubeListBuilder.m_171558_().m_171514_(25, 68).m_171488_(-4.2502F, -9.3199F, -4.038F, 3.0F, 2.0F, 19.0F, new CubeDeformation(0.0F)), 
/*  47 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.5942F, 0.5484F, 0.6572F));
/*  48 */     PartDefinition cube_r2_r3_r1 = bone.m_171599_("cube_r2_r3_r1", CubeListBuilder.m_171558_().m_171514_(0, 61).m_171488_(1.2502F, -9.3198F, -4.038F, 3.0F, 2.0F, 19.0F, new CubeDeformation(0.0F)), 
/*  49 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.5942F, -0.5484F, -0.6572F));
/*  50 */     PartDefinition cube_r2_r4_r1 = bone.m_171599_("cube_r2_r4_r1", CubeListBuilder.m_171558_().m_171514_(78, 55).m_171488_(-4.0F, -9.1543F, 1.6275F, 8.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  51 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, 0.0873F, 0.0F, 0.0F));
/*  52 */     PartDefinition cube_r2_r5_r1 = bone.m_171599_("cube_r2_r5_r1", CubeListBuilder.m_171558_().m_171514_(41, 40).m_171488_(-4.0F, 3.1559F, 15.4008F, 8.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  53 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.0436F, 0.0F, 0.0F));
/*     */     
/*  55 */     PartDefinition Head_r1 = bone.m_171599_("Head_r1", 
/*  56 */         CubeListBuilder.m_171558_().m_171514_(50, 68).m_171488_(-5.0F, -12.4307F, -11.391F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(47, 7)
/*  57 */         .m_171488_(-5.0F, -8.4307F, -13.391F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(41, 45).m_171488_(-3.0F, -4.4707F, -12.391F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  58 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.6109F, 0.0F, 0.0F));
/*  59 */     PartDefinition bone_r4_r1 = bone.m_171599_("bone_r4_r1", CubeListBuilder.m_171558_().m_171514_(67, 0).m_171488_(-5.0F, -13.2999F, -8.573F, 10.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  60 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.1746F, 0.0F, 0.0F));
/*  61 */     PartDefinition bone_r1_r1 = bone.m_171599_("bone_r1_r1", CubeListBuilder.m_171558_().m_171514_(41, 33).m_171488_(-6.6791F, -1.8886F, -12.391F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  62 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.4766F, 0.398F, 0.6439F));
/*  63 */     PartDefinition bone_r3_r1 = bone.m_171599_("bone_r3_r1", CubeListBuilder.m_171558_().m_171514_(47, 7).m_171488_(-3.08F, -10.1133F, -9.8323F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  64 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.1309F, 0.0F, 0.0F));
/*  65 */     PartDefinition bone_r2_r1 = bone.m_171599_("bone_r2_r1", CubeListBuilder.m_171558_().m_171514_(13, 0).m_171488_(3.8489F, -1.4574F, -12.391F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  66 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.4419F, -0.4366F, -0.7294F));
/*  67 */     PartDefinition bone5_r1 = bone.m_171599_("bone5_r1", 
/*  68 */         CubeListBuilder.m_171558_().m_171514_(31, 7).m_171480_().m_171488_(-7.4F, 11.6353F, 3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(31, 7).m_171480_()
/*  69 */         .m_171488_(-9.0F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(31, 7).m_171480_().m_171488_(-5.96F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(31, 7)
/*  70 */         .m_171488_(6.4F, 11.6353F, 3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.1F)).m_171514_(31, 7).m_171488_(8.0F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(31, 7)
/*  71 */         .m_171488_(4.96F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(76, 76).m_171488_(-9.0F, 9.5432F, 7.2502F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(80, 42)
/*  72 */         .m_171488_(5.0F, 9.5432F, 7.2502F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), 
/*  73 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.2618F, 0.0F, 0.0F));
/*  74 */     PartDefinition bone_r1 = bone.m_171599_("bone_r1", 
/*  75 */         CubeListBuilder.m_171558_().m_171514_(64, 6).m_171488_(-8.0F, 11.6408F, -14.2845F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.01F)).m_171514_(41, 49).m_171488_(-8.04F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 49)
/*  76 */         .m_171488_(-6.6F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 16).m_171488_(-5.0F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 13)
/*  77 */         .m_171488_(4.0F, 11.6408F, -14.2845F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.01F)).m_171514_(13, 33).m_171488_(3.96F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 13)
/*  78 */         .m_171488_(5.4F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(41, 37).m_171488_(7.0F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)), 
/*  79 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -1.4399F, 0.0F, 0.0F));
/*  80 */     PartDefinition cube_r2_r1 = bone.m_171599_("cube_r2_r1", 
/*  81 */         CubeListBuilder.m_171558_().m_171514_(0, 33).m_171488_(-8.0F, 2.466F, -2.2919F, 4.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(4.0F, 2.466F, -2.2919F, 4.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  82 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -2.138F, 0.0F, 0.0F));
/*  83 */     PartDefinition bone2 = partdefinition.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171423_(1.0F, 26.0F, -1.0F, 0.0F, 2.0944F, 0.0F));
/*  84 */     PartDefinition cube_r2_r2 = bone2.m_171599_("cube_r2_r2", 
/*  85 */         CubeListBuilder.m_171558_().m_171514_(86, 0).m_171488_(5.0F, -3.4296F, 9.962F, 4.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(0, 33).m_171488_(-5.0F, -3.4296F, -5.038F, 10.0F, 7.0F, 21.0F, new CubeDeformation(0.0F)).m_171514_(43, 42)
/*  86 */         .m_171488_(-4.0F, -9.4296F, -4.038F, 8.0F, 7.0F, 19.0F, new CubeDeformation(0.0F)).m_171514_(0, 82).m_171488_(-9.0F, -3.4296F, 9.962F, 4.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  87 */         .m_171488_(-6.0F, -7.4296F, -6.038F, 12.0F, 10.0F, 23.0F, new CubeDeformation(0.0F)), 
/*  88 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.7854F, 0.0F, 0.0F));
/*  89 */     PartDefinition cube_r2_r2_r2 = bone2.m_171599_("cube_r2_r2_r2", CubeListBuilder.m_171558_().m_171514_(47, 0).m_171488_(-4.0F, 2.8502F, -6.9732F, 8.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  90 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -1.4835F, 0.0F, 0.0F));
/*  91 */     PartDefinition cube_r3_r3_r1 = bone2.m_171599_("cube_r3_r3_r1", CubeListBuilder.m_171558_().m_171514_(25, 68).m_171488_(-4.2502F, -9.3199F, -4.038F, 3.0F, 2.0F, 19.0F, new CubeDeformation(0.0F)), 
/*  92 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.5942F, 0.5484F, 0.6572F));
/*  93 */     PartDefinition cube_r2_r4_r2 = bone2.m_171599_("cube_r2_r4_r2", CubeListBuilder.m_171558_().m_171514_(0, 61).m_171488_(1.2502F, -9.3198F, -4.038F, 3.0F, 2.0F, 19.0F, new CubeDeformation(0.0F)), 
/*  94 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.5942F, -0.5484F, -0.6572F));
/*  95 */     PartDefinition cube_r2_r5_r2 = bone2.m_171599_("cube_r2_r5_r2", CubeListBuilder.m_171558_().m_171514_(78, 55).m_171488_(-4.0F, -9.1543F, 1.6275F, 8.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  96 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, 0.0873F, 0.0F, 0.0F));
/*  97 */     PartDefinition cube_r2_r6_r1 = bone2.m_171599_("cube_r2_r6_r1", CubeListBuilder.m_171558_().m_171514_(41, 40).m_171488_(-4.0F, 3.1559F, 15.4008F, 8.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  98 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.0436F, 0.0F, 0.0F));
/*     */     
/* 100 */     PartDefinition Head_r2 = bone2.m_171599_("Head_r2", 
/* 101 */         CubeListBuilder.m_171558_().m_171514_(50, 68).m_171488_(-5.0F, -12.4307F, -11.391F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(47, 7)
/* 102 */         .m_171488_(-5.0F, -8.4307F, -13.391F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(41, 45).m_171488_(-3.0F, -4.4707F, -12.391F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 103 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.6109F, 0.0F, 0.0F));
/* 104 */     PartDefinition bone_r5_r1 = bone2.m_171599_("bone_r5_r1", CubeListBuilder.m_171558_().m_171514_(67, 0).m_171488_(-5.0F, -13.2999F, -8.573F, 10.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 105 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.1746F, 0.0F, 0.0F));
/* 106 */     PartDefinition bone_r2_r2 = bone2.m_171599_("bone_r2_r2", CubeListBuilder.m_171558_().m_171514_(41, 33).m_171488_(-6.6791F, -1.8886F, -12.391F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 107 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.4766F, 0.398F, 0.6439F));
/* 108 */     PartDefinition bone_r4_r2 = bone2.m_171599_("bone_r4_r2", CubeListBuilder.m_171558_().m_171514_(47, 7).m_171488_(-3.08F, -10.1133F, -9.8323F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 109 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.1309F, 0.0F, 0.0F));
/* 110 */     PartDefinition bone_r3_r2 = bone2.m_171599_("bone_r3_r2", CubeListBuilder.m_171558_().m_171514_(13, 0).m_171488_(3.8489F, -1.4574F, -12.391F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 111 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.4419F, -0.4366F, -0.7294F));
/* 112 */     PartDefinition bone6_r1 = bone2.m_171599_("bone6_r1", 
/* 113 */         CubeListBuilder.m_171558_().m_171514_(31, 7).m_171480_().m_171488_(-7.4F, 11.6353F, 3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(31, 7).m_171480_()
/* 114 */         .m_171488_(-9.0F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(31, 7).m_171480_().m_171488_(-5.96F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(31, 7)
/* 115 */         .m_171488_(6.4F, 11.6353F, 3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.1F)).m_171514_(31, 7).m_171488_(8.0F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(31, 7)
/* 116 */         .m_171488_(4.96F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(76, 76).m_171488_(-9.0F, 9.5432F, 7.2502F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(80, 42)
/* 117 */         .m_171488_(5.0F, 9.5432F, 7.2502F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), 
/* 118 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.2618F, 0.0F, 0.0F));
/* 119 */     PartDefinition bone_r2 = bone2.m_171599_("bone_r2", 
/* 120 */         CubeListBuilder.m_171558_().m_171514_(64, 6).m_171488_(-8.0F, 11.6408F, -14.2845F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.01F)).m_171514_(41, 49).m_171488_(-8.04F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 49)
/* 121 */         .m_171488_(-6.6F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 16).m_171488_(-5.0F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 13)
/* 122 */         .m_171488_(4.0F, 11.6408F, -14.2845F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.01F)).m_171514_(13, 33).m_171488_(3.96F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 13)
/* 123 */         .m_171488_(5.4F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(41, 37).m_171488_(7.0F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 124 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -1.4399F, 0.0F, 0.0F));
/* 125 */     PartDefinition cube_r3_r1 = bone2.m_171599_("cube_r3_r1", 
/* 126 */         CubeListBuilder.m_171558_().m_171514_(0, 33).m_171488_(-8.0F, 2.466F, -2.2919F, 4.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(4.0F, 2.466F, -2.2919F, 4.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 127 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -2.138F, 0.0F, 0.0F));
/* 128 */     PartDefinition bone3 = partdefinition.m_171599_("bone3", CubeListBuilder.m_171558_(), PartPose.m_171423_(-1.0F, 28.0F, -1.0F, 0.0F, -2.0944F, 0.0F));
/* 129 */     PartDefinition cube_r3_r2 = bone3.m_171599_("cube_r3_r2", 
/* 130 */         CubeListBuilder.m_171558_().m_171514_(86, 0).m_171488_(5.0F, -3.4296F, 9.962F, 4.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(0, 33).m_171488_(-5.0F, -3.4296F, -5.038F, 10.0F, 7.0F, 21.0F, new CubeDeformation(0.0F)).m_171514_(43, 42)
/* 131 */         .m_171488_(-4.0F, -9.4296F, -4.038F, 8.0F, 7.0F, 19.0F, new CubeDeformation(0.0F)).m_171514_(0, 82).m_171488_(-9.0F, -3.4296F, 9.962F, 4.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 132 */         .m_171488_(-6.0F, -7.4296F, -6.038F, 12.0F, 10.0F, 23.0F, new CubeDeformation(0.0F)), 
/* 133 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.7854F, 0.0F, 0.0F));
/* 134 */     PartDefinition cube_r3_r3_r2 = bone3.m_171599_("cube_r3_r3_r2", CubeListBuilder.m_171558_().m_171514_(47, 0).m_171488_(-4.0F, 2.8502F, -6.9732F, 8.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 135 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -1.4835F, 0.0F, 0.0F));
/* 136 */     PartDefinition cube_r4_r4_r1 = bone3.m_171599_("cube_r4_r4_r1", CubeListBuilder.m_171558_().m_171514_(25, 68).m_171488_(-4.2502F, -9.3199F, -4.038F, 3.0F, 2.0F, 19.0F, new CubeDeformation(0.0F)), 
/* 137 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.5942F, 0.5484F, 0.6572F));
/* 138 */     PartDefinition cube_r2_r5_r3 = bone3.m_171599_("cube_r2_r5_r3", CubeListBuilder.m_171558_().m_171514_(0, 61).m_171488_(1.2502F, -9.3198F, -4.038F, 3.0F, 2.0F, 19.0F, new CubeDeformation(0.0F)), 
/* 139 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.5942F, -0.5484F, -0.6572F));
/* 140 */     PartDefinition cube_r2_r6_r2 = bone3.m_171599_("cube_r2_r6_r2", CubeListBuilder.m_171558_().m_171514_(78, 55).m_171488_(-4.0F, -9.1543F, 1.6275F, 8.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 141 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, 0.0873F, 0.0F, 0.0F));
/* 142 */     PartDefinition cube_r2_r7_r1 = bone3.m_171599_("cube_r2_r7_r1", CubeListBuilder.m_171558_().m_171514_(41, 40).m_171488_(-4.0F, 3.1559F, 15.4008F, 8.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 143 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.0436F, 0.0F, 0.0F));
/*     */     
/* 145 */     PartDefinition Head_r3 = bone3.m_171599_("Head_r3", 
/* 146 */         CubeListBuilder.m_171558_().m_171514_(50, 68).m_171488_(-5.0F, -12.4307F, -11.391F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(47, 7)
/* 147 */         .m_171488_(-5.0F, -8.4307F, -13.391F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(41, 45).m_171488_(-3.0F, -4.4707F, -12.391F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 148 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.6109F, 0.0F, 0.0F));
/* 149 */     PartDefinition bone_r6_r1 = bone3.m_171599_("bone_r6_r1", CubeListBuilder.m_171558_().m_171514_(67, 0).m_171488_(-5.0F, -13.2999F, -8.573F, 10.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 150 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.1746F, 0.0F, 0.0F));
/* 151 */     PartDefinition bone_r3_r3 = bone3.m_171599_("bone_r3_r3", CubeListBuilder.m_171558_().m_171514_(41, 33).m_171488_(-6.6791F, -1.8886F, -12.391F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 152 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.4766F, 0.398F, 0.6439F));
/* 153 */     PartDefinition bone_r5_r2 = bone3.m_171599_("bone_r5_r2", CubeListBuilder.m_171558_().m_171514_(47, 7).m_171488_(-3.08F, -10.1133F, -9.8323F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 154 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.1309F, 0.0F, 0.0F));
/* 155 */     PartDefinition bone_r4_r3 = bone3.m_171599_("bone_r4_r3", CubeListBuilder.m_171558_().m_171514_(13, 0).m_171488_(3.8489F, -1.4574F, -12.391F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 156 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.4419F, -0.4366F, -0.7294F));
/* 157 */     PartDefinition bone7_r1 = bone3.m_171599_("bone7_r1", 
/* 158 */         CubeListBuilder.m_171558_().m_171514_(31, 7).m_171480_().m_171488_(-7.4F, 11.6353F, 3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(31, 7).m_171480_()
/* 159 */         .m_171488_(-9.0F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(31, 7).m_171480_().m_171488_(-5.96F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(31, 7)
/* 160 */         .m_171488_(6.4F, 11.6353F, 3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.1F)).m_171514_(31, 7).m_171488_(8.0F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(31, 7)
/* 161 */         .m_171488_(4.96F, 11.6353F, 4.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(76, 76).m_171488_(-9.0F, 9.5432F, 7.2502F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(80, 42)
/* 162 */         .m_171488_(5.0F, 9.5432F, 7.2502F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), 
/* 163 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -0.2618F, 0.0F, 0.0F));
/* 164 */     PartDefinition bone_r3 = bone3.m_171599_("bone_r3", 
/* 165 */         CubeListBuilder.m_171558_().m_171514_(64, 6).m_171488_(-8.0F, 11.6408F, -14.2845F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.01F)).m_171514_(41, 49).m_171488_(-8.04F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 49)
/* 166 */         .m_171488_(-6.6F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 16).m_171488_(-5.0F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 13)
/* 167 */         .m_171488_(4.0F, 11.6408F, -14.2845F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.01F)).m_171514_(13, 33).m_171488_(3.96F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(47, 13)
/* 168 */         .m_171488_(5.4F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)).m_171514_(41, 37).m_171488_(7.0F, 11.6408F, -16.1645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F)), 
/* 169 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -1.4399F, 0.0F, 0.0F));
/* 170 */     PartDefinition cube_r4_r1 = bone3.m_171599_("cube_r4_r1", 
/* 171 */         CubeListBuilder.m_171558_().m_171514_(0, 33).m_171488_(-8.0F, 2.466F, -2.2919F, 4.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(4.0F, 2.466F, -2.2919F, 4.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 172 */         PartPose.m_171423_(0.0F, -6.6353F, 15.72F, -2.138F, 0.0F, 0.0F));
/* 173 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 178 */     this.bone.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 179 */     this.bone2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 180 */     this.bone3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modeltoad2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */