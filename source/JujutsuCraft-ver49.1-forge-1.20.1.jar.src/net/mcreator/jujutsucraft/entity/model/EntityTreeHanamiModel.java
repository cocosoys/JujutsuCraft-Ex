/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityTreeHanamiEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityTreeHanamiModel
/*    */   extends GeoModel<EntityTreeHanamiEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityTreeHanamiEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/tree_hanami.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityTreeHanamiEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/tree_hanami.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityTreeHanamiEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityTreeHanamiModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */