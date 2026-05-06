/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SetTagCursedSpritCurseUsersProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/*  8 */     if (entity == null)
/*    */       return; 
/* 10 */     entity.getPersistentData().m_128379_("CurseUser", true);
/* 11 */     SetTagProcedure.execute(world, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetTagCursedSpritCurseUsersProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */