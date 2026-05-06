/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Items;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ 
/*    */ public class FatigueMobEffect
/*    */   extends MobEffect {
/*    */   public FatigueMobEffect() {
/* 14 */     super(MobEffectCategory.HARMFUL, -16777216);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 19 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 20 */     cures.add(new ItemStack((ItemLike)Items.f_42455_));
/* 21 */     cures.add(new ItemStack((ItemLike)Items.f_42747_));
/* 22 */     cures.add(new ItemStack((ItemLike)Items.f_42787_));
/* 23 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 28 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\FatigueMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */