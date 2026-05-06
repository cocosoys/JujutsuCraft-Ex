/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ 
/*    */ public class DeepConcentrationMobEffect
/*    */   extends MobEffect
/*    */ {
/*    */   public DeepConcentrationMobEffect() {
/* 13 */     super(MobEffectCategory.BENEFICIAL, -3355393);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 18 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 19 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 24 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\DeepConcentrationMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */