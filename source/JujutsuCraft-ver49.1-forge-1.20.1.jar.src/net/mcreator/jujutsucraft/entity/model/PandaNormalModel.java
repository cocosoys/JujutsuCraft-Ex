/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.PandaNormalEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.constant.DataTickets;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
/*    */ import software.bernie.geckolib.core.animation.AnimationState;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ import software.bernie.geckolib.model.data.EntityModelData;
/*    */ 
/*    */ 
/*    */ public class PandaNormalModel
/*    */   extends GeoModel<PandaNormalEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(PandaNormalEntity entity) {
/* 17 */     if (((Integer)entity.m_20088_().m_135370_(PandaNormalEntity.DATA_form)).intValue() == 1) {
/* 18 */       return new ResourceLocation("jujutsucraft", "animations/panda_gorilla.animation.json");
/*    */     }
/* 20 */     return new ResourceLocation("jujutsucraft", "animations/panda_normal.animation.json");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(PandaNormalEntity entity) {
/* 26 */     if (((Integer)entity.m_20088_().m_135370_(PandaNormalEntity.DATA_form)).intValue() == 1) {
/* 27 */       return new ResourceLocation("jujutsucraft", "geo/panda_gorilla.geo.json");
/*    */     }
/* 29 */     return new ResourceLocation("jujutsucraft", "geo/panda_normal.geo.json");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(PandaNormalEntity entity) {
/* 35 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ 
/*    */   
/*    */   public void setCustomAnimations(PandaNormalEntity animatable, long instanceId, AnimationState animationState) {
/* 40 */     CoreGeoBone head = getAnimationProcessor().getBone("head");
/* 41 */     if (head != null) {
/* 42 */       EntityModelData entityData = (EntityModelData)animationState.getData(DataTickets.ENTITY_MODEL_DATA);
/* 43 */       head.setRotX(entityData.headPitch() * 0.017453292F);
/* 44 */       head.setRotY(entityData.netHeadYaw() * 0.017453292F);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\PandaNormalModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */