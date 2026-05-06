/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.api.IAnimatableEntity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraftforge.event.entity.living.LivingEvent;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class EntityAnimationFactory {
/*    */   @SubscribeEvent
/*    */   public static void onEntityTick(LivingEvent.LivingTickEvent event) {
/* 13 */     if (event != null && event.getEntity() != null) {
/* 14 */       LivingEntity livingEntity = event.getEntity(); if (livingEntity instanceof IAnimatableEntity) { IAnimatableEntity animatableEntity = (IAnimatableEntity)livingEntity;
/* 15 */         String animation = animatableEntity.getSyncedAnimation();
/* 16 */         if (!animation.equals("undefined")) {
/* 17 */           animatableEntity.setAnimation("undefined");
/* 18 */           animatableEntity.setAnimationProcedure(animation);
/*    */         }  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\EntityAnimationFactory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */