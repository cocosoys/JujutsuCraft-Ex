/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class ActiveTickConditionProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/* 10 */     if (entity == null)
/* 11 */       return false; 
/* 12 */     if (entity.getPersistentData().m_128459_("skill") <= -999.0D) {
/* 13 */       return false;
/*    */     }
/* 15 */     if (entity instanceof net.minecraft.world.entity.player.Player) {
/* 16 */       return ((Boolean)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).map(variables -> Boolean.valueOf((variables.PlayerCursePower + variables.PlayerCursePowerChange > 0.0D))).orElse(Boolean.valueOf(false))).booleanValue();
/*    */     }
/* 18 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ActiveTickConditionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */