/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.CopiedCursedTechniqueRightclickedProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.SwordOkkotsuYutaToolInInventoryTickProcedure;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Rarity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CopiedCursedTechniqueItem
/*    */   extends Item {
/*    */   public CopiedCursedTechniqueItem() {
/* 18 */     super((new Item.Properties()).m_41487_(10).m_41486_().m_41497_(Rarity.RARE));
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 23 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 24 */     CopiedCursedTechniqueRightclickedProcedure.execute((LevelAccessor)world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, (ItemStack)ar.m_19095_());
/* 25 */     return ar;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 30 */     super.m_6883_(itemstack, world, entity, slot, selected);
/* 31 */     SwordOkkotsuYutaToolInInventoryTickProcedure.execute((LevelAccessor)world, entity, itemstack);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\CopiedCursedTechniqueItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */