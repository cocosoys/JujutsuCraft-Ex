/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.MahitoHand1Item;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class MahitoHand1ItemModel
/*    */   extends GeoModel<MahitoHand1Item>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(MahitoHand1Item animatable) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/mahito_hand1.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(MahitoHand1Item animatable) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/mahito_hand1.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(MahitoHand1Item animatable) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/mahito_hand1.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\MahitoHand1ItemModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */