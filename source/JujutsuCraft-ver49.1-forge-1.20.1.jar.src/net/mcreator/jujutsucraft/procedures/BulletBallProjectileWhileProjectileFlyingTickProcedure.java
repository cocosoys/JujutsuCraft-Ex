/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class BulletBallProjectileWhileProjectileFlyingTickProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/*  8 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 10 */     immediatesourceentity.getPersistentData().m_128347_("cnt_life", immediatesourceentity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/* 11 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > 20.0D) {
/* 12 */       BulletBallProjectileProjectileHitsBlockProcedure.execute(world, x, y, z, entity);
/* 13 */       if (!immediatesourceentity.m_9236_().m_5776_())
/* 14 */         immediatesourceentity.m_146870_(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletBallProjectileWhileProjectileFlyingTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */