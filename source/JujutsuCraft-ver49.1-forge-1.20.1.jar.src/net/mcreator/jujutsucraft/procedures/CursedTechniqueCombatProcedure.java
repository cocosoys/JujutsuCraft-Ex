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
/*    */ public class CursedTechniqueCombatProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 4200.0D);
/* 17 */     if (skill == 3.0D) {
/* 18 */       AttackJumpProcedure.execute(world, x, y, z, entity);
/* 19 */     } else if (skill == 4.0D) {
/* 20 */       AttackTackleProcedure.execute(world, x, y, z, entity);
/* 21 */     } else if (skill == 5.0D) {
/* 22 */       AttackOverheadProcedure.execute(world, x, y, z, entity);
/* 23 */     } else if (skill == 6.0D) {
/* 24 */       AttackSpeedProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 26 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 27 */           _player.m_5661_((Component)Component.m_237113_("WIP Combat"), false);  }
/* 28 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 29 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueCombatProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */