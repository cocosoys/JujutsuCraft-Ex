/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.ModelMahoraga_dog6;
/*    */ import net.mcreator.jujutsucraft.entity.MahoragaDogEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class MahoragaDogRenderer extends MobRenderer<MahoragaDogEntity, ModelMahoraga_dog6<MahoragaDogEntity>> {
/*    */   public MahoragaDogRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new ModelMahoraga_dog6(context.m_174023_(ModelMahoraga_dog6.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(MahoragaDogEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/mahoraga_dog6.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\MahoragaDogRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */