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
/*    */ public class Modelclothes_maki<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelclothes_maki"), "main");
/*    */   public final ModelPart armorBody;
/*    */   public final ModelPart armorRightArm;
/*    */   public final ModelPart armorLeftArm;
/*    */   public final ModelPart armorRightLeg;
/*    */   public final ModelPart armorLeftLeg;
/*    */   
/*    */   public Modelclothes_maki(ModelPart root) {
/* 32 */     this.armorBody = root.m_171324_("armorBody");
/* 33 */     this.armorRightArm = root.m_171324_("armorRightArm");
/* 34 */     this.armorLeftArm = root.m_171324_("armorLeftArm");
/* 35 */     this.armorRightLeg = root.m_171324_("armorRightLeg");
/* 36 */     this.armorLeftLeg = root.m_171324_("armorLeftLeg");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 40 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 41 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 42 */     PartDefinition armorBody = partdefinition.m_171599_("armorBody", 
/* 43 */         CubeListBuilder.m_171558_().m_171514_(104, 0).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(27, 13).m_171488_(-3.0F, 0.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.27F)).m_171514_(29, 1)
/* 44 */         .m_171488_(-4.0F, 10.8555F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.3F)).m_171514_(52, 9).m_171488_(-1.0F, 10.8555F, -2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.35F)).m_171514_(39, 2)
/* 45 */         .m_171488_(-1.0F, 10.8555F, -2.2656F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F)).m_171514_(22, 51).m_171488_(2.5F, 10.8555F, -2.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.35F)).m_171514_(23, 54)
/* 46 */         .m_171488_(2.5F, 10.8555F, 1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.35F)).m_171514_(24, 55).m_171488_(4.0F, 10.8555F, 1.0F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.35F)).m_171514_(24, 55)
/* 47 */         .m_171488_(4.0F, 10.8555F, -1.0F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.35F)).m_171514_(29, 11).m_171488_(3.5F, 3.0F, -2.0F, 0.0F, 9.0F, 4.0F, new CubeDeformation(0.27F)).m_171514_(31, 12)
/* 48 */         .m_171488_(3.9F, 4.0F, -2.0F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.27F)).m_171514_(31, 12).m_171480_().m_171488_(-3.9F, 4.0F, -2.0F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.27F)).m_171555_(false).m_171514_(29, 11).m_171480_()
/* 49 */         .m_171488_(-3.5F, 3.0F, -2.0F, 0.0F, 9.0F, 4.0F, new CubeDeformation(0.27F)).m_171555_(false).m_171514_(24, 55).m_171480_().m_171488_(-4.0F, 10.8555F, -1.0F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.35F)).m_171555_(false).m_171514_(22, 51)
/* 50 */         .m_171480_().m_171488_(-2.5F, 10.8555F, -2.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.35F)).m_171555_(false).m_171514_(23, 54).m_171480_().m_171488_(-2.5F, 10.8555F, 1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.35F)).m_171555_(false)
/* 51 */         .m_171514_(24, 55).m_171480_().m_171488_(-4.0F, 10.8555F, 1.0F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.35F)).m_171555_(false), 
/* 52 */         PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 53 */     PartDefinition armorRightArm = partdefinition.m_171599_("armorRightArm", CubeListBuilder.m_171558_().m_171514_(112, 0).m_171488_(-8.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 54 */     PartDefinition armorLeftArm = partdefinition.m_171599_("armorLeftArm", CubeListBuilder.m_171558_().m_171514_(112, 0).m_171488_(4.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 55 */     PartDefinition armorRightLeg = partdefinition.m_171599_("armorRightLeg", 
/* 56 */         CubeListBuilder.m_171558_().m_171514_(0, 80).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(7, 42).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.28F)), 
/* 57 */         PartPose.m_171419_(-2.0F, 12.0F, 0.0F));
/* 58 */     PartDefinition armorLeftLeg = partdefinition.m_171599_("armorLeftLeg", 
/* 59 */         CubeListBuilder.m_171558_().m_171514_(16, 112).m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(7, 42).m_171480_().m_171488_(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.28F)).m_171555_(false), 
/* 60 */         PartPose.m_171419_(2.0F, 12.0F, 0.0F));
/* 61 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 66 */     this.armorBody.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 67 */     this.armorRightArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 68 */     this.armorLeftArm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 69 */     this.armorRightLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 70 */     this.armorLeftLeg.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelclothes_maki.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */