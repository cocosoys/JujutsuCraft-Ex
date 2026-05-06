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
/*    */ public class CursedTechniqueKurourushiProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double level = 0.0D;
/* 16 */     double skill = 0.0D;
/* 17 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 2300.0D);
/* 18 */     if (skill == 4.0D) {
/* 19 */       AttackJumpProcedure.execute(world, x, y, z, entity);
/* 20 */     } else if (skill == 5.0D) {
/* 21 */       Cockroach1Procedure.execute(world, x, y, z, entity);
/* 22 */     } else if (skill == 6.0D) {
/* 23 */       Cockroach2Procedure.execute(world, entity);
/* 24 */     } else if (skill == 7.0D) {
/* 25 */       Cockroach3Procedure.execute(world, x, y, z, entity);
/* 26 */     } else if (skill == 8.0D) {
/* 27 */       TechniqueEarthenInsectTranceProcedure.execute(world, x, y, z, entity);
/* 28 */     } else if (skill == 20.0D) {
/* 29 */       KurourushiDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     }
/* 31 */     else if (skill == 30.0D) {
/* 32 */       SummonRatProcedure.execute(world, entity);
/* 33 */     } else if (skill == 31.0D) {
/* 34 */       RatExplodeProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 36 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 37 */           _player.m_5661_((Component)Component.m_237113_("WIP Kurourushi"), false);  }
/* 38 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 39 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueKurourushiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */