/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.HeadJetItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class HeadJetModel
/*    */   extends GeoModel<HeadJetItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(HeadJetItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/head_jet.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(HeadJetItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/head_jet.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(HeadJetItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/head_jets.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\HeadJetModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */