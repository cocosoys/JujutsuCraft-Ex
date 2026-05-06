/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LocateRikaProcedure
/*    */ {
/*    */   public static boolean execute(LevelAccessor world, Entity entity) {
/* 11 */     if (entity == null)
/* 12 */       return false; 
/* 13 */     boolean logic_a = false;
/* 14 */     Entity entity_rika = null;
/* 15 */     logic_a = false;
/* 16 */     if (entity.getPersistentData().m_128459_("friend_num") != 0.0D) {
/* 17 */       entity_rika = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("RIKA_UUID"));
/* 18 */       if ((entity_rika instanceof net.mcreator.jujutsucraft.entity.RikaEntity || entity_rika instanceof net.mcreator.jujutsucraft.entity.Rika2Entity) && 
/* 19 */         entity.getPersistentData().m_128459_("friend_num") == entity_rika.getPersistentData().m_128459_("friend_num")) {
/* 20 */         logic_a = true;
/*    */       }
/*    */     } 
/*    */     
/* 24 */     return logic_a;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LocateRikaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */