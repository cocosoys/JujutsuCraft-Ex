/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelball;
/*    */ import net.mcreator.jujutsucraft.entity.TrueSphereEntity;
/*    */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.client.renderer.entity.RenderLayerParent;
/*    */ import net.minecraft.client.renderer.entity.layers.RenderLayer;
/*    */ import net.minecraft.client.renderer.texture.OverlayTexture;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ public class TrueSphereRenderer extends MobRenderer<TrueSphereEntity, Modelball<TrueSphereEntity>> {
/*    */   public TrueSphereRenderer(EntityRendererProvider.Context context) {
/* 22 */     super(context, (EntityModel)new Modelball(context.m_174023_(Modelball.LAYER_LOCATION)), 0.0F);
/* 23 */     m_115326_(new RenderLayer<TrueSphereEntity, Modelball<TrueSphereEntity>>((RenderLayerParent)this) {
/* 24 */           final ResourceLocation LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/tex_black.png");
/*    */ 
/*    */           
/*    */           public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, TrueSphereEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 28 */             VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110488_(this.LAYER_TEXTURE));
/* 29 */             ((Modelball)m_117386_()).m_7695_(poseStack, vertexConsumer, light, OverlayTexture.f_118083_, 1.0F, 1.0F, 1.0F, 1.0F);
/*    */           }
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(TrueSphereEntity entity, PoseStack poseStack, float f) {
/* 36 */     Level world = entity.m_9236_();
/* 37 */     double x = entity.m_20185_();
/* 38 */     double y = entity.m_20186_();
/* 39 */     double z = entity.m_20189_();
/* 40 */     float scale = (float)SizeByNBTProcedure.execute((Entity)entity);
/* 41 */     poseStack.m_85841_(scale, scale, scale);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(TrueSphereEntity entity) {
/* 46 */     return new ResourceLocation("jujutsucraft:textures/entities/tex_black.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\TrueSphereRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */