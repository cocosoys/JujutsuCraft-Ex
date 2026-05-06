/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class LogicAIProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return false; 
/* 11 */     boolean logic_a = false;
/* 12 */     if (entity instanceof net.mcreator.jujutsucraft.entity.CrowEntity) {
/* 13 */       logic_a = (entity.getPersistentData().m_128459_("NameRanged_ranged") == 0.0D);
/*    */     } else {
/* 15 */       logic_a = (entity.getPersistentData().m_128459_("friend_num") == 0.0D);
/*    */     } 
/* 17 */     return logic_a;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicAIProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */