/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.MergedBeastAgitoEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class MergedBeastAgitoModel
/*    */   extends GeoModel<MergedBeastAgitoEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(MergedBeastAgitoEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/merged_beast_agito.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(MergedBeastAgitoEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/merged_beast_agito.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(MergedBeastAgitoEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\MergedBeastAgitoModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */