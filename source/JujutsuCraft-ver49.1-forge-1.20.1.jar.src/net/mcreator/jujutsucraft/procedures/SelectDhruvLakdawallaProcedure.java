/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SelectDhruvLakdawallaProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 11 */     if (entity == null) {
/*    */       return;
/*    */     }
/* 14 */     double _setval = 37.0D;
/* 15 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.PlayerCurseTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 20 */     SelectedProcedure.execute(world, x, y, z, entity);
/* 21 */     SelectedArmorEquipProcedure.execute(entity, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SelectDhruvLakdawallaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */