/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.Difficulty;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class GetDifficultyLevelProcedure {
/*    */   public static double execute(LevelAccessor world) {
/*  8 */     double num1 = 0.0D;
/*  9 */     if (world.m_46791_() == Difficulty.HARD) {
/* 10 */       num1 = 0.325D;
/* 11 */     } else if (world.m_46791_() == Difficulty.NORMAL) {
/* 12 */       num1 = 0.3D;
/*    */     } else {
/* 14 */       num1 = 0.275D;
/*    */     } 
/* 16 */     return num1;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetDifficultyLevelProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */