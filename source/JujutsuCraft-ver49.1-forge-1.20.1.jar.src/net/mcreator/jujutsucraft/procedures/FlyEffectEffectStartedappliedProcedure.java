/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ 
/*    */ public class FlyEffectEffectStartedappliedProcedure {
/*    */   public static void execute(Entity entity) {
/*  8 */     if (entity == null)
/*    */       return; 
/* 10 */     if (entity instanceof Player) {
/* 11 */       if (entity instanceof Player) { Player _plr = (Player)entity; if ((_plr.m_150110_()).f_35937_) return;  }  if (entity.getPersistentData().m_128459_("skill") > -900.0D && 
/* 12 */         entity instanceof Player) { Player _player = (Player)entity;
/* 13 */         (_player.m_150110_()).f_35936_ = true;
/* 14 */         _player.m_6885_(); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\FlyEffectEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */