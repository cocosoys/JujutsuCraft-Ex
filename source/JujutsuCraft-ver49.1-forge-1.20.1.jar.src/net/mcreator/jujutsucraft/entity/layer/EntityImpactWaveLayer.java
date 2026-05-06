/*    */ package net.mcreator.jujutsucraft.entity.layer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.entity.EntityImpactWaveEntity;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.texture.OverlayTexture;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.cache.object.BakedGeoModel;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.renderer.GeoRenderer;
/*    */ import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
/*    */ 
/*    */ public class EntityImpactWaveLayer
/*    */   extends GeoRenderLayer<EntityImpactWaveEntity>
/*    */ {
/* 18 */   private static final ResourceLocation LAYER0 = new ResourceLocation("jujutsucraft", "textures/entities/orange.png");
/* 19 */   private static final ResourceLocation LAYER1 = new ResourceLocation("jujutsucraft", "textures/entities/flame_tiger.png");
/* 20 */   private static final ResourceLocation LAYER2 = new ResourceLocation("jujutsucraft", "textures/entities/red.png");
/*    */   
/*    */   public EntityImpactWaveLayer(GeoRenderer<EntityImpactWaveEntity> entityRenderer) {
/* 23 */     super(entityRenderer);
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(PoseStack poseStack, EntityImpactWaveEntity animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
/*    */     RenderType glowRenderType;
/* 29 */     if (((Integer)animatable.m_20088_().m_135370_(EntityImpactWaveEntity.DATA_mode)).intValue() == 2) {
/* 30 */       glowRenderType = RenderType.m_110488_(LAYER2);
/* 31 */     } else if (((Integer)animatable.m_20088_().m_135370_(EntityImpactWaveEntity.DATA_mode)).intValue() == 1) {
/* 32 */       glowRenderType = RenderType.m_110488_(LAYER1);
/*    */     } else {
/* 34 */       glowRenderType = RenderType.m_110488_(LAYER0);
/*    */     } 
/*    */     
/* 37 */     getRenderer().reRender(getDefaultBakedModel((GeoAnimatable)animatable), poseStack, bufferSource, (GeoAnimatable)animatable, glowRenderType, bufferSource.m_6299_(glowRenderType), partialTick, packedLight, OverlayTexture.f_118083_, 1.0F, 1.0F, 1.0F, 1.0F);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\layer\EntityImpactWaveLayer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */