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
/*     */ public class Modelself_embodiment_of_perfection<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelself_embodiment_of_perfection"), "main");
/*     */   public final ModelPart bone93;
/*     */   
/*     */   public Modelself_embodiment_of_perfection(ModelPart root) {
/*  28 */     this.bone93 = root.m_171324_("bone93");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition bone93 = partdefinition.m_171599_("bone93", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/*  35 */     PartDefinition bone51 = bone93.m_171599_("bone51", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-22.5F, -1.5F, -0.5F, 30.0F, 9.0F, 38.0F, new CubeDeformation(0.0F)), 
/*  36 */         PartPose.m_171423_(-53.5F, -26.0826F, 15.7591F, 2.3478F, -0.4062F, 0.6195F));
/*  37 */     PartDefinition bone51_r1 = bone51.m_171599_("bone51_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-6.1696F, -0.1813F, -9.2902F, 18.0F, 11.0F, 38.0F, new CubeDeformation(0.0F)), 
/*  38 */         PartPose.m_171423_(-7.6979F, 3.0431F, 44.2235F, -0.5381F, 0.2979F, -0.1944F));
/*  39 */     PartDefinition cube_r109 = bone51.m_171599_("cube_r109", CubeListBuilder.m_171558_(), PartPose.m_171423_(-22.5F, 3.0F, 31.5F, 0.0436F, 0.6545F, 0.0F));
/*  40 */     PartDefinition cube_r109_r3 = cube_r109.m_171599_("cube_r109_r3", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-1.5643F, -0.355F, -14.5627F, 6.0F, 11.0F, 15.0F, new CubeDeformation(0.0F)), 
/*  41 */         PartPose.m_171423_(3.9977F, 0.8758F, 19.0852F, -0.3981F, 0.2401F, -0.4629F));
/*  42 */     PartDefinition cube_r110 = bone51.m_171599_("cube_r110", CubeListBuilder.m_171558_(), PartPose.m_171423_(4.5F, 4.5F, 34.5F, 0.0F, -0.9163F, 0.0F));
/*  43 */     PartDefinition cube_r110_r2 = cube_r110.m_171599_("cube_r110_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-2.1356F, -0.1813F, -14.03F, 6.0F, 11.0F, 12.0F, new CubeDeformation(0.02F)), 
/*  44 */         PartPose.m_171423_(0.2886F, -1.4569F, 15.5966F, -0.3454F, 0.3933F, 0.2717F));
/*  45 */     PartDefinition bone52 = bone51.m_171599_("bone52", CubeListBuilder.m_171558_(), PartPose.m_171419_(9.0F, -1.5F, 18.0F));
/*  46 */     PartDefinition cube_r111 = bone52.m_171599_("cube_r111", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-7.5F, 0.0F, -8.0F, 27.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/*  47 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0436F));
/*  48 */     PartDefinition bone53 = bone51.m_171599_("bone53", CubeListBuilder.m_171558_(), PartPose.m_171419_(-22.5F, 0.0F, 0.0F));
/*  49 */     PartDefinition cube_r112 = bone53.m_171599_("cube_r112", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.5F, -2.0F, -14.0F, 5.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), 
/*  50 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.2182F, 0.0F));
/*  51 */     PartDefinition bone54 = bone53.m_171599_("bone54", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -15.0F));
/*  52 */     PartDefinition cube_r113 = bone54.m_171599_("cube_r113", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.7466F, 1.0429F, -7.0781F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  53 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6545F, 0.2182F, 0.0F));
/*  54 */     PartDefinition bone55 = bone51.m_171599_("bone55", CubeListBuilder.m_171558_(), PartPose.m_171423_(-18.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/*  55 */     PartDefinition cube_r114 = bone55.m_171599_("cube_r114", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(1.5F, -1.5F, -14.0F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/*  56 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/*  57 */     PartDefinition bone56 = bone55.m_171599_("bone56", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, 0.0F, -15.0F));
/*  58 */     PartDefinition cube_r115 = bone56.m_171599_("cube_r115", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-1.5F, 1.1047F, -12.7278F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/*  59 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));
/*  60 */     PartDefinition bone57 = bone51.m_171599_("bone57", CubeListBuilder.m_171558_(), PartPose.m_171423_(-10.5F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/*  61 */     PartDefinition cube_r116 = bone57.m_171599_("cube_r116", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -1.5F, -15.5F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/*  62 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2618F, 0.0F));
/*  63 */     PartDefinition bone58 = bone57.m_171599_("bone58", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, 1.5F, -16.5F));
/*  64 */     PartDefinition cube_r117 = bone58.m_171599_("cube_r117", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.0762F, -0.0073F, -13.3968F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/*  65 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2618F, 0.0F));
/*  66 */     PartDefinition bone59 = bone51.m_171599_("bone59", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  67 */     PartDefinition cube_r118 = bone59.m_171599_("cube_r118", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.3577F, -1.0281F, -11.3237F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/*  68 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2182F, 0.0F));
/*  69 */     PartDefinition bone60 = bone59.m_171599_("bone60", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.5F, 0.0F, -12.0F));
/*  70 */     PartDefinition cube_r119 = bone60.m_171599_("cube_r119", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-4.3671F, 1.2882F, -11.6875F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/*  71 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, -0.2182F, 0.0F));
/*  72 */     PartDefinition bone82 = bone93.m_171599_("bone82", 
/*  73 */         CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(11.8333F, -30.1667F, 17.3333F, 30.0F, 9.0F, 37.0F, new CubeDeformation(0.0F)).m_171514_(118, 103).m_171488_(17.8333F, -30.1667F, 53.3333F, 18.0F, 9.0F, 20.0F, new CubeDeformation(-0.1F)), 
/*  74 */         PartPose.m_171423_(16.6667F, -125.2922F, 53.0355F, 2.0083F, -0.0262F, 3.0584F));
/*  75 */     PartDefinition cube_r32 = bone82.m_171599_("cube_r32", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -3.8862F, 3.6043F, 6.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), 
/*  76 */         PartPose.m_171423_(11.8333F, -25.6667F, 49.3333F, 0.0436F, 0.6545F, 0.0F));
/*  77 */     PartDefinition cube_r33 = bone82.m_171599_("cube_r33", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-8.0F, -6.0F, 1.0F, 11.0F, 9.0F, 15.0F, new CubeDeformation(-0.07F)), 
/*  78 */         PartPose.m_171423_(38.8333F, -24.1667F, 52.3333F, 0.0F, -0.9163F, 0.0F));
/*  79 */     PartDefinition bone83 = bone82.m_171599_("bone83", CubeListBuilder.m_171558_(), PartPose.m_171419_(43.3333F, -30.1667F, 35.8333F));
/*  80 */     PartDefinition cube_r34 = bone83.m_171599_("cube_r34", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-7.5F, 0.9F, -8.0F, 27.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/*  81 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0436F));
/*  82 */     PartDefinition bone84 = bone82.m_171599_("bone84", CubeListBuilder.m_171558_(), PartPose.m_171419_(11.8333F, -28.6667F, 17.8333F));
/*  83 */     PartDefinition cube_r35 = bone84.m_171599_("cube_r35", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.5F, -1.0F, -14.0F, 5.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), 
/*  84 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.2182F, 0.0F));
/*  85 */     PartDefinition bone85 = bone84.m_171599_("bone85", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -15.0F));
/*  86 */     PartDefinition cube_r36 = bone85.m_171599_("cube_r36", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.7466F, 1.0429F, -7.0781F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/*  87 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6545F, 0.2182F, 0.0F));
/*  88 */     PartDefinition bone86 = bone82.m_171599_("bone86", CubeListBuilder.m_171558_(), PartPose.m_171423_(16.3333F, -28.6667F, 17.8333F, 0.0873F, 0.0F, 0.0F));
/*  89 */     PartDefinition cube_r37 = bone86.m_171599_("cube_r37", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(1.5747F, -0.9242F, -13.3124F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/*  90 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/*  91 */     PartDefinition bone87 = bone86.m_171599_("bone87", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, 0.0F, -15.0F));
/*  92 */     PartDefinition cube_r38 = bone87.m_171599_("cube_r38", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-1.4253F, 1.8998F, -12.313F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/*  93 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));
/*  94 */     PartDefinition bone88 = bone82.m_171599_("bone88", CubeListBuilder.m_171558_(), PartPose.m_171423_(23.8333F, -28.6667F, 17.8333F, 0.0873F, 0.0F, 0.0F));
/*  95 */     PartDefinition cube_r39 = bone88.m_171599_("cube_r39", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -1.5F, -15.5F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/*  96 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2618F, 0.0F));
/*  97 */     PartDefinition bone89 = bone88.m_171599_("bone89", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, 1.5F, -16.5F));
/*  98 */     PartDefinition cube_r40 = bone89.m_171599_("cube_r40", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.0762F, -0.0074F, -13.3969F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/*  99 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2618F, 0.0F));
/* 100 */     PartDefinition bone90 = bone82.m_171599_("bone90", CubeListBuilder.m_171558_(), PartPose.m_171419_(34.3333F, -28.6667F, 17.8333F));
/* 101 */     PartDefinition cube_r41 = bone90.m_171599_("cube_r41", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.3578F, -1.0281F, -11.3237F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 102 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2182F, 0.0F));
/* 103 */     PartDefinition bone91 = bone90.m_171599_("bone91", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.5F, 0.0F, -12.0F));
/* 104 */     PartDefinition cube_r42 = bone91.m_171599_("cube_r42", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-4.3671F, 1.2882F, -11.6875F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 105 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, -0.2182F, 0.0F));
/* 106 */     PartDefinition bone62 = bone93.m_171599_("bone62", CubeListBuilder.m_171558_(), PartPose.m_171423_(16.6667F, -201.2922F, 53.0354F, 2.0083F, -0.0262F, 3.0584F));
/* 107 */     PartDefinition bone43_r1 = bone62.m_171599_("bone43_r1", 
/* 108 */         CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(43.7357F, 8.473F, -57.655F, 18.0F, 9.0F, 20.0F, new CubeDeformation(0.02F)).m_171514_(118, 103).m_171488_(37.7357F, 8.473F, -93.655F, 30.0F, 9.0F, 37.0F, new CubeDeformation(0.0F)), 
/* 109 */         PartPose.m_171423_(-22.9386F, 32.557F, 108.349F, -0.8658F, -0.8236F, 0.5414F));
/* 110 */     PartDefinition bone42_r1 = bone62.m_171599_("bone42_r1", 
/* 111 */         CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-116.517F, 23.2067F, 2.0775F, 18.0F, 9.0F, 20.0F, new CubeDeformation(0.1F)).m_171514_(118, 103).m_171488_(-122.517F, 23.2067F, -33.9225F, 30.0F, 9.0F, 37.0F, new CubeDeformation(0.0F)), 
/* 112 */         PartPose.m_171423_(27.4103F, -24.3526F, 22.8371F, -0.8565F, 1.207F, -0.8789F));
/* 113 */     PartDefinition cube_r21 = bone62.m_171599_("cube_r21", CubeListBuilder.m_171558_(), PartPose.m_171423_(11.8333F, -25.6667F, 49.3333F, 0.0436F, 0.6545F, 0.0F));
/* 114 */     PartDefinition cube_r100_r1 = cube_r21.m_171599_("cube_r100_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(67.471F, 7.9438F, -22.8785F, 6.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 115 */         PartPose.m_171423_(-63.5129F, 59.2864F, 23.0902F, -0.6438F, -0.9696F, 0.1164F));
/* 116 */     PartDefinition cube_r99_r1 = cube_r21.m_171599_("cube_r99_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-96.0288F, 20.4769F, -73.64F, 6.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 117 */         PartPose.m_171423_(28.488F, 0.8099F, -11.5845F, -0.6717F, 1.2251F, -0.8986F));
/* 118 */     PartDefinition cube_r22 = bone62.m_171599_("cube_r22", CubeListBuilder.m_171558_(), PartPose.m_171423_(38.8333F, -24.1667F, 52.3333F, 0.0F, -0.9163F, 0.0F));
/* 119 */     PartDefinition cube_r101_r1 = cube_r22.m_171599_("cube_r101_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-10.1257F, 8.473F, -88.1652F, 6.0F, 9.0F, 15.0F, new CubeDeformation(-0.01F)), 
/* 120 */         PartPose.m_171423_(6.836F, 56.7237F, 83.1071F, -0.6533F, -0.7849F, 0.8611F));
/* 121 */     PartDefinition cube_r100_r2 = cube_r22.m_171599_("cube_r100_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-60.2921F, 23.2067F, 75.5348F, 6.0F, 9.0F, 15.0F, new CubeDeformation(-0.1F)), 
/* 122 */         PartPose.m_171423_(-30.3548F, -0.186F, -8.8936F, -0.7745F, 1.2711F, -0.5662F));
/* 123 */     PartDefinition bone63 = bone62.m_171599_("bone63", CubeListBuilder.m_171558_(), PartPose.m_171419_(43.3333F, -30.1667F, 35.8333F));
/* 124 */     PartDefinition cube_r23 = bone63.m_171599_("cube_r23", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0436F));
/* 125 */     PartDefinition cube_r102_r1 = cube_r23.m_171599_("cube_r102_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(94.7708F, 5.4473F, -3.0349F, 27.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 126 */         PartPose.m_171423_(-96.3511F, 65.5526F, -2.016F, -0.4364F, -0.9842F, -0.1943F));
/* 127 */     PartDefinition cube_r101_r2 = cube_r23.m_171599_("cube_r101_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-53.4817F, 27.1518F, -86.797F, 27.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 128 */         PartPose.m_171423_(-0.1061F, 6.5025F, -20.3458F, -0.3258F, 1.3171F, -0.549F));
/* 129 */     PartDefinition bone64 = bone62.m_171599_("bone64", CubeListBuilder.m_171558_(), PartPose.m_171419_(11.8333F, -28.6667F, 17.8333F));
/* 130 */     PartDefinition cube_r24 = bone64.m_171599_("cube_r24", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.2182F, 0.0F));
/* 131 */     PartDefinition cube_r103_r1 = cube_r24.m_171599_("cube_r103_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(56.5065F, -5.5499F, -97.2518F, 5.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), 
/* 132 */         PartPose.m_171423_(-53.5416F, 74.3294F, 68.9851F, -0.8848F, -0.791F, 0.5759F));
/* 133 */     PartDefinition cube_r102_r2 = cube_r24.m_171599_("cube_r102_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-112.8769F, 13.0619F, -76.5428F, 5.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), 
/* 134 */         PartPose.m_171423_(14.1245F, 5.6821F, 7.3827F, -0.8607F, 1.0686F, -1.0977F));
/* 135 */     PartDefinition bone65 = bone64.m_171599_("bone65", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -15.0F));
/* 136 */     PartDefinition cube_r25 = bone65.m_171599_("cube_r25", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6545F, 0.2182F, 0.0F));
/* 137 */     PartDefinition cube_r104_r1 = cube_r25.m_171599_("cube_r104_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(56.5069F, -50.3516F, -90.4391F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 138 */         PartPose.m_171423_(-56.7887F, 106.7006F, 38.4838F, -0.8544F, -0.4711F, 0.8476F));
/* 139 */     PartDefinition cube_r103_r2 = cube_r25.m_171599_("cube_r103_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-112.8764F, -24.2801F, -80.6648F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 140 */         PartPose.m_171423_(10.8774F, 17.3641F, 15.5427F, -0.6419F, 0.6182F, -1.2983F));
/* 141 */     PartDefinition bone66 = bone62.m_171599_("bone66", CubeListBuilder.m_171558_(), PartPose.m_171423_(16.3333F, -28.6667F, 17.8333F, 0.0873F, 0.0F, 0.0F));
/* 142 */     PartDefinition cube_r26 = bone66.m_171599_("cube_r26", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/* 143 */     PartDefinition cube_r105_r1 = cube_r26.m_171599_("cube_r105_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(43.7357F, -15.9771F, -106.562F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 144 */         PartPose.m_171423_(-39.2719F, 82.5647F, 71.5855F, -0.89F, -0.6662F, 0.7366F));
/* 145 */     PartDefinition cube_r104_r2 = cube_r26.m_171599_("cube_r104_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-116.517F, 13.7145F, -52.6783F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 146 */         PartPose.m_171423_(11.077F, 5.4621F, 3.7167F, -0.8968F, 0.9823F, -1.1494F));
/* 147 */     PartDefinition bone67 = bone66.m_171599_("bone67", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, 0.0F, -15.0F));
/* 148 */     PartDefinition cube_r27 = bone67.m_171599_("cube_r27", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));
/* 149 */     PartDefinition cube_r106_r1 = cube_r27.m_171599_("cube_r106_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(43.7357F, -55.7515F, -105.3549F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 150 */         PartPose.m_171423_(-42.2719F, 111.7336F, 47.1912F, -0.8072F, -0.3777F, 0.8937F));
/* 151 */     PartDefinition cube_r105_r2 = cube_r27.m_171599_("cube_r105_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-116.517F, -7.6996F, -66.9353F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 152 */         PartPose.m_171423_(8.077F, 14.5277F, 13.9947F, -0.6965F, 0.6121F, -1.2897F));
/* 153 */     PartDefinition bone68 = bone62.m_171599_("bone68", CubeListBuilder.m_171558_(), PartPose.m_171423_(23.8333F, -28.6667F, 17.8333F, 0.0873F, 0.0F, 0.0F));
/* 154 */     PartDefinition cube_r28 = bone68.m_171599_("cube_r28", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2618F, 0.0F));
/* 155 */     PartDefinition cube_r107_r1 = cube_r28.m_171599_("cube_r107_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(23.7974F, -17.6579F, -117.5958F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 156 */         PartPose.m_171423_(-23.2218F, 84.1646F, 80.6604F, -0.83F, -0.6175F, 0.8364F));
/* 157 */     PartDefinition cube_r106_r2 = cube_r28.m_171599_("cube_r106_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-115.9262F, 18.8903F, -24.8191F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 158 */         PartPose.m_171423_(4.6479F, 5.2741F, 2.6503F, -0.9682F, 0.9737F, -1.1228F));
/* 159 */     PartDefinition bone69 = bone68.m_171599_("bone69", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, 1.5F, -16.5F));
/* 160 */     PartDefinition cube_r29 = bone69.m_171599_("cube_r29", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2618F, 0.0F));
/* 161 */     PartDefinition cube_r108_r1 = cube_r29.m_171599_("cube_r108_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(23.7974F, -43.0421F, -125.9487F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 162 */         PartPose.m_171423_(-23.2979F, 104.7887F, 76.9031F, -0.7735F, -0.4492F, 0.919F));
/* 163 */     PartDefinition cube_r107_r2 = cube_r29.m_171599_("cube_r107_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-115.9263F, 12.7231F, -43.2835F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 164 */         PartPose.m_171423_(4.5718F, 10.8818F, 17.8204F, -0.8812F, 0.7721F, -1.2239F));
/* 165 */     PartDefinition bone70 = bone62.m_171599_("bone70", CubeListBuilder.m_171558_(), PartPose.m_171419_(34.3333F, -28.6667F, 17.8333F));
/* 166 */     PartDefinition cube_r30 = bone70.m_171599_("cube_r30", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2182F, 0.0F));
/* 167 */     PartDefinition cube_r109_r1 = cube_r30.m_171599_("cube_r109_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(38.9997F, -9.26F, -115.4615F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 168 */         PartPose.m_171423_(-36.3197F, 77.7887F, 88.6075F, -0.8633F, -0.6704F, 0.7715F));
/* 169 */     PartDefinition cube_r108_r2 = cube_r30.m_171599_("cube_r108_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-104.5228F, 21.3973F, -26.4255F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 170 */         PartPose.m_171423_(-5.6757F, 5.3568F, 5.5378F, -0.9496F, 1.065F, -1.0636F));
/* 171 */     PartDefinition bone71 = bone70.m_171599_("bone71", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.5F, 0.0F, -12.0F));
/* 172 */     PartDefinition cube_r31 = bone71.m_171599_("cube_r31", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, -0.2182F, 0.0F));
/* 173 */     PartDefinition cube_r110_r1 = cube_r31.m_171599_("cube_r110_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(38.9993F, -53.3357F, -115.9982F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 174 */         PartPose.m_171423_(-41.0442F, 112.9427F, 63.3443F, -0.7697F, -0.3736F, 0.9232F));
/* 175 */     PartDefinition cube_r109_r2 = cube_r31.m_171599_("cube_r109_r2", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-104.5232F, 9.0606F, -45.4718F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 176 */         PartPose.m_171423_(-10.4002F, 14.235F, 14.3165F, -0.8029F, 0.7025F, -1.2574F));
/* 177 */     PartDefinition bone41 = bone93.m_171599_("bone41", 
/* 178 */         CubeListBuilder.m_171558_().m_171514_(107, 102).m_171488_(-22.5F, -1.5F, -0.5F, 30.0F, 9.0F, 38.0F, new CubeDeformation(0.0F)).m_171514_(118, 103).m_171488_(-16.5F, -1.5F, 35.5F, 18.0F, 10.0F, 38.0F, new CubeDeformation(0.0F)), 
/* 179 */         PartPose.m_171423_(59.0F, -36.9944F, 20.9242F, 2.1094F, 0.7326F, -0.6648F));
/* 180 */     PartDefinition cube_r98 = bone41.m_171599_("cube_r98", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -3.8862F, 3.6043F, 6.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 181 */         PartPose.m_171423_(-22.5F, 3.0F, 31.5F, 0.0436F, 0.6545F, 0.0F));
/* 182 */     PartDefinition cube_r99 = bone41.m_171599_("cube_r99", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.0F, -6.0F, 1.0F, 6.0F, 9.0F, 15.0F, new CubeDeformation(-0.1F)), 
/* 183 */         PartPose.m_171423_(4.5F, 4.5F, 34.5F, 0.0F, -0.9163F, 0.0F));
/* 184 */     PartDefinition bone42 = bone41.m_171599_("bone42", CubeListBuilder.m_171558_(), PartPose.m_171419_(9.0F, -1.5F, 18.0F));
/* 185 */     PartDefinition cube_r100 = bone42.m_171599_("cube_r100", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-7.5F, 0.0F, -8.0F, 27.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 186 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0436F));
/* 187 */     PartDefinition bone43 = bone41.m_171599_("bone43", CubeListBuilder.m_171558_(), PartPose.m_171419_(-22.5F, 0.0F, 0.0F));
/* 188 */     PartDefinition cube_r101 = bone43.m_171599_("cube_r101", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.5F, -2.0F, -14.0F, 5.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 189 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.2182F, 0.0F));
/* 190 */     PartDefinition bone44 = bone43.m_171599_("bone44", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -15.0F));
/* 191 */     PartDefinition cube_r102 = bone44.m_171599_("cube_r102", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.7466F, 1.0429F, -7.0781F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 192 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6545F, 0.2182F, 0.0F));
/* 193 */     PartDefinition bone45 = bone41.m_171599_("bone45", CubeListBuilder.m_171558_(), PartPose.m_171423_(-18.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/* 194 */     PartDefinition cube_r103 = bone45.m_171599_("cube_r103", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(1.5F, -1.5F, -14.0F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 195 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/* 196 */     PartDefinition bone46 = bone45.m_171599_("bone46", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, 0.0F, -15.0F));
/* 197 */     PartDefinition cube_r104 = bone46.m_171599_("cube_r104", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-1.5F, 1.1047F, -12.7278F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 198 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));
/* 199 */     PartDefinition bone47 = bone41.m_171599_("bone47", CubeListBuilder.m_171558_(), PartPose.m_171423_(-10.5F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/* 200 */     PartDefinition cube_r105 = bone47.m_171599_("cube_r105", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -1.5F, -15.5F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 201 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2618F, 0.0F));
/* 202 */     PartDefinition bone48 = bone47.m_171599_("bone48", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, 1.5F, -16.5F));
/* 203 */     PartDefinition cube_r106 = bone48.m_171599_("cube_r106", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.0762F, -0.0074F, -13.3968F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 204 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2618F, 0.0F));
/* 205 */     PartDefinition bone49 = bone41.m_171599_("bone49", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 206 */     PartDefinition cube_r107 = bone49.m_171599_("cube_r107", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.3578F, -1.0281F, -11.3237F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 207 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2182F, 0.0F));
/* 208 */     PartDefinition bone50 = bone49.m_171599_("bone50", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.5F, 0.0F, -12.0F));
/* 209 */     PartDefinition cube_r108 = bone50.m_171599_("cube_r108", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-4.3671F, 1.2882F, -11.6874F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 210 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, -0.2182F, 0.0F));
/* 211 */     PartDefinition bone31 = bone93.m_171599_("bone31", 
/* 212 */         CubeListBuilder.m_171558_().m_171514_(91, 96).m_171488_(-22.5F, -1.5F, -0.5F, 30.0F, 9.0F, 38.0F, new CubeDeformation(0.01F)).m_171514_(118, 103).m_171488_(-16.5F, -1.5F, 35.5F, 18.0F, 9.0F, 38.0F, new CubeDeformation(0.1F)), 
/* 213 */         PartPose.m_171423_(-46.5F, -98.0142F, -60.3927F, -0.9447F, 0.2896F, -0.6977F));
/* 214 */     PartDefinition cube_r87 = bone31.m_171599_("cube_r87", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -3.8862F, 3.6043F, 6.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 215 */         PartPose.m_171423_(-22.5F, 3.0F, 31.5F, 0.0436F, 0.6545F, 0.0F));
/* 216 */     PartDefinition cube_r88 = bone31.m_171599_("cube_r88", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.0F, -6.0F, 1.0F, 6.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 217 */         PartPose.m_171423_(4.5F, 4.5F, 34.5F, 0.0F, -0.9163F, 0.0F));
/* 218 */     PartDefinition bone32 = bone31.m_171599_("bone32", CubeListBuilder.m_171558_(), PartPose.m_171419_(9.0F, -1.5F, 18.0F));
/* 219 */     PartDefinition cube_r89 = bone32.m_171599_("cube_r89", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-7.5F, 1.1F, -8.0F, 27.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 220 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0436F));
/* 221 */     PartDefinition bone33 = bone31.m_171599_("bone33", CubeListBuilder.m_171558_(), PartPose.m_171419_(-22.5F, 0.0F, 0.0F));
/* 222 */     PartDefinition cube_r90 = bone33.m_171599_("cube_r90", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.5F, -2.0F, -14.0F, 5.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 223 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.2182F, 0.0F));
/* 224 */     PartDefinition bone34 = bone33.m_171599_("bone34", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -15.0F));
/* 225 */     PartDefinition cube_r91 = bone34.m_171599_("cube_r91", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.7466F, 1.043F, -7.0781F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 226 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6545F, 0.2182F, 0.0F));
/* 227 */     PartDefinition bone35 = bone31.m_171599_("bone35", CubeListBuilder.m_171558_(), PartPose.m_171423_(-18.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/* 228 */     PartDefinition cube_r92 = bone35.m_171599_("cube_r92", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(1.5F, -1.5F, -14.0F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 229 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/* 230 */     PartDefinition bone36 = bone35.m_171599_("bone36", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, 0.0F, -15.0F));
/* 231 */     PartDefinition cube_r93 = bone36.m_171599_("cube_r93", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-1.5F, 1.1048F, -12.7278F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 232 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));
/* 233 */     PartDefinition bone37 = bone31.m_171599_("bone37", CubeListBuilder.m_171558_(), PartPose.m_171423_(-10.5F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/* 234 */     PartDefinition cube_r94 = bone37.m_171599_("cube_r94", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -1.5F, -15.5F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 235 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2618F, 0.0F));
/* 236 */     PartDefinition bone38 = bone37.m_171599_("bone38", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, 1.5F, -16.5F));
/* 237 */     PartDefinition cube_r95 = bone38.m_171599_("cube_r95", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.0762F, -0.0074F, -13.3969F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 238 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2618F, 0.0F));
/* 239 */     PartDefinition bone39 = bone31.m_171599_("bone39", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 240 */     PartDefinition cube_r96 = bone39.m_171599_("cube_r96", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.3577F, -1.0281F, -11.3237F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 241 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2182F, 0.0F));
/* 242 */     PartDefinition bone40 = bone39.m_171599_("bone40", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.5F, 0.0F, -12.0F));
/* 243 */     PartDefinition cube_r97 = bone40.m_171599_("cube_r97", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-4.3671F, 1.2882F, -11.6874F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 244 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, -0.2182F, 0.0F));
/* 245 */     PartDefinition bone21 = bone93.m_171599_("bone21", 
/* 246 */         CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-22.5F, -1.5F, -0.5F, 30.0F, 9.0F, 38.0F, new CubeDeformation(0.0F)).m_171514_(118, 103).m_171488_(-16.5F, -1.5F, 35.5F, 18.0F, 9.0F, 38.0F, new CubeDeformation(0.01F)), 
/* 247 */         PartPose.m_171423_(42.0F, -93.7224F, -59.0396F, -0.1385F, -0.4561F, -0.1553F));
/* 248 */     PartDefinition cube_r76 = bone21.m_171599_("cube_r76", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-2.6F, -3.6862F, 3.6043F, 6.0F, 9.0F, 15.0F, new CubeDeformation(-0.01F)), 
/* 249 */         PartPose.m_171423_(-22.5F, 3.0F, 31.5F, 0.0436F, 0.6545F, 0.0F));
/* 250 */     PartDefinition cube_r77 = bone21.m_171599_("cube_r77", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.0F, -6.0F, 1.0F, 6.0F, 9.0F, 15.0F, new CubeDeformation(-0.11F)), 
/* 251 */         PartPose.m_171423_(4.5F, 4.5F, 34.5F, 0.0F, -0.9163F, 0.0F));
/* 252 */     PartDefinition bone22 = bone21.m_171599_("bone22", CubeListBuilder.m_171558_(), PartPose.m_171419_(9.0F, -1.5F, 18.0F));
/* 253 */     PartDefinition cube_r78 = bone22.m_171599_("cube_r78", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-7.5F, 0.0F, -8.0F, 27.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 254 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.4363F, -0.0436F));
/* 255 */     PartDefinition bone23 = bone21.m_171599_("bone23", CubeListBuilder.m_171558_(), PartPose.m_171419_(-22.5F, 0.0F, 0.0F));
/* 256 */     PartDefinition cube_r79 = bone23.m_171599_("cube_r79", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.5F, -2.0F, -14.0F, 5.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 257 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.2182F, 0.0F));
/* 258 */     PartDefinition bone24 = bone23.m_171599_("bone24", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -15.0F));
/* 259 */     PartDefinition cube_r80 = bone24.m_171599_("cube_r80", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.7466F, 1.043F, -7.0781F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 260 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6545F, 0.2182F, 0.0F));
/* 261 */     PartDefinition bone25 = bone21.m_171599_("bone25", CubeListBuilder.m_171558_(), PartPose.m_171423_(-18.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/* 262 */     PartDefinition cube_r81 = bone25.m_171599_("cube_r81", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(1.5F, -1.5F, -14.0F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 263 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/* 264 */     PartDefinition bone26 = bone25.m_171599_("bone26", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, 0.0F, -15.0F));
/* 265 */     PartDefinition cube_r82 = bone26.m_171599_("cube_r82", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-1.5F, 1.1048F, -12.7278F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 266 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));
/* 267 */     PartDefinition bone27 = bone21.m_171599_("bone27", CubeListBuilder.m_171558_(), PartPose.m_171423_(-10.5F, 0.0F, 0.0F, -0.4363F, 0.0F, 0.0F));
/* 268 */     PartDefinition cube_r83 = bone27.m_171599_("cube_r83", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -1.5F, -15.5F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 269 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2618F, 0.0F));
/* 270 */     PartDefinition bone28 = bone27.m_171599_("bone28", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, 1.5F, -16.5F));
/* 271 */     PartDefinition cube_r84 = bone28.m_171599_("cube_r84", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.0762F, -0.0074F, -13.3969F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 272 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2618F, 0.0F));
/* 273 */     PartDefinition bone29 = bone21.m_171599_("bone29", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.5672F, 0.0F, 0.0F));
/* 274 */     PartDefinition cube_r85 = bone29.m_171599_("cube_r85", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.3578F, -1.0281F, -11.3237F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 275 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2182F, 0.0F));
/* 276 */     PartDefinition bone30 = bone29.m_171599_("bone30", CubeListBuilder.m_171558_(), PartPose.m_171423_(7.5F, 0.0F, -12.0F, -0.3491F, 0.0F, 0.0F));
/* 277 */     PartDefinition cube_r86 = bone30.m_171599_("cube_r86", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-4.3671F, 1.2882F, -11.6874F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 278 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, -0.2182F, 0.0F));
/* 279 */     PartDefinition bone11 = bone93.m_171599_("bone11", 
/* 280 */         CubeListBuilder.m_171558_().m_171514_(90, 102).m_171488_(-22.5F, -1.5F, -72.5F, 30.0F, 9.0F, 38.0F, new CubeDeformation(0.0F)).m_171514_(118, 103).m_171488_(-16.5F, -3.5F, -36.5F, 18.0F, 12.0F, 38.0F, new CubeDeformation(0.0F)), 
/* 281 */         PartPose.m_171423_(-9.0F, -62.4391F, 26.3162F, -0.3051F, 0.0131F, -3.1F));
/* 282 */     PartDefinition bone12_r1 = bone11.m_171599_("bone12_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-9.0F, -12.0F, -19.0F, 18.0F, 24.0F, 45.0F, new CubeDeformation(0.0F)), 
/* 283 */         PartPose.m_171423_(-7.9062F, 1.1879F, 12.0655F, 0.2618F, 0.0F, 0.0F));
/* 284 */     PartDefinition cube_r65 = bone11.m_171599_("cube_r65", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -3.8862F, 3.6043F, 6.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 285 */         PartPose.m_171423_(-22.5F, 3.0F, -40.5F, 0.0436F, 0.6545F, 0.0F));
/* 286 */     PartDefinition cube_r66 = bone11.m_171599_("cube_r66", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.0F, -6.0F, 1.0F, 6.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 287 */         PartPose.m_171423_(4.5F, 4.5F, -37.5F, 0.0F, -0.9163F, 0.0F));
/* 288 */     PartDefinition bone12 = bone11.m_171599_("bone12", CubeListBuilder.m_171558_(), PartPose.m_171419_(9.0F, -1.5F, -54.0F));
/* 289 */     PartDefinition cube_r67 = bone12.m_171599_("cube_r67", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-7.5F, 0.0F, -8.0F, 27.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 290 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0436F));
/* 291 */     PartDefinition bone13 = bone11.m_171599_("bone13", CubeListBuilder.m_171558_(), PartPose.m_171419_(-22.5F, 0.0F, -72.0F));
/* 292 */     PartDefinition cube_r68 = bone13.m_171599_("cube_r68", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.5F, -2.0F, -14.0F, 5.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 293 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.2182F, 0.0F));
/* 294 */     PartDefinition bone14 = bone13.m_171599_("bone14", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -15.0F));
/* 295 */     PartDefinition cube_r69 = bone14.m_171599_("cube_r69", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.7466F, 1.0429F, -7.0781F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 296 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6545F, 0.2182F, 0.0F));
/* 297 */     PartDefinition bone15 = bone11.m_171599_("bone15", CubeListBuilder.m_171558_(), PartPose.m_171423_(-18.0F, 0.0F, -72.0F, 0.0873F, 0.0F, 0.0F));
/* 298 */     PartDefinition cube_r70 = bone15.m_171599_("cube_r70", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(1.5F, -1.5F, -14.0F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 299 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/* 300 */     PartDefinition bone16 = bone15.m_171599_("bone16", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, 0.0F, -15.0F));
/* 301 */     PartDefinition cube_r71 = bone16.m_171599_("cube_r71", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-1.5F, 1.1047F, -12.7278F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 302 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));
/* 303 */     PartDefinition bone17 = bone11.m_171599_("bone17", CubeListBuilder.m_171558_(), PartPose.m_171423_(-10.5F, 0.0F, -72.0F, 0.0873F, 0.0F, 0.0F));
/* 304 */     PartDefinition cube_r72 = bone17.m_171599_("cube_r72", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -1.5F, -15.5F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 305 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2618F, 0.0F));
/* 306 */     PartDefinition bone18 = bone17.m_171599_("bone18", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, 1.5F, -16.5F));
/* 307 */     PartDefinition cube_r73 = bone18.m_171599_("cube_r73", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.0762F, -0.0074F, -13.3969F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 308 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2618F, 0.0F));
/* 309 */     PartDefinition bone19 = bone11.m_171599_("bone19", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -72.0F));
/* 310 */     PartDefinition cube_r74 = bone19.m_171599_("cube_r74", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.3577F, -1.0281F, -11.3237F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 311 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2182F, 0.0F));
/* 312 */     PartDefinition bone20 = bone19.m_171599_("bone20", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.5F, 0.0F, -12.0F));
/* 313 */     PartDefinition cube_r75 = bone20.m_171599_("cube_r75", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-4.3671F, 1.2882F, -11.6874F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 314 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, -0.2182F, 0.0F));
/* 315 */     PartDefinition bone72 = bone93.m_171599_("bone72", 
/* 316 */         CubeListBuilder.m_171558_().m_171514_(67, 97).m_171488_(-37.1667F, -39.5F, -72.9167F, 42.0F, 9.0F, 39.0F, new CubeDeformation(0.0F)).m_171514_(78, 99).m_171488_(-27.6667F, -39.5F, -36.9167F, 26.0F, 12.0F, 42.0F, new CubeDeformation(0.1F)), 
/* 317 */         PartPose.m_171423_(-23.3333F, -80.6455F, 15.5133F, -0.6426F, -0.1323F, 2.8622F));
/* 318 */     PartDefinition cube_r54 = bone72.m_171599_("cube_r54", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-6.5F, -3.8862F, 3.6043F, 11.0F, 10.0F, 15.0F, new CubeDeformation(-0.1F)), 
/* 319 */         PartPose.m_171423_(-32.6667F, -35.0F, -40.9167F, 0.0436F, 0.6545F, 0.0F));
/* 320 */     PartDefinition cube_r55 = bone72.m_171599_("cube_r55", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.0F, -6.0F, 1.0F, 6.0F, 10.0F, 15.0F, new CubeDeformation(-0.1F)), 
/* 321 */         PartPose.m_171423_(-5.6667F, -33.5F, -37.9167F, 0.0F, -0.9163F, 0.0F));
/* 322 */     PartDefinition bone73 = bone72.m_171599_("bone73", CubeListBuilder.m_171558_(), PartPose.m_171419_(-1.1667F, -39.5F, -54.4167F));
/* 323 */     PartDefinition cube_r56 = bone73.m_171599_("cube_r56", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-7.5F, 0.0F, 4.0F, 31.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 324 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0436F));
/* 325 */     PartDefinition bone74 = bone72.m_171599_("bone74", CubeListBuilder.m_171558_(), PartPose.m_171419_(-35.6667F, -38.0F, -72.4167F));
/* 326 */     PartDefinition cube_r57 = bone74.m_171599_("cube_r57", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.5F, -2.0F, -14.0F, 8.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 327 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.2182F, 0.0F));
/* 328 */     PartDefinition bone75 = bone74.m_171599_("bone75", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -15.0F));
/* 329 */     PartDefinition cube_r58 = bone75.m_171599_("cube_r58", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.7466F, 1.043F, -19.0781F, 8.0F, 6.0F, 19.0F, new CubeDeformation(0.0F)), 
/* 330 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6545F, 0.2182F, 0.0F));
/* 331 */     PartDefinition bone76 = bone72.m_171599_("bone76", CubeListBuilder.m_171558_(), PartPose.m_171423_(-29.6667F, -38.0F, -72.4167F, 0.0873F, 0.0F, 0.0F));
/* 332 */     PartDefinition cube_r59 = bone76.m_171599_("cube_r59", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.5F, -1.5F, -14.0F, 8.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 333 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/* 334 */     PartDefinition bone77 = bone76.m_171599_("bone77", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, 0.0F, -15.0F));
/* 335 */     PartDefinition cube_r60 = bone77.m_171599_("cube_r60", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.5F, 1.1047F, -21.7278F, 8.0F, 6.0F, 22.0F, new CubeDeformation(0.0F)), 
/* 336 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));
/* 337 */     PartDefinition bone78 = bone72.m_171599_("bone78", CubeListBuilder.m_171558_(), PartPose.m_171423_(-20.6667F, -38.0F, -72.4167F, 0.0873F, 0.0F, 0.0F));
/* 338 */     PartDefinition cube_r61 = bone78.m_171599_("cube_r61", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.0F, -1.5F, -15.5F, 9.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 339 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2618F, 0.0F));
/* 340 */     PartDefinition bone79 = bone78.m_171599_("bone79", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, 1.5F, -16.5F));
/* 341 */     PartDefinition cube_r62 = bone79.m_171599_("cube_r62", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.0762F, -0.0074F, -17.8968F, 9.0F, 6.0F, 19.0F, new CubeDeformation(0.0F)), 
/* 342 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2618F, 0.0F));
/* 343 */     PartDefinition bone80 = bone72.m_171599_("bone80", CubeListBuilder.m_171558_(), PartPose.m_171419_(-10.1667F, -38.0F, -72.4167F));
/* 344 */     PartDefinition cube_r63 = bone80.m_171599_("cube_r63", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.3578F, -1.0281F, -11.3237F, 9.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 345 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2182F, 0.0F));
/* 346 */     PartDefinition bone81 = bone80.m_171599_("bone81", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.5F, 0.0F, -12.0F));
/* 347 */     PartDefinition cube_r64 = bone81.m_171599_("cube_r64", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-4.3671F, 1.2882F, -17.6874F, 9.0F, 6.0F, 19.0F, new CubeDeformation(0.0F)), 
/* 348 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, -0.2182F, 0.0F));
/* 349 */     PartDefinition bone = bone93.m_171599_("bone", 
/* 350 */         CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-22.5F, -1.5F, -0.5F, 30.0F, 9.0F, 38.0F, new CubeDeformation(0.0F)).m_171514_(118, 103).m_171488_(-16.5F, -2.5F, 35.5F, 18.0F, 11.0F, 30.0F, new CubeDeformation(0.0F)), 
/* 351 */         PartPose.m_171423_(-1.5F, -63.68F, -49.5684F, 0.3054F, 0.0F, 0.0F));
/* 352 */     PartDefinition bone_r1 = bone.m_171599_("bone_r1", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-9.0F, -8.1916F, -22.1243F, 18.0F, 11.0F, 39.0F, new CubeDeformation(0.0F)), 
/* 353 */         PartPose.m_171423_(-7.5F, 13.2229F, 82.9267F, -0.3491F, 0.0F, 0.0F));
/* 354 */     PartDefinition cube_r10 = bone.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -4.8862F, 3.6043F, 6.0F, 11.0F, 15.0F, new CubeDeformation(-0.7F)), 
/* 355 */         PartPose.m_171423_(-22.5F, 3.0F, 31.5F, 0.0436F, 0.6545F, 0.0F));
/* 356 */     PartDefinition cube_r11 = bone.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.0F, -7.0F, 1.0F, 6.0F, 11.0F, 15.0F, new CubeDeformation(-0.7F)), 
/* 357 */         PartPose.m_171423_(4.5F, 4.5F, 34.5F, 0.0F, -0.9163F, 0.0F));
/* 358 */     PartDefinition bone6 = bone.m_171599_("bone6", CubeListBuilder.m_171558_(), PartPose.m_171419_(9.0F, -1.5F, 18.0F));
/* 359 */     PartDefinition cube_r12 = bone6.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-7.5F, 0.0F, -8.0F, 27.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), 
/* 360 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0436F));
/* 361 */     PartDefinition bone5 = bone.m_171599_("bone5", CubeListBuilder.m_171558_(), PartPose.m_171419_(-22.5F, 0.0F, 0.0F));
/* 362 */     PartDefinition cube_r13 = bone5.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.5F, -2.0F, -14.0F, 5.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 363 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.2182F, 0.0F));
/* 364 */     PartDefinition bone10 = bone5.m_171599_("bone10", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, -15.0F));
/* 365 */     PartDefinition cube_r14 = bone10.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-3.7466F, 1.043F, -7.0781F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 366 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.6545F, 0.2182F, 0.0F));
/* 367 */     PartDefinition bone4 = bone.m_171599_("bone4", CubeListBuilder.m_171558_(), PartPose.m_171423_(-18.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/* 368 */     PartDefinition cube_r15 = bone4.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(1.5F, -1.5F, -14.0F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 369 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
/* 370 */     PartDefinition bone9 = bone4.m_171599_("bone9", CubeListBuilder.m_171558_(), PartPose.m_171419_(3.0F, 0.0F, -15.0F));
/* 371 */     PartDefinition cube_r16 = bone9.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-1.5F, 1.1047F, -12.7278F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), 
/* 372 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));
/* 373 */     PartDefinition bone3 = bone.m_171599_("bone3", CubeListBuilder.m_171558_(), PartPose.m_171423_(-10.5F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
/* 374 */     PartDefinition cube_r17 = bone3.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.0F, -1.5F, -15.5F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 375 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2618F, 0.0F));
/* 376 */     PartDefinition bone8 = bone3.m_171599_("bone8", CubeListBuilder.m_171558_(), PartPose.m_171419_(4.5F, 1.5F, -16.5F));
/* 377 */     PartDefinition cube_r18 = bone8.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-0.0762F, -0.0074F, -13.3969F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), 
/* 378 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.3927F, -0.2618F, 0.0F));
/* 379 */     PartDefinition bone2 = bone.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 380 */     PartDefinition cube_r19 = bone2.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(0.3578F, -1.0281F, -11.3237F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 381 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.1745F, -0.2182F, 0.0F));
/* 382 */     PartDefinition bone7 = bone2.m_171599_("bone7", CubeListBuilder.m_171558_(), PartPose.m_171419_(7.5F, 0.0F, -12.0F));
/* 383 */     PartDefinition cube_r20 = bone7.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-4.3671F, 1.2882F, -11.6874F, 6.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), 
/* 384 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.5672F, -0.2182F, 0.0F));
/* 385 */     PartDefinition bone92 = bone93.m_171599_("bone92", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -10.8019F, 12.1884F, 0.3054F, 0.0F, 0.0F));
/* 386 */     PartDefinition bone61_r1 = bone92.m_171599_("bone61_r1", CubeListBuilder.m_171558_().m_171514_(116, 56).m_171488_(1.0838F, -125.8157F, -1.3939F, 8.0F, 167.0F, 8.0F, new CubeDeformation(0.0F)), 
/* 387 */         PartPose.m_171423_(-13.5838F, -32.5508F, 64.4824F, -0.2182F, 0.0F, 0.0F));
/* 388 */     PartDefinition cube_r1 = bone92.m_171599_("cube_r1", CubeListBuilder.m_171558_(), PartPose.m_171423_(3.0F, -6.0F, 30.5F, 0.0F, 0.0F, 1.5272F));
/* 389 */     PartDefinition cube_r1_r1 = cube_r1.m_171599_("cube_r1_r1", 
/* 390 */         CubeListBuilder.m_171558_().m_171514_(118, 103).m_171488_(-9.8416F, -115.5967F, -1.3939F, 8.0F, 104.0F, 8.0F, new CubeDeformation(0.1F)).m_171514_(115, 96).m_171488_(-9.8416F, -4.0967F, -1.3939F, 8.0F, 84.0F, 8.0F, new CubeDeformation(0.1F)), 
/* 391 */         PartPose.m_171423_(-27.2483F, 15.4109F, 33.9824F, -0.0097F, 0.218F, -0.0011F));
/* 392 */     PartDefinition cube_r2 = bone92.m_171599_("cube_r2", CubeListBuilder.m_171558_(), PartPose.m_171423_(3.0F, -34.5F, -58.0F, 0.0F, 0.0F, -1.0472F));
/* 393 */     PartDefinition cube_r2_r1 = cube_r2.m_171599_("cube_r2_r1", CubeListBuilder.m_171558_().m_171514_(98, 36).m_171488_(5.2207F, -116.3497F, -1.3939F, 8.0F, 180.0F, 8.0F, new CubeDeformation(-0.1F)), 
/* 394 */         PartPose.m_171423_(-9.9799F, -13.3874F, 122.4824F, -0.1104F, -0.1886F, 0.0104F));
/* 395 */     PartDefinition cube_r3 = bone92.m_171599_("cube_r3", CubeListBuilder.m_171558_(), PartPose.m_171423_(3.0F, -34.5F, -58.0F, 0.0F, 0.0F, -0.6981F));
/* 396 */     PartDefinition cube_r3_r1 = cube_r3.m_171599_("cube_r3_r1", CubeListBuilder.m_171558_().m_171514_(69, 11).m_171488_(7.2519F, -130.132F, -1.3939F, 8.0F, 186.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 397 */         PartPose.m_171423_(-13.9571F, -9.1662F, 122.4824F, -0.1682F, -0.1396F, 0.0118F));
/* 398 */     PartDefinition cube_r9 = bone92.m_171599_("cube_r9", CubeListBuilder.m_171558_(), PartPose.m_171423_(3.0F, -6.0F, 30.5F, 0.0F, 0.0F, 0.48F));
/* 399 */     PartDefinition cube_r9_r1 = cube_r9.m_171599_("cube_r9_r1", CubeListBuilder.m_171558_().m_171514_(133, 11).m_171488_(-2.0875F, -136.2936F, -1.538F, 8.0F, 178.0F, 8.0F, new CubeDeformation(-0.1F)), 
/* 400 */         PartPose.m_171423_(-26.9703F, -15.8924F, 33.9824F, -0.1942F, 0.1001F, 0.2084F));
/* 401 */     return LayerDefinition.m_171565_(meshdefinition, 256, 256);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 406 */     this.bone93.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelself_embodiment_of_perfection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */