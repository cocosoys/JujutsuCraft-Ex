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
/*    */ public class CursedTechniqueKaoriProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 4100.0D);
/* 17 */     if (skill == 5.0D) {
/* 18 */       SkillAntiGravityProcedure.execute(world, entity);
/* 19 */     } else if (skill == 10.0D) {
/* 20 */       SkillAntiGravityReversedProcedure.execute(world, entity);
/* 21 */     } else if (skill == 20.0D) {
/* 22 */       entity.getPersistentData().m_128347_("skill", 1820.0D);
/*    */     } else {
/* 24 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 25 */           _player.m_5661_((Component)Component.m_237113_("WIP Kaori Itadori"), false);  }
/* 26 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 27 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueKaoriProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */