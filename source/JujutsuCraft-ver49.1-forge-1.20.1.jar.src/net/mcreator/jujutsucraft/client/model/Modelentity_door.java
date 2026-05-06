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
/*    */ public class Modelentity_door<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelentity_door"), "main");
/*    */   public final ModelPart door;
/*    */   
/*    */   public Modelentity_door(ModelPart root) {
/* 28 */     this.door = root.m_171324_("door");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 32 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 34 */     PartDefinition door = partdefinition.m_171599_("door", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-16.0F, -60.0F, -17.0F, 32.0F, 56.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 66)
/* 35 */         .m_171488_(-16.0F, -4.0F, -17.0F, 32.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 66).m_171488_(-16.0F, -64.0F, -17.0F, 32.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 22.0F, 0.0F));
/* 36 */     PartDefinition cube_r1 = door.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(0, 66).m_171488_(-16.0F, 30.0F, -1.0F, 32.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 66)
/* 37 */         .m_171488_(-16.0F, 90.0F, -1.0F, 32.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0).m_171488_(-16.0F, 34.0F, -1.0F, 32.0F, 56.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 38 */         PartPose.m_171423_(0.0F, -94.0F, 16.0F, 0.0F, 3.1416F, 0.0F));
/* 39 */     PartDefinition cube_r2 = door.m_171599_("cube_r2", 
/* 40 */         CubeListBuilder.m_171558_().m_171514_(0, 66).m_171480_().m_171488_(-16.0F, 30.0F, -17.0F, 32.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 66).m_171480_()
/* 41 */         .m_171488_(-16.0F, 90.0F, -17.0F, 32.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 0).m_171480_().m_171488_(-16.0F, 34.0F, -17.0F, 32.0F, 56.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 42 */         PartPose.m_171423_(0.0F, -94.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
/* 43 */     PartDefinition cube_r3 = door.m_171599_("cube_r3", 
/* 44 */         CubeListBuilder.m_171558_().m_171514_(0, 66).m_171488_(-16.0F, 30.0F, -17.0F, 32.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 66).m_171488_(-16.0F, 90.0F, -17.0F, 32.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 66).m_171480_()
/* 45 */         .m_171488_(-13.0F, 60.5F, 16.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 66).m_171488_(7.0F, 60.5F, -18.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 0)
/* 46 */         .m_171488_(-16.0F, 34.0F, -17.0F, 32.0F, 56.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 47 */         PartPose.m_171423_(0.0F, -94.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
/* 48 */     PartDefinition cube_r4 = door.m_171599_("cube_r4", 
/* 49 */         CubeListBuilder.m_171558_().m_171514_(0, 66).m_171488_(7.0F, -1.5F, -18.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 66).m_171480_().m_171488_(-13.0F, -1.5F, 16.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 50 */         PartPose.m_171423_(0.0F, -32.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
/* 51 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 56 */     this.door.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelentity_door.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */