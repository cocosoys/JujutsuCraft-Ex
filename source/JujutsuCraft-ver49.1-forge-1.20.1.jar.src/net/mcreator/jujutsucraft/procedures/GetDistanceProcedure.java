/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ 
/*    */ public class GetDistanceProcedure {
/*    */   public static double execute(Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return 0.0D; 
/* 11 */     Entity target_entity = null;
/* 12 */     double y_distance = 0.0D;
/* 13 */     double widthTotal = 0.0D;
/* 14 */     double z_distance = 0.0D;
/* 15 */     double x_distance = 0.0D;
/* 16 */     Mob _mobEnt = (Mob)entity; LivingEntity livingEntity = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/* 17 */     if (!(livingEntity instanceof LivingEntity)) {
/* 18 */       return 999.0D;
/*    */     }
/* 20 */     if (livingEntity.m_20186_() > entity.m_20186_()) {
/* 21 */       y_distance = Math.max(livingEntity.m_20186_() - entity.m_20186_() + entity.m_20206_(), 0.0D);
/*    */     } else {
/* 23 */       y_distance = Math.max(entity.m_20186_() - livingEntity.m_20186_() + livingEntity.m_20206_(), 0.0D);
/*    */     } 
/* 25 */     widthTotal = entity.m_20205_() * 0.5D + livingEntity.m_20205_() * 0.5D;
/* 26 */     x_distance = Math.max(Math.abs(entity.m_20185_() - livingEntity.m_20185_()) - widthTotal, 0.0D);
/* 27 */     z_distance = Math.max(Math.abs(entity.m_20189_() - livingEntity.m_20189_()) - widthTotal, 0.0D);
/* 28 */     return Math.sqrt(x_distance * x_distance + y_distance * y_distance + z_distance * z_distance);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetDistanceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */