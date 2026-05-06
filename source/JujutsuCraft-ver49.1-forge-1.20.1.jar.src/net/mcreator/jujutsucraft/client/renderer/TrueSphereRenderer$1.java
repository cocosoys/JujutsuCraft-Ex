/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelball;
/*    */ import net.mcreator.jujutsucraft.entity.TrueSphereEntity;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.RenderLayerParent;
/*    */ import net.minecraft.client.renderer.entity.layers.RenderLayer;
/*    */ import net.minecraft.client.renderer.texture.OverlayTexture;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends RenderLayer<TrueSphereEntity, Modelball<TrueSphereEntity>>
/*    */ {
/*    */   final ResourceLocation LAYER_TEXTURE;
/*    */   
/*    */   null(RenderLayerParent<TrueSphereEntity, Modelball<TrueSphereEntity>> arg0) {
/* 23 */     super(arg0);
/* 24 */     this.LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/tex_black.png");
/*    */   }
/*    */   
/*    */   public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, TrueSphereEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 28 */     VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110488_(this.LAYER_TEXTURE));
/* 29 */     ((Modelball)m_117386_()).m_7695_(poseStack, vertexConsumer, light, OverlayTexture.f_118083_, 1.0F, 1.0F, 1.0F, 1.0F);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\TrueSphereRenderer$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */