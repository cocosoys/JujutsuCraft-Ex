/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.core.Direction;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class HumanStockRightClickedInAirProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity, ItemStack itemstack) {
/* 14 */     if (direction == null || entity == null)
/*    */       return; 
/* 16 */     double size = 0.0D;
/* 17 */     double x_pos = 0.0D;
/* 18 */     double y_pos = 0.0D;
/* 19 */     double z_pos = 0.0D;
/* 20 */     double NUM1 = 0.0D;
/* 21 */     if (LogicStartPassiveProcedure.execute(entity)) {
/* 22 */       x_pos = x + direction.m_122429_();
/* 23 */       y_pos = y + direction.m_122430_();
/* 24 */       z_pos = z + direction.m_122431_();
/* 25 */       if (itemstack.m_41720_() == JujutsucraftModItems.HUMAN_STOCK.get() || itemstack.m_41720_() == JujutsucraftModItems.HUMAN_STOCK_CAR.get()) {
/* 26 */         if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 15.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 27 */           .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 15.0D) {
/* 28 */           SummonHumansProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 29 */           if (entity instanceof Player) { Player _player = (Player)entity;
/* 30 */             _player.m_36335_().m_41524_(itemstack.m_41720_(), 3); }
/* 31 */            itemstack.m_41774_(1);
/*    */         } 
/* 33 */       } else if (itemstack.m_41720_() == JujutsucraftModItems.ITEM_DOLL.get() && (
/* 34 */         ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 33.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 35 */         .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 33.0D)) {
/* 36 */         SummonDollsProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 37 */         if (entity instanceof Player) { Player _player = (Player)entity;
/* 38 */           _player.m_36335_().m_41524_(itemstack.m_41720_(), 3); }
/* 39 */          itemstack.m_41774_(1);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HumanStockRightClickedInAirProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */