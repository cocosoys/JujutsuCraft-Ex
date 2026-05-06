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
/*    */ public class CursedTechniqueTodoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 2003.0D) {
/* 18 */       AttackOverheadProcedure.execute(world, x, y, z, entity);
/* 19 */     } else if (skill == 2004.0D) {
/* 20 */       AttackJumpProcedure.execute(world, x, y, z, entity);
/*    */     }
/* 22 */     else if (skill == 2005.0D) {
/* 23 */       SkillBoogieWoogieProcedure.execute(world, x, y, z, entity);
/* 24 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/* 25 */     } else if (skill == 2006.0D) {
/* 26 */       LariatProcedure.execute(world, x, y, z, entity);
/* 27 */     } else if (skill == 2007.0D) {
/* 28 */       Attack4ConsecutiveAttacksProcedure.execute(world, entity);
/* 29 */     } else if (skill == 2015.0D) {
/* 30 */       AttackTodoBlackFlashProcedure.execute(world, x, y, z, entity);
/* 31 */     } else if (skill == 2020.0D) {
/* 32 */       OtherDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 34 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 35 */           _player.m_5661_((Component)Component.m_237113_("WIP Todo"), false);  }
/* 36 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 37 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueTodoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */