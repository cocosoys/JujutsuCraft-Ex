/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityTreeEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityTreeModel
/*    */   extends GeoModel<EntityTreeEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityTreeEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/tree.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityTreeEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/tree.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityTreeEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityTreeModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */