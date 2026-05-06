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
/*    */ public class Modelticket_machine<T extends Entity>
/*    */   extends EntityModel<T>
/*    */ {
/* 24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelticket_machine"), "main");
/*    */   public final ModelPart ticket_machine;
/*    */   
/*    */   public Modelticket_machine(ModelPart root) {
/* 28 */     this.ticket_machine = root.m_171324_("ticket_machine");
/*    */   }
/*    */   
/*    */   public static LayerDefinition createBodyLayer() {
/* 32 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 33 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 34 */     PartDefinition ticket_machine = partdefinition.m_171599_("ticket_machine", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 35 */     PartDefinition bone3 = ticket_machine.m_171599_("bone3", CubeListBuilder.m_171558_().m_171514_(0, 102).m_171488_(-4.0F, -4.0F, 1.0F, 7.0F, 3.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.5F, 1.0F, -12.5F));
/* 36 */     PartDefinition bone2 = ticket_machine.m_171599_("bone2", 
/* 37 */         CubeListBuilder.m_171558_().m_171514_(4, 62).m_171488_(-1.5F, -9.4536F, -23.2322F, 3.0F, 11.0F, 23.0F, new CubeDeformation(0.0F)).m_171514_(4, 62).m_171488_(3.5F, -9.4536F, -23.2322F, 3.0F, 11.0F, 23.0F, new CubeDeformation(0.0F)).m_171514_(0, 110)
/* 38 */         .m_171480_().m_171488_(6.0F, -7.3536F, -5.2322F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(0, 110).m_171480_().m_171488_(6.0F, -7.3536F, -24.2322F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).m_171555_(false)
/* 39 */         .m_171514_(0, 110).m_171488_(-2.0F, -7.3536F, -24.2322F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(0, 110).m_171488_(-2.0F, -7.3536F, -5.2322F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).m_171514_(39, 110)
/* 40 */         .m_171488_(1.5F, -8.3536F, -27.4322F, 7.0F, 8.0F, 5.0F, new CubeDeformation(-2.1F)).m_171514_(25, 83).m_171488_(-1.5F, -7.3536F, -25.2322F, 3.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(25, 83)
/* 41 */         .m_171488_(3.5F, -7.3536F, -25.2322F, 3.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(25, 83).m_171488_(3.5F, -7.3536F, -0.2322F, 3.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(25, 83)
/* 42 */         .m_171488_(-1.5F, -7.3536F, -0.2322F, 3.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 43 */         PartPose.m_171419_(-2.5F, -3.6464F, 11.7322F));
/* 44 */     PartDefinition ticket_machine_r1 = bone2.m_171599_("ticket_machine_r1", 
/* 45 */         CubeListBuilder.m_171558_().m_171514_(10, 78).m_171480_().m_171488_(-1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(10, 78).m_171488_(3.48F, -1.5F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 46 */         PartPose.m_171423_(0.01F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
/* 47 */     PartDefinition ticket_machine_r2 = bone2.m_171599_("ticket_machine_r2", 
/* 48 */         CubeListBuilder.m_171558_().m_171514_(10, 78).m_171480_().m_171488_(-1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(10, 78).m_171488_(3.48F, -1.5F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 49 */         PartPose.m_171423_(0.01F, 0.0F, -23.4645F, 0.7854F, 0.0F, 0.0F));
/* 50 */     PartDefinition ticket_machine_r3 = bone2.m_171599_("ticket_machine_r3", 
/* 51 */         CubeListBuilder.m_171558_().m_171514_(0, 78).m_171488_(1.0F, -2.5F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(10, 78).m_171480_().m_171488_(-3.98F, -1.5F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false), 
/* 52 */         PartPose.m_171423_(2.49F, -7.7839F, 0.0171F, 0.7418F, 0.0F, 0.0F));
/* 53 */     PartDefinition ticket_machine_r4 = bone2.m_171599_("ticket_machine_r4", 
/* 54 */         CubeListBuilder.m_171558_().m_171514_(10, 78).m_171480_().m_171488_(-4.0F, -1.5F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).m_171555_(false).m_171514_(24, 109).m_171488_(1.48F, -1.7F, -1.1F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
/* 55 */         .m_171514_(29, 102).m_171488_(1.48F, -1.1F, -1.1F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F)).m_171514_(24, 109).m_171488_(1.48F, -0.4F, -1.1F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).m_171514_(0, 78)
/* 56 */         .m_171488_(0.98F, -2.5F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 57 */         PartPose.m_171423_(2.51F, -7.7839F, -23.4816F, -0.7418F, 0.0F, 0.0F));
/* 58 */     PartDefinition ticket_machine_r5 = bone2.m_171599_("ticket_machine_r5", CubeListBuilder.m_171558_().m_171514_(0, 78).m_171488_(-1.5F, -3.0F, -1.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 59 */         PartPose.m_171423_(4.99F, -8.9706F, -2.7306F, 1.7453F, 0.0F, 0.0F));
/* 60 */     PartDefinition ticket_machine_r6 = bone2.m_171599_("ticket_machine_r6", CubeListBuilder.m_171558_().m_171514_(0, 78).m_171488_(-1.5F, -3.0F, -1.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), 
/* 61 */         PartPose.m_171423_(4.99F, -8.9706F, -20.7339F, -1.7453F, 0.0F, 0.0F));
/* 62 */     PartDefinition bone = ticket_machine.m_171599_("bone", CubeListBuilder.m_171558_().m_171514_(22, 40).m_171488_(-1.0F, -4.0207F, 2.8848F, 2.0F, 3.0F, 19.0F, new CubeDeformation(0.0F)).m_171514_(10, 50)
/* 63 */         .m_171488_(-1.0F, 0.0793F, 21.8848F, 2.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)).m_171514_(10, 50).m_171488_(-1.0F, 0.0793F, -1.1152F, 2.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, -12.0793F, -12.3848F));
/* 64 */     PartDefinition ticket_machine_r7 = bone.m_171599_("ticket_machine_r7", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-1.0F, -1.5F, -1.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 65 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));
/* 66 */     PartDefinition ticket_machine_r8 = bone.m_171599_("ticket_machine_r8", CubeListBuilder.m_171558_().m_171514_(0, 56).m_171488_(-1.0F, -0.5F, -1.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 67 */         PartPose.m_171423_(0.0F, 7.7257F, -0.0546F, 0.7854F, 0.0F, 0.0F));
/* 68 */     PartDefinition ticket_machine_r9 = bone.m_171599_("ticket_machine_r9", CubeListBuilder.m_171558_().m_171514_(0, 56).m_171488_(-1.0F, -0.5F, -2.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 69 */         PartPose.m_171423_(0.0F, 7.7257F, 24.8241F, -0.7854F, 0.0F, 0.0F));
/* 70 */     PartDefinition ticket_machine_r10 = bone.m_171599_("ticket_machine_r10", CubeListBuilder.m_171558_().m_171514_(0, 51).m_171488_(-1.0F, -1.5F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 71 */         PartPose.m_171423_(0.0F, 0.0F, 24.7696F, 0.3927F, 0.0F, 0.0F));
/* 72 */     PartDefinition ticket_machine_r11 = bone.m_171599_("ticket_machine_r11", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(-1.0F, -2.0F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.01F)), 
/* 73 */         PartPose.m_171423_(0.0F, -1.6869F, 2.1488F, 2.1817F, 0.0F, 0.0F));
/* 74 */     PartDefinition ticket_machine_r12 = bone.m_171599_("ticket_machine_r12", CubeListBuilder.m_171558_().m_171514_(0, 44).m_171488_(-1.0F, -2.5F, -2.0F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.01F)), 
/* 75 */         PartPose.m_171423_(0.0F, -1.8097F, 23.3171F, 0.9599F, 0.0F, 0.0F));
/* 76 */     PartDefinition bone4 = ticket_machine.m_171599_("bone4", CubeListBuilder.m_171558_().m_171514_(11, 106).m_171488_(0.0F, -4.0207F, 2.8848F, 0.0F, 3.0F, 19.0F, new CubeDeformation(0.1F)).m_171514_(26, 106)
/* 77 */         .m_171488_(0.0F, 0.0793F, 21.8848F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.1F)).m_171514_(26, 106).m_171488_(0.0F, 0.0793F, -1.1152F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.m_171419_(0.0F, -12.0793F, -12.3848F));
/* 78 */     PartDefinition ticket_machine_r13 = bone4.m_171599_("ticket_machine_r13", CubeListBuilder.m_171558_().m_171514_(26, 106).m_171488_(0.0F, -1.5F, -1.0F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.1F)), 
/* 79 */         PartPose.m_171423_(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));
/* 80 */     PartDefinition ticket_machine_r14 = bone4.m_171599_("ticket_machine_r14", CubeListBuilder.m_171558_().m_171514_(26, 106).m_171488_(0.0F, -0.5F, -1.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), 
/* 81 */         PartPose.m_171423_(0.0F, 7.7257F, -0.0546F, 0.7854F, 0.0F, 0.0F));
/* 82 */     PartDefinition ticket_machine_r15 = bone4.m_171599_("ticket_machine_r15", CubeListBuilder.m_171558_().m_171514_(26, 106).m_171488_(0.0F, -0.5F, -2.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), 
/* 83 */         PartPose.m_171423_(0.0F, 7.7257F, 24.8241F, -0.7854F, 0.0F, 0.0F));
/* 84 */     PartDefinition ticket_machine_r16 = bone4.m_171599_("ticket_machine_r16", CubeListBuilder.m_171558_().m_171514_(26, 106).m_171488_(0.0F, -1.5F, -2.0F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.1F)), 
/* 85 */         PartPose.m_171423_(0.0F, 0.0F, 24.7696F, 0.3927F, 0.0F, 0.0F));
/* 86 */     PartDefinition ticket_machine_r17 = bone4.m_171599_("ticket_machine_r17", CubeListBuilder.m_171558_().m_171514_(26, 106).m_171488_(0.0F, -2.5F, -1.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.09F)), 
/* 87 */         PartPose.m_171423_(0.0F, -1.8097F, 1.4525F, -0.9599F, 0.0F, 0.0F));
/* 88 */     PartDefinition ticket_machine_r18 = bone4.m_171599_("ticket_machine_r18", CubeListBuilder.m_171558_().m_171514_(26, 106).m_171488_(0.0F, -2.5F, -2.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.09F)), 
/* 89 */         PartPose.m_171423_(0.0F, -1.8097F, 23.3171F, 0.9599F, 0.0F, 0.0F));
/* 90 */     return LayerDefinition.m_171565_(meshdefinition, 128, 128);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 95 */     this.ticket_machine.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */   
/*    */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelticket_machine.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */