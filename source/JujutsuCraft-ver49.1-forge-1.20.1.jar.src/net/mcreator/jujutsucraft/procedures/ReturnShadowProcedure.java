/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class ReturnShadowProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  8 */     if (entity == null)
/*    */       return; 
/* 10 */     double NUM1 = 0.0D;
/* 11 */     double NUM_SUM = 0.0D;
/* 12 */     if (entity.getPersistentData().m_128459_("friend_num") != 0.0D) {
/* 13 */       entity.getPersistentData().m_128347_("cnt4", 100.0D);
/* 14 */       DespawnTenShadowsTechniqueProcedure.execute(world, x, y, z, entity);
/*    */     } 
/* 16 */     entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReturnShadowProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */