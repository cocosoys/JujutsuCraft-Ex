/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade02Entity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class CursedSpiritGrade02Model
/*    */   extends GeoModel<CursedSpiritGrade02Entity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(CursedSpiritGrade02Entity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/hanako.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(CursedSpiritGrade02Entity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/hanako.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(CursedSpiritGrade02Entity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\CursedSpiritGrade02Model.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */