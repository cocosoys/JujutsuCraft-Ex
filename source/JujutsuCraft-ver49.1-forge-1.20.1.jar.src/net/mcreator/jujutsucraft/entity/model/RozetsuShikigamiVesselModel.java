/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.RozetsuShikigamiVesselEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class RozetsuShikigamiVesselModel
/*    */   extends GeoModel<RozetsuShikigamiVesselEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(RozetsuShikigamiVesselEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/rozetsu_shikigami_vessel.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(RozetsuShikigamiVesselEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/rozetsu_shikigami_vessel.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(RozetsuShikigamiVesselEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\RozetsuShikigamiVesselModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */