/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade010Entity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class CursedSpiritGrade010Model
/*    */   extends GeoModel<CursedSpiritGrade010Entity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(CursedSpiritGrade010Entity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/yamata_no_orochi.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(CursedSpiritGrade010Entity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/yamata_no_orochi.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(CursedSpiritGrade010Entity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\CursedSpiritGrade010Model.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */