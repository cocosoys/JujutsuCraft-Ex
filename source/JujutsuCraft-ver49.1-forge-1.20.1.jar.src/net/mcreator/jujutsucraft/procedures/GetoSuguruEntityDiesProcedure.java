/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class GetoSuguruEntityDiesProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  8 */     if (entity == null)
/*    */       return; 
/* 10 */     if (!entity.m_6084_() && 
/* 11 */       !entity.getPersistentData().m_128471_("use_uzumaki"))
/* 12 */       for (int index0 = 0; index0 < 20; index0++) {
/* 13 */         entity.getPersistentData().m_128347_("cnt2", 0.0D);
/* 14 */         entity.getPersistentData().m_128347_("num_grade0", 0.0D);
/* 15 */         entity.getPersistentData().m_128347_("num_grade1", 0.0D);
/* 16 */         GetoSpawnCurseRandomProcedure.execute(world, x, y, z, entity);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetoSuguruEntityDiesProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */