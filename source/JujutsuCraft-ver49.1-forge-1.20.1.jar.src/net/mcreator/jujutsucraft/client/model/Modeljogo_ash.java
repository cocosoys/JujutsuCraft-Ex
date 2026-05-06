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
/*     */ public class Modeljogo_ash<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modeljogo_ash"), "main");
/*     */   public final ModelPart Body;
/*     */   
/*     */   public Modeljogo_ash(ModelPart root) {
/*  28 */     this.Body = root.m_171324_("Body");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition Body = partdefinition.m_171599_("Body", 
/*  35 */         CubeListBuilder.m_171558_().m_171514_(0, 10).m_171480_().m_171488_(3.089F, -1.0523F, -2.12F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.88F)).m_171555_(false).m_171514_(45, 0).m_171480_()
/*  36 */         .m_171488_(3.089F, -0.9723F, -0.52F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-1.4F)).m_171555_(false).m_171514_(45, 0).m_171480_().m_171488_(3.089F, -0.4523F, -0.52F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-1.4F)).m_171555_(false).m_171514_(0, 10)
/*  37 */         .m_171480_().m_171488_(3.089F, -1.5723F, 1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.16F)).m_171555_(false).m_171514_(32, 69).m_171488_(3.089F, -6.5723F, 1.4F, 3.0F, 8.0F, 3.0F, new CubeDeformation(-1.32F)).m_171514_(0, 10)
/*  38 */         .m_171488_(-6.409F, -1.0523F, -2.12F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.52F)).m_171514_(45, 0).m_171488_(-6.409F, -0.9723F, -0.52F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-1.04F)).m_171514_(45, 0)
/*  39 */         .m_171488_(-6.409F, -0.4523F, -0.52F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-1.04F)).m_171514_(0, 10).m_171488_(-6.409F, -1.5723F, 1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.8F)).m_171514_(44, 74)
/*  40 */         .m_171488_(-6.409F, -6.5723F, 1.4F, 3.0F, 8.0F, 3.0F, new CubeDeformation(-0.96F)).m_171514_(3, 16).m_171488_(-5.56F, -20.36F, 0.36F, 11.0F, 11.0F, 6.0F, new CubeDeformation(-0.24F)).m_171514_(0, 3)
/*  41 */         .m_171488_(0.92F, -30.4F, -3.12F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.224F)).m_171514_(0, 3).m_171488_(1.68F, -28.88F, -3.08F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.184F)).m_171514_(0, 0)
/*  42 */         .m_171488_(1.68F, -29.28F, -2.88F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.184F)).m_171514_(0, 0).m_171488_(-2.6F, -28.88F, -3.04F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.184F)).m_171514_(0, 0)
/*  43 */         .m_171488_(-2.32F, -29.28F, -2.88F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.184F)).m_171514_(0, 0).m_171488_(-2.12F, -30.24F, -2.56F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.184F)).m_171514_(0, 0)
/*  44 */         .m_171488_(1.48F, -30.24F, -2.56F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.184F)).m_171514_(0, 3).m_171488_(-1.12F, -30.4F, -3.12F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.144F)).m_171514_(56, 24)
/*  45 */         .m_171488_(1.4F, -30.4F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.224F)).m_171514_(56, 24).m_171488_(-1.8F, -30.4F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.224F)).m_171514_(24, 46)
/*  46 */         .m_171488_(-2.8F, -31.24F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(-1.464F)).m_171514_(25, 25).m_171488_(-3.32F, -29.52F, -4.0F, 7.0F, 4.0F, 7.0F, new CubeDeformation(-1.224F)).m_171514_(25, 25)
/*  47 */         .m_171488_(-3.32F, -29.52F, -4.0F, 7.0F, 4.0F, 7.0F, new CubeDeformation(-1.224F)).m_171514_(24, 36).m_171488_(-3.32F, -30.08F, -4.0F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-1.224F)).m_171514_(67, 64)
/*  48 */         .m_171488_(1.24F, -29.24F, -4.0F, 2.0F, 5.0F, 7.0F, new CubeDeformation(-0.864F)).m_171514_(67, 64).m_171488_(0.96F, -29.24F, -4.0F, 2.0F, 5.0F, 7.0F, new CubeDeformation(-0.864F)).m_171514_(46, 29)
/*  49 */         .m_171488_(-3.32F, -29.24F, -4.12F, 6.0F, 3.0F, 7.0F, new CubeDeformation(-0.864F)).m_171514_(48, 59).m_171488_(-2.96F, -25.56F, -4.16F, 6.0F, 2.0F, 7.0F, new CubeDeformation(-0.824F)).m_171514_(45, 39)
/*  50 */         .m_171488_(-3.32F, -25.8F, -4.0F, 7.0F, 2.0F, 7.0F, new CubeDeformation(-0.704F)).m_171514_(66, 41).m_171488_(-3.32F, -28.32F, -4.0F, 3.0F, 4.0F, 7.0F, new CubeDeformation(-0.704F)).m_171514_(44, 14)
/*  51 */         .m_171488_(-4.3155F, -28.3148F, -3.4F, 9.0F, 5.0F, 5.0F, new CubeDeformation(-1.248F)).m_171514_(0, 22).m_171488_(-5.3155F, -28.3148F, -3.4F, 11.0F, 5.0F, 5.0F, new CubeDeformation(-1.808F)).m_171514_(48, 59)
/*  52 */         .m_171488_(-2.92F, -26.36F, -4.36F, 6.0F, 2.0F, 7.0F, new CubeDeformation(-0.904F)).m_171514_(18, 46).m_171488_(-1.5115F, -27.9569F, -4.36F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171514_(18, 46)
/*  53 */         .m_171488_(-1.1515F, -27.9569F, -4.36F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)), 
/*  54 */         PartPose.m_171419_(0.0F, 23.0F, 0.0F));
/*  55 */     PartDefinition Body_r1 = Body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(0, 32).m_171488_(-15.872F, -7.96F, 9.92F, 5.0F, 7.0F, 7.0F, new CubeDeformation(-1.944F)), 
/*  56 */         PartPose.m_171423_(4.6608F, -20.6134F, -0.6315F, -1.4523F, -0.086F, 0.179F));
/*  57 */     PartDefinition Body_r2 = Body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-15.872F, -7.52F, 4.8F, 6.0F, 6.0F, 16.0F, new CubeDeformation(-1.584F)), 
/*  58 */         PartPose.m_171423_(9.6318F, -22.1433F, 0.6918F, -1.4871F, -0.1736F, 0.446F));
/*  59 */     PartDefinition Body_r3 = Body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(28, 0).m_171488_(10.872F, -7.96F, 9.92F, 5.0F, 7.0F, 7.0F, new CubeDeformation(-1.944F)), 
/*  60 */         PartPose.m_171423_(-4.8096F, -20.5625F, -0.6378F, -1.4523F, 0.086F, -0.179F));
/*  61 */     PartDefinition Body_r4 = Body.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(9.872F, -7.52F, 4.8F, 6.0F, 6.0F, 16.0F, new CubeDeformation(-1.504F)).m_171555_(false), 
/*  62 */         PartPose.m_171423_(-9.7806F, -22.0923F, 0.6855F, -1.4871F, 0.1736F, -0.446F));
/*  63 */     PartDefinition Body_r5 = Body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(45, 68).m_171480_().m_171488_(9.872F, -6.76F, 1.4F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.384F)).m_171555_(false), 
/*  64 */         PartPose.m_171423_(-11.152F, -23.6565F, -0.3494F, -1.4848F, 0.0151F, -0.1739F));
/*  65 */     PartDefinition Body_r6 = Body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(45, 68).m_171488_(-16.872F, -6.76F, 1.4F, 7.0F, 3.0F, 3.0F, new CubeDeformation(-0.424F)), 
/*  66 */         PartPose.m_171423_(11.152F, -23.6565F, -0.3494F, -1.4848F, -0.0151F, 0.1739F));
/*     */     
/*  68 */     PartDefinition Body_r7 = Body.m_171599_("Body_r7", 
/*  69 */         CubeListBuilder.m_171558_().m_171514_(46, 24).m_171488_(-0.752F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171514_(46, 24)
/*  70 */         .m_171488_(-0.992F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171514_(46, 24).m_171488_(-1.232F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)), 
/*  71 */         PartPose.m_171423_(-1.3505F, -26.3137F, -3.6F, 0.0F, 0.0F, -1.0036F));
/*  72 */     PartDefinition Body_r8 = Body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(46, 24).m_171488_(-0.752F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)), 
/*  73 */         PartPose.m_171423_(-1.3158F, -26.4899F, -3.6F, 0.0F, 0.0F, -0.6109F));
/*  74 */     PartDefinition Body_r9 = Body.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(46, 24).m_171488_(-0.752F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)), 
/*  75 */         PartPose.m_171423_(-1.175F, -26.6362F, -3.6F, 0.0F, 0.0F, -0.3491F));
/*  76 */     PartDefinition Body_r10 = Body.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(46, 24).m_171488_(-0.752F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)), 
/*  77 */         PartPose.m_171423_(-0.9743F, -26.7347F, -3.6F, 0.0F, 0.0F, -0.1745F));
/*  78 */     PartDefinition Body_r11 = Body.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(46, 24).m_171480_().m_171488_(-1.248F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171555_(false), 
/*  79 */         PartPose.m_171423_(1.2943F, -26.7347F, -3.6F, 0.0F, 0.0F, 0.1745F));
/*  80 */     PartDefinition Body_r12 = Body.m_171599_("Body_r12", CubeListBuilder.m_171558_().m_171514_(46, 24).m_171480_().m_171488_(-1.248F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171555_(false), 
/*  81 */         PartPose.m_171423_(1.495F, -26.6362F, -3.6F, 0.0F, 0.0F, 0.3491F));
/*  82 */     PartDefinition Body_r13 = Body.m_171599_("Body_r13", CubeListBuilder.m_171558_().m_171514_(46, 24).m_171480_().m_171488_(-1.248F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171555_(false), 
/*  83 */         PartPose.m_171423_(1.6358F, -26.4899F, -3.6F, 0.0F, 0.0F, 0.6109F));
/*     */     
/*  85 */     PartDefinition Body_r14 = Body.m_171599_("Body_r14", 
/*  86 */         CubeListBuilder.m_171558_().m_171514_(46, 24).m_171488_(-1.232F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171514_(46, 24)
/*  87 */         .m_171488_(-1.472F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171514_(46, 24).m_171488_(-1.712F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)), 
/*  88 */         PartPose.m_171423_(-1.5126F, -26.2384F, -3.6F, 0.0F, 0.0F, -1.4835F));
/*  89 */     PartDefinition Body_r15 = Body.m_171599_("Body_r15", 
/*  90 */         CubeListBuilder.m_171558_().m_171514_(46, 24).m_171480_().m_171488_(-1.248F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171555_(false).m_171514_(46, 24).m_171480_()
/*  91 */         .m_171488_(-1.008F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171555_(false).m_171514_(46, 24).m_171480_().m_171488_(-0.768F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171555_(false), 
/*  92 */         PartPose.m_171423_(1.6705F, -26.3137F, -3.6F, 0.0F, 0.0F, 1.0036F));
/*  93 */     PartDefinition Body_r16 = Body.m_171599_("Body_r16", 
/*  94 */         CubeListBuilder.m_171558_().m_171514_(46, 24).m_171480_().m_171488_(-0.768F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171555_(false).m_171514_(46, 24).m_171480_()
/*  95 */         .m_171488_(-0.528F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171555_(false).m_171514_(46, 24).m_171480_().m_171488_(-0.288F, -1.16F, -0.76F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.864F)).m_171555_(false), 
/*  96 */         PartPose.m_171423_(1.8326F, -26.2384F, -3.6F, 0.0F, 0.0F, 1.4835F));
/*  97 */     PartDefinition Body_r17 = Body.m_171599_("Body_r17", CubeListBuilder.m_171558_().m_171514_(18, 69).m_171488_(-1.0413F, -4.0477F, -3.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(-0.768F)), 
/*  98 */         PartPose.m_171423_(2.4857F, -24.2671F, 0.0F, 0.0F, 0.0F, 0.0436F));
/*  99 */     PartDefinition Body_r18 = Body.m_171599_("Body_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.8387F, -4.0477F, -4.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.768F)), 
/* 100 */         PartPose.m_171423_(-2.4857F, -24.2671F, 0.0F, 0.0F, 0.0F, -0.0436F));
/* 101 */     PartDefinition Body_r19 = Body.m_171599_("Body_r19", CubeListBuilder.m_171558_().m_171514_(18, 58).m_171488_(-1.232F, -2.08F, -3.76F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.704F)), 
/* 102 */         PartPose.m_171423_(-1.3774F, -22.571F, 0.1685F, 0.2502F, 0.0779F, -0.2956F));
/* 103 */     PartDefinition Body_r20 = Body.m_171599_("Body_r20", CubeListBuilder.m_171558_().m_171514_(0, 69).m_171488_(-11.472F, -7.88F, -4.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(-0.704F)).m_171514_(17, 32)
/* 104 */         .m_171488_(-7.872F, -7.88F, -4.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.704F)).m_171514_(67, 11).m_171488_(-11.312F, -7.88F, -4.44F, 5.0F, 2.0F, 5.0F, new CubeDeformation(-0.784F)), 
/* 105 */         PartPose.m_171423_(8.792F, -16.8249F, 1.7082F, 0.2618F, 0.0F, 0.0F));
/* 106 */     PartDefinition Body_r21 = Body.m_171599_("Body_r21", CubeListBuilder.m_171558_().m_171514_(42, 48).m_171488_(-10.952F, -6.6F, -4.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.344F)), 
/* 107 */         PartPose.m_171423_(9.432F, -17.134F, 1.6254F, 0.2618F, 0.0F, 0.0F));
/* 108 */     PartDefinition Body_r22 = Body.m_171599_("Body_r22", CubeListBuilder.m_171558_().m_171514_(65, 24).m_171488_(-8.88F, -7.2F, 0.36F, 5.0F, 6.0F, 6.0F, new CubeDeformation(-0.92F)), 
/* 109 */         PartPose.m_171423_(0.0F, -2.4F, 0.0F, 0.0F, 0.0F, 0.3927F));
/* 110 */     PartDefinition Body_r23 = Body.m_171599_("Body_r23", 
/* 111 */         CubeListBuilder.m_171558_().m_171514_(24, 58).m_171488_(-9.2F, -7.76F, 0.36F, 6.0F, 5.0F, 6.0F, new CubeDeformation(-1.0F)).m_171514_(0, 58).m_171488_(-9.2F, -6.04F, 0.36F, 6.0F, 5.0F, 6.0F, new CubeDeformation(-1.44F)), 
/* 112 */         PartPose.m_171423_(1.351F, 0.4277F, 0.0F, 0.0F, 0.0F, 0.0436F));
/* 113 */     PartDefinition Body_r24 = Body.m_171599_("Body_r24", CubeListBuilder.m_171558_().m_171514_(0, 46).m_171488_(2.88F, -7.44F, 0.36F, 6.0F, 6.0F, 6.0F, new CubeDeformation(-1.04F)), 
/* 114 */         PartPose.m_171423_(-0.32F, -2.4F, 0.0F, 0.0F, 0.0F, -0.3927F));
/* 115 */     PartDefinition Body_r25 = Body.m_171599_("Body_r25", 
/* 116 */         CubeListBuilder.m_171558_().m_171514_(52, 0).m_171488_(3.2F, -7.76F, 0.36F, 6.0F, 5.0F, 6.0F, new CubeDeformation(-1.36F)).m_171514_(48, 48).m_171488_(3.2F, -6.04F, 0.36F, 6.0F, 5.0F, 6.0F, new CubeDeformation(-1.8F)), 
/* 117 */         PartPose.m_171423_(-1.671F, 0.4277F, 0.0F, 0.0F, 0.0F, -0.0436F));
/* 118 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 123 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modeljogo_ash.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */