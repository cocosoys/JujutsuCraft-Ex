/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class AIJogoAshProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 16 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123783_, x, y + 1.0D, z, 4, 0.25D, 0.5D, 0.25D, 0.0D); }
/* 17 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 18 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123755_, x, y + 1.0D, z, 1, 0.25D, 0.5D, 0.25D, 0.0D); }
/* 19 */      entity.m_20254_(15);
/* 20 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 21 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19607_, 60, 1, false, false));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIJogoAshProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */