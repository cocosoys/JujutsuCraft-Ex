/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class EffectCursedSpeechDontMoveProcedure {
/*    */   public static void execute(Entity entity, Entity entityiterator) {
/* 13 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 15 */     EffectCursedSpeech1Procedure.execute(entity, entityiterator);
/* 16 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator;
/* 17 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.GUARD.get()); }
/* 18 */      if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator;
/* 19 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.SIMPLE_DOMAIN.get()); }
/* 20 */      if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 21 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 80, 9, false, false));  }
/* 22 */      if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 23 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19599_, 80, 9, false, false));  }
/* 24 */      entityiterator.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 25 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator;
/* 26 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/* 27 */      entityiterator.getPersistentData().m_128347_("skill", -1000.0D);
/* 28 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 29 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get(), 80, 0, false, false));  }
/* 30 */      entityiterator.getPersistentData().m_128347_("skill", -1000.0D);
/* 31 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 32 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), 80, 0, false, false));  }
/* 33 */      if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 34 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT.get(), 80, 1, false, false));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectCursedSpeechDontMoveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */