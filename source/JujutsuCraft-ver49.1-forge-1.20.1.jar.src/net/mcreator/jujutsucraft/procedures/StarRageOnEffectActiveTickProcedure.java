/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class StarRageOnEffectActiveTickProcedure {
/*    */   public static void execute(Entity entity) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     if (entity instanceof LivingEntity) { LivingEntity _livEnt0 = (LivingEntity)entity; if (_livEnt0.m_21023_((MobEffect)JujutsucraftModMobEffects.UNSTABLE.get()) && 
/* 13 */         entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 14 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.STAR_RAGE.get()); }
/*    */        }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\StarRageOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */