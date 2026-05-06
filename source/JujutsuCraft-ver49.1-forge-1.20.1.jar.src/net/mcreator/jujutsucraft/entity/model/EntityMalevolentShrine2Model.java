/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityMalevolentShrine2Entity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityMalevolentShrine2Model
/*    */   extends GeoModel<EntityMalevolentShrine2Entity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityMalevolentShrine2Entity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/malevolent_shrine_incomplete.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityMalevolentShrine2Entity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/malevolent_shrine_incomplete.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityMalevolentShrine2Entity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityMalevolentShrine2Model.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */