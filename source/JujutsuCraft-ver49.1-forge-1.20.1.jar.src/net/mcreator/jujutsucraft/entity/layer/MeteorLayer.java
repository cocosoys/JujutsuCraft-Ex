/*    */ package net.mcreator.jujutsucraft.entity.layer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.entity.MeteorEntity;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.texture.OverlayTexture;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.cache.object.BakedGeoModel;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.renderer.GeoRenderer;
/*    */ import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
/*    */ 
/*    */ public class MeteorLayer
/*    */   extends GeoRenderLayer<MeteorEntity>
/*    */ {
/* 18 */   private static final ResourceLocation LAYER0 = new ResourceLocation("jujutsucraft", "textures/entities/flame.png");
/* 19 */   private static final ResourceLocation LAYER1 = new ResourceLocation("jujutsucraft", "textures/entities/ball_maximum.png");
/*    */   
/*    */   public MeteorLayer(GeoRenderer<MeteorEntity> entityRenderer) {
/* 22 */     super(entityRenderer);
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(PoseStack poseStack, MeteorEntity animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
/*    */     RenderType glowRenderType;
/* 28 */     if (((Integer)animatable.m_20088_().m_135370_(MeteorEntity.DATA_mode)).intValue() == 0) {
/* 29 */       glowRenderType = RenderType.m_110488_(LAYER0);
/*    */     } else {
/*    */       
/* 32 */       glowRenderType = RenderType.m_110488_(LAYER1);
/*    */     } 
/* 34 */     getRenderer().reRender(getDefaultBakedModel((GeoAnimatable)animatable), poseStack, bufferSource, (GeoAnimatable)animatable, glowRenderType, bufferSource.m_6299_(glowRenderType), partialTick, packedLight, OverlayTexture.f_118083_, 1.0F, 1.0F, 1.0F, 1.0F);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\layer\MeteorLayer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */