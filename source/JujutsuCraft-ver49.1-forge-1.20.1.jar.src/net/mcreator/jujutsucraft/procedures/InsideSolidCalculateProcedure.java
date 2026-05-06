/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ 
/*    */ 
/*    */ public class InsideSolidCalculateProcedure
/*    */ {
/*    */   public static boolean execute(LevelAccessor world, double x, double y, double z, double height, double width) {
/* 10 */     AABB testAABB = new AABB(x - width * 0.5D, y, z - width * 0.5D, x + width * 0.5D, y + height, z + width * 0.5D);
/* 11 */     return !world.m_45756_(null, testAABB);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InsideSolidCalculateProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */