/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class BulletCursePowerProjectileProjectileHitsLivingEntityProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity immediatesourceentity, Entity sourceentity) {
/*  8 */     if (immediatesourceentity == null || sourceentity == null)
/*    */       return; 
/* 10 */     BulletSkeletonBulletHitsBlockProcedure.execute(world, x, y, z, sourceentity, immediatesourceentity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletCursePowerProjectileProjectileHitsLivingEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */