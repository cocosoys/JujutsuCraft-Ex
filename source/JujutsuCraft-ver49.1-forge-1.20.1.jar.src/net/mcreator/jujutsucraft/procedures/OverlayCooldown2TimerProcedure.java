/*   */ package net.mcreator.jujutsucraft.procedures;
/*   */ 
/*   */ import net.minecraft.world.entity.Entity;
/*   */ 
/*   */ public class OverlayCooldown2TimerProcedure {
/*   */   public static boolean execute(Entity entity) {
/* 7 */     if (entity == null)
/* 8 */       return false; 
/* 9 */     return OverlayCooldown2Procedure.execute(entity);
/*   */   }
/*   */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OverlayCooldown2TimerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */