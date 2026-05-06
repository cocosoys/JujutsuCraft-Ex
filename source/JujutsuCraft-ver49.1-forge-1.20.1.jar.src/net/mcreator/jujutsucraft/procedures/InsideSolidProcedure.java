/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class InsideSolidProcedure {
/*    */   public static boolean execute(LevelAccessor world, Entity entity) {
/*  8 */     if (entity == null)
/*  9 */       return false; 
/* 10 */     if (entity.m_5830_()) {
/* 11 */       return true;
/*    */     }
/* 13 */     return InsideSolidCalculateProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity.m_20206_(), entity.m_20205_());
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InsideSolidProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */