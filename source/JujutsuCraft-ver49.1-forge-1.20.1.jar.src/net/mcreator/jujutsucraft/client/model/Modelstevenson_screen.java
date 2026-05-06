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
/*     */ public class Modelstevenson_screen<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelstevenson_screen"), "main");
/*     */   public final ModelPart StevensonScreen;
/*     */   
/*     */   public Modelstevenson_screen(ModelPart root) {
/*  28 */     this.StevensonScreen = root.m_171324_("StevensonScreen");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition StevensonScreen = partdefinition.m_171599_("StevensonScreen", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 25.426F, 1.2647F));
/*  35 */     PartDefinition RightDoor = StevensonScreen.m_171599_("RightDoor", 
/*  36 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.5F, -4.4885F, -0.6486F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/*  37 */         .m_171488_(-1.5F, -4.4885F, -0.6486F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-7.3F, 5.4115F, -0.5486F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.22F)).m_171555_(false).m_171514_(0, 0)
/*  38 */         .m_171480_().m_171488_(-7.4F, -5.0885F, -0.5486F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.12F)).m_171555_(false), 
/*  39 */         PartPose.m_171419_(7.5F, -23.1376F, -8.4162F));
/*  40 */     PartDefinition RightDoor_r1 = RightDoor.m_171599_("RightDoor_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  41 */         PartPose.m_171423_(-7.5F, 0.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  42 */     PartDefinition RightDoor_r2 = RightDoor.m_171599_("RightDoor_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  43 */         PartPose.m_171423_(-7.5F, -0.4623F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  44 */     PartDefinition RightDoor_r3 = RightDoor.m_171599_("RightDoor_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  45 */         PartPose.m_171423_(-7.5F, -1.4623F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  46 */     PartDefinition RightDoor_r4 = RightDoor.m_171599_("RightDoor_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  47 */         PartPose.m_171423_(-7.5F, -2.4623F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  48 */     PartDefinition RightDoor_r5 = RightDoor.m_171599_("RightDoor_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  49 */         PartPose.m_171423_(-7.5F, -3.4623F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  50 */     PartDefinition RightDoor_r6 = RightDoor.m_171599_("RightDoor_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  51 */         PartPose.m_171423_(-7.5F, 2.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  52 */     PartDefinition RightDoor_r7 = RightDoor.m_171599_("RightDoor_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  53 */         PartPose.m_171423_(-7.5F, 1.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  54 */     PartDefinition RightDoor_r8 = RightDoor.m_171599_("RightDoor_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  55 */         PartPose.m_171423_(-7.5F, 3.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  56 */     PartDefinition RightDoor_r9 = RightDoor.m_171599_("RightDoor_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(0.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  57 */         PartPose.m_171423_(-7.5F, 4.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  58 */     PartDefinition LeftDoor = StevensonScreen.m_171599_("LeftDoor", 
/*  59 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(6.5F, -4.4885F, -0.6486F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(0.5F, -4.4885F, -0.6486F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
/*  60 */         .m_171514_(0, 0).m_171488_(1.3F, 5.4115F, -0.5486F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.22F)).m_171514_(0, 0).m_171488_(0.4F, -5.0885F, -0.5486F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.12F)), 
/*  61 */         PartPose.m_171419_(-7.5F, -23.1376F, -8.4162F));
/*  62 */     PartDefinition LeftDoor_r1 = LeftDoor.m_171599_("LeftDoor_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/*  63 */         PartPose.m_171423_(7.5F, 0.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  64 */     PartDefinition LeftDoor_r2 = LeftDoor.m_171599_("LeftDoor_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/*  65 */         PartPose.m_171423_(7.5F, -0.4623F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  66 */     PartDefinition LeftDoor_r3 = LeftDoor.m_171599_("LeftDoor_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/*  67 */         PartPose.m_171423_(7.5F, -1.4623F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  68 */     PartDefinition LeftDoor_r4 = LeftDoor.m_171599_("LeftDoor_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/*  69 */         PartPose.m_171423_(7.5F, -2.4623F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  70 */     PartDefinition LeftDoor_r5 = LeftDoor.m_171599_("LeftDoor_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/*  71 */         PartPose.m_171423_(7.5F, -3.4623F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  72 */     PartDefinition LeftDoor_r6 = LeftDoor.m_171599_("LeftDoor_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/*  73 */         PartPose.m_171423_(7.5F, 2.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  74 */     PartDefinition LeftDoor_r7 = LeftDoor.m_171599_("LeftDoor_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/*  75 */         PartPose.m_171423_(7.5F, 1.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  76 */     PartDefinition LeftDoor_r8 = LeftDoor.m_171599_("LeftDoor_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/*  77 */         PartPose.m_171423_(7.5F, 3.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  78 */     PartDefinition LeftDoor_r9 = LeftDoor.m_171599_("LeftDoor_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.0F, -0.5F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), 
/*  79 */         PartPose.m_171423_(7.5F, 4.5377F, 0.0297F, 0.7854F, 0.0F, 0.0F));
/*  80 */     PartDefinition BodyMain = StevensonScreen.m_171599_("BodyMain", 
/*  81 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-6.5F, -29.426F, -8.9647F, 13.0F, 1.0F, 1.0F, new CubeDeformation(0.2F)).m_171514_(0, 0).m_171488_(-6.5F, -35.026F, -8.9647F, 13.0F, 1.0F, 1.0F, new CubeDeformation(0.2F)).m_171514_(0, 0)
/*  82 */         .m_171480_().m_171488_(-7.7F, -33.426F, 5.4353F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0).m_171488_(6.7F, -33.426F, 5.4353F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.25F)).m_171514_(0, 0).m_171480_()
/*  83 */         .m_171488_(-7.7F, -35.426F, -8.9647F, 1.0F, 19.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false).m_171514_(0, 0).m_171488_(6.7F, -35.426F, -8.9647F, 1.0F, 19.0F, 1.0F, new CubeDeformation(0.25F)).m_171514_(0, 0)
/*  84 */         .m_171488_(-8.0F, -17.426F, -9.2647F, 1.0F, 1.0F, 16.0F, new CubeDeformation(0.05F)).m_171514_(0, 0).m_171488_(7.0F, -17.426F, -9.2647F, 1.0F, 1.0F, 16.0F, new CubeDeformation(0.05F)).m_171514_(0, 0)
/*  85 */         .m_171488_(-8.0F, -17.426F, 5.7353F, 16.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-8.0F, -17.426F, -9.2647F, 16.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/*  86 */         .m_171488_(-8.0F, -17.426F, -9.2647F, 16.0F, 1.0F, 16.0F, new CubeDeformation(-0.1F)), 
/*  87 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  88 */     PartDefinition RightDoor_r10 = BodyMain.m_171599_("RightDoor_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  89 */         PartPose.m_171423_(0.0F, -30.2999F, -8.3865F, 0.7854F, 0.0F, 0.0F));
/*  90 */     PartDefinition RightDoor_r11 = BodyMain.m_171599_("RightDoor_r11", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  91 */         PartPose.m_171423_(0.0F, -33.2999F, -8.3865F, 0.7854F, 0.0F, 0.0F));
/*  92 */     PartDefinition RightDoor_r12 = BodyMain.m_171599_("RightDoor_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  93 */         PartPose.m_171423_(0.0F, -31.2999F, -8.3865F, 0.7854F, 0.0F, 0.0F));
/*  94 */     PartDefinition RightDoor_r13 = BodyMain.m_171599_("RightDoor_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/*  95 */         PartPose.m_171423_(0.0F, -32.2999F, -8.3865F, 0.7854F, 0.0F, 0.0F));
/*  96 */     PartDefinition BodyMain_r1 = BodyMain.m_171599_("BodyMain_r1", 
/*  97 */         CubeListBuilder.m_171558_().m_171514_(-4, 0).m_171488_(-8.0F, -1.0F, -9.0F, 16.0F, 1.0F, 18.0F, new CubeDeformation(0.3F)).m_171514_(-4, 0).m_171488_(-8.0F, -1.0F, -9.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.1F)), 
/*  98 */         PartPose.m_171423_(0.0F, -34.9435F, -1.6086F, -0.1745F, 0.0F, 0.0F));
/*  99 */     PartDefinition Wall1 = StevensonScreen.m_171599_("Wall1", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -32.0999F, 5.857F));
/* 100 */     PartDefinition Wall1_r1 = Wall1.m_171599_("Wall1_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 101 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 102 */     PartDefinition Wall1_r2 = Wall1.m_171599_("Wall1_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 103 */         PartPose.m_171423_(0.0F, 1.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 104 */     PartDefinition Wall1_r3 = Wall1.m_171599_("Wall1_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 105 */         PartPose.m_171423_(0.0F, 2.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 106 */     PartDefinition Wall1_r4 = Wall1.m_171599_("Wall1_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 107 */         PartPose.m_171423_(0.0F, 3.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 108 */     PartDefinition Wall1_r5 = Wall1.m_171599_("Wall1_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 109 */         PartPose.m_171423_(0.0F, 5.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 110 */     PartDefinition Wall1_r6 = Wall1.m_171599_("Wall1_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(0.0F, 4.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 112 */     PartDefinition Wall1_r7 = Wall1.m_171599_("Wall1_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 113 */         PartPose.m_171423_(0.0F, 6.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 114 */     PartDefinition Wall1_r8 = Wall1.m_171599_("Wall1_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 115 */         PartPose.m_171423_(0.0F, 7.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 116 */     PartDefinition Wall1_r9 = Wall1.m_171599_("Wall1_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(0.0F, 8.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 118 */     PartDefinition Wall1_r10 = Wall1.m_171599_("Wall1_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 119 */         PartPose.m_171423_(0.0F, 9.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 120 */     PartDefinition Wall1_r11 = Wall1.m_171599_("Wall1_r11", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(0.0F, 10.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 122 */     PartDefinition Wall1_r12 = Wall1.m_171599_("Wall1_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 123 */         PartPose.m_171423_(0.0F, 11.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 124 */     PartDefinition Wall1_r13 = Wall1.m_171599_("Wall1_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 125 */         PartPose.m_171423_(0.0F, 12.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 126 */     PartDefinition Wall1_r14 = Wall1.m_171599_("Wall1_r14", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 127 */         PartPose.m_171423_(0.0F, 13.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 128 */     PartDefinition Wall1_r15 = Wall1.m_171599_("Wall1_r15", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-7.0F, -0.5F, -1.0F, 14.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 129 */         PartPose.m_171423_(0.0F, 14.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 130 */     PartDefinition Wall2 = StevensonScreen.m_171599_("Wall2", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.0F, -32.0999F, 5.857F));
/* 131 */     PartDefinition Wall5_r1 = Wall2.m_171599_("Wall5_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 132 */         PartPose.m_171423_(0.0F, -3.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 133 */     PartDefinition Wall4_r1 = Wall2.m_171599_("Wall4_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 10.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 134 */         PartPose.m_171423_(0.0F, -2.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 135 */     PartDefinition Wall3_r1 = Wall2.m_171599_("Wall3_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 136 */         PartPose.m_171423_(0.0F, -1.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 137 */     PartDefinition Wall2_r1 = Wall2.m_171599_("Wall2_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 138 */         PartPose.m_171423_(0.0F, 0.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 139 */     PartDefinition Wall2_r2 = Wall2.m_171599_("Wall2_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 140 */         PartPose.m_171423_(0.0F, 1.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 141 */     PartDefinition Wall2_r3 = Wall2.m_171599_("Wall2_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 142 */         PartPose.m_171423_(0.0F, 2.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 143 */     PartDefinition Wall2_r4 = Wall2.m_171599_("Wall2_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 144 */         PartPose.m_171423_(0.0F, 3.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 145 */     PartDefinition Wall2_r5 = Wall2.m_171599_("Wall2_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 146 */         PartPose.m_171423_(0.0F, 5.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 147 */     PartDefinition Wall2_r6 = Wall2.m_171599_("Wall2_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 148 */         PartPose.m_171423_(0.0F, 4.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 149 */     PartDefinition Wall2_r7 = Wall2.m_171599_("Wall2_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 150 */         PartPose.m_171423_(0.0F, 6.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 151 */     PartDefinition Wall2_r8 = Wall2.m_171599_("Wall2_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 152 */         PartPose.m_171423_(0.0F, 7.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 153 */     PartDefinition Wall2_r9 = Wall2.m_171599_("Wall2_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 154 */         PartPose.m_171423_(0.0F, 8.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 155 */     PartDefinition Wall2_r10 = Wall2.m_171599_("Wall2_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 156 */         PartPose.m_171423_(0.0F, 9.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 157 */     PartDefinition Wall2_r11 = Wall2.m_171599_("Wall2_r11", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 158 */         PartPose.m_171423_(0.0F, 10.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 159 */     PartDefinition Wall2_r12 = Wall2.m_171599_("Wall2_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 160 */         PartPose.m_171423_(0.0F, 11.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 161 */     PartDefinition Wall2_r13 = Wall2.m_171599_("Wall2_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 162 */         PartPose.m_171423_(0.0F, 12.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 163 */     PartDefinition Wall2_r14 = Wall2.m_171599_("Wall2_r14", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 164 */         PartPose.m_171423_(0.0F, 13.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 165 */     PartDefinition Wall2_r15 = Wall2.m_171599_("Wall2_r15", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-1.0F, -0.5F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171555_(false), 
/* 166 */         PartPose.m_171423_(0.0F, 14.0F, -7.1217F, 0.0F, 0.0F, 0.7854F));
/* 167 */     PartDefinition Wall3 = StevensonScreen.m_171599_("Wall3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-7.0F, -26.5999F, -1.5981F));
/* 168 */     PartDefinition Wall6_r1 = Wall3.m_171599_("Wall6_r1", 
/* 169 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(5.0104F, -6.5104F, -6.6667F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(4.3033F, -5.8033F, -6.6667F, 2.0F, 1.0F, 10.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0)
/* 170 */         .m_171488_(3.5962F, -5.0962F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(2.8891F, -4.3891F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0)
/* 171 */         .m_171488_(2.182F, -3.682F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(1.4749F, -2.9749F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0)
/* 172 */         .m_171488_(0.7678F, -2.2678F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(-0.6464F, -0.8536F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0)
/* 173 */         .m_171488_(0.0607F, -1.5607F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(-1.3536F, -0.1464F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0)
/* 174 */         .m_171488_(-2.0607F, 0.5607F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(-2.7678F, 1.2678F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0)
/* 175 */         .m_171488_(-3.4749F, 1.9749F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(-4.182F, 2.682F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0)
/* 176 */         .m_171488_(-4.8891F, 3.3891F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(-5.5962F, 4.0962F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0)
/* 177 */         .m_171488_(-6.3033F, 4.8033F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)).m_171514_(0, 0).m_171488_(-7.0104F, 5.5104F, -6.6667F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.3F)), 
/* 178 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));
/* 179 */     PartDefinition Leg = StevensonScreen.m_171599_("Leg", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -1.426F, -1.2647F));
/* 180 */     PartDefinition Leg_r1 = Leg.m_171599_("Leg_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -7.5F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 181 */         PartPose.m_171423_(7.5F, -8.5F, 7.5F, 0.0436F, 0.0F, -0.0436F));
/* 182 */     PartDefinition Leg_r2 = Leg.m_171599_("Leg_r2", 
/* 183 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -9.0F, 1.0F, 1.0F, 17.0F, new CubeDeformation(-0.1F)).m_171514_(0, 0).m_171488_(-15.5F, -0.5F, -9.0F, 1.0F, 1.0F, 17.0F, new CubeDeformation(-0.1F)), 
/* 184 */         PartPose.m_171423_(7.5F, -7.8469F, 0.3584F, -0.5236F, 0.0F, 0.0F));
/* 185 */     PartDefinition Leg_r3 = Leg.m_171599_("Leg_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -0.5F, -9.0F, 1.0F, 1.0F, 17.0F, new CubeDeformation(-0.05F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 186 */         .m_171488_(-15.5F, -0.5F, -9.0F, 1.0F, 1.0F, 17.0F, new CubeDeformation(-0.05F)).m_171555_(false), PartPose.m_171423_(7.5F, -7.8469F, 0.5076F, 0.5236F, 0.0F, 0.0F));
/* 187 */     PartDefinition Leg_r4 = Leg.m_171599_("Leg_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-8.0F, -0.5F, -0.5F, 17.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)).m_171555_(false).m_171514_(0, 0).m_171480_()
/* 188 */         .m_171488_(-8.0F, -0.5F, -15.5F, 17.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)).m_171555_(false), PartPose.m_171423_(-0.5076F, -7.8469F, 7.5F, 0.0F, 0.0F, 0.5236F));
/* 189 */     PartDefinition Leg_r5 = Leg.m_171599_("Leg_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -7.5F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.25F)), 
/* 190 */         PartPose.m_171423_(-7.5F, -8.5F, 7.5F, 0.0436F, 0.0F, 0.0436F));
/* 191 */     PartDefinition Leg_r6 = Leg.m_171599_("Leg_r6", 
/* 192 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-8.0F, -0.5F, -0.5F, 17.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).m_171514_(0, 0).m_171488_(-8.0F, -0.5F, -15.5F, 17.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), 
/* 193 */         PartPose.m_171423_(-0.3584F, -7.8469F, 7.5F, 0.0F, 0.0F, -0.5236F));
/* 194 */     PartDefinition Leg_r7 = Leg.m_171599_("Leg_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171480_().m_171488_(-0.5F, -7.5F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.25F)).m_171555_(false), 
/* 195 */         PartPose.m_171423_(7.5F, -8.5F, -7.5F, -0.0436F, 0.0F, -0.0436F));
/* 196 */     PartDefinition Leg_r8 = Leg.m_171599_("Leg_r8", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -7.5F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.25F)), 
/* 197 */         PartPose.m_171423_(-7.5F, -8.5F, -7.5F, -0.0436F, 0.0F, 0.0436F));
/* 198 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 203 */     this.StevensonScreen.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelstevenson_screen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */