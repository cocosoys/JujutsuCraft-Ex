/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.InsectArmorItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class InsectArmorModel
/*    */   extends GeoModel<InsectArmorItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(InsectArmorItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/insect_armor.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(InsectArmorItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/insect_armor.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(InsectArmorItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/insect_armor.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\InsectArmorModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */