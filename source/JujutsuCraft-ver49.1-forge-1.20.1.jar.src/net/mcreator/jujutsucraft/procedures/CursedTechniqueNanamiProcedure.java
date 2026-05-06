/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueNanamiProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 1305.0D) {
/* 18 */       WeaponNanamiRightClickedInAirProcedure.execute(world, entity);
/* 19 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/* 20 */     } else if (skill == 1306.0D) {
/* 21 */       AttackJumpProcedure.execute(world, x, y, z, entity);
/* 22 */     } else if (skill == 1307.0D) {
/* 23 */       Attack4ConsecutiveAttacksProcedure.execute(world, entity);
/* 24 */     } else if (skill == 1310.0D) {
/* 25 */       GaragaraProcedure.execute(world, entity);
/* 26 */     } else if (skill == 1320.0D) {
/* 27 */       NanamiDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 29 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 30 */           _player.m_5661_((Component)Component.m_237113_("WIP Nanami"), false);  }
/* 31 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 32 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueNanamiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */