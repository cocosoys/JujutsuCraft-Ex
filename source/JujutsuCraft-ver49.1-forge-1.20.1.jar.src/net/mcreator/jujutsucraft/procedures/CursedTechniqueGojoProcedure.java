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
/*    */ public class CursedTechniqueGojoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 205.0D) {
/* 18 */       InfinityProcedure.execute(world, x, y, z, entity);
/* 19 */     } else if (skill == 206.0D) {
/* 20 */       TechniqueBlueProcedure.execute(world, x, y, z, entity);
/* 21 */     } else if (skill == 207.0D) {
/* 22 */       TechniqueRedProcedure.execute(world, x, y, z, entity);
/* 23 */     } else if (skill == 208.0D) {
/* 24 */       TechniqueBluePunchProcedure.execute(world, entity);
/* 25 */     } else if (skill == 215.0D) {
/* 26 */       HollowPurpleProcedure.execute(world, x, y, z, entity);
/* 27 */     } else if (skill == 220.0D) {
/* 28 */       UnlimitedVoidProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 30 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 31 */           _player.m_5661_((Component)Component.m_237113_("WIP Limitless"), false);  }
/* 32 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 33 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueGojoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */