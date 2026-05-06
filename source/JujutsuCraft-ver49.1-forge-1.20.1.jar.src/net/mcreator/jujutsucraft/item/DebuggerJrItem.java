/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.DebuggerJrRightClickedInAirProcedure;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Rarity;
/*    */ import net.minecraft.world.item.UseAnim;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ public class DebuggerJrItem
/*    */   extends Item {
/*    */   public DebuggerJrItem() {
/* 17 */     super((new Item.Properties()).m_41487_(1).m_41497_(Rarity.EPIC));
/*    */   }
/*    */ 
/*    */   
/*    */   public UseAnim m_6164_(ItemStack itemstack) {
/* 22 */     return UseAnim.EAT;
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_6473_() {
/* 27 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 32 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 33 */     DebuggerJrRightClickedInAirProcedure.execute((Entity)entity);
/* 34 */     return ar;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\DebuggerJrItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */