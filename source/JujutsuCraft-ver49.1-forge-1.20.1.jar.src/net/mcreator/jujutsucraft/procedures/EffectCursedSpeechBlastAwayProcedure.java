/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class EffectCursedSpeechBlastAwayProcedure {
/*    */   public static void execute(Entity entity, Entity entityiterator) {
/* 10 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 12 */     double x_pos = 0.0D;
/* 13 */     double y_pos = 0.0D;
/* 14 */     double z_pos = 0.0D;
/* 15 */     double theta = 0.0D;
/* 16 */     double distance = 0.0D;
/* 17 */     EffectCursedSpeech1Procedure.execute(entity, entityiterator);
/* 18 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 19 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 10, false, false));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectCursedSpeechBlastAwayProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */