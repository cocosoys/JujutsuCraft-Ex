/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class EffectProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity entityiterator) {
/*  8 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 10 */     double effect = 0.0D;
/* 11 */     effect = entity.getPersistentData().m_128459_("effect");
/* 12 */     EffectCharactorProcedure.execute(world, entity, entityiterator);
/* 13 */     if (effect != 0.0D)
/* 14 */       if (effect <= 5.0D) {
/* 15 */         if (effect == 1.0D) {
/* 16 */           Effect1Procedure.execute(world, entity, entityiterator);
/* 17 */         } else if (effect == 2.0D) {
/* 18 */           Effect2Procedure.execute(world, entity, entityiterator);
/* 19 */         } else if (effect == 3.0D) {
/* 20 */           Effect3Procedure.execute(world, entity, entityiterator);
/* 21 */         } else if (effect == 4.0D) {
/* 22 */           Effect4Procedure.execute(world, entity, entityiterator);
/* 23 */         } else if (effect == 5.0D) {
/* 24 */           Effect5Procedure.execute(world, entity, entityiterator);
/*    */         } 
/* 26 */       } else if (effect <= 10.0D) {
/* 27 */         if (effect == 6.0D) {
/* 28 */           Effect6Procedure.execute(world, entityiterator);
/* 29 */         } else if (effect == 7.0D) {
/* 30 */           Effect7Procedure.execute(world, x, y, z, entity);
/* 31 */         } else if (effect == 8.0D) {
/* 32 */           Effect8Procedure.execute(world, entityiterator);
/* 33 */         } else if (effect == 9.0D) {
/* 34 */           Effect9Procedure.execute(world, entityiterator);
/* 35 */         } else if (effect == 10.0D) {
/* 36 */           Effect10Procedure.execute(world, entity, entityiterator);
/*    */         } 
/* 38 */       } else if (effect <= 15.0D) {
/* 39 */         if (effect == 11.0D) {
/* 40 */           Effect11Procedure.execute(world, entity, entityiterator);
/* 41 */         } else if (effect == 12.0D) {
/* 42 */           Effect12Procedure.execute(world, entityiterator);
/* 43 */         } else if (effect == 13.0D) {
/* 44 */           Effect13Procedure.execute(world, entity, entityiterator);
/* 45 */         } else if (effect == 14.0D) {
/* 46 */           Effect14Procedure.execute(world, entityiterator);
/* 47 */         } else if (effect == 15.0D) {
/* 48 */           Effect15Procedure.execute(entityiterator);
/*    */         } 
/* 50 */       } else if (effect <= 20.0D) {
/* 51 */         if (effect == 16.0D) {
/* 52 */           Effect16Procedure.execute(entityiterator);
/* 53 */         } else if (effect == 17.0D) {
/* 54 */           Effect17Procedure.execute(world, entity, entityiterator);
/*    */         }
/*    */       
/* 57 */       } else if (effect >= 300.0D) {
/* 58 */         EffectCursedSpeechProcedure.execute(world, entity, entityiterator);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */