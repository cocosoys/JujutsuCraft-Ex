/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.client.gui.GuiGraphics;
/*    */ import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraftforge.client.extensions.common.IClientMobEffectExtensions;
/*    */ 
/*    */ public class NeutralizationMobEffect
/*    */   extends MobEffect
/*    */ {
/*    */   public NeutralizationMobEffect() {
/* 18 */     super(MobEffectCategory.NEUTRAL, -103);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 23 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 24 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 29 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void initializeClient(Consumer<IClientMobEffectExtensions> consumer) {
/* 34 */     consumer.accept(new IClientMobEffectExtensions()
/*    */         {
/*    */           public boolean isVisibleInInventory(MobEffectInstance effect) {
/* 37 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean renderInventoryText(MobEffectInstance instance, EffectRenderingInventoryScreen<?> screen, GuiGraphics guiGraphics, int x, int y, int blitOffset) {
/* 42 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean isVisibleInGui(MobEffectInstance effect) {
/* 47 */             return false;
/*    */           }
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\NeutralizationMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */