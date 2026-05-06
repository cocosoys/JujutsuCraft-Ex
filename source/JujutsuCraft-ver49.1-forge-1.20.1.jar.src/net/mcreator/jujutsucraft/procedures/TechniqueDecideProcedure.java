/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class TechniqueDecideProcedure
/*    */ {
/*    */   private static final double STAR_RAGE_BASE_COST_INCREASE = 10.0D;
/*    */   private static final double STAR_RAGE_AMPLIFIER_COST_MULTIPLIER = 9.0D;
/*    */   private static final double SUKUNA_COST_MULTIPLIER = 0.5D;
/*    */   private static final double SIX_EYES_COST_REDUCTION_BASE = 0.1D;
/*    */   
/*    */   public static void execute(Entity entity, boolean passive, boolean physical, double cost, double playerCT, double playerSelect, String name) {
/* 19 */     if (entity == null || name == null) {
/*    */       return;
/*    */     }
/*    */     
/* 23 */     double finalCost = cost;
/*    */     
/* 25 */     JujutsucraftModVariables.PlayerVariables playerVars = (JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/*    */     
/* 27 */     LivingEntity livingEntity = null;
/* 28 */     if (entity instanceof LivingEntity) {
/* 29 */       livingEntity = (LivingEntity)entity;
/*    */     }
/*    */     
/* 32 */     if (livingEntity != null && livingEntity.m_21023_((MobEffect)JujutsucraftModMobEffects.STAR_RAGE.get()) && playerVars.PhysicalAttack && (
/* 33 */       !livingEntity.m_21023_((MobEffect)JujutsucraftModMobEffects.DOMAIN_EXPANSION.get()) || entity.getPersistentData().m_128471_("Failed"))) {
/* 34 */       int starRageAmplifier = livingEntity.m_21124_((MobEffect)JujutsucraftModMobEffects.STAR_RAGE.get()).m_19564_();
/* 35 */       finalCost = Math.round(finalCost + 10.0D + 9.0D * (starRageAmplifier + 1));
/*    */     } 
/*    */ 
/*    */     
/* 39 */     if (livingEntity != null && livingEntity.m_21023_((MobEffect)JujutsucraftModMobEffects.SUKUNA_EFFECT.get())) {
/* 40 */       finalCost = Math.round(finalCost * 0.5D);
/*    */     }
/*    */     
/* 43 */     if (livingEntity != null && livingEntity.m_21023_((MobEffect)JujutsucraftModMobEffects.SIX_EYES.get())) {
/* 44 */       int sixEyesAmplifier = livingEntity.m_21124_((MobEffect)JujutsucraftModMobEffects.SIX_EYES.get()).m_19564_();
/* 45 */       finalCost = Math.round(finalCost * Math.pow(0.1D, (sixEyesAmplifier + 1)));
/*    */     } 
/*    */     
/* 48 */     if (livingEntity != null && livingEntity.m_21205_().m_41720_() == JujutsucraftModItems.LOUDSPEAKER.get() && 
/* 49 */       !livingEntity.m_21205_().m_41784_().m_128471_("Used")) {
/* 50 */       finalCost = 0.0D;
/*    */     }
/*    */     
/* 53 */     playerVars.PlayerSelectCurseTechnique = playerSelect;
/* 54 */     playerVars.PlayerSelectCurseTechniqueCost = finalCost;
/* 55 */     playerVars.PlayerSelectCurseTechniqueCostOrgin = cost;
/* 56 */     playerVars.PhysicalAttack = physical;
/* 57 */     playerVars.PassiveTechnique = passive;
/* 58 */     playerVars.noChangeTechnique = false;
/* 59 */     playerVars.PlayerSelectCurseTechniqueName = name;
/* 60 */     playerVars.OverlayCost = Component.m_237115_("jujutsu.overlay.cost").getString();
/* 61 */     playerVars.OverlayCursePower = Component.m_237115_("jujutsu.overlay.curse_power").getString();
/* 62 */     playerVars.syncPlayerVariables(entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueDecideProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */