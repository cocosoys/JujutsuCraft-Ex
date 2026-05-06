/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class EffectConfirmProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity entityiterator) {
/*  8 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 10 */     double effect = 0.0D;
/* 11 */     effect = entity.getPersistentData().m_128459_("effectConfirm");
/* 12 */     if (effect != 0.0D) {
/* 13 */       if (effect == 1.0D) {
/* 14 */         EffectConfirm1Procedure.execute(world, entity, entityiterator);
/* 15 */       } else if (effect == 2.0D) {
/* 16 */         EffectConfirm2Procedure.execute(entityiterator);
/* 17 */       } else if (effect == 3.0D) {
/* 18 */         EffectConfirm3Procedure.execute(entityiterator);
/* 19 */       } else if (effect == 4.0D) {
/* 20 */         EffectConfirm4Procedure.execute(entityiterator);
/*    */       } 
/*    */     }
/* 23 */     EffectConfilmCharactorProcedure.execute(world, x, y, z, entity, entityiterator);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectConfirmProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */