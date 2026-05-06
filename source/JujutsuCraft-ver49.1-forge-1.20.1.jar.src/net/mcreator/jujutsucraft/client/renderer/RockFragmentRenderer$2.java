/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelrock_fragment;
/*    */ import net.mcreator.jujutsucraft.entity.RockFragmentEntity;
/*    */ import net.mcreator.jujutsucraft.procedures.WoodenSpear1DisplayConditionProcedure;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.LivingEntityRenderer;
/*    */ import net.minecraft.client.renderer.entity.RenderLayerParent;
/*    */ import net.minecraft.client.renderer.entity.layers.RenderLayer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends RenderLayer<RockFragmentEntity, Modelrock_fragment<RockFragmentEntity>>
/*    */ {
/*    */   final ResourceLocation LAYER_TEXTURE;
/*    */   
/*    */   null(RenderLayerParent<RockFragmentEntity, Modelrock_fragment<RockFragmentEntity>> arg0) {
/* 39 */     super(arg0);
/* 40 */     this.LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/ball_maximum.png");
/*    */   }
/*    */   
/*    */   public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, RockFragmentEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 44 */     Level world = entity.m_9236_();
/* 45 */     double x = entity.m_20185_();
/* 46 */     double y = entity.m_20186_();
/* 47 */     double z = entity.m_20189_();
/* 48 */     if (WoodenSpear1DisplayConditionProcedure.execute((Entity)entity)) {
/* 49 */       VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110488_(this.LAYER_TEXTURE));
/* 50 */       ((Modelrock_fragment)m_117386_()).m_7695_(poseStack, vertexConsumer, light, LivingEntityRenderer.m_115338_((LivingEntity)entity, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\RockFragmentRenderer$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */