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
/*    */ public class CursedTechniqueMahoragaProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 1604.0D) {
/* 18 */       AttackJumpProcedure.execute(world, x, y, z, entity);
/* 19 */     } else if (skill == 1605.0D) {
/* 20 */       AttackSpeedProcedure.execute(world, x, y, z, entity);
/* 21 */     } else if (skill == 1606.0D) {
/* 22 */       AttackOverheadProcedure.execute(world, x, y, z, entity);
/* 23 */     } else if (skill == 1607.0D) {
/* 24 */       TechniqueExplodeProcedure.execute(world, x, y, z, entity);
/* 25 */     } else if (skill == 1608.0D) {
/* 26 */       StoneThrowingProcedure.execute(world, x, y, z, entity);
/* 27 */     } else if (skill == 1609.0D) {
/* 28 */       MahoragaSwimmingProcedure.execute(world, x, y, z, entity);
/* 29 */     } else if (skill == 1615.0D) {
/* 30 */       AttackOverheadSuperProcedure.execute(world, entity);
/* 31 */     } else if (skill == 1619.0D) {
/* 32 */       MahoragaCutTheWorldProcedure.execute(world, x, y, z, entity);
/* 33 */     } else if (skill == 1620.0D) {
/* 34 */       OtherDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 36 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 37 */           _player.m_5661_((Component)Component.m_237113_("WIP Mahoraga"), false);  }
/* 38 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 39 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueMahoragaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */