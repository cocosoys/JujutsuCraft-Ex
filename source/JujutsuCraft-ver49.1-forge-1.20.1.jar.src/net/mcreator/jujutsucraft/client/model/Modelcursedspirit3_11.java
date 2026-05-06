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
/*     */ public class Modelcursedspirit3_11<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_11"), "main");
/*     */   public final ModelPart LH;
/*     */   public final ModelPart RH;
/*     */   public final ModelPart bone8;
/*     */   public final ModelPart cube_r5;
/*     */   public final ModelPart cube_r4;
/*     */   public final ModelPart cube_r3;
/*     */   public final ModelPart cube_r2;
/*     */   public final ModelPart cube_r1;
/*     */   
/*     */   public Modelcursedspirit3_11(ModelPart root) {
/*  36 */     this.LH = root.m_171324_("LH");
/*  37 */     this.RH = root.m_171324_("RH");
/*  38 */     this.bone8 = root.m_171324_("bone8");
/*  39 */     this.cube_r5 = root.m_171324_("cube_r5");
/*  40 */     this.cube_r4 = root.m_171324_("cube_r4");
/*  41 */     this.cube_r3 = root.m_171324_("cube_r3");
/*  42 */     this.cube_r2 = root.m_171324_("cube_r2");
/*  43 */     this.cube_r1 = root.m_171324_("cube_r1");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  47 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  48 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  49 */     PartDefinition LH = partdefinition.m_171599_("LH", 
/*  50 */         CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(0.8766F, -1.5F, -9.6667F, 6.0F, 3.0F, 20.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(24, 0).m_171480_()
/*  51 */         .m_171488_(6.8766F, -1.5F, -5.6667F, 6.0F, 3.0F, 13.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(24, 0).m_171480_().m_171488_(3.8766F, -1.5F, -7.6667F, 6.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(24, 0)
/*  52 */         .m_171480_().m_171488_(-2.5F, -1.5F, -12.5F, 4.0F, 3.0F, 26.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  53 */         PartPose.m_171419_(10.5F, 8.5F, 1.5F));
/*  54 */     PartDefinition cube_r16 = LH.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(-12.5F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  55 */         PartPose.m_171423_(12.1949F, 0.0F, -5.8578F, 0.0F, -0.4363F, 0.0F));
/*  56 */     PartDefinition cube_r17 = LH.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(-12.5F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  57 */         PartPose.m_171423_(12.1949F, 0.0F, 6.8578F, 0.0F, 0.4363F, 0.0F));
/*  58 */     PartDefinition bone10 = LH.m_171599_("bone10", 
/*  59 */         CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(-0.8275F, -1.5F, -5.1667F, 6.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(24, 0).m_171480_()
/*  60 */         .m_171488_(0.1725F, -1.5F, -1.1667F, 14.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(24, 0).m_171480_().m_171488_(4.1725F, -1.5F, -2.1667F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(24, 0)
/*  61 */         .m_171480_().m_171488_(0.1725F, -1.5F, -0.8333F, 14.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  62 */         PartPose.m_171419_(12.7041F, 0.0F, 0.5F));
/*  63 */     PartDefinition cube_r18 = bone10.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(0.5F, -1.5F, -1.5F, 15.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  64 */         PartPose.m_171423_(-0.5092F, 0.0F, -6.3578F, 0.0F, -0.4363F, 0.0F));
/*  65 */     PartDefinition cube_r19 = bone10.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(0.5F, -1.5F, -1.5F, 15.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  66 */         PartPose.m_171423_(-0.5092F, 0.0F, 6.3578F, 0.0F, 0.4363F, 0.0F));
/*     */     
/*  68 */     PartDefinition RH = partdefinition.m_171599_("RH", 
/*  69 */         CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-6.8766F, -1.5F, -9.6667F, 6.0F, 3.0F, 20.0F, new CubeDeformation(0.0F)).m_171514_(24, 0).m_171488_(-12.8766F, -1.5F, -5.6667F, 6.0F, 3.0F, 13.0F, new CubeDeformation(0.0F))
/*  70 */         .m_171514_(24, 0).m_171488_(-9.8766F, -1.5F, -7.6667F, 6.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)).m_171514_(24, 0).m_171488_(-1.5F, -1.5F, -12.5F, 4.0F, 3.0F, 26.0F, new CubeDeformation(0.0F)), 
/*  71 */         PartPose.m_171419_(-10.5F, 8.5F, 1.5F));
/*  72 */     PartDefinition cube_r12 = RH.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-0.5F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  73 */         PartPose.m_171423_(-12.1949F, 0.0F, -5.8578F, 0.0F, 0.4363F, 0.0F));
/*  74 */     PartDefinition cube_r13 = RH.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-0.5F, -1.5F, -1.5F, 13.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  75 */         PartPose.m_171423_(-12.1949F, 0.0F, 6.8578F, 0.0F, -0.4363F, 0.0F));
/*  76 */     PartDefinition bone4 = RH.m_171599_("bone4", 
/*  77 */         CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-5.1725F, -1.5F, -5.1667F, 6.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)).m_171514_(24, 0).m_171488_(-14.1725F, -1.5F, -1.1667F, 14.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
/*  78 */         .m_171514_(24, 0).m_171488_(-10.1725F, -1.5F, -2.1667F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(24, 0).m_171488_(-14.1725F, -1.5F, -0.8333F, 14.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  79 */         PartPose.m_171419_(-12.7041F, 0.0F, 0.5F));
/*  80 */     PartDefinition cube_r14 = bone4.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-15.5F, -1.5F, -1.5F, 15.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  81 */         PartPose.m_171423_(0.5092F, 0.0F, -6.3578F, 0.0F, 0.4363F, 0.0F));
/*  82 */     PartDefinition cube_r15 = bone4.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-15.5F, -1.5F, -1.5F, 15.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  83 */         PartPose.m_171423_(0.5092F, 0.0F, 6.3578F, 0.0F, -0.4363F, 0.0F));
/*  84 */     PartDefinition bone8 = partdefinition.m_171599_("bone8", 
/*  85 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -3.0F, -31.0F, 14.0F, 3.0F, 30.0F, new CubeDeformation(0.0F)).m_171514_(36, 97).m_171488_(-10.0F, -5.0F, -27.0F, 20.0F, 5.0F, 26.0F, new CubeDeformation(0.0F)), 
/*  86 */         PartPose.m_171419_(0.0F, 11.0F, 16.0F));
/*  87 */     PartDefinition bone5 = bone8.m_171599_("bone5", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-2.0F, -2.5F, -1.4139F, 4.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, -2.5F, -5.5861F));
/*  88 */     PartDefinition cube_r6 = bone5.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(-2.0F, -2.5F, -18.0F, 7.0F, 5.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  89 */         PartPose.m_171423_(-3.1561F, 0.0F, 16.5123F, 0.0F, 0.1745F, 0.0F));
/*  90 */     PartDefinition cube_r7 = bone5.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-5.0F, -2.5F, -18.0F, 7.0F, 5.0F, 17.0F, new CubeDeformation(0.0F)), 
/*  91 */         PartPose.m_171423_(3.1561F, 0.0F, 16.5123F, 0.0F, -0.1745F, 0.0F));
/*  92 */     PartDefinition bone6 = bone5.m_171599_("bone6", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-2.0F, -2.5F, -0.9131F, 4.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 8.4993F));
/*  93 */     PartDefinition cube_r8 = bone6.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(-2.0F, -2.5F, -9.0F, 5.0F, 5.0F, 20.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  94 */         PartPose.m_171423_(-3.1561F, 0.0F, 8.013F, 0.0F, 0.1745F, 0.0F));
/*  95 */     PartDefinition cube_r9 = bone6.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-3.0F, -2.5F, -9.0F, 5.0F, 5.0F, 20.0F, new CubeDeformation(0.0F)), 
/*  96 */         PartPose.m_171423_(3.1561F, 0.0F, 8.013F, 0.0F, -0.1745F, 0.0F));
/*  97 */     PartDefinition bone7 = bone6.m_171599_("bone7", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-2.0F, -2.5F, -0.8394F, 4.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 13.9262F));
/*  98 */     PartDefinition cube_r10 = bone7.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(-2.0F, -2.5F, 5.0F, 4.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  99 */         PartPose.m_171423_(-3.1561F, 0.0F, -5.9132F, 0.0F, 0.1745F, 0.0F));
/* 100 */     PartDefinition cube_r11 = bone7.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-2.0F, -2.5F, 5.0F, 4.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)), 
/* 101 */         PartPose.m_171423_(3.1561F, 0.0F, -5.9132F, 0.0F, -0.1745F, 0.0F));
/* 102 */     PartDefinition cube_r5 = partdefinition.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(5.0F, -5.0F, -11.0F, 5.0F, 5.0F, 11.0F, new CubeDeformation(0.0F)), 
/* 103 */         PartPose.m_171423_(-4.1956F, 11.0F, 10.5857F, 0.0F, -1.1345F, 0.0F));
/* 104 */     PartDefinition cube_r4 = partdefinition.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(-10.0F, -5.0F, -11.0F, 5.0F, 5.0F, 11.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 105 */         PartPose.m_171423_(4.1956F, 11.0F, 10.5857F, 0.0F, 1.1345F, 0.0F));
/* 106 */     PartDefinition cube_r3 = partdefinition.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-1.5F, -2.5F, -5.5F, 3.0F, 5.0F, 11.0F, new CubeDeformation(0.0F)), 
/* 107 */         PartPose.m_171423_(7.1665F, 9.8383F, -14.9986F, 0.2618F, 0.3054F, 0.0F));
/* 108 */     PartDefinition cube_r2 = partdefinition.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171480_().m_171488_(-1.5F, -2.5F, -5.5F, 3.0F, 5.0F, 11.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 109 */         PartPose.m_171423_(-7.1665F, 9.8383F, -14.9986F, 0.2618F, -0.3054F, 0.0F));
/* 110 */     PartDefinition cube_r1 = partdefinition.m_171599_("cube_r1", 
/* 111 */         CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-7.0F, -1.5F, -2.0F, 14.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(24, 0).m_171488_(-7.0F, -1.5F, -2.5F, 14.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 112 */         PartPose.m_171423_(0.0F, 8.2015F, -12.0915F, 0.4712F, 0.0F, 0.0F));
/* 113 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 118 */     this.LH.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 119 */     this.RH.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 120 */     this.bone8.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 121 */     this.cube_r5.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 122 */     this.cube_r4.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 123 */     this.cube_r3.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 124 */     this.cube_r2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 125 */     this.cube_r1.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 129 */     this.RH.f_104205_ = Mth.m_14089_(limbSwing * 0.6662F) * limbSwingAmount;
/* 130 */     this.LH.f_104205_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_11.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */