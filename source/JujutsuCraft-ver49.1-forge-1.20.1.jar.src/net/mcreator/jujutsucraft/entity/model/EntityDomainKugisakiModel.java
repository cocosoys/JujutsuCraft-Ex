/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityDomainKugisakiEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityDomainKugisakiModel
/*    */   extends GeoModel<EntityDomainKugisakiEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityDomainKugisakiEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/kugisaki_domain.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityDomainKugisakiEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/kugisaki_domain.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityDomainKugisakiEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityDomainKugisakiModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */