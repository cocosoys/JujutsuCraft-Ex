/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelwooden_spear1;
/*    */ import net.mcreator.jujutsucraft.entity.WoodenSpear1Entity;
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
/*    */ class null
/*    */   extends RenderLayer<WoodenSpear1Entity, Modelwooden_spear1<WoodenSpear1Entity>> {
/*    */   final ResourceLocation LAYER_TEXTURE;
/*    */   
/*    */   null(RenderLayerParent<WoodenSpear1Entity, Modelwooden_spear1<WoodenSpear1Entity>> arg0) {
/* 23 */     super(arg0);
/* 24 */     this.LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/hand.png");
/*    */   }
/*    */   
/*    */   public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, WoodenSpear1Entity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 28 */     Level world = entity.m_9236_();
/* 29 */     double x = entity.m_20185_();
/* 30 */     double y = entity.m_20186_();
/* 31 */     double z = entity.m_20189_();
/* 32 */     if (WoodenSpear1DisplayConditionProcedure.execute((Entity)entity)) {
/* 33 */       VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110458_(this.LAYER_TEXTURE));
/* 34 */       ((Modelwooden_spear1)m_117386_()).m_7695_(poseStack, vertexConsumer, light, LivingEntityRenderer.m_115338_((LivingEntity)entity, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\WoodenSpear1Renderer$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */