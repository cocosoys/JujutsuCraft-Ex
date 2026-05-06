/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ public class LocateLiquidMetalProcedure
/*    */ {
/*    */   public static boolean execute(LevelAccessor world, Entity entity) {
/* 10 */     if (entity == null)
/* 11 */       return false; 
/* 12 */     boolean logic_a = false;
/* 13 */     boolean pitch = false;
/* 14 */     double dis = 0.0D;
/* 15 */     double x_pos = 0.0D;
/* 16 */     double y_pos = 0.0D;
/* 17 */     double z_pos = 0.0D;
/* 18 */     double yaw = 0.0D;
/* 19 */     double picth = 0.0D;
/* 20 */     double yaw2 = 0.0D;
/* 21 */     double pitch2 = 0.0D;
/* 22 */     double HP = 0.0D;
/* 23 */     Entity entity_rika = null;
/* 24 */     logic_a = false;
/* 25 */     if (entity.getPersistentData().m_128459_("friend_num") != 0.0D) {
/* 26 */       entity_rika = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("LIQUID_METAL_UUID"));
/* 27 */       if (entity_rika instanceof net.mcreator.jujutsucraft.entity.LiquidMetalEntity && 
/* 28 */         entity.getPersistentData().m_128459_("friend_num") == entity_rika.getPersistentData().m_128459_("friend_num")) {
/* 29 */         logic_a = true;
/*    */       }
/*    */     } 
/*    */     
/* 33 */     return logic_a;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LocateLiquidMetalProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */