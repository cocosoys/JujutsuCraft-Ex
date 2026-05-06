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
/*    */ public class CursedTechniqueKashimoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 703.0D) {
/* 18 */       KashimoRotateKickProcedure.execute(world, x, y, z, entity);
/* 19 */     } else if (skill == 704.0D) {
/* 20 */       AttackJumpProcedure.execute(world, x, y, z, entity);
/* 21 */     } else if (skill == 705.0D) {
/* 22 */       LightningStrikeProcedure.execute(world, x, y, z, entity);
/* 23 */     } else if (skill == 706.0D) {
/* 24 */       KashimoRotateKickProcedure.execute(world, x, y, z, entity);
/* 25 */     } else if (skill == 707.0D) {
/* 26 */       AttackJumpProcedure.execute(world, x, y, z, entity);
/* 27 */     } else if (skill == 710.0D) {
/* 28 */       TurnUpTheVolumeProcedure.execute(world, x, y, z, entity);
/* 29 */     } else if (skill == 715.0D) {
/* 30 */       TechniqueMythicalBeastAmberProcedure.execute(world, x, y, z, entity);
/* 31 */     } else if (skill == 716.0D) {
/* 32 */       TechniqueAhProcedure.execute(world, x, y, z, entity);
/* 33 */     } else if (skill == 717.0D) {
/* 34 */       TechniqueEnergyWave1Procedure.execute(world, x, y, z, entity);
/* 35 */     } else if (skill == 719.0D) {
/* 36 */       SkillKashimoKickProcedure.execute(world, x, y, z, entity);
/* 37 */     } else if (skill == 720.0D) {
/* 38 */       KashimoDomainProcedure.execute(world, x, y, z, entity);
/*    */     }
/* 40 */     else if (skill == 730.0D) {
/* 41 */       OtakeThunderProcedure.execute(world, entity);
/* 42 */     } else if (skill == 731.0D) {
/* 43 */       OtakeFlameProcedure.execute(world, entity);
/*    */     } else {
/* 45 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 46 */           _player.m_5661_((Component)Component.m_237113_("WIP Kashimo"), false);  }
/* 47 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 48 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueKashimoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */