/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.PlayfulCloudItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class PlayfulCloudItemModel
/*    */   extends GeoModel<PlayfulCloudItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(PlayfulCloudItem animatable) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/playful_cloud.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(PlayfulCloudItem animatable) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/playful_cloud.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(PlayfulCloudItem animatable) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/playful_cloud.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\PlayfulCloudItemModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */