/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade112Entity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class CursedSpiritGrade112Model
/*    */   extends GeoModel<CursedSpiritGrade112Entity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(CursedSpiritGrade112Entity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/cursedspirit1_12.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(CursedSpiritGrade112Entity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/cursedspirit1_12.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(CursedSpiritGrade112Entity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\CursedSpiritGrade112Model.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */