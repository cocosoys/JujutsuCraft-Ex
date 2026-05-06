/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.GojoSatoruEntity;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class GojoSatoruDisplayConditionProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return false; 
/* 11 */     if (entity instanceof GojoSatoruEntity) { GojoSatoruEntity _datEntL0 = (GojoSatoruEntity)entity; if (((Boolean)_datEntL0.m_20088_().m_135370_(GojoSatoruEntity.DATA_ghost)).booleanValue()); }  return false;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GojoSatoruDisplayConditionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */