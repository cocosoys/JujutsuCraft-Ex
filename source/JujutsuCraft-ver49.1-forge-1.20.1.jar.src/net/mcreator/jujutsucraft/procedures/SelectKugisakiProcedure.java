/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SelectKugisakiProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 12 */     if (entity == null)
/*    */       return; 
/* 14 */     ItemStack item_a = ItemStack.f_41583_;
/* 15 */     item_a = (new ItemStack((ItemLike)JujutsucraftModItems.NAIL.get())).m_41777_();
/* 16 */     item_a.m_41764_(16);
/*    */     
/* 18 */     double _setval = 34.0D;
/* 19 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.PlayerCurseTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 24 */     SelectedProcedure.execute(world, x, y, z, entity);
/* 25 */     SelectedArmorEquipProcedure.execute(entity, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_, item_a, ItemStack.f_41583_, new ItemStack((ItemLike)JujutsucraftModItems.HAMMER.get()), ItemStack.f_41583_);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SelectKugisakiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */