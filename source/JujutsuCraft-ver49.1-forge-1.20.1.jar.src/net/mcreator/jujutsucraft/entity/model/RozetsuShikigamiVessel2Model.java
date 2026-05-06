/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.RozetsuShikigamiVessel2Entity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class RozetsuShikigamiVessel2Model
/*    */   extends GeoModel<RozetsuShikigamiVessel2Entity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(RozetsuShikigamiVessel2Entity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/rozetsu_shikigami_tenshadows_reinforce.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(RozetsuShikigamiVessel2Entity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/rozetsu_shikigami_tenshadows_reinforce.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(RozetsuShikigamiVessel2Entity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\RozetsuShikigamiVessel2Model.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */