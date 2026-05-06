/*    */ package net.mcreator.jujutsucraft.potion;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.procedures.InstantSpiritBodyofDistortedKillingEffectEffectExpiresProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.InstantSpiritBodyofDistortedKillingEffectEffectStartedappliedProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.InstantSpiritBodyofDistortedKillingEffectOnEffectActiveTickProcedure;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectCategory;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeMap;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class InstantSpiritBodyofDistortedKillingEffectMobEffect
/*    */   extends MobEffect {
/*    */   public InstantSpiritBodyofDistortedKillingEffectMobEffect() {
/* 19 */     super(MobEffectCategory.BENEFICIAL, -3355444);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ItemStack> getCurativeItems() {
/* 24 */     ArrayList<ItemStack> cures = new ArrayList<>();
/* 25 */     return cures;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6385_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 30 */     super.m_6385_(entity, attributeMap, amplifier);
/* 31 */     InstantSpiritBodyofDistortedKillingEffectEffectStartedappliedProcedure.execute((LevelAccessor)entity.m_9236_(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, amplifier);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6742_(LivingEntity entity, int amplifier) {
/* 36 */     InstantSpiritBodyofDistortedKillingEffectOnEffectActiveTickProcedure.execute((LevelAccessor)entity.m_9236_(), (Entity)entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6386_(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
/* 41 */     super.m_6386_(entity, attributeMap, amplifier);
/* 42 */     InstantSpiritBodyofDistortedKillingEffectEffectExpiresProcedure.execute((LevelAccessor)entity.m_9236_(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, amplifier);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6584_(int duration, int amplifier) {
/* 47 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\potion\InstantSpiritBodyofDistortedKillingEffectMobEffect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */