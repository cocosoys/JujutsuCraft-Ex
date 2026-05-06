/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ 
/*    */ public class OverlayHaveCursedTechniqueProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/* 10 */     if (entity == null)
/* 11 */       return false; 
/* 12 */     if (!OverlayHaveTechniqueProcedure.execute(entity)) {
/* 13 */       return false;
/*    */     }
/* 15 */     if (entity instanceof Player) {
/* 16 */       Player player = (Player)entity;
/* 17 */       JujutsucraftModVariables.PlayerVariables playerVars = (JujutsucraftModVariables.PlayerVariables)player.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/* 18 */       if (playerVars.PlayerCurseTechnique != -1.0D) {
/* 19 */         return true;
/*    */       }
/* 21 */       return false;
/*    */     } 
/* 23 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OverlayHaveCursedTechniqueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */