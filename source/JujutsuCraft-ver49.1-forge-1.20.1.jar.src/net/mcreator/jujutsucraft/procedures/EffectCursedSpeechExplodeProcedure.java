/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class EffectCursedSpeechExplodeProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/* 16 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 18 */     double x_pos = 0.0D;
/* 19 */     double y_pos = 0.0D;
/* 20 */     double z_pos = 0.0D;
/* 21 */     double range = 0.0D;
/* 22 */     EffectCursedSpeech1Procedure.execute(entity, entityiterator);
/* 23 */     x_pos = entityiterator.m_20185_();
/* 24 */     y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 25 */     z_pos = entityiterator.m_20189_();
/* 26 */     range = ReturnEntitySizeProcedure.execute(entityiterator);
/* 27 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 28 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, (int)(20.0D * range), 1.0D * range, 1.0D * range, 1.0D * range, 0.25D); }
/* 29 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 30 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, (int)(20.0D * range), 0.25D * range, 0.25D * range, 0.25D * range, 0.5D); }
/* 31 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 32 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123755_, x_pos, y_pos, z_pos, (int)(20.0D * range), 0.25D * range, 0.25D * range, 0.25D * range, 0.5D); }
/* 33 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 34 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123747_, x_pos, y_pos, z_pos, (int)(4.0D * range), 0.25D * range, 0.25D * range, 0.25D * range, 0.5D); }
/* 35 */      if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 36 */         _level.m_254849_(null, x_pos, y_pos, z_pos, 2.0F, Level.ExplosionInteraction.NONE);  }
/* 37 */      if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 38 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 5, false, false));  }
/* 39 */      entityiterator.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 40 */     if (!(entityiterator instanceof net.minecraft.world.entity.player.Player) && 
/* 41 */       !entityiterator.m_6084_() && 
/* 42 */       !entityiterator.m_9236_().m_5776_())
/* 43 */       entityiterator.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectCursedSpeechExplodeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */