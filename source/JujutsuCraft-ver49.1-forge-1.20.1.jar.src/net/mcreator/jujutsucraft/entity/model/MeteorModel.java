/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.MeteorEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.constant.DataTickets;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
/*    */ import software.bernie.geckolib.core.animation.AnimationState;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ import software.bernie.geckolib.model.data.EntityModelData;
/*    */ 
/*    */ 
/*    */ public class MeteorModel
/*    */   extends GeoModel<MeteorEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(MeteorEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "animations/ball_maximum.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(MeteorEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "geo/ball_maximum.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(MeteorEntity entity) {
/* 27 */     if (((Integer)entity.m_20088_().m_135370_(MeteorEntity.DATA_mode)).intValue() == 0) {
/* 28 */       return new ResourceLocation("jujutsucraft", "textures/entities/clear.png");
/*    */     }
/*    */     
/* 31 */     return new ResourceLocation("jujutsucraft", "textures/entities/ball_maximum.png");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setCustomAnimations(MeteorEntity animatable, long instanceId, AnimationState animationState) {
/* 37 */     CoreGeoBone head = getAnimationProcessor().getBone("BallMain");
/* 38 */     if (head != null) {
/* 39 */       EntityModelData entityData = (EntityModelData)animationState.getData(DataTickets.ENTITY_MODEL_DATA);
/* 40 */       head.setRotX(entityData.headPitch() * 0.017453292F);
/* 41 */       head.setRotY(entityData.netHeadYaw() * 0.017453292F);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\MeteorModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */