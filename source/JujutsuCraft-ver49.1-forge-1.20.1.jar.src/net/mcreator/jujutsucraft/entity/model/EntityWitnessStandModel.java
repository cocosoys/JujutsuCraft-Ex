/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityWitnessStandEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityWitnessStandModel
/*    */   extends GeoModel<EntityWitnessStandEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityWitnessStandEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/witness_stand.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityWitnessStandEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/witness_stand.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityWitnessStandEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityWitnessStandModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */