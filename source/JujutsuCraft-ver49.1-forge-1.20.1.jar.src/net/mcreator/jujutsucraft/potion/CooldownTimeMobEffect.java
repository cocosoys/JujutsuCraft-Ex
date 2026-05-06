/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.CooldownTimeEffectExpiresProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.CooldownTimeEffectStartedappliedProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.CooldownTimeOnEffectActiveTickProcedure;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeMap;
/*    */ 
/*    */ public class CooldownTimeMobEffect
/*    */   extends MobEffect {
/*    */   public CooldownTimeMobEffect() {
/* 15 */     super(MobEffectCategory.HARMFUL, -1);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6385_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 20 */     super.m_6385_(entity, attributeMap, amplifier);
/* 21 */     CooldownTimeEffectStartedappliedProcedure.execute((Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6742_(LivingEntity entity, int amplifier) {
/* 26 */     CooldownTimeOnEffectActiveTickProcedure.execute();
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6386_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 31 */     super.m_6386_(entity, attributeMap, amplifier);
/* 32 */     CooldownTimeEffectExpiresProcedure.execute((Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 37 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\CooldownTimeMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */