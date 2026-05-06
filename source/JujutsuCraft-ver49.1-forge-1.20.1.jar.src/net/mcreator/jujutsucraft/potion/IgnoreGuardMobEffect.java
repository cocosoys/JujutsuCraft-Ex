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
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraftforge.client.extensions.common.IClientMobEffectExtensions;
/*    */ 
/*    */ public class IgnoreGuardMobEffect
/*    */   extends MobEffect
/*    */ {
/*    */   public IgnoreGuardMobEffect() {
/* 20 */     super(MobEffectCategory.HARMFUL, -1);
/* 21 */     m_19472_(Attributes.f_22284_, "fb2c5324-e908-36d9-a038-55e3fa9b1d9e", -1.0D, AttributeModifier.Operation.MULTIPLY_TOTAL);
/* 22 */     m_19472_(Attributes.f_22285_, "7ed73ed7-63a2-3a0e-adcf-6e804100104c", -1.0D, AttributeModifier.Operation.MULTIPLY_TOTAL);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 27 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 28 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 33 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void initializeClient(Consumer<IClientMobEffectExtensions> consumer) {
/* 38 */     consumer.accept(new IClientMobEffectExtensions()
/*    */         {
/*    */           public boolean isVisibleInInventory(MobEffectInstance effect) {
/* 41 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean renderInventoryText(MobEffectInstance instance, EffectRenderingInventoryScreen<?> screen, GuiGraphics guiGraphics, int x, int y, int blitOffset) {
/* 46 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean isVisibleInGui(MobEffectInstance effect) {
/* 51 */             return false;
/*    */           }
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\IgnoreGuardMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */