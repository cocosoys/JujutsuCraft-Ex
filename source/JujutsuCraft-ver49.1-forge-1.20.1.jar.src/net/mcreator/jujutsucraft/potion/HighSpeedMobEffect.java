/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.mcreator.jujutsucraft.procedures.HighSpeedOnEffectActiveTickProcedure;
/*    */ import net.minecraft.client.gui.GuiGraphics;
/*    */ import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.client.extensions.common.IClientMobEffectExtensions;
/*    */ 
/*    */ public class HighSpeedMobEffect
/*    */   extends MobEffect {
/*    */   public HighSpeedMobEffect() {
/* 21 */     super(MobEffectCategory.NEUTRAL, -1);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 26 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 27 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6742_(LivingEntity entity, int amplifier) {
/* 32 */     HighSpeedOnEffectActiveTickProcedure.execute((LevelAccessor)entity.m_9236_(), (Entity)entity, amplifier);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 37 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void initializeClient(Consumer<IClientMobEffectExtensions> consumer) {
/* 42 */     consumer.accept(new IClientMobEffectExtensions()
/*    */         {
/*    */           public boolean isVisibleInInventory(MobEffectInstance effect) {
/* 45 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean renderInventoryText(MobEffectInstance instance, EffectRenderingInventoryScreen<?> screen, GuiGraphics guiGraphics, int x, int y, int blitOffset) {
/* 50 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean isVisibleInGui(MobEffectInstance effect) {
/* 55 */             return false;
/*    */           }
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\HighSpeedMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */