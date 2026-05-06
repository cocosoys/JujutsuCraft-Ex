/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class HanamiSpearProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     boolean logic_a = false;
/* 13 */     boolean logic_b = false;
/* 14 */     double x_pos = 0.0D;
/* 15 */     double y_pos = 0.0D;
/* 16 */     double z_pos = 0.0D;
/* 17 */     double yaw = 0.0D;
/* 18 */     double picth = 0.0D;
/* 19 */     double num1 = 0.0D;
/* 20 */     double range = 0.0D;
/* 21 */     double num2 = 0.0D;
/* 22 */     double mode = 0.0D;
/* 23 */     if (entity.getPersistentData().m_128459_("cnt7") == 0.0D) {
/* 24 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/* 25 */         mode = (Math.random() < 0.5D) ? 2.0D : 1.0D;
/*    */       } else {
/* 27 */         mode = entity.m_6144_() ? 2.0D : 1.0D;
/*    */       } 
/* 29 */       entity.getPersistentData().m_128347_("cnt7", Math.round(mode));
/*    */     } 
/* 31 */     if (entity.getPersistentData().m_128459_("cnt7") == 1.0D) {
/* 32 */       HanamiSpear1Procedure.execute(world, entity);
/*    */     } else {
/* 34 */       HanamiSpear2Procedure.execute(world, entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HanamiSpearProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */