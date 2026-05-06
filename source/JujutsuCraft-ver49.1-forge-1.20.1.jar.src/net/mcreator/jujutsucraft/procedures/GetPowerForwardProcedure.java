/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class GetPowerForwardProcedure {
/*    */   public static void execute(double x, double y, double z, Entity entity) {
/*  7 */     if (entity == null)
/*    */       return; 
/*  9 */     double dis = 0.0D;
/* 10 */     entity.getPersistentData().m_128347_("x_power", x - entity.m_20185_());
/* 11 */     entity.getPersistentData().m_128347_("y_power", y - entity.m_20186_() + entity.m_20206_() * 0.9D);
/* 12 */     entity.getPersistentData().m_128347_("z_power", z - entity.m_20189_());
/* 13 */     dis = Math.sqrt(entity.getPersistentData().m_128459_("x_power") * entity.getPersistentData().m_128459_("x_power") + entity.getPersistentData().m_128459_("y_power") * entity.getPersistentData().m_128459_("y_power") + entity
/* 14 */         .getPersistentData().m_128459_("z_power") * entity.getPersistentData().m_128459_("z_power"));
/* 15 */     if (dis != 0.0D) {
/* 16 */       entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_power") / dis * 3.0D);
/* 17 */       entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_power") / dis * 3.0D);
/* 18 */       entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_power") / dis * 3.0D);
/*    */     } else {
/* 20 */       entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/* 21 */       entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/* 22 */       entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/*    */     } 
/* 24 */     if (entity.getPersistentData().m_128471_("free")) {
/* 25 */       entity.getPersistentData().m_128379_("free", false);
/*    */     } else {
/* 27 */       GetPowerFixProcedure.execute(entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetPowerForwardProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */