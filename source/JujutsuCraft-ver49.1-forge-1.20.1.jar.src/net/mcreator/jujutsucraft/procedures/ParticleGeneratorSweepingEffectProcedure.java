/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.util.Mth;
/*    */ import net.minecraft.util.RandomSource;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class ParticleGeneratorSweepingEffectProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double count, double inaccuracyDegree, double pitch, double radius1, double radius2, double rollDegree, double speed, double x1, double x2, double y1, double y2, double yaw, double z1, double z2, String id) {
/* 10 */     if (id == null)
/*    */       return; 
/* 12 */     double up_z = 0.0D;
/* 13 */     double up_x = 0.0D;
/* 14 */     double cosTheta = 0.0D;
/* 15 */     double pitch_rad = 0.0D;
/* 16 */     double up_y = 0.0D;
/* 17 */     double normal_z = 0.0D;
/* 18 */     double normal_y = 0.0D;
/* 19 */     double x_pos = 0.0D;
/* 20 */     double normal_x = 0.0D;
/* 21 */     double z_pos = 0.0D;
/* 22 */     double roll_rad = 0.0D;
/* 23 */     double look_dir_x = 0.0D;
/* 24 */     double look_dir_y = 0.0D;
/* 25 */     double yaw_rad = 0.0D;
/* 26 */     double rad = 0.0D;
/* 27 */     double y_pos = 0.0D;
/* 28 */     double look_dir_z = 0.0D;
/* 29 */     double sinTheta = 0.0D;
/* 30 */     yaw_rad = Math.toRadians(yaw + 90.0D);
/* 31 */     pitch_rad = Math.toRadians(pitch * -1.0D - 90.0D);
/* 32 */     roll_rad = Math.toRadians(rollDegree);
/* 33 */     normal_x = Math.cos(Math.toRadians(yaw));
/* 34 */     normal_y = 0.0D;
/* 35 */     normal_z = Math.sin(Math.toRadians(yaw));
/* 36 */     look_dir_x = Math.cos(yaw_rad) * Math.cos(pitch_rad);
/* 37 */     look_dir_y = Math.sin(pitch_rad);
/* 38 */     look_dir_z = Math.sin(yaw_rad) * Math.cos(pitch_rad);
/* 39 */     up_x = look_dir_y * normal_z - look_dir_z * normal_y;
/* 40 */     up_y = look_dir_z * normal_x - look_dir_x * normal_z;
/* 41 */     up_z = look_dir_x * normal_y - look_dir_y * normal_x;
/* 42 */     for (int index0 = 0; index0 < (int)Math.max(count, 1.0D); index0++) {
/* 43 */       rad = Math.toRadians(Mth.m_216263_(RandomSource.m_216327_(), -0.5D, 0.5D) * inaccuracyDegree);
/* 44 */       cosTheta = Math.cos(rad);
/* 45 */       sinTheta = Math.sin(rad);
/* 46 */       x_pos = cosTheta * up_x + sinTheta * normal_x;
/* 47 */       y_pos = cosTheta * up_y + sinTheta * normal_y;
/* 48 */       z_pos = cosTheta * up_z + sinTheta * normal_z;
/* 49 */       ParticleGeneratorProcedure.execute(world, 0.0D, 1.0D, 0.0D, speed, x1 + x_pos * radius1, x2 + x_pos * radius2, y1 + y_pos * radius1, y2 + y_pos * radius2, z1 + z_pos * radius1, z2 + z_pos * radius2, id);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ParticleGeneratorSweepingEffectProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */