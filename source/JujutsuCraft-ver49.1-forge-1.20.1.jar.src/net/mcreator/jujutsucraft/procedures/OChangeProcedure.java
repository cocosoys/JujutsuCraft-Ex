/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class OChangeProcedure
/*    */ {
/*    */   public static String execute(Entity entity) {
/*  8 */     if (entity == null)
/*  9 */       return ""; 
/* 10 */     return OverlayKeyRProcedure.execute(entity) + ": " + OverlayKeyRProcedure.execute(entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OChangeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */