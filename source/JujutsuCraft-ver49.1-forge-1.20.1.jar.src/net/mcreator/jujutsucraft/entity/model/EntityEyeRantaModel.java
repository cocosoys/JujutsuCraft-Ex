/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityEyeRantaEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityEyeRantaModel
/*    */   extends GeoModel<EntityEyeRantaEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityEyeRantaEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/eye_ranta.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityEyeRantaEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/eye_ranta.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityEyeRantaEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityEyeRantaModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */