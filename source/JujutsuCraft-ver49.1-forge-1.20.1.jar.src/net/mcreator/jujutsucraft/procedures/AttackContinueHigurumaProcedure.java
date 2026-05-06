/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class AttackContinueHigurumaProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     boolean sword = false;
/* 16 */     boolean attack = false;
/* 17 */     boolean keep = false;
/* 18 */     double old_cnt1 = 0.0D;
/* 19 */     double old_skill = 0.0D;
/* 20 */     double x_pos = 0.0D;
/* 21 */     double y_pos = 0.0D;
/* 22 */     double z_pos = 0.0D;
/* 23 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 24 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/* 25 */      entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 26 */     entity.getPersistentData().m_128347_("cnt5", entity.getPersistentData().m_128459_("cnt5") + 1.0D);
/* 27 */     sword = LogicSwordProcedure.execute(entity);
/* 28 */     if (entity.getPersistentData().m_128459_("cnt1") < 10.0D) {
/* 29 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 30 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 2, 3, false, false));  }
/* 31 */        entity.getPersistentData().m_128347_("Damage", 4.0D);
/* 32 */       DamageFixProcedure.execute(entity);
/*    */     } else {
/* 34 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 35 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 2, 2, false, false));  }
/* 36 */        entity.getPersistentData().m_128347_("cnt2", 0.0D);
/* 37 */       old_cnt1 = entity.getPersistentData().m_128459_("cnt1");
/* 38 */       old_skill = entity.getPersistentData().m_128459_("skill");
/* 39 */       x_pos = entity.m_20185_();
/* 40 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D;
/* 41 */       z_pos = entity.m_20189_();
/* 42 */       if (entity.getPersistentData().m_128459_("cnt5") <= 100.0D) {
/* 43 */         if (entity.getPersistentData().m_128459_("cnt1") > 20.0D) {
/* 44 */           if (entity.getPersistentData().m_128459_("cnt5") > 40.0D) {
/* 45 */             keep = false;
/*    */           } else {
/* 47 */             keep = true;
/*    */           } 
/* 49 */           if (!keep) {
/* 50 */             entity.getPersistentData().m_128347_("cnt5", Math.max(entity.getPersistentData().m_128459_("cnt5"), 100.0D));
/*    */           }
/*    */         } 
/* 53 */         attack = (entity.getPersistentData().m_128459_("cnt5") % 2.0D == 1.0D);
/* 54 */         if (attack || entity.getPersistentData().m_128459_("cnt5") >= 100.0D) {
/* 55 */           if (entity.getPersistentData().m_128459_("cnt5") >= 100.0D) {
/* 56 */             entity.getPersistentData().m_128347_("cnt6", Math.max(entity.getPersistentData().m_128459_("cnt6"), 2.5D));
/*    */           } else {
/* 58 */             entity.getPersistentData().m_128347_("cnt6", -0.1D + entity.getPersistentData().m_128459_("cnt5") * 0.01D);
/*    */           } 
/* 60 */           if (entity.getPersistentData().m_128459_("cnt5") >= 100.0D) {
/* 61 */             AttackStrongProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*    */           } else {
/* 63 */             AttackWeakProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*    */           } 
/*    */         } 
/* 66 */         entity.getPersistentData().m_128347_("cnt1", old_cnt1);
/* 67 */         entity.getPersistentData().m_128347_("skill", old_skill);
/*    */       }
/* 69 */       else if (entity.getPersistentData().m_128459_("cnt5") > 110.0D) {
/* 70 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackContinueHigurumaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */