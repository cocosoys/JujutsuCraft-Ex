/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class AIBoogieWoogieActiveProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     double dis = 0.0D;
/* 13 */     double x_power = 0.0D;
/* 14 */     double y_power = 0.0D;
/* 15 */     double z_power = 0.0D;
/* 16 */     double velocity = 0.0D;
/* 17 */     double x_pos = 0.0D;
/* 18 */     double y_pos = 0.0D;
/* 19 */     double z_pos = 0.0D;
/* 20 */     if (entity.m_6084_()) {
/* 21 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/* 22 */         if (LogicStartPassiveProcedure.execute(entity)) {
/* 23 */           entity.getPersistentData().m_128347_("cnt_boogie_woogie", entity.getPersistentData().m_128459_("cnt_boogie_woogie") + 1.0D);
/* 24 */           if (entity.getPersistentData().m_128459_("cnt_boogie_woogie") > 10.0D) {
/* 25 */             entity.getPersistentData().m_128347_("cnt_boogie_woogie", 0.0D);
/* 26 */             SkillBoogieWoogieProcedure.execute(world, x, y, z, entity);
/*    */           } 
/*    */         } 
/*    */       } else {
/* 30 */         entity.getPersistentData().m_128347_("cnt_boogie_woogie", 0.0D);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIBoogieWoogieActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */