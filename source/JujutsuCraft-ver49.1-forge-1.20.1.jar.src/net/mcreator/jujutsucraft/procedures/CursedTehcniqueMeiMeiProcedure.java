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
/*    */ public class CursedTehcniqueMeiMeiProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 1105.0D) {
/* 18 */       AttackJumpProcedure.execute(world, x, y, z, entity);
/* 19 */     } else if (skill == 1106.0D) {
/* 20 */       Attack4ConsecutiveAttacksProcedure.execute(world, entity);
/* 21 */     } else if (skill == 1107.0D) {
/* 22 */       AttackStrongMahitoProcedure.execute(world, x, y, z, entity);
/* 23 */     } else if (skill == 1115.0D) {
/* 24 */       TechniqueBlackBirdProcedure.execute(world, x, y, z, entity);
/* 25 */     } else if (skill == 1120.0D) {
/* 26 */       MeimeiDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 28 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 29 */           _player.m_5661_((Component)Component.m_237113_("WIP Meimei"), false);  }
/* 30 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 31 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTehcniqueMeiMeiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */