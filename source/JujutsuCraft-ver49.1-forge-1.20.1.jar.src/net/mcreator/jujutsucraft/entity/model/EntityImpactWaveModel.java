/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityImpactWaveEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.constant.DataTickets;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
/*    */ import software.bernie.geckolib.core.animation.AnimationState;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ import software.bernie.geckolib.model.data.EntityModelData;
/*    */ 
/*    */ 
/*    */ public class EntityImpactWaveModel
/*    */   extends GeoModel<EntityImpactWaveEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityImpactWaveEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "animations/rubble.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityImpactWaveEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "geo/rubble.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityImpactWaveEntity entity) {
/* 27 */     return new ResourceLocation("jujutsucraft", "textures/entities/clear.png");
/*    */   }
/*    */ 
/*    */   
/*    */   public void setCustomAnimations(EntityImpactWaveEntity animatable, long instanceId, AnimationState animationState) {
/* 32 */     CoreGeoBone head = getAnimationProcessor().getBone("head");
/* 33 */     if (head != null) {
/* 34 */       EntityModelData entityData = (EntityModelData)animationState.getData(DataTickets.ENTITY_MODEL_DATA);
/* 35 */       head.setRotX(entityData.headPitch() * 0.017453292F);
/* 36 */       head.setRotY(entityData.netHeadYaw() * 0.017453292F);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityImpactWaveModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */