/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.StunEffectExpiresProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.StunEffectStartedappliedProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.StunOnEffectActiveTickProcedure;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeMap;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.common.ForgeMod;
/*    */ 
/*    */ public class StunMobEffect extends MobEffect {
/*    */   public StunMobEffect() {
/* 19 */     super(MobEffectCategory.HARMFUL, -1);
/* 20 */     m_19472_(Attributes.f_22284_, "3e398def-7610-3c50-ba1a-0364c03e9168", -0.1D, AttributeModifier.Operation.MULTIPLY_TOTAL);
/* 21 */     m_19472_(Attributes.f_22285_, "19b96e1d-5b1c-30a3-b036-ec2f1e71600c", -0.1D, AttributeModifier.Operation.MULTIPLY_TOTAL);
/* 22 */     m_19472_(Attributes.f_22281_, "9c4ad7d7-4d9e-3c1e-9b9e-d55bd472a000", -0.1D, AttributeModifier.Operation.MULTIPLY_TOTAL);
/* 23 */     m_19472_((Attribute)ForgeMod.BLOCK_REACH.get(), "470877c3-4f65-3ac2-8472-29fb02d1c9f2", -0.5D, AttributeModifier.Operation.MULTIPLY_BASE);
/* 24 */     m_19472_(Attributes.f_22279_, "8f387506-5f3d-3ddd-96b9-2b08658abca4", -1.0D, AttributeModifier.Operation.MULTIPLY_TOTAL);
/* 25 */     m_19472_((Attribute)ForgeMod.SWIM_SPEED.get(), "31c5a5cd-e7fd-308f-8c33-19b78cc1b30b", -1.0D, AttributeModifier.Operation.MULTIPLY_TOTAL);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6385_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 30 */     super.m_6385_(entity, attributeMap, amplifier);
/* 31 */     StunEffectStartedappliedProcedure.execute((LevelAccessor)entity.m_9236_(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, amplifier);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6742_(LivingEntity entity, int amplifier) {
/* 36 */     StunOnEffectActiveTickProcedure.execute((LevelAccessor)entity.m_9236_(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6386_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 41 */     super.m_6386_(entity, attributeMap, amplifier);
/* 42 */     StunEffectExpiresProcedure.execute((LevelAccessor)entity.m_9236_(), (Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 47 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\StunMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */