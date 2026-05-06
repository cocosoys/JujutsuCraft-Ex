/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.DeathPaintingItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class DeathPaintingItemModel
/*    */   extends GeoModel<DeathPaintingItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(DeathPaintingItem animatable) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/death_paintings.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(DeathPaintingItem animatable) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/death_paintings.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(DeathPaintingItem animatable) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/death_paintings.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\DeathPaintingItemModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */