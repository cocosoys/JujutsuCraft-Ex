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
/*    */ public class Modeldagon_fish_mini<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modeldagon_fish_mini"), "main");
/*    */   public final ModelPart fish;
/*    */   
/*    */   public Modeldagon_fish_mini(ModelPart root) {
/* 28 */     this.fish = root.m_171324_("fish");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 32 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 34 */     PartDefinition fish = partdefinition.m_171599_("fish", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 20.0F, -0.5F));
/* 35 */     PartDefinition head = fish.m_171599_("head", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.0F, -3.4F, -2.1F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.02F)).m_171514_(28, 0)
/* 36 */         .m_171488_(0.2F, -3.0F, -2.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).m_171514_(28, 0).m_171480_().m_171488_(-1.2F, -3.0F, -2.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).m_171555_(false), PartPose.m_171419_(0.0F, 2.5F, -3.7F));
/* 37 */     PartDefinition head_r1 = head.m_171599_("head_r1", 
/* 38 */         CubeListBuilder.m_171558_().m_171514_(16, 2).m_171488_(-2.0F, -1.4701F, -8.7881F, 4.0F, 3.0F, 4.0F, new CubeDeformation(-1.1F)).m_171514_(0, 0).m_171488_(-1.0F, -0.9701F, -7.8881F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 39 */         PartPose.m_171423_(0.0F, -2.3557F, 3.9581F, -0.2618F, 0.0F, -3.1416F));
/* 40 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-1.0F, -4.2677F, -6.78F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.05F)), 
/* 41 */         PartPose.m_171423_(0.0F, -2.3557F, 3.9581F, 0.1745F, 0.0F, -3.1416F));
/* 42 */     PartDefinition head_r3 = head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.0F, 2.9079F, -4.9821F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.01F)), 
/* 43 */         PartPose.m_171423_(0.0F, -2.3557F, 3.9581F, -0.3927F, 0.0F, 0.0F));
/* 44 */     PartDefinition head_r4 = head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.0F, -4.4739F, -4.9914F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.01F)), 
/* 45 */         PartPose.m_171423_(0.0F, -2.3557F, 3.9581F, 0.5672F, 0.0F, 0.0F));
/* 46 */     PartDefinition head_r5 = head.m_171599_("head_r5", 
/* 47 */         CubeListBuilder.m_171558_().m_171514_(16, 2).m_171488_(-2.0F, 3.3333F, -6.9202F, 4.0F, 3.0F, 4.0F, new CubeDeformation(-1.05F)).m_171514_(0, 4).m_171488_(-1.0F, 2.8333F, -6.0202F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), 
/* 48 */         PartPose.m_171423_(0.0F, -2.3557F, 3.9581F, -0.6109F, 0.0F, 0.0F));
/* 49 */     PartDefinition body = fish.m_171599_("body", 
/* 50 */         CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.0F, -10.6244F, -7.3692F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.05F)).m_171514_(0, 21).m_171488_(-0.5F, -8.1544F, -1.0392F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2F))
/* 51 */         .m_171514_(24, 13).m_171488_(0.0F, -10.1544F, 1.5608F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.1F)).m_171514_(0, 21).m_171488_(-1.0F, -10.1544F, -7.2392F, 2.0F, 6.0F, 5.0F, new CubeDeformation(-0.04F)), 
/* 52 */         PartPose.m_171419_(0.0F, 8.0F, 3.5F));
/* 53 */     PartDefinition body_r1 = body.m_171599_("body_r1", CubeListBuilder.m_171558_().m_171514_(24, 13).m_171480_().m_171488_(2.3574F, -2.2987F, -3.5102F, 0.0F, 6.0F, 4.0F, new CubeDeformation(-0.1F)).m_171555_(false), 
/* 54 */         PartPose.m_171423_(0.0F, -7.8557F, -3.2419F, 0.0F, 0.3927F, 0.0F));
/* 55 */     PartDefinition body_r2 = body.m_171599_("body_r2", CubeListBuilder.m_171558_().m_171514_(24, 13).m_171488_(-2.3574F, -2.2987F, -3.5102F, 0.0F, 6.0F, 4.0F, new CubeDeformation(-0.1F)), 
/* 56 */         PartPose.m_171423_(0.0F, -7.8557F, -3.2419F, 0.0F, -0.3927F, 0.0F));
/* 57 */     PartDefinition body_r3 = body.m_171599_("body_r3", 
/* 58 */         CubeListBuilder.m_171558_().m_171514_(26, 24).m_171488_(0.0F, 3.4336F, -1.0841F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.08F)).m_171514_(0, 21).m_171488_(-1.0F, -0.2792F, -1.0701F, 2.0F, 4.0F, 4.0F, new CubeDeformation(-0.07F)), 
/* 59 */         PartPose.m_171423_(0.0F, -7.8557F, -3.2419F, 0.5236F, 0.0F, 0.0F));
/* 60 */     PartDefinition body_r4 = body.m_171599_("body_r4", CubeListBuilder.m_171558_().m_171514_(0, 21).m_171488_(-1.0F, -2.8231F, -0.702F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.06F)), 
/* 61 */         PartPose.m_171423_(0.0F, -7.8557F, -3.2419F, -0.5236F, 0.0F, 0.0F));
/* 62 */     PartDefinition bone = fish.m_171599_("bone", CubeListBuilder.m_171558_().m_171514_(18, 23).m_171488_(-1.0F, -1.9F, -1.9F, 2.0F, 4.0F, 5.0F, new CubeDeformation(-0.89F)), PartPose.m_171419_(0.0F, -3.1544F, -1.5692F));
/* 63 */     PartDefinition body_r5 = bone.m_171599_("body_r5", CubeListBuilder.m_171558_().m_171514_(18, 23).m_171488_(-1.0F, -4.3205F, -2.5015F, 2.0F, 4.0F, 5.0F, new CubeDeformation(-0.86F)), 
/* 64 */         PartPose.m_171423_(0.0F, 3.2987F, 1.8273F, -0.8727F, 0.0F, 0.0F));
/* 65 */     PartDefinition body_r6 = bone.m_171599_("body_r6", CubeListBuilder.m_171558_().m_171514_(18, 23).m_171488_(-1.0F, -5.7138F, -4.7614F, 2.0F, 4.0F, 5.0F, new CubeDeformation(-0.9F)), 
/* 66 */         PartPose.m_171423_(0.0F, 3.2987F, 1.8273F, 0.3491F, 0.0F, 0.0F));
/* 67 */     PartDefinition body_r7 = bone.m_171599_("body_r7", CubeListBuilder.m_171558_().m_171514_(18, 23).m_171488_(-1.0F, -4.5333F, -3.1809F, 2.0F, 4.0F, 5.0F, new CubeDeformation(-0.88F)), 
/* 68 */         PartPose.m_171423_(0.0F, 3.2987F, 1.8273F, -0.5236F, 0.0F, 0.0F));
/* 69 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 74 */     this.fish.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 78 */     this.fish.f_104204_ = netHeadYaw / 57.295776F;
/* 79 */     this.fish.f_104203_ = headPitch / 57.295776F;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modeldagon_fish_mini.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */