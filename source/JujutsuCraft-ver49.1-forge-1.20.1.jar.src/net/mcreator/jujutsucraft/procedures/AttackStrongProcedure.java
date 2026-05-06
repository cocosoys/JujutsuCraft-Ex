/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ public class AttackStrongProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     Entity target = null;
/* 20 */     double CT2 = 0.0D;
/* 21 */     double CT1 = 0.0D;
/* 22 */     double dis = 0.0D;
/* 23 */     if (entity.getPersistentData().m_128459_("cnt1") <= 7.0D) {
/* 24 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 25 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 1, false, false));  }
/* 26 */        if (entity instanceof net.minecraft.world.entity.player.Player) {
/* 27 */         JujutsucraftModVariables.PlayerVariables playerVars = (JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/* 28 */         CT1 = playerVars.PlayerCurseTechnique;
/* 29 */         CT2 = playerVars.PlayerCurseTechnique2;
/*    */       } 
/* 31 */       if ((CT1 == 19.0D || CT2 == 19.0D) && 
/* 32 */         LogicStartPassiveProcedure.execute(entity)) {
/* 33 */         entity.getPersistentData().m_128347_("cnt1", Math.max(entity.getPersistentData().m_128459_("cnt1"), 7.0D));
/*    */       }
/*    */       
/* 36 */       if (entity.getPersistentData().m_128459_("cnt1") >= 6.0D) {
/* 37 */         Mob _mobEnt = (Mob)entity; LivingEntity livingEntity = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/* 38 */         if (livingEntity instanceof LivingEntity) {
/* 39 */           entity.getPersistentData().m_128379_("PRESS_Z", false);
/* 40 */           dis = GetDistanceNearestEnemyProcedure.execute(world, entity);
/* 41 */           if (dis < 4.0D && 
/* 42 */             livingEntity.getPersistentData().m_128459_("skill") == 0.0D) {
/* 43 */             entity.getPersistentData().m_128379_("PRESS_Z", true);
/*    */           }
/*    */           
/* 46 */           if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D) {
/* 47 */             entity.getPersistentData().m_128379_("PRESS_Z", false);
/*    */           }
/*    */         } 
/* 50 */         if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/* 51 */           entity.getPersistentData().m_128347_("cnt1", Math.min(entity.getPersistentData().m_128459_("cnt1"), 6.0D));
/*    */         }
/* 53 */         if (entity.getPersistentData().m_128459_("cnt6") < 5.0D) {
/* 54 */           if ((entity instanceof net.minecraft.world.entity.player.Player) ? (CT1 == 12.0D || CT2 == 12.0D || CT1 == 21.0D || CT2 == 21.0D) : (entity instanceof net.mcreator.jujutsucraft.entity.IshigoriRyuEntity)) {
/* 55 */             entity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6") + 0.25D);
/*    */           } else {
/* 57 */             entity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6") + 0.125D);
/*    */           } 
/* 59 */           if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D) {
/* 60 */             entity.getPersistentData().m_128347_("cnt6", 5.0D);
/* 61 */             if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 62 */                 _level.m_254849_(null, x, y + entity.m_20206_() * 0.5D, z, 0.0F, Level.ExplosionInteraction.NONE);  }
/*    */           
/*    */           } 
/* 65 */         }  if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/* 66 */           if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D) {
/* 67 */             ChargeParticleProcedure.execute(world, entity, 10.0D);
/*    */           } else {
/* 69 */             ChargeParticleProcedure.execute(world, entity, 0.0D);
/*    */           } 
/*    */         }
/*    */       } 
/*    */     } 
/* 74 */     if (LogicRifleProcedure.execute(world, entity)) {
/* 75 */       AttackRifleProcedure.execute(world, entity);
/* 76 */     } else if (LogicSwordProcedure.execute(entity)) {
/* 77 */       AttackStrongSwordProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 79 */       AttackStrongPunchProcedure.execute(world, x, y, z, entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackStrongProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */