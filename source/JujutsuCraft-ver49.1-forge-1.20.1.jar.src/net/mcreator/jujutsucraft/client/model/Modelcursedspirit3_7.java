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
/*    */ public class Modelcursedspirit3_7<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelcursedspirit_3_7"), "main");
/*    */   public final ModelPart Body;
/*    */   
/*    */   public Modelcursedspirit3_7(ModelPart root) {
/* 28 */     this.Body = root.m_171324_("Body");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 32 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 34 */     PartDefinition Body = partdefinition.m_171599_("Body", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 35 */     PartDefinition Body_r28_r1 = Body.m_171599_("Body_r28_r1", CubeListBuilder.m_171558_().m_171514_(1, 1).m_171488_(-2.5F, -2.5F, -3.5F, 5.0F, 5.0F, 6.0F, new CubeDeformation(-0.1F)), 
/* 36 */         PartPose.m_171423_(0.0F, 20.7884F, -0.3244F, -0.4014F, 0.0F, 0.0F));
/* 37 */     PartDefinition Body_r27_r1 = Body.m_171599_("Body_r27_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.3F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 38 */         PartPose.m_171423_(0.0F, 21.9033F, 2.768F, -0.2571F, 0.0F, 0.0F));
/* 39 */     PartDefinition Body_r26_r1 = Body.m_171599_("Body_r26_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(0.9466F, -2.7414F, -5.8865F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.3F)), 
/* 40 */         PartPose.m_171423_(-3.4466F, 22.8987F, 9.4732F, -0.0236F, 0.0F, 0.0F));
/* 41 */     PartDefinition Body_r25_r1 = Body.m_171599_("Body_r25_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-0.519F, -2.7416F, -3.4463F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.4F)), 
/* 42 */         PartPose.m_171423_(-1.981F, 22.8987F, 9.4732F, -0.0261F, 0.0F, 0.0F));
/* 43 */     PartDefinition Body_r24_r1 = Body.m_171599_("Body_r24_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-1.0071F, -2.7437F, -1.2776F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.5F)), 
/* 44 */         PartPose.m_171423_(-1.4929F, 22.8987F, 9.4732F, -0.0418F, 0.0F, 0.0F));
/* 45 */     PartDefinition Body_r23_r1 = Body.m_171599_("Body_r23_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-0.2262F, -2.7437F, 0.0028F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.6F)), 
/* 46 */         PartPose.m_171423_(-2.2738F, 22.8987F, 9.4732F, -0.0958F, 0.0F, 0.0F));
/* 47 */     PartDefinition Body_r22_r1 = Body.m_171599_("Body_r22_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -1.8927F, -5.9761F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.7F)), 
/* 48 */         PartPose.m_171423_(0.0F, 22.9843F, 17.9342F, -0.1531F, 0.0F, 0.0F));
/* 49 */     PartDefinition Body_r23_r2 = Body.m_171599_("Body_r23_r2", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -1.8049F, 0.9596F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.0F)), 
/* 50 */         PartPose.m_171423_(0.0F, 22.9843F, 17.9342F, 0.2182F, 0.0F, 0.0F));
/* 51 */     PartDefinition Body_r22_r2 = Body.m_171599_("Body_r22_r2", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.7464F, -3.4345F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.9F)), 
/* 52 */         PartPose.m_171423_(0.0F, 22.9843F, 17.9342F, -3.0829F, 0.0F, 0.0F));
/* 53 */     PartDefinition Body_r21_r1 = Body.m_171599_("Body_r21_r1", CubeListBuilder.m_171558_().m_171514_(0, 13).m_171488_(-2.5F, -2.8F, -1.7221F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.8F)), 
/* 54 */         PartPose.m_171423_(0.0F, 22.9843F, 17.9342F, 3.113F, 0.0F, 0.0F));
/* 55 */     PartDefinition head = Body.m_171599_("head", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0059F, 20.2808F, -1.9274F));
/* 56 */     PartDefinition head_r1 = head.m_171599_("head_r1", CubeListBuilder.m_171558_().m_171514_(18, 0).m_171488_(-2.5F, -1.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 57 */         PartPose.m_171423_(-0.0059F, -2.6783F, -2.6987F, -2.2602F, 0.0F, 0.0F));
/* 58 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(18, 4).m_171488_(-2.5F, -1.0F, -0.5F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 59 */         PartPose.m_171423_(-0.0059F, -3.7585F, -3.5892F, -2.2602F, 0.0F, -3.1416F));
/* 60 */     PartDefinition head_r3 = head.m_171599_("head_r3", 
/* 61 */         CubeListBuilder.m_171558_().m_171514_(15, 13).m_171488_(-3.2071F, -3.0311F, -0.5639F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-3.2071F, -1.4311F, -1.5639F, 5.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 62 */         .m_171488_(0.2929F, 1.1689F, -2.5639F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-3.7071F, 1.1689F, -2.5639F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 63 */         PartPose.m_171423_(0.7012F, -2.0932F, -5.9465F, -0.1309F, 0.0F, 0.0F));
/* 64 */     PartDefinition head_r4 = head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(0, 29).m_171488_(-1.7071F, 1.3908F, -2.9881F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), 
/* 65 */         PartPose.m_171423_(0.7012F, -2.0932F, -5.9465F, 0.0873F, 0.0F, 0.0F));
/* 66 */     PartDefinition head_r5 = head.m_171599_("head_r5", CubeListBuilder.m_171558_().m_171514_(0, 29).m_171488_(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), 
/* 67 */         PartPose.m_171423_(-0.0059F, -0.6428F, -7.7149F, 0.3927F, 0.0F, -3.1416F));
/* 68 */     PartDefinition head_r6 = head.m_171599_("head_r6", CubeListBuilder.m_171558_().m_171514_(16, 24).m_171480_().m_171488_(-4.204F, -2.3047F, -3.2639F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.0F)).m_171555_(false), 
/* 69 */         PartPose.m_171423_(0.7012F, -2.0932F, -5.9465F, -0.0571F, 0.0F, -0.1887F));
/* 70 */     PartDefinition head_r7 = head.m_171599_("head_r7", CubeListBuilder.m_171558_().m_171514_(16, 24).m_171488_(-1.1495F, -2.0536F, -3.2639F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.0F)), 
/* 71 */         PartPose.m_171423_(0.7012F, -2.0932F, -5.9465F, -0.1995F, 0.0F, 0.1853F));
/* 72 */     PartDefinition head_r8 = head.m_171599_("head_r8", 
/* 73 */         CubeListBuilder.m_171558_().m_171514_(18, 4).m_171488_(-3.2071F, -2.0844F, 1.2717F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).m_171514_(18, 4).m_171488_(-3.2071F, -2.0844F, 0.3717F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), 
/* 74 */         PartPose.m_171423_(0.7012F, -2.0932F, -5.9465F, 0.8814F, 0.0F, 0.0F));
/* 75 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 80 */     this.Body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelcursedspirit3_7.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */