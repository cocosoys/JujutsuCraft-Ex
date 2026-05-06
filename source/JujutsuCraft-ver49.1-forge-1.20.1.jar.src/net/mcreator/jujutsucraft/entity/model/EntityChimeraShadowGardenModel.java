/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityChimeraShadowGardenEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityChimeraShadowGardenModel
/*    */   extends GeoModel<EntityChimeraShadowGardenEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityChimeraShadowGardenEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/chimera_shadow_garden.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityChimeraShadowGardenEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/chimera_shadow_garden.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityChimeraShadowGardenEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityChimeraShadowGardenModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */