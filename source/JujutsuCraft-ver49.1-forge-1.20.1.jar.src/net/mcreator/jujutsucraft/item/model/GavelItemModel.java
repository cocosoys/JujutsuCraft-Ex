/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.GavelItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class GavelItemModel
/*    */   extends GeoModel<GavelItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(GavelItem animatable) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/gavel.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(GavelItem animatable) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/gavel.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(GavelItem animatable) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/gavel.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\GavelItemModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */