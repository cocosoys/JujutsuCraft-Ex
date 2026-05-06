/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class OCoolTimeSelectingProcedure
/*    */ {
/*    */   public static String execute(Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return ""; 
/* 11 */     double t1 = 0.0D; return 
/* 12 */       ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PhysicalAttack ? OCoolTimeCombatProcedure.execute(entity) : OCoolTimeProcedure.execute(entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OCoolTimeSelectingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */