/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReturnTenShadowsNumProcedure
/*    */ {
/*    */   public static double execute(Entity entity) {
/* 21 */     if (entity == null)
/* 22 */       return 0.0D; 
/* 23 */     double NUM1 = 0.0D;
/* 24 */     if (entity instanceof net.mcreator.jujutsucraft.entity.DivineDogWhiteEntity) {
/* 25 */       NUM1 = 1.0D;
/* 26 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.DivineDogBlackEntity) {
/* 27 */       NUM1 = 2.0D;
/* 28 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.DivineDogTotalityEntity) {
/* 29 */       NUM1 = 3.0D;
/* 30 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.NueEntity) {
/* 31 */       NUM1 = 4.0D;
/* 32 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.GreatSerpentEntity) {
/* 33 */       NUM1 = 5.0D;
/* 34 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.ToadEntity) {
/* 35 */       NUM1 = 6.0D;
/* 36 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.MaxElephantEntity) {
/* 37 */       NUM1 = 7.0D;
/* 38 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.RabbitEscapeEntity) {
/* 39 */       NUM1 = 8.0D;
/* 40 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.RoundDeerEntity) {
/* 41 */       NUM1 = 9.0D;
/*    */     } 
/* 43 */     if (entity instanceof net.mcreator.jujutsucraft.entity.PiercingOxEntity) {
/* 44 */       NUM1 = 10.0D;
/* 45 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.TigerFuneralEntity) {
/* 46 */       NUM1 = 11.0D;
/* 47 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.MergedBeastAgitoEntity) {
/* 48 */       NUM1 = 13.0D;
/* 49 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity) {
/* 50 */       NUM1 = 14.0D;
/*    */     } 
/* 52 */     return NUM1;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReturnTenShadowsNumProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */