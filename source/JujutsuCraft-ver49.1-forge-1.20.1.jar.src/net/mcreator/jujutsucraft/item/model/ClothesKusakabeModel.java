/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.ClothesKusakabeItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class ClothesKusakabeModel
/*    */   extends GeoModel<ClothesKusakabeItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(ClothesKusakabeItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/clothes_kusakabe.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(ClothesKusakabeItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/clothes_kusakabe.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(ClothesKusakabeItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/clothes_kusakabe.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\ClothesKusakabeModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */