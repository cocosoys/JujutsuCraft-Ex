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
/*    */ public class CursedTechniqueRantaZeninProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 4600.0D);
/* 17 */     if (skill == 10.0D) {
/* 18 */       SkillRantaEyeProcedure.execute(world, entity);
/* 19 */     } else if (skill == 20.0D) {
/* 20 */       OtherDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 22 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 23 */           _player.m_5661_((Component)Component.m_237113_("WIP Ranta Zenin"), false);  }
/* 24 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 25 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueRantaZeninProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */