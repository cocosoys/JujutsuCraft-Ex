/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class StepBlockProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, double vx, double vy, double vz) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     double y_power = 0.0D;
/* 13 */     double z_power = 0.0D;
/* 14 */     double distance = 0.0D;
/* 15 */     double bbHeight = 0.0D;
/* 16 */     double maxAllowedStepHeight = 0.0D;
/* 17 */     double x_power = 0.0D;
/* 18 */     double x_pos = 0.0D;
/* 19 */     double y_pos = 0.0D;
/* 20 */     double z_pos = 0.0D;
/* 21 */     double bbWidth = 0.0D;
/* 22 */     x_pos = x;
/* 23 */     y_pos = y;
/* 24 */     z_pos = z;
/* 25 */     x_power = vx;
/* 26 */     y_power = vy;
/* 27 */     z_power = vz;
/* 28 */     distance = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 29 */     if (distance != 0.0D) {
/* 30 */       x_power /= distance;
/* 31 */       y_power /= distance;
/* 32 */       z_power /= distance;
/*    */     } 
/* 34 */     bbWidth = entity.m_20205_();
/* 35 */     bbHeight = entity.m_20206_();
/* 36 */     if (InsideSolidCalculateProcedure.execute(world, x_pos + x_power, y_pos + Math.max(y_power, 0.0D), z_pos + z_power, bbHeight, bbWidth)) {
/* 37 */       maxAllowedStepHeight = Math.max(distance, 1.0D);
/* 38 */       for (int index0 = 0; index0 < (int)Math.round(maxAllowedStepHeight) && 
/* 39 */         !InsideSolidCalculateProcedure.execute(world, x_pos, y_pos + 1.0D, z_pos, bbHeight, bbWidth); ) {
/*    */ 
/*    */         
/* 42 */         y_pos++;
/*    */         
/* 44 */         if (InsideSolidCalculateProcedure.execute(world, x_pos + x_power, y_pos + y_power, z_pos + z_power, bbHeight, bbWidth)) {
/*    */           index0++; continue;
/*    */         } 
/* 47 */         x_pos += x_power;
/* 48 */         y_pos += y_power;
/* 49 */         z_pos += z_power;
/*    */         
/* 51 */         if (y_pos <= y) {
/*    */           break;
/*    */         }
/* 54 */         for (int index1 = 0; index1 < 10 && 
/* 55 */           !InsideSolidCalculateProcedure.execute(world, x_pos, y_pos - 0.1D, z_pos, bbHeight, bbWidth); index1++)
/*    */         {
/*    */           
/* 58 */           y_pos -= 0.1D;
/*    */         }
/*    */         
/* 61 */         if (y_pos <= y) {
/*    */           break;
/*    */         }
/*    */         
/* 65 */         Entity _ent = entity;
/* 66 */         _ent.m_6021_(x_pos, y_pos, z_pos);
/* 67 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 68 */           _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*    */         
/* 70 */         entity.m_20256_(new Vec3(vx, vy, vz));
/*    */         break;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\StepBlockProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */