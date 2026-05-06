/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.GenericArmorLayer;
/*    */ import net.mcreator.jujutsucraft.GenericItemLayer;
/*    */ import net.mcreator.jujutsucraft.entity.EntityJacobsLadderCircleEntity;
/*    */ import net.mcreator.jujutsucraft.entity.layer.EntityJacobsLadderCircleLayer;
/*    */ import net.mcreator.jujutsucraft.entity.model.EntityJacobsLadderCircleModel;
/*    */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import software.bernie.geckolib.cache.object.BakedGeoModel;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ import software.bernie.geckolib.renderer.DynamicGeoEntityRenderer;
/*    */ import software.bernie.geckolib.renderer.GeoRenderer;
/*    */ import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
/*    */ 
/*    */ public class EntityJacobsLadderCircleRenderer extends DynamicGeoEntityRenderer<EntityJacobsLadderCircleEntity> {
/*    */   public EntityJacobsLadderCircleRenderer(EntityRendererProvider.Context renderManager) {
/* 25 */     super(renderManager, (GeoModel)new EntityJacobsLadderCircleModel());
/* 26 */     this.f_114477_ = 0.0F;
/* 27 */     addRenderLayer((GeoRenderLayer)new EntityJacobsLadderCircleLayer((GeoRenderer)this));
/* 28 */     addRenderLayer((GeoRenderLayer)new GenericArmorLayer(this));
/* 29 */     addRenderLayer((GeoRenderLayer)new GenericItemLayer(this));
/*    */   }
/*    */ 
/*    */   
/*    */   public RenderType getRenderType(EntityJacobsLadderCircleEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
/* 34 */     return RenderType.m_110473_(m_5478_((Entity)animatable));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void preRender(PoseStack poseStack, EntityJacobsLadderCircleEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 40 */     Level world = entity.m_9236_();
/* 41 */     double x = entity.m_20185_();
/* 42 */     double y = entity.m_20186_();
/* 43 */     double z = entity.m_20189_();
/* 44 */     float scale = (float)SizeByNBTProcedure.execute((Entity)entity);
/* 45 */     this.scaleHeight = scale;
/* 46 */     this.scaleWidth = scale;
/* 47 */     super.preRender(poseStack, (Entity)entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getDeathMaxRotation(EntityJacobsLadderCircleEntity entityLivingBaseIn) {
/* 52 */     return 0.0F;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityJacobsLadderCircleRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */