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
/*    */ public class CursedTechniqueChosoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 1005.0D) {
/* 18 */       TechniqueSlicingExorcismProcedure.execute(world, entity);
/* 19 */     } else if (skill == 1006.0D) {
/* 20 */       TechniqueConvergenceProcedure.execute(world, x, y, z, entity);
/* 21 */     } else if (skill == 1007.0D) {
/* 22 */       PiercingBloodProcedure.execute(world, x, y, z, entity);
/* 23 */     } else if (skill == 1008.0D) {
/* 24 */       SupernovaProcedure.execute(world, x, y, z, entity);
/* 25 */     } else if (skill == 1009.0D) {
/* 26 */       TechniqueFlowingRedScaleProcedure.execute(world, x, y, z, entity);
/*    */     }
/* 28 */     else if (skill == 1016.0D) {
/* 29 */       DagonWaterSkillProcedure.execute(world, entity);
/* 30 */     } else if (skill == 1018.0D) {
/* 31 */       TechniqueWingKingProcedure.execute(world, x, y, z, entity);
/* 32 */     } else if (skill == 1019.0D) {
/* 33 */       KechizuPoizonProcedure.execute(world, x, y, z, entity);
/* 34 */     } else if (skill == 1020.0D) {
/* 35 */       ChosoDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 37 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 38 */           _player.m_5661_((Component)Component.m_237113_("WIP Choso"), false);  }
/* 39 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 40 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueChosoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */