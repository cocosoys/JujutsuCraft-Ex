/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.SwordOptionItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class SwordOptionItemModel
/*    */   extends GeoModel<SwordOptionItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(SwordOptionItem animatable) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/sword_option.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(SwordOptionItem animatable) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/sword_option.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(SwordOptionItem animatable) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/playful_cloud.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\SwordOptionItemModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */