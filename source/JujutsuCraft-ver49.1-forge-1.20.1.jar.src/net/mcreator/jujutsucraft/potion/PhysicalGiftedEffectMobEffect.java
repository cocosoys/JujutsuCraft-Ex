/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.mcreator.jujutsucraft.procedures.PhysicalGiftedEffectOnEffectActiveTickProcedure;
/*    */ import net.minecraft.client.gui.GuiGraphics;
/*    */ import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.client.extensions.common.IClientMobEffectExtensions;
/*    */ import net.minecraftforge.common.ForgeMod;
/*    */ 
/*    */ public class PhysicalGiftedEffectMobEffect extends MobEffect {
/*    */   public PhysicalGiftedEffectMobEffect() {
/* 23 */     super(MobEffectCategory.BENEFICIAL, -1);
/* 24 */     m_19472_((Attribute)ForgeMod.STEP_HEIGHT_ADDITION.get(), "d34e81b1-9f9a-3b12-b688-a8fa20ee3502", 0.25D, AttributeModifier.Operation.ADDITION);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 29 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 30 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6742_(LivingEntity entity, int amplifier) {
/* 35 */     PhysicalGiftedEffectOnEffectActiveTickProcedure.execute((LevelAccessor)entity.m_9236_(), (Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 40 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void initializeClient(Consumer<IClientMobEffectExtensions> consumer) {
/* 45 */     consumer.accept(new IClientMobEffectExtensions()
/*    */         {
/*    */           public boolean isVisibleInInventory(MobEffectInstance effect) {
/* 48 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean renderInventoryText(MobEffectInstance instance, EffectRenderingInventoryScreen<?> screen, GuiGraphics guiGraphics, int x, int y, int blitOffset) {
/* 53 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean isVisibleInGui(MobEffectInstance effect) {
/* 58 */             return false;
/*    */           }
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\PhysicalGiftedEffectMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */