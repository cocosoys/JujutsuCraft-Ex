/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class ProfessionCursedSpiritProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/*  9 */     if (entity == null) {
/*    */       return;
/*    */     }
/* 12 */     double _setval = -1.0D;
/* 13 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.PlayerProfession = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 18 */     PlayerSetProfessionProcedure.execute(entity);
/* 19 */     ProfessionDecidedProcedure.execute(entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ProfessionCursedSpiritProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */