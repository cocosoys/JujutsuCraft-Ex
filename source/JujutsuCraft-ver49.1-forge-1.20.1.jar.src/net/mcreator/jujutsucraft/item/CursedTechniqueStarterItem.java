/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.procedures.CursedTechniqueStarterRightClickedInAirProcedure;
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
/*    */ 
/*    */ public class CursedTechniqueStarterItem
/*    */   extends Item {
/*    */   public CursedTechniqueStarterItem() {
/* 21 */     super((new Item.Properties()).m_41487_(1).m_41486_().m_41497_(Rarity.RARE));
/*    */   }
/*    */ 
/*    */   
/*    */   public UseAnim m_6164_(ItemStack itemstack) {
/* 26 */     return UseAnim.EAT;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 31 */     super.m_7373_(itemstack, level, list, flag);
/* 32 */     list.add(Component.m_237115_("item.jujutsucraft.cursed_technique_starter.description_0"));
/* 33 */     list.add(Component.m_237115_("item.jujutsucraft.cursed_technique_starter.description_1"));
/* 34 */     list.add(Component.m_237115_("item.jujutsucraft.cursed_technique_starter.description_2"));
/* 35 */     list.add(Component.m_237115_("item.jujutsucraft.cursed_technique_starter.description_3"));
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 40 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 41 */     CursedTechniqueStarterRightClickedInAirProcedure.execute((LevelAccessor)world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, (ItemStack)ar.m_19095_());
/* 42 */     return ar;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\CursedTechniqueStarterItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */