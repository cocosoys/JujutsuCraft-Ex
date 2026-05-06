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
/*    */ public class CursedTechniqueGetoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 1805.0D) {
/* 18 */       entity.getPersistentData().m_128347_("skill", 4110.0D);
/* 19 */     } else if (skill == 1810.0D) {
/* 20 */       GetoCancelTechniqueProcedure.execute(world, x, y, z, entity);
/* 21 */     } else if (skill >= 1811.0D && skill <= 1813.0D) {
/* 22 */       if (entity instanceof Player) {
/* 23 */         Test2Procedure.execute(world, x, y, z, entity);
/*    */       } else {
/* 25 */         GetoSpawnCurseRandomProcedure.execute(world, x, y, z, entity);
/*    */       } 
/* 27 */     } else if (skill == 1815.0D) {
/* 28 */       SkillUzumakiProcedure.execute(world, x, y, z, entity);
/* 29 */     } else if (skill == 1816.0D) {
/* 30 */       SkillUzumakiMiniProcedure.execute(world, x, y, z, entity);
/* 31 */     } else if (skill >= 1817.0D && skill <= 1819.0D) {
/* 32 */       GetoHappySetProcedure.execute(world, x, y, z, entity);
/* 33 */     } else if (skill == 1820.0D) {
/* 34 */       WombProfusionProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 36 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 37 */           _player.m_5661_((Component)Component.m_237113_("WIP Geto"), false);  }
/* 38 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 39 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueGetoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */