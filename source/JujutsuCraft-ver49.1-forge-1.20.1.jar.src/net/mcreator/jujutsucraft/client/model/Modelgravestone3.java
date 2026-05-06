/*    */ package net.mcreator.jujutsucraft.client.model;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.model.geom.ModelLayerLocation;
/*    */ import net.minecraft.client.model.geom.ModelPart;
/*    */ import net.minecraft.client.model.geom.PartPose;
/*    */ import net.minecraft.client.model.geom.builders.CubeDeformation;
/*    */ import net.minecraft.client.model.geom.builders.CubeListBuilder;
/*    */ import net.minecraft.client.model.geom.builders.LayerDefinition;
/*    */ import net.minecraft.client.model.geom.builders.MeshDefinition;
/*    */ import net.minecraft.client.model.geom.builders.PartDefinition;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Modelgravestone3<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelgravestone_3"), "main");
/*    */   public final ModelPart bb_main;
/*    */   
/*    */   public Modelgravestone3(ModelPart root) {
/* 28 */     this.bb_main = root.m_171324_("bb_main");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 32 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 34 */     PartDefinition bb_main = partdefinition.m_171599_("bb_main", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-32.0F, -48.0F, -32.0F, 64.0F, 96.0F, 64.0F, new CubeDeformation(0.0F)).m_171514_(16, 16)
/* 35 */         .m_171488_(-24.0F, -54.0F, -24.0F, 48.0F, 108.0F, 48.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-24.0F, -38.0F, -40.0F, 48.0F, 76.0F, 80.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, -24.0F, 0.0F));
/* 36 */     PartDefinition bb_main_r1 = bb_main.m_171599_("bb_main_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-24.0F, -38.0F, -40.0F, 48.0F, 76.0F, 80.0F, new CubeDeformation(0.0F)), 
/* 37 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
/* 38 */     PartDefinition bone = bb_main.m_171599_("bone", CubeListBuilder.m_171558_().m_171514_(0, 198).m_171480_().m_171488_(-44.0F, -73.0F, -25.0F, 8.0F, 8.0F, 50.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 198).m_171480_()
/* 39 */         .m_171488_(36.0F, -73.0F, -25.0F, 8.0F, 8.0F, 50.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171419_(0.0F, 44.0F, 0.0F));
/* 40 */     PartDefinition cube_r1 = bone.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(23, 221).m_171480_().m_171488_(-48.8F, -4.0F, -13.5F, 8.0F, 8.0F, 27.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(23, 221).m_171480_()
/* 41 */         .m_171488_(40.8F, -4.0F, -13.5F, 8.0F, 8.0F, 27.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171423_(0.0F, -69.0F, 0.0F, 0.0F, -2.3562F, 0.0F));
/* 42 */     PartDefinition cube_r2 = bone.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(23, 221).m_171480_().m_171488_(-48.8F, -4.0F, -13.5F, 8.0F, 8.0F, 27.0F, new CubeDeformation(-0.1F)).m_171555_(false).m_171514_(23, 221).m_171480_()
/* 43 */         .m_171488_(40.8F, -4.0F, -13.5F, 8.0F, 8.0F, 27.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171423_(0.0F, -69.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
/* 44 */     PartDefinition cube_r3 = bone.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(0, 198).m_171480_().m_171488_(-44.0F, -4.0F, -25.0F, 8.0F, 8.0F, 50.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 198).m_171480_()
/* 45 */         .m_171488_(36.0F, -4.0F, -25.0F, 8.0F, 8.0F, 50.0F, new CubeDeformation(0.0F)).m_171555_(false), PartPose.m_171423_(0.0F, -69.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
/* 46 */     PartDefinition bone2 = bone.m_171599_("bone2", CubeListBuilder.m_171558_(), PartPose.m_171419_(19.0F, -56.0F, 41.0F));
/* 47 */     PartDefinition cube_r4 = bone2.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(216, 218).m_171480_().m_171488_(40.6764F, -12.0F, -18.5918F, 6.0F, 24.0F, 14.0F, new CubeDeformation(-2.9F)).m_171555_(false).m_171514_(216, 218)
/* 48 */         .m_171488_(-46.6764F, -12.0F, 4.5918F, 6.0F, 24.0F, 14.0F, new CubeDeformation(-2.9F)), PartPose.m_171423_(-19.0F, 0.0F, -41.0F, -3.1416F, -0.1745F, 3.1416F));
/* 49 */     PartDefinition cube_r5 = bone2.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(216, 218).m_171488_(-46.6764F, -12.0F, -18.5918F, 6.0F, 24.0F, 14.0F, new CubeDeformation(-2.9F)).m_171514_(216, 218).m_171480_()
/* 50 */         .m_171488_(40.6764F, -12.0F, 4.5918F, 6.0F, 24.0F, 14.0F, new CubeDeformation(-2.9F)).m_171555_(false), PartPose.m_171423_(-19.0F, 0.0F, -41.0F, 0.0F, -0.1745F, 0.0F));
/* 51 */     PartDefinition cube_r6 = bone2.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(216, 218).m_171480_().m_171488_(-3.0F, -12.0F, -7.0F, 6.0F, 24.0F, 14.0F, new CubeDeformation(-2.9F)).m_171555_(false), 
/* 52 */         PartPose.m_171423_(0.0F, 0.0F, -82.0F, 0.0F, 1.3963F, 0.0F));
/* 53 */     PartDefinition cube_r7 = bone2.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(216, 218).m_171488_(-3.0F, -12.0F, -7.0F, 6.0F, 24.0F, 14.0F, new CubeDeformation(-2.9F)), 
/* 54 */         PartPose.m_171423_(-38.0F, 0.0F, -82.0F, 0.0F, -1.3963F, 0.0F));
/* 55 */     PartDefinition cube_r8 = bone2.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(216, 218).m_171480_().m_171488_(-3.0F, -12.0F, -7.0F, 6.0F, 24.0F, 14.0F, new CubeDeformation(-2.9F)).m_171555_(false), 
/* 56 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, 0.0F, -1.3963F, 0.0F));
/* 57 */     PartDefinition cube_r9 = bone2.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(216, 218).m_171488_(-3.0F, -12.0F, -7.0F, 6.0F, 24.0F, 14.0F, new CubeDeformation(-2.9F)), 
/* 58 */         PartPose.m_171423_(-38.0F, 0.0F, 0.0F, 0.0F, 1.3963F, 0.0F));
/* 59 */     return LayerDefinition.m_171565_(meshdefinition, 256, 256);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 64 */     this.bb_main.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelgravestone3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */