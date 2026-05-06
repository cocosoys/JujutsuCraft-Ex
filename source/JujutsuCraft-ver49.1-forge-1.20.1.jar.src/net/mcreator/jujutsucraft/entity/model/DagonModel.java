/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.DagonEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class DagonModel
/*    */   extends GeoModel<DagonEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(DagonEntity entity) {
/* 12 */     if (((Integer)entity.m_20088_().m_135370_(DagonEntity.DATA_form)).intValue() == 1) {
/* 13 */       return new ResourceLocation("jujutsucraft", "animations/dagon2.animation.json");
/*    */     }
/* 15 */     return new ResourceLocation("jujutsucraft", "animations/dagon1.animation.json");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(DagonEntity entity) {
/* 21 */     if (((Integer)entity.m_20088_().m_135370_(DagonEntity.DATA_form)).intValue() == 1) {
/* 22 */       return new ResourceLocation("jujutsucraft", "geo/dagon2.geo.json");
/*    */     }
/* 24 */     return new ResourceLocation("jujutsucraft", "geo/dagon1.geo.json");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(DagonEntity entity) {
/* 31 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\DagonModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */