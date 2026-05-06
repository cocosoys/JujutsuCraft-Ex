/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.SwordItem;
/*    */ import net.minecraft.world.item.Tier;
/*    */ import net.minecraft.world.item.TooltipFlag;
/*    */ import net.minecraft.world.item.crafting.Ingredient;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ public class SplitSoulKatanaItem
/*    */   extends SwordItem
/*    */ {
/*    */   public SplitSoulKatanaItem() {
/* 17 */     super(new Tier() {
/*    */           public int m_6609_() {
/* 19 */             return 2831;
/*    */           }
/*    */           
/*    */           public float m_6624_() {
/* 23 */             return 4.0F;
/*    */           }
/*    */           
/*    */           public float m_6631_() {
/* 27 */             return 4.0F;
/*    */           }
/*    */           
/*    */           public int m_6604_() {
/* 31 */             return 1;
/*    */           }
/*    */           
/*    */           public int m_6601_() {
/* 35 */             return 2;
/*    */           }
/*    */           
/*    */           public Ingredient m_6282_() {
/* 39 */             return Ingredient.m_151265_();
/*    */           }
/*    */         },  3, -2.6F, new Item.Properties());
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 46 */     super.m_7373_(itemstack, level, list, flag);
/* 47 */     list.add(Component.m_237115_("item.jujutsucraft.split_soul_katana.description_0"));
/* 48 */     list.add(Component.m_237115_("item.jujutsucraft.split_soul_katana.description_1"));
/* 49 */     list.add(Component.m_237115_("item.jujutsucraft.split_soul_katana.description_2"));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\SplitSoulKatanaItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */