/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.HanamiEyeItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class HanamiEyeModel
/*    */   extends GeoModel<HanamiEyeItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(HanamiEyeItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/hanami_eye.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(HanamiEyeItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/hanami_eye.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(HanamiEyeItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/hanami_eye.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\HanamiEyeModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */