/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.mcreator.jujutsucraft.procedures.CursedTechniqueEffectStartedappliedProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.CursedTechniqueOnPotionActiveTickProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.CursedTechniquePotionExpiresProcedure;
/*    */ import net.minecraft.client.gui.GuiGraphics;
/*    */ import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeMap;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.client.extensions.common.IClientMobEffectExtensions;
/*    */ 
/*    */ public class CursedTechniqueMobEffect
/*    */   extends MobEffect {
/*    */   public CursedTechniqueMobEffect() {
/* 24 */     super(MobEffectCategory.NEUTRAL, -1);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 29 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 30 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6385_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 35 */     super.m_6385_(entity, attributeMap, amplifier);
/* 36 */     CursedTechniqueEffectStartedappliedProcedure.execute((Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6742_(LivingEntity entity, int amplifier) {
/* 41 */     CursedTechniqueOnPotionActiveTickProcedure.execute((LevelAccessor)entity.m_9236_(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6386_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 46 */     super.m_6386_(entity, attributeMap, amplifier);
/* 47 */     CursedTechniquePotionExpiresProcedure.execute((LevelAccessor)entity.m_9236_(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 52 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void initializeClient(Consumer<IClientMobEffectExtensions> consumer) {
/* 57 */     consumer.accept(new IClientMobEffectExtensions()
/*    */         {
/*    */           public boolean isVisibleInInventory(MobEffectInstance effect) {
/* 60 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean renderInventoryText(MobEffectInstance instance, EffectRenderingInventoryScreen<?> screen, GuiGraphics guiGraphics, int x, int y, int blitOffset) {
/* 65 */             return false;
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean isVisibleInGui(MobEffectInstance effect) {
/* 70 */             return false;
/*    */           }
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\CursedTechniqueMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */