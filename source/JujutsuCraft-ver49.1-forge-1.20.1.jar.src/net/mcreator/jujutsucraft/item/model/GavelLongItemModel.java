/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.GavelLongItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class GavelLongItemModel
/*    */   extends GeoModel<GavelLongItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(GavelLongItem animatable) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/gavel.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(GavelLongItem animatable) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/gavel.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(GavelLongItem animatable) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/gavel.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\GavelLongItemModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */