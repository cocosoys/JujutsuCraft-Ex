/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityCockroachEggsEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityCockroachEggsModel
/*    */   extends GeoModel<EntityCockroachEggsEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityCockroachEggsEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/cockroach_eggs.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityCockroachEggsEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/cockroach_eggs.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityCockroachEggsEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityCockroachEggsModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */