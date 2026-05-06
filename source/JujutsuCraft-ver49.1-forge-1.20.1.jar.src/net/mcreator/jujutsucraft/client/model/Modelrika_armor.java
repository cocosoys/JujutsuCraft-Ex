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
/*     */ public class Modelrika_armor<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelrika_armor"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart head1;
/*     */   public final ModelPart bone;
/*     */   public final ModelPart head2;
/*     */   public final ModelPart bone2;
/*     */   public final ModelPart hair;
/*     */   public final ModelPart hair1;
/*     */   public final ModelPart hair2;
/*     */   public final ModelPart hair3;
/*     */   public final ModelPart hair4;
/*     */   public final ModelPart hair5;
/*     */   public final ModelPart hair7;
/*     */   public final ModelPart hair8;
/*     */   public final ModelPart hair6;
/*     */   public final ModelPart body;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart right_arm2;
/*     */   public final ModelPart right_arm3;
/*     */   public final ModelPart left_arm;
/*     */   public final ModelPart left_arm2;
/*     */   public final ModelPart left_arm3;
/*     */   
/*     */   public Modelrika_armor(ModelPart root) {
/*  48 */     this.head = root.m_171324_("head");
/*  49 */     this.head1 = this.head.m_171324_("head1");
/*  50 */     this.bone = this.head1.m_171324_("bone");
/*  51 */     this.head2 = this.head.m_171324_("head2");
/*  52 */     this.bone2 = this.head2.m_171324_("bone2");
/*  53 */     this.hair = this.head.m_171324_("hair");
/*  54 */     this.hair1 = this.hair.m_171324_("hair1");
/*  55 */     this.hair2 = this.hair.m_171324_("hair2");
/*  56 */     this.hair3 = this.hair.m_171324_("hair3");
/*  57 */     this.hair4 = this.hair.m_171324_("hair4");
/*  58 */     this.hair5 = this.hair.m_171324_("hair5");
/*  59 */     this.hair7 = this.hair.m_171324_("hair7");
/*  60 */     this.hair8 = this.hair.m_171324_("hair8");
/*  61 */     this.hair6 = this.hair.m_171324_("hair6");
/*  62 */     this.body = root.m_171324_("body");
/*  63 */     this.right_arm = root.m_171324_("right_arm");
/*  64 */     this.right_arm2 = this.right_arm.m_171324_("right_arm2");
/*  65 */     this.right_arm3 = this.right_arm2.m_171324_("right_arm3");
/*  66 */     this.left_arm = root.m_171324_("left_arm");
/*  67 */     this.left_arm2 = this.left_arm.m_171324_("left_arm2");
/*  68 */     this.left_arm3 = this.left_arm2.m_171324_("left_arm3");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  72 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  73 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  74 */     PartDefinition head = partdefinition.m_171599_("head", CubeListBuilder.m_171558_().m_171514_(16, 35).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  75 */     PartDefinition head1 = head.m_171599_("head1", CubeListBuilder.m_171558_().m_171514_(44, 56).m_171488_(-2.5F, -3.1389F, -3.1858F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.1F)).m_171514_(48, 51)
/*  76 */         .m_171488_(-2.0F, -3.9389F, -3.1858F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(0, 59).m_171488_(-1.0F, -2.2389F, -4.6858F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.05F)), PartPose.m_171419_(0.0F, -1.8611F, -0.8142F));
/*  77 */     PartDefinition head5_r1 = head1.m_171599_("head5_r1", CubeListBuilder.m_171558_().m_171514_(56, 46).m_171480_().m_171488_(-0.4213F, -0.5292F, -1.7279F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/*  78 */         PartPose.m_171423_(0.0F, -0.1205F, -3.0191F, 0.0F, -1.5708F, 3.1416F));
/*  79 */     PartDefinition head3_r1 = head1.m_171599_("head3_r1", CubeListBuilder.m_171558_().m_171514_(58, 46).m_171480_().m_171488_(-0.9176F, -0.5292F, -1.4611F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.16F)).m_171555_(false), 
/*  80 */         PartPose.m_171423_(0.0F, -0.1205F, -3.0191F, 0.0F, -0.7854F, -3.1416F));
/*  81 */     PartDefinition head3_r2 = head1.m_171599_("head3_r2", CubeListBuilder.m_171558_().m_171514_(57, 46).m_171488_(-0.5F, -0.2708F, -1.5787F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F)), 
/*  82 */         PartPose.m_171423_(0.0F, 0.0795F, -3.0191F, 0.0F, 0.0F, -3.1416F));
/*  83 */     PartDefinition head3_r3 = head1.m_171599_("head3_r3", CubeListBuilder.m_171558_().m_171514_(58, 46).m_171488_(-1.0824F, -0.5292F, -1.4611F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.16F)), 
/*  84 */         PartPose.m_171423_(0.0F, -0.1205F, -3.0191F, 0.0F, 0.7854F, -3.1416F));
/*  85 */     PartDefinition head4_r1 = head1.m_171599_("head4_r1", CubeListBuilder.m_171558_().m_171514_(56, 46).m_171488_(-2.5787F, -0.5292F, -1.7279F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/*  86 */         PartPose.m_171423_(0.0F, -0.1205F, -3.0191F, 0.0F, 1.5708F, 3.1416F));
/*  87 */     PartDefinition head1_r1 = head1.m_171599_("head1_r1", CubeListBuilder.m_171558_().m_171514_(0, 59).m_171480_().m_171488_(-1.0F, -0.3575F, -1.6391F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  88 */         PartPose.m_171423_(0.6F, -1.8814F, -2.8467F, 0.0F, -0.7854F, 0.0F));
/*  89 */     PartDefinition head1_r2 = head1.m_171599_("head1_r2", CubeListBuilder.m_171558_().m_171514_(2, 61).m_171480_().m_171488_(-1.0F, -1.6468F, -1.6174F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  90 */         PartPose.m_171423_(0.6F, -1.8814F, -2.8467F, -0.3927F, -0.7854F, 0.0F));
/*  91 */     PartDefinition head3_r4 = head1.m_171599_("head3_r4", CubeListBuilder.m_171558_().m_171514_(0, 54).m_171488_(-1.0F, -3.2F, -0.4F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)), 
/*  92 */         PartPose.m_171423_(0.0F, -4.3717F, -2.1423F, -1.8326F, 0.0F, 0.0F));
/*  93 */     PartDefinition head2_r1 = head1.m_171599_("head2_r1", CubeListBuilder.m_171558_().m_171514_(0, 54).m_171488_(-1.0F, -1.2F, 0.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  94 */         PartPose.m_171423_(0.0F, -4.3717F, -2.1423F, -1.3963F, 0.0F, 0.0F));
/*  95 */     PartDefinition head1_r3 = head1.m_171599_("head1_r3", CubeListBuilder.m_171558_().m_171514_(2, 61).m_171488_(-0.5F, -0.5F, -1.1F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  96 */         PartPose.m_171423_(-0.5F, -3.1389F, -3.0858F, -0.3927F, 0.0F, 0.0F));
/*  97 */     PartDefinition head1_r4 = head1.m_171599_("head1_r4", CubeListBuilder.m_171558_().m_171514_(0, 59).m_171488_(-1.0F, -0.3575F, -1.6391F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/*  98 */         PartPose.m_171423_(-0.6F, -1.8814F, -2.8467F, 0.0F, 0.7854F, 0.0F));
/*  99 */     PartDefinition head1_r5 = head1.m_171599_("head1_r5", CubeListBuilder.m_171558_().m_171514_(2, 61).m_171488_(-1.0F, -1.6468F, -1.6174F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 100 */         PartPose.m_171423_(-0.6F, -1.8814F, -2.8467F, -0.3927F, 0.7854F, 0.0F));
/* 101 */     PartDefinition bone = head1.m_171599_("bone", 
/* 102 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171488_(-1.8F, 1.7F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171514_(0, 48).m_171488_(-1.8F, 2.1F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 48)
/* 103 */         .m_171488_(-1.5F, 1.7F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171514_(0, 48).m_171488_(-1.5F, 2.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 48)
/* 104 */         .m_171488_(-1.0F, 1.7F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171514_(0, 48).m_171488_(-1.0F, 2.2F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 48)
/* 105 */         .m_171488_(-0.5F, 1.7F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171514_(0, 48).m_171488_(-0.5F, 2.2F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 48).m_171480_()
/* 106 */         .m_171488_(0.1F, 1.7F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false).m_171514_(0, 48).m_171480_().m_171488_(0.1F, 2.2F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/* 107 */         .m_171488_(1.1F, 1.7F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false).m_171514_(0, 48).m_171480_().m_171488_(1.1F, 2.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/* 108 */         .m_171488_(0.6F, 2.2F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 48).m_171480_().m_171488_(0.6F, 1.7F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/* 109 */         .m_171488_(1.4F, 1.7F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false).m_171514_(0, 48).m_171480_().m_171488_(1.4F, 2.1F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 110 */         PartPose.m_171419_(-0.3F, -2.9389F, -3.3858F));
/* 111 */     PartDefinition head2 = head.m_171599_("head2", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -3.7666F, -0.5601F, 0.2618F, 0.0F, 0.0F));
/* 112 */     PartDefinition head2_r2 = head2.m_171599_("head2_r2", CubeListBuilder.m_171558_().m_171514_(0, 47).m_171480_().m_171488_(1.05F, -1.5577F, -2.9921F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.15F)).m_171555_(false).m_171514_(0, 47).m_171488_(-2.05F, -1.5577F, -2.9921F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.15F)), 
/* 113 */         PartPose.m_171423_(0.0F, 1.2528F, -1.1585F, 1.5708F, 0.0F, 0.0F));
/* 114 */     PartDefinition head2_r3 = head2.m_171599_("head2_r3", CubeListBuilder.m_171558_().m_171514_(0, 47).m_171480_().m_171488_(1.05F, -0.926F, -2.0606F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(0, 47).m_171488_(-2.05F, -0.926F, -2.0606F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)), 
/* 115 */         PartPose.m_171423_(0.0F, 2.1344F, -1.4625F, 1.1781F, 0.0F, 0.0F));
/* 116 */     PartDefinition head3_r5 = head2.m_171599_("head3_r5", CubeListBuilder.m_171558_().m_171514_(58, 46).m_171480_().m_171488_(-2.21F, 0.5795F, -0.6322F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.16F)).m_171555_(false), 
/* 117 */         PartPose.m_171423_(1.5F, 2.4021F, -3.2018F, 0.2444F, -0.7703F, -0.1719F));
/* 118 */     PartDefinition head3_r6 = head2.m_171599_("head3_r6", CubeListBuilder.m_171558_().m_171514_(56, 46).m_171488_(-1.0F, 0.3863F, -0.0981F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F)), 
/* 119 */         PartPose.m_171423_(0.5F, 2.9639F, -4.9389F, 0.1745F, 0.0F, 0.0F));
/* 120 */     PartDefinition head5_r2 = head2.m_171599_("head5_r2", CubeListBuilder.m_171558_().m_171514_(56, 46).m_171480_().m_171488_(-0.2226F, 0.4063F, -0.99F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).m_171555_(false), 
/* 121 */         PartPose.m_171423_(0.7379F, 2.6641F, -3.6901F, 1.5708F, -1.3963F, -1.5708F));
/* 122 */     PartDefinition head4_r2 = head2.m_171599_("head4_r2", CubeListBuilder.m_171558_().m_171514_(56, 46).m_171488_(-2.7774F, 0.4063F, -0.99F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), 
/* 123 */         PartPose.m_171423_(-0.7379F, 2.6641F, -3.6901F, 1.5708F, 1.3963F, 1.5708F));
/* 124 */     PartDefinition head3_r7 = head2.m_171599_("head3_r7", CubeListBuilder.m_171558_().m_171514_(58, 46).m_171488_(0.21F, 0.5795F, -0.6322F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.16F)), 
/* 125 */         PartPose.m_171423_(-1.5F, 2.4021F, -3.2018F, 0.2444F, 0.7703F, 0.1719F));
/* 126 */     PartDefinition head2_r4 = head2.m_171599_("head2_r4", CubeListBuilder.m_171558_().m_171514_(50, 48).m_171488_(-0.0176F, 0.9063F, -0.6753F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.04F)), 
/* 127 */         PartPose.m_171423_(-1.5F, 2.7021F, -3.2018F, 0.2444F, 0.7703F, 0.1719F));
/* 128 */     PartDefinition head2_r5 = head2.m_171599_("head2_r5", CubeListBuilder.m_171558_().m_171514_(50, 48).m_171480_().m_171488_(-1.9824F, 0.9063F, -0.6753F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.04F)).m_171555_(false), 
/* 129 */         PartPose.m_171423_(1.5F, 2.7021F, -3.2018F, 0.2444F, -0.7703F, -0.1719F));
/* 130 */     PartDefinition head2_r6 = head2.m_171599_("head2_r6", CubeListBuilder.m_171558_().m_171514_(58, 48).m_171488_(-1.0F, 0.7046F, -0.0443F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.08F)), 
/* 131 */         PartPose.m_171423_(0.5F, 3.2639F, -4.9389F, 0.1745F, 0.0F, 0.0F));
/* 132 */     PartDefinition head2_r7 = head2.m_171599_("head2_r7", CubeListBuilder.m_171558_().m_171514_(16, 59).m_171488_(-4.0F, 0.6063F, -0.6226F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.05F)), 
/* 133 */         PartPose.m_171423_(2.0F, 2.9628F, -2.9527F, 0.1745F, 0.0F, 0.0F));
/* 134 */     PartDefinition head2_r8 = head2.m_171599_("head2_r8", CubeListBuilder.m_171558_().m_171514_(32, 58).m_171488_(-1.5F, -0.8038F, -0.9872F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 135 */         PartPose.m_171423_(-0.5F, 0.7628F, 0.1473F, -0.1745F, 0.0F, 0.0F));
/* 136 */     PartDefinition bone2 = head2.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 2.732F, -3.751F));
/* 137 */     PartDefinition head3_r8 = bone2.m_171599_("head3_r8", 
/* 138 */         CubeListBuilder.m_171558_().m_171514_(0, 48).m_171480_().m_171488_(1.1F, -0.1629F, -0.0243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/* 139 */         .m_171488_(0.9F, -0.0542F, -0.6247F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false).m_171514_(0, 48).m_171480_().m_171488_(0.4F, -0.0455F, -1.1251F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false)
/* 140 */         .m_171514_(0, 48).m_171480_().m_171488_(-0.1F, -0.0629F, -1.6243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171555_(false).m_171514_(0, 48).m_171488_(-0.9F, -0.0629F, -1.6243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F))
/* 141 */         .m_171514_(0, 48).m_171488_(-1.4F, -0.0455F, -1.1251F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171514_(0, 48).m_171488_(-1.9F, -0.0542F, -0.6247F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171514_(0, 48)
/* 142 */         .m_171488_(-2.1F, -0.1629F, -0.0243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).m_171514_(0, 48).m_171488_(-0.9F, -0.5629F, -1.6243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 48)
/* 143 */         .m_171488_(-1.4F, -0.5455F, -1.1251F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 48).m_171488_(-1.9F, -0.5542F, -0.6247F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 48)
/* 144 */         .m_171488_(-2.1F, -0.6629F, -0.0243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171514_(0, 48).m_171480_().m_171488_(1.1F, -0.6629F, -0.0243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 48).m_171480_()
/* 145 */         .m_171488_(0.9F, -0.5542F, -0.6247F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 48).m_171480_().m_171488_(0.4F, -0.5455F, -1.1251F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(0, 48)
/* 146 */         .m_171480_().m_171488_(-0.1F, -0.5629F, -1.6243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 147 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/* 148 */     PartDefinition hair = head.m_171599_("hair", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 149 */     PartDefinition hair1 = hair.m_171599_("hair1", CubeListBuilder.m_171558_(), PartPose.m_171423_(-0.8273F, -28.0373F, 5.5712F, -0.0873F, -0.0436F, 0.0F));
/* 150 */     PartDefinition hair1_r1 = hair1.m_171599_("hair1_r1", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, -4.7986F, -1.0799F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 151 */         PartPose.m_171423_(0.0F, 5.3861F, 3.5405F, 0.1309F, 0.0F, 0.0F));
/* 152 */     PartDefinition hair1_r2 = hair1.m_171599_("hair1_r2", CubeListBuilder.m_171558_().m_171514_(4, 41).m_171488_(-0.5F, -0.1933F, -1.047F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 153 */         PartPose.m_171423_(0.0F, 5.3861F, 3.5405F, 0.6109F, 0.0F, 0.0F));
/* 154 */     PartDefinition hair1_r3 = hair1.m_171599_("hair1_r3", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, -1.9766F, -0.7318F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 155 */         PartPose.m_171423_(0.0F, -2.8459F, 1.7909F, 0.7418F, 0.0F, 0.0F));
/* 156 */     PartDefinition hair1_r4 = hair1.m_171599_("hair1_r4", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, 0.7142F, -0.1033F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 157 */         PartPose.m_171423_(0.0F, -2.8459F, 1.7909F, 0.0436F, 0.0F, 0.0F));
/* 158 */     PartDefinition hair1_r5 = hair1.m_171599_("hair1_r5", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, -3.6127F, -0.0499F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 159 */         PartPose.m_171423_(0.0F, -3.7325F, 1.4189F, 1.789F, 0.0F, 0.0F));
/* 160 */     PartDefinition hair1_r6 = hair1.m_171599_("hair1_r6", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, -4.2216F, 2.1629F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 161 */         PartPose.m_171423_(0.0F, -4.5176F, 0.9727F, 2.9671F, 0.0F, 0.0F));
/* 162 */     PartDefinition hair1_r7 = hair1.m_171599_("hair1_r7", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, 2.5214F, 2.4493F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 163 */         PartPose.m_171423_(0.0F, -4.9443F, -1.5347F, -1.0472F, 0.0F, 0.0F));
/* 164 */     PartDefinition hair1_r8 = hair1.m_171599_("hair1_r8", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, 1.7311F, 4.5879F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 165 */         PartPose.m_171423_(0.0F, -4.6443F, -0.7347F, -1.8326F, 0.0F, 0.0F));
/* 166 */     PartDefinition hair2 = hair.m_171599_("hair2", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.8273F, -28.0373F, 5.5712F, -0.0873F, 0.0436F, 0.0F));
/* 167 */     PartDefinition hair2_r1 = hair2.m_171599_("hair2_r1", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, -4.7986F, -1.0799F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 168 */         PartPose.m_171423_(0.0F, 5.3861F, 3.5405F, 0.1309F, 0.0F, 0.0F));
/* 169 */     PartDefinition hair2_r2 = hair2.m_171599_("hair2_r2", CubeListBuilder.m_171558_().m_171514_(4, 41).m_171480_().m_171488_(-0.5F, -0.1933F, -1.047F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 170 */         PartPose.m_171423_(0.0F, 5.3861F, 3.5405F, 0.6109F, 0.0F, 0.0F));
/* 171 */     PartDefinition hair2_r3 = hair2.m_171599_("hair2_r3", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, -1.9766F, -0.7318F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 172 */         PartPose.m_171423_(0.0F, -2.8459F, 1.7909F, 0.7418F, 0.0F, 0.0F));
/* 173 */     PartDefinition hair2_r4 = hair2.m_171599_("hair2_r4", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, 0.7142F, -0.1033F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 174 */         PartPose.m_171423_(0.0F, -2.8459F, 1.7909F, 0.0436F, 0.0F, 0.0F));
/* 175 */     PartDefinition hair2_r5 = hair2.m_171599_("hair2_r5", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, -3.6127F, -0.0499F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 176 */         PartPose.m_171423_(0.0F, -3.7325F, 1.4189F, 1.789F, 0.0F, 0.0F));
/* 177 */     PartDefinition hair2_r6 = hair2.m_171599_("hair2_r6", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, -4.2216F, 2.1629F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 178 */         PartPose.m_171423_(0.0F, -4.5176F, 0.9727F, 2.9671F, 0.0F, 0.0F));
/* 179 */     PartDefinition hair2_r7 = hair2.m_171599_("hair2_r7", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, 2.5214F, 2.4493F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 180 */         PartPose.m_171423_(0.0F, -4.9443F, -1.5347F, -1.0472F, 0.0F, 0.0F));
/* 181 */     PartDefinition hair2_r8 = hair2.m_171599_("hair2_r8", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, 1.7311F, 4.5879F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 182 */         PartPose.m_171423_(0.0F, -4.6443F, -0.7347F, -1.8326F, 0.0F, 0.0F));
/* 183 */     PartDefinition hair3 = hair.m_171599_("hair3", CubeListBuilder.m_171558_(), PartPose.m_171423_(2.6F, -27.6373F, 4.4468F, -0.1257F, 0.288F, 0.1793F));
/* 184 */     PartDefinition hair5_r1 = hair3.m_171599_("hair5_r1", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, -4.7986F, -1.0799F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 185 */         PartPose.m_171423_(0.171F, 6.3559F, 4.3391F, 0.1309F, 0.0F, 0.0F));
/* 186 */     PartDefinition hair5_r2 = hair3.m_171599_("hair5_r2", CubeListBuilder.m_171558_().m_171514_(4, 41).m_171480_().m_171488_(-0.5F, -0.1933F, -1.047F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 187 */         PartPose.m_171423_(0.171F, 6.3559F, 4.3391F, 0.6109F, 0.0F, 0.0F));
/* 188 */     PartDefinition hair5_r3 = hair3.m_171599_("hair5_r3", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.329F, -1.8816F, -0.5834F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 189 */         PartPose.m_171423_(0.0F, -1.8459F, 2.4159F, 0.7418F, 0.0F, 0.0F));
/* 190 */     PartDefinition hair5_r4 = hair3.m_171599_("hair5_r4", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.329F, 0.6917F, 0.0715F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 191 */         PartPose.m_171423_(0.0F, -1.8459F, 2.4159F, 0.0436F, 0.0F, 0.0F));
/* 192 */     PartDefinition hair5_r5 = hair3.m_171599_("hair5_r5", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.329F, -3.4366F, -0.058F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 193 */         PartPose.m_171423_(0.0F, -2.7325F, 2.0439F, 1.789F, 0.0F, 0.0F));
/* 194 */     PartDefinition hair5_r6 = hair3.m_171599_("hair5_r6", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.329F, -4.1617F, 1.9972F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 195 */         PartPose.m_171423_(0.0F, -3.5176F, 1.5977F, 2.9671F, 0.0F, 0.0F));
/* 196 */     PartDefinition hair5_r7 = hair3.m_171599_("hair5_r7", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.329F, 2.3559F, 2.51F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 197 */         PartPose.m_171423_(0.0F, -3.9443F, -0.9097F, -1.0472F, 0.0F, 0.0F));
/* 198 */     PartDefinition hair5_r8 = hair3.m_171599_("hair5_r8", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.329F, 1.5712F, 4.5138F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 199 */         PartPose.m_171423_(0.0F, -3.6443F, -0.1097F, -1.8326F, 0.0F, 0.0F));
/* 200 */     PartDefinition hair4 = hair.m_171599_("hair4", CubeListBuilder.m_171558_(), PartPose.m_171423_(-2.6F, -27.6373F, 4.4468F, -0.1257F, -0.288F, -0.1793F));
/* 201 */     PartDefinition hair4_r1 = hair4.m_171599_("hair4_r1", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, -4.7986F, -1.0799F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 202 */         PartPose.m_171423_(-0.171F, 6.3559F, 4.3391F, 0.1309F, 0.0F, 0.0F));
/* 203 */     PartDefinition hair4_r2 = hair4.m_171599_("hair4_r2", CubeListBuilder.m_171558_().m_171514_(4, 41).m_171488_(-0.5F, -0.1933F, -1.047F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 204 */         PartPose.m_171423_(-0.171F, 6.3559F, 4.3391F, 0.6109F, 0.0F, 0.0F));
/* 205 */     PartDefinition hair4_r3 = hair4.m_171599_("hair4_r3", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.671F, -1.8816F, -0.5834F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 206 */         PartPose.m_171423_(0.0F, -1.8459F, 2.4159F, 0.7418F, 0.0F, 0.0F));
/* 207 */     PartDefinition hair4_r4 = hair4.m_171599_("hair4_r4", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.671F, 0.6917F, 0.0715F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 208 */         PartPose.m_171423_(0.0F, -1.8459F, 2.4159F, 0.0436F, 0.0F, 0.0F));
/* 209 */     PartDefinition hair4_r5 = hair4.m_171599_("hair4_r5", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.671F, -3.4366F, -0.058F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 210 */         PartPose.m_171423_(0.0F, -2.7325F, 2.0439F, 1.789F, 0.0F, 0.0F));
/* 211 */     PartDefinition hair4_r6 = hair4.m_171599_("hair4_r6", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.671F, -4.1617F, 1.9972F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 212 */         PartPose.m_171423_(0.0F, -3.5176F, 1.5977F, 2.9671F, 0.0F, 0.0F));
/* 213 */     PartDefinition hair4_r7 = hair4.m_171599_("hair4_r7", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.671F, 2.3559F, 2.51F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 214 */         PartPose.m_171423_(0.0F, -3.9443F, -0.9097F, -1.0472F, 0.0F, 0.0F));
/* 215 */     PartDefinition hair4_r8 = hair4.m_171599_("hair4_r8", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.671F, 1.5712F, 4.5138F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 216 */         PartPose.m_171423_(0.0F, -3.6443F, -0.1097F, -1.8326F, 0.0F, 0.0F));
/* 217 */     PartDefinition hair5 = hair.m_171599_("hair5", CubeListBuilder.m_171558_(), PartPose.m_171423_(-3.7314F, -24.5138F, 4.9141F, -0.1599F, -0.4915F, -0.319F));
/* 218 */     PartDefinition hair5_r9 = hair5.m_171599_("hair5_r9", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, -4.7986F, -1.0799F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 219 */         PartPose.m_171423_(0.0F, 5.3861F, 3.5405F, 0.1309F, 0.0F, 0.0F));
/* 220 */     PartDefinition hair5_r10 = hair5.m_171599_("hair5_r10", CubeListBuilder.m_171558_().m_171514_(4, 41).m_171488_(-0.5F, -0.1933F, -1.047F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 221 */         PartPose.m_171423_(0.0F, 5.3861F, 3.5405F, 0.6109F, 0.0F, 0.0F));
/* 222 */     PartDefinition hair5_r11 = hair5.m_171599_("hair5_r11", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5926F, -1.861F, -0.5699F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 223 */         PartPose.m_171423_(0.0926F, -2.8218F, 1.5934F, 0.7418F, 0.0F, 0.0F));
/* 224 */     PartDefinition hair5_r12 = hair5.m_171599_("hair5_r12", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5926F, 0.6988F, 0.0951F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 225 */         PartPose.m_171423_(0.0926F, -2.8218F, 1.5934F, 0.0436F, 0.0F, 0.0F));
/* 226 */     PartDefinition hair5_r13 = hair5.m_171599_("hair5_r13", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5926F, -3.4146F, -0.0691F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 227 */         PartPose.m_171423_(0.0926F, -3.7084F, 1.2213F, 1.789F, 0.0F, 0.0F));
/* 228 */     PartDefinition hair5_r14 = hair5.m_171599_("hair5_r14", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5926F, -4.1635F, 1.9726F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 229 */         PartPose.m_171423_(0.0926F, -4.4935F, 0.7752F, 2.9671F, 0.0F, 0.0F));
/* 230 */     PartDefinition hair5_r15 = hair5.m_171599_("hair5_r15", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5926F, 2.3383F, 2.5272F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 231 */         PartPose.m_171423_(0.0926F, -4.9202F, -1.7322F, -1.0472F, 0.0F, 0.0F));
/* 232 */     PartDefinition hair5_r16 = hair5.m_171599_("hair5_r16", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5926F, 1.5465F, 4.5135F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 233 */         PartPose.m_171423_(0.0926F, -4.6202F, -0.9322F, -1.8326F, 0.0F, 0.0F));
/* 234 */     PartDefinition hair7 = hair.m_171599_("hair7", CubeListBuilder.m_171558_(), PartPose.m_171423_(3.7314F, -24.5138F, 4.9141F, -0.1599F, 0.4915F, 0.319F));
/* 235 */     PartDefinition hair6_r1 = hair7.m_171599_("hair6_r1", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, -4.7986F, -1.0799F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 236 */         PartPose.m_171423_(0.0F, 5.3861F, 3.5405F, 0.1309F, 0.0F, 0.0F));
/* 237 */     PartDefinition hair6_r2 = hair7.m_171599_("hair6_r2", CubeListBuilder.m_171558_().m_171514_(4, 41).m_171480_().m_171488_(-0.5F, -0.1933F, -1.047F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 238 */         PartPose.m_171423_(0.0F, 5.3861F, 3.5405F, 0.6109F, 0.0F, 0.0F));
/* 239 */     PartDefinition hair6_r3 = hair7.m_171599_("hair6_r3", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.4074F, -1.861F, -0.5699F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 240 */         PartPose.m_171423_(-0.0926F, -2.8218F, 1.5934F, 0.7418F, 0.0F, 0.0F));
/* 241 */     PartDefinition hair6_r4 = hair7.m_171599_("hair6_r4", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.4074F, 0.6988F, 0.0951F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 242 */         PartPose.m_171423_(-0.0926F, -2.8218F, 1.5934F, 0.0436F, 0.0F, 0.0F));
/* 243 */     PartDefinition hair6_r5 = hair7.m_171599_("hair6_r5", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.4074F, -3.4146F, -0.0691F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 244 */         PartPose.m_171423_(-0.0926F, -3.7084F, 1.2213F, 1.789F, 0.0F, 0.0F));
/* 245 */     PartDefinition hair6_r6 = hair7.m_171599_("hair6_r6", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.4074F, -4.1635F, 1.9726F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 246 */         PartPose.m_171423_(-0.0926F, -4.4935F, 0.7752F, 2.9671F, 0.0F, 0.0F));
/* 247 */     PartDefinition hair6_r7 = hair7.m_171599_("hair6_r7", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.4074F, 2.3383F, 2.5272F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 248 */         PartPose.m_171423_(-0.0926F, -4.9202F, -1.7322F, -1.0472F, 0.0F, 0.0F));
/* 249 */     PartDefinition hair6_r8 = hair7.m_171599_("hair6_r8", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.4074F, 1.5465F, 4.5135F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 250 */         PartPose.m_171423_(-0.0926F, -4.6202F, -0.9322F, -1.8326F, 0.0F, 0.0F));
/* 251 */     PartDefinition hair8 = hair.m_171599_("hair8", CubeListBuilder.m_171558_(), PartPose.m_171423_(-1.6755F, -27.3731F, 5.4836F, -0.1745F, -0.2618F, -0.1309F));
/* 252 */     PartDefinition hair8_r1 = hair8.m_171599_("hair8_r1", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, -2.8732F, -1.141F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 253 */         PartPose.m_171423_(0.0F, 3.2623F, 4.1054F, 0.3491F, 0.0F, 0.0F));
/* 254 */     PartDefinition hair8_r2 = hair8.m_171599_("hair8_r2", CubeListBuilder.m_171558_().m_171514_(4, 41).m_171488_(-0.5F, 1.4864F, -1.9902F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 255 */         PartPose.m_171423_(0.0F, 3.2623F, 4.1054F, 0.829F, 0.0F, 0.0F));
/* 256 */     PartDefinition hair8_r3 = hair8.m_171599_("hair8_r3", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.3739F, -1.9479F, -0.6866F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 257 */         PartPose.m_171423_(-0.1261F, -2.7433F, 1.2939F, 0.7418F, 0.0F, 0.0F));
/* 258 */     PartDefinition hair8_r4 = hair8.m_171599_("hair8_r4", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.5F, -5.6628F, -1.3851F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 259 */         PartPose.m_171423_(0.0F, 3.2623F, 4.1054F, 0.2618F, 0.0F, 0.0F));
/* 260 */     PartDefinition hair8_r5 = hair8.m_171599_("hair8_r5", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.3739F, -3.5591F, -0.0521F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 261 */         PartPose.m_171423_(-0.1261F, -3.6299F, 0.9218F, 1.789F, 0.0F, 0.0F));
/* 262 */     PartDefinition hair8_r6 = hair8.m_171599_("hair8_r6", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.3739F, -4.2032F, 2.1126F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 263 */         PartPose.m_171423_(-0.1261F, -4.415F, 0.4757F, 2.9671F, 0.0F, 0.0F));
/* 264 */     PartDefinition hair8_r7 = hair8.m_171599_("hair8_r7", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.3739F, 2.471F, 2.4676F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.09F)), 
/* 265 */         PartPose.m_171423_(-0.1261F, -4.8418F, -2.0317F, -1.0472F, 0.0F, 0.0F));
/* 266 */     PartDefinition hair8_r8 = hair8.m_171599_("hair8_r8", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171488_(-0.3739F, 1.6826F, 4.5652F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 267 */         PartPose.m_171423_(-0.1261F, -4.5418F, -1.2317F, -1.8326F, 0.0F, 0.0F));
/* 268 */     PartDefinition hair6 = hair.m_171599_("hair6", CubeListBuilder.m_171558_(), PartPose.m_171423_(1.6755F, -27.3731F, 5.4836F, -0.1745F, 0.2618F, 0.1309F));
/* 269 */     PartDefinition hair9_r1 = hair6.m_171599_("hair9_r1", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, -2.8732F, -1.141F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 270 */         PartPose.m_171423_(0.0F, 3.2623F, 4.1054F, 0.3491F, 0.0F, 0.0F));
/* 271 */     PartDefinition hair9_r2 = hair6.m_171599_("hair9_r2", CubeListBuilder.m_171558_().m_171514_(4, 41).m_171480_().m_171488_(-0.5F, 1.4864F, -1.9902F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 272 */         PartPose.m_171423_(0.0F, 3.2623F, 4.1054F, 0.829F, 0.0F, 0.0F));
/* 273 */     PartDefinition hair9_r3 = hair6.m_171599_("hair9_r3", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.6261F, -1.9479F, -0.6866F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 274 */         PartPose.m_171423_(0.1261F, -2.7433F, 1.2939F, 0.7418F, 0.0F, 0.0F));
/* 275 */     PartDefinition hair9_r4 = hair6.m_171599_("hair9_r4", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.5F, -5.6628F, -1.3851F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 276 */         PartPose.m_171423_(0.0F, 3.2623F, 4.1054F, 0.2618F, 0.0F, 0.0F));
/* 277 */     PartDefinition hair9_r5 = hair6.m_171599_("hair9_r5", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.6261F, -3.5591F, -0.0521F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 278 */         PartPose.m_171423_(0.1261F, -3.6299F, 0.9218F, 1.789F, 0.0F, 0.0F));
/* 279 */     PartDefinition hair9_r6 = hair6.m_171599_("hair9_r6", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.6261F, -4.2032F, 2.1126F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 280 */         PartPose.m_171423_(0.1261F, -4.415F, 0.4757F, 2.9671F, 0.0F, 0.0F));
/* 281 */     PartDefinition hair9_r7 = hair6.m_171599_("hair9_r7", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.6261F, 2.471F, 2.4676F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.09F)).m_171555_(false), 
/* 282 */         PartPose.m_171423_(0.1261F, -4.8418F, -2.0317F, -1.0472F, 0.0F, 0.0F));
/* 283 */     PartDefinition hair9_r8 = hair6.m_171599_("hair9_r8", CubeListBuilder.m_171558_().m_171514_(0, 41).m_171480_().m_171488_(-0.6261F, 1.6826F, 4.5652F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 284 */         PartPose.m_171423_(0.1261F, -4.5418F, -1.2317F, -1.8326F, 0.0F, 0.0F));
/* 285 */     PartDefinition body = partdefinition.m_171599_("body", 
/* 286 */         CubeListBuilder.m_171558_().m_171514_(20, 39).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(42, 15).m_171488_(-3.0F, 8.2129F, 1.8677F, 6.0F, 4.0F, 5.0F, new CubeDeformation(-0.05F)), 
/* 287 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 288 */     PartDefinition body_r1 = body.m_171599_("body_r1", 
/* 289 */         CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(-0.5F, -3.284F, -2.15F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(0, 20).m_171488_(-4.5F, -3.984F, -1.75F, 9.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 290 */         PartPose.m_171423_(0.0F, 6.0988F, 1.7745F, 0.5236F, 0.0F, 0.0F));
/* 291 */     PartDefinition body_r2 = body.m_171599_("body_r2", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(0.3627F, -2.5755F, -2.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F)), 
/* 292 */         PartPose.m_171423_(-2.3F, 2.7896F, -0.1938F, -0.0503F, -0.5214F, 1.6715F));
/* 293 */     PartDefinition body_r3 = body.m_171599_("body_r3", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(0.3627F, -2.5755F, -2.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F)), 
/* 294 */         PartPose.m_171423_(-2.3F, 4.8681F, 1.0062F, -0.0503F, -0.5214F, 1.6715F));
/* 295 */     PartDefinition body_r4 = body.m_171599_("body_r4", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171480_().m_171488_(-1.3627F, -2.5755F, -2.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 296 */         PartPose.m_171423_(2.3F, 4.8681F, 1.0062F, -0.0503F, 0.5214F, -1.6715F));
/* 297 */     PartDefinition body_r5 = body.m_171599_("body_r5", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(0.3627F, -2.5755F, -2.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F)), 
/* 298 */         PartPose.m_171423_(-2.3F, 3.8288F, 0.4062F, -0.0503F, -0.5214F, 1.6715F));
/* 299 */     PartDefinition body_r6 = body.m_171599_("body_r6", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171488_(0.3627F, -2.5755F, -2.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F)), 
/* 300 */         PartPose.m_171423_(-2.3F, 5.9073F, 1.6062F, -0.0503F, -0.5214F, 1.6715F));
/* 301 */     PartDefinition body_r7 = body.m_171599_("body_r7", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171480_().m_171488_(-1.3627F, -2.5755F, -2.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 302 */         PartPose.m_171423_(2.3F, 5.9073F, 1.6062F, -0.0503F, 0.5214F, -1.6715F));
/* 303 */     PartDefinition body_r8 = body.m_171599_("body_r8", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171480_().m_171488_(-1.3627F, -2.5755F, -2.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 304 */         PartPose.m_171423_(2.3F, 3.8288F, 0.4062F, -0.0503F, 0.5214F, -1.6715F));
/* 305 */     PartDefinition body_r9 = body.m_171599_("body_r9", CubeListBuilder.m_171558_().m_171514_(56, 0).m_171480_().m_171488_(-1.3627F, -2.5755F, -2.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 306 */         PartPose.m_171423_(2.3F, 2.7896F, -0.1938F, -0.0503F, 0.5214F, -1.6715F));
/* 307 */     PartDefinition body_r10 = body.m_171599_("body_r10", CubeListBuilder.m_171558_().m_171514_(0, 8).m_171480_().m_171488_(-0.9427F, 1.5116F, -3.35F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 308 */         PartPose.m_171423_(0.0F, 0.0115F, 0.7295F, 0.281F, -0.4478F, 0.9828F));
/* 309 */     PartDefinition body_r11 = body.m_171599_("body_r11", CubeListBuilder.m_171558_().m_171514_(0, 8).m_171488_(-2.0573F, 1.5116F, -3.35F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 310 */         PartPose.m_171423_(0.0F, 0.0115F, 0.7295F, 0.281F, 0.4478F, -0.9828F));
/* 311 */     PartDefinition body_r12 = body.m_171599_("body_r12", CubeListBuilder.m_171558_().m_171514_(18, 0).m_171488_(-2.0F, -1.0252F, -1.4448F, 4.0F, 2.0F, 3.0F, new CubeDeformation(-0.25F)), 
/* 312 */         PartPose.m_171423_(0.0F, 0.0115F, 0.7295F, 0.9163F, 0.0F, 0.0F));
/* 313 */     PartDefinition body_r13 = body.m_171599_("body_r13", CubeListBuilder.m_171558_().m_171514_(18, 0).m_171488_(-2.0F, 0.0397F, -1.402F, 4.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 314 */         PartPose.m_171423_(0.0F, -0.2437F, -0.2933F, 0.3491F, 0.0F, 0.0F));
/* 315 */     PartDefinition body_r14 = body.m_171599_("body_r14", CubeListBuilder.m_171558_().m_171514_(40, 24).m_171488_(-3.5F, -2.0F, -2.2F, 7.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), 
/* 316 */         PartPose.m_171423_(0.0F, 8.1992F, 3.9687F, 0.2618F, 0.0F, 0.0F));
/* 317 */     PartDefinition body_r15 = body.m_171599_("body_r15", CubeListBuilder.m_171558_().m_171514_(17, 8).m_171488_(-3.0F, -1.8396F, -11.3423F, 6.0F, 4.0F, 4.0F, new CubeDeformation(-0.15F)), 
/* 318 */         PartPose.m_171423_(0.0F, 17.3534F, 11.8996F, -0.5236F, 0.0F, 0.0F));
/* 319 */     PartDefinition body_r16 = body.m_171599_("body_r16", CubeListBuilder.m_171558_().m_171514_(17, 8).m_171488_(-2.5F, -2.6915F, -11.5675F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.15F)), 
/* 320 */         PartPose.m_171423_(0.0F, 18.9032F, 11.5998F, -0.2618F, 0.0F, 0.0F));
/* 321 */     PartDefinition body_r17 = body.m_171599_("body_r17", CubeListBuilder.m_171558_().m_171514_(17, 8).m_171488_(-2.0F, -7.3536F, -8.9439F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.15F)), 
/* 322 */         PartPose.m_171423_(0.0F, 18.9032F, 11.5998F, 0.5236F, 0.0F, 0.0F));
/* 323 */     PartDefinition body_r18 = body.m_171599_("body_r18", CubeListBuilder.m_171558_().m_171514_(17, 8).m_171488_(-1.5F, -5.9614F, -6.8155F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 324 */         PartPose.m_171423_(0.0F, 18.9032F, 11.5998F, 0.9599F, 0.0F, 0.0F));
/* 325 */     PartDefinition body_r19 = body.m_171599_("body_r19", CubeListBuilder.m_171558_().m_171514_(17, 8).m_171488_(-1.5F, -3.9997F, -5.877F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.15F)), 
/* 326 */         PartPose.m_171423_(0.0F, 18.9032F, 11.5998F, 1.3963F, 0.0F, 0.0F));
/* 327 */     PartDefinition body_r20 = body.m_171599_("body_r20", CubeListBuilder.m_171558_().m_171514_(17, 8).m_171488_(-1.0F, -2.1463F, -5.3026F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 328 */         PartPose.m_171423_(0.0F, 18.9032F, 11.5998F, 1.9199F, 0.0F, 0.0F));
/* 329 */     PartDefinition body_r21 = body.m_171599_("body_r21", CubeListBuilder.m_171558_().m_171514_(17, 8).m_171488_(-1.0F, -0.3852F, -6.1995F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 330 */         PartPose.m_171423_(0.0F, 18.9032F, 11.5998F, 2.4435F, 0.0F, 0.0F));
/* 331 */     PartDefinition body_r22 = body.m_171599_("body_r22", CubeListBuilder.m_171558_().m_171514_(17, 8).m_171488_(-1.0F, 5.4343F, -4.1477F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.3F)), 
/* 332 */         PartPose.m_171423_(0.0F, 18.9032F, 11.5998F, 2.0508F, 0.0F, 0.0F));
/* 333 */     PartDefinition body_r23 = body.m_171599_("body_r23", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.0F, -0.0064F, -3.35F, 4.0F, 3.0F, 5.0F, new CubeDeformation(-0.15F)), 
/* 334 */         PartPose.m_171423_(0.0F, 0.0115F, 0.7295F, 0.5236F, 0.0F, 0.0F));
/* 335 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_().m_171514_(22, 37).m_171488_(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(-5.0F, 2.0F, 0.0F));
/* 336 */     PartDefinition right_arm_r1 = right_arm.m_171599_("right_arm_r1", 
/* 337 */         CubeListBuilder.m_171558_().m_171514_(33, 0).m_171488_(-3.5651F, -6.8086F, 4.373F, 2.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171514_(33, 0).m_171488_(-2.7651F, -6.8086F, 4.373F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 338 */         PartPose.m_171423_(-1.4196F, 8.3998F, -1.997F, 0.4401F, 0.045F, 0.256F));
/* 339 */     PartDefinition right_arm2 = right_arm.m_171599_("right_arm2", CubeListBuilder.m_171558_(), PartPose.m_171423_(-1.9063F, 5.0669F, 3.1351F, 0.2706F, -0.2527F, -0.0692F));
/* 340 */     PartDefinition right_arm_r2 = right_arm2.m_171599_("right_arm_r2", CubeListBuilder.m_171558_().m_171514_(33, 0).m_171488_(-1.5634F, -6.9605F, 1.7387F, 3.0F, 8.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 341 */         PartPose.m_171423_(-0.4015F, 1.3305F, -6.0836F, -1.0173F, 0.0625F, 0.2515F));
/* 342 */     PartDefinition right_arm3 = right_arm2.m_171599_("right_arm3", CubeListBuilder.m_171558_(), PartPose.m_171419_(-0.203F, 3.3441F, -4.8736F));
/* 343 */     PartDefinition right_arm_r3 = right_arm3.m_171599_("right_arm_r3", 
/* 344 */         CubeListBuilder.m_171558_().m_171514_(49, 6).m_171488_(-4.8026F, 2.4096F, 3.5504F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171514_(49, 10).m_171488_(-4.8026F, 4.2096F, 3.5504F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), 
/* 345 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -0.8471F, -0.3908F, -0.1819F));
/* 346 */     PartDefinition right_arm_r4 = right_arm3.m_171599_("right_arm_r4", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171488_(-0.8325F, 2.397F, 3.3552F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 347 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -0.8311F, 0.2839F, 0.4233F));
/* 348 */     PartDefinition right_arm_r5 = right_arm3.m_171599_("right_arm_r5", 
/* 349 */         CubeListBuilder.m_171558_().m_171514_(49, 6).m_171488_(-4.7335F, 2.1688F, 3.2153F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171514_(49, 10).m_171488_(-4.7335F, 3.9688F, 3.2153F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), 
/* 350 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -0.981F, -0.432F, -0.1085F));
/* 351 */     PartDefinition right_arm_r6 = right_arm3.m_171599_("right_arm_r6", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171488_(-0.9904F, 2.1821F, 3.0329F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 352 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -0.9628F, 0.3141F, 0.4041F));
/* 353 */     PartDefinition right_arm_r7 = right_arm3.m_171599_("right_arm_r7", 
/* 354 */         CubeListBuilder.m_171558_().m_171514_(49, 6).m_171488_(-4.5381F, 1.8787F, 2.4649F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171514_(49, 10).m_171488_(-4.5381F, 3.6787F, 2.4649F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), 
/* 355 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -1.076F, -0.4467F, -0.0662F));
/* 356 */     PartDefinition right_arm_r8 = right_arm3.m_171599_("right_arm_r8", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171488_(-1.1242F, 1.8242F, 2.2984F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 357 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -1.0505F, 0.3407F, 0.3778F));
/* 358 */     PartDefinition right_arm_r9 = right_arm3.m_171599_("right_arm_r9", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171488_(-0.6068F, 0.9739F, 2.2386F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 359 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -1.2568F, 0.4418F, 0.4764F));
/* 360 */     PartDefinition right_arm_r10 = right_arm3.m_171599_("right_arm_r10", 
/* 361 */         CubeListBuilder.m_171558_().m_171514_(49, 6).m_171488_(-3.5508F, 1.7567F, 2.3974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171514_(49, 10).m_171488_(-3.5508F, 3.5567F, 2.3974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), 
/* 362 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -1.3116F, -0.4184F, 0.2106F));
/* 363 */     PartDefinition right_arm_r11 = right_arm3.m_171599_("right_arm_r11", 
/* 364 */         CubeListBuilder.m_171558_().m_171514_(49, 10).m_171488_(0.901F, 3.0359F, 0.5713F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(49, 6).m_171488_(0.901F, 1.0359F, 0.5713F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 365 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -1.6758F, 0.0571F, 1.5062F));
/* 366 */     PartDefinition right_arm_r12 = right_arm3.m_171599_("right_arm_r12", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171488_(1.0972F, -1.2345F, 0.8572F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)), 
/* 367 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -1.7284F, 0.4455F, 1.2993F));
/* 368 */     PartDefinition right_arm_r13 = right_arm3.m_171599_("right_arm_r13", CubeListBuilder.m_171558_().m_171514_(45, 0).m_171488_(-1.1542F, 0.3272F, 1.6669F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 369 */         PartPose.m_171423_(-0.1986F, -2.0136F, -1.21F, -0.9991F, 0.2473F, 0.3691F));
/* 370 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_().m_171514_(22, 37).m_171480_().m_171488_(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 371 */         PartPose.m_171419_(5.0F, 2.0F, 0.0F));
/* 372 */     PartDefinition left_arm_r1 = left_arm.m_171599_("left_arm_r1", CubeListBuilder.m_171558_().m_171514_(33, 0).m_171480_().m_171488_(1.5651F, -6.8086F, 4.373F, 2.0F, 5.0F, 3.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(33, 0).m_171480_()
/* 373 */         .m_171488_(-0.2349F, -6.8086F, 4.373F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(1.4196F, 8.3998F, -1.997F, 0.4401F, -0.045F, -0.256F));
/* 374 */     PartDefinition left_arm2 = left_arm.m_171599_("left_arm2", CubeListBuilder.m_171558_(), PartPose.m_171423_(1.9063F, 5.0669F, 3.1351F, 0.2706F, 0.2527F, 0.0692F));
/* 375 */     PartDefinition left_arm_r2 = left_arm2.m_171599_("left_arm_r2", CubeListBuilder.m_171558_().m_171514_(33, 0).m_171480_().m_171488_(-1.4366F, -6.9605F, 1.7387F, 3.0F, 8.0F, 3.0F, new CubeDeformation(-0.2F)).m_171555_(false), 
/* 376 */         PartPose.m_171423_(0.4015F, 1.3305F, -6.0836F, -1.0173F, -0.0625F, -0.2515F));
/* 377 */     PartDefinition left_arm3 = left_arm2.m_171599_("left_arm3", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.203F, 3.3441F, -4.8736F));
/* 378 */     PartDefinition left_arm_r3 = left_arm3.m_171599_("left_arm_r3", CubeListBuilder.m_171558_().m_171514_(49, 6).m_171480_().m_171488_(3.8026F, 2.4096F, 3.5504F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(49, 10).m_171480_()
/* 379 */         .m_171488_(3.8026F, 4.2096F, 3.5504F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -0.8471F, 0.3908F, 0.1819F));
/* 380 */     PartDefinition left_arm_r4 = left_arm3.m_171599_("left_arm_r4", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171480_().m_171488_(-0.1675F, 2.397F, 3.3552F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 381 */         PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -0.8311F, -0.2839F, -0.4233F));
/* 382 */     PartDefinition left_arm_r5 = left_arm3.m_171599_("left_arm_r5", CubeListBuilder.m_171558_().m_171514_(49, 6).m_171480_().m_171488_(3.7335F, 2.1688F, 3.2153F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(49, 10).m_171480_()
/* 383 */         .m_171488_(3.7335F, 3.9688F, 3.2153F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -0.981F, 0.432F, 0.1085F));
/* 384 */     PartDefinition left_arm_r6 = left_arm3.m_171599_("left_arm_r6", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171480_().m_171488_(-0.0096F, 2.1821F, 3.0329F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 385 */         PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -0.9628F, -0.3141F, -0.4041F));
/* 386 */     PartDefinition left_arm_r7 = left_arm3.m_171599_("left_arm_r7", CubeListBuilder.m_171558_().m_171514_(49, 6).m_171480_().m_171488_(3.5381F, 1.8787F, 2.4649F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(49, 10).m_171480_()
/* 387 */         .m_171488_(3.5381F, 3.6787F, 2.4649F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -1.076F, 0.4467F, 0.0662F));
/* 388 */     PartDefinition left_arm_r8 = left_arm3.m_171599_("left_arm_r8", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171480_().m_171488_(0.1242F, 1.8242F, 2.2984F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 389 */         PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -1.0505F, -0.3407F, -0.3778F));
/* 390 */     PartDefinition left_arm_r9 = left_arm3.m_171599_("left_arm_r9", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171480_().m_171488_(-0.3932F, 0.9739F, 2.2386F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 391 */         PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -1.2568F, -0.4418F, -0.4764F));
/* 392 */     PartDefinition left_arm_r10 = left_arm3.m_171599_("left_arm_r10", CubeListBuilder.m_171558_().m_171514_(49, 6).m_171480_().m_171488_(2.5508F, 1.7567F, 2.3974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(49, 10).m_171480_()
/* 393 */         .m_171488_(2.5508F, 3.5567F, 2.3974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -1.3116F, 0.4184F, -0.2106F));
/* 394 */     PartDefinition left_arm_r11 = left_arm3.m_171599_("left_arm_r11", CubeListBuilder.m_171558_().m_171514_(49, 10).m_171480_().m_171488_(-1.901F, 3.0359F, 0.5713F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(49, 6).m_171480_()
/* 395 */         .m_171488_(-1.901F, 1.0359F, 0.5713F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -1.6758F, -0.0571F, -1.5062F));
/* 396 */     PartDefinition left_arm_r12 = left_arm3.m_171599_("left_arm_r12", CubeListBuilder.m_171558_().m_171514_(45, 6).m_171480_().m_171488_(-2.0972F, -1.2345F, 0.8572F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 397 */         PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -1.7284F, -0.4455F, -1.2993F));
/* 398 */     PartDefinition left_arm_r13 = left_arm3.m_171599_("left_arm_r13", CubeListBuilder.m_171558_().m_171514_(45, 0).m_171480_().m_171488_(-0.8458F, 0.3272F, 1.6669F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 399 */         PartPose.m_171423_(0.1986F, -2.0136F, -1.21F, -0.9991F, -0.2473F, -0.3691F));
/* 400 */     return LayerDefinition.m_171565_(meshdefinition, 64, 64);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 405 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 406 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 407 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 408 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelrika_armor.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */