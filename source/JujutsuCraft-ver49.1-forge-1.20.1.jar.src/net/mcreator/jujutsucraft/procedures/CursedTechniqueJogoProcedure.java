/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueJogoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 15 */     if (entity == null)
/*    */       return; 
/* 17 */     double skill = 0.0D;
/* 18 */     skill = entity.getPersistentData().m_128459_("skill");
/* 19 */     if (skill == 405.0D) {
/* 20 */       JogoFlame1Procedure.execute(world, x, y, z, entity);
/* 21 */     } else if (skill == 406.0D) {
/* 22 */       JogoFlame2Procedure.execute(world, entity);
/* 23 */     } else if (skill == 407.0D) {
/* 24 */       TechniqueEmberInsectsProcedure.execute(world, x, y, z, entity);
/* 25 */     } else if (skill == 408.0D) {
/* 26 */       JogoFlame3Procedure.execute(world, entity);
/* 27 */     } else if (skill == 409.0D) {
/* 28 */       JogoFlame4Procedure.execute(world, entity);
/* 29 */     } else if (skill == 410.0D) {
/* 30 */       ChojuroStoneHandProcedure.execute(world, entity);
/* 31 */     } else if (skill == 415.0D) {
/* 32 */       MaximumMeteorProcedure.execute(world, entity);
/* 33 */     } else if (skill == 420.0D) {
/* 34 */       CoffinOfTheIronMountainProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 36 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 37 */           _player.m_5661_((Component)Component.m_237113_("WIP Jogo"), false);  }
/* 38 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 39 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/* 41 */     }  if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 42 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19607_, 60, 1));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueJogoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */