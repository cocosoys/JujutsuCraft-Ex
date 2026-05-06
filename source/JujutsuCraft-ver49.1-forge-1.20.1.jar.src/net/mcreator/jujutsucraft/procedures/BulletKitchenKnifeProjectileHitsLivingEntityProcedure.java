/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class BulletKitchenKnifeProjectileHitsLivingEntityProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity immediatesourceentity) {
/*  8 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 10 */     Effect1Procedure.execute(world, immediatesourceentity, entity);
/* 11 */     if (!immediatesourceentity.m_9236_().m_5776_())
/* 12 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletKitchenKnifeProjectileHitsLivingEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */