/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.MiguelDancerEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class MiguelDancerModel
/*    */   extends GeoModel<MiguelDancerEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(MiguelDancerEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/human.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(MiguelDancerEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/human.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(MiguelDancerEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\MiguelDancerModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */