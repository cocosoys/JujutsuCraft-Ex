/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class LogicOwnerExistProcedure
/*    */ {
/*    */   public static boolean execute(LevelAccessor world, Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return false; 
/* 11 */     boolean logic_a = false;
/* 12 */     logic_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID")) instanceof net.minecraft.world.entity.LivingEntity;
/* 13 */     return logic_a;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicOwnerExistProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */