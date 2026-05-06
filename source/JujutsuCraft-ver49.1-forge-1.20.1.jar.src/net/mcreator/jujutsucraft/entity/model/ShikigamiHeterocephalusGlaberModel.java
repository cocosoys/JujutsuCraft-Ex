/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.ShikigamiHeterocephalusGlaberEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class ShikigamiHeterocephalusGlaberModel
/*    */   extends GeoModel<ShikigamiHeterocephalusGlaberEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(ShikigamiHeterocephalusGlaberEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/shikigami_dhruvrakdawala1.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(ShikigamiHeterocephalusGlaberEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/shikigami_dhruvrakdawala1.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(ShikigamiHeterocephalusGlaberEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\ShikigamiHeterocephalusGlaberModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */