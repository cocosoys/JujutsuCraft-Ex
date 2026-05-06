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
/*     */ public class ModelGaruda2<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "model_garuda_2"), "main");
/*     */   public final ModelPart BodyMain;
/*     */   
/*     */   public ModelGaruda2(ModelPart root) {
/*  28 */     this.BodyMain = root.m_171324_("BodyMain");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/*  32 */     MeshDefinition meshdefinition = new MeshDefinition();
/*  33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/*  34 */     PartDefinition BodyMain = partdefinition.m_171599_("BodyMain", CubeListBuilder.m_171558_(), PartPose.m_171423_(1.0F, 19.0F, 0.0F, -0.0894F, -0.2173F, 0.0193F));
/*  35 */     PartDefinition Head = BodyMain.m_171599_("Head", 
/*  36 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.5F, -2.3F, -6.3622F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(16, 0).m_171488_(-1.5F, -1.1F, -8.3622F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(22, 5)
/*  37 */         .m_171488_(-1.5F, -1.1F, -8.3622F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.05F)).m_171514_(0, 0).m_171488_(-2.9F, -1.3F, -4.3622F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171480_()
/*  38 */         .m_171488_(1.9F, -1.3F, -4.3622F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/*  39 */         PartPose.m_171423_(-0.882F, -5.219F, -1.4959F, 1.2412F, -0.1172F, -0.3295F));
/*  40 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", 
/*  41 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.5F, -2.486F, -6.6443F, 3.0F, 1.0F, 10.0F, new CubeDeformation(-0.4F)).m_171514_(0, 0).m_171488_(-1.5F, -2.714F, -6.5557F, 3.0F, 1.0F, 10.0F, new CubeDeformation(-0.4F)), 
/*  42 */         PartPose.m_171423_(0.0F, 0.2932F, -10.801F, -2.4435F, 0.0F, 0.0F));
/*  43 */     PartDefinition Body1 = BodyMain.m_171599_("Body1", 
/*  44 */         CubeListBuilder.m_171558_().m_171514_(1, 24).m_171488_(-2.0F, -2.3483F, -0.8933F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-2.0F, -2.3483F, 2.6067F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  45 */         PartPose.m_171423_(-0.882F, -4.6707F, -1.4648F, -0.0511F, 0.0831F, -0.0875F));
/*  46 */     PartDefinition Body1_r1 = Body1.m_171599_("Body1_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171480_().m_171488_(1.0F, -0.5F, -3.75F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(3, 18).m_171480_()
/*  47 */         .m_171488_(0.5F, -0.5F, -2.75F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.41F)).m_171555_(false), PartPose.m_171423_(5.3233F, 0.6903F, 1.8748F, 1.3485F, -0.1395F, 2.59F));
/*  48 */     PartDefinition Body1_r2 = Body1.m_171599_("Body1_r2", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.5F, -22.2338F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  49 */         PartPose.m_171423_(0.0F, -0.7381F, 22.3405F, 0.0F, 0.0F, 1.5708F));
/*  50 */     PartDefinition Body1_r3 = Body1.m_171599_("Body1_r3", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, 2.6102F, -21.996F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  51 */         PartPose.m_171423_(0.0F, -0.7381F, 22.3405F, -0.2618F, 0.0F, 0.0F));
/*  52 */     PartDefinition Body2 = Body1.m_171599_("Body2", 
/*  53 */         CubeListBuilder.m_171558_().m_171514_(1, 24).m_171488_(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-2.0F, -2.0F, 3.5F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  54 */         PartPose.m_171423_(0.0F, -0.3483F, 4.1067F, -0.7877F, 0.8069F, 0.8069F));
/*  55 */     PartDefinition Body2_r1 = Body2.m_171599_("Body2_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171480_().m_171488_(-5.239F, 15.3357F, 0.6805F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.4F)).m_171555_(false).m_171514_(3, 18).m_171480_()
/*  56 */         .m_171488_(-5.739F, 15.3357F, 1.6805F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.41F)).m_171555_(false), PartPose.m_171423_(0.0F, -0.3898F, 18.2338F, -1.4686F, -0.2415F, -1.845F));
/*  57 */     PartDefinition Body2_r2 = Body2.m_171599_("Body2_r2", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.5F, -17.7338F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  58 */         PartPose.m_171423_(0.0F, -0.3898F, 18.2338F, 0.0F, 0.0F, 1.5708F));
/*  59 */     PartDefinition Body2_r3 = Body2.m_171599_("Body2_r3", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, 1.3161F, -17.1664F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  60 */         PartPose.m_171423_(0.0F, -0.3898F, 18.2338F, -0.2618F, 0.0F, 0.0F));
/*  61 */     PartDefinition Body3 = Body2.m_171599_("Body3", 
/*  62 */         CubeListBuilder.m_171558_().m_171514_(1, 24).m_171488_(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-2.0F, -2.0F, 3.5F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  63 */         PartPose.m_171423_(0.0F, 0.0F, 5.0F, -0.995F, 0.4197F, -0.466F));
/*  64 */     PartDefinition Body3_r1 = Body3.m_171599_("Body3_r1", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.5F, -12.7338F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  65 */         PartPose.m_171423_(0.0F, -0.3898F, 13.2338F, 0.0F, 0.0F, 1.5708F));
/*  66 */     PartDefinition Body3_r2 = Body3.m_171599_("Body3_r2", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, 0.022F, -12.3368F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  67 */         PartPose.m_171423_(0.0F, -0.3898F, 13.2338F, -0.2618F, 0.0F, 0.0F));
/*  68 */     PartDefinition Body3_2 = Body3.m_171599_("Body3_2", 
/*  69 */         CubeListBuilder.m_171558_().m_171514_(1, 24).m_171488_(-2.0F, -1.4482F, 0.2495F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-2.0F, -1.4482F, 3.7495F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  70 */         PartPose.m_171423_(0.0F, -0.5518F, 4.7505F, -0.8373F, 0.5357F, -0.4756F));
/*  71 */     PartDefinition Body3_r3 = Body3_2.m_171599_("Body3_r3", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -1.2721F, -7.5071F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  72 */         PartPose.m_171423_(0.0F, 0.1621F, 8.4834F, -0.2618F, 0.0F, 0.0F));
/*  73 */     PartDefinition Body3_r4 = Body3_2.m_171599_("Body3_r4", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.5F, -7.7338F, 1.0F, 7.0F, 3.0F, new CubeDeformation(-0.2F)), 
/*  74 */         PartPose.m_171423_(0.0F, 0.1621F, 8.4834F, 0.0F, 0.0F, 1.5708F));
/*  75 */     PartDefinition Body4 = Body3_2.m_171599_("Body4", 
/*  76 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-1.5F, -1.6156F, 1.154F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.5F, -1.6156F, 4.654F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  77 */         PartPose.m_171423_(0.0F, 0.6675F, 3.5956F, -0.6798F, 0.9904F, -0.6053F));
/*  78 */     PartDefinition Body4_r1 = Body4.m_171599_("Body4_r1", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.0F, -3.2338F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  79 */         PartPose.m_171423_(0.0F, -0.5054F, 4.8878F, 0.0F, 0.0F, 1.5708F));
/*  80 */     PartDefinition Body4_r2 = Body4.m_171599_("Body4_r2", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -1.6299F, -3.2122F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  81 */         PartPose.m_171423_(0.0F, -0.5054F, 4.8878F, -0.2618F, 0.0F, 0.0F));
/*  82 */     PartDefinition Body5 = Body4.m_171599_("Body5", 
/*  83 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.5F, -1.5F, 3.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  84 */         PartPose.m_171423_(0.0F, -0.1156F, 6.154F, 2.0617F, 1.2798F, 2.0253F));
/*  85 */     PartDefinition Body7_r1 = Body5.m_171599_("Body7_r1", 
/*  86 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-5.7146F, -3.0368F, -3.7205F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-5.7146F, -3.0368F, -0.2205F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  87 */         PartPose.m_171423_(2.8193F, 2.3562F, 4.8959F, -0.359F, -0.8429F, -0.8565F));
/*  88 */     PartDefinition Body7_r2 = Body5.m_171599_("Body7_r2", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-2.0368F, 1.2146F, -3.2205F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  89 */         PartPose.m_171423_(2.8193F, 2.3562F, 4.8959F, -0.8755F, 0.2359F, 0.4411F));
/*  90 */     PartDefinition Body7_r3 = Body5.m_171599_("Body7_r3", 
/*  91 */         CubeListBuilder.m_171558_().m_171514_(14, 11).m_171488_(-5.3753F, -6.3517F, 1.1635F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(1, 25).m_171488_(-5.3753F, -6.3517F, -2.3365F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/*  92 */         PartPose.m_171423_(2.8193F, 2.3562F, 4.8959F, 1.2262F, -0.5094F, 1.8744F));
/*  93 */     PartDefinition Body7_r4 = Body5.m_171599_("Body7_r4", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-5.3517F, 0.8753F, -1.8365F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  94 */         PartPose.m_171423_(2.8193F, 2.3562F, 4.8959F, -1.0268F, -0.9645F, -1.9017F));
/*  95 */     PartDefinition Body6_r1 = Body5.m_171599_("Body6_r1", 
/*  96 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-4.3412F, -5.3188F, -4.6567F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-4.3412F, -5.3188F, -1.1567F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/*  97 */         PartPose.m_171423_(2.8193F, 2.3562F, 4.8959F, 0.3611F, -0.1004F, 0.756F));
/*  98 */     PartDefinition Body6_r2 = Body5.m_171599_("Body6_r2", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-4.3188F, -0.1588F, -4.1567F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/*  99 */         PartPose.m_171423_(2.8193F, 2.3562F, 4.8959F, -0.1073F, -0.3592F, 2.3647F));
/* 100 */     PartDefinition Body5_r1 = Body5.m_171599_("Body5_r1", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.0F, 1.7662F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 101 */         PartPose.m_171423_(0.0F, -0.3898F, -1.2662F, 0.0F, 0.0F, 1.5708F));
/* 102 */     PartDefinition Body5_r2 = Body5.m_171599_("Body5_r2", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -2.924F, 1.6174F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 103 */         PartPose.m_171423_(0.0F, -0.3898F, -1.2662F, -0.2618F, 0.0F, 0.0F));
/* 104 */     PartDefinition Body6 = Body5.m_171599_("Body6", 
/* 105 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.5F, -1.5F, 3.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 106 */         PartPose.m_171423_(0.0F, 0.0F, 5.1F, 0.0269F, 0.8247F, 0.7345F));
/* 107 */     PartDefinition Body8_r1 = Body6.m_171599_("Body8_r1", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(1.1266F, 0.8353F, -1.6614F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 108 */         PartPose.m_171423_(2.642F, -0.072F, 2.5605F, -0.0077F, -0.077F, 0.2414F));
/* 109 */     PartDefinition Body8_r2 = Body6.m_171599_("Body8_r2", 
/* 110 */         CubeListBuilder.m_171558_().m_171514_(14, 11).m_171488_(-5.3353F, 0.1266F, 1.3386F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(1, 25).m_171488_(-5.3353F, 0.1266F, -2.1614F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 111 */         PartPose.m_171423_(2.642F, -0.072F, 2.5605F, 0.077F, -0.0077F, -1.33F));
/* 112 */     PartDefinition Body8_r3 = Body6.m_171599_("Body8_r3", 
/* 113 */         CubeListBuilder.m_171558_().m_171514_(14, 11).m_171488_(-7.6888F, -2.5737F, 0.9038F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(1, 25).m_171488_(-7.6888F, -2.5737F, -2.5962F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 114 */         PartPose.m_171423_(2.642F, -0.072F, 2.5605F, -0.2198F, 0.2016F, 2.392F));
/* 115 */     PartDefinition Body8_r4 = Body6.m_171599_("Body8_r4", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-1.5737F, 3.1888F, -2.0962F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 116 */         PartPose.m_171423_(2.642F, -0.072F, 2.5605F, 0.2064F, 0.2152F, -2.2757F));
/* 117 */     PartDefinition Body7_r5 = Body6.m_171599_("Body7_r5", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-1.5136F, 0.4942F, -2.6009F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 118 */         PartPose.m_171423_(2.642F, -0.072F, 2.5605F, -0.0607F, 0.3917F, 2.3226F));
/* 119 */     PartDefinition Body7_r6 = Body6.m_171599_("Body7_r6", 
/* 120 */         CubeListBuilder.m_171558_().m_171514_(14, 11).m_171488_(-4.9942F, -2.5136F, 0.3991F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(1, 25).m_171488_(-4.9942F, -2.5136F, -3.1009F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 121 */         PartPose.m_171423_(2.642F, -0.072F, 2.5605F, -0.3924F, -0.0561F, 0.7749F));
/* 122 */     PartDefinition Body6_r3 = Body6.m_171599_("Body6_r3", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.0F, 6.8662F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 123 */         PartPose.m_171423_(0.0F, -0.3898F, -6.3662F, 0.0F, 0.0F, 1.5708F));
/* 124 */     PartDefinition Body6_r4 = Body6.m_171599_("Body6_r4", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -4.244F, 6.5436F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 125 */         PartPose.m_171423_(0.0F, -0.3898F, -6.3662F, -0.2618F, 0.0F, 0.0F));
/* 126 */     PartDefinition Body7 = Body6.m_171599_("Body7", 
/* 127 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.5F, -1.5F, 3.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 128 */         PartPose.m_171423_(0.0F, 0.0F, 5.0F, 0.0136F, 0.9585F, 0.0404F));
/* 129 */     PartDefinition Body9_r1 = Body7.m_171599_("Body9_r1", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(1.2602F, 1.4878F, -0.9747F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 130 */         PartPose.m_171423_(3.5119F, -0.1683F, 0.7581F, 0.5716F, -0.9958F, 0.4551F));
/* 131 */     PartDefinition Body9_r2 = Body7.m_171599_("Body9_r2", 
/* 132 */         CubeListBuilder.m_171558_().m_171514_(14, 11).m_171488_(-5.9878F, 0.2602F, 2.0253F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(1, 25).m_171488_(-5.9878F, 0.2602F, -1.4747F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 133 */         PartPose.m_171423_(3.5119F, -0.1683F, 0.7581F, 1.0718F, 0.2986F, -0.6206F));
/* 134 */     PartDefinition Body9_r3 = Body7.m_171599_("Body9_r3", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-1.3734F, 2.5463F, -3.2025F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 135 */         PartPose.m_171423_(3.5119F, -0.1683F, 0.7581F, 2.11F, 0.6845F, -1.8407F));
/* 136 */     PartDefinition Body9_r4 = Body7.m_171599_("Body9_r4", 
/* 137 */         CubeListBuilder.m_171558_().m_171514_(1, 25).m_171488_(-7.0463F, -2.3734F, -3.7025F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-7.0463F, -2.3734F, -0.2025F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 138 */         PartPose.m_171423_(3.5119F, -0.1683F, 0.7581F, -2.1324F, 0.7273F, 0.543F));
/* 139 */     PartDefinition Body8_r5 = Body7.m_171599_("Body8_r5", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-1.3962F, 0.5843F, -1.2869F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 140 */         PartPose.m_171423_(3.5119F, -0.1683F, 0.7581F, -0.1653F, 0.8309F, 1.6491F));
/* 141 */     PartDefinition Body8_r6 = Body7.m_171599_("Body8_r6", 
/* 142 */         CubeListBuilder.m_171558_().m_171514_(14, 11).m_171488_(-5.0843F, -2.3962F, 1.7131F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F)).m_171514_(1, 25).m_171488_(-5.0843F, -2.3962F, -1.7869F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 143 */         PartPose.m_171423_(3.5119F, -0.1683F, 0.7581F, -0.8377F, -0.1112F, 0.2009F));
/* 144 */     PartDefinition Body7_r7 = Body7.m_171599_("Body7_r7", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -3.0F, 11.8662F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 145 */         PartPose.m_171423_(0.0F, -0.3898F, -11.3662F, 0.0F, 0.0F, 1.5708F));
/* 146 */     PartDefinition Body7_r8 = Body7.m_171599_("Body7_r8", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -5.5381F, 11.3732F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 147 */         PartPose.m_171423_(0.0F, -0.3898F, -11.3662F, -0.2618F, 0.0F, 0.0F));
/* 148 */     PartDefinition Body8 = Body7.m_171599_("Body8", 
/* 149 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171488_(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.0F, -1.0F, 4.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 150 */         PartPose.m_171423_(0.0F, 0.0F, 4.4F, 0.0012F, 0.6555F, -0.022F));
/* 151 */     PartDefinition Body8_r7 = Body8.m_171599_("Body8_r7", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -2.0F, 16.7662F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 152 */         PartPose.m_171423_(0.0F, -0.3898F, -15.7662F, 0.0F, 0.0F, 1.5708F));
/* 153 */     PartDefinition Body8_r8 = Body8.m_171599_("Body8_r8", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -6.48F, 16.4252F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 154 */         PartPose.m_171423_(0.0F, -0.3898F, -15.7662F, -0.2618F, 0.0F, 0.0F));
/* 155 */     PartDefinition Body9 = Body8.m_171599_("Body9", 
/* 156 */         CubeListBuilder.m_171558_().m_171514_(0, 25).m_171488_(-1.0F, -1.0389F, 0.2914F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).m_171514_(14, 11).m_171488_(-1.0F, -1.0389F, 4.7914F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)), 
/* 157 */         PartPose.m_171423_(0.0F, 0.0389F, 5.7086F, 1.1455F, 1.0582F, 0.5884F));
/* 158 */     PartDefinition Body9_r5 = Body9.m_171599_("Body9_r5", CubeListBuilder.m_171558_().m_171514_(0, 14).m_171480_().m_171488_(-12.7146F, -0.0324F, 18.5405F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.4F)).m_171555_(false), 
/* 159 */         PartPose.m_171423_(0.0F, -0.4287F, -21.4747F, 0.0F, 0.6109F, 0.0F));
/* 160 */     PartDefinition Body9_r6 = Body9.m_171599_("Body9_r6", CubeListBuilder.m_171558_().m_171514_(24, 17).m_171488_(-0.1102F, -2.0F, 22.7662F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 161 */         PartPose.m_171423_(0.0F, -0.4287F, -21.4747F, 0.0F, 0.0F, 1.5708F));
/* 162 */     PartDefinition Body9_r7 = Body9.m_171599_("Body9_r7", CubeListBuilder.m_171558_().m_171514_(24, 27).m_171488_(-0.5F, -8.0329F, 22.2207F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), 
/* 163 */         PartPose.m_171423_(0.0F, -0.4287F, -21.4747F, -0.2618F, 0.0F, 0.0F));
/* 164 */     PartDefinition Body10 = Body9.m_171599_("Body10", CubeListBuilder.m_171558_(), PartPose.m_171423_(0.0F, -0.0389F, 6.2566F, 0.0F, 1.0036F, 0.0F));
/* 165 */     PartDefinition Body10_r1 = Body10.m_171599_("Body10_r1", CubeListBuilder.m_171558_().m_171514_(1, 26).m_171480_().m_171488_(-2.2705F, -0.6102F, 31.1889F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.25F)).m_171555_(false).m_171514_(1, 26).m_171480_()
/* 166 */         .m_171488_(-2.4705F, -0.6102F, 27.6889F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(0.0F, -0.3898F, -27.7313F, 0.0F, 0.0873F, 0.0F));
/* 167 */     PartDefinition Body10_r2 = Body10.m_171599_("Body10_r2", 
/* 168 */         CubeListBuilder.m_171558_().m_171514_(1, 26).m_171488_(1.2705F, -0.6102F, 31.1889F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.25F)).m_171514_(1, 26).m_171488_(1.4705F, -0.6102F, 27.6889F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 169 */         PartPose.m_171423_(0.0F, -0.3898F, -27.7313F, 0.0F, -0.0873F, 0.0F));
/* 170 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 175 */     this.BodyMain.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\ModelGaruda2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */