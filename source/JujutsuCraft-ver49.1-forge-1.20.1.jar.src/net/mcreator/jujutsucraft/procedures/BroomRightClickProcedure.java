/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class BroomRightClickProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
/* 12 */     if (entity == null)
/*    */       return; 
/* 14 */     double size = 0.0D;
/* 15 */     double x_pos = 0.0D;
/* 16 */     double y_pos = 0.0D;
/* 17 */     double z_pos = 0.0D;
/* 18 */     double NUM1 = 0.0D;
/* 19 */     x_pos = x;
/* 20 */     y_pos = y;
/* 21 */     z_pos = z;
/* 22 */     if (itemstack.m_41720_() == JujutsucraftModItems.BROOM.get()) {
/* 23 */       SummonBroomProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 24 */       if (entity instanceof Player) { Player _player = (Player)entity;
/* 25 */         _player.m_36335_().m_41524_(itemstack.m_41720_(), 3); }
/* 26 */        itemstack.m_41774_(1);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BroomRightClickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */