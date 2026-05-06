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
/*    */ public class Modelentity_hand<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelentity_hand"), "main");
/*    */   public final ModelPart hand;
/*    */   
/*    */   public Modelentity_hand(ModelPart root) {
/* 28 */     this.hand = root.m_171324_("hand");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 32 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 34 */     PartDefinition hand = partdefinition.m_171599_("hand", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 35 */     PartDefinition hand_r1 = hand.m_171599_("hand_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(2.4046F, -27.3425F, 3.916F, 6.0F, 11.0F, 6.0F, new CubeDeformation(-2.0F)), 
/* 36 */         PartPose.m_171423_(0.4631F, -20.3765F, -0.324F, 2.0508F, -1.309F, -1.5708F));
/* 37 */     PartDefinition hand_r2 = hand.m_171599_("hand_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(4.0146F, -31.8742F, 1.1871F, 6.0F, 11.0F, 6.0F, new CubeDeformation(-2.0F)), 
/* 38 */         PartPose.m_171423_(0.4631F, -20.3765F, -0.324F, 1.8326F, -1.309F, -1.5708F));
/* 39 */     PartDefinition hand_r3 = hand.m_171599_("hand_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(4.0146F, -32.6106F, -0.01F, 6.0F, 11.0F, 6.0F, new CubeDeformation(-2.0F)), 
/* 40 */         PartPose.m_171423_(0.4631F, -20.3765F, -0.324F, 1.7017F, -1.309F, -1.5708F));
/* 41 */     PartDefinition hand_r4 = hand.m_171599_("hand_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(4.0146F, -32.6324F, -2.4694F, 6.0F, 11.0F, 6.0F, new CubeDeformation(-2.0F)), 
/* 42 */         PartPose.m_171423_(0.4631F, -20.3765F, -0.324F, 1.5272F, -1.309F, -1.5708F));
/* 43 */     PartDefinition hand_r5 = hand.m_171599_("hand_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(4.0146F, -31.1641F, -5.8904F, 6.0F, 11.0F, 6.0F, new CubeDeformation(-2.0F)), 
/* 44 */         PartPose.m_171423_(0.4631F, -20.3765F, -0.324F, 1.309F, -1.309F, -1.5708F));
/* 45 */     PartDefinition hand_r6 = hand.m_171599_("hand_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-2.9122F, -23.9435F, -4.676F, 8.0F, 24.0F, 10.0F, new CubeDeformation(-2.0F)), 
/* 46 */         PartPose.m_171423_(0.4631F, -20.3765F, -0.324F, 1.5708F, -1.5272F, -1.5708F));
/* 47 */     PartDefinition hand_r7 = hand.m_171599_("hand_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.5555F, -23.2784F, -4.676F, 8.0F, 24.0F, 10.0F, new CubeDeformation(-2.01F)), 
/* 48 */         PartPose.m_171423_(0.4631F, -20.3765F, -0.324F, -1.5708F, -1.4835F, 1.5708F));
/* 49 */     PartDefinition hand_r8 = hand.m_171599_("hand_r8", 
/* 50 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-3.8631F, -28.1235F, -5.276F, 8.0F, 10.0F, 11.0F, new CubeDeformation(-2.0F)).m_171514_(0, 0).m_171488_(-5.2631F, 15.6765F, -4.676F, 10.0F, 24.0F, 10.0F, new CubeDeformation(-2.0F)), 
/* 51 */         PartPose.m_171423_(0.4631F, -20.3765F, -0.324F, 0.0F, -1.5708F, 0.0F));
/* 52 */     PartDefinition hand_r9 = hand.m_171599_("hand_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-5.0F, -12.0F, -5.0F, 10.0F, 24.0F, 10.0F, new CubeDeformation(-2.0F)), 
/* 53 */         PartPose.m_171423_(0.139F, -12.5F, -0.5871F, 0.0F, -1.5708F, 3.1416F));
/* 54 */     return LayerDefinition.m_171565_(meshdefinition, 40, 40);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 59 */     this.hand.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelentity_hand.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */