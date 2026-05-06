/*   */ package net.mcreator.jujutsucraft.procedures;
/*   */ 
/*   */ import net.minecraft.network.chat.Component;
/*   */ 
/*   */ public class GetMonthProcedure {
/*   */   public static String execute(String month) {
/* 7 */     if (month == null)
/* 8 */       return ""; 
/* 9 */     return Component.m_237115_("text.month." + month).getString();
/*   */   }
/*   */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetMonthProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */