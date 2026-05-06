/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class ResetCounterProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/*  8 */     if (entity == null)
/*    */       return; 
/* 10 */     double number = 0.0D;
/* 11 */     double Level = 0.0D;
/* 12 */     boolean logic_a = false;
/* 13 */     boolean CREATIVE = false;
/* 14 */     entity.getPersistentData().m_128347_("Damage", 0.0D);
/* 15 */     entity.getPersistentData().m_128347_("cnt1", 0.0D);
/* 16 */     entity.getPersistentData().m_128347_("cnt2", 0.0D);
/* 17 */     entity.getPersistentData().m_128347_("cnt3", 0.0D);
/* 18 */     entity.getPersistentData().m_128347_("cnt4", 0.0D);
/* 19 */     entity.getPersistentData().m_128347_("cnt5", 0.0D);
/* 20 */     entity.getPersistentData().m_128347_("cnt6", 0.0D);
/* 21 */     entity.getPersistentData().m_128347_("cnt7", 0.0D);
/* 22 */     entity.getPersistentData().m_128347_("cnt8", 0.0D);
/* 23 */     entity.getPersistentData().m_128347_("cnt9", 0.0D);
/* 24 */     entity.getPersistentData().m_128347_("cnt10", 0.0D);
/* 25 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", 10.0D);
/* 26 */     entity.getPersistentData().m_128379_("attack", false);
/* 27 */     entity.getPersistentData().m_128379_("betrayal", false);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ResetCounterProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */