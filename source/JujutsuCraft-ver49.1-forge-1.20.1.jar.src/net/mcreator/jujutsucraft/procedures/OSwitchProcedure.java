/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class OSwitchProcedure
/*    */ {
/*    */   public static String execute(Entity entity) {
/*  8 */     if (entity == null)
/*  9 */       return ""; 
/* 10 */     return OverlayKeyCProcedure.execute(entity) + ": " + OverlayKeyCProcedure.execute(entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OSwitchProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */