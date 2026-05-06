/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.YagaMasamichiEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class YagaMasamichiModel
/*    */   extends GeoModel<YagaMasamichiEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(YagaMasamichiEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/human.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(YagaMasamichiEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/human.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(YagaMasamichiEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\YagaMasamichiModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */