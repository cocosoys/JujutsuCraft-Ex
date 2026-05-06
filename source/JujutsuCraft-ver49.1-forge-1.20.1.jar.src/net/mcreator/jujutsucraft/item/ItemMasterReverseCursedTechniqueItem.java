/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.procedures.MasterSkillsProcedure;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Rarity;
/*    */ import net.minecraft.world.item.TooltipFlag;
/*    */ import net.minecraft.world.item.UseAnim;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ 
/*    */ public class ItemMasterReverseCursedTechniqueItem
/*    */   extends Item
/*    */ {
/*    */   public ItemMasterReverseCursedTechniqueItem() {
/* 24 */     super((new Item.Properties()).m_41487_(1).m_41486_().m_41497_(Rarity.EPIC));
/*    */   }
/*    */ 
/*    */   
/*    */   public UseAnim m_6164_(ItemStack itemstack) {
/* 29 */     return UseAnim.EAT;
/*    */   }
/*    */ 
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public boolean m_5812_(ItemStack itemstack) {
/* 35 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 40 */     super.m_7373_(itemstack, level, list, flag);
/* 41 */     list.add(Component.m_237115_("item.jujutsucraft.item_master_reverse_cursed_technique.description_0"));
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 46 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 47 */     MasterSkillsProcedure.execute((LevelAccessor)world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, (ItemStack)ar.m_19095_());
/* 48 */     return ar;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\ItemMasterReverseCursedTechniqueItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */