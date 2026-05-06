/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.ItadoriYujiPaperItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class ItadoriYujiPaperModel
/*    */   extends GeoModel<ItadoriYujiPaperItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(ItadoriYujiPaperItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/itadori_paper.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(ItadoriYujiPaperItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/itadori_paper.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(ItadoriYujiPaperItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/itadori_paper.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\ItadoriYujiPaperModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */