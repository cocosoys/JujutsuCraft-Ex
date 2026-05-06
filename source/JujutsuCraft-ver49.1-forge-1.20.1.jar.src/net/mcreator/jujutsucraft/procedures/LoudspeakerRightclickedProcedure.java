/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class LoudspeakerRightclickedProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     double old_skill = 0.0D;
/* 13 */     if (entity instanceof Player) { Player _plrCldCheck1 = (Player)entity; if (!_plrCldCheck1.m_36335_().m_41519_(itemstack.m_41720_()))
/* 14 */       { StartCursedTechniqueProcedure.execute(world, x, y, z, entity); return; }  return; }  StartCursedTechniqueProcedure.execute(world, x, y, z, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LoudspeakerRightclickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */