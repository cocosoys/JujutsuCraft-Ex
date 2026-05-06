/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.procedures.HanamiHandItemInHandTickProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.HanamiHandMakeItemGlowProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.HanamiHandRightclickedProcedure;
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
/*    */ 
/*    */ public class HanamiHandItem
/*    */   extends Item
/*    */ {
/*    */   public HanamiHandItem() {
/* 27 */     super((new Item.Properties()).m_41487_(1).m_41497_(Rarity.COMMON));
/*    */   }
/*    */ 
/*    */   
/*    */   public UseAnim m_6164_(ItemStack itemstack) {
/* 32 */     return UseAnim.EAT;
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_6473_() {
/* 37 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public boolean m_5812_(ItemStack itemstack) {
/* 43 */     return HanamiHandMakeItemGlowProcedure.execute(itemstack);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 48 */     super.m_7373_(itemstack, level, list, flag);
/* 49 */     list.add(Component.m_237115_("item.jujutsucraft.hanami_hand.description_0"));
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 54 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 55 */     HanamiHandRightclickedProcedure.execute((LevelAccessor)world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, (ItemStack)ar.m_19095_());
/* 56 */     return ar;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 61 */     super.m_6883_(itemstack, world, entity, slot, selected);
/* 62 */     HanamiHandItemInHandTickProcedure.execute((LevelAccessor)world, entity, itemstack);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\HanamiHandItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */