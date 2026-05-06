/*   */ package net.mcreator.jujutsucraft.procedures;
/*   */ 
/*   */ import net.minecraft.world.entity.Entity;
/*   */ 
/*   */ public class OSixEye1Procedure {
/*   */   public static String execute(Entity entity) {
/* 7 */     if (entity == null)
/* 8 */       return ""; 
/* 9 */     return entity.getPersistentData().m_128461_("DataSixEyes1") + " " + entity.getPersistentData().m_128461_("DataSixEyes1");
/*   */   }
/*   */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OSixEye1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */