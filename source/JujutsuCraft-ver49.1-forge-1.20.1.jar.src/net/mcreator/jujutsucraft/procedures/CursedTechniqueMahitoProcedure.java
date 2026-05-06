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
/*    */ public class CursedTechniqueMahitoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = entity.getPersistentData().m_128459_("skill");
/* 17 */     if (skill == 1503.0D) {
/* 18 */       AttackSpeedProcedure.execute(world, x, y, z, entity);
/* 19 */     } else if (skill == 1504.0D) {
/* 20 */       AttackOverheadProcedure.execute(world, x, y, z, entity);
/*    */     }
/* 22 */     else if (skill == 1505.0D) {
/* 23 */       IdleTransfigurationProcedure.execute(world, entity);
/* 24 */     } else if (skill == 1506.0D) {
/* 25 */       TechniqueMahitoHand3Procedure.execute(world, entity);
/* 26 */     } else if (skill == 1507.0D) {
/* 27 */       MahitoGunProcedure.execute(world, x, y, z, entity);
/* 28 */     } else if (skill == 1508.0D) {
/* 29 */       TechniqueBodyRepelSingleProcedure.execute(world, x, y, z, entity);
/* 30 */     } else if (skill == 1509.0D) {
/* 31 */       TechniqueBodyRepelProcedure.execute(world, x, y, z, entity);
/*    */     }
/* 33 */     else if (skill == 1510.0D) {
/* 34 */       TechniquePolymorphicSoulIsomerProcedure.execute(world, entity);
/* 35 */     } else if (skill == 1515.0D) {
/* 36 */       InstantSpiritBodyofDistortedKillingProcedure.execute(world, x, y, z, entity);
/* 37 */     } else if (skill == 1516.0D) {
/* 38 */       AttackStrongMahitoProcedure.execute(world, x, y, z, entity);
/* 39 */     } else if (skill == 1520.0D) {
/* 40 */       SelfEmbodimentOfPerfectionProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 42 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 43 */           _player.m_5661_((Component)Component.m_237113_("WIP Mahito"), false);  }
/* 44 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 45 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueMahitoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */