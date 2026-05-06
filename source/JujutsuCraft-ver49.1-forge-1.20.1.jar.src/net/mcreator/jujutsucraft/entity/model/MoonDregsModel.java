/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.MoonDregsEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class MoonDregsModel
/*    */   extends GeoModel<MoonDregsEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(MoonDregsEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/moon_dregs.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(MoonDregsEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/moon_dregs.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(MoonDregsEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\MoonDregsModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */