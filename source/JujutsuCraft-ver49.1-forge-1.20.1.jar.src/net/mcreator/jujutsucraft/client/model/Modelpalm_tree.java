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
/*     */ public class Modelpalm_tree<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelpalm_tree"), "main");
/*     */   public final ModelPart tree;
/*     */   
/*     */   public Modelpalm_tree(ModelPart root) {
/*  28 */     this.tree = root.m_171324_("tree");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition tree = partdefinition.m_171599_("tree", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  35 */     PartDefinition tree_r1 = tree.m_171599_("tree_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(0.1F, 0.1F, 0.1F, 8.0F, 40.0F, 8.0F, new CubeDeformation(0.2F)), 
/*  36 */         PartPose.m_171423_(-5.4284F, -65.1788F, 2.844F, 1.5708F, 1.0472F, 1.5708F));
/*  37 */     PartDefinition tree_r2 = tree.m_171599_("tree_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -20.0F, -4.0F, 8.0F, 40.0F, 8.0F, new CubeDeformation(0.2F)), 
/*  38 */         PartPose.m_171423_(-1.3284F, -9.9097F, 26.0427F, 1.5708F, 1.2217F, 1.5708F));
/*  39 */     PartDefinition tree_r3 = tree.m_171599_("tree_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-7.9754F, -41.5239F, 0.1F, 8.0F, 40.0F, 8.0F, new CubeDeformation(0.1F)), 
/*  40 */         PartPose.m_171423_(-5.4284F, -59.7834F, -3.6534F, 1.5708F, 1.2217F, 1.5708F));
/*  41 */     PartDefinition tree_r4 = tree.m_171599_("tree_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -86.0F, -4.0F, 8.0F, 40.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  42 */         PartPose.m_171423_(-1.3284F, -54.1881F, -5.9514F, 1.5708F, 1.3963F, 1.5708F));
/*  43 */     PartDefinition tree_r5 = tree.m_171599_("tree_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -121.0F, -4.0F, 8.0F, 40.0F, 8.0F, new CubeDeformation(0.1F)), 
/*  44 */         PartPose.m_171423_(-1.3284F, -57.187F, -20.8244F, 0.0F, 1.5708F, 0.0F));
/*  45 */     PartDefinition leaf = tree.m_171599_("leaf", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -33.0F, -14.0F, 0.0F, 1.5708F, 0.0F));
/*  46 */     PartDefinition leaf1 = leaf.m_171599_("leaf1", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.0F, -145.0F, -1.0F));
/*  47 */     PartDefinition tree_r6 = leaf1.m_171599_("tree_r6", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  48 */         PartPose.m_171423_(32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/*  49 */     PartDefinition tree_r7 = leaf1.m_171599_("tree_r7", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/*  50 */         PartPose.m_171423_(32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/*  51 */     PartDefinition tree_r8 = leaf1.m_171599_("tree_r8", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)), 
/*  52 */         PartPose.m_171423_(32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.5708F));
/*  53 */     PartDefinition tree_r9 = leaf1.m_171599_("tree_r9", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)), 
/*  54 */         PartPose.m_171423_(23.2095F, -3.3574F, -6.6112F, 0.0F, -0.3927F, 1.5708F));
/*  55 */     PartDefinition tree_r10 = leaf1.m_171599_("tree_r10", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171488_(19.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  56 */         PartPose.m_171423_(1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/*  57 */     PartDefinition tree_r11 = leaf1.m_171599_("tree_r11", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  58 */         PartPose.m_171423_(51.1709F, -2.566F, -6.3284F, 0.0F, 0.3927F, -1.3963F));
/*  59 */     PartDefinition tree_r12 = leaf1.m_171599_("tree_r12", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171488_(12.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  60 */         PartPose.m_171423_(1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/*  61 */     PartDefinition tree_r13 = leaf1.m_171599_("tree_r13", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/*  62 */         PartPose.m_171423_(23.2095F, -3.3574F, -6.6112F, 0.0F, -0.3927F, 1.3963F));
/*  63 */     PartDefinition tree_r14 = leaf1.m_171599_("tree_r14", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171488_(18.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)), 
/*  64 */         PartPose.m_171423_(-2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/*  65 */     PartDefinition leaf2 = leaf.m_171599_("leaf2", CubeListBuilder.m_171558_(), PartPose.m_171419_(8.0F, -145.0F, -1.0F));
/*  66 */     PartDefinition tree_r15 = leaf2.m_171599_("tree_r15", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/*  67 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/*  68 */     PartDefinition tree_r16 = leaf2.m_171599_("tree_r16", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  69 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/*  70 */     PartDefinition tree_r17 = leaf2.m_171599_("tree_r17", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  71 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/*  72 */     PartDefinition tree_r18 = leaf2.m_171599_("tree_r18", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  73 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/*  74 */     PartDefinition tree_r19 = leaf2.m_171599_("tree_r19", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  75 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/*  76 */     PartDefinition tree_r20 = leaf2.m_171599_("tree_r20", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/*  77 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/*  78 */     PartDefinition tree_r21 = leaf2.m_171599_("tree_r21", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  79 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/*  80 */     PartDefinition tree_r22 = leaf2.m_171599_("tree_r22", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  81 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/*  82 */     PartDefinition tree_r23 = leaf2.m_171599_("tree_r23", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  83 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/*  84 */     PartDefinition leaf3 = leaf.m_171599_("leaf3", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, 1.1082F, -0.9521F, -1.1849F));
/*  85 */     PartDefinition tree_r24 = leaf3.m_171599_("tree_r24", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/*  86 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/*  87 */     PartDefinition tree_r25 = leaf3.m_171599_("tree_r25", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/*  89 */     PartDefinition tree_r26 = leaf3.m_171599_("tree_r26", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  90 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/*  91 */     PartDefinition tree_r27 = leaf3.m_171599_("tree_r27", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/*  92 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/*  93 */     PartDefinition tree_r28 = leaf3.m_171599_("tree_r28", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  94 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/*  95 */     PartDefinition tree_r29 = leaf3.m_171599_("tree_r29", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/*  96 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/*  97 */     PartDefinition tree_r30 = leaf3.m_171599_("tree_r30", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  98 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/*  99 */     PartDefinition tree_r31 = leaf3.m_171599_("tree_r31", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 100 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 101 */     PartDefinition tree_r32 = leaf3.m_171599_("tree_r32", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 102 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 103 */     PartDefinition leaf4 = leaf.m_171599_("leaf4", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, -0.5785F, 1.1141F, -0.4291F));
/* 104 */     PartDefinition tree_r33 = leaf4.m_171599_("tree_r33", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 105 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 106 */     PartDefinition tree_r34 = leaf4.m_171599_("tree_r34", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 107 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 108 */     PartDefinition tree_r35 = leaf4.m_171599_("tree_r35", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 109 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 110 */     PartDefinition tree_r36 = leaf4.m_171599_("tree_r36", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 111 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 112 */     PartDefinition tree_r37 = leaf4.m_171599_("tree_r37", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 113 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 114 */     PartDefinition tree_r38 = leaf4.m_171599_("tree_r38", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 115 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 116 */     PartDefinition tree_r39 = leaf4.m_171599_("tree_r39", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 118 */     PartDefinition tree_r40 = leaf4.m_171599_("tree_r40", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 119 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 120 */     PartDefinition tree_r41 = leaf4.m_171599_("tree_r41", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 122 */     PartDefinition leaf5 = leaf.m_171599_("leaf5", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, -2.2545F, 0.594F, -2.0508F));
/* 123 */     PartDefinition tree_r42 = leaf5.m_171599_("tree_r42", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 124 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 125 */     PartDefinition tree_r43 = leaf5.m_171599_("tree_r43", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 126 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 127 */     PartDefinition tree_r44 = leaf5.m_171599_("tree_r44", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 128 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 129 */     PartDefinition tree_r45 = leaf5.m_171599_("tree_r45", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 130 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 131 */     PartDefinition tree_r46 = leaf5.m_171599_("tree_r46", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 132 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 133 */     PartDefinition tree_r47 = leaf5.m_171599_("tree_r47", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 134 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 135 */     PartDefinition tree_r48 = leaf5.m_171599_("tree_r48", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 136 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 137 */     PartDefinition tree_r49 = leaf5.m_171599_("tree_r49", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 138 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 139 */     PartDefinition tree_r50 = leaf5.m_171599_("tree_r50", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 140 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 141 */     PartDefinition leaf6 = leaf.m_171599_("leaf6", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, 0.2685F, -0.1838F, -0.7136F));
/* 142 */     PartDefinition tree_r51 = leaf6.m_171599_("tree_r51", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 143 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 144 */     PartDefinition tree_r52 = leaf6.m_171599_("tree_r52", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 145 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 146 */     PartDefinition tree_r53 = leaf6.m_171599_("tree_r53", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 147 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 148 */     PartDefinition tree_r54 = leaf6.m_171599_("tree_r54", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 149 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 150 */     PartDefinition tree_r55 = leaf6.m_171599_("tree_r55", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 151 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 152 */     PartDefinition tree_r56 = leaf6.m_171599_("tree_r56", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 153 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 154 */     PartDefinition tree_r57 = leaf6.m_171599_("tree_r57", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 155 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 156 */     PartDefinition tree_r58 = leaf6.m_171599_("tree_r58", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 157 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 158 */     PartDefinition tree_r59 = leaf6.m_171599_("tree_r59", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 159 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 160 */     PartDefinition leaf12 = leaf.m_171599_("leaf12", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, -0.4381F, 0.4189F, -0.7605F));
/* 161 */     PartDefinition tree_r60 = leaf12.m_171599_("tree_r60", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 162 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 163 */     PartDefinition tree_r61 = leaf12.m_171599_("tree_r61", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 164 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 165 */     PartDefinition tree_r62 = leaf12.m_171599_("tree_r62", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 166 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 167 */     PartDefinition tree_r63 = leaf12.m_171599_("tree_r63", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 168 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 169 */     PartDefinition tree_r64 = leaf12.m_171599_("tree_r64", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 170 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 171 */     PartDefinition tree_r65 = leaf12.m_171599_("tree_r65", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 172 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 173 */     PartDefinition tree_r66 = leaf12.m_171599_("tree_r66", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 174 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 175 */     PartDefinition tree_r67 = leaf12.m_171599_("tree_r67", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 176 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 177 */     PartDefinition tree_r68 = leaf12.m_171599_("tree_r68", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 178 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 179 */     PartDefinition leaf13 = leaf.m_171599_("leaf13", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, -3.0036F, 0.0666F, -2.3135F));
/* 180 */     PartDefinition tree_r69 = leaf13.m_171599_("tree_r69", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 181 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 182 */     PartDefinition tree_r70 = leaf13.m_171599_("tree_r70", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 183 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 184 */     PartDefinition tree_r71 = leaf13.m_171599_("tree_r71", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 185 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 186 */     PartDefinition tree_r72 = leaf13.m_171599_("tree_r72", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 187 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 188 */     PartDefinition tree_r73 = leaf13.m_171599_("tree_r73", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 189 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 190 */     PartDefinition tree_r74 = leaf13.m_171599_("tree_r74", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 191 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 192 */     PartDefinition tree_r75 = leaf13.m_171599_("tree_r75", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 193 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 194 */     PartDefinition tree_r76 = leaf13.m_171599_("tree_r76", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 195 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 196 */     PartDefinition tree_r77 = leaf13.m_171599_("tree_r77", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 197 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 198 */     PartDefinition leaf14 = leaf.m_171599_("leaf14", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, -2.5172F, -0.9985F, 2.3005F));
/* 199 */     PartDefinition tree_r78 = leaf14.m_171599_("tree_r78", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 200 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 201 */     PartDefinition tree_r79 = leaf14.m_171599_("tree_r79", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 202 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 203 */     PartDefinition tree_r80 = leaf14.m_171599_("tree_r80", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 204 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 205 */     PartDefinition tree_r81 = leaf14.m_171599_("tree_r81", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 206 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 207 */     PartDefinition tree_r82 = leaf14.m_171599_("tree_r82", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 208 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 209 */     PartDefinition tree_r83 = leaf14.m_171599_("tree_r83", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 210 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 211 */     PartDefinition tree_r84 = leaf14.m_171599_("tree_r84", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 212 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 213 */     PartDefinition tree_r85 = leaf14.m_171599_("tree_r85", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 214 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 215 */     PartDefinition tree_r86 = leaf14.m_171599_("tree_r86", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 216 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 217 */     PartDefinition leaf15 = leaf.m_171599_("leaf15", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, -1.9029F, -1.3144F, 1.6978F));
/* 218 */     PartDefinition tree_r87 = leaf15.m_171599_("tree_r87", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 219 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 220 */     PartDefinition tree_r88 = leaf15.m_171599_("tree_r88", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 221 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 222 */     PartDefinition tree_r89 = leaf15.m_171599_("tree_r89", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 223 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 224 */     PartDefinition tree_r90 = leaf15.m_171599_("tree_r90", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 225 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 226 */     PartDefinition tree_r91 = leaf15.m_171599_("tree_r91", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 227 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 228 */     PartDefinition tree_r92 = leaf15.m_171599_("tree_r92", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 229 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 230 */     PartDefinition tree_r93 = leaf15.m_171599_("tree_r93", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 231 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 232 */     PartDefinition tree_r94 = leaf15.m_171599_("tree_r94", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 233 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 234 */     PartDefinition tree_r95 = leaf15.m_171599_("tree_r95", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 235 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 236 */     PartDefinition leaf16 = leaf.m_171599_("leaf16", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, -0.1308F, 0.2633F, 0.2636F));
/* 237 */     PartDefinition tree_r96 = leaf16.m_171599_("tree_r96", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 238 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 239 */     PartDefinition tree_r97 = leaf16.m_171599_("tree_r97", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 240 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 241 */     PartDefinition tree_r98 = leaf16.m_171599_("tree_r98", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 242 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 243 */     PartDefinition tree_r99 = leaf16.m_171599_("tree_r99", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 244 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 245 */     PartDefinition tree_r100 = leaf16.m_171599_("tree_r100", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 246 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 247 */     PartDefinition tree_r101 = leaf16.m_171599_("tree_r101", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 248 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 249 */     PartDefinition tree_r102 = leaf16.m_171599_("tree_r102", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 250 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 251 */     PartDefinition tree_r103 = leaf16.m_171599_("tree_r103", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 252 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 253 */     PartDefinition tree_r104 = leaf16.m_171599_("tree_r104", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 254 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 255 */     PartDefinition leaf17 = leaf.m_171599_("leaf17", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, -145.0F, -1.0F, 0.3054F, 1.0788F, 0.5616F));
/* 256 */     PartDefinition tree_r105 = leaf17.m_171599_("tree_r105", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 257 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 258 */     PartDefinition tree_r106 = leaf17.m_171599_("tree_r106", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 259 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 260 */     PartDefinition tree_r107 = leaf17.m_171599_("tree_r107", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 261 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 262 */     PartDefinition tree_r108 = leaf17.m_171599_("tree_r108", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 263 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 264 */     PartDefinition tree_r109 = leaf17.m_171599_("tree_r109", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 265 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 266 */     PartDefinition tree_r110 = leaf17.m_171599_("tree_r110", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 267 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 268 */     PartDefinition tree_r111 = leaf17.m_171599_("tree_r111", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 269 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 270 */     PartDefinition tree_r112 = leaf17.m_171599_("tree_r112", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 271 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 272 */     PartDefinition tree_r113 = leaf17.m_171599_("tree_r113", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 273 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 274 */     PartDefinition leaf11 = leaf.m_171599_("leaf11", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, -145.0F, 6.4282F, -0.9268F, 0.6577F, -1.1911F));
/* 275 */     PartDefinition tree_r114 = leaf11.m_171599_("tree_r114", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 276 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 277 */     PartDefinition tree_r115 = leaf11.m_171599_("tree_r115", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 278 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 279 */     PartDefinition tree_r116 = leaf11.m_171599_("tree_r116", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 280 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 281 */     PartDefinition tree_r117 = leaf11.m_171599_("tree_r117", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 282 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 283 */     PartDefinition tree_r118 = leaf11.m_171599_("tree_r118", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 284 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 285 */     PartDefinition tree_r119 = leaf11.m_171599_("tree_r119", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 286 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 287 */     PartDefinition tree_r120 = leaf11.m_171599_("tree_r120", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 288 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 289 */     PartDefinition tree_r121 = leaf11.m_171599_("tree_r121", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 290 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 291 */     PartDefinition tree_r122 = leaf11.m_171599_("tree_r122", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 292 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 293 */     PartDefinition leaf10 = leaf.m_171599_("leaf10", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, -145.0F, 6.4282F, -0.2079F, 0.1017F, -0.1855F));
/* 294 */     PartDefinition tree_r123 = leaf10.m_171599_("tree_r123", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 295 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 296 */     PartDefinition tree_r124 = leaf10.m_171599_("tree_r124", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 297 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 298 */     PartDefinition tree_r125 = leaf10.m_171599_("tree_r125", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 299 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 300 */     PartDefinition tree_r126 = leaf10.m_171599_("tree_r126", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 301 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 302 */     PartDefinition tree_r127 = leaf10.m_171599_("tree_r127", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 303 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 304 */     PartDefinition tree_r128 = leaf10.m_171599_("tree_r128", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 305 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 306 */     PartDefinition tree_r129 = leaf10.m_171599_("tree_r129", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 307 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 308 */     PartDefinition tree_r130 = leaf10.m_171599_("tree_r130", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 309 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 310 */     PartDefinition tree_r131 = leaf10.m_171599_("tree_r131", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 311 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 312 */     PartDefinition leaf9 = leaf.m_171599_("leaf9", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, -145.0F, 6.4282F, 2.6486F, -0.639F, -2.4083F));
/* 313 */     PartDefinition tree_r132 = leaf9.m_171599_("tree_r132", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 314 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 315 */     PartDefinition tree_r133 = leaf9.m_171599_("tree_r133", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 316 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 317 */     PartDefinition tree_r134 = leaf9.m_171599_("tree_r134", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 318 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 319 */     PartDefinition tree_r135 = leaf9.m_171599_("tree_r135", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 320 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 321 */     PartDefinition tree_r136 = leaf9.m_171599_("tree_r136", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 322 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 323 */     PartDefinition tree_r137 = leaf9.m_171599_("tree_r137", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 324 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 325 */     PartDefinition tree_r138 = leaf9.m_171599_("tree_r138", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 326 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 327 */     PartDefinition tree_r139 = leaf9.m_171599_("tree_r139", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 328 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 329 */     PartDefinition tree_r140 = leaf9.m_171599_("tree_r140", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 330 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 331 */     PartDefinition leaf19 = leaf.m_171599_("leaf19", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, -145.0F, 6.4282F, 2.7556F, -0.3483F, -2.8523F));
/* 332 */     PartDefinition tree_r141 = leaf19.m_171599_("tree_r141", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 333 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 334 */     PartDefinition tree_r142 = leaf19.m_171599_("tree_r142", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 335 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 336 */     PartDefinition tree_r143 = leaf19.m_171599_("tree_r143", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 337 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 338 */     PartDefinition tree_r144 = leaf19.m_171599_("tree_r144", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 339 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 340 */     PartDefinition tree_r145 = leaf19.m_171599_("tree_r145", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 341 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 342 */     PartDefinition tree_r146 = leaf19.m_171599_("tree_r146", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 343 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 344 */     PartDefinition tree_r147 = leaf19.m_171599_("tree_r147", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 345 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 346 */     PartDefinition tree_r148 = leaf19.m_171599_("tree_r148", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 347 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 348 */     PartDefinition tree_r149 = leaf19.m_171599_("tree_r149", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 349 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 350 */     PartDefinition leaf20 = leaf.m_171599_("leaf20", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, -145.0F, 6.4282F, -3.1389F, 0.4464F, -2.7702F));
/* 351 */     PartDefinition tree_r150 = leaf20.m_171599_("tree_r150", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 352 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 353 */     PartDefinition tree_r151 = leaf20.m_171599_("tree_r151", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 354 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 355 */     PartDefinition tree_r152 = leaf20.m_171599_("tree_r152", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 356 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 357 */     PartDefinition tree_r153 = leaf20.m_171599_("tree_r153", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 358 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 359 */     PartDefinition tree_r154 = leaf20.m_171599_("tree_r154", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 360 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 361 */     PartDefinition tree_r155 = leaf20.m_171599_("tree_r155", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 362 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 363 */     PartDefinition tree_r156 = leaf20.m_171599_("tree_r156", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 364 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 365 */     PartDefinition tree_r157 = leaf20.m_171599_("tree_r157", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 366 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 367 */     PartDefinition tree_r158 = leaf20.m_171599_("tree_r158", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 368 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 369 */     PartDefinition leaf21 = leaf.m_171599_("leaf21", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, -145.0F, 6.4282F, 2.1107F, -1.31F, -2.2354F));
/* 370 */     PartDefinition tree_r159 = leaf21.m_171599_("tree_r159", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 371 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 372 */     PartDefinition tree_r160 = leaf21.m_171599_("tree_r160", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 373 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 374 */     PartDefinition tree_r161 = leaf21.m_171599_("tree_r161", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 375 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 376 */     PartDefinition tree_r162 = leaf21.m_171599_("tree_r162", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 377 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 378 */     PartDefinition tree_r163 = leaf21.m_171599_("tree_r163", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 379 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 380 */     PartDefinition tree_r164 = leaf21.m_171599_("tree_r164", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 381 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 382 */     PartDefinition tree_r165 = leaf21.m_171599_("tree_r165", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 383 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 384 */     PartDefinition tree_r166 = leaf21.m_171599_("tree_r166", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 385 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 386 */     PartDefinition tree_r167 = leaf21.m_171599_("tree_r167", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 387 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 388 */     PartDefinition leaf18 = leaf.m_171599_("leaf18", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, -145.0F, 6.4282F, 1.8893F, -0.6629F, -1.8514F));
/* 389 */     PartDefinition tree_r168 = leaf18.m_171599_("tree_r168", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 390 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 391 */     PartDefinition tree_r169 = leaf18.m_171599_("tree_r169", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 392 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 393 */     PartDefinition tree_r170 = leaf18.m_171599_("tree_r170", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 394 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 395 */     PartDefinition tree_r171 = leaf18.m_171599_("tree_r171", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 396 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 397 */     PartDefinition tree_r172 = leaf18.m_171599_("tree_r172", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 398 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 399 */     PartDefinition tree_r173 = leaf18.m_171599_("tree_r173", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 400 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 401 */     PartDefinition tree_r174 = leaf18.m_171599_("tree_r174", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 402 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 403 */     PartDefinition tree_r175 = leaf18.m_171599_("tree_r175", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 404 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 405 */     PartDefinition tree_r176 = leaf18.m_171599_("tree_r176", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 406 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 407 */     PartDefinition leaf8 = leaf.m_171599_("leaf8", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, -145.0F, 6.4282F, 0.0F, -1.0472F, 0.0F));
/* 408 */     PartDefinition tree_r177 = leaf8.m_171599_("tree_r177", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 409 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 410 */     PartDefinition tree_r178 = leaf8.m_171599_("tree_r178", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 411 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 412 */     PartDefinition tree_r179 = leaf8.m_171599_("tree_r179", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 413 */         PartPose.m_171423_(-32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.5708F));
/* 414 */     PartDefinition tree_r180 = leaf8.m_171599_("tree_r180", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 415 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.5708F));
/* 416 */     PartDefinition tree_r181 = leaf8.m_171599_("tree_r181", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 417 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.5708F));
/* 418 */     PartDefinition tree_r182 = leaf8.m_171599_("tree_r182", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 419 */         PartPose.m_171423_(-51.1709F, -2.566F, -6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 420 */     PartDefinition tree_r183 = leaf8.m_171599_("tree_r183", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 421 */         PartPose.m_171423_(-1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, -1.7453F));
/* 422 */     PartDefinition tree_r184 = leaf8.m_171599_("tree_r184", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 423 */         PartPose.m_171423_(-23.2095F, -3.3574F, -6.6112F, 0.0F, 0.3927F, -1.3963F));
/* 424 */     PartDefinition tree_r185 = leaf8.m_171599_("tree_r185", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 425 */         PartPose.m_171423_(2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, -1.3963F));
/* 426 */     PartDefinition leaf7 = leaf.m_171599_("leaf7", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.366F, -145.0F, 5.5622F, 0.0F, -1.0472F, 0.0F));
/* 427 */     PartDefinition tree_r186 = leaf7.m_171599_("tree_r186", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.1622F, 6.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 428 */         PartPose.m_171423_(32.5051F, -4.2819F, 6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 429 */     PartDefinition tree_r187 = leaf7.m_171599_("tree_r187", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.0991F, 6.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 430 */         PartPose.m_171423_(32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.3963F));
/* 431 */     PartDefinition tree_r188 = leaf7.m_171599_("tree_r188", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(1.2436F, -8.0686F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 432 */         PartPose.m_171423_(32.5051F, -4.2819F, 6.3284F, 0.0F, 0.3927F, 1.5708F));
/* 433 */     PartDefinition tree_r189 = leaf7.m_171599_("tree_r189", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(0.1686F, -17.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 434 */         PartPose.m_171423_(23.2095F, -3.3574F, -6.6112F, 0.0F, -0.3927F, 1.5708F));
/* 435 */     PartDefinition tree_r190 = leaf7.m_171599_("tree_r190", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171488_(19.6F, -39.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 436 */         PartPose.m_171423_(1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 437 */     PartDefinition tree_r191 = leaf7.m_171599_("tree_r191", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 438 */         PartPose.m_171423_(51.1709F, -2.566F, -6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 439 */     PartDefinition tree_r192 = leaf7.m_171599_("tree_r192", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171488_(12.5F, -65.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 440 */         PartPose.m_171423_(1.5737F, -25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 441 */     PartDefinition tree_r193 = leaf7.m_171599_("tree_r193", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(0.5141F, -2.5931F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 442 */         PartPose.m_171423_(23.2095F, -3.3574F, -6.6112F, 0.0F, -0.3927F, 1.3963F));
/* 443 */     PartDefinition tree_r194 = leaf7.m_171599_("tree_r194", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171488_(18.0F, -25.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 444 */         PartPose.m_171423_(-2.1756F, -19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 445 */     PartDefinition leaf22 = tree.m_171599_("leaf22", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -143.0F, 34.0F, 0.0F, 1.5708F, 0.0F));
/* 446 */     PartDefinition leaf25 = leaf22.m_171599_("leaf25", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, 145.0F, -1.0F, -1.1082F, -0.9521F, 1.1849F));
/* 447 */     PartDefinition tree_r195 = leaf25.m_171599_("tree_r195", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, -30.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 448 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 449 */     PartDefinition tree_r196 = leaf25.m_171599_("tree_r196", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, -30.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 450 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 451 */     PartDefinition tree_r197 = leaf25.m_171599_("tree_r197", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -7.9314F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 452 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.5708F));
/* 453 */     PartDefinition tree_r198 = leaf25.m_171599_("tree_r198", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, 1.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 454 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.5708F));
/* 455 */     PartDefinition tree_r199 = leaf25.m_171599_("tree_r199", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, 23.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 456 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 457 */     PartDefinition tree_r200 = leaf25.m_171599_("tree_r200", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 458 */         PartPose.m_171423_(-51.1709F, 2.566F, -6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 459 */     PartDefinition tree_r201 = leaf25.m_171599_("tree_r201", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, 41.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 460 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 461 */     PartDefinition tree_r202 = leaf25.m_171599_("tree_r202", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -21.4069F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 462 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.3963F));
/* 463 */     PartDefinition tree_r203 = leaf25.m_171599_("tree_r203", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, 1.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 464 */         PartPose.m_171423_(2.1756F, 19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 465 */     PartDefinition leaf26 = leaf22.m_171599_("leaf26", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, 145.0F, -1.0F, 0.5785F, 1.1141F, 0.4291F));
/* 466 */     PartDefinition tree_r204 = leaf26.m_171599_("tree_r204", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, -30.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 467 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 468 */     PartDefinition tree_r205 = leaf26.m_171599_("tree_r205", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, -30.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 469 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 470 */     PartDefinition tree_r206 = leaf26.m_171599_("tree_r206", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -7.9314F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 471 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.5708F));
/* 472 */     PartDefinition tree_r207 = leaf26.m_171599_("tree_r207", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, 1.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 473 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.5708F));
/* 474 */     PartDefinition tree_r208 = leaf26.m_171599_("tree_r208", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, 23.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 475 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 476 */     PartDefinition tree_r209 = leaf26.m_171599_("tree_r209", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 477 */         PartPose.m_171423_(-51.1709F, 2.566F, -6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 478 */     PartDefinition tree_r210 = leaf26.m_171599_("tree_r210", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, 41.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 479 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 480 */     PartDefinition tree_r211 = leaf26.m_171599_("tree_r211", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -21.4069F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 481 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.3963F));
/* 482 */     PartDefinition tree_r212 = leaf26.m_171599_("tree_r212", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, 1.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 483 */         PartPose.m_171423_(2.1756F, 19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 484 */     PartDefinition leaf27 = leaf22.m_171599_("leaf27", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, 145.0F, -1.0F, 2.2545F, 0.594F, 2.0508F));
/* 485 */     PartDefinition tree_r213 = leaf27.m_171599_("tree_r213", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, -30.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 486 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 487 */     PartDefinition tree_r214 = leaf27.m_171599_("tree_r214", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, -30.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 488 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 489 */     PartDefinition tree_r215 = leaf27.m_171599_("tree_r215", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -7.9314F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 490 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.5708F));
/* 491 */     PartDefinition tree_r216 = leaf27.m_171599_("tree_r216", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, 1.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 492 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.5708F));
/* 493 */     PartDefinition tree_r217 = leaf27.m_171599_("tree_r217", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, 23.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 494 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 495 */     PartDefinition tree_r218 = leaf27.m_171599_("tree_r218", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 496 */         PartPose.m_171423_(-51.1709F, 2.566F, -6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 497 */     PartDefinition tree_r219 = leaf27.m_171599_("tree_r219", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, 41.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 498 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 499 */     PartDefinition tree_r220 = leaf27.m_171599_("tree_r220", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -21.4069F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 500 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.3963F));
/* 501 */     PartDefinition tree_r221 = leaf27.m_171599_("tree_r221", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, 1.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 502 */         PartPose.m_171423_(2.1756F, 19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 503 */     PartDefinition leaf28 = leaf22.m_171599_("leaf28", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, 145.0F, -1.0F, -0.2685F, -0.1838F, 0.7136F));
/* 504 */     PartDefinition tree_r222 = leaf28.m_171599_("tree_r222", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, -30.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 505 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 506 */     PartDefinition tree_r223 = leaf28.m_171599_("tree_r223", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, -30.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 507 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 508 */     PartDefinition tree_r224 = leaf28.m_171599_("tree_r224", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -7.9314F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 509 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.5708F));
/* 510 */     PartDefinition tree_r225 = leaf28.m_171599_("tree_r225", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, 1.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 511 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.5708F));
/* 512 */     PartDefinition tree_r226 = leaf28.m_171599_("tree_r226", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, 23.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 513 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 514 */     PartDefinition tree_r227 = leaf28.m_171599_("tree_r227", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 515 */         PartPose.m_171423_(-51.1709F, 2.566F, -6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 516 */     PartDefinition tree_r228 = leaf28.m_171599_("tree_r228", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, 41.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 517 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 518 */     PartDefinition tree_r229 = leaf28.m_171599_("tree_r229", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -21.4069F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 519 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.3963F));
/* 520 */     PartDefinition tree_r230 = leaf28.m_171599_("tree_r230", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, 1.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 521 */         PartPose.m_171423_(2.1756F, 19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 522 */     PartDefinition leaf29 = leaf22.m_171599_("leaf29", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, 145.0F, -1.0F, 0.4381F, 0.4189F, 0.7605F));
/* 523 */     PartDefinition tree_r231 = leaf29.m_171599_("tree_r231", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, -30.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 524 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 525 */     PartDefinition tree_r232 = leaf29.m_171599_("tree_r232", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, -30.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 526 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 527 */     PartDefinition tree_r233 = leaf29.m_171599_("tree_r233", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -7.9314F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 528 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.5708F));
/* 529 */     PartDefinition tree_r234 = leaf29.m_171599_("tree_r234", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, 1.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 530 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.5708F));
/* 531 */     PartDefinition tree_r235 = leaf29.m_171599_("tree_r235", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, 23.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 532 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 533 */     PartDefinition tree_r236 = leaf29.m_171599_("tree_r236", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 534 */         PartPose.m_171423_(-51.1709F, 2.566F, -6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 535 */     PartDefinition tree_r237 = leaf29.m_171599_("tree_r237", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, 41.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 536 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 537 */     PartDefinition tree_r238 = leaf29.m_171599_("tree_r238", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -21.4069F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 538 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.3963F));
/* 539 */     PartDefinition tree_r239 = leaf29.m_171599_("tree_r239", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, 1.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 540 */         PartPose.m_171423_(2.1756F, 19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 541 */     PartDefinition leaf35 = leaf22.m_171599_("leaf35", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, 145.0F, 6.4282F, 1.8964F, 0.7061F, 1.8323F));
/* 542 */     PartDefinition tree_r240 = leaf35.m_171599_("tree_r240", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, -30.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 543 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 544 */     PartDefinition tree_r241 = leaf35.m_171599_("tree_r241", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, -30.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 545 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 546 */     PartDefinition tree_r242 = leaf35.m_171599_("tree_r242", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -7.9314F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 547 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.5708F));
/* 548 */     PartDefinition tree_r243 = leaf35.m_171599_("tree_r243", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, 1.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 549 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.5708F));
/* 550 */     PartDefinition tree_r244 = leaf35.m_171599_("tree_r244", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, 23.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 551 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 552 */     PartDefinition tree_r245 = leaf35.m_171599_("tree_r245", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 553 */         PartPose.m_171423_(-51.1709F, 2.566F, -6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 554 */     PartDefinition tree_r246 = leaf35.m_171599_("tree_r246", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, 41.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 555 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 556 */     PartDefinition tree_r247 = leaf35.m_171599_("tree_r247", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -21.4069F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 557 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.3963F));
/* 558 */     PartDefinition tree_r248 = leaf35.m_171599_("tree_r248", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, 1.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 559 */         PartPose.m_171423_(2.1756F, 19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 560 */     PartDefinition leaf37 = leaf22.m_171599_("leaf37", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, 145.0F, 6.4282F, -2.6486F, -0.639F, 2.4083F));
/* 561 */     PartDefinition tree_r249 = leaf37.m_171599_("tree_r249", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, -30.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 562 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 563 */     PartDefinition tree_r250 = leaf37.m_171599_("tree_r250", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, -30.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 564 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 565 */     PartDefinition tree_r251 = leaf37.m_171599_("tree_r251", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -7.9314F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 566 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.5708F));
/* 567 */     PartDefinition tree_r252 = leaf37.m_171599_("tree_r252", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, 1.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 568 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.5708F));
/* 569 */     PartDefinition tree_r253 = leaf37.m_171599_("tree_r253", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, 23.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 570 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 571 */     PartDefinition tree_r254 = leaf37.m_171599_("tree_r254", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 572 */         PartPose.m_171423_(-51.1709F, 2.566F, -6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 573 */     PartDefinition tree_r255 = leaf37.m_171599_("tree_r255", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, 41.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 574 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 575 */     PartDefinition tree_r256 = leaf37.m_171599_("tree_r256", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -21.4069F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 576 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.3963F));
/* 577 */     PartDefinition tree_r257 = leaf37.m_171599_("tree_r257", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, 1.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 578 */         PartPose.m_171423_(2.1756F, 19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 579 */     PartDefinition leaf40 = leaf22.m_171599_("leaf40", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, 145.0F, 6.4282F, -2.1107F, -1.31F, 2.2354F));
/* 580 */     PartDefinition tree_r258 = leaf40.m_171599_("tree_r258", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, -30.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 581 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 582 */     PartDefinition tree_r259 = leaf40.m_171599_("tree_r259", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, -30.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 583 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 584 */     PartDefinition tree_r260 = leaf40.m_171599_("tree_r260", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -7.9314F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 585 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.5708F));
/* 586 */     PartDefinition tree_r261 = leaf40.m_171599_("tree_r261", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, 1.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 587 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.5708F));
/* 588 */     PartDefinition tree_r262 = leaf40.m_171599_("tree_r262", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, 23.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 589 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 590 */     PartDefinition tree_r263 = leaf40.m_171599_("tree_r263", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 591 */         PartPose.m_171423_(-51.1709F, 2.566F, -6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 592 */     PartDefinition tree_r264 = leaf40.m_171599_("tree_r264", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, 41.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 593 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 594 */     PartDefinition tree_r265 = leaf40.m_171599_("tree_r265", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -21.4069F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 595 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.3963F));
/* 596 */     PartDefinition tree_r266 = leaf40.m_171599_("tree_r266", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, 1.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 597 */         PartPose.m_171423_(2.1756F, 19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 598 */     PartDefinition leaf41 = leaf22.m_171599_("leaf41", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.866F, 145.0F, 6.4282F, -1.8893F, -0.6629F, 1.8514F));
/* 599 */     PartDefinition tree_r267 = leaf41.m_171599_("tree_r267", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(0.1622F, -30.5239F, -7.1F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 600 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, 0.3927F, -1.3963F));
/* 601 */     PartDefinition tree_r268 = leaf41.m_171599_("tree_r268", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-0.0991F, -30.5656F, -6.5F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 602 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.3963F));
/* 603 */     PartDefinition tree_r269 = leaf41.m_171599_("tree_r269", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171480_().m_171488_(-1.2436F, -7.9314F, -6.3F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 604 */         PartPose.m_171423_(-32.5051F, 4.2819F, 6.3284F, 0.0F, -0.3927F, 1.5708F));
/* 605 */     PartDefinition tree_r270 = leaf41.m_171599_("tree_r270", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.1686F, 1.3643F, -5.7172F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 606 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.5708F));
/* 607 */     PartDefinition tree_r271 = leaf41.m_171599_("tree_r271", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-20.6F, 23.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 608 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.5708F));
/* 609 */     PartDefinition tree_r272 = leaf41.m_171599_("tree_r272", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171488_(1.3F, -12.0F, -6.0F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)), 
/* 610 */         PartPose.m_171423_(-51.1709F, 2.566F, -6.3284F, 0.0F, -0.3927F, -1.3963F));
/* 611 */     PartDefinition tree_r273 = leaf41.m_171599_("tree_r273", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-13.5F, 41.3F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 612 */         PartPose.m_171423_(-1.5737F, 25.4383F, -0.8284F, 0.0F, 0.0F, 1.7453F));
/* 613 */     PartDefinition tree_r274 = leaf41.m_171599_("tree_r274", CubeListBuilder.m_171558_().m_171514_(12, 44).m_171480_().m_171488_(-0.5141F, -21.4069F, -5.9976F, 0.0F, 24.0F, 12.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 614 */         PartPose.m_171423_(-23.2095F, 3.3574F, -6.6112F, 0.0F, 0.3927F, 1.3963F));
/* 615 */     PartDefinition tree_r275 = leaf41.m_171599_("tree_r275", CubeListBuilder.m_171558_().m_171514_(76, 0).m_171480_().m_171488_(-19.0F, 1.0F, 0.0F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 616 */         PartPose.m_171423_(2.1756F, 19.187F, -0.8284F, 0.0F, 0.0F, 1.3963F));
/* 617 */     return LayerDefinition.m_171565_(meshdefinition, 80, 80);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 622 */     this.tree.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelpalm_tree.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */