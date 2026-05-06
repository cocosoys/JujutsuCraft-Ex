/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.TodoAoiEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class TodoAoiModel
/*    */   extends GeoModel<TodoAoiEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(TodoAoiEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/todo_aoi.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(TodoAoiEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/todo_aoi.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(TodoAoiEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\TodoAoiModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */