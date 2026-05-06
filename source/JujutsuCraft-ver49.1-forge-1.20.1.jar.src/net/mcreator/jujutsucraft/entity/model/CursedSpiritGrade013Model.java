/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade013Entity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class CursedSpiritGrade013Model
/*    */   extends GeoModel<CursedSpiritGrade013Entity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(CursedSpiritGrade013Entity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/cursedspirit0_13.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(CursedSpiritGrade013Entity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/cursedspirit0_13.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(CursedSpiritGrade013Entity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\CursedSpiritGrade013Model.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */