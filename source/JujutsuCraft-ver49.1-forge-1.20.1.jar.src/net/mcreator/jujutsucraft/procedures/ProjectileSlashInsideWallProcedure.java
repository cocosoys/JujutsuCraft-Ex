/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class ProjectileSlashInsideWallProcedure {
/*    */   public static boolean execute(LevelAccessor world, double x, double y, double z, Entity entity, boolean vertical) {
/*  9 */     if (entity == null)
/* 10 */       return false; 
/* 11 */     boolean logic_a = false;
/* 12 */     double x_center = 0.0D;
/* 13 */     double distance = 0.0D;
/* 14 */     double z_center = 0.0D;
/* 15 */     double x_pos = 0.0D;
/* 16 */     double range_fix = 0.0D;
/* 17 */     double y_pos = 0.0D;
/* 18 */     double z_pos = 0.0D;
/* 19 */     double pitch = 0.0D;
/* 20 */     double y_center = 0.0D;
/* 21 */     double yaw = 0.0D;
/* 22 */     range_fix = Math.max(ReturnEntitySizeProcedure.execute(entity), 1.0D);
/* 23 */     x_pos = x;
/* 24 */     y_pos = y;
/* 25 */     z_pos = z;
/* 26 */     if (!logic_a) {
/* 27 */       if (vertical) {
/* 28 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 29 */         pitch = Math.toRadians((entity.m_146909_() + 90.0F));
/*    */       } else {
/* 31 */         yaw = Math.toRadians((entity.m_146908_() + 0.0F));
/* 32 */         pitch = Math.toRadians(0.0D);
/*    */       } 
/* 34 */       distance = 0.0D;
/* 35 */       for (int index0 = 0; index0 < (int)Math.max(Math.round(6.0D * range_fix), 2L); index0++) {
/* 36 */         distance += 0.5D;
/* 37 */         x_center = x_pos + Math.cos(yaw) * Math.cos(pitch) * distance;
/* 38 */         y_center = y_pos + Math.sin(pitch) * -1.0D * distance;
/* 39 */         z_center = z_pos + Math.sin(yaw) * Math.cos(pitch) * distance;
/* 40 */         if (!world.m_46859_(BlockPos.m_274561_(x_center, y_center, z_center))) {
/* 41 */           logic_a = true;
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     } 
/* 46 */     if (!logic_a) {
/* 47 */       if (vertical) {
/* 48 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 49 */         pitch = Math.toRadians((entity.m_146909_() - 90.0F));
/*    */       } else {
/* 51 */         yaw = Math.toRadians((entity.m_146908_() + 180.0F));
/* 52 */         pitch = Math.toRadians(0.0D);
/*    */       } 
/* 54 */       distance = 0.0D;
/* 55 */       for (int index1 = 0; index1 < (int)Math.max(Math.round(6.0D * range_fix), 2L); index1++) {
/* 56 */         distance += 0.5D;
/* 57 */         x_center = x_pos + Math.cos(yaw) * Math.cos(pitch) * distance;
/* 58 */         y_center = y_pos + Math.sin(pitch) * -1.0D * distance;
/* 59 */         z_center = z_pos + Math.sin(yaw) * Math.cos(pitch) * distance;
/* 60 */         if (!world.m_46859_(BlockPos.m_274561_(x_center, y_center, z_center))) {
/* 61 */           logic_a = true;
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     } 
/* 66 */     return logic_a;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ProjectileSlashInsideWallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */