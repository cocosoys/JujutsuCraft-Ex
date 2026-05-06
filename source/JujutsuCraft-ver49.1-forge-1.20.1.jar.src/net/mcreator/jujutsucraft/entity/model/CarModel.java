/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.CarEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class CarModel
/*    */   extends GeoModel<CarEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(CarEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/car.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(CarEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/car.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(CarEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\CarModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */