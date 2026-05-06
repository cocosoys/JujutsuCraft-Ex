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
/*    */ public class Modelcursedspirit3_17<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_17"), "main");
/*    */   public final ModelPart body;
/*    */   
/*    */   public Modelcursedspirit3_17(ModelPart root) {
/* 28 */     this.body = root.m_171324_("body");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 32 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 34 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 20.3889F, -0.9444F));
/* 35 */     PartDefinition cube_r1 = body.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(3, 3).m_171480_().m_171488_(3.067F, -6.8792F, 0.3229F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 36 */         PartPose.m_171423_(0.0F, -0.3889F, 0.4444F, 1.5456F, 0.523F, 3.0912F));
/* 37 */     PartDefinition cube_r2 = body.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(3, 3).m_171488_(-5.067F, -6.8792F, 0.3229F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 38 */         PartPose.m_171423_(0.0F, -0.3889F, 0.4444F, 1.5456F, -0.523F, -3.0912F));
/* 39 */     PartDefinition cube_r3 = body.m_171599_("cube_r3", 
/* 40 */         CubeListBuilder.m_171558_().m_171514_(4, 2).m_171488_(-1.0F, -9.0F, 0.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(8, 12).m_171488_(-1.0F, -1.0F, -1.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)).m_171514_(2, 1)
/* 41 */         .m_171488_(-1.5F, -5.0F, -0.5F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(2, 3).m_171488_(-1.5F, 2.5F, -0.5F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 42 */         .m_171488_(-2.0F, -1.0F, -1.0F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 43 */         PartPose.m_171423_(0.0F, -0.3889F, 0.4444F, 1.5708F, 0.0F, 3.1416F));
/* 44 */     PartDefinition cube_r4 = body.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(0, 11).m_171480_().m_171488_(-1.75F, 4.5F, 0.433F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 45 */         PartPose.m_171423_(0.0F, -0.3889F, 0.4444F, 1.5708F, 0.0F, -2.618F));
/* 46 */     PartDefinition cube_r5 = body.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(0, 11).m_171480_().m_171488_(-1.25F, 4.5F, 0.433F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.1F)).m_171555_(false), 
/* 47 */         PartPose.m_171423_(0.0F, -0.3889F, 0.4444F, 1.5708F, 0.0F, 2.618F));
/* 48 */     return LayerDefinition.m_171565_(meshdefinition, 16, 16);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 53 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 57 */     this.body.f_104204_ = netHeadYaw / 57.295776F;
/* 58 */     this.body.f_104203_ = headPitch / 57.295776F;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_17.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */