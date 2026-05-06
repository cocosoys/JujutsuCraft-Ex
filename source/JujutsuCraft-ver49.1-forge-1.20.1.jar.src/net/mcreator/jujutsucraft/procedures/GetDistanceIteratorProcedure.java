/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class GetDistanceIteratorProcedure {
/*    */   public static double execute(Entity entity, Entity entityiterator) {
/*  7 */     if (entity == null || entityiterator == null)
/*  8 */       return 0.0D; 
/*  9 */     double distance = 0.0D;
/* 10 */     double y_distance = 0.0D;
/* 11 */     double widthTotal = 0.0D;
/* 12 */     double z_distance = 0.0D;
/* 13 */     double x_distance = 0.0D;
/* 14 */     if (entityiterator.m_20186_() > entity.m_20186_()) {
/* 15 */       y_distance = Math.max(entityiterator.m_20186_() - entity.m_20186_() + entity.m_20206_(), 0.0D);
/*    */     } else {
/* 17 */       y_distance = Math.max(entity.m_20186_() - entityiterator.m_20186_() + entityiterator.m_20206_(), 0.0D);
/*    */     } 
/* 19 */     widthTotal = entity.m_20205_() * 0.5D + entityiterator.m_20205_() * 0.5D;
/* 20 */     x_distance = Math.max(Math.abs(entity.m_20185_() - entityiterator.m_20185_()) - widthTotal, 0.0D);
/* 21 */     z_distance = Math.max(Math.abs(entity.m_20189_() - entityiterator.m_20189_()) - widthTotal, 0.0D);
/* 22 */     return Math.sqrt(x_distance * x_distance + y_distance * y_distance + z_distance * z_distance);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetDistanceIteratorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */