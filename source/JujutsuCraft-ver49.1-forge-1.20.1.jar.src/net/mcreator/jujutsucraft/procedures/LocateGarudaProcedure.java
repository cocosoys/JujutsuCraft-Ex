/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LocateGarudaProcedure
/*    */ {
/*    */   public static boolean execute(LevelAccessor world, Entity entity) {
/* 11 */     if (entity == null)
/* 12 */       return false; 
/* 13 */     boolean logic_a = false;
/* 14 */     boolean pitch = false;
/* 15 */     double dis = 0.0D;
/* 16 */     double x_pos = 0.0D;
/* 17 */     double y_pos = 0.0D;
/* 18 */     double z_pos = 0.0D;
/* 19 */     double yaw = 0.0D;
/* 20 */     double picth = 0.0D;
/* 21 */     double yaw2 = 0.0D;
/* 22 */     double pitch2 = 0.0D;
/* 23 */     double HP = 0.0D;
/* 24 */     Entity entity_rika = null;
/* 25 */     logic_a = false;
/* 26 */     if (entity.getPersistentData().m_128459_("friend_num") != 0.0D) {
/* 27 */       entity_rika = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("GARUDA_UUID"));
/* 28 */       if ((entity_rika instanceof net.mcreator.jujutsucraft.entity.GarudaEntity || entity_rika instanceof net.mcreator.jujutsucraft.entity.GarudaBallEntity) && 
/* 29 */         entity.getPersistentData().m_128459_("friend_num") == entity_rika.getPersistentData().m_128459_("friend_num")) {
/* 30 */         logic_a = true;
/*    */       }
/*    */     } 
/*    */     
/* 34 */     return logic_a;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LocateGarudaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */