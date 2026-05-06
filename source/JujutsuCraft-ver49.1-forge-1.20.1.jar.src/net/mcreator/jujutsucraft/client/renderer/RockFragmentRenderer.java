/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelrock_fragment;
/*    */ import net.mcreator.jujutsucraft.entity.RockFragmentEntity;
/*    */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.WoodenSpear1DisplayConditionProcedure;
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
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ public class RockFragmentRenderer extends MobRenderer<RockFragmentEntity, Modelrock_fragment<RockFragmentEntity>> {
/*    */   public RockFragmentRenderer(EntityRendererProvider.Context context) {
/* 23 */     super(context, (EntityModel)new Modelrock_fragment(context.m_174023_(Modelrock_fragment.LAYER_LOCATION)), 0.0F);
/* 24 */     m_115326_(new RenderLayer<RockFragmentEntity, Modelrock_fragment<RockFragmentEntity>>((RenderLayerParent)this) {
/* 25 */           final ResourceLocation LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/ball_maximum.png");
/*    */ 
/*    */           
/*    */           public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, RockFragmentEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 29 */             Level world = entity.m_9236_();
/* 30 */             double x = entity.m_20185_();
/* 31 */             double y = entity.m_20186_();
/* 32 */             double z = entity.m_20189_();
/* 33 */             if (WoodenSpear1DisplayConditionProcedure.execute((Entity)entity)) {
/* 34 */               VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110458_(this.LAYER_TEXTURE));
/* 35 */               ((Modelrock_fragment)m_117386_()).m_7695_(poseStack, vertexConsumer, light, LivingEntityRenderer.m_115338_((LivingEntity)entity, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
/*    */             } 
/*    */           }
/*    */         });
/* 39 */     m_115326_(new RenderLayer<RockFragmentEntity, Modelrock_fragment<RockFragmentEntity>>((RenderLayerParent)this) {
/* 40 */           final ResourceLocation LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/ball_maximum.png");
/*    */ 
/*    */           
/*    */           public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, RockFragmentEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 44 */             Level world = entity.m_9236_();
/* 45 */             double x = entity.m_20185_();
/* 46 */             double y = entity.m_20186_();
/* 47 */             double z = entity.m_20189_();
/* 48 */             if (WoodenSpear1DisplayConditionProcedure.execute((Entity)entity)) {
/* 49 */               VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110488_(this.LAYER_TEXTURE));
/* 50 */               ((Modelrock_fragment)m_117386_()).m_7695_(poseStack, vertexConsumer, light, LivingEntityRenderer.m_115338_((LivingEntity)entity, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
/*    */             } 
/*    */           }
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(RockFragmentEntity entity, PoseStack poseStack, float f) {
/* 58 */     Level world = entity.m_9236_();
/* 59 */     double x = entity.m_20185_();
/* 60 */     double y = entity.m_20186_();
/* 61 */     double z = entity.m_20189_();
/* 62 */     float scale = (float)SizeByNBTProcedure.execute((Entity)entity);
/* 63 */     poseStack.m_85841_(scale, scale, scale);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(RockFragmentEntity entity) {
/* 68 */     return new ResourceLocation("jujutsucraft:textures/entities/rock_fragment.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\RockFragmentRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */