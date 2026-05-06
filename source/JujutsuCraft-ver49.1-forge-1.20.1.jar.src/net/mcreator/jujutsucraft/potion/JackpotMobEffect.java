/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.procedures.JackpotEffectStartedappliedProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.JackpotOnEffectActiveTickProcedure;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeMap;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class JackpotMobEffect
/*    */   extends MobEffect {
/*    */   public JackpotMobEffect() {
/* 20 */     super(MobEffectCategory.BENEFICIAL, -6684775);
/* 21 */     m_19472_(Attributes.f_22284_, "88d6ac80-6225-397c-bd52-95f8ba78e5ea", 10.0D, AttributeModifier.Operation.ADDITION);
/* 22 */     m_19472_(Attributes.f_22285_, "7f8b1b7a-8610-3427-8703-4101ead8a02b", 5.0D, AttributeModifier.Operation.ADDITION);
/* 23 */     m_19472_(Attributes.f_22278_, "a60c03e9-c5f5-30f0-8ef9-69d8099ed034", 1.0D, AttributeModifier.Operation.ADDITION);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 28 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 29 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6385_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 34 */     super.m_6385_(entity, attributeMap, amplifier);
/* 35 */     JackpotEffectStartedappliedProcedure.execute((LevelAccessor)entity.m_9236_(), (Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6742_(LivingEntity entity, int amplifier) {
/* 40 */     JackpotOnEffectActiveTickProcedure.execute((LevelAccessor)entity.m_9236_(), (Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 45 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\JackpotMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */