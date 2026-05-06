/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityHeartEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityHeartModel
/*    */   extends GeoModel<EntityHeartEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityHeartEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/heart.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityHeartEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/heart.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityHeartEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityHeartModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */