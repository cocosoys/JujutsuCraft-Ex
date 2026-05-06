/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class BulletBallProjectileProjectileHitsLivingEntityProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity sourceentity) {
/*  8 */     if (sourceentity == null)
/*    */       return; 
/* 10 */     BulletBallProjectileProjectileHitsBlockProcedure.execute(world, x, y, z, sourceentity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletBallProjectileProjectileHitsLivingEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */