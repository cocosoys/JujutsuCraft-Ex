/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ public class GavelRightclickedProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 12 */     if (entity == null)
/*    */       return; 
/* 14 */     ItemStack item_mainHand = ItemStack.f_41583_;
/* 15 */     ItemStack item_offHand = ItemStack.f_41583_;
/* 16 */     ItemStack item_target = ItemStack.f_41583_;
/* 17 */     double ticks = 0.0D;
/* 18 */     double cnt1 = 0.0D;
/* 19 */     double skill = 0.0D;
/* 20 */     double CT2 = 0.0D;
/* 21 */     double CT1 = 0.0D;
/* 22 */     CT1 = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique;
/* 23 */     CT2 = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2;
/* 24 */     if (entity instanceof net.mcreator.jujutsucraft.entity.HigurumaHiromiEntity || CT1 == 27.0D || CT2 == 27.0D)
/* 25 */       GavelRightClicked2Procedure.execute(world, x, y, z, entity); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GavelRightclickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */