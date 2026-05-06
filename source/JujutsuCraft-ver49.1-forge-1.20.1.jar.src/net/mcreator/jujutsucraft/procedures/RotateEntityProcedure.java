/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.commands.arguments.EntityAnchorArgument;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class RotateEntityProcedure {
/*    */   public static void execute(double x, double y, double z, Entity entity) {
/*  9 */     if (entity == null)
/*    */       return; 
/* 11 */     double yaw = 0.0D;
/* 12 */     double pitch = 0.0D;
/* 13 */     double distance = 0.0D;
/* 14 */     double dx = 0.0D;
/* 15 */     double dy = 0.0D;
/* 16 */     double dz = 0.0D;
/* 17 */     double atan2_result = 0.0D;
/* 18 */     double distanceXZ = 0.0D;
/* 19 */     double ratio = 0.0D;
/* 20 */     entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(x, y, z));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\RotateEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */