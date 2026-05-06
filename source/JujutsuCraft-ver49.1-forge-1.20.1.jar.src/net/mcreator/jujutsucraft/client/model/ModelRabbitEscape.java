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
/*     */ public class ModelRabbitEscape<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  25 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_rabbit_escape"), "main");
/*     */   public final ModelPart Head;
/*     */   public final ModelPart Body;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftLeg;
/*     */   
/*     */   public ModelRabbitEscape(ModelPart root) {
/*  34 */     this.Head = root.m_171324_("Head");
/*  35 */     this.Body = root.m_171324_("Body");
/*  36 */     this.RightArm = root.m_171324_("RightArm");
/*  37 */     this.LeftArm = root.m_171324_("LeftArm");
/*  38 */     this.RightLeg = root.m_171324_("RightLeg");
/*  39 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  43 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  44 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*     */     
/*  46 */     PartDefinition Head = partdefinition.m_171599_("Head", 
/*  47 */         CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.0F, -1.8213F, -3.8787F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.4F)).m_171514_(0, 28).m_171488_(-1.5F, -0.1F, -6.4F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
/*  48 */         .m_171514_(20, 22).m_171488_(-0.5F, -0.4F, -6.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)).m_171514_(0, 21).m_171488_(-2.5F, -0.1F, -4.6101F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.01F)), 
/*  49 */         PartPose.m_171419_(0.0F, 16.7F, 0.3F));
/*  50 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(26, 26).m_171480_().m_171488_(0.9292F, -12.8353F, -1.643F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F)).m_171555_(false), 
/*  51 */         PartPose.m_171423_(-2.8799F, 5.4623F, -6.3812F, -0.5171F, -0.4326F, 0.5045F));
/*  52 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(26, 26).m_171488_(-2.9292F, -12.8353F, -1.643F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F)), 
/*  53 */         PartPose.m_171423_(2.8799F, 5.4623F, -6.3812F, -0.5171F, 0.4326F, -0.5045F));
/*  54 */     PartDefinition Head_r3 = Head.m_171599_("Head_r3", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.0F, -9.3909F, -5.2406F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  55 */         PartPose.m_171423_(-0.5F, 8.1247F, -7.2134F, -0.7854F, 0.0F, 0.0F));
/*  56 */     PartDefinition Head_r4 = Head.m_171599_("Head_r4", 
/*  57 */         CubeListBuilder.m_171558_().m_171514_(20, 16).m_171488_(0.542F, -8.8909F, -6.4462F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.2F)).m_171514_(26, 22).m_171488_(1.342F, -8.3909F, -5.6462F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)), 
/*  58 */         PartPose.m_171423_(1.8683F, 8.5533F, -6.4191F, -0.8408F, 0.321F, -0.3389F));
/*  59 */     PartDefinition Head_r5 = Head.m_171599_("Head_r5", CubeListBuilder.m_171558_().m_171514_(20, 16).m_171480_().m_171488_(-3.542F, -8.8909F, -6.4462F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.2F)).m_171555_(false).m_171514_(26, 22).m_171480_()
/*  60 */         .m_171488_(-2.342F, -8.3909F, -5.6462F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171423_(-1.8683F, 8.5533F, -6.4191F, -0.8408F, -0.321F, 0.3389F));
/*  61 */     PartDefinition Head_r6 = Head.m_171599_("Head_r6", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-0.389F, -9.5482F, -4.2201F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.01F)), 
/*  62 */         PartPose.m_171423_(6.3321F, 3.8141F, -0.39F, 0.0F, 0.0F, -1.103F));
/*  63 */     PartDefinition Head_r7 = Head.m_171599_("Head_r7", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.0F, -10.092F, -1.2768F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.4F)), 
/*  64 */         PartPose.m_171423_(0.0F, 6.7247F, -6.8533F, -0.7854F, 0.0F, 0.0F));
/*  65 */     PartDefinition Head_r8 = Head.m_171599_("Head_r8", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171480_().m_171488_(-1.611F, -9.5482F, -4.2201F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.01F)).m_171555_(false), 
/*  66 */         PartPose.m_171423_(-6.3321F, 3.8141F, -0.39F, 0.0F, 0.0F, 1.103F));
/*  67 */     PartDefinition Head_r9 = Head.m_171599_("Head_r9", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-2.8411F, -7.7F, -4.94F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)), 
/*  68 */         PartPose.m_171423_(-1.1615F, 7.6F, -0.7113F, 0.0F, -0.4625F, 0.0F));
/*  69 */     PartDefinition Head_r10 = Head.m_171599_("Head_r10", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171480_().m_171488_(0.8411F, -7.7F, -4.94F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/*  70 */         PartPose.m_171423_(1.1615F, 7.6F, -0.7113F, 0.0F, 0.4625F, 0.0F));
/*  71 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-2.5F, -6.4419F, -0.5537F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.m_171419_(0.0F, 22.6118F, -0.6595F));
/*  72 */     PartDefinition Body_r1 = Body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.0F, -6.4182F, 7.5084F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.2F)), 
/*  73 */         PartPose.m_171423_(0.0F, 0.3F, 0.0F, -0.1746F, 0.0F, 0.0F));
/*  74 */     PartDefinition Body_r2 = Body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-2.5F, -5.8724F, 1.4105F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.3F)), 
/*  75 */         PartPose.m_171423_(0.0F, -1.3499F, -0.5682F, -0.3491F, 0.0F, 0.0F));
/*  76 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171480_().m_171488_(-0.4F, 4.2F, -4.819F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  77 */         PartPose.m_171419_(-3.0F, 18.8F, 0.5F));
/*  78 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171480_().m_171488_(-3.4F, -6.1043F, 0.416F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  79 */         PartPose.m_171423_(3.0F, 3.8858F, -3.7871F, -0.6632F, 0.0F, 0.0F));
/*  80 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.6F, 4.2F, -4.819F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.m_171419_(3.0F, 18.8F, 0.5F));
/*  81 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(1.4F, -6.1043F, 0.416F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  82 */         PartPose.m_171423_(-3.0F, 3.8858F, -3.7871F, -0.6632F, 0.0F, 0.0F));
/*  83 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171480_().m_171488_(-0.7F, 3.3F, -1.419F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  84 */         PartPose.m_171419_(-3.3F, 19.7F, 4.9F));
/*  85 */     PartDefinition RightLeg_r1 = RightLeg.m_171599_("RightLeg_r1", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-4.0F, -4.7204F, 4.0145F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  86 */         PartPose.m_171423_(3.3F, 0.1067F, -5.5871F, -0.5934F, 0.0F, 0.0F));
/*  87 */     PartDefinition RightLeg_r2 = RightLeg.m_171599_("RightLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-4.0F, -2.8828F, 6.4173F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)), 
/*  88 */         PartPose.m_171423_(3.3F, -5.8392F, 1.0397F, -1.6057F, 0.0F, 0.0F));
/*  89 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.3F, 3.3F, -1.419F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(3.3F, 19.7F, 4.9F));
/*  90 */     PartDefinition LeftLeg_r1 = LeftLeg.m_171599_("LeftLeg_r1", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171480_().m_171488_(2.0F, -4.7204F, 4.0145F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  91 */         PartPose.m_171423_(-3.3F, 0.1067F, -5.5871F, -0.5934F, 0.0F, 0.0F));
/*  92 */     PartDefinition LeftLeg_r2 = LeftLeg.m_171599_("LeftLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171480_().m_171488_(2.0F, -2.8828F, 6.4173F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/*  93 */         PartPose.m_171423_(-3.3F, -5.8392F, 1.0397F, -1.6057F, 0.0F, 0.0F));
/*  94 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/*  99 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 100 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 101 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 102 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 103 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 104 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 108 */     this.RightArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 109 */     this.LeftLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/* 110 */     this.Head.f_104204_ = netHeadYaw / 57.295776F;
/* 111 */     this.Head.f_104203_ = headPitch / 57.295776F;
/* 112 */     this.LeftArm.f_104203_ = Mth.m_14089_(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
/* 113 */     this.RightLeg.f_104203_ = Mth.m_14089_(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelRabbitEscape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */