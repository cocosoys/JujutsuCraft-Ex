/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SpawnLevel3Procedure
/*    */ {
/*    */   public static boolean execute(LevelAccessor world) {
/*  9 */     double NUM1 = 0.0D;
/* 10 */     NUM1 = (JujutsucraftModVariables.MapVariables.get(world)).STRONGEST_PLAYER;
/* 11 */     if (NUM1 <= 1.0D) {
/* 12 */       NUM1 = 0.02D;
/* 13 */     } else if (NUM1 <= 2.0D) {
/* 14 */       NUM1 = 0.02D;
/* 15 */     } else if (NUM1 <= 4.0D) {
/* 16 */       NUM1 = 0.05D;
/* 17 */     } else if (NUM1 <= 7.0D) {
/* 18 */       NUM1 = 0.1D;
/* 19 */     } else if (NUM1 <= 9.0D) {
/* 20 */       NUM1 = 0.1D;
/* 21 */     } else if (NUM1 <= 11.0D) {
/* 22 */       NUM1 = 0.125D;
/* 23 */     } else if (NUM1 <= 13.0D) {
/* 24 */       NUM1 = 0.15D;
/*    */     } else {
/* 26 */       NUM1 = 0.25D;
/*    */     } 
/* 28 */     return (Math.random() < NUM1 && SpawnLevel2Procedure.execute(world));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SpawnLevel3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */