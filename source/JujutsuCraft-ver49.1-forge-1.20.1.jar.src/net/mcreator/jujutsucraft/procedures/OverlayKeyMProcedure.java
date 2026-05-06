/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.client.KeyMapping;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class OverlayKeyMProcedure
/*    */ {
/*    */   public static String execute(Entity entity) {
/* 10 */     if (entity == null)
/* 11 */       return ""; 
/* 12 */     String keyName = "";
/* 13 */     if (entity instanceof net.minecraft.world.entity.player.Player) {
/* 14 */       for (KeyMapping key : (Minecraft.m_91087_()).f_91066_.f_92059_) {
/* 15 */         if (key.m_90860_().equals("key.jujutsucraft.key_reverse_cursed_technique")) {
/* 16 */           keyName = key.m_90863_().getString();
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 21 */     return keyName;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OverlayKeyMProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */