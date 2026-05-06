/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.ShikigamiPterosaurEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class ShikigamiPterosaurModel
/*    */   extends GeoModel<ShikigamiPterosaurEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(ShikigamiPterosaurEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/shikigami_dhruvrakdawala2.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(ShikigamiPterosaurEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/shikigami_dhruvrakdawala2.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(ShikigamiPterosaurEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\ShikigamiPterosaurModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */