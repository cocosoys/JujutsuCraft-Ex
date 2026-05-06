/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityProjectionSorceryEntity;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class EntityProjectionSorceryDisplayConditionProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return false; 
/* 11 */     EntityProjectionSorceryEntity _datEntI = (EntityProjectionSorceryEntity)entity; return (((entity instanceof EntityProjectionSorceryEntity) ? ((Integer)_datEntI.m_20088_().m_135370_(EntityProjectionSorceryEntity.DATA_cnt_skin)).intValue() : 0) >= 2);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityProjectionSorceryDisplayConditionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */