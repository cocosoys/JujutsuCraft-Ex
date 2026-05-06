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
/*    */ public class CursedTechniqueRozetsuProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 4300.0D);
/* 17 */     if (skill == 3.0D) {
/* 18 */       AttackJumpProcedure.execute(world, x, y, z, entity);
/* 19 */     } else if (skill == 4.0D) {
/* 20 */       AttackOverheadProcedure.execute(world, x, y, z, entity);
/* 21 */     } else if (skill == 5.0D) {
/* 22 */       SkillRozetsuShikigami1Procedure.execute(world, x, y, z, entity);
/* 23 */     } else if (skill == 6.0D) {
/* 24 */       SkillRozetsuShikigami2Procedure.execute(world, x, y, z, entity);
/* 25 */     } else if (skill == 7.0D) {
/* 26 */       SkillRozetsuShikigami3Procedure.execute(world, x, y, z, entity);
/* 27 */     } else if (skill == 20.0D) {
/* 28 */       RozetsuDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     }
/* 30 */     else if (skill == 30.0D) {
/* 31 */       TechniqueHanakoHandProcedure.execute(world, entity);
/* 32 */     } else if (skill == 31.0D) {
/* 33 */       TechniqueHanakoHand2Procedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 35 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 36 */           _player.m_5661_((Component)Component.m_237113_("WIP Rozetsu"), false);  }
/* 37 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 38 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueRozetsuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */