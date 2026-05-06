/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.ExecutionersSwordItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class ExecutionersSwordItemModel
/*    */   extends GeoModel<ExecutionersSwordItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(ExecutionersSwordItem animatable) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/gavel.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(ExecutionersSwordItem animatable) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/gavel.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(ExecutionersSwordItem animatable) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/gavel.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\ExecutionersSwordItemModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */