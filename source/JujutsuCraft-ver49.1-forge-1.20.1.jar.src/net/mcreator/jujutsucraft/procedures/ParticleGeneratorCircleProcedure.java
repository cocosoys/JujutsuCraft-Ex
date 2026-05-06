/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class ParticleGeneratorCircleProcedure {
/*    */   public static void execute(LevelAccessor world, double count, double pitch, double radius1, double radius2, double speed, double x1, double x2, double y1, double y2, double yaw, double z1, double z2, String id) {
/*  7 */     if (id == null)
/*    */       return; 
/*  9 */     double up_z = 0.0D;
/* 10 */     double up_x = 0.0D;
/* 11 */     double cosTheta = 0.0D;
/* 12 */     double pitch_rad = 0.0D;
/* 13 */     double up_y = 0.0D;
/* 14 */     double normal_z = 0.0D;
/* 15 */     double normal_y = 0.0D;
/* 16 */     double x_pos = 0.0D;
/* 17 */     double normal_x = 0.0D;
/* 18 */     double z_pos = 0.0D;
/* 19 */     double yaw_rad = 0.0D;
/* 20 */     double rad = 0.0D;
/* 21 */     double y_pos = 0.0D;
/* 22 */     double sinTheta = 0.0D;
/* 23 */     yaw_rad = Math.toRadians(yaw + 90.0D);
/* 24 */     pitch_rad = Math.toRadians(pitch + 90.0D);
/* 25 */     normal_x = Math.cos(yaw_rad) * Math.cos(pitch_rad);
/* 26 */     normal_y = Math.sin(pitch_rad) * -1.0D;
/* 27 */     normal_z = Math.sin(yaw_rad) * Math.cos(pitch_rad);
/* 28 */     up_x = Math.sin(yaw_rad) * -1.0D;
/* 29 */     up_y = 0.0D;
/* 30 */     up_z = Math.cos(yaw_rad);
/* 31 */     for (int index0 = 0; index0 < (int)Math.max(count, 1.0D); index0++) {
/* 32 */       rad = Math.toRadians(720.0D * Math.random());
/* 33 */       cosTheta = Math.cos(rad);
/* 34 */       sinTheta = Math.sin(rad);
/* 35 */       x_pos = cosTheta * up_x + sinTheta * normal_x;
/* 36 */       y_pos = cosTheta * up_y + sinTheta * normal_y;
/* 37 */       z_pos = cosTheta * up_z + sinTheta * normal_z;
/* 38 */       ParticleGeneratorProcedure.execute(world, 0.0D, 1.0D, 0.0D, speed, x1 + x_pos * radius1, x2 + x_pos * radius2, y1 + y_pos * radius1, y2 + y_pos * radius2, z1 + z_pos * radius1, z2 + z_pos * radius2, id);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ParticleGeneratorCircleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */