/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.procedures.SupremeMartialSolutionRightClickedInAirProcedure;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.SwordItem;
/*    */ import net.minecraft.world.item.Tier;
/*    */ import net.minecraft.world.item.TooltipFlag;
/*    */ import net.minecraft.world.item.crafting.Ingredient;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SupremeMartialSolutionItem
/*    */   extends SwordItem {
/*    */   public SupremeMartialSolutionItem() {
/* 22 */     super(new Tier() {
/*    */           public int m_6609_() {
/* 24 */             return 2831;
/*    */           }
/*    */           
/*    */           public float m_6624_() {
/* 28 */             return 4.0F;
/*    */           }
/*    */           
/*    */           public float m_6631_() {
/* 32 */             return -1.0F;
/*    */           }
/*    */           
/*    */           public int m_6604_() {
/* 36 */             return 1;
/*    */           }
/*    */           
/*    */           public int m_6601_() {
/* 40 */             return 2;
/*    */           }
/*    */           
/*    */           public Ingredient m_6282_() {
/* 44 */             return Ingredient.m_151265_();
/*    */           }
/*    */         },  3, -2.2F, new Item.Properties());
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 51 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 52 */     SupremeMartialSolutionRightClickedInAirProcedure.execute((LevelAccessor)world, (Entity)entity);
/* 53 */     return ar;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 58 */     super.m_7373_(itemstack, level, list, flag);
/* 59 */     list.add(Component.m_237115_("item.jujutsucraft.supreme_martial_solution.description_0"));
/* 60 */     list.add(Component.m_237115_("item.jujutsucraft.supreme_martial_solution.description_1"));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\SupremeMartialSolutionItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */