/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityDomainInumakiEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityDomainInumakiModel
/*    */   extends GeoModel<EntityDomainInumakiEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityDomainInumakiEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/inumaki_domain.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityDomainInumakiEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/inumaki_domain.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityDomainInumakiEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityDomainInumakiModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */