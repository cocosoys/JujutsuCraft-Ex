/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class TransformToSukunaProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     String STR1 = "";
/* 20 */     double level = 0.0D;
/* 21 */     double x_pos = 0.0D;
/* 22 */     double power = 0.0D;
/* 23 */     double y_pos = 0.0D;
/* 24 */     double z_pos = 0.0D;
/* 25 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 26 */     Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/* 27 */       Mob mob = (Mob)entity; if (((entity instanceof Mob) ? mob.m_5448_() : null).m_6084_()) {
/* 28 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 29 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 5, 20, false, false));  }
/* 30 */          entity.getPersistentData().m_128379_("PRESS_Z", true);
/*    */       } 
/*    */     } 
/* 33 */     if (entity.getPersistentData().m_128471_("PRESS_Z"))
/* 34 */     { power = Math.round((20.0D - entity.getPersistentData().m_128459_("cnt1")) * 0.25D);
/* 35 */       STR1 = Component.m_237115_("jujutsu.message.long_press").getString();
/* 36 */       for (int index0 = 0; index0 < (int)power; index0++) {
/* 37 */         STR1 = "■" + STR1 + "■";
/*    */       }
/* 39 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 40 */           _player.m_5661_((Component)Component.m_237113_(STR1), true);  }
/* 41 */        if (entity.getPersistentData().m_128459_("cnt1") >= 20.0D) {
/* 42 */         if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 43 */             _player.m_5661_((Component)Component.m_237113_(""), true);  }
/* 44 */          level = GetSukunaLevelProcedure.execute(entity);
/* 45 */         if (level > 0.0D) {
/* 46 */           level = Math.min(Math.max(level, 1.0D), 20.0D) - 1.0D;
/* 47 */           if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 48 */               _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.SUKUNA_EFFECT.get(), 6000, (int)Math.round(level), false, false));  }
/*    */         
/* 50 */         }  KeyResetTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*    */         
/* 52 */         boolean _setval = true;
/* 53 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */               capability.noChangeTechnique = _setval;
/*    */               
/*    */               capability.syncPlayerVariables(entity);
/*    */             });
/* 58 */         KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/* 59 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/* 60 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 61 */           _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.DEEP_CONCENTRATION.get()); }
/*    */       
/*    */       }  }
/* 64 */     else { if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 65 */           _player.m_5661_((Component)Component.m_237113_(""), true);  }
/* 66 */        entity.getPersistentData().m_128347_("skill", 0.0D); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TransformToSukunaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */