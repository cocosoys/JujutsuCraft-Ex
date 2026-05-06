/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.HeadPropellerItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class HeadPropellerModel
/*    */   extends GeoModel<HeadPropellerItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(HeadPropellerItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/head_propeller.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(HeadPropellerItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/head_propeller.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(HeadPropellerItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/head_propeller.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\HeadPropellerModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */