/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityJinichiDomain2Entity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityJinichiDomain2Model
/*    */   extends GeoModel<EntityJinichiDomain2Entity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityJinichiDomain2Entity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/jinichi_domain2.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityJinichiDomain2Entity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/jinichi_domain2.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityJinichiDomain2Entity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityJinichiDomain2Model.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */