/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsucraftConfig;
/*    */ 
/*    */ public class ReturnConfigForceRandomCursedTechniqueProcedure
/*    */ {
/*    */   public static boolean execute() {
/*    */     try {
/*  9 */       return ((Boolean)JujutsucraftConfig.forceRandomCursedTechnique.get()).booleanValue();
/* 10 */     } catch (NullPointerException e) {
/* 11 */       return false;
/*    */     }
/* 13 */     catch (IllegalStateException e) {
/* 14 */       return false;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReturnConfigForceRandomCursedTechniqueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */