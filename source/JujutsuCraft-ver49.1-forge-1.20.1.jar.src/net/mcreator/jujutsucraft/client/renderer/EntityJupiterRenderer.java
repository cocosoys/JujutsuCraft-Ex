/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelball;
/*    */ import net.mcreator.jujutsucraft.entity.EntityJupiterEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.LivingEntityRenderer;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.client.renderer.entity.RenderLayerParent;
/*    */ import net.minecraft.client.renderer.entity.layers.RenderLayer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class EntityJupiterRenderer extends MobRenderer<EntityJupiterEntity, Modelball<EntityJupiterEntity>> {
/*    */   public EntityJupiterRenderer(EntityRendererProvider.Context context) {
/* 20 */     super(context, (EntityModel)new Modelball(context.m_174023_(Modelball.LAYER_LOCATION)), 0.0F);
/* 21 */     m_115326_(new RenderLayer<EntityJupiterEntity, Modelball<EntityJupiterEntity>>((RenderLayerParent)this) {
/* 22 */           final ResourceLocation LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/tex_jupiter.png");
/*    */ 
/*    */           
/*    */           public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, EntityJupiterEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 26 */             VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110488_(this.LAYER_TEXTURE));
/* 27 */             ((Modelball)m_117386_()).m_7695_(poseStack, vertexConsumer, light, LivingEntityRenderer.m_115338_((LivingEntity)entity, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
/*    */           }
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(EntityJupiterEntity entity, PoseStack poseStack, float f) {
/* 34 */     poseStack.m_85841_(24.0F, 24.0F, 24.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntityJupiterEntity entity) {
/* 39 */     return new ResourceLocation("jujutsucraft:textures/entities/tex_jupiter.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityJupiterRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */