/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.CursedSpiritBallFoodEatenProcedure;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Rarity;
/*    */ import net.minecraft.world.item.UseAnim;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedSpiritBallItem extends Item {
/*    */   public CursedSpiritBallItem() {
/* 17 */     super((new Item.Properties()).m_41487_(64).m_41486_().m_41497_(Rarity.COMMON));
/*    */   }
/*    */ 
/*    */   
/*    */   public UseAnim m_6164_(ItemStack itemstack) {
/* 22 */     return UseAnim.EAT;
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 27 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 28 */     CursedSpiritBallFoodEatenProcedure.execute((LevelAccessor)world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, (ItemStack)ar.m_19095_());
/* 29 */     return ar;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\CursedSpiritBallItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */