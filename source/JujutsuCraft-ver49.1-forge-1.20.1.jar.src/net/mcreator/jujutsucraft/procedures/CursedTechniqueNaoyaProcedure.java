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
/*    */ public class CursedTechniqueNaoyaProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 1905.0D) {
/* 18 */       SkillProjectionSorceryProcedure.execute(world, entity);
/* 19 */     } else if (skill == 1907.0D) {
/* 20 */       SpeedIsPowerProcedure.execute(world, entity);
/* 21 */     } else if (skill == 1910.0D) {
/* 22 */       SkillExplodeAirProcedure.execute(world, entity);
/* 23 */     } else if (skill == 1915.0D) {
/* 24 */       AttackProjectionSorceryProcedure.execute(world, x, y, z, entity);
/* 25 */     } else if (skill == 1916.0D) {
/* 26 */       AttackTackleFlyingProcedure.execute(world, x, y, z, entity);
/* 27 */     } else if (skill == 1920.0D) {
/* 28 */       TimeCellMoonPalaceProcedure.execute(world, x, y, z, entity);
/*    */     }
/* 30 */     else if (skill == 1930.0D) {
/* 31 */       HighSpeedMoveProcedure.execute(world, entity);
/*    */     } else {
/* 33 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 34 */           _player.m_5661_((Component)Component.m_237113_("WIP Naoya"), false);  }
/* 35 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 36 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueNaoyaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */