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
/*    */ public class CursedTechniqueCrystalProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 4700.0D);
/* 17 */     if (skill == 4.0D) {
/* 18 */       AttackOverheadProcedure.execute(world, x, y, z, entity);
/* 19 */     } else if (skill == 5.0D) {
/* 20 */       CrystalRollProcedure.execute(world, x, y, z, entity);
/* 21 */     } else if (skill == 6.0D) {
/* 22 */       Crystal1Procedure.execute(world, x, y, z, entity);
/* 23 */     } else if (skill == 7.0D) {
/* 24 */       Crystal2Procedure.execute(world, x, y, z, entity);
/* 25 */     } else if (skill == 8.0D) {
/* 26 */       if (entity.getPersistentData().m_128459_("cnt10") == 0.0D) {
/* 27 */         AttackOverheadProcedure.execute(world, x, y, z, entity);
/* 28 */         if (entity.getPersistentData().m_128459_("skill") == 0.0D) {
/* 29 */           entity.getPersistentData().m_128347_("cnt1", 1.0D);
/* 30 */           entity.getPersistentData().m_128347_("cnt2", 0.0D);
/* 31 */           entity.getPersistentData().m_128347_("cnt10", 1.0D);
/* 32 */           entity.getPersistentData().m_128347_("x_pos", entity.m_20185_());
/* 33 */           entity.getPersistentData().m_128347_("y_pos", entity.m_20186_());
/* 34 */           entity.getPersistentData().m_128347_("z_pos", entity.m_20189_());
/* 35 */           entity.getPersistentData().m_128347_("skill", 4708.0D);
/*    */         } 
/*    */       } 
/* 38 */       if (entity.getPersistentData().m_128459_("cnt10") != 0.0D) {
/* 39 */         Crystal3Procedure.execute(world, entity);
/*    */       }
/* 41 */     } else if (skill == 9.0D) {
/* 42 */       if (entity.getPersistentData().m_128459_("cnt10") == 0.0D) {
/* 43 */         AttackOverheadProcedure.execute(world, x, y, z, entity);
/* 44 */         if (entity.getPersistentData().m_128459_("skill") == 0.0D) {
/* 45 */           entity.getPersistentData().m_128347_("cnt1", 1.0D);
/* 46 */           entity.getPersistentData().m_128347_("cnt2", 0.0D);
/* 47 */           entity.getPersistentData().m_128347_("cnt10", 1.0D);
/* 48 */           entity.getPersistentData().m_128347_("skill", 4709.0D);
/*    */         } 
/*    */       } 
/* 51 */       if (entity.getPersistentData().m_128459_("cnt10") != 0.0D) {
/* 52 */         CrystalExplosionProcedure.execute(world, entity);
/*    */       }
/* 54 */     } else if (skill == 10.0D) {
/* 55 */       CrystalBreathProcedure.execute(world, x, y, z, entity);
/* 56 */     } else if (skill == 15.0D) {
/* 57 */       CrystalSelfExplosionProcedure.execute(world, entity);
/* 58 */     } else if (skill == 20.0D) {
/* 59 */       OtherDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 61 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 62 */           _player.m_5661_((Component)Component.m_237113_("WIP Ranta Crystal"), false);  }
/* 63 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 64 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueCrystalProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */