/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityJinichiDomain1Entity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityJinichiDomain1Model
/*    */   extends GeoModel<EntityJinichiDomain1Entity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityJinichiDomain1Entity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/jinichi_domain1.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityJinichiDomain1Entity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/jinichi_domain1.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityJinichiDomain1Entity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityJinichiDomain1Model.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */