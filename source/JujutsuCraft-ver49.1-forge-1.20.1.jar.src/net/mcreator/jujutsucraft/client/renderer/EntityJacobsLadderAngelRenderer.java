/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.GenericArmorLayer;
/*    */ import net.mcreator.jujutsucraft.GenericItemLayer;
/*    */ import net.mcreator.jujutsucraft.entity.EntityJacobsLadderAngelEntity;
/*    */ import net.mcreator.jujutsucraft.entity.layer.EntityJacobsLadderAngelLayer;
/*    */ import net.mcreator.jujutsucraft.entity.model.EntityJacobsLadderAngelModel;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import software.bernie.geckolib.cache.object.BakedGeoModel;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ import software.bernie.geckolib.renderer.DynamicGeoEntityRenderer;
/*    */ import software.bernie.geckolib.renderer.GeoRenderer;
/*    */ import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
/*    */ 
/*    */ public class EntityJacobsLadderAngelRenderer extends DynamicGeoEntityRenderer<EntityJacobsLadderAngelEntity> {
/*    */   public EntityJacobsLadderAngelRenderer(EntityRendererProvider.Context renderManager) {
/* 23 */     super(renderManager, (GeoModel)new EntityJacobsLadderAngelModel());
/* 24 */     this.f_114477_ = 0.0F;
/* 25 */     addRenderLayer((GeoRenderLayer)new EntityJacobsLadderAngelLayer((GeoRenderer)this));
/* 26 */     addRenderLayer((GeoRenderLayer)new GenericArmorLayer(this));
/* 27 */     addRenderLayer((GeoRenderLayer)new GenericItemLayer(this));
/*    */   }
/*    */ 
/*    */   
/*    */   public RenderType getRenderType(EntityJacobsLadderAngelEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
/* 32 */     return RenderType.m_110473_(m_5478_((Entity)animatable));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void preRender(PoseStack poseStack, EntityJacobsLadderAngelEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 38 */     float scale = 1.0F;
/* 39 */     this.scaleHeight = scale;
/* 40 */     this.scaleWidth = scale;
/* 41 */     super.preRender(poseStack, (Entity)entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityJacobsLadderAngelRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */