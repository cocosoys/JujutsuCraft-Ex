/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityThreefoldAfflictionEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityThreefoldAfflictionModel
/*    */   extends GeoModel<EntityThreefoldAfflictionEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityThreefoldAfflictionEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/threefold_affliction.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityThreefoldAfflictionEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/threefold_affliction.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityThreefoldAfflictionEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityThreefoldAfflictionModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */