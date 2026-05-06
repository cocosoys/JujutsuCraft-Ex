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
/*     */ public class Modelcursedspirit2_3<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_2_3"), "main");
/*     */   public final ModelPart Worm;
/*     */   
/*     */   public Modelcursedspirit2_3(ModelPart root) {
/*  28 */     this.Worm = root.m_171324_("Worm");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition Worm = partdefinition.m_171599_("Worm", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  35 */     PartDefinition Head = Worm.m_171599_("Head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -13.7093F, -8.4062F));
/*  36 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(0, 94).m_171488_(-13.0F, -12.7169F, -8.8739F, 26.0F, 12.0F, 16.0F, new CubeDeformation(0.0F)), 
/*  37 */         PartPose.m_171423_(0.0F, -6.8008F, -18.3455F, -1.9635F, 0.0F, 3.1416F));
/*  38 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(8, 7).m_171480_().m_171488_(-15.0F, -10.0F, -9.0F, 30.0F, 20.0F, 22.0F, new CubeDeformation(-4.1F)).m_171555_(false), 
/*  39 */         PartPose.m_171423_(0.0F, 7.7093F, -3.0171F, -1.9635F, 0.0F, 0.0F));
/*  40 */     PartDefinition Head_r3 = Head.m_171599_("Head_r3", CubeListBuilder.m_171558_().m_171514_(8, 7).m_171480_().m_171488_(-15.0F, -10.0F, -12.0F, 30.0F, 20.0F, 22.0F, new CubeDeformation(-4.1F)).m_171555_(false), 
/*  41 */         PartPose.m_171423_(0.0F, -9.2907F, -3.0171F, -1.1781F, 0.0F, 0.0F));
/*  42 */     PartDefinition Head_r4 = Head.m_171599_("Head_r4", CubeListBuilder.m_171558_().m_171514_(8, 7).m_171480_().m_171488_(-15.0F, -11.0F, -25.0F, 30.0F, 20.0F, 22.0F, new CubeDeformation(-2.15F)).m_171555_(false), 
/*  43 */         PartPose.m_171423_(0.0F, 13.7093F, -4.0171F, -1.5708F, 0.0F, 0.0F));
/*  44 */     PartDefinition Head_r5 = Head.m_171599_("Head_r5", CubeListBuilder.m_171558_().m_171514_(0, 94).m_171488_(-13.0F, -7.0F, -9.5F, 26.0F, 12.0F, 16.0F, new CubeDeformation(-0.1F)), 
/*  45 */         PartPose.m_171423_(0.0F, 8.9654F, -13.3033F, -1.9635F, 0.0F, 0.0F));
/*  46 */     PartDefinition bone2 = Head.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.1F, 4.3506F, -10.8651F));
/*  47 */     PartDefinition Head_r6 = bone2.m_171599_("Head_r6", CubeListBuilder.m_171558_().m_171514_(15, 123).m_171488_(1.3174F, 4.3247F, -13.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  48 */         PartPose.m_171423_(0.1F, -0.0354F, -0.4243F, -1.5708F, 1.0472F, 1.5708F));
/*  49 */     PartDefinition Head_r7 = bone2.m_171599_("Head_r7", CubeListBuilder.m_171558_().m_171514_(4, 123).m_171480_().m_171488_(-12.0F, 4.3247F, -15.8174F, 25.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  50 */         PartPose.m_171423_(0.1F, -0.0354F, -0.4243F, -0.5236F, 0.0F, -3.1416F));
/*  51 */     PartDefinition Head_r8 = bone2.m_171599_("Head_r8", CubeListBuilder.m_171558_().m_171514_(0, 94).m_171480_().m_171488_(-13.0F, -7.1753F, -0.1826F, 26.0F, 12.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(74, 95).m_171480_()
/*  52 */         .m_171488_(-7.5F, 4.8247F, -1.1826F, 15.0F, 1.0F, 12.0F, new CubeDeformation(1.1F)).m_171555_(false), PartPose.m_171423_(0.1F, -0.0354F, -0.4243F, -2.618F, 0.0F, 0.0F));
/*  53 */     PartDefinition Head_r9 = bone2.m_171599_("Head_r9", CubeListBuilder.m_171558_().m_171514_(15, 123).m_171480_().m_171488_(-15.3174F, 4.3247F, -13.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  54 */         PartPose.m_171423_(0.1F, -0.0354F, -0.4243F, -1.5708F, -1.0472F, -1.5708F));
/*  55 */     PartDefinition bone = Head.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.125F, -5.8008F, -11.4661F));
/*  56 */     PartDefinition Head_r10 = bone.m_171599_("Head_r10", CubeListBuilder.m_171558_().m_171514_(15, 123).m_171488_(-14.6924F, 4.9497F, -13.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  57 */         PartPose.m_171423_(-0.125F, 0.0F, 0.1768F, -1.5708F, -1.0472F, 1.5708F));
/*  58 */     PartDefinition Head_r11 = bone.m_171599_("Head_r11", CubeListBuilder.m_171558_().m_171514_(15, 123).m_171480_().m_171488_(0.6924F, 4.9497F, -13.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  59 */         PartPose.m_171423_(-0.125F, 0.0F, 0.1768F, -1.5708F, 1.0472F, -1.5708F));
/*  60 */     PartDefinition Head_r12 = bone.m_171599_("Head_r12", CubeListBuilder.m_171558_().m_171514_(0, 94).m_171480_().m_171488_(-13.0F, -6.5503F, -0.8076F, 26.0F, 12.0F, 16.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  61 */         PartPose.m_171423_(-0.125F, 0.0F, 0.1768F, -2.618F, 0.0F, 3.1416F));
/*  62 */     PartDefinition Head_r13 = bone.m_171599_("Head_r13", CubeListBuilder.m_171558_().m_171514_(4, 123).m_171480_().m_171488_(-12.0F, 4.9497F, -15.1924F, 25.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  63 */         PartPose.m_171423_(-0.125F, 0.0F, 0.1768F, -0.5236F, 0.0F, 0.0F));
/*  64 */     PartDefinition Body2 = Worm.m_171599_("Body2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -4.1294F, -3.0661F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-1.4F)).m_171555_(false), 
/*  65 */         PartPose.m_171419_(0.0F, -14.6206F, -11.9568F));
/*  66 */     PartDefinition Body2_r1 = Body2.m_171599_("Body2_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.375F, -10.0F, -11.25F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.4F)), 
/*  67 */         PartPose.m_171423_(0.375F, -3.3794F, 16.7685F, -2.8798F, 0.0F, 0.0F));
/*  68 */     PartDefinition Body2_r2 = Body2.m_171599_("Body2_r2", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -10.0F, -11.0F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.35F)), 
/*  69 */         PartPose.m_171423_(0.0F, -3.4264F, 7.0561F, 0.2618F, 0.0F, -3.1416F));
/*  70 */     PartDefinition Body3 = Body2.m_171599_("Body3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -4.1294F, -3.0661F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-1.8F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 24.0F));
/*  71 */     PartDefinition Body3_r1 = Body3.m_171599_("Body3_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.375F, -10.0F, -11.25F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.8F)), 
/*  72 */         PartPose.m_171423_(0.375F, -3.3794F, 16.7685F, -2.8798F, 0.0F, 0.0F));
/*  73 */     PartDefinition Body3_r2 = Body3.m_171599_("Body3_r2", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -10.0F, -11.0F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.75F)), 
/*  74 */         PartPose.m_171423_(0.0F, -3.4264F, 7.0561F, 0.2618F, 0.0F, -3.1416F));
/*  75 */     PartDefinition Body4 = Body3.m_171599_("Body4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -4.1294F, -3.0661F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-2.2F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 23.0F));
/*  76 */     PartDefinition Body4_r1 = Body4.m_171599_("Body4_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.375F, -10.0F, -11.25F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.2F)), 
/*  77 */         PartPose.m_171423_(0.375F, -3.3794F, 16.7685F, -2.8798F, 0.0F, 0.0F));
/*  78 */     PartDefinition Body4_r2 = Body4.m_171599_("Body4_r2", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -10.0F, -11.0F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.15F)), 
/*  79 */         PartPose.m_171423_(0.0F, -3.4264F, 7.0561F, 0.2618F, 0.0F, -3.1416F));
/*  80 */     PartDefinition Body5 = Body4.m_171599_("Body5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -4.1294F, -3.0661F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-2.1F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 23.0F));
/*  81 */     PartDefinition Body5_r1 = Body5.m_171599_("Body5_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.375F, -10.0F, -11.25F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.1F)), 
/*  82 */         PartPose.m_171423_(0.375F, -3.3794F, 16.7685F, -2.8798F, 0.0F, 0.0F));
/*  83 */     PartDefinition Body5_r2 = Body5.m_171599_("Body5_r2", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -10.0F, -11.0F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-1.95F)), 
/*  84 */         PartPose.m_171423_(0.0F, -3.4264F, 7.0561F, 0.2618F, 0.0F, -3.1416F));
/*  85 */     PartDefinition Body6 = Body5.m_171599_("Body6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -4.1294F, -6.0661F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-2.5F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 24.0F));
/*  86 */     PartDefinition Body6_r1 = Body6.m_171599_("Body6_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.375F, -10.0F, -11.25F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.5F)), 
/*  87 */         PartPose.m_171423_(0.375F, -3.3794F, 13.7685F, -2.8798F, 0.0F, 0.0F));
/*  88 */     PartDefinition Body6_r2 = Body6.m_171599_("Body6_r2", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -10.0F, -11.0F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-2.35F)), 
/*  89 */         PartPose.m_171423_(0.0F, -3.4264F, 4.0561F, 0.2618F, 0.0F, -3.1416F));
/*  90 */     PartDefinition Body7 = Body6.m_171599_("Body7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-15.0F, -4.1294F, -8.0661F, 30.0F, 22.0F, 30.0F, new CubeDeformation(-4.1F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 19.0F));
/*  91 */     PartDefinition Body7_r1 = Body7.m_171599_("Body7_r1", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.375F, -10.0F, -11.25F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-4.1F)), 
/*  92 */         PartPose.m_171423_(0.375F, -3.3794F, 11.7685F, -2.8798F, 0.0F, 0.0F));
/*  93 */     PartDefinition Body7_r2 = Body7.m_171599_("Body7_r2", CubeListBuilder.m_171558_().m_171514_(0, 52).m_171488_(-16.0F, -10.0F, -11.0F, 32.0F, 20.0F, 22.0F, new CubeDeformation(-3.95F)), 
/*  94 */         PartPose.m_171423_(0.0F, -3.4264F, 2.0561F, 0.2618F, 0.0F, -3.1416F));
/*  95 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 100 */     this.Worm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 104 */     this.Worm.f_104204_ = netHeadYaw / 57.295776F;
/* 105 */     this.Worm.f_104203_ = headPitch / 57.295776F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit2_3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */