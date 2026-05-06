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
/*     */ public class Modelmalevolent_shrine<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelmalevolent_shrine"), "main");
/*     */   public final ModelPart shrine;
/*     */   public final ModelPart tree;
/*     */   
/*     */   public Modelmalevolent_shrine(ModelPart root) {
/*  29 */     this.shrine = root.m_171324_("shrine");
/*  30 */     this.tree = root.m_171324_("tree");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  34 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  35 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  36 */     PartDefinition shrine = partdefinition.m_171599_("shrine", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 19.0F, 0.0F));
/*  37 */     PartDefinition tera = shrine.m_171599_("tera", 
/*  38 */         CubeListBuilder.m_171558_().m_171514_(2, 266).m_171488_(-65.0F, -85.0F, -62.0F, 130.0F, 5.0F, 124.0F, new CubeDeformation(0.0F)).m_171514_(7, 259).m_171488_(0.0F, -88.0F, -67.0F, 70.0F, 3.0F, 134.0F, new CubeDeformation(0.0F)).m_171514_(0, 66)
/*  39 */         .m_171488_(0.0F, -94.5F, -67.0F, 70.0F, 7.0F, 134.0F, new CubeDeformation(0.1F)).m_171514_(7, 259).m_171480_().m_171488_(-70.0F, -88.0F, -67.0F, 70.0F, 3.0F, 134.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 66).m_171480_()
/*  40 */         .m_171488_(-70.0F, -94.5F, -67.0F, 70.0F, 7.0F, 134.0F, new CubeDeformation(0.1F)).m_171555_(false).m_171514_(0, 0).m_171488_(-3.0F, -152.0F, -56.0F, 5.0F, 23.0F, 117.0F, new CubeDeformation(0.0F)), 
/*  41 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  42 */     PartDefinition bone_r2 = tera.m_171599_("bone_r2", 
/*  43 */         CubeListBuilder.m_171558_().m_171514_(423, 38).m_171488_(-0.1793F, -33.4983F, -11.1844F, 12.0F, 18.0F, 19.0F, new CubeDeformation(0.0F)).m_171514_(418, 31).m_171488_(-7.1745F, -33.2801F, -4.1748F, 8.0F, 18.0F, 12.0F, new CubeDeformation(0.0F))
/*  44 */         .m_171514_(496, 0).m_171488_(-1.1793F, -34.0663F, 7.8032F, 1.0F, 18.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(496, 0).m_171488_(-1.1793F, -34.3721F, 14.7965F, 1.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(496, 0)
/*  45 */         .m_171488_(11.8083F, -34.0657F, -5.2092F, 7.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(496, 0).m_171488_(18.8016F, -34.3712F, -5.2225F, 7.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  46 */         PartPose.m_171423_(-44.9019F, -49.7479F, -40.0F, -0.0437F, 0.0F, 0.0437F));
/*  47 */     PartDefinition bone_r2_r1 = bone_r2.m_171599_("bone_r2_r1", CubeListBuilder.m_171558_().m_171514_(416, 0).m_171488_(-6.5001F, -35.7519F, -4.8F, 13.0F, 80.0F, 13.0F, new CubeDeformation(-1.0F)), 
/*  48 */         PartPose.m_171423_(5.3644F, 18.4998F, 1.3593F, 0.0436F, 0.0F, -0.0436F));
/*  49 */     PartDefinition bone_r3 = tera.m_171599_("bone_r3", 
/*  50 */         CubeListBuilder.m_171558_().m_171514_(450, 56).m_171488_(-0.1793F, -33.5419F, -7.8146F, 12.0F, 18.0F, 18.0F, new CubeDeformation(0.0F)).m_171514_(450, 56).m_171488_(-6.1745F, -33.3237F, -7.8242F, 7.0F, 18.0F, 12.0F, new CubeDeformation(0.0F))
/*  51 */         .m_171514_(496, 0).m_171488_(-1.1793F, -34.1099F, -14.8022F, 1.0F, 18.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(496, 0).m_171488_(-1.1793F, -34.4157F, -21.7955F, 1.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(496, 0)
/*  52 */         .m_171488_(11.8083F, -34.1093F, 4.2102F, 7.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(496, 0).m_171488_(18.8016F, -34.4148F, 4.2235F, 7.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  53 */         PartPose.m_171423_(-44.9019F, -49.7479F, 40.0F, 0.0437F, 0.0F, 0.0437F));
/*  54 */     PartDefinition bone_r3_r1 = bone_r3.m_171599_("bone_r3_r1", CubeListBuilder.m_171558_().m_171514_(416, 0).m_171488_(-5.2001F, -35.7083F, -6.5F, 13.0F, 80.0F, 13.0F, new CubeDeformation(-1.0F)), 
/*  55 */         PartPose.m_171423_(5.3644F, 18.4562F, -1.3583F, -0.0436F, 0.0F, -0.0436F));
/*  56 */     PartDefinition bone_r4 = tera.m_171599_("bone_r4", 
/*  57 */         CubeListBuilder.m_171558_().m_171514_(450, 56).m_171488_(-9.8217F, -33.4983F, -7.8165F, 12.0F, 18.0F, 19.0F, new CubeDeformation(0.0F)).m_171514_(450, 56).m_171488_(2.1735F, -33.2801F, -7.8261F, 7.0F, 18.0F, 12.0F, new CubeDeformation(0.0F))
/*  58 */         .m_171514_(496, 0).m_171488_(2.1783F, -34.0663F, -14.8041F, 1.0F, 18.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(496, 0).m_171488_(2.1783F, -34.3721F, -21.7974F, 1.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(496, 0)
/*  59 */         .m_171488_(-16.8093F, -34.0657F, 4.2083F, 7.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(496, 0).m_171488_(-23.8026F, -34.3712F, 4.2216F, 7.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  60 */         PartPose.m_171423_(44.9019F, -49.7479F, 40.0F, 0.0437F, 0.0F, -0.0437F));
/*  61 */     PartDefinition bone_r4_r1 = bone_r4.m_171599_("bone_r4_r1", CubeListBuilder.m_171558_().m_171514_(416, 0).m_171488_(-8.4999F, -35.7519F, -6.5F, 13.0F, 80.0F, 13.0F, new CubeDeformation(-1.0F)), 
/*  62 */         PartPose.m_171423_(-3.3654F, 18.4998F, -1.3602F, -0.0436F, 0.0F, 0.0436F));
/*  63 */     PartDefinition bone_r6 = tera.m_171599_("bone_r6", 
/*  64 */         CubeListBuilder.m_171558_().m_171514_(421, 45).m_171488_(-9.8217F, -33.4547F, -11.1825F, 12.0F, 18.0F, 19.0F, new CubeDeformation(0.0F)).m_171514_(421, 45).m_171488_(2.1735F, -33.2365F, -4.1729F, 7.0F, 18.0F, 12.0F, new CubeDeformation(0.0F))
/*  65 */         .m_171514_(496, 0).m_171488_(2.1783F, -34.0227F, 7.8051F, 1.0F, 18.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(496, 0).m_171488_(2.1783F, -34.3285F, 14.7984F, 1.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(496, 0)
/*  66 */         .m_171488_(-16.8093F, -34.0221F, -5.2073F, 7.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(496, 0).m_171488_(-23.8026F, -34.3276F, -5.2206F, 7.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), 
/*  67 */         PartPose.m_171423_(44.9019F, -49.7479F, -40.0F, -0.0437F, 0.0F, -0.0437F));
/*  68 */     PartDefinition bone_r6_r1 = bone_r6.m_171599_("bone_r6_r1", CubeListBuilder.m_171558_().m_171514_(416, 0).m_171488_(-8.4999F, -35.7955F, -6.5F, 13.0F, 80.0F, 13.0F, new CubeDeformation(-1.0F)), 
/*  69 */         PartPose.m_171423_(-3.3654F, 18.5434F, 1.3612F, 0.0436F, 0.0F, 0.0436F));
/*  70 */     PartDefinition bone30 = tera.m_171599_("bone30", CubeListBuilder.m_171558_(), PartPose.m_171423_(-10.0F, -55.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
/*  71 */     PartDefinition bone31_r1 = bone30.m_171599_("bone31_r1", 
/*  72 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-11.8613F, -35.5765F, -57.5F, 8.0F, 81.0F, 115.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-4.3258F, -32.041F, -52.5F, 6.0F, 69.0F, 105.0F, new CubeDeformation(0.0F)), 
/*  73 */         PartPose.m_171423_(-49.5074F, -34.5F, 2.5F, 0.0F, 0.0F, 0.0873F));
/*  74 */     PartDefinition bone31 = tera.m_171599_("bone31", CubeListBuilder.m_171558_(), PartPose.m_171423_(10.0F, -59.0F, 0.0F, 0.0F, 0.0F, -0.7854F));
/*  75 */     PartDefinition bone33_r1 = bone31.m_171599_("bone33_r1", 
/*  76 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(3.8613F, -35.5765F, -57.5F, 8.0F, 81.0F, 115.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-1.6742F, -32.041F, -52.5F, 6.0F, 69.0F, 105.0F, new CubeDeformation(0.0F)), 
/*  77 */         PartPose.m_171423_(45.8713F, -32.3787F, 2.5F, 0.0F, 0.0F, -0.0873F));
/*  78 */     PartDefinition bone32 = tera.m_171599_("bone32", CubeListBuilder.m_171558_(), PartPose.m_171419_(-52.0F, -95.0F, -118.0F));
/*  79 */     PartDefinition bone33 = tera.m_171599_("bone33", CubeListBuilder.m_171558_(), PartPose.m_171423_(7.0F, -95.0F, -38.0F, 0.0F, -0.7854F, 0.7854F));
/*  80 */     PartDefinition bone34 = tera.m_171599_("bone34", 
/*  81 */         CubeListBuilder.m_171558_().m_171514_(77, 478).m_171488_(16.8977F, -9.2235F, 0.0F, 27.0F, 10.0F, 10.0F, new CubeDeformation(-1.0F)).m_171514_(77, 478).m_171488_(36.8977F, -9.2235F, 0.0F, 25.0F, 10.0F, 10.0F, new CubeDeformation(-2.0F)), 
/*  82 */         PartPose.m_171423_(-9.0F, -120.0F, 0.0F, 0.0F, 0.0F, -0.2618F));
/*  83 */     PartDefinition bone35 = tera.m_171599_("bone35", 
/*  84 */         CubeListBuilder.m_171558_().m_171514_(77, 487).m_171488_(-30.1022F, -10.7764F, 0.0F, 20.0F, 10.0F, 10.0F, new CubeDeformation(-1.0F)).m_171514_(77, 487).m_171488_(-47.1022F, -10.7764F, 0.0F, 23.0F, 10.0F, 10.0F, new CubeDeformation(-2.0F)), 
/*  85 */         PartPose.m_171423_(-9.0F, -120.0F, 0.0F, 0.0F, 0.0F, 0.2618F));
/*  86 */     PartDefinition bone10 = tera.m_171599_("bone10", CubeListBuilder.m_171558_().m_171514_(175, 0).m_171488_(36.05F, -34.4393F, 164.25F, 31.0F, 13.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(157, 0)
/*  87 */         .m_171488_(10.05F, -7.4393F, 164.25F, 82.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(147, 0).m_171488_(16.05F, -21.4393F, 164.25F, 67.0F, 25.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(-52.0F, -95.0F, -132.0F));
/*  88 */     PartDefinition bone11 = tera.m_171599_("bone11", CubeListBuilder.m_171558_().m_171514_(175, 0).m_171488_(36.05F, -34.4393F, 164.25F, 31.0F, 13.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(157, 0)
/*  89 */         .m_171488_(10.05F, -7.4393F, 164.25F, 82.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)).m_171514_(147, 0).m_171488_(16.05F, -21.4393F, 164.25F, 67.0F, 25.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(-52.0F, -95.0F, -204.0F));
/*  90 */     PartDefinition tsuno = shrine.m_171599_("tsuno", CubeListBuilder.m_171558_(), PartPose.m_171419_(17.0F, -23.0F, -50.0F));
/*  91 */     PartDefinition bone42 = tsuno.m_171599_("bone42", CubeListBuilder.m_171558_(), PartPose.m_171423_(-29.0F, 0.0F, 59.0F, 0.0F, 3.1416F, 0.0F));
/*  92 */     PartDefinition bone43 = bone42.m_171599_("bone43", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/*  93 */     PartDefinition bone46_r1 = bone43.m_171599_("bone46_r1", CubeListBuilder.m_171558_().m_171514_(89, 468).m_171488_(8.5911F, -24.5293F, -5.0F, 10.0F, 15.0F, 10.0F, new CubeDeformation(-1.9F)), 
/*  94 */         PartPose.m_171423_(42.5841F, -102.9063F, -17.0001F, 0.0F, 0.0F, -0.829F));
/*  95 */     PartDefinition bone45_r1 = bone43.m_171599_("bone45_r1", CubeListBuilder.m_171558_().m_171514_(88, 457).m_171480_().m_171488_(23.4905F, -18.5913F, 19.0001F, 10.0F, 13.0F, 10.0F, new CubeDeformation(-1.9F)).m_171555_(false).m_171514_(88, 457).m_171480_()
/*  96 */         .m_171488_(24.8905F, -27.4913F, 19.0001F, 10.0F, 15.0F, 10.0F, new CubeDeformation(-3.4F)).m_171555_(false), PartPose.m_171423_(45.1889F, -100.141F, 7.0F, 0.0F, 0.0F, -0.5236F));
/*  97 */     PartDefinition bone77_r7_r1 = bone45_r1.m_171599_("bone77_r7_r1", 
/*  98 */         CubeListBuilder.m_171558_().m_171514_(124, 487).m_171488_(149.4928F, -35.7667F, -104.9989F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-3.3F)).m_171514_(124, 487)
/*  99 */         .m_171488_(149.4926F, -35.7666F, -74.9989F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-3.3F)).m_171514_(124, 487).m_171488_(149.4923F, -35.7666F, -34.9989F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-3.3F)).m_171514_(124, 487)
/* 100 */         .m_171488_(149.4921F, -35.7666F, -4.9989F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-3.3F)), 
/* 101 */         PartPose.m_171423_(3.7839F, 29.7014F, -47.9999F, -3.1416F, 0.0F, -2.7489F));
/* 102 */     PartDefinition bone66_r6_r1 = bone45_r1.m_171599_("bone66_r6_r1", 
/* 103 */         CubeListBuilder.m_171558_().m_171514_(124, 487).m_171488_(-4.1312F, -12.5913F, 95.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-3.3F)).m_171514_(124, 487).m_171488_(-4.131F, -12.5913F, 65.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-3.3F))
/* 104 */         .m_171514_(124, 487).m_171488_(-4.1307F, -12.5914F, 25.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-3.3F)).m_171514_(124, 487).m_171488_(-4.1305F, -12.5914F, -5.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-3.3F)), 
/* 105 */         PartPose.m_171423_(8.9993F, 29.3347F, -47.9999F, 0.0F, 0.0F, 0.6545F));
/* 106 */     PartDefinition bone66_r6_r2 = bone45_r1.m_171599_("bone66_r6_r2", 
/* 107 */         CubeListBuilder.m_171558_().m_171514_(124, 487).m_171488_(139.6237F, -62.8158F, -104.9989F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-2.5F)).m_171514_(124, 487)
/* 108 */         .m_171488_(139.6235F, -62.8157F, -74.9989F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-2.5F)).m_171514_(124, 487).m_171488_(139.6232F, -62.8156F, -34.9989F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-2.5F)).m_171514_(124, 487)
/* 109 */         .m_171488_(139.623F, -62.8155F, -4.9989F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-2.5F)), 
/* 110 */         PartPose.m_171423_(3.7839F, 29.7014F, -47.9999F, 3.1416F, 0.0F, -2.9671F));
/* 111 */     PartDefinition bone55_r5_r1 = bone45_r1.m_171599_("bone55_r5_r1", 
/* 112 */         CubeListBuilder.m_171558_().m_171514_(124, 487).m_171488_(-6.4182F, -26.2233F, 23.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-2.5F)).m_171514_(124, 487).m_171488_(-6.418F, -26.2233F, -7.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-2.5F))
/* 113 */         .m_171514_(124, 487).m_171488_(-6.4177F, -26.2234F, -47.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-2.5F)).m_171514_(124, 487).m_171488_(-6.4175F, -26.2235F, -77.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(-2.5F)), 
/* 114 */         PartPose.m_171423_(-5.0817F, 42.5539F, 24.0001F, 0.0F, 0.0F, 0.8727F));
/* 115 */     PartDefinition bone45_r2 = bone43.m_171599_("bone45_r2", CubeListBuilder.m_171558_().m_171514_(89, 466).m_171488_(0.9782F, -18.1537F, -5.0F, 10.0F, 17.0F, 10.0F, new CubeDeformation(-0.5F)), 
/* 116 */         PartPose.m_171423_(42.5841F, -102.9063F, -17.0001F, 0.0F, 0.0F, -0.3927F));
/* 117 */     PartDefinition bone44_r1 = bone43.m_171599_("bone44_r1", CubeListBuilder.m_171558_().m_171514_(88, 457).m_171480_().m_171488_(16.2459F, -20.9279F, 19.0001F, 10.0F, 17.0F, 10.0F, new CubeDeformation(-0.5F)).m_171555_(false), 
/* 118 */         PartPose.m_171423_(45.1889F, -100.141F, 7.0F, 0.0F, 0.0F, -0.0873F));
/* 119 */     PartDefinition bone66_r6_r3 = bone44_r1.m_171599_("bone66_r6_r3", 
/* 120 */         CubeListBuilder.m_171558_().m_171514_(124, 485).m_171488_(102.5342F, -112.2659F, -104.9989F, 10.0F, 14.0F, 10.0F, new CubeDeformation(-1.5F)).m_171514_(124, 485)
/* 121 */         .m_171488_(102.534F, -112.2657F, -74.9989F, 10.0F, 14.0F, 10.0F, new CubeDeformation(-1.5F)).m_171514_(124, 485).m_171488_(102.5338F, -112.2655F, -34.9989F, 10.0F, 14.0F, 10.0F, new CubeDeformation(-1.5F)).m_171514_(124, 485)
/* 122 */         .m_171488_(102.5336F, -112.2654F, -4.9989F, 10.0F, 14.0F, 10.0F, new CubeDeformation(-1.5F)), 
/* 123 */         PartPose.m_171423_(15.9809F, 25.32F, -47.9999F, 3.1416F, 0.0F, 2.4435F));
/* 124 */     PartDefinition bone55_r5_r2 = bone44_r1.m_171599_("bone55_r5_r2", 
/* 125 */         CubeListBuilder.m_171558_().m_171514_(124, 485).m_171488_(-14.4048F, -14.9121F, 23.0F, 10.0F, 14.0F, 10.0F, new CubeDeformation(-1.5F)).m_171514_(124, 485).m_171488_(-14.4047F, -14.9123F, -7.0F, 10.0F, 14.0F, 10.0F, new CubeDeformation(-1.5F))
/* 126 */         .m_171514_(124, 485).m_171488_(-14.4045F, -14.9125F, -47.0F, 10.0F, 14.0F, 10.0F, new CubeDeformation(-1.5F)).m_171514_(124, 485).m_171488_(-14.4043F, -14.9126F, -77.0F, 10.0F, 14.0F, 10.0F, new CubeDeformation(-1.5F)), 
/* 127 */         PartPose.m_171423_(15.2988F, 39.157F, 24.0001F, 0.0F, 0.0F, 0.8727F));
/* 128 */     PartDefinition bone44_r2 = bone43.m_171599_("bone44_r2", CubeListBuilder.m_171558_().m_171514_(89, 467).m_171488_(-0.7981F, -3.8424F, -5.0F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.5F)), 
/* 129 */         PartPose.m_171423_(42.5841F, -102.9063F, -17.0001F, 0.0F, 0.0F, -0.1309F));
/* 130 */     PartDefinition bone43_r2 = bone43.m_171599_("bone43_r2", CubeListBuilder.m_171558_().m_171514_(88, 457).m_171480_().m_171488_(13.2145F, -10.8991F, 19.0001F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.5F)).m_171555_(false), 
/* 131 */         PartPose.m_171423_(45.1889F, -100.141F, 7.0F, 0.0F, 0.0F, 0.1745F));
/* 132 */     PartDefinition bone77_r7_r2 = bone43_r2.m_171599_("bone77_r7_r2", 
/* 133 */         CubeListBuilder.m_171558_().m_171514_(124, 486).m_171488_(72.2193F, -126.3917F, -104.9989F, 10.0F, 16.0F, 10.0F, new CubeDeformation(-0.5F)).m_171514_(124, 486)
/* 134 */         .m_171488_(72.2192F, -126.3915F, -74.9989F, 10.0F, 16.0F, 10.0F, new CubeDeformation(-0.5F)).m_171514_(124, 486).m_171488_(72.219F, -126.3912F, -34.9989F, 10.0F, 16.0F, 10.0F, new CubeDeformation(-0.5F)).m_171514_(124, 486)
/* 135 */         .m_171488_(72.2189F, -126.391F, -4.9989F, 10.0F, 16.0F, 10.0F, new CubeDeformation(-0.5F)), 
/* 136 */         PartPose.m_171423_(21.9897F, 20.3211F, -47.9999F, -3.1416F, 0.0F, 1.9199F));
/* 137 */     PartDefinition bone66_r6_r4 = bone43_r2.m_171599_("bone66_r6_r4", 
/* 138 */         CubeListBuilder.m_171558_().m_171514_(124, 486).m_171488_(-15.538F, -2.089F, 23.0F, 10.0F, 16.0F, 10.0F, new CubeDeformation(-0.5F)).m_171514_(124, 486).m_171488_(-15.5379F, -2.0892F, -7.0F, 10.0F, 16.0F, 10.0F, new CubeDeformation(-0.5F))
/* 139 */         .m_171514_(124, 486).m_171488_(-15.5378F, -2.0895F, -47.0F, 10.0F, 16.0F, 10.0F, new CubeDeformation(-0.5F)).m_171514_(124, 486).m_171488_(-15.5377F, -2.0897F, -77.0F, 10.0F, 16.0F, 10.0F, new CubeDeformation(-0.5F)), 
/* 140 */         PartPose.m_171423_(24.9121F, 33.8631F, 24.0001F, 0.0F, 0.0F, 0.8727F));
/* 141 */     PartDefinition bone44 = bone42.m_171599_("bone44", CubeListBuilder.m_171558_(), PartPose.m_171423_(-78.0F, -42.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
/* 142 */     PartDefinition bone45_r3 = bone44.m_171599_("bone45_r3", CubeListBuilder.m_171558_().m_171514_(89, 456).m_171488_(4.4272F, 3.3523F, -4.4999F, 10.0F, 27.0F, 10.0F, new CubeDeformation(1.5F)), 
/* 143 */         PartPose.m_171423_(42.1983F, -128.3332F, -17.0001F, 0.0F, 0.0F, -0.1309F));
/* 144 */     PartDefinition bone44_r3 = bone44.m_171599_("bone44_r3", CubeListBuilder.m_171558_().m_171514_(72, 459).m_171488_(9.3831F, -11.3102F, 19.0002F, 10.0F, 27.0F, 10.0F, new CubeDeformation(1.5F)), 
/* 145 */         PartPose.m_171423_(45.9956F, -128.2197F, 7.0F, 0.0F, 0.0F, 0.1745F));
/* 146 */     PartDefinition bone39 = tsuno.m_171599_("bone39", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 147 */     PartDefinition bone40 = bone39.m_171599_("bone40", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 148 */     PartDefinition bone43_r1 = bone40.m_171599_("bone43_r1", CubeListBuilder.m_171558_().m_171514_(89, 468).m_171488_(8.4789F, -24.8373F, -5.0F, 10.0F, 15.0F, 10.0F, new CubeDeformation(-1.9F)), 
/* 149 */         PartPose.m_171423_(36.6272F, -103.2775F, 78.0F, 0.0F, 0.0F, -0.829F));
/* 150 */     PartDefinition bone42_r1 = bone40.m_171599_("bone42_r1", 
/* 151 */         CubeListBuilder.m_171558_().m_171514_(88, 457).m_171488_(14.9774F, -24.0088F, -29.0F, 10.0F, 13.0F, 10.0F, new CubeDeformation(-1.9F)).m_171514_(88, 457).m_171488_(15.8774F, -32.8088F, -29.0F, 10.0F, 15.0F, 10.0F, new CubeDeformation(-3.4F)), 
/* 152 */         PartPose.m_171423_(49.1887F, -100.266F, 54.0F, 0.0F, 0.0F, -0.5236F));
/* 153 */     PartDefinition bone42_r2 = bone40.m_171599_("bone42_r2", CubeListBuilder.m_171558_().m_171514_(89, 466).m_171488_(0.7492F, -18.1662F, -5.0F, 10.0F, 17.0F, 10.0F, new CubeDeformation(-0.5F)), 
/* 154 */         PartPose.m_171423_(36.6272F, -103.2775F, 78.0F, 0.0F, 0.0F, -0.3927F));
/* 155 */     PartDefinition bone41_r1 = bone40.m_171599_("bone41_r1", CubeListBuilder.m_171558_().m_171514_(88, 457).m_171488_(6.1623F, -22.1483F, -29.0F, 10.0F, 17.0F, 10.0F, new CubeDeformation(-0.5F)), 
/* 156 */         PartPose.m_171423_(49.1887F, -100.266F, 54.0F, 0.0F, 0.0F, -0.0873F));
/* 157 */     PartDefinition bone41_r2 = bone40.m_171599_("bone41_r2", CubeListBuilder.m_171558_().m_171514_(89, 467).m_171488_(-0.9442F, -3.8901F, -5.0F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.5F)), 
/* 158 */         PartPose.m_171423_(36.6272F, -103.2775F, 78.0F, 0.0F, 0.0F, -0.1309F));
/* 159 */     PartDefinition bone40_r1 = bone40.m_171599_("bone40_r1", CubeListBuilder.m_171558_().m_171514_(88, 457).m_171488_(3.2728F, -9.0694F, -29.0F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.5F)), 
/* 160 */         PartPose.m_171423_(49.1887F, -100.266F, 54.0F, 0.0F, 0.0F, 0.1745F));
/* 161 */     PartDefinition bone41 = bone39.m_171599_("bone41", CubeListBuilder.m_171558_(), PartPose.m_171423_(-78.0F, -42.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
/* 162 */     PartDefinition bone42_r3 = bone41.m_171599_("bone42_r3", CubeListBuilder.m_171558_().m_171514_(89, 456).m_171488_(4.3388F, 3.2639F, -5.0F, 10.0F, 27.0F, 10.0F, new CubeDeformation(1.5F)), 
/* 163 */         PartPose.m_171423_(37.7237F, -124.3834F, 78.0F, 0.0F, 0.0F, -0.1309F));
/* 164 */     PartDefinition bone41_r3 = bone41.m_171599_("bone41_r3", CubeListBuilder.m_171558_().m_171514_(72, 459).m_171488_(9.4716F, -11.2219F, -29.0F, 10.0F, 27.0F, 10.0F, new CubeDeformation(1.5F)), 
/* 165 */         PartPose.m_171423_(41.6644F, -124.0653F, 54.0F, 0.0F, 0.0F, 0.1745F));
/* 166 */     PartDefinition kuti = shrine.m_171599_("kuti", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 167 */     PartDefinition kuti1 = kuti.m_171599_("kuti1", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, -4.4F, -22.1F));
/* 168 */     PartDefinition gaikotu = kuti1.m_171599_("gaikotu", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.0436F, 0.0F, 0.0F));
/* 169 */     PartDefinition gaikotu_r1 = gaikotu.m_171599_("gaikotu_r1", CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-28.5F, -3.5735F, 1.4763F, 57.0F, 13.0F, 51.0F, new CubeDeformation(0.0F)), 
/* 170 */         PartPose.m_171423_(0.5F, -14.5004F, -0.5502F, 1.8326F, 0.0F, 0.0F));
/* 171 */     PartDefinition gaikotu_r18 = gaikotu.m_171599_("gaikotu_r18", CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-28.0F, -11.0F, -3.634F, 57.0F, 13.0F, 17.0F, new CubeDeformation(0.1F)), 
/* 172 */         PartPose.m_171423_(0.0F, -2.0093F, -2.5431F, 1.0908F, 0.0F, 0.0F));
/* 173 */     PartDefinition gaikotu_r19 = gaikotu.m_171599_("gaikotu_r19", 
/* 174 */         CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-24.0872F, 6.222F, -0.4147F, 48.0F, 12.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(24, 444).m_171488_(15.9128F, -3.778F, -0.4147F, 12.0F, 13.0F, 33.0F, new CubeDeformation(0.0F))
/* 175 */         .m_171514_(24, 444).m_171488_(-28.0872F, -3.778F, -0.4147F, 12.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171480_().m_171488_(-11.0872F, -3.778F, -16.9147F, 22.0F, 13.0F, 17.0F, new CubeDeformation(0.0F))
/* 176 */         .m_171555_(false), 
/* 177 */         PartPose.m_171423_(0.0872F, -11.303F, -37.0495F, 0.1309F, 0.0F, 0.0F));
/* 178 */     PartDefinition gaikotu_r20 = gaikotu.m_171599_("gaikotu_r20", 
/* 179 */         CubeListBuilder.m_171558_().m_171514_(0, 422).m_171488_(25.0F, -14.499F, -6.9563F, 2.0F, 40.0F, 28.0F, new CubeDeformation(0.0F)).m_171514_(0, 422).m_171488_(-27.0F, -14.499F, -6.9563F, 2.0F, 40.0F, 28.0F, new CubeDeformation(0.0F)), 
/* 180 */         PartPose.m_171423_(0.0F, -36.7697F, -22.0961F, 0.0873F, 0.0F, 0.0F));
/* 181 */     PartDefinition gaikotu_r21 = gaikotu.m_171599_("gaikotu_r21", CubeListBuilder.m_171558_().m_171514_(0, 464).m_171488_(-9.0872F, -3.478F, -19.3147F, 18.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 182 */         PartPose.m_171423_(0.0872F, -0.303F, -31.0495F, 0.1309F, 0.0F, 0.0F));
/* 183 */     PartDefinition gaikotu_r6 = gaikotu.m_171599_("gaikotu_r6", CubeListBuilder.m_171558_(), PartPose.m_171423_(-19.0858F, -9.6F, -47.9858F, 0.0F, 0.4363F, 0.0F));
/* 184 */     PartDefinition gaikotu_r8_r1 = gaikotu_r6.m_171599_("gaikotu_r8_r1", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-17.0102F, 1.3227F, 8.191F, 13.0F, 9.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 185 */         PartPose.m_171423_(-0.3733F, 6.5512F, -7.6344F, 0.0924F, 0.6502F, 0.0924F));
/* 186 */     PartDefinition gaikotu_r7_r1 = gaikotu_r6.m_171599_("gaikotu_r7_r1", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-17.0102F, -10.6773F, 1.191F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 187 */         PartPose.m_171423_(-0.3733F, 6.5512F, -4.6344F, 0.0924F, 0.6502F, 0.0924F));
/* 188 */     PartDefinition gaikotu_r7_r2 = gaikotu_r6.m_171599_("gaikotu_r7_r2", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-7.8446F, 13.1311F, -19.6225F, 8.0F, 9.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 189 */         PartPose.m_171423_(11.4394F, -6.6385F, 19.7868F, 0.0924F, -0.0043F, 0.0924F));
/* 190 */     PartDefinition gaikotu_r6_r1 = gaikotu_r6.m_171599_("gaikotu_r6_r1", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-13.7328F, 1.1809F, -24.9874F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 191 */         PartPose.m_171423_(11.4394F, -6.6385F, 22.7868F, 0.0924F, -0.0043F, 0.0924F));
/* 192 */     PartDefinition gaikotu_r8 = gaikotu.m_171599_("gaikotu_r8", CubeListBuilder.m_171558_(), PartPose.m_171423_(17.5F, -9.6F, -49.4F, 0.0F, -0.4363F, 0.0F));
/* 193 */     PartDefinition gaikotu_r10_r1 = gaikotu_r8.m_171599_("gaikotu_r10_r1", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(4.0102F, 1.3227F, 8.191F, 13.0F, 9.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 194 */         PartPose.m_171423_(2.4082F, 6.5512F, -7.0229F, 0.0924F, -0.6502F, -0.0924F));
/* 195 */     PartDefinition gaikotu_r9_r1 = gaikotu_r8.m_171599_("gaikotu_r9_r1", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(4.0102F, -10.6773F, 1.191F, 13.0F, 13.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 196 */         PartPose.m_171423_(2.4082F, 6.5512F, -4.0229F, 0.0924F, -0.6502F, -0.0924F));
/* 197 */     PartDefinition gaikotu_r9_r2 = gaikotu_r8.m_171599_("gaikotu_r9_r2", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(-0.4001F, 13.1311F, -19.3778F, 8.0F, 9.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 198 */         PartPose.m_171423_(-9.1598F, -6.6385F, 20.1536F, 0.0924F, 0.0043F, -0.0924F));
/* 199 */     PartDefinition gaikotu_r8_r2 = gaikotu_r8.m_171599_("gaikotu_r8_r2", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(0.4881F, 1.1809F, -24.7427F, 13.0F, 13.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 200 */         PartPose.m_171423_(-9.1598F, -6.6385F, 23.1536F, 0.0924F, 0.0043F, -0.0924F));
/* 201 */     PartDefinition bone7 = gaikotu.m_171599_("bone7", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 10.4F, 22.1F));
/* 202 */     PartDefinition bone10_r1 = bone7.m_171599_("bone10_r1", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.6024F, -10.4835F, 0.5711F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 203 */         PartPose.m_171423_(-15.5F, -21.7589F, -75.429F, 0.1309F, 0.4363F, 0.0873F));
/* 204 */     PartDefinition bone13_r1 = bone7.m_171599_("bone13_r1", CubeListBuilder.m_171558_().m_171514_(477, 484).m_171488_(-4.492F, -9.3876F, 1.8833F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 205 */         PartPose.m_171423_(23.7738F, -23.5667F, -60.8373F, 0.0436F, 1.8762F, 0.0F));
/* 206 */     PartDefinition bone12_r1 = bone7.m_171599_("bone12_r1", CubeListBuilder.m_171558_().m_171514_(459, 484).m_171488_(-13.1808F, -10.0967F, -2.8055F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 207 */         PartPose.m_171423_(-22.6F, -22.8989F, -68.729F, 0.2618F, 1.2654F, 0.2618F));
/* 208 */     PartDefinition bone11_r1 = bone7.m_171599_("bone11_r1", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.9239F, -10.495F, -1.298F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 209 */         PartPose.m_171423_(-22.6F, -22.8989F, -68.729F, 0.1309F, 0.9163F, 0.1309F));
/* 210 */     PartDefinition bone10_r2 = bone7.m_171599_("bone10_r2", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.7761F, -9.825F, -1.198F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 211 */         PartPose.m_171423_(21.8734F, -22.9565F, -69.7104F, 0.1309F, -0.9163F, -0.1309F));
/* 212 */     PartDefinition bone9_r1 = bone7.m_171599_("bone9_r1", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-2.6976F, -9.9635F, 0.6711F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 213 */         PartPose.m_171423_(13.0F, -21.6689F, -76.229F, 0.1309F, -0.4363F, -0.0873F));
/* 214 */     PartDefinition bone8_r1 = bone7.m_171599_("bone8_r1", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.419F, -10.9809F, -0.5633F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 215 */         PartPose.m_171423_(4.0F, -20.9589F, -76.229F, 0.1309F, -0.0873F, 0.0F));
/* 216 */     PartDefinition bone7_r1 = bone7.m_171599_("bone7_r1", CubeListBuilder.m_171558_().m_171514_(482, 496).m_171488_(-3.6166F, -9.9761F, -0.5218F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 217 */         PartPose.m_171423_(-5.0F, -21.9589F, -76.229F, 0.1745F, 0.0436F, 0.0262F));
/* 218 */     PartDefinition gaikotu2 = kuti1.m_171599_("gaikotu2", CubeListBuilder.m_171558_(), PartPose.m_171423_(-0.0714F, -88.8143F, -2.3286F, 0.3054F, 0.0F, -3.1416F));
/* 219 */     PartDefinition gaikotu_r22 = gaikotu2.m_171599_("gaikotu_r22", 
/* 220 */         CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-22.0566F, -2.355F, 3.8257F, 44.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(24, 444).m_171488_(-28.0566F, -6.355F, 3.8257F, 13.0F, 13.0F, 33.0F, new CubeDeformation(0.0F))
/* 221 */         .m_171514_(24, 444).m_171488_(14.9434F, -6.355F, 3.8257F, 13.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171488_(-9.0566F, 5.334F, -8.1614F, 17.0F, 10.0F, 17.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171480_()
/* 222 */         .m_171488_(-11.0566F, -6.355F, -12.6743F, 22.0F, 13.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 223 */         PartPose.m_171423_(0.128F, -37.1061F, -26.7453F, 0.2618F, 0.0F, 0.0F));
/* 224 */     PartDefinition gaikotu_r23 = gaikotu2.m_171599_("gaikotu_r23", CubeListBuilder.m_171558_().m_171514_(0, 464).m_171488_(-6.4059F, -2.8598F, -3.9681F, 13.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 225 */         PartPose.m_171423_(0.4773F, 28.7492F, 63.6839F, 2.7925F, 0.0F, 0.0F));
/* 226 */     PartDefinition gaikotu_r24 = gaikotu2.m_171599_("gaikotu_r24", CubeListBuilder.m_171558_().m_171514_(0, 464).m_171488_(-6.4057F, 10.2676F, 0.6548F, 13.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 227 */         PartPose.m_171423_(0.4771F, 13.8339F, -30.1787F, 0.2182F, 0.0F, -3.1416F));
/* 228 */     PartDefinition gaikotu_r25 = gaikotu2.m_171599_("gaikotu_r25", CubeListBuilder.m_171558_().m_171514_(0, 464).m_171488_(-6.5844F, -2.3761F, -1.1773F, 13.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 229 */         PartPose.m_171423_(0.2984F, 42.689F, 62.1569F, -2.7925F, 0.0F, 3.1416F));
/* 230 */     PartDefinition gaikotu_r26 = gaikotu2.m_171599_("gaikotu_r26", CubeListBuilder.m_171558_().m_171514_(0, 464).m_171488_(-8.4057F, 1.3141F, 20.8899F, 13.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), 
/* 231 */         PartPose.m_171423_(2.4771F, 5.3109F, -50.5591F, -0.2182F, 0.0F, 0.0F));
/* 232 */     PartDefinition gaikotu_r2 = gaikotu2.m_171599_("gaikotu_r2", CubeListBuilder.m_171558_(), PartPose.m_171423_(-19.0144F, -38.7857F, -35.6572F, 0.0F, 0.4363F, 0.0F));
/* 233 */     PartDefinition gaikotu_r9_r3 = gaikotu_r2.m_171599_("gaikotu_r9_r3", 
/* 234 */         CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-16.7295F, 5.5802F, -16.127F, 13.0F, 10.0F, 16.0F, new CubeDeformation(-0.01F)).m_171514_(18, 449).m_171488_(-16.7295F, -6.4198F, -23.127F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 235 */         PartPose.m_171423_(13.5825F, 1.6796F, 16.1669F, 0.2384F, 0.6308F, 0.2352F));
/* 236 */     PartDefinition gaikotu_r8_r3 = gaikotu_r2.m_171599_("gaikotu_r8_r3", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-11.4613F, 6.1908F, -10.6373F, 8.0F, 10.0F, 16.0F, new CubeDeformation(-0.01F)).m_171514_(18, 449).m_171488_(-17.3495F, -5.7594F, -16.0022F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 237 */         PartPose.m_171423_(13.5825F, 1.6796F, 16.1669F, 0.2102F, -0.0184F, 0.1465F));
/* 238 */     PartDefinition gaikotu_r11_r1 = gaikotu_r2.m_171599_("gaikotu_r11_r1", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-11.6425F, -3.0264F, -11.2773F, 7.0F, 9.0F, 5.0F, new CubeDeformation(-0.01F)), 
/* 239 */         PartPose.m_171423_(-24.3181F, 67.5349F, 98.2711F, 1.6024F, -1.2125F, 1.3594F));
/* 240 */     PartDefinition gaikotu_r10_r2 = gaikotu_r2.m_171599_("gaikotu_r10_r2", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-16.3294F, 9.8602F, -8.808F, 7.0F, 9.0F, 5.0F, new CubeDeformation(-0.01F)), 
/* 241 */         PartPose.m_171423_(15.35F, 52.6196F, 13.2027F, 1.3239F, 1.4119F, -1.8912F));
/* 242 */     PartDefinition gaikotu_r10_r3 = gaikotu_r2.m_171599_("gaikotu_r10_r3", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(62.0055F, 1.2816F, -49.684F, 7.0F, 9.0F, 5.0F, new CubeDeformation(-0.01F)), 
/* 243 */         PartPose.m_171423_(9.9632F, 48.7745F, 24.7546F, -2.7647F, -0.5954F, 2.7713F));
/* 244 */     PartDefinition gaikotu_r9_r4 = gaikotu_r2.m_171599_("gaikotu_r9_r4", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-34.7944F, -0.0681F, -1.4533F, 7.0F, 9.0F, 5.0F, new CubeDeformation(-0.01F)), 
/* 245 */         PartPose.m_171423_(25.7757F, 44.0966F, -4.4229F, -0.2989F, 0.6185F, -0.2903F));
/* 246 */     PartDefinition gaikotu_r10_r4 = gaikotu_r2.m_171599_("gaikotu_r10_r4", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-10.7183F, -2.5433F, -6.0574F, 7.0F, 9.0F, 5.0F, new CubeDeformation(-0.01F)), 
/* 247 */         PartPose.m_171423_(-24.3181F, 67.5349F, 98.2711F, 2.6699F, -0.8571F, 0.1698F));
/* 248 */     PartDefinition gaikotu_r9_r5 = gaikotu_r2.m_171599_("gaikotu_r9_r5", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-12.1419F, 10.0896F, -1.2052F, 7.0F, 9.0F, 5.0F, new CubeDeformation(-0.01F)), 
/* 249 */         PartPose.m_171423_(15.35F, 52.6196F, 13.2027F, 0.3205F, 0.85F, -2.946F));
/* 250 */     PartDefinition gaikotu_r9_r6 = gaikotu_r2.m_171599_("gaikotu_r9_r6", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(24.6898F, -1.654F, -81.3535F, 7.0F, 9.0F, 5.0F, new CubeDeformation(-0.01F)), 
/* 251 */         PartPose.m_171423_(9.9632F, 48.7745F, 24.7546F, -2.8145F, 0.0388F, 2.9431F));
/* 252 */     PartDefinition gaikotu_r8_r4 = gaikotu_r2.m_171599_("gaikotu_r8_r4", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-22.9468F, 1.5216F, 15.6976F, 7.0F, 9.0F, 5.0F, new CubeDeformation(-0.01F)), 
/* 253 */         PartPose.m_171423_(25.7757F, 44.0966F, -4.4229F, -0.2236F, 0.0015F, -0.0559F));
/* 254 */     PartDefinition gaikotu_r3 = gaikotu2.m_171599_("gaikotu_r3", CubeListBuilder.m_171558_(), PartPose.m_171423_(17.5714F, -38.7857F, -37.0714F, 0.0F, -0.4363F, 0.0F));
/* 255 */     PartDefinition gaikotu_r11_r2 = gaikotu_r3.m_171599_("gaikotu_r11_r2", 
/* 256 */         CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(3.6772F, 5.58F, -16.0268F, 13.0F, 10.0F, 11.0F, new CubeDeformation(-0.01F)).m_171514_(24, 473).m_171488_(3.6772F, -6.42F, -23.0268F, 13.0F, 13.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 257 */         PartPose.m_171423_(-11.4451F, 1.6796F, 16.7306F, 0.2384F, -0.6308F, -0.2352F));
/* 258 */     PartDefinition gaikotu_r10_r5 = gaikotu_r3.m_171599_("gaikotu_r10_r5", 
/* 259 */         CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(3.359F, 6.1857F, -10.5892F, 8.0F, 10.0F, 18.0F, new CubeDeformation(-0.01F)).m_171514_(24, 473).m_171488_(4.2472F, -5.7645F, -15.9542F, 13.0F, 13.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 260 */         PartPose.m_171423_(-11.4451F, 1.6796F, 16.7306F, 0.2102F, 0.0184F, -0.1465F));
/* 261 */     PartDefinition gaikotu_r13_r1 = gaikotu_r3.m_171599_("gaikotu_r13_r1", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(6.8579F, -2.4709F, -10.5735F, 7.0F, 9.0F, 9.0F, new CubeDeformation(-0.01F)), 
/* 262 */         PartPose.m_171423_(27.0887F, 67.5349F, 98.5396F, 1.9845F, 1.1892F, -0.8768F));
/* 263 */     PartDefinition gaikotu_r12_r1 = gaikotu_r3.m_171599_("gaikotu_r12_r1", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(10.7342F, 10.2575F, -6.4918F, 7.0F, 9.0F, 9.0F, new CubeDeformation(-0.01F)), 
/* 264 */         PartPose.m_171423_(-12.5797F, 52.6196F, 13.4713F, 0.6306F, -1.2956F, 2.5283F));
/* 265 */     PartDefinition gaikotu_r12_r2 = gaikotu_r3.m_171599_("gaikotu_r12_r2", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(-59.2892F, 5.7721F, -60.7196F, 7.0F, 9.0F, 9.0F, new CubeDeformation(-0.01F)), 
/* 266 */         PartPose.m_171423_(-7.1929F, 48.7745F, 25.0232F, -2.857F, 0.4258F, -2.8185F));
/* 267 */     PartDefinition gaikotu_r11_r3 = gaikotu_r3.m_171599_("gaikotu_r11_r3", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(25.4373F, -0.2497F, 6.4326F, 7.0F, 9.0F, 9.0F, new CubeDeformation(-0.01F)), 
/* 268 */         PartPose.m_171423_(-19.3802F, 44.0966F, -5.8448F, -0.3269F, -0.458F, 0.2102F));
/* 269 */     PartDefinition gaikotu_r12_r3 = gaikotu_r3.m_171599_("gaikotu_r12_r3", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(3.8886F, -2.5349F, -6.1274F, 7.0F, 9.0F, 7.0F, new CubeDeformation(-0.01F)), 
/* 270 */         PartPose.m_171423_(27.0887F, 67.5349F, 98.5396F, 2.6699F, 0.8571F, -0.1698F));
/* 271 */     PartDefinition gaikotu_r11_r4 = gaikotu_r3.m_171599_("gaikotu_r11_r4", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(5.3685F, 10.543F, -1.6019F, 7.0F, 9.0F, 7.0F, new CubeDeformation(-0.01F)), 
/* 272 */         PartPose.m_171423_(-12.5797F, 52.6196F, 13.4713F, 0.3205F, -0.85F, 2.946F));
/* 273 */     PartDefinition gaikotu_r11_r5 = gaikotu_r3.m_171599_("gaikotu_r11_r5", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(-31.5192F, -1.6455F, -81.4236F, 7.0F, 9.0F, 7.0F, new CubeDeformation(-0.01F)), 
/* 274 */         PartPose.m_171423_(-7.1929F, 48.7745F, 25.0232F, -2.8145F, -0.0388F, -2.9431F));
/* 275 */     PartDefinition gaikotu_r10_r6 = gaikotu_r3.m_171599_("gaikotu_r10_r6", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(12.5004F, 1.3515F, 17.3263F, 7.0F, 9.0F, 7.0F, new CubeDeformation(-0.01F)), 
/* 276 */         PartPose.m_171423_(-19.3802F, 44.0966F, -5.8448F, -0.2236F, -0.0015F, 0.0559F));
/* 277 */     PartDefinition bone2 = gaikotu2.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0714F, -18.7857F, 34.4286F));
/* 278 */     PartDefinition bone15_r1 = bone2.m_171599_("bone15_r1", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-10.4155F, -7.4445F, -12.1447F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 279 */         PartPose.m_171423_(0.4059F, 47.5349F, 29.2553F, 2.4057F, -0.9208F, 0.704F));
/* 280 */     PartDefinition bone14_r1 = bone2.m_171599_("bone14_r1", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-15.7508F, 5.2915F, -10.4044F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 281 */         PartPose.m_171423_(0.4057F, 32.6196F, -64.6073F, 0.3166F, 1.0798F, -2.9336F));
/* 282 */     PartDefinition bone14_r2 = bone2.m_171599_("bone14_r2", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(62.9575F, -1.365F, -50.9196F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 283 */         PartPose.m_171423_(0.4057F, 28.7745F, -51.8611F, -2.4949F, -1.019F, 2.6466F));
/* 284 */     PartDefinition bone13_r2 = bone2.m_171599_("bone13_r2", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-33.6639F, -5.1816F, -2.4634F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 285 */         PartPose.m_171423_(2.4057F, 24.0966F, -84.9877F, -0.5513F, 0.998F, -0.5525F));
/* 286 */     PartDefinition bone14_r3 = bone2.m_171599_("bone14_r3", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-9.8887F, -6.8449F, -6.9683F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 287 */         PartPose.m_171423_(0.4059F, 47.5349F, 29.2553F, 2.7469F, -0.404F, 0.175F));
/* 288 */     PartDefinition bone13_r3 = bone2.m_171599_("bone13_r3", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-12.059F, 6.2237F, -2.7019F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 289 */         PartPose.m_171423_(0.4057F, 32.6196F, -64.6073F, 0.2269F, 0.4308F, -3.0576F));
/* 290 */     PartDefinition bone13_r4 = bone2.m_171599_("bone13_r4", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(25.4024F, -5.58F, -82.314F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 291 */         PartPose.m_171423_(0.4057F, 28.7745F, -51.8611F, -2.725F, -0.4093F, 2.98F));
/* 292 */     PartDefinition bone12_r2 = bone2.m_171599_("bone12_r2", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-22.31F, -3.0014F, 14.7176F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 293 */         PartPose.m_171423_(2.4057F, 24.0966F, -84.9877F, -0.2532F, 0.4232F, -0.1181F));
/* 294 */     PartDefinition bone11_r2 = bone2.m_171599_("bone11_r2", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-11.5706F, -15.2804F, -16.7343F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 295 */         PartPose.m_171423_(0.0566F, -18.3204F, -61.1739F, 0.2746F, 0.4267F, 0.1038F));
/* 296 */     PartDefinition bone14_r4 = bone2.m_171599_("bone14_r4", CubeListBuilder.m_171558_().m_171514_(459, 484).m_171488_(-12.3742F, -13.6678F, 24.1763F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 297 */         PartPose.m_171423_(0.0566F, -18.3204F, -61.1739F, 2.9246F, 1.2609F, 2.9008F));
/* 298 */     PartDefinition bone13_r5 = bone2.m_171599_("bone13_r5", CubeListBuilder.m_171558_().m_171514_(468, 492).m_171488_(-14.1492F, -14.5702F, -26.0928F, 10.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 299 */         PartPose.m_171423_(0.0566F, -18.3204F, -61.1739F, 0.6264F, 1.2094F, 0.6068F));
/* 300 */     PartDefinition bone12_r3 = bone2.m_171599_("bone12_r3", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-11.429F, -15.3196F, -22.318F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 301 */         PartPose.m_171423_(0.0566F, -18.3204F, -61.1739F, 0.3401F, 0.8941F, 0.252F));
/* 302 */     PartDefinition bone11_r3 = bone2.m_171599_("bone11_r3", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(3.0442F, -11.6493F, -22.7996F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 303 */         PartPose.m_171423_(0.0566F, -18.3204F, -61.1739F, 0.1655F, -0.8941F, -0.252F));
/* 304 */     PartDefinition bone14_r5 = bone2.m_171599_("bone14_r5", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(7.0488F, -6.4325F, -10.8726F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 305 */         PartPose.m_171423_(0.4059F, 47.5349F, 29.2553F, 2.4756F, 0.8288F, -0.4603F));
/* 306 */     PartDefinition bone13_r6 = bone2.m_171599_("bone13_r6", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(11.1191F, 6.2476F, -6.8293F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 307 */         PartPose.m_171423_(0.4057F, 32.6196F, -64.6073F, 0.2188F, -0.8994F, 2.9098F));
/* 308 */     PartDefinition bone13_r7 = bone2.m_171599_("bone13_r7", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-59.1229F, 0.6492F, -60.8247F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 309 */         PartPose.m_171423_(0.4057F, 28.7745F, -51.8611F, -2.6661F, 0.8424F, -2.713F));
/* 310 */     PartDefinition bone12_r4 = bone2.m_171599_("bone12_r4", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(25.2331F, -4.4416F, 6.0469F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 311 */         PartPose.m_171423_(2.4057F, 24.0966F, -84.9877F, -0.4817F, -0.8788F, 0.3211F));
/* 312 */     PartDefinition bone13_r8 = bone2.m_171599_("bone13_r8", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(4.0987F, -6.4483F, -6.4132F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 313 */         PartPose.m_171423_(0.4059F, 47.5349F, 29.2553F, 2.7435F, 0.4239F, -0.1377F));
/* 314 */     PartDefinition bone12_r5 = bone2.m_171599_("bone12_r5", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(5.7797F, 6.6149F, -1.9159F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 315 */         PartPose.m_171423_(0.4057F, 32.6196F, -64.6073F, 0.2264F, -0.427F, 3.0143F));
/* 316 */     PartDefinition bone12_r6 = bone2.m_171599_("bone12_r6", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-31.63F, -5.1882F, -81.5525F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 317 */         PartPose.m_171423_(0.4057F, 28.7745F, -51.8611F, -2.7272F, 0.3982F, -2.9388F));
/* 318 */     PartDefinition bone11_r4 = bone2.m_171599_("bone11_r4", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(12.8684F, -2.6445F, 16.9954F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 319 */         PartPose.m_171423_(2.4057F, 24.0966F, -84.9877F, -0.2548F, -0.438F, 0.0777F));
/* 320 */     PartDefinition bone10_r3 = bone2.m_171599_("bone10_r3", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(3.6479F, -14.6905F, -16.4627F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 321 */         PartPose.m_171423_(0.0566F, -18.3204F, -61.1739F, 0.2739F, -0.421F, -0.1468F));
/* 322 */     PartDefinition bone13_r9 = bone2.m_171599_("bone13_r9", 
/* 323 */         CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(0.421F, -6.5449F, -4.6408F, 5.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(493, 495).m_171488_(-6.179F, -6.5449F, -4.6408F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 324 */         PartPose.m_171423_(0.4059F, 47.5349F, 29.2553F, 2.791F, 0.0774F, -0.0404F));
/* 325 */     PartDefinition bone12_r7 = bone2.m_171599_("bone12_r7", 
/* 326 */         CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(0.97F, 6.5795F, -0.0417F, 5.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(493, 495).m_171488_(-5.63F, 6.5795F, -0.0417F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 327 */         PartPose.m_171423_(0.4057F, 32.6196F, -64.6073F, 0.2185F, -0.0869F, 3.134F));
/* 328 */     PartDefinition bone12_r8 = bone2.m_171599_("bone12_r8", 
/* 329 */         CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(0.4898F, -6.0604F, -1.8452F, 5.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(493, 495).m_171488_(-6.1102F, -6.0604F, -1.8452F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 330 */         PartPose.m_171423_(0.2269F, 61.4747F, 27.7283F, -2.7917F, 0.0852F, -3.1227F));
/* 331 */     PartDefinition bone11_r5 = bone2.m_171599_("bone11_r5", 
/* 332 */         CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(0.6243F, -2.3607F, 20.2949F, 5.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(493, 495).m_171488_(-5.9757F, -2.3607F, 20.2949F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 333 */         PartPose.m_171423_(2.4057F, 24.0966F, -84.9877F, -0.2194F, -0.082F, 0.0299F));
/* 334 */     PartDefinition bone9_r2 = bone2.m_171599_("bone9_r2", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-1.0421F, -15.0878F, -13.6443F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 335 */         PartPose.m_171423_(0.0566F, -18.3204F, -61.1739F, 0.2623F, -0.0865F, -0.0114F));
/* 336 */     PartDefinition bone8_r2 = bone2.m_171599_("bone8_r2", CubeListBuilder.m_171558_().m_171514_(482, 496).m_171488_(-8.066F, -15.0768F, -13.5603F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 337 */         PartPose.m_171423_(0.0566F, -18.3204F, -61.1739F, 0.2619F, 0.0433F, 0.0057F));
/* 338 */     PartDefinition kuti2 = kuti.m_171599_("kuti2", CubeListBuilder.m_171558_(), PartPose.m_171423_(8.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
/* 339 */     PartDefinition gaikotu3 = kuti2.m_171599_("gaikotu3", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -4.4F, -14.1F, -0.0436F, 0.0F, 0.0F));
/* 340 */     PartDefinition gaikotu_r27 = gaikotu3.m_171599_("gaikotu_r27", CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-28.5F, -3.5735F, 1.4763F, 57.0F, 13.0F, 51.0F, new CubeDeformation(0.0F)), 
/* 341 */         PartPose.m_171423_(0.5F, -14.5004F, -0.5502F, 1.8326F, 0.0F, 0.0F));
/* 342 */     PartDefinition gaikotu_r28 = gaikotu3.m_171599_("gaikotu_r28", CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-28.0F, -11.0F, -3.634F, 57.0F, 13.0F, 18.0F, new CubeDeformation(0.1F)), 
/* 343 */         PartPose.m_171423_(0.0F, -2.0093F, -2.5431F, 1.0908F, 0.0F, 0.0F));
/* 344 */     PartDefinition gaikotu_r29 = gaikotu3.m_171599_("gaikotu_r29", 
/* 345 */         CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-24.0872F, 6.222F, -0.4147F, 48.0F, 12.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(24, 444).m_171488_(15.9128F, -3.778F, -0.4147F, 12.0F, 13.0F, 33.0F, new CubeDeformation(0.0F))
/* 346 */         .m_171514_(24, 444).m_171488_(-28.0872F, -3.778F, -0.4147F, 12.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171480_().m_171488_(-11.0872F, -3.778F, -16.9147F, 22.0F, 13.0F, 17.0F, new CubeDeformation(0.0F))
/* 347 */         .m_171555_(false), 
/* 348 */         PartPose.m_171423_(0.0872F, -11.303F, -37.0495F, 0.1309F, 0.0F, 0.0F));
/* 349 */     PartDefinition gaikotu_r30 = gaikotu3.m_171599_("gaikotu_r30", 
/* 350 */         CubeListBuilder.m_171558_().m_171514_(0, 422).m_171488_(25.0F, -14.499F, -6.9563F, 2.0F, 40.0F, 28.0F, new CubeDeformation(0.0F)).m_171514_(0, 422).m_171488_(-27.0F, -14.499F, -6.9563F, 2.0F, 40.0F, 28.0F, new CubeDeformation(0.0F)), 
/* 351 */         PartPose.m_171423_(0.0F, -36.7697F, -22.0961F, 0.0873F, 0.0F, 0.0F));
/* 352 */     PartDefinition gaikotu_r31 = gaikotu3.m_171599_("gaikotu_r31", CubeListBuilder.m_171558_().m_171514_(0, 464).m_171488_(-9.0872F, -3.478F, -19.3147F, 18.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 353 */         PartPose.m_171423_(0.0872F, -0.303F, -31.0495F, 0.1309F, 0.0F, 0.0F));
/* 354 */     PartDefinition gaikotu_r4 = gaikotu3.m_171599_("gaikotu_r4", CubeListBuilder.m_171558_(), PartPose.m_171423_(-19.0858F, -9.6F, -47.9858F, 0.0F, 0.4363F, 0.0F));
/* 355 */     PartDefinition gaikotu_r9_r7 = gaikotu_r4.m_171599_("gaikotu_r9_r7", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-17.0102F, 1.3227F, 8.191F, 13.0F, 9.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 356 */         PartPose.m_171423_(-0.3733F, 6.5512F, -7.6344F, 0.0924F, 0.6502F, 0.0924F));
/* 357 */     PartDefinition gaikotu_r8_r5 = gaikotu_r4.m_171599_("gaikotu_r8_r5", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-17.0102F, -10.6773F, 1.191F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 358 */         PartPose.m_171423_(-0.3733F, 6.5512F, -4.6344F, 0.0924F, 0.6502F, 0.0924F));
/* 359 */     PartDefinition gaikotu_r8_r6 = gaikotu_r4.m_171599_("gaikotu_r8_r6", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-7.8446F, 13.1311F, -19.6225F, 8.0F, 9.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 360 */         PartPose.m_171423_(11.4394F, -6.6385F, 19.7868F, 0.0924F, -0.0043F, 0.0924F));
/* 361 */     PartDefinition gaikotu_r7_r3 = gaikotu_r4.m_171599_("gaikotu_r7_r3", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-13.7328F, 1.1809F, -24.9874F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 362 */         PartPose.m_171423_(11.4394F, -6.6385F, 22.7868F, 0.0924F, -0.0043F, 0.0924F));
/* 363 */     PartDefinition gaikotu_r5 = gaikotu3.m_171599_("gaikotu_r5", CubeListBuilder.m_171558_(), PartPose.m_171423_(17.5F, -9.6F, -49.4F, 0.0F, -0.4363F, 0.0F));
/* 364 */     PartDefinition gaikotu_r11_r6 = gaikotu_r5.m_171599_("gaikotu_r11_r6", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(4.0102F, 1.3227F, 8.191F, 13.0F, 9.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 365 */         PartPose.m_171423_(2.4082F, 6.5512F, -7.0229F, 0.0924F, -0.6502F, -0.0924F));
/* 366 */     PartDefinition gaikotu_r10_r7 = gaikotu_r5.m_171599_("gaikotu_r10_r7", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(4.0102F, -10.6773F, 1.191F, 13.0F, 13.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 367 */         PartPose.m_171423_(2.4082F, 6.5512F, -4.0229F, 0.0924F, -0.6502F, -0.0924F));
/* 368 */     PartDefinition gaikotu_r10_r8 = gaikotu_r5.m_171599_("gaikotu_r10_r8", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(-0.4001F, 13.1311F, -19.3778F, 8.0F, 9.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 369 */         PartPose.m_171423_(-9.1598F, -6.6385F, 20.1536F, 0.0924F, 0.0043F, -0.0924F));
/* 370 */     PartDefinition gaikotu_r9_r8 = gaikotu_r5.m_171599_("gaikotu_r9_r8", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(0.4881F, 1.1809F, -24.7427F, 13.0F, 13.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 371 */         PartPose.m_171423_(-9.1598F, -6.6385F, 23.1536F, 0.0924F, 0.0043F, -0.0924F));
/* 372 */     PartDefinition bone3 = gaikotu3.m_171599_("bone3", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 10.4F, 22.1F));
/* 373 */     PartDefinition bone11_r6 = bone3.m_171599_("bone11_r6", CubeListBuilder.m_171558_().m_171514_(484, 490).m_171488_(-3.6024F, -10.4835F, 0.5711F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 374 */         PartPose.m_171423_(-15.5F, -21.7589F, -75.429F, 0.1309F, 0.4363F, 0.0873F));
/* 375 */     PartDefinition bone14_r6 = bone3.m_171599_("bone14_r6", CubeListBuilder.m_171558_().m_171514_(466, 479).m_171488_(-4.492F, -9.3876F, 1.8833F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 376 */         PartPose.m_171423_(23.7738F, -23.5667F, -60.8373F, 0.0436F, 1.8762F, 0.0F));
/* 377 */     PartDefinition bone13_r10 = bone3.m_171599_("bone13_r10", CubeListBuilder.m_171558_().m_171514_(466, 479).m_171488_(-13.1808F, -10.0967F, -2.8055F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 378 */         PartPose.m_171423_(-22.6F, -22.8989F, -68.729F, 0.2618F, 1.2654F, 0.2618F));
/* 379 */     PartDefinition bone12_r9 = bone3.m_171599_("bone12_r9", CubeListBuilder.m_171558_().m_171514_(481, 481).m_171488_(-3.9239F, -10.495F, -1.298F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 380 */         PartPose.m_171423_(-22.6F, -22.8989F, -68.729F, 0.1309F, 0.9163F, 0.1309F));
/* 381 */     PartDefinition bone11_r7 = bone3.m_171599_("bone11_r7", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.7761F, -9.825F, -1.198F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 382 */         PartPose.m_171423_(21.8734F, -22.9565F, -69.7104F, 0.1309F, -0.9163F, -0.1309F));
/* 383 */     PartDefinition bone10_r4 = bone3.m_171599_("bone10_r4", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-2.6976F, -9.9635F, 0.6711F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 384 */         PartPose.m_171423_(13.0F, -21.6689F, -76.229F, 0.1309F, -0.4363F, -0.0873F));
/* 385 */     PartDefinition bone9_r3 = bone3.m_171599_("bone9_r3", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.419F, -10.9809F, -0.5633F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 386 */         PartPose.m_171423_(4.0F, -20.9589F, -76.229F, 0.1309F, -0.0873F, 0.0F));
/* 387 */     PartDefinition bone8_r3 = bone3.m_171599_("bone8_r3", CubeListBuilder.m_171558_().m_171514_(482, 496).m_171488_(-3.6166F, -9.9761F, -0.5218F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 388 */         PartPose.m_171423_(-5.0F, -21.9589F, -76.229F, 0.1745F, 0.0436F, 0.0262F));
/* 389 */     PartDefinition gaikotu4 = kuti2.m_171599_("gaikotu4", CubeListBuilder.m_171558_(), PartPose.m_171423_(-0.0714F, -87.2143F, -16.4286F, 0.3054F, 0.0F, -3.1416F));
/* 390 */     PartDefinition gaikotu_r32 = gaikotu4.m_171599_("gaikotu_r32", 
/* 391 */         CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-22.0672F, -0.665F, 2.7592F, 44.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(24, 444).m_171488_(-28.0672F, -4.665F, 2.7592F, 13.0F, 13.0F, 33.0F, new CubeDeformation(0.0F))
/* 392 */         .m_171514_(24, 444).m_171488_(14.9328F, -4.665F, 2.7592F, 13.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171488_(-9.0672F, 7.024F, -9.2279F, 17.0F, 10.0F, 17.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171480_()
/* 393 */         .m_171488_(-11.0672F, -4.665F, -13.7408F, 22.0F, 13.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 394 */         PartPose.m_171423_(0.1387F, -33.2934F, -27.9564F, 0.2618F, 0.0F, 0.0F));
/* 395 */     PartDefinition gaikotu_r7 = gaikotu4.m_171599_("gaikotu_r7", CubeListBuilder.m_171558_(), PartPose.m_171423_(-19.0144F, -38.7857F, -35.6572F, 0.0F, 0.4363F, 0.0F));
/* 396 */     PartDefinition gaikotu_r10_r9 = gaikotu_r7.m_171599_("gaikotu_r10_r9", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-15.8616F, 7.3204F, -16.5881F, 13.0F, 10.0F, 16.0F, new CubeDeformation(-0.01F)).m_171514_(18, 449)
/* 397 */         .m_171488_(-15.8616F, -4.6796F, -23.5881F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), PartPose.m_171423_(14.104F, 5.4923F, 15.0737F, 0.2384F, 0.6308F, 0.2352F));
/* 398 */     PartDefinition gaikotu_r9_r9 = gaikotu_r7.m_171599_("gaikotu_r9_r9", 
/* 399 */         CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-10.9544F, 7.8879F, -11.563F, 8.0F, 10.0F, 16.0F, new CubeDeformation(-0.01F)).m_171514_(18, 449).m_171488_(-16.8427F, -4.0623F, -16.9279F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 400 */         PartPose.m_171423_(14.104F, 5.4923F, 15.0737F, 0.2102F, -0.0184F, 0.1465F));
/* 401 */     PartDefinition gaikotu_r9 = gaikotu4.m_171599_("gaikotu_r9", CubeListBuilder.m_171558_(), PartPose.m_171423_(17.5714F, -38.7857F, -37.0714F, 0.0F, -0.4363F, 0.0F));
/* 402 */     PartDefinition gaikotu_r12_r4 = gaikotu_r9.m_171599_("gaikotu_r12_r4", 
/* 403 */         CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(2.7994F, 7.3202F, -16.4689F, 13.0F, 10.0F, 11.0F, new CubeDeformation(-0.01F)).m_171514_(24, 473).m_171488_(2.7994F, -4.6798F, -23.4689F, 13.0F, 13.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 404 */         PartPose.m_171423_(-11.9473F, 5.4923F, 15.6284F, 0.2384F, -0.6308F, -0.2352F));
/* 405 */     PartDefinition gaikotu_r11_r7 = gaikotu_r9.m_171599_("gaikotu_r11_r7", 
/* 406 */         CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(2.8329F, 7.8819F, -11.5059F, 8.0F, 10.0F, 18.0F, new CubeDeformation(-0.01F)).m_171514_(24, 473).m_171488_(3.7211F, -4.0683F, -16.8708F, 13.0F, 13.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 407 */         PartPose.m_171423_(-11.9473F, 5.4923F, 15.6284F, 0.2102F, 0.0184F, -0.1465F));
/* 408 */     PartDefinition bone4 = gaikotu4.m_171599_("bone4", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0714F, -18.7857F, 34.4286F));
/* 409 */     PartDefinition bone12_r10 = bone4.m_171599_("bone12_r10", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-11.1549F, -13.5776F, -17.6942F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 410 */         PartPose.m_171423_(0.0672F, -14.5077F, -62.385F, 0.2746F, 0.4267F, 0.1038F));
/* 411 */     PartDefinition bone15_r2 = bone4.m_171599_("bone15_r2", CubeListBuilder.m_171558_().m_171514_(466, 479).m_171488_(-11.6677F, -11.8037F, 24.3183F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 412 */         PartPose.m_171423_(0.0672F, -14.5077F, -62.385F, 2.9246F, 1.2609F, 2.9008F));
/* 413 */     PartDefinition bone14_r7 = bone4.m_171599_("bone14_r7", CubeListBuilder.m_171558_().m_171514_(466, 479).m_171488_(-13.2131F, -12.826F, -26.3673F, 10.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 414 */         PartPose.m_171423_(0.0672F, -14.5077F, -62.385F, 0.6264F, 1.2094F, 0.6068F));
/* 415 */     PartDefinition bone13_r11 = bone4.m_171599_("bone13_r11", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-10.6753F, -13.5775F, -22.9432F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 416 */         PartPose.m_171423_(0.0672F, -14.5077F, -62.385F, 0.3401F, 0.8941F, 0.252F));
/* 417 */     PartDefinition bone12_r11 = bone4.m_171599_("bone12_r11", CubeListBuilder.m_171558_().m_171514_(477, 486).m_171488_(2.2776F, -10.8132F, -23.1724F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 418 */         PartPose.m_171423_(0.0672F, -14.5077F, -62.385F, 0.2092F, -0.8941F, -0.252F));
/* 419 */     PartDefinition bone11_r8 = bone4.m_171599_("bone11_r8", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(3.1412F, -12.9887F, -17.3798F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 420 */         PartPose.m_171423_(0.0672F, -14.5077F, -62.385F, 0.2739F, -0.421F, -0.1468F));
/* 421 */     PartDefinition bone10_r5 = bone4.m_171599_("bone10_r5", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-1.1256F, -13.3973F, -14.7069F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 422 */         PartPose.m_171423_(0.0672F, -14.5077F, -62.385F, 0.2623F, -0.0865F, -0.0114F));
/* 423 */     PartDefinition bone9_r4 = bone4.m_171599_("bone9_r4", CubeListBuilder.m_171558_().m_171514_(482, 496).m_171488_(-8.0401F, -13.3866F, -14.6265F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 424 */         PartPose.m_171423_(0.0672F, -14.5077F, -62.385F, 0.2619F, 0.0433F, 0.0057F));
/* 425 */     PartDefinition kuti3 = kuti.m_171599_("kuti3", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, 0.0F, 8.0F, 0.0F, 3.1416F, 0.0F));
/* 426 */     PartDefinition gaikotu5 = kuti3.m_171599_("gaikotu5", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -4.4F, -14.1F, -0.0436F, 0.0F, 0.0F));
/* 427 */     PartDefinition gaikotu_r33 = gaikotu5.m_171599_("gaikotu_r33", CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-28.5F, -3.5735F, 1.4763F, 57.0F, 13.0F, 51.0F, new CubeDeformation(0.0F)), 
/* 428 */         PartPose.m_171423_(0.5F, -14.5004F, -0.5502F, 1.8326F, 0.0F, 0.0F));
/* 429 */     PartDefinition gaikotu_r34 = gaikotu5.m_171599_("gaikotu_r34", CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-28.0F, -11.0F, -3.634F, 57.0F, 13.0F, 18.0F, new CubeDeformation(0.1F)), 
/* 430 */         PartPose.m_171423_(0.0F, -2.0093F, -2.5431F, 1.0908F, 0.0F, 0.0F));
/* 431 */     PartDefinition gaikotu_r35 = gaikotu5.m_171599_("gaikotu_r35", 
/* 432 */         CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-24.0872F, 6.222F, -0.4147F, 48.0F, 12.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(24, 444).m_171488_(15.9128F, -3.778F, -0.4147F, 12.0F, 13.0F, 33.0F, new CubeDeformation(0.0F))
/* 433 */         .m_171514_(24, 444).m_171488_(-28.0872F, -3.778F, -0.4147F, 12.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171480_().m_171488_(-11.0872F, -3.778F, -16.9147F, 22.0F, 13.0F, 17.0F, new CubeDeformation(0.0F))
/* 434 */         .m_171555_(false), 
/* 435 */         PartPose.m_171423_(0.0872F, -11.303F, -37.0495F, 0.1309F, 0.0F, 0.0F));
/* 436 */     PartDefinition gaikotu_r36 = gaikotu5.m_171599_("gaikotu_r36", 
/* 437 */         CubeListBuilder.m_171558_().m_171514_(94, 431).m_171488_(25.0F, -14.499F, -6.9563F, 2.0F, 40.0F, 28.0F, new CubeDeformation(0.0F)).m_171514_(0, 422).m_171488_(-27.0F, -14.499F, -6.9563F, 2.0F, 40.0F, 28.0F, new CubeDeformation(0.0F)), 
/* 438 */         PartPose.m_171423_(0.0F, -36.7697F, -22.0961F, 0.0873F, 0.0F, 0.0F));
/* 439 */     PartDefinition gaikotu_r37 = gaikotu5.m_171599_("gaikotu_r37", CubeListBuilder.m_171558_().m_171514_(0, 464).m_171488_(-9.0872F, -3.478F, -19.3147F, 18.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 440 */         PartPose.m_171423_(0.0872F, -0.303F, -31.0495F, 0.1309F, 0.0F, 0.0F));
/* 441 */     PartDefinition gaikotu_r10 = gaikotu5.m_171599_("gaikotu_r10", CubeListBuilder.m_171558_(), PartPose.m_171423_(-19.0858F, -9.6F, -47.9858F, 0.0F, 0.4363F, 0.0F));
/* 442 */     PartDefinition gaikotu_r10_r10 = gaikotu_r10.m_171599_("gaikotu_r10_r10", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-17.0102F, 1.3227F, 8.191F, 13.0F, 9.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 443 */         PartPose.m_171423_(-0.3733F, 6.5512F, -7.6344F, 0.0924F, 0.6502F, 0.0924F));
/* 444 */     PartDefinition gaikotu_r9_r10 = gaikotu_r10.m_171599_("gaikotu_r9_r10", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-17.0102F, -10.6773F, 4.191F, 13.0F, 13.0F, 13.0F, new CubeDeformation(-0.01F)), 
/* 445 */         PartPose.m_171423_(-0.3733F, 6.5512F, -4.6344F, 0.0924F, 0.6502F, 0.0924F));
/* 446 */     PartDefinition gaikotu_r9_r11 = gaikotu_r10.m_171599_("gaikotu_r9_r11", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-7.8446F, 13.1311F, -19.6225F, 8.0F, 9.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 447 */         PartPose.m_171423_(11.4394F, -6.6385F, 19.7868F, 0.0924F, -0.0043F, 0.0924F));
/* 448 */     PartDefinition gaikotu_r8_r7 = gaikotu_r10.m_171599_("gaikotu_r8_r7", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-13.7328F, 1.1809F, -24.9874F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 449 */         PartPose.m_171423_(11.4394F, -6.6385F, 22.7868F, 0.0924F, -0.0043F, 0.0924F));
/* 450 */     PartDefinition gaikotu_r11 = gaikotu5.m_171599_("gaikotu_r11", CubeListBuilder.m_171558_(), PartPose.m_171423_(17.5F, -9.6F, -49.4F, 0.0F, -0.4363F, 0.0F));
/* 451 */     PartDefinition gaikotu_r12_r5 = gaikotu_r11.m_171599_("gaikotu_r12_r5", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(4.0102F, 1.3227F, 8.191F, 13.0F, 9.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 452 */         PartPose.m_171423_(2.4082F, 6.5512F, -7.0229F, 0.0924F, -0.6502F, -0.0924F));
/* 453 */     PartDefinition gaikotu_r11_r8 = gaikotu_r11.m_171599_("gaikotu_r11_r8", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(4.0102F, -10.6773F, 1.191F, 13.0F, 13.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 454 */         PartPose.m_171423_(2.4082F, 6.5512F, -4.0229F, 0.0924F, -0.6502F, -0.0924F));
/* 455 */     PartDefinition gaikotu_r11_r9 = gaikotu_r11.m_171599_("gaikotu_r11_r9", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(-0.4001F, 13.1311F, -19.3778F, 8.0F, 9.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 456 */         PartPose.m_171423_(-9.1598F, -6.6385F, 20.1536F, 0.0924F, 0.0043F, -0.0924F));
/* 457 */     PartDefinition gaikotu_r10_r11 = gaikotu_r11.m_171599_("gaikotu_r10_r11", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(0.4881F, 1.1809F, -24.7427F, 13.0F, 13.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 458 */         PartPose.m_171423_(-9.1598F, -6.6385F, 23.1536F, 0.0924F, 0.0043F, -0.0924F));
/* 459 */     PartDefinition bone5 = gaikotu5.m_171599_("bone5", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 10.4F, 22.1F));
/* 460 */     PartDefinition bone12_r12 = bone5.m_171599_("bone12_r12", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.6024F, -10.4835F, 0.5711F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 461 */         PartPose.m_171423_(-15.5F, -21.7589F, -75.429F, 0.1309F, 0.4363F, 0.0873F));
/* 462 */     PartDefinition bone15_r3 = bone5.m_171599_("bone15_r3", CubeListBuilder.m_171558_().m_171514_(470, 477).m_171488_(-4.492F, -9.3876F, 1.8833F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 463 */         PartPose.m_171423_(23.7738F, -23.5667F, -60.8373F, 0.0436F, 1.8762F, 0.0F));
/* 464 */     PartDefinition bone14_r8 = bone5.m_171599_("bone14_r8", CubeListBuilder.m_171558_().m_171514_(470, 477).m_171488_(-13.1808F, -10.0967F, -2.8055F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 465 */         PartPose.m_171423_(-22.6F, -22.8989F, -68.729F, 0.2618F, 1.2654F, 0.2618F));
/* 466 */     PartDefinition bone13_r12 = bone5.m_171599_("bone13_r12", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.9239F, -10.495F, -1.298F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 467 */         PartPose.m_171423_(-22.6F, -22.8989F, -68.729F, 0.1309F, 0.9163F, 0.1309F));
/* 468 */     PartDefinition bone12_r13 = bone5.m_171599_("bone12_r13", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.7761F, -9.825F, -1.198F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 469 */         PartPose.m_171423_(21.8734F, -22.9565F, -69.7104F, 0.1309F, -0.9163F, -0.1309F));
/* 470 */     PartDefinition bone11_r9 = bone5.m_171599_("bone11_r9", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-2.6976F, -9.9635F, 0.6711F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 471 */         PartPose.m_171423_(13.0F, -21.6689F, -76.229F, 0.1309F, -0.4363F, -0.0873F));
/* 472 */     PartDefinition bone10_r6 = bone5.m_171599_("bone10_r6", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.419F, -10.9809F, -0.5633F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 473 */         PartPose.m_171423_(4.0F, -20.9589F, -76.229F, 0.1309F, -0.0873F, 0.0F));
/* 474 */     PartDefinition bone9_r5 = bone5.m_171599_("bone9_r5", CubeListBuilder.m_171558_().m_171514_(482, 496).m_171488_(-3.6166F, -9.9761F, -0.5218F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 475 */         PartPose.m_171423_(-5.0F, -21.9589F, -76.229F, 0.1745F, 0.0436F, 0.0262F));
/* 476 */     PartDefinition gaikotu6 = kuti3.m_171599_("gaikotu6", CubeListBuilder.m_171558_(), PartPose.m_171423_(-0.0714F, -90.2143F, -16.4286F, 0.3054F, 0.0F, -3.1416F));
/* 477 */     PartDefinition gaikotu_r38 = gaikotu6.m_171599_("gaikotu_r38", 
/* 478 */         CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-22.0743F, -3.3824F, 4.0323F, 44.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(24, 444).m_171488_(-28.0743F, -7.3824F, 4.0323F, 13.0F, 13.0F, 33.0F, new CubeDeformation(0.0F))
/* 479 */         .m_171514_(24, 444).m_171488_(14.9257F, -7.3824F, 4.0323F, 13.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171488_(-9.0743F, 4.3067F, -7.9548F, 17.0F, 10.0F, 17.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171480_()
/* 480 */         .m_171488_(-11.0743F, -7.3824F, -12.4677F, 22.0F, 13.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 481 */         PartPose.m_171423_(0.1457F, -33.2943F, -27.9619F, 0.2618F, 0.0F, 0.0F));
/* 482 */     PartDefinition gaikotu_r12 = gaikotu6.m_171599_("gaikotu_r12", CubeListBuilder.m_171558_(), PartPose.m_171423_(-19.0144F, -38.7857F, -35.6572F, 0.0F, 0.4363F, 0.0F));
/* 483 */     PartDefinition gaikotu_r11_r10 = gaikotu_r12.m_171599_("gaikotu_r11_r10", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-16.8769F, 4.5441F, -16.0722F, 13.0F, 10.0F, 16.0F, new CubeDeformation(-0.01F)).m_171514_(18, 449)
/* 484 */         .m_171488_(-16.8769F, -7.4559F, -23.0722F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), PartPose.m_171423_(14.1127F, 5.4914F, 15.0718F, 0.2384F, 0.6308F, 0.2352F));
/* 485 */     PartDefinition gaikotu_r10_r12 = gaikotu_r12.m_171599_("gaikotu_r10_r12", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-11.6032F, 5.1637F, -10.4846F, 8.0F, 10.0F, 16.0F, new CubeDeformation(-0.01F)).m_171514_(18, 449)
/* 486 */         .m_171488_(-17.4914F, -6.7865F, -15.8495F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), PartPose.m_171423_(14.1127F, 5.4914F, 15.0718F, 0.2102F, -0.0184F, 0.1465F));
/* 487 */     PartDefinition gaikotu_r13 = gaikotu6.m_171599_("gaikotu_r13", CubeListBuilder.m_171558_(), PartPose.m_171423_(17.5714F, -38.7857F, -37.0714F, 0.0F, -0.4363F, 0.0F));
/* 488 */     PartDefinition gaikotu_r13_r2 = gaikotu_r13.m_171599_("gaikotu_r13_r2", 
/* 489 */         CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(3.8082F, 4.5438F, -15.9405F, 13.0F, 10.0F, 11.0F, new CubeDeformation(-0.01F)).m_171514_(24, 473).m_171488_(3.8082F, -7.4562F, -22.9405F, 13.0F, 13.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 490 */         PartPose.m_171423_(-11.9432F, 5.4914F, 15.6205F, 0.2384F, -0.6308F, -0.2352F));
/* 491 */     PartDefinition gaikotu_r12_r6 = gaikotu_r13.m_171599_("gaikotu_r12_r6", 
/* 492 */         CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(3.4689F, 5.1571F, -10.4215F, 8.0F, 10.0F, 18.0F, new CubeDeformation(-0.01F)).m_171514_(24, 473).m_171488_(4.3571F, -6.7931F, -15.7865F, 13.0F, 13.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 493 */         PartPose.m_171423_(-11.9432F, 5.4914F, 15.6205F, 0.2102F, 0.0184F, -0.1465F));
/* 494 */     PartDefinition bone6 = gaikotu6.m_171599_("bone6", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0714F, -18.7857F, 34.4286F));
/* 495 */     PartDefinition bone13_r13 = bone6.m_171599_("bone13_r13", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-11.6579F, -16.3104F, -16.561F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 496 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2746F, 0.4267F, 0.1038F));
/* 497 */     PartDefinition bone16_r1 = bone6.m_171599_("bone16_r1", CubeListBuilder.m_171558_().m_171514_(470, 477).m_171488_(-12.3818F, -14.7157F, 24.1924F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 498 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 2.9246F, 1.2609F, 2.9008F));
/* 499 */     PartDefinition bone15_r4 = bone6.m_171599_("bone15_r4", CubeListBuilder.m_171558_().m_171514_(470, 477).m_171488_(-14.3033F, -15.6068F, -26.0773F, 10.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 500 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.6264F, 1.2094F, 0.6068F));
/* 501 */     PartDefinition bone14_r9 = bone6.m_171599_("bone14_r9", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-11.5513F, -16.3564F, -22.2252F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 502 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.3401F, 0.8941F, 0.252F));
/* 503 */     PartDefinition bone13_r14 = bone6.m_171599_("bone13_r14", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(3.1451F, -14.6198F, -22.622F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 504 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2528F, -0.8941F, -0.252F));
/* 505 */     PartDefinition bone12_r14 = bone6.m_171599_("bone12_r14", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(3.7443F, -15.7204F, -16.2939F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 506 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2739F, -0.421F, -0.1468F));
/* 507 */     PartDefinition bone11_r10 = bone6.m_171599_("bone11_r10", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-1.0535F, -16.115F, -13.4365F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 508 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2623F, -0.0865F, -0.0114F));
/* 509 */     PartDefinition bone10_r7 = bone6.m_171599_("bone10_r7", CubeListBuilder.m_171558_().m_171514_(482, 496).m_171488_(-8.0867F, -16.1042F, -13.3546F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 510 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2619F, 0.0433F, 0.0057F));
/* 511 */     PartDefinition kuti4 = kuti.m_171599_("kuti4", CubeListBuilder.m_171558_(), PartPose.m_171423_(-8.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
/* 512 */     PartDefinition gaikotu7 = kuti4.m_171599_("gaikotu7", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -4.4F, -14.1F, -0.0436F, 0.0F, 0.0F));
/* 513 */     PartDefinition gaikotu_r39 = gaikotu7.m_171599_("gaikotu_r39", CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-28.5F, -3.5735F, 1.4763F, 57.0F, 13.0F, 51.0F, new CubeDeformation(0.0F)), 
/* 514 */         PartPose.m_171423_(0.5F, -14.5004F, -0.5502F, 1.8326F, 0.0F, 0.0F));
/* 515 */     PartDefinition gaikotu_r40 = gaikotu7.m_171599_("gaikotu_r40", CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-28.0F, -11.0F, -3.634F, 57.0F, 13.0F, 18.0F, new CubeDeformation(0.1F)), 
/* 516 */         PartPose.m_171423_(0.0F, -2.0093F, -2.5431F, 1.0908F, 0.0F, 0.0F));
/* 517 */     PartDefinition gaikotu_r41 = gaikotu7.m_171599_("gaikotu_r41", 
/* 518 */         CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-24.0872F, 6.222F, -0.4147F, 48.0F, 12.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(24, 444).m_171488_(15.9128F, -3.778F, -0.4147F, 12.0F, 13.0F, 33.0F, new CubeDeformation(0.0F))
/* 519 */         .m_171514_(24, 444).m_171488_(-28.0872F, -3.778F, -0.4147F, 12.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171480_().m_171488_(-11.0872F, -3.778F, -16.9147F, 22.0F, 13.0F, 17.0F, new CubeDeformation(0.0F))
/* 520 */         .m_171555_(false), 
/* 521 */         PartPose.m_171423_(0.0872F, -11.303F, -37.0495F, 0.1309F, 0.0F, 0.0F));
/* 522 */     PartDefinition gaikotu_r42 = gaikotu7.m_171599_("gaikotu_r42", 
/* 523 */         CubeListBuilder.m_171558_().m_171514_(0, 422).m_171488_(25.0F, -14.499F, -6.9563F, 2.0F, 40.0F, 28.0F, new CubeDeformation(0.0F)).m_171514_(0, 422).m_171488_(-27.0F, -14.499F, -6.9563F, 2.0F, 40.0F, 28.0F, new CubeDeformation(0.0F)), 
/* 524 */         PartPose.m_171423_(0.0F, -36.7697F, -22.0961F, 0.0873F, 0.0F, 0.0F));
/* 525 */     PartDefinition gaikotu_r43 = gaikotu7.m_171599_("gaikotu_r43", CubeListBuilder.m_171558_().m_171514_(0, 464).m_171488_(-9.0872F, -3.478F, -19.3147F, 18.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)), 
/* 526 */         PartPose.m_171423_(0.0872F, -0.303F, -31.0495F, 0.1309F, 0.0F, 0.0F));
/* 527 */     PartDefinition gaikotu_r14 = gaikotu7.m_171599_("gaikotu_r14", CubeListBuilder.m_171558_(), PartPose.m_171423_(-19.0858F, -9.6F, -47.9858F, 0.0F, 0.4363F, 0.0F));
/* 528 */     PartDefinition gaikotu_r11_r11 = gaikotu_r14.m_171599_("gaikotu_r11_r11", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-17.0102F, 1.3227F, 8.191F, 13.0F, 9.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 529 */         PartPose.m_171423_(-0.3733F, 6.5512F, -7.6344F, 0.0924F, 0.6502F, 0.0924F));
/* 530 */     PartDefinition gaikotu_r10_r13 = gaikotu_r14.m_171599_("gaikotu_r10_r13", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-17.0102F, -10.6773F, 1.191F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 531 */         PartPose.m_171423_(-0.3733F, 6.5512F, -4.6344F, 0.0924F, 0.6502F, 0.0924F));
/* 532 */     PartDefinition gaikotu_r10_r14 = gaikotu_r14.m_171599_("gaikotu_r10_r14", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-7.8446F, 13.1311F, -19.6225F, 8.0F, 9.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 533 */         PartPose.m_171423_(11.4394F, -6.6385F, 19.7868F, 0.0924F, -0.0043F, 0.0924F));
/* 534 */     PartDefinition gaikotu_r9_r12 = gaikotu_r14.m_171599_("gaikotu_r9_r12", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-13.7328F, 1.1809F, -24.9874F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 535 */         PartPose.m_171423_(11.4394F, -6.6385F, 22.7868F, 0.0924F, -0.0043F, 0.0924F));
/* 536 */     PartDefinition gaikotu_r15 = gaikotu7.m_171599_("gaikotu_r15", CubeListBuilder.m_171558_(), PartPose.m_171423_(17.5F, -9.6F, -49.4F, 0.0F, -0.4363F, 0.0F));
/* 537 */     PartDefinition gaikotu_r13_r3 = gaikotu_r15.m_171599_("gaikotu_r13_r3", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(4.0102F, 1.3227F, 8.191F, 13.0F, 9.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 538 */         PartPose.m_171423_(2.4082F, 6.5512F, -7.0229F, 0.0924F, -0.6502F, -0.0924F));
/* 539 */     PartDefinition gaikotu_r12_r7 = gaikotu_r15.m_171599_("gaikotu_r12_r7", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(4.0102F, -10.6773F, 1.191F, 13.0F, 13.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 540 */         PartPose.m_171423_(2.4082F, 6.5512F, -4.0229F, 0.0924F, -0.6502F, -0.0924F));
/* 541 */     PartDefinition gaikotu_r12_r8 = gaikotu_r15.m_171599_("gaikotu_r12_r8", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(-0.4001F, 13.1311F, -19.3778F, 8.0F, 9.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 542 */         PartPose.m_171423_(-9.1598F, -6.6385F, 20.1536F, 0.0924F, 0.0043F, -0.0924F));
/* 543 */     PartDefinition gaikotu_r11_r12 = gaikotu_r15.m_171599_("gaikotu_r11_r12", CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(0.4881F, 1.1809F, -24.7427F, 13.0F, 13.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 544 */         PartPose.m_171423_(-9.1598F, -6.6385F, 23.1536F, 0.0924F, 0.0043F, -0.0924F));
/* 545 */     PartDefinition bone8 = gaikotu7.m_171599_("bone8", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 10.4F, 22.1F));
/* 546 */     PartDefinition bone13_r15 = bone8.m_171599_("bone13_r15", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.6024F, -10.4835F, 0.5711F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 547 */         PartPose.m_171423_(-15.5F, -21.7589F, -75.429F, 0.1309F, 0.4363F, 0.0873F));
/* 548 */     PartDefinition bone16_r2 = bone8.m_171599_("bone16_r2", CubeListBuilder.m_171558_().m_171514_(479, 479).m_171488_(-4.492F, -9.3876F, 1.8833F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 549 */         PartPose.m_171423_(23.7738F, -23.5667F, -60.8373F, 0.0436F, 1.8762F, 0.0F));
/* 550 */     PartDefinition bone15_r5 = bone8.m_171599_("bone15_r5", CubeListBuilder.m_171558_().m_171514_(466, 484).m_171488_(-13.1808F, -10.0967F, -2.8055F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 551 */         PartPose.m_171423_(-22.6F, -22.8989F, -68.729F, 0.2618F, 1.2654F, 0.2618F));
/* 552 */     PartDefinition bone14_r10 = bone8.m_171599_("bone14_r10", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.9239F, -10.495F, -1.298F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 553 */         PartPose.m_171423_(-22.6F, -22.8989F, -68.729F, 0.1309F, 0.9163F, 0.1309F));
/* 554 */     PartDefinition bone13_r16 = bone8.m_171599_("bone13_r16", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.7761F, -9.825F, -1.198F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 555 */         PartPose.m_171423_(21.8734F, -22.9565F, -69.7104F, 0.1309F, -0.9163F, -0.1309F));
/* 556 */     PartDefinition bone12_r15 = bone8.m_171599_("bone12_r15", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-2.6976F, -9.9635F, 0.6711F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 557 */         PartPose.m_171423_(13.0F, -21.6689F, -76.229F, 0.1309F, -0.4363F, -0.0873F));
/* 558 */     PartDefinition bone11_r11 = bone8.m_171599_("bone11_r11", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-3.419F, -10.9809F, -0.5633F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 559 */         PartPose.m_171423_(4.0F, -20.9589F, -76.229F, 0.1309F, -0.0873F, 0.0F));
/* 560 */     PartDefinition bone10_r8 = bone8.m_171599_("bone10_r8", CubeListBuilder.m_171558_().m_171514_(482, 496).m_171488_(-3.6166F, -9.9761F, -0.5218F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 561 */         PartPose.m_171423_(-5.0F, -21.9589F, -76.229F, 0.1745F, 0.0436F, 0.0262F));
/* 562 */     PartDefinition gaikotu8 = kuti4.m_171599_("gaikotu8", CubeListBuilder.m_171558_(), PartPose.m_171423_(-0.0714F, -90.2143F, -16.4286F, 0.3054F, 0.0F, -3.1416F));
/* 563 */     PartDefinition gaikotu_r44 = gaikotu8.m_171599_("gaikotu_r44", 
/* 564 */         CubeListBuilder.m_171558_().m_171514_(24, 444).m_171488_(-22.0743F, -3.3824F, 4.0323F, 44.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(24, 444).m_171488_(-28.0743F, -7.3824F, 4.0323F, 13.0F, 13.0F, 33.0F, new CubeDeformation(0.0F))
/* 565 */         .m_171514_(24, 444).m_171488_(14.9257F, -7.3824F, 4.0323F, 13.0F, 13.0F, 33.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171488_(-9.0743F, 4.3067F, -7.9548F, 17.0F, 10.0F, 17.0F, new CubeDeformation(0.0F)).m_171514_(0, 464).m_171480_()
/* 566 */         .m_171488_(-11.0743F, -7.3824F, -12.4677F, 22.0F, 13.0F, 17.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 567 */         PartPose.m_171423_(0.1457F, -33.2943F, -27.9619F, 0.2618F, 0.0F, 0.0F));
/* 568 */     PartDefinition gaikotu_r16 = gaikotu8.m_171599_("gaikotu_r16", CubeListBuilder.m_171558_(), PartPose.m_171423_(-19.0144F, -38.7857F, -35.6572F, 0.0F, 0.4363F, 0.0F));
/* 569 */     PartDefinition gaikotu_r45 = gaikotu_r16.m_171599_("gaikotu_r45", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-16.8769F, 4.5441F, -16.0722F, 13.0F, 10.0F, 16.0F, new CubeDeformation(-0.01F)).m_171514_(18, 449).m_171488_(-16.8769F, -7.4559F, -23.0722F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 570 */         PartPose.m_171423_(14.1127F, 5.4914F, 15.0718F, 0.2384F, 0.6308F, 0.2352F));
/* 571 */     PartDefinition gaikotu_r46 = gaikotu_r16.m_171599_("gaikotu_r46", CubeListBuilder.m_171558_().m_171514_(18, 449).m_171488_(-11.6032F, 5.1637F, -10.4846F, 8.0F, 10.0F, 16.0F, new CubeDeformation(-0.01F)).m_171514_(18, 449).m_171488_(-17.4914F, -6.7865F, -15.8495F, 13.0F, 13.0F, 16.0F, new CubeDeformation(-0.01F)), 
/* 572 */         PartPose.m_171423_(14.1127F, 5.4914F, 15.0718F, 0.2102F, -0.0184F, 0.1465F));
/* 573 */     PartDefinition gaikotu_r17 = gaikotu8.m_171599_("gaikotu_r17", CubeListBuilder.m_171558_(), PartPose.m_171423_(17.5714F, -38.7857F, -37.0714F, 0.0F, -0.4363F, 0.0F));
/* 574 */     PartDefinition gaikotu_r47 = gaikotu_r17.m_171599_("gaikotu_r47", 
/* 575 */         CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(3.8082F, 4.5438F, -15.9405F, 13.0F, 10.0F, 11.0F, new CubeDeformation(-0.01F)).m_171514_(24, 473).m_171488_(3.8082F, -7.4562F, -22.9405F, 13.0F, 13.0F, 11.0F, new CubeDeformation(-0.01F)), 
/* 576 */         PartPose.m_171423_(-11.9432F, 5.4914F, 15.6205F, 0.2384F, -0.6308F, -0.2352F));
/* 577 */     PartDefinition gaikotu_r48 = gaikotu_r17.m_171599_("gaikotu_r48", 
/* 578 */         CubeListBuilder.m_171558_().m_171514_(24, 473).m_171488_(3.4689F, 5.1571F, -10.4215F, 8.0F, 10.0F, 18.0F, new CubeDeformation(-0.01F)).m_171514_(24, 473).m_171488_(4.3571F, -6.7931F, -15.7865F, 13.0F, 13.0F, 18.0F, new CubeDeformation(-0.01F)), 
/* 579 */         PartPose.m_171423_(-11.9432F, 5.4914F, 15.6205F, 0.2102F, 0.0184F, -0.1465F));
/* 580 */     PartDefinition bone9 = gaikotu8.m_171599_("bone9", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0714F, -18.7857F, 34.4286F));
/* 581 */     PartDefinition gaikotu_r49 = bone9.m_171599_("gaikotu_r49", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-11.6579F, -16.3104F, -16.561F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 582 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2746F, 0.4267F, 0.1038F));
/* 583 */     PartDefinition gaikotu_r50 = bone9.m_171599_("gaikotu_r50", CubeListBuilder.m_171558_().m_171514_(466, 484).m_171488_(-12.3818F, -14.7157F, 24.1924F, 9.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 584 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 2.9246F, 1.2609F, 2.9008F));
/* 585 */     PartDefinition gaikotu_r51 = bone9.m_171599_("gaikotu_r51", CubeListBuilder.m_171558_().m_171514_(479, 479).m_171488_(-14.3033F, -15.6068F, -26.0773F, 10.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 586 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.6264F, 1.2094F, 0.6068F));
/* 587 */     PartDefinition gaikotu_r52 = bone9.m_171599_("gaikotu_r52", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-11.5513F, -16.3564F, -22.2252F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 588 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.3401F, 0.8941F, 0.252F));
/* 589 */     PartDefinition gaikotu_r53 = bone9.m_171599_("gaikotu_r53", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(3.1451F, -14.6198F, -22.622F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 590 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2528F, -0.8941F, -0.252F));
/* 591 */     PartDefinition gaikotu_r54 = bone9.m_171599_("gaikotu_r54", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(3.7443F, -15.7204F, -16.2939F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 592 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2739F, -0.421F, -0.1468F));
/* 593 */     PartDefinition gaikotu_r55 = bone9.m_171599_("gaikotu_r55", CubeListBuilder.m_171558_().m_171514_(493, 495).m_171488_(-1.0535F, -16.115F, -13.4365F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 594 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2623F, -0.0865F, -0.0114F));
/* 595 */     PartDefinition gaikotu_r56 = bone9.m_171599_("gaikotu_r56", CubeListBuilder.m_171558_().m_171514_(482, 496).m_171488_(-8.0867F, -16.1042F, -13.3546F, 8.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 596 */         PartPose.m_171423_(0.0743F, -14.5086F, -62.3904F, 0.2619F, 0.0433F, 0.0057F));
/* 597 */     PartDefinition tree = partdefinition.m_171599_("tree", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 598 */     PartDefinition tree1 = tree.m_171599_("tree1", CubeListBuilder.m_171558_().m_171514_(45, 460).m_171488_(67.0366F, -32.0F, -70.1388F, 4.0F, 48.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(-8.0F, 0.0F, 8.0F));
/* 599 */     PartDefinition bone_r6_r3_r1 = tree1.m_171599_("bone_r6_r3_r1", CubeListBuilder.m_171558_().m_171514_(45, 460).m_171488_(67.0366F, -32.0F, -70.1388F, 4.0F, 24.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 600 */         PartPose.m_171423_(-17.4704F, -56.9474F, -79.507F, 0.7854F, -0.7854F, 0.0F));
/* 601 */     PartDefinition bone_r6_r4_r1 = tree1.m_171599_("bone_r6_r4_r1", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)), 
/* 602 */         PartPose.m_171423_(81.4153F, -31.3934F, -80.7601F, 1.8557F, -1.0228F, -1.2859F));
/* 603 */     PartDefinition bone_r6_r5_r1 = tree1.m_171599_("bone_r6_r5_r1", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)), 
/* 604 */         PartPose.m_171423_(81.4153F, -31.3934F, -80.7601F, 0.5299F, -0.147F, 0.5299F));
/* 605 */     PartDefinition bone_r6_r3_r2 = tree1.m_171599_("bone_r6_r3_r2", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)), 
/* 606 */         PartPose.m_171423_(69.0366F, -32.0F, -68.1388F, 0.0F, -0.7854F, 0.0F));
/* 607 */     PartDefinition tree2 = tree.m_171599_("tree2", CubeListBuilder.m_171558_().m_171514_(45, 460).m_171480_().m_171488_(-63.0366F, -32.0F, -62.1388F, 4.0F, 48.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 608 */     PartDefinition bone_r6_r3_r3 = tree2.m_171599_("bone_r6_r3_r3", CubeListBuilder.m_171558_().m_171514_(45, 460).m_171480_().m_171488_(-71.0366F, -32.0F, -70.1388F, 4.0F, 24.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 609 */         PartPose.m_171423_(25.4704F, -56.9474F, -71.507F, 0.7854F, 0.7854F, 0.0F));
/* 610 */     PartDefinition bone_r6_r4_r2 = tree2.m_171599_("bone_r6_r4_r2", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171480_().m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 611 */         PartPose.m_171423_(-73.4153F, -31.3934F, -72.7601F, 1.8557F, 1.0228F, 1.2859F));
/* 612 */     PartDefinition bone_r6_r5_r2 = tree2.m_171599_("bone_r6_r5_r2", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171480_().m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 613 */         PartPose.m_171423_(-73.4153F, -31.3934F, -72.7601F, 0.5299F, 0.147F, -0.5299F));
/* 614 */     PartDefinition bone_r6_r3_r4 = tree2.m_171599_("bone_r6_r3_r4", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171480_().m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 615 */         PartPose.m_171423_(-61.0366F, -32.0F, -60.1388F, 0.0F, 0.7854F, 0.0F));
/* 616 */     PartDefinition tree3 = tree.m_171599_("tree3", CubeListBuilder.m_171558_().m_171514_(45, 460).m_171480_().m_171488_(-63.0366F, -32.0F, 58.1388F, 4.0F, 48.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 617 */     PartDefinition bone_r6_r3_r5 = tree3.m_171599_("bone_r6_r3_r5", CubeListBuilder.m_171558_().m_171514_(45, 460).m_171480_().m_171488_(-71.0366F, -32.0F, 66.1388F, 4.0F, 24.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 618 */         PartPose.m_171423_(25.4704F, -56.9474F, 71.507F, -0.7854F, -0.7854F, 0.0F));
/* 619 */     PartDefinition bone_r6_r4_r3 = tree3.m_171599_("bone_r6_r4_r3", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171480_().m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 620 */         PartPose.m_171423_(-73.4153F, -31.3934F, 72.7601F, -1.8557F, -1.0228F, 1.2859F));
/* 621 */     PartDefinition bone_r6_r5_r3 = tree3.m_171599_("bone_r6_r5_r3", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171480_().m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 622 */         PartPose.m_171423_(-73.4153F, -31.3934F, 72.7601F, -0.5299F, -0.147F, -0.5299F));
/* 623 */     PartDefinition bone_r6_r3_r6 = tree3.m_171599_("bone_r6_r3_r6", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171480_().m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 624 */         PartPose.m_171423_(-61.0366F, -32.0F, 60.1388F, 0.0F, -0.7854F, 0.0F));
/* 625 */     PartDefinition tree4 = tree.m_171599_("tree4", CubeListBuilder.m_171558_().m_171514_(45, 460).m_171488_(59.0366F, -32.0F, 58.1388F, 4.0F, 48.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 626 */     PartDefinition bone_r6_r3_r7 = tree4.m_171599_("bone_r6_r3_r7", CubeListBuilder.m_171558_().m_171514_(45, 460).m_171488_(67.0366F, -32.0F, 66.1388F, 4.0F, 24.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 627 */         PartPose.m_171423_(-25.4704F, -56.9474F, 71.507F, -0.7854F, 0.7854F, 0.0F));
/* 628 */     PartDefinition bone_r6_r4_r4 = tree4.m_171599_("bone_r6_r4_r4", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)), 
/* 629 */         PartPose.m_171423_(73.4153F, -31.3934F, 72.7601F, -1.8557F, 1.0228F, -1.2859F));
/* 630 */     PartDefinition bone_r6_r5_r4 = tree4.m_171599_("bone_r6_r5_r4", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)), 
/* 631 */         PartPose.m_171423_(73.4153F, -31.3934F, 72.7601F, -0.5299F, 0.147F, 0.5299F));
/* 632 */     PartDefinition bone_r6_r3_r8 = tree4.m_171599_("bone_r6_r3_r8", CubeListBuilder.m_171558_().m_171514_(256, 480).m_171488_(-16.0F, -16.0F, 0.0F, 32.0F, 32.0F, 0.0F, new CubeDeformation(0.0F)), 
/* 633 */         PartPose.m_171423_(61.0366F, -32.0F, 60.1388F, 0.0F, 0.7854F, 0.0F));
/* 634 */     return LayerDefinition.m_171565_(meshdefinition, 512, 512);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 639 */     this.shrine.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 640 */     this.tree.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelmalevolent_shrine.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */