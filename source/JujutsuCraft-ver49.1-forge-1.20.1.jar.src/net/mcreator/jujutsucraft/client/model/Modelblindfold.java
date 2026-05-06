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
/*    */ public class Modelblindfold<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelblindfold"), "main");
/*    */   public final ModelPart Head;
/*    */   public final ModelPart Head_r1;
/*    */   public final ModelPart Head_r2;
/*    */   
/*    */   public Modelblindfold(ModelPart root) {
/* 30 */     this.Head = root.m_171324_("Head");
/* 31 */     this.Head_r1 = this.Head.m_171324_("Head_r1");
/* 32 */     this.Head_r2 = this.Head.m_171324_("Head_r2");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 36 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 37 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 38 */     PartDefinition Head = partdefinition.m_171599_("Head", 
/* 39 */         CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-4.0F, -8.4F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(0, 6).m_171488_(-4.0F, -3.6F, -4.0F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.1F)).m_171514_(0, 6)
/* 40 */         .m_171488_(4.0F, -3.6F, -4.0F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.1F)).m_171514_(0, 14).m_171488_(-4.0F, -3.6F, 4.0F, 8.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)).m_171514_(0, 14)
/* 41 */         .m_171488_(-4.0F, -3.6F, -4.0F, 8.0F, 2.0F, 0.0F, new CubeDeformation(0.1F)), 
/* 42 */         PartPose.m_171419_(0.0F, 0.4F, 0.0F));
/* 43 */     PartDefinition Head_r1 = Head.m_171599_("Head_r1", CubeListBuilder.m_171558_().m_171514_(0, 15).m_171488_(-1.5F, -0.5F, 0.0F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.09F)), 
/* 44 */         PartPose.m_171423_(1.9201F, -1.913F, -4.0F, 0.0F, 0.0F, -0.1309F));
/* 45 */     PartDefinition Head_r2 = Head.m_171599_("Head_r2", CubeListBuilder.m_171558_().m_171514_(0, 15).m_171488_(-1.5F, -0.5F, 0.0F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.09F)), 
/* 46 */         PartPose.m_171423_(-1.9201F, -1.913F, -4.0F, 0.0F, 0.0F, 0.1309F));
/* 47 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 52 */     this.Head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelblindfold.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */