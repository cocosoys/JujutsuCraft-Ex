/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.ClothesDagonItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class ClothesDagonModel
/*    */   extends GeoModel<ClothesDagonItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(ClothesDagonItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/clothes_dagon.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(ClothesDagonItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/clothes_dagon.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(ClothesDagonItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/dagon2.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\ClothesDagonModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */