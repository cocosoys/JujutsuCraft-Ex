/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityTempleMainEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityTempleMainModel
/*    */   extends GeoModel<EntityTempleMainEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityTempleMainEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/entity_temple_main.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityTempleMainEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/entity_temple_main.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityTempleMainEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityTempleMainModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */