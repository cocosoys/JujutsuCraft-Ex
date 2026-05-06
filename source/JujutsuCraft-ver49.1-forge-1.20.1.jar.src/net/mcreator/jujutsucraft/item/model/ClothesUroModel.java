/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.ClothesUroItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class ClothesUroModel
/*    */   extends GeoModel<ClothesUroItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(ClothesUroItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/clothes_uro.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(ClothesUroItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/clothes_uro.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(ClothesUroItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/clothes_uro.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\ClothesUroModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */