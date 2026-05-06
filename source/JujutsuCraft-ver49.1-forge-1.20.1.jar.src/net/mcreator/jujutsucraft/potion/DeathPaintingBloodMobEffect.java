/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.procedures.DeathPaintingBloodEffectExpiresProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.DeathPaintingBloodEffectStartedappliedProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.DeathPaintingBloodOnEffectActiveTickProcedure;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeMap;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Items;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class DeathPaintingBloodMobEffect extends MobEffect {
/*    */   public DeathPaintingBloodMobEffect() {
/* 20 */     super(MobEffectCategory.HARMFUL, -10092544);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 25 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 26 */     cures.add(new ItemStack((ItemLike)Items.f_42455_));
/* 27 */     cures.add(new ItemStack((ItemLike)Items.f_42747_));
/* 28 */     cures.add(new ItemStack((ItemLike)Items.f_42787_));
/* 29 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6385_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 34 */     super.m_6385_(entity, attributeMap, amplifier);
/* 35 */     DeathPaintingBloodEffectStartedappliedProcedure.execute((LevelAccessor)entity.m_9236_(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, amplifier);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6742_(LivingEntity entity, int amplifier) {
/* 40 */     DeathPaintingBloodOnEffectActiveTickProcedure.execute((LevelAccessor)entity.m_9236_(), (Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6386_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 45 */     super.m_6386_(entity, attributeMap, amplifier);
/* 46 */     DeathPaintingBloodEffectExpiresProcedure.execute((Entity)entity, amplifier);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 51 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\DeathPaintingBloodMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */