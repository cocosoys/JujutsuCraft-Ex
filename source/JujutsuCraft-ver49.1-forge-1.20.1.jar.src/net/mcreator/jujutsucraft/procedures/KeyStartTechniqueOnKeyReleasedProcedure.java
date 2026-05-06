/*   */ package net.mcreator.jujutsucraft.procedures;
/*   */ 
/*   */ import net.minecraft.world.entity.Entity;
/*   */ 
/*   */ public class KeyStartTechniqueOnKeyReleasedProcedure {
/*   */   public static void execute(Entity entity) {
/* 7 */     if (entity == null)
/*   */       return; 
/* 9 */     entity.getPersistentData().m_128379_("PRESS_Z", false);
/*   */   }
/*   */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyStartTechniqueOnKeyReleasedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */