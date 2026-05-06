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
/*     */ public class Modelcursedspirit_armoury<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_armoury"), "main");
/*     */   public final ModelPart Body;
/*     */   public final ModelPart Body_r1;
/*     */   public final ModelPart Body_r2;
/*     */   public final ModelPart Body_r3;
/*     */   public final ModelPart Body_r4;
/*     */   public final ModelPart Body_r5;
/*     */   public final ModelPart Body_r6;
/*     */   public final ModelPart Body_r7;
/*     */   public final ModelPart Body_r8;
/*     */   public final ModelPart Body_r9;
/*     */   public final ModelPart Body_r10;
/*     */   public final ModelPart Body_r11;
/*     */   public final ModelPart Body_r12;
/*     */   public final ModelPart Body_r13;
/*     */   public final ModelPart Body_r14;
/*     */   public final ModelPart Body_r15;
/*     */   public final ModelPart Body_r16;
/*     */   public final ModelPart Body_r17;
/*     */   public final ModelPart Body_r18;
/*     */   public final ModelPart Body_r19;
/*     */   public final ModelPart Body_r20;
/*     */   public final ModelPart Body_r21;
/*     */   public final ModelPart Body_r22;
/*     */   public final ModelPart Body_r23;
/*     */   public final ModelPart Body_r24;
/*     */   public final ModelPart Body_r25;
/*     */   public final ModelPart Body_r26;
/*     */   public final ModelPart Body_r27;
/*     */   public final ModelPart Body_r28;
/*     */   public final ModelPart Body_r29;
/*     */   public final ModelPart Body_r30;
/*     */   public final ModelPart Body_r33_r1;
/*     */   public final ModelPart Body_r32_r1;
/*     */   public final ModelPart Body_r33_r2;
/*     */   public final ModelPart Body_r32_r2;
/*     */   public final ModelPart bone;
/*     */   public final ModelPart Body_r31;
/*     */   public final ModelPart bone2;
/*     */   
/*     */   public Modelcursedspirit_armoury(ModelPart root) {
/*  65 */     this.Body = root.m_171324_("Body");
/*  66 */     this.Body_r1 = this.Body.m_171324_("Body_r1");
/*  67 */     this.Body_r2 = this.Body.m_171324_("Body_r2");
/*  68 */     this.Body_r3 = this.Body.m_171324_("Body_r3");
/*  69 */     this.Body_r4 = this.Body.m_171324_("Body_r4");
/*  70 */     this.Body_r5 = this.Body.m_171324_("Body_r5");
/*  71 */     this.Body_r6 = this.Body.m_171324_("Body_r6");
/*  72 */     this.Body_r7 = this.Body.m_171324_("Body_r7");
/*  73 */     this.Body_r8 = this.Body.m_171324_("Body_r8");
/*  74 */     this.Body_r9 = this.Body.m_171324_("Body_r9");
/*  75 */     this.Body_r10 = this.Body.m_171324_("Body_r10");
/*  76 */     this.Body_r11 = this.Body.m_171324_("Body_r11");
/*  77 */     this.Body_r12 = this.Body.m_171324_("Body_r12");
/*  78 */     this.Body_r13 = this.Body.m_171324_("Body_r13");
/*  79 */     this.Body_r14 = this.Body.m_171324_("Body_r14");
/*  80 */     this.Body_r15 = this.Body.m_171324_("Body_r15");
/*  81 */     this.Body_r16 = this.Body.m_171324_("Body_r16");
/*  82 */     this.Body_r17 = this.Body.m_171324_("Body_r17");
/*  83 */     this.Body_r18 = this.Body.m_171324_("Body_r18");
/*  84 */     this.Body_r19 = this.Body.m_171324_("Body_r19");
/*  85 */     this.Body_r20 = this.Body.m_171324_("Body_r20");
/*  86 */     this.Body_r21 = this.Body.m_171324_("Body_r21");
/*  87 */     this.Body_r22 = this.Body.m_171324_("Body_r22");
/*  88 */     this.Body_r23 = this.Body.m_171324_("Body_r23");
/*  89 */     this.Body_r24 = this.Body.m_171324_("Body_r24");
/*  90 */     this.Body_r25 = this.Body.m_171324_("Body_r25");
/*  91 */     this.Body_r26 = this.Body.m_171324_("Body_r26");
/*  92 */     this.Body_r27 = this.Body.m_171324_("Body_r27");
/*  93 */     this.Body_r28 = this.Body.m_171324_("Body_r28");
/*  94 */     this.Body_r29 = this.Body.m_171324_("Body_r29");
/*  95 */     this.Body_r30 = this.Body.m_171324_("Body_r30");
/*  96 */     this.Body_r33_r1 = this.Body_r30.m_171324_("Body_r33_r1");
/*  97 */     this.Body_r32_r1 = this.Body_r30.m_171324_("Body_r32_r1");
/*  98 */     this.Body_r33_r2 = this.Body_r30.m_171324_("Body_r33_r2");
/*  99 */     this.Body_r32_r2 = this.Body_r30.m_171324_("Body_r32_r2");
/* 100 */     this.bone = this.Body.m_171324_("bone");
/* 101 */     this.Body_r31 = this.bone.m_171324_("Body_r31");
/* 102 */     this.bone2 = root.m_171324_("bone2");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/* 106 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 107 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 108 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_().m_171514_(0, 34).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 109 */     PartDefinition Body_r1 = Body.m_171599_("Body_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.9F, -1.0F, 0.3F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.9F)), 
/* 110 */         PartPose.m_171423_(-2.8856F, 2.0234F, -5.8345F, 1.4099F, 0.6932F, 2.1927F));
/* 111 */     PartDefinition Body_r2 = Body.m_171599_("Body_r2", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.5F, -0.8F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-2.0F)), 
/* 112 */         PartPose.m_171423_(-4.7379F, 8.307F, -2.6814F, 2.0262F, -0.2835F, 1.6435F));
/* 113 */     PartDefinition Body_r3 = Body.m_171599_("Body_r3", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.5F, -1.8F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.9F)), 
/* 114 */         PartPose.m_171423_(-4.7379F, 8.307F, -2.6814F, 2.2182F, -0.2835F, 1.6435F));
/* 115 */     PartDefinition Body_r4 = Body.m_171599_("Body_r4", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-3.4F, -2.6F, 1.4F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.8F)), 
/* 116 */         PartPose.m_171423_(-5.8256F, 8.0448F, 1.1629F, 2.8291F, -0.2835F, 1.6435F));
/* 117 */     PartDefinition Body_r5 = Body.m_171599_("Body_r5", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.9F, -2.1F, 0.2F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.7F)), 
/* 118 */         PartPose.m_171423_(-5.8256F, 8.0448F, 1.1629F, 2.9969F, -0.1171F, 1.5898F));
/* 119 */     PartDefinition Body_r6 = Body.m_171599_("Body_r6", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -1.8F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.6F)), 
/* 120 */         PartPose.m_171423_(-5.8256F, 8.0448F, 1.1629F, -3.0948F, 0.142F, 1.5521F));
/* 121 */     PartDefinition Body_r7 = Body.m_171599_("Body_r7", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -1.8F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.5F)), 
/* 122 */         PartPose.m_171423_(-5.8256F, 8.0448F, 1.1629F, -3.0908F, 0.4209F, 1.5662F));
/* 123 */     PartDefinition Body_r8 = Body.m_171599_("Body_r8", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -1.9F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.4F)), 
/* 124 */         PartPose.m_171423_(-5.2524F, 8.7817F, 2.8147F, -2.5148F, 0.4209F, 1.5662F));
/* 125 */     PartDefinition Body_r9 = Body.m_171599_("Body_r9", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.5F, 0.8F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.3F)), 
/* 126 */         PartPose.m_171423_(-1.006F, 10.2223F, 4.8525F, -2.044F, 0.4795F, 1.6853F));
/* 127 */     PartDefinition Body_r10 = Body.m_171599_("Body_r10", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -1.8F, -0.7F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.2F)), 
/* 128 */         PartPose.m_171423_(-1.006F, 10.2223F, 4.8525F, -1.6775F, 0.4795F, 1.6853F));
/* 129 */     PartDefinition Body_r11 = Body.m_171599_("Body_r11", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -1.8F, -2.9F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.1F)), 
/* 130 */         PartPose.m_171423_(-1.006F, 10.2223F, 4.8525F, -1.4506F, 0.4795F, 1.6853F));
/* 131 */     PartDefinition Body_r12 = Body.m_171599_("Body_r12", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.0F, -3.3F, 2.4F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 132 */         PartPose.m_171423_(5.5199F, 8.4227F, 1.0638F, -1.0492F, 0.4795F, 1.6853F));
/* 133 */     PartDefinition Body_r13 = Body.m_171599_("Body_r13", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.0F, -2.5F, 0.7F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 134 */         PartPose.m_171423_(4.9199F, 8.4227F, 1.0638F, -0.6949F, 0.4529F, 1.7358F));
/* 135 */     PartDefinition Body_r14 = Body.m_171599_("Body_r14", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.5F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 136 */         PartPose.m_171423_(4.9199F, 8.4227F, 1.0638F, -0.2208F, 0.5723F, 1.7061F));
/* 137 */     PartDefinition Body_r15 = Body.m_171599_("Body_r15", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.8F, -2.8F, -0.3F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.9F)), 
/* 138 */         PartPose.m_171423_(4.099F, 7.4666F, -0.7887F, 0.3028F, 0.5723F, 1.7061F));
/* 139 */     PartDefinition Body_r16 = Body.m_171599_("Body_r16", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.7F, -3.2F, 2.4F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.9F)), 
/* 140 */         PartPose.m_171423_(0.4643F, 5.4565F, -3.4884F, 0.7566F, 0.5723F, 1.7061F));
/* 141 */     PartDefinition Body_r17 = Body.m_171599_("Body_r17", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.5F, -0.1F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.9F)), 
/* 142 */         PartPose.m_171423_(0.4643F, 5.4565F, -3.4884F, 1.0184F, 0.5723F, 1.7061F));
/* 143 */     PartDefinition Body_r18 = Body.m_171599_("Body_r18", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, 0.0F, 0.8F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.9F)), 
/* 144 */         PartPose.m_171423_(-1.3079F, 2.8293F, -6.1525F, 1.2835F, 0.6445F, 1.8642F));
/* 145 */     PartDefinition Body_r19 = Body.m_171599_("Body_r19", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-1.7F, -2.5F, 1.2F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.9F)), 
/* 146 */         PartPose.m_171423_(-4.7441F, 0.0355F, -3.9705F, 1.6235F, 0.5754F, 2.4298F));
/* 147 */     PartDefinition Body_r20 = Body.m_171599_("Body_r20", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.5F, -0.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.9F)), 
/* 148 */         PartPose.m_171423_(-4.7441F, 0.0355F, -3.9705F, 1.9278F, 0.3184F, 2.8528F));
/* 149 */     PartDefinition Body_r21 = Body.m_171599_("Body_r21", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.9F, -4.1F, 2.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.8F)), 
/* 150 */         PartPose.m_171423_(-6.0044F, -1.1758F, 0.7575F, 2.4585F, 0.1408F, 2.998F));
/* 151 */     PartDefinition Body_r22 = Body.m_171599_("Body_r22", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.9F, -3.0F, 0.1F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.7F)), 
/* 152 */         PartPose.m_171423_(-6.0044F, -1.1758F, 0.7575F, 2.9577F, -0.0137F, 3.0269F));
/* 153 */     PartDefinition Body_r23 = Body.m_171599_("Body_r23", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.9F, -2.5F, -1.9F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.6F)), 
/* 154 */         PartPose.m_171423_(-6.0044F, -1.1758F, 0.7575F, -2.9078F, -0.1702F, 3.0394F));
/* 155 */     PartDefinition Body_r24 = Body.m_171599_("Body_r24", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-3.1F, -2.5F, 0.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.5F)), 
/* 156 */         PartPose.m_171423_(-3.5645F, -0.3904F, 4.7425F, -2.854F, -0.6347F, 2.9061F));
/* 157 */     PartDefinition Body_r25 = Body.m_171599_("Body_r25", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-3.1F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.4F)), 
/* 158 */         PartPose.m_171423_(-3.5645F, -0.3904F, 4.7425F, -2.7298F, -0.9637F, 2.7353F));
/* 159 */     PartDefinition Body_r26 = Body.m_171599_("Body_r26", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-1.6F, -3.5F, 0.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.3F)), 
/* 160 */         PartPose.m_171423_(2.4401F, 0.406F, 5.3346F, -2.2071F, -1.2829F, 2.1654F));
/* 161 */     PartDefinition Body_r27 = Body.m_171599_("Body_r27", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -3.5F, -2.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 162 */         PartPose.m_171423_(2.4401F, 0.406F, 5.3346F, -0.388F, -0.9228F, 0.2532F));
/* 163 */     PartDefinition Body_r28 = Body.m_171599_("Body_r28", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.5F, 2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.1F)), 
/* 164 */         PartPose.m_171423_(6.5F, -2.5F, -0.5F, -0.2705F, -0.5224F, 0.0197F));
/* 165 */     PartDefinition Body_r29 = Body.m_171599_("Body_r29", 
/* 166 */         CubeListBuilder.m_171558_().m_171514_(18, 4).m_171488_(-2.5F, -4.1F, -1.4F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(18, 4).m_171488_(-2.5F, -4.1F, -0.5F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 167 */         PartPose.m_171423_(6.1548F, -3.8975F, 0.3335F, 0.8814F, -0.3927F, 0.0F));
/* 168 */     PartDefinition Body_r30 = Body.m_171599_("Body_r30", 
/* 169 */         CubeListBuilder.m_171558_().m_171514_(15, 13).m_171488_(-2.5F, -4.1F, -2.5F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-2.5F, -2.5F, -3.5F, 5.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 170 */         .m_171488_(1.0F, 0.1F, -4.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-3.0F, 0.1F, -4.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 171 */         PartPose.m_171423_(6.5F, -2.5F, -0.5F, -0.1309F, -0.3927F, 0.0F));
/* 172 */     PartDefinition Body_r33_r1 = Body_r30.m_171599_("Body_r33_r1", CubeListBuilder.m_171558_().m_171514_(0, 29).m_171488_(-1.0F, 0.1F, -1.1F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), 
/* 173 */         PartPose.m_171423_(0.0F, 0.6F, -3.5F, 0.2182F, 0.0F, 0.0F));
/* 174 */     PartDefinition Body_r32_r1 = Body_r30.m_171599_("Body_r32_r1", CubeListBuilder.m_171558_().m_171514_(0, 29).m_171488_(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), 
/* 175 */         PartPose.m_171423_(0.0F, 0.6F, -3.5F, 0.2618F, 0.0F, -3.1416F));
/* 176 */     PartDefinition Body_r33_r2 = Body_r30.m_171599_("Body_r33_r2", CubeListBuilder.m_171558_().m_171514_(16, 24).m_171480_().m_171488_(-5.5F, -2.4F, -1.7F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.0F)).m_171555_(false), 
/* 177 */         PartPose.m_171423_(2.0F, -1.2F, -3.5F, 0.0F, 0.0F, -0.1745F));
/* 178 */     PartDefinition Body_r32_r2 = Body_r30.m_171599_("Body_r32_r2", CubeListBuilder.m_171558_().m_171514_(16, 24).m_171488_(-2.4F, -1.7F, -1.7F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.0F)), 
/* 179 */         PartPose.m_171423_(2.0F, -1.2F, -3.5F, 0.0F, 0.0F, 0.1745F));
/* 180 */     PartDefinition bone = Body.m_171599_("bone", CubeListBuilder.m_171558_(), PartPose.m_171423_(6.1548F, -3.8975F, 0.3335F, -3.1416F, 0.0F, 3.1416F));
/* 181 */     PartDefinition Body_r31 = bone.m_171599_("Body_r31", 
/* 182 */         CubeListBuilder.m_171558_().m_171514_(18, 4).m_171488_(-2.5F, -4.1F, -0.5F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(18, 0).m_171488_(-2.5F, -4.1F, -2.4F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 183 */         PartPose.m_171423_(-1.0397F, 0.3916F, 2.5101F, 0.8814F, -0.3927F, 0.0F));
/* 184 */     PartDefinition bone2 = partdefinition.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 185 */     return LayerDefinition.m_171565_(meshdefinition, 32, 50);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 190 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 191 */     this.bone2.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit_armoury.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */