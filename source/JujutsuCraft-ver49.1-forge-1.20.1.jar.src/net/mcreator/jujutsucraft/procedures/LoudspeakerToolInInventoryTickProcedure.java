/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.util.RandomSource;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class LoudspeakerToolInInventoryTickProcedure {
/*    */   public static void execute(LevelAccessor world, ItemStack itemstack) {
/*  9 */     if (itemstack.m_41784_().m_128471_("Used")) {
/*    */       
/* 11 */       ItemStack _ist = itemstack;
/* 12 */       if (_ist.m_220157_(1, RandomSource.m_216327_(), null)) {
/* 13 */         _ist.m_41774_(1);
/* 14 */         _ist.m_41721_(0);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LoudspeakerToolInInventoryTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */