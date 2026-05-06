/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class BulletNailProjectileHitsLivingEntityProcedure {
/*    */   public static void execute(Entity entity, Entity immediatesourceentity) {
/*  7 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/*  9 */     entity.getPersistentData().m_128347_("Nail", entity.getPersistentData().m_128459_("Nail") + 1.0D);
/* 10 */     if (!immediatesourceentity.m_9236_().m_5776_())
/* 11 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletNailProjectileHitsLivingEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */