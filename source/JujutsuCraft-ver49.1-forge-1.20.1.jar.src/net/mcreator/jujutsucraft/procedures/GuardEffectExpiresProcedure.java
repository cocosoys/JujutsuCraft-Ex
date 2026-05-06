/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class GuardEffectExpiresProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/*  8 */     if (entity == null)
/*    */       return; 
/* 10 */     if (entity.getPersistentData().m_128459_("skill") == 0.0D) {
/* 11 */       entity.getPersistentData().m_128347_("Damage", 0.0D);
/*    */     }
/* 13 */     entity.getPersistentData().m_128379_("swing", false);
/* 14 */     entity.getPersistentData().m_128379_("guard", false);
/* 15 */     if (!(entity instanceof net.minecraft.world.entity.player.Player))
/* 16 */       entity.m_20260_(false); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GuardEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */