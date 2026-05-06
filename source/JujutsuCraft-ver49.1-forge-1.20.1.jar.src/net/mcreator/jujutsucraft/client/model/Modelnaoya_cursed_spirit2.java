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
/*     */ public class Modelnaoya_cursed_spirit2<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelnaoya_cursed_spirit_2"), "main");
/*     */   public final ModelPart LeftLeg;
/*     */   public final ModelPart RightLeg;
/*     */   public final ModelPart LeftArm;
/*     */   public final ModelPart RightArm;
/*     */   public final ModelPart Body;
/*     */   public final ModelPart Head;
/*     */   
/*     */   public Modelnaoya_cursed_spirit2(ModelPart root) {
/*  33 */     this.LeftLeg = root.m_171324_("LeftLeg");
/*  34 */     this.RightLeg = root.m_171324_("RightLeg");
/*  35 */     this.LeftArm = root.m_171324_("LeftArm");
/*  36 */     this.RightArm = root.m_171324_("RightArm");
/*  37 */     this.Body = root.m_171324_("Body");
/*  38 */     this.Head = root.m_171324_("Head");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  42 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  43 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  44 */     PartDefinition LeftLeg = partdefinition.m_171599_("LeftLeg", CubeListBuilder.m_171558_(), PartPose.m_171419_(2.4638F, 8.944F, 1.5F));
/*  45 */     PartDefinition LeftLeg_r1 = LeftLeg.m_171599_("LeftLeg_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.6069F, -3.1194F, -4.3583F, 2.0F, 12.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  46 */         PartPose.m_171423_(4.3656F, 13.1468F, -0.1835F, 0.0F, 1.1781F, 0.0873F));
/*  47 */     PartDefinition LeftLeg_r2 = LeftLeg.m_171599_("LeftLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-2.1083F, -3.1194F, -3.2431F, 2.0F, 18.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  48 */         PartPose.m_171423_(4.3656F, 13.1468F, -0.1835F, 0.0F, -0.3927F, 0.0873F));
/*  49 */     PartDefinition LeftLeg_r3 = LeftLeg.m_171599_("LeftLeg_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(1.81F, -8.6139F, -2.4431F, 2.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  50 */         .m_171488_(-1.34F, -2.6139F, -2.4431F, 2.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(4.3656F, 13.1468F, -0.1835F, 0.1572F, -0.3614F, -0.3342F));
/*  51 */     PartDefinition LeftLeg_r4 = LeftLeg.m_171599_("LeftLeg_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.5733F, -12.3391F, -3.237F, 2.0F, 18.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  52 */         PartPose.m_171423_(4.3656F, 13.1468F, -0.1835F, 0.0F, -0.7854F, -0.0436F));
/*  53 */     PartDefinition LeftLeg_r5 = LeftLeg.m_171599_("LeftLeg_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.613F, -12.3391F, -3.8233F, 2.0F, 12.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  54 */         PartPose.m_171423_(4.3656F, 13.1468F, -0.1835F, 0.0F, 0.7854F, -0.0436F));
/*  55 */     PartDefinition RightLeg = partdefinition.m_171599_("RightLeg", CubeListBuilder.m_171558_(), PartPose.m_171419_(-2.4638F, 8.944F, 1.5F));
/*  56 */     PartDefinition RightLeg_r1 = RightLeg.m_171599_("RightLeg_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.3931F, -3.1194F, -4.3583F, 2.0F, 12.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  57 */         PartPose.m_171423_(-4.3656F, 13.1468F, -0.1835F, 0.0F, -1.1781F, -0.0873F));
/*  58 */     PartDefinition RightLeg_r2 = RightLeg.m_171599_("RightLeg_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.1083F, -3.1194F, -3.2431F, 2.0F, 18.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  59 */         PartPose.m_171423_(-4.3656F, 13.1468F, -0.1835F, 0.0F, 0.3927F, -0.0873F));
/*  60 */     PartDefinition RightLeg_r3 = RightLeg.m_171599_("RightLeg_r3", 
/*  61 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.81F, -8.6139F, -2.4431F, 2.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-0.66F, -2.6139F, -2.4431F, 2.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  62 */         PartPose.m_171423_(-4.3656F, 13.1468F, -0.1835F, 0.1572F, 0.3614F, 0.3342F));
/*  63 */     PartDefinition RightLeg_r4 = RightLeg.m_171599_("RightLeg_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.4267F, -12.3391F, -3.237F, 2.0F, 18.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  64 */         PartPose.m_171423_(-4.3656F, 13.1468F, -0.1835F, 0.0F, 0.7854F, 0.0436F));
/*  65 */     PartDefinition RightLeg_r5 = RightLeg.m_171599_("RightLeg_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.387F, -12.3391F, -3.8233F, 2.0F, 12.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  66 */         PartPose.m_171423_(-4.3656F, 13.1468F, -0.1835F, 0.0F, -0.7854F, 0.0436F));
/*  67 */     PartDefinition LeftArm = partdefinition.m_171599_("LeftArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(8.4638F, -14.056F, 1.5F));
/*  68 */     PartDefinition LeftArm_r1 = LeftArm.m_171599_("LeftArm_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.8F, -7.45F, -3.05F, 2.0F, 12.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  69 */         PartPose.m_171423_(6.0F, 17.6086F, -0.8625F, 0.0F, 1.1781F, -0.1745F));
/*  70 */     PartDefinition LeftArm_r2 = LeftArm.m_171599_("LeftArm_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.8F, -7.45F, -3.05F, 2.0F, 18.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  71 */         PartPose.m_171423_(6.0F, 17.6086F, -0.8625F, 0.0F, -0.3927F, -0.1745F));
/*  72 */     PartDefinition LeftArm_r3 = LeftArm.m_171599_("LeftArm_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(5.25F, -13.5F, -2.25F, 2.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  73 */         .m_171488_(2.1F, -7.5F, -2.25F, 2.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(6.2605F, 19.0858F, -0.8625F, 0.1572F, -0.3614F, -0.596F));
/*  74 */     PartDefinition LeftArm_r4 = LeftArm.m_171599_("LeftArm_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.8F, -5.2F, -3.05F, 2.0F, 18.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  75 */         PartPose.m_171423_(3.8234F, 6.4628F, -0.8625F, 0.0F, -0.7854F, -0.3054F));
/*  76 */     PartDefinition LeftArm_r5 = LeftArm.m_171599_("LeftArm_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.8F, -5.2F, -3.05F, 2.0F, 12.0F, 6.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  77 */         PartPose.m_171423_(3.8234F, 6.4628F, -0.8625F, 0.0F, 0.7854F, -0.3054F));
/*  78 */     PartDefinition RightArm = partdefinition.m_171599_("RightArm", CubeListBuilder.m_171558_(), PartPose.m_171419_(-8.4638F, -14.056F, 1.5F));
/*  79 */     PartDefinition RightArm_r1 = RightArm.m_171599_("RightArm_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.2F, -7.45F, -3.05F, 2.0F, 12.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  80 */         PartPose.m_171423_(-6.0F, 17.6086F, -0.8625F, 0.0F, -1.1781F, 0.1745F));
/*  81 */     PartDefinition RightArm_r2 = RightArm.m_171599_("RightArm_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.2F, -7.45F, -3.05F, 2.0F, 18.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  82 */         PartPose.m_171423_(-6.0F, 17.6086F, -0.8625F, 0.0F, 0.3927F, 0.1745F));
/*  83 */     PartDefinition RightArm_r3 = RightArm.m_171599_("RightArm_r3", 
/*  84 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.25F, -13.5F, -2.25F, 2.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.1F, -7.5F, -2.25F, 2.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)), 
/*  85 */         PartPose.m_171423_(-6.2605F, 19.0858F, -0.8625F, 0.1572F, 0.3614F, 0.596F));
/*  86 */     PartDefinition RightArm_r4 = RightArm.m_171599_("RightArm_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.2F, -5.2F, -3.05F, 2.0F, 18.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  87 */         PartPose.m_171423_(-3.8234F, 6.4628F, -0.8625F, 0.0F, 0.7854F, 0.3054F));
/*  88 */     PartDefinition RightArm_r5 = RightArm.m_171599_("RightArm_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.2F, -5.2F, -3.05F, 2.0F, 12.0F, 6.0F, new CubeDeformation(0.1F)), 
/*  89 */         PartPose.m_171423_(-3.8234F, 6.4628F, -0.8625F, 0.0F, -0.7854F, 0.3054F));
/*  90 */     PartDefinition Body = partdefinition.m_171599_("Body", 
/*  91 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-2.97F, -57.0359F, -3.8925F, 6.0F, 3.0F, 9.0F, new CubeDeformation(0.06F)).m_171514_(0, 48).m_171480_().m_171488_(-5.5F, -38.5512F, 2.8925F, 11.0F, 15.0F, 3.0F, new CubeDeformation(-0.01F))
/*  92 */         .m_171555_(false).m_171514_(0, 51).m_171480_().m_171488_(-4.0F, -52.0462F, 9.0375F, 8.0F, 18.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/*  93 */         .m_171488_(-3.005F, -55.0512F, 2.8925F, 6.0F, 6.0F, 3.0F, new CubeDeformation(-0.01F)).m_171555_(false).m_171514_(0, 49).m_171480_().m_171488_(-6.0F, -49.5512F, 2.8925F, 12.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false)
/*  94 */         .m_171514_(1, 49).m_171480_().m_171488_(-4.255F, -23.5512F, 2.8925F, 8.0F, 15.0F, 3.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/*  95 */         PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  96 */     PartDefinition Body_r1 = Body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-3.775F, -11.225F, -3.025F, 3.0F, 12.0F, 9.0F, new CubeDeformation(0.05F)).m_171555_(false), 
/*  97 */         PartPose.m_171423_(8.4364F, -45.8159F, -0.8625F, 0.0F, 0.0F, -0.4363F));
/*     */     
/*  99 */     PartDefinition Body_r2 = Body.m_171599_("Body_r2", 
/* 100 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-1.505F, -3.745F, -3.005F, 5.0F, 9.0F, 9.0F, new CubeDeformation(0.01F)).m_171514_(0, 48)
/* 101 */         .m_171488_(-1.445F, -25.805F, -2.945F, 5.0F, 13.0F, 9.0F, new CubeDeformation(-0.11F)).m_171514_(0, 48).m_171488_(0.005F, -15.755F, -2.995F, 4.0F, 15.0F, 9.0F, new CubeDeformation(-0.01F)), 
/* 102 */         PartPose.m_171423_(0.0F, -7.7962F, -0.8625F, 0.0F, 0.0F, 0.1745F));
/* 103 */     PartDefinition Body_r3 = Body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-1.495F, -8.755F, -3.745F, 3.0F, 17.0F, 8.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/* 104 */         PartPose.m_171423_(5.3615F, -34.8615F, 6.3241F, -0.0869F, -0.7816F, 0.1231F));
/* 105 */     PartDefinition Body_r4 = Body.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-0.745F, -7.505F, -5.745F, 3.0F, 18.0F, 8.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/* 106 */         PartPose.m_171423_(2.55F, -44.5462F, 9.0375F, 0.0F, -0.3927F, 0.0F));
/* 107 */     PartDefinition Body_r5 = Body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-3.0F, -8.5F, -1.5F, 6.0F, 17.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 108 */         PartPose.m_171423_(4.0322F, -26.9792F, 5.9602F, -0.3491F, 0.9599F, -0.2618F));
/* 109 */     PartDefinition Body_r6 = Body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(0.925F, 4.175F, -3.05F, 5.0F, 12.0F, 9.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/* 110 */         .m_171488_(-3.55F, 11.15F, -3.025F, 5.0F, 5.0F, 9.0F, new CubeDeformation(0.05F)).m_171555_(false), PartPose.m_171423_(-0.45F, -26.3914F, -0.8625F, 0.0F, 0.0F, -0.48F));
/* 111 */     PartDefinition Body_r7 = Body.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(5.2F, -9.15F, -2.975F, 5.0F, 9.0F, 9.0F, new CubeDeformation(-0.05F)).m_171555_(false), 
/* 112 */         PartPose.m_171423_(0.3F, -26.3914F, -0.8625F, 0.0F, 0.0F, -0.48F));
/* 113 */     PartDefinition Body_r8 = Body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(0.65F, -11.65F, -3.1F, 3.0F, 17.0F, 9.0F, new CubeDeformation(0.2F)).m_171555_(false), 
/* 114 */         PartPose.m_171423_(3.75F, -28.6414F, -0.8625F, 0.0F, 0.0F, 0.48F));
/* 115 */     PartDefinition Body_r9 = Body.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-5.55F, -13.5F, -3.0F, 6.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 116 */         PartPose.m_171423_(4.5F, -28.6414F, -0.8625F, 0.0F, 0.0F, 0.48F));
/* 117 */     PartDefinition Body_r10 = Body.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(0, 49).m_171480_().m_171488_(-0.35F, -5.7F, -3.05F, 3.0F, 11.0F, 9.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(8.4364F, -39.8159F, -0.8625F, 0.0F, 0.0F, -0.6981F));
/* 119 */     PartDefinition Body_r11 = Body.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(0.775F, -11.225F, -3.025F, 3.0F, 12.0F, 9.0F, new CubeDeformation(0.05F)), 
/* 120 */         PartPose.m_171423_(-8.4364F, -45.8159F, -0.8625F, 0.0F, 0.0F, 0.4363F));
/* 121 */     PartDefinition Body_r12 = Body.m_171599_("Body_r12", 
/* 122 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-3.495F, -3.745F, -3.005F, 5.0F, 9.0F, 9.0F, new CubeDeformation(0.02F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/* 123 */         .m_171488_(-3.555F, -25.805F, -2.945F, 5.0F, 13.0F, 9.0F, new CubeDeformation(-0.11F)).m_171555_(false).m_171514_(0, 48).m_171480_().m_171488_(-4.005F, -15.755F, -2.995F, 4.0F, 15.0F, 9.0F, new CubeDeformation(-0.01F)).m_171555_(false), 
/* 124 */         PartPose.m_171423_(0.0F, -7.7962F, -0.8625F, 0.0F, 0.0F, -0.1745F));
/* 125 */     PartDefinition Body_r13 = Body.m_171599_("Body_r13", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-1.505F, -8.755F, -3.745F, 3.0F, 17.0F, 8.0F, new CubeDeformation(-0.01F)), 
/* 126 */         PartPose.m_171423_(-5.3615F, -34.8615F, 6.3241F, -0.0869F, 0.7816F, -0.1231F));
/* 127 */     PartDefinition Body_r14 = Body.m_171599_("Body_r14", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-2.255F, -7.505F, -5.745F, 3.0F, 18.0F, 8.0F, new CubeDeformation(-0.01F)), 
/* 128 */         PartPose.m_171423_(-2.55F, -44.5462F, 9.0375F, 0.0F, 0.3927F, 0.0F));
/* 129 */     PartDefinition Body_r15 = Body.m_171599_("Body_r15", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-3.0F, -8.5F, -1.5F, 6.0F, 17.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 130 */         PartPose.m_171423_(-4.0322F, -26.9792F, 5.9602F, -0.3491F, -0.9599F, 0.2618F));
/* 131 */     PartDefinition Body_r16 = Body.m_171599_("Body_r16", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(-3.5F, -31.25F, 9.75F, 8.0F, 23.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 132 */         PartPose.m_171423_(-0.5F, -7.7962F, -8.3625F, -0.2618F, 0.0F, 0.0F));
/* 133 */     PartDefinition Body_r17 = Body.m_171599_("Body_r17", 
/* 134 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-5.925F, 4.175F, -3.05F, 5.0F, 12.0F, 9.0F, new CubeDeformation(0.1F)).m_171514_(0, 48).m_171488_(-1.45F, 11.15F, -3.025F, 5.0F, 5.0F, 9.0F, new CubeDeformation(0.05F)), 
/* 135 */         PartPose.m_171423_(0.45F, -26.3914F, -0.8625F, 0.0F, 0.0F, 0.48F));
/* 136 */     PartDefinition Body_r18 = Body.m_171599_("Body_r18", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-10.2F, -9.15F, -2.975F, 5.0F, 9.0F, 9.0F, new CubeDeformation(-0.05F)), 
/* 137 */         PartPose.m_171423_(-0.3F, -26.3914F, -0.8625F, 0.0F, 0.0F, 0.48F));
/* 138 */     PartDefinition Body_r19 = Body.m_171599_("Body_r19", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-3.65F, -11.65F, -3.1F, 3.0F, 17.0F, 9.0F, new CubeDeformation(0.2F)), 
/* 139 */         PartPose.m_171423_(-3.75F, -28.6414F, -0.8625F, 0.0F, 0.0F, -0.48F));
/* 140 */     PartDefinition Body_r20 = Body.m_171599_("Body_r20", CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-0.45F, -13.5F, -3.0F, 6.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 141 */         PartPose.m_171423_(-4.5F, -28.6414F, -0.8625F, 0.0F, 0.0F, -0.48F));
/* 142 */     PartDefinition Body_r21 = Body.m_171599_("Body_r21", CubeListBuilder.m_171558_().m_171514_(0, 49).m_171488_(-2.65F, -5.7F, -3.05F, 3.0F, 11.0F, 9.0F, new CubeDeformation(0.1F)), 
/* 143 */         PartPose.m_171423_(-8.4364F, -39.8159F, -0.8625F, 0.0F, 0.0F, 0.6981F));
/* 144 */     PartDefinition Body_r22 = Body.m_171599_("Body_r22", CubeListBuilder.m_171558_().m_171514_(4, 52).m_171488_(-3.0F, -1.35F, -1.1F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 145 */         PartPose.m_171423_(0.0F, -55.4709F, 5.107F, 0.5236F, 0.0F, 0.0F));
/* 146 */     PartDefinition Body2 = Body.m_171599_("Body2", 
/* 147 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.0F, -37.3914F, -3.1125F, 6.0F, 26.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(2, 1).m_171488_(-6.0F, -47.8914F, -3.1125F, 6.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(2, 1)
/* 148 */         .m_171480_().m_171488_(0.0F, -47.8914F, -3.1125F, 6.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(2, 1).m_171480_().m_171488_(-3.35F, -54.0414F, -3.7625F, 7.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 149 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 150 */     PartDefinition Head = partdefinition.m_171599_("Head", 
/* 151 */         CubeListBuilder.m_171558_().m_171514_(77, 0).m_171488_(-3.5F, 8.8745F, -7.6749F, 7.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(80, 9).m_171488_(-3.0F, 3.3745F, -7.1749F, 6.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171480_()
/* 152 */         .m_171488_(-4.5F, 8.9995F, -6.4999F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-4.0F, 2.9995F, -6.4999F, 8.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0)
/* 153 */         .m_171480_().m_171488_(-2.5F, -5.0E-4F, -5.7499F, 5.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-4.0F, 17.9995F, -6.4999F, 8.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 154 */         .m_171514_(0, 0).m_171480_().m_171488_(-2.5F, 20.9995F, -5.7499F, 5.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 155 */         PartPose.m_171419_(0.0F, -29.3908F, -0.3626F));
/* 156 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(78, 17).m_171488_(-3.7F, -6.375F, -3.5F, 6.0F, 6.0F, 2.0F, new CubeDeformation(-0.5F)), 
/* 157 */         PartPose.m_171423_(0.5F, 20.6245F, -4.1749F, -0.0436F, 0.0F, 0.0F));
/* 158 */     return LayerDefinition.m_171565_(meshdefinition, 96, 96);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 163 */     this.LeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 164 */     this.RightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 165 */     this.LeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 166 */     this.RightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 167 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 168 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 172 */     this.LeftLeg.f_104204_ = netHeadYaw / 57.295776F;
/* 173 */     this.LeftLeg.f_104203_ = headPitch / 57.295776F;
/* 174 */     this.RightArm.f_104204_ = netHeadYaw / 57.295776F;
/* 175 */     this.RightArm.f_104203_ = headPitch / 57.295776F;
/* 176 */     this.RightLeg.f_104204_ = netHeadYaw / 57.295776F;
/* 177 */     this.RightLeg.f_104203_ = headPitch / 57.295776F;
/* 178 */     this.LeftArm.f_104204_ = netHeadYaw / 57.295776F;
/* 179 */     this.LeftArm.f_104203_ = headPitch / 57.295776F;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelnaoya_cursed_spirit2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */