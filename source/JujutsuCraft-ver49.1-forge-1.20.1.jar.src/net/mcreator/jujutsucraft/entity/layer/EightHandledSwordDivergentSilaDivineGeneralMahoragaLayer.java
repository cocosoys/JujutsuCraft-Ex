/*    */ package net.mcreator.jujutsucraft.entity.layer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.entity.EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.texture.OverlayTexture;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.cache.object.BakedGeoModel;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.renderer.GeoRenderer;
/*    */ import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
/*    */ 
/*    */ public class EightHandledSwordDivergentSilaDivineGeneralMahoragaLayer
/*    */   extends GeoRenderLayer<EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity>
/*    */ {
/* 18 */   private static final ResourceLocation LAYER = new ResourceLocation("jujutsucraft", "textures/entities/mahoraga_glowing.png");
/*    */   
/*    */   public EightHandledSwordDivergentSilaDivineGeneralMahoragaLayer(GeoRenderer<EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity> entityRenderer) {
/* 21 */     super(entityRenderer);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void render(PoseStack poseStack, EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
/* 27 */     RenderType glowRenderType = RenderType.m_110488_(LAYER);
/* 28 */     getRenderer().reRender(getDefaultBakedModel((GeoAnimatable)animatable), poseStack, bufferSource, (GeoAnimatable)animatable, glowRenderType, bufferSource.m_6299_(glowRenderType), partialTick, packedLight, OverlayTexture.f_118083_, 1.0F, 1.0F, 1.0F, 1.0F);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\layer\EightHandledSwordDivergentSilaDivineGeneralMahoragaLayer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */