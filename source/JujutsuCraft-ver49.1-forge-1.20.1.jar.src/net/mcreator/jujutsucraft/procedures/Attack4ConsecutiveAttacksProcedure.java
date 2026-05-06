/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ public class Attack4ConsecutiveAttacksProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 18 */     if (entity == null)
/*    */       return; 
/* 20 */     ItemStack item_a = ItemStack.f_41583_;
/* 21 */     double strength = 0.0D;
/* 22 */     double d = 0.0D;
/* 23 */     double range = 0.0D;
/* 24 */     double x_pos = 0.0D;
/* 25 */     double z_pos = 0.0D;
/* 26 */     double yaw = 0.0D;
/* 27 */     double dis = 0.0D;
/* 28 */     double CNT6 = 0.0D;
/* 29 */     double weapon_size = 0.0D;
/* 30 */     double attack_reach = 0.0D;
/* 31 */     double pitch = 0.0D;
/* 32 */     double y_pos = 0.0D;
/* 33 */     double old_skill = 0.0D;
/* 34 */     double distance = 0.0D;
/* 35 */     double old_cnt1 = 0.0D;
/* 36 */     double num1 = 0.0D;
/* 37 */     double num2 = 0.0D;
/* 38 */     boolean sword = false;
/* 39 */     boolean attack = false;
/* 40 */     boolean keep = false;
/* 41 */     boolean attack_last = false;
/* 42 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 43 */     range = ReturnEntitySizeProcedure.execute(entity);
/* 44 */     sword = LogicSwordProcedure.execute(entity);
/* 45 */     entity.getPersistentData().m_128347_("cnt5", entity.getPersistentData().m_128459_("cnt5") + 1.0D);
/* 46 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 47 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 2, 2, false, false));  }
/* 48 */      if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 49 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/* 50 */      entity.m_20256_(new Vec3(entity.m_20184_().m_7096_() * 0.5D, Math.min(entity.m_20184_().m_7098_() * 0.5D, Math.min(entity.m_20184_().m_7098_(), 0.1D)), entity.m_20184_().m_7094_() * 0.5D));
/* 51 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 52 */     entity.getPersistentData().m_128347_("cnt2", 0.0D);
/* 53 */     old_cnt1 = entity.getPersistentData().m_128459_("cnt1");
/* 54 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 55 */     yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 56 */     pitch = Math.toRadians(entity.m_146909_());
/* 57 */     distance = (0.0F + entity.m_20205_());
/* 58 */     x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/* 59 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * distance;
/* 60 */     z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/* 61 */     if (entity.getPersistentData().m_128459_("cnt5") <= 100.0D) {
/* 62 */       attack_last = (entity.getPersistentData().m_128459_("cnt5") == 20.0D);
/* 63 */       attack = (entity.getPersistentData().m_128459_("cnt5") == 1.0D || entity.getPersistentData().m_128459_("cnt5") == 5.0D || entity.getPersistentData().m_128459_("cnt5") == 9.0D || attack_last);
/* 64 */       if (attack || attack_last) {
/* 65 */         if (attack_last) {
/* 66 */           entity.getPersistentData().m_128347_("cnt5", Math.max(entity.getPersistentData().m_128459_("cnt5"), 100.0D));
/* 67 */           entity.getPersistentData().m_128347_("cnt6", Math.max(entity.getPersistentData().m_128459_("cnt6"), 3.5D));
/*    */         } else {
/* 69 */           entity.getPersistentData().m_128347_("cnt6", 1.5D + entity.getPersistentData().m_128459_("cnt5") * 0.05D);
/*    */         } 
/* 71 */         if (attack_last) {
/* 72 */           if (LogicStartPassiveProcedure.execute(entity) && (
/* 73 */             (entity instanceof net.minecraft.world.entity.player.Player) ? (((JujutsucraftModVariables.PlayerVariables)entity
/* 74 */             .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 13.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 75 */             .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 13.0D) : (entity instanceof net.mcreator.jujutsucraft.entity.NanamiKentoEntity)))
/*    */           {
/* 77 */             WeaponNanamiRightClickedInAirProcedure.execute(world, entity);
/*    */           }
/*    */           
/* 80 */           AttackStrongProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*    */         } else {
/* 82 */           AttackWeakProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*    */         } 
/*    */       } 
/* 85 */       entity.getPersistentData().m_128347_("cnt1", old_cnt1);
/* 86 */       entity.getPersistentData().m_128347_("skill", old_skill);
/*    */     }
/* 88 */     else if (entity.getPersistentData().m_128459_("cnt5") > 110.0D) {
/* 89 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Attack4ConsecutiveAttacksProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */