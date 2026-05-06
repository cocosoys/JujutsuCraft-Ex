/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class ChangeCurseEnergyProcedure
/*    */ {
/*    */   public static void execute(Entity entity, double energy_change) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     if (entity instanceof net.minecraft.world.entity.player.Player && 
/* 13 */       energy_change != 0.0D)
/* 14 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> capability.PlayerCursePowerChange += energy_change); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChangeCurseEnergyProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */