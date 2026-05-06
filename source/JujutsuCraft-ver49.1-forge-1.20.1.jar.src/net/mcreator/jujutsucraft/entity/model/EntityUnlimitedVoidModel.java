/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityUnlimitedVoidEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityUnlimitedVoidModel
/*    */   extends GeoModel<EntityUnlimitedVoidEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityUnlimitedVoidEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/entity_unlimited_void.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityUnlimitedVoidEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/entity_unlimited_void.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityUnlimitedVoidEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityUnlimitedVoidModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */