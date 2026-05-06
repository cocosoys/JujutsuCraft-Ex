/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.RozetsuEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class RozetsuModel
/*    */   extends GeoModel<RozetsuEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(RozetsuEntity entity) {
/* 12 */     if (((Integer)entity.m_20088_().m_135370_(RozetsuEntity.DATA_form)).intValue() == 1) {
/* 13 */       return new ResourceLocation("jujutsucraft", "animations/rozetsu2.animation.json");
/*    */     }
/* 15 */     return new ResourceLocation("jujutsucraft", "animations/rozetsu.animation.json");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(RozetsuEntity entity) {
/* 21 */     if (((Integer)entity.m_20088_().m_135370_(RozetsuEntity.DATA_form)).intValue() == 1) {
/* 22 */       return new ResourceLocation("jujutsucraft", "geo/rozetsu2.geo.json");
/*    */     }
/* 24 */     return new ResourceLocation("jujutsucraft", "geo/rozetsu.geo.json");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(RozetsuEntity entity) {
/* 30 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\RozetsuModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */