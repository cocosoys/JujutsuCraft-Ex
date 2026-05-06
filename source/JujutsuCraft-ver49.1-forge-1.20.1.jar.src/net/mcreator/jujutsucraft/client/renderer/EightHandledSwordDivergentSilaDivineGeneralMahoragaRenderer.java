/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.entity.EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity;
/*    */ import net.mcreator.jujutsucraft.entity.layer.EightHandledSwordDivergentSilaDivineGeneralMahoragaLayer;
/*    */ import net.mcreator.jujutsucraft.entity.model.EightHandledSwordDivergentSilaDivineGeneralMahoragaModel;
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
/*    */ import software.bernie.geckolib.renderer.GeoEntityRenderer;
/*    */ import software.bernie.geckolib.renderer.GeoRenderer;
/*    */ import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
/*    */ 
/*    */ public class EightHandledSwordDivergentSilaDivineGeneralMahoragaRenderer
/*    */   extends GeoEntityRenderer<EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity> {
/*    */   public EightHandledSwordDivergentSilaDivineGeneralMahoragaRenderer(EntityRendererProvider.Context renderManager) {
/* 25 */     super(renderManager, (GeoModel)new EightHandledSwordDivergentSilaDivineGeneralMahoragaModel());
/* 26 */     this.f_114477_ = 0.0F;
/* 27 */     addRenderLayer((GeoRenderLayer)new EightHandledSwordDivergentSilaDivineGeneralMahoragaLayer((GeoRenderer)this));
/*    */   }
/*    */ 
/*    */   
/*    */   public RenderType getRenderType(EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
/* 32 */     return RenderType.m_110473_(m_5478_((Entity)animatable));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void preRender(PoseStack poseStack, EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 38 */     Level world = entity.m_9236_();
/* 39 */     double x = entity.m_20185_();
/* 40 */     double y = entity.m_20186_();
/* 41 */     double z = entity.m_20189_();
/* 42 */     float scale = (float)SizeByNBTProcedure.execute((Entity)entity);
/* 43 */     this.scaleHeight = scale;
/* 44 */     this.scaleWidth = scale;
/* 45 */     super.preRender(poseStack, (Entity)entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getDeathMaxRotation(EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity entityLivingBaseIn) {
/* 50 */     return 0.0F;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EightHandledSwordDivergentSilaDivineGeneralMahoragaRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */