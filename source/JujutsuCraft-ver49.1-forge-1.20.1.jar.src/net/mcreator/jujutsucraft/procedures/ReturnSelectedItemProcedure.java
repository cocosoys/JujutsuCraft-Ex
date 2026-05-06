/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ 
/*    */ public class ReturnSelectedItemProcedure {
/*    */   public static ItemStack execute(ItemStack item) {
/*  7 */     ItemStack itemstack_1 = ItemStack.f_41583_;
/*  8 */     itemstack_1 = item.m_41777_();
/*  9 */     if (itemstack_1.m_41720_() != ItemStack.f_41583_.m_41720_()) {
/* 10 */       itemstack_1.m_41784_().m_128379_("DistributionItem", true);
/*    */     }
/* 12 */     return itemstack_1;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReturnSelectedItemProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */