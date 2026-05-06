/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.GenericArmorLayer;
/*    */ import net.mcreator.jujutsucraft.GenericItemLayer;
/*    */ import net.mcreator.jujutsucraft.entity.RozetsuShikigamiVessel2Entity;
/*    */ import net.mcreator.jujutsucraft.entity.model.RozetsuShikigamiVessel2Model;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import software.bernie.geckolib.cache.object.BakedGeoModel;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ import software.bernie.geckolib.renderer.DynamicGeoEntityRenderer;
/*    */ import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
/*    */ 
/*    */ public class RozetsuShikigamiVessel2Renderer extends DynamicGeoEntityRenderer<RozetsuShikigamiVessel2Entity> {
/*    */   public RozetsuShikigamiVessel2Renderer(EntityRendererProvider.Context renderManager) {
/* 22 */     super(renderManager, (GeoModel)new RozetsuShikigamiVessel2Model());
/* 23 */     this.f_114477_ = 0.0F;
/* 24 */     addRenderLayer((GeoRenderLayer)new GenericArmorLayer(this));
/* 25 */     addRenderLayer((GeoRenderLayer)new GenericItemLayer(this));
/*    */   }
/*    */ 
/*    */   
/*    */   public RenderType getRenderType(RozetsuShikigamiVessel2Entity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
/* 30 */     return RenderType.m_110473_(m_5478_((Entity)animatable));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void preRender(PoseStack poseStack, RozetsuShikigamiVessel2Entity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 36 */     float scale = 1.0F;
/* 37 */     this.scaleHeight = scale;
/* 38 */     this.scaleWidth = scale;
/* 39 */     super.preRender(poseStack, (Entity)entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getDeathMaxRotation(RozetsuShikigamiVessel2Entity entityLivingBaseIn) {
/* 44 */     return 0.0F;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\RozetsuShikigamiVessel2Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */