/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class Effect15Procedure {
/*    */   public static void execute(Entity entityiterator) {
/* 10 */     if (entityiterator == null)
/*    */       return; 
/* 12 */     Entity entity_a = null;
/* 13 */     boolean logic_a = false;
/* 14 */     double x_pos = 0.0D;
/* 15 */     double y_pos = 0.0D;
/* 16 */     double z_pos = 0.0D;
/* 17 */     double speed = 0.0D;
/* 18 */     double CNT6 = 0.0D;
/* 19 */     double picth = 0.0D;
/* 20 */     double num1 = 0.0D;
/* 21 */     double range = 0.0D;
/* 22 */     double yaw = 0.0D;
/* 23 */     entity_a = entityiterator;
/* 24 */     x_pos = entity_a.m_20185_();
/* 25 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 26 */     z_pos = entity_a.m_20189_();
/* 27 */     if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a; if (!_entity.m_9236_().m_5776_())
/* 28 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 40, 4, false, false));  }
/* 29 */      if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a; if (!_entity.m_9236_().m_5776_())
/* 30 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19610_, 40, 4, false, false));  }
/* 31 */      if (entity_a.getPersistentData().m_128459_("skill") != 0.0D && 
/* 32 */       entity_a.getPersistentData().m_128471_("attack"))
/* 33 */       entity_a.getPersistentData().m_128347_("skill", 0.0D); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect15Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */