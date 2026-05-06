/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.ClothesAngelItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class ClothesAngelModel
/*    */   extends GeoModel<ClothesAngelItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(ClothesAngelItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/clothes_angel.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(ClothesAngelItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/clothes_angel.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(ClothesAngelItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/clothes_angel.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\ClothesAngelModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */