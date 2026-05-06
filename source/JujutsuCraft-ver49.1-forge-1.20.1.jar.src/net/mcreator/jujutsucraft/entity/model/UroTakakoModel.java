/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.UroTakakoEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class UroTakakoModel
/*    */   extends GeoModel<UroTakakoEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(UroTakakoEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/uro_takako.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(UroTakakoEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/uro_takako.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(UroTakakoEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\UroTakakoModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */