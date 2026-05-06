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
/*    */ public class CursedTechniqueJjnichiProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double level = 0.0D;
/* 16 */     double skill = 0.0D;
/* 17 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 2200.0D);
/* 18 */     if (skill == 4.0D) {
/* 19 */       AttackOverheadProcedure.execute(world, x, y, z, entity);
/* 20 */     } else if (skill == 5.0D) {
/* 21 */       TechniqueFistSingleProcedure.execute(world, entity);
/* 22 */     } else if (skill == 6.0D) {
/* 23 */       FistGunProcedure.execute(world, entity);
/* 24 */     } else if (skill == 7.0D) {
/* 25 */       TechniqueFistProcedure.execute(world, entity);
/* 26 */     } else if (skill == 8.0D) {
/* 27 */       TechniqueFootProcedure.execute(world, entity);
/* 28 */     } else if (skill == 10.0D) {
/* 29 */       TechniqueFistMeteorProcedure.execute(world, entity);
/* 30 */     } else if (skill == 20.0D) {
/* 31 */       JinichiDomainProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 33 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 34 */           _player.m_5661_((Component)Component.m_237113_("WIP Jinichi"), false);  }
/* 35 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 36 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueJjnichiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */