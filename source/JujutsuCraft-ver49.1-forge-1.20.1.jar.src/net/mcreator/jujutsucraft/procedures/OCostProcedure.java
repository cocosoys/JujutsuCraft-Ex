/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class OCostProcedure
/*    */ {
/*    */   public static String execute(Entity entity) {
/* 10 */     if (entity == null)
/* 11 */       return ""; 
/* 12 */     return Component.m_237115_("jujutsu.overlay.cost").getString() + ": " + Component.m_237115_("jujutsu.overlay.cost").getString();
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OCostProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */