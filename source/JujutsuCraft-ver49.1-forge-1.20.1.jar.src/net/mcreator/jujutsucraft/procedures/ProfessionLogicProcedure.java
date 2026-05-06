/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class ProfessionLogicProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return false; 
/* 11 */     double CT1 = 0.0D;
/* 12 */     double CT2 = 0.0D;
/* 13 */     CT1 = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique;
/* 14 */     CT2 = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2;
/* 15 */     if (CT1 == -1.0D || CT2 == -1.0D) {
/* 16 */       return false;
/*    */     }
/* 18 */     if (CT1 == 29.0D || CT2 == 29.0D) {
/* 19 */       return false;
/*    */     }
/* 21 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ProfessionLogicProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */