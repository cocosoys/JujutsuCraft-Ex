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
/*     */ public class ModelMahoraga_dog6<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_mahoraga_dog_6"), "main");
/*     */   public final ModelPart bone;
/*     */   
/*     */   public ModelMahoraga_dog6(ModelPart root) {
/*  28 */     this.bone = root.m_171324_("bone");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition bone = partdefinition.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  35 */     PartDefinition Tail = bone.m_171599_("Tail", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.1F, -2.8234F, 4.8331F, 0.3491F, 0.0F, 0.0F));
/*  36 */     PartDefinition Tail_r1 = Tail.m_171599_("Tail_r1", 
/*  37 */         CubeListBuilder.m_171558_().m_171514_(0, 23).m_171488_(-1.0F, -1.7247F, 0.613F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.5F)).m_171514_(0, 24).m_171488_(-1.0F, -1.7247F, -4.387F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  38 */         PartPose.m_171423_(-0.1F, 3.6481F, 2.9539F, -0.3927F, 0.0F, 0.0F));
/*  39 */     PartDefinition RightLeg = bone.m_171599_("RightLeg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-3.0F, -11.6751F, 5.7979F));
/*  40 */     PartDefinition RightLeg_r1 = RightLeg.m_171599_("RightLeg_r1", CubeListBuilder.m_171558_().m_171514_(0, 15).m_171480_().m_171488_(-1.5F, -5.7296F, -1.4804F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 15).m_171480_()
/*  41 */         .m_171488_(-1.0F, 0.2296F, -1.0196F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), PartPose.m_171423_(-0.1468F, 7.07F, -2.0796F, -2.0944F, 0.3927F, 0.0F));
/*  42 */     PartDefinition RightLeg_r2 = RightLeg.m_171599_("RightLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 15).m_171480_().m_171488_(-1.0F, -2.7F, -1.5F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  43 */         PartPose.m_171423_(-0.9888F, 7.9751F, -4.094F, 0.3491F, 0.3927F, 0.0F));
/*  44 */     PartDefinition RightLeg_r3 = RightLeg.m_171599_("RightLeg_r3", CubeListBuilder.m_171558_().m_171514_(22, 3).m_171480_().m_171488_(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  45 */         PartPose.m_171423_(-1.1183F, 11.1751F, -4.577F, 0.0F, 0.3927F, 0.0F));
/*  46 */     PartDefinition LeftLeg = bone.m_171599_("LeftLeg", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, -11.6751F, 5.7979F));
/*  47 */     PartDefinition LeftLeg_r1 = LeftLeg.m_171599_("LeftLeg_r1", 
/*  48 */         CubeListBuilder.m_171558_().m_171514_(0, 15).m_171488_(-1.5F, -5.7296F, -1.4804F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 15).m_171488_(-1.0F, 0.2296F, -1.0196F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), 
/*  49 */         PartPose.m_171423_(0.1468F, 7.07F, -2.0796F, -2.0944F, -0.3927F, 0.0F));
/*  50 */     PartDefinition LeftLeg_r2 = LeftLeg.m_171599_("LeftLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 15).m_171488_(-1.0F, -2.7F, -1.5F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  51 */         PartPose.m_171423_(0.9888F, 7.9751F, -4.094F, 0.3491F, -0.3927F, 0.0F));
/*  52 */     PartDefinition LeftLeg_r3 = LeftLeg.m_171599_("LeftLeg_r3", CubeListBuilder.m_171558_().m_171514_(22, 3).m_171488_(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), 
/*  53 */         PartPose.m_171423_(1.1183F, 11.1751F, -4.577F, 0.0F, -0.3927F, 0.0F));
/*  54 */     PartDefinition RightArm = bone.m_171599_("RightArm", CubeListBuilder.m_171558_().m_171514_(22, 3).m_171480_().m_171488_(-0.6F, 10.6751F, -0.3979F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  55 */         PartPose.m_171419_(-2.8F, -11.6751F, -4.2021F));
/*  56 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(0, 15).m_171480_().m_171488_(-1.5F, -5.4633F, -1.5081F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 15).m_171480_()
/*  57 */         .m_171488_(-1.0F, -0.2367F, -0.9919F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)).m_171555_(false), PartPose.m_171423_(0.4F, 3.3861F, 1.5443F, 0.0436F, 0.0F, 0.0F));
/*  58 */     PartDefinition RightArm_r2 = RightArm.m_171599_("RightArm_r2", CubeListBuilder.m_171558_().m_171514_(0, 15).m_171480_().m_171488_(-1.0F, -4.6F, -0.7F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  59 */         PartPose.m_171423_(0.4F, 9.6751F, 1.6021F, -0.0436F, 0.0F, 0.0F));
/*  60 */     PartDefinition LeftArm = bone.m_171599_("LeftArm", CubeListBuilder.m_171558_().m_171514_(22, 3).m_171488_(-1.4F, 10.6751F, -0.3979F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.m_171419_(2.8F, -11.6751F, -4.2021F));
/*  61 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", 
/*  62 */         CubeListBuilder.m_171558_().m_171514_(0, 15).m_171488_(-1.5F, -5.4633F, -1.5081F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 15).m_171488_(-1.0F, -0.2367F, -0.9919F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), 
/*  63 */         PartPose.m_171423_(-0.4F, 3.3861F, 1.5443F, 0.0436F, 0.0F, 0.0F));
/*  64 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", CubeListBuilder.m_171558_().m_171514_(0, 15).m_171488_(-1.0F, -4.6F, -0.7F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), 
/*  65 */         PartPose.m_171423_(-0.4F, 9.6751F, 1.6021F, -0.0436F, 0.0F, 0.0F));
/*  66 */     PartDefinition BodyMain = bone.m_171599_("BodyMain", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 2.0F, 0.7F, -0.3491F, 0.0F, 0.0F));
/*  67 */     PartDefinition BodyMain_r1 = BodyMain.m_171599_("BodyMain_r1", 
/*  68 */         CubeListBuilder.m_171558_().m_171514_(8, 23).m_171488_(-2.0F, -3.4178F, -3.8675F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)).m_171514_(0, 20).m_171488_(-3.0F, -1.9178F, -0.3675F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.2F)).m_171514_(0, 20)
/*  69 */         .m_171488_(-3.5F, -2.9178F, -2.8675F, 7.0F, 5.0F, 6.0F, new CubeDeformation(0.2F)).m_171514_(1, 16).m_171488_(-2.5F, -3.4178F, -1.8675F, 5.0F, 7.0F, 9.0F, new CubeDeformation(0.2F)), 
/*  70 */         PartPose.m_171423_(0.0F, -12.0822F, -6.1325F, -0.48F, 0.0F, 0.0F));
/*  71 */     PartDefinition BodyMain_r2 = BodyMain.m_171599_("BodyMain_r2", CubeListBuilder.m_171558_().m_171514_(0, 19).m_171488_(-2.5F, -2.5F, -3.5F, 4.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), 
/*  72 */         PartPose.m_171423_(0.5F, -14.1998F, -8.3884F, -0.5236F, 0.0F, 0.0F));
/*  73 */     PartDefinition BodyMain_r3 = BodyMain.m_171599_("BodyMain_r3", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-2.4262F, -8.0F, -10.5F, 5.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)), 
/*  74 */         PartPose.m_171423_(-0.0738F, -0.5F, 1.5F, -0.7418F, 0.0F, 0.0F));
/*  75 */     PartDefinition Head = bone.m_171599_("Head", CubeListBuilder.m_171558_().m_171514_(0, 5).m_171488_(-1.6131F, -2.6F, -3.2685F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(8, 0)
/*  76 */         .m_171488_(-0.6131F, -1.5F, -6.0685F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).m_171514_(10, 0).m_171488_(-1.1131F, -1.2F, -5.7685F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  77 */         PartPose.m_171423_(0.1131F, -16.4F, -5.7315F, -0.7854F, 0.0F, 0.0F));
/*  78 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(26, 0).m_171480_().m_171488_(0.153F, -0.7496F, -1.0553F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/*  79 */         PartPose.m_171423_(-0.1131F, -2.9268F, -0.7685F, -0.8112F, -0.0557F, 0.3699F));
/*  80 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(26, 0).m_171488_(-2.153F, -0.7496F, -1.0553F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), 
/*  81 */         PartPose.m_171423_(-0.1131F, -2.9268F, -0.7685F, -0.8112F, 0.0557F, -0.3699F));
/*  82 */     PartDefinition Head_r3 = Head.m_171599_("Head_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.4262F, -19.973F, -14.8042F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1F)), 
/*  83 */         PartPose.m_171423_(0.3131F, 2.473F, 19.9357F, 0.7854F, 0.0F, 0.0F));
/*  84 */     PartDefinition Head_r4 = Head.m_171599_("Head_r4", CubeListBuilder.m_171558_().m_171514_(0, 28).m_171488_(-1.0F, -0.3F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  85 */         PartPose.m_171423_(-0.1131F, 1.0F, -3.7685F, 0.2618F, 0.0F, 0.0F));
/*  86 */     PartDefinition NeckHair = Head.m_171599_("NeckHair", CubeListBuilder.m_171558_(), PartPose.m_171423_(-0.1131F, -1.0213F, 1.6337F, 0.6981F, 0.0F, 0.0F));
/*  87 */     PartDefinition BodyMain_r4 = NeckHair.m_171599_("BodyMain_r4", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171488_(-1.5F, 0.3F, -2.4F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  88 */         PartPose.m_171423_(0.0F, 3.4393F, -2.1645F, -1.5272F, 0.0F, 0.0F));
/*  89 */     PartDefinition BodyMain_r5 = NeckHair.m_171599_("BodyMain_r5", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171480_().m_171488_(-1.5F, 0.9476F, 1.2719F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  90 */         PartPose.m_171423_(0.0F, -1.397F, -1.7657F, -0.3055F, 0.4929F, 2.6897F));
/*  91 */     PartDefinition BodyMain_r6 = NeckHair.m_171599_("BodyMain_r6", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171480_().m_171488_(-2.1F, 0.4F, -2.7F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  92 */         PartPose.m_171423_(-3.4027F, 1.5843F, 0.2506F, -0.7167F, 0.4882F, 1.4423F));
/*  93 */     PartDefinition BodyMain_r7 = NeckHair.m_171599_("BodyMain_r7", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171480_().m_171488_(-1.5F, 0.9476F, 1.4719F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  94 */         PartPose.m_171423_(0.0F, -1.397F, -0.7657F, -0.5856F, 0.5567F, 1.9062F));
/*  95 */     PartDefinition BodyMain_r8 = NeckHair.m_171599_("BodyMain_r8", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171488_(-0.9F, 0.4F, -2.7F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  96 */         PartPose.m_171423_(3.4027F, 1.5843F, 0.2506F, -0.7167F, -0.4882F, -1.4423F));
/*  97 */     PartDefinition BodyMain_r9 = NeckHair.m_171599_("BodyMain_r9", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171488_(-1.5F, 0.9476F, 1.4719F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)), 
/*  98 */         PartPose.m_171423_(0.0F, -1.397F, -0.7657F, -0.5856F, -0.5567F, -1.9062F));
/*  99 */     PartDefinition BodyMain_r10 = NeckHair.m_171599_("BodyMain_r10", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171480_().m_171488_(-1.5F, 0.9476F, 1.4719F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 100 */         PartPose.m_171423_(0.2F, -1.397F, -1.7657F, -0.8384F, 0.6142F, 1.7659F));
/* 101 */     PartDefinition BodyMain_r11 = NeckHair.m_171599_("BodyMain_r11", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171480_().m_171488_(-2.1F, 0.4F, -2.7F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 102 */         PartPose.m_171423_(-3.2027F, 1.5843F, -0.7494F, -0.9572F, 0.4483F, 1.3333F));
/* 103 */     PartDefinition BodyMain_r12 = NeckHair.m_171599_("BodyMain_r12", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171480_().m_171488_(-1.5F, -0.6F, -2.5F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 104 */         PartPose.m_171423_(-2.5339F, 2.5188F, -2.2462F, -1.3573F, 0.4969F, 0.6107F));
/* 105 */     PartDefinition BodyMain_r13 = NeckHair.m_171599_("BodyMain_r13", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171488_(-1.5F, -0.6F, -2.5F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 106 */         PartPose.m_171423_(2.5339F, 2.5188F, -2.2462F, -1.3573F, -0.4969F, -0.6107F));
/* 107 */     PartDefinition BodyMain_r14 = NeckHair.m_171599_("BodyMain_r14", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171488_(-0.9F, 0.4F, -2.7F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 108 */         PartPose.m_171423_(3.2027F, 1.5843F, -0.7494F, -0.9572F, -0.4483F, -1.3333F));
/* 109 */     PartDefinition BodyMain_r15 = NeckHair.m_171599_("BodyMain_r15", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171488_(-1.5F, 1.4476F, 0.7719F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 110 */         PartPose.m_171423_(0.0F, -1.397F, -1.7657F, -0.0873F, 0.0F, -3.1416F));
/* 111 */     PartDefinition BodyMain_r16 = NeckHair.m_171599_("BodyMain_r16", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171488_(-1.5F, 0.9476F, 1.4719F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 112 */         PartPose.m_171423_(-0.2F, -1.397F, -1.7657F, -0.8384F, -0.6142F, -1.7659F));
/* 113 */     PartDefinition BodyMain_r17 = NeckHair.m_171599_("BodyMain_r17", CubeListBuilder.m_171558_().m_171514_(16, 9).m_171488_(-1.5F, 0.9476F, 1.2719F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.1F)), 
/* 114 */         PartPose.m_171423_(0.0F, -1.397F, -1.7657F, -0.3055F, -0.4929F, -2.6897F));
/* 115 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 120 */     this.bone.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelMahoraga_dog6.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */