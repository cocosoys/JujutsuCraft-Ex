/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LogicAttackDomainProcedure
/*    */ {
/*    */   public static boolean execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/*    */     LivingEntity target;
/* 27 */     if (entity == null || entityiterator == null) {
/* 28 */       return false;
/*    */     }
/* 30 */     if (entityiterator instanceof LivingEntity) { target = (LivingEntity)entityiterator; }
/* 31 */     else { return false; }
/*    */     
/* 33 */     if (target instanceof Player) { Player p = (Player)target;
/* 34 */       if ((p.m_150110_()).f_35937_ || p.m_5833_()) return false;  }
/*    */     
/* 36 */     if (target instanceof net.mcreator.jujutsucraft.entity.DomainExpansionEntityEntity) return false;
/*    */     
/* 38 */     boolean isZeroCursePower = false;
/* 39 */     if (target instanceof Player) { Player pTarget = (Player)target;
/* 40 */       isZeroCursePower = (((JujutsucraftModVariables.PlayerVariables)pTarget.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePowerFormer == 0.0D); }
/*    */     else
/* 42 */     { isZeroCursePower = target.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:no_curse_power"))); }
/*    */ 
/*    */     
/* 45 */     if (isZeroCursePower) {
/* 46 */       LivingEntity livingEntity = (LivingEntity)entity; MobEffectInstance domainEffect = (entity instanceof LivingEntity) ? livingEntity.m_21124_((MobEffect)JujutsucraftModMobEffects.DOMAIN_EXPANSION.get()) : null;
/* 47 */       if (domainEffect == null || domainEffect.m_19564_() == 0) return false;
/*    */     
/*    */     } 
/* 50 */     if (target.m_21023_((MobEffect)JujutsucraftModMobEffects.DOMAIN_EXPANSION.get()) || target.getPersistentData().m_128459_("select") != 0.0D) return false;
/*    */     
/* 52 */     LivingEntity le = (LivingEntity)entity; MobEffectInstance attackerDomain = (entity instanceof LivingEntity) ? le.m_21124_((MobEffect)JujutsucraftModMobEffects.DOMAIN_EXPANSION.get()) : null;
/* 53 */     if (target.m_21023_((MobEffect)JujutsucraftModMobEffects.SIMPLE_DOMAIN.get()) && LogicSimpleDomainProcedure.execute() && attackerDomain != null && attackerDomain.m_19564_() >= 0) {
/* 54 */       return false;
/*    */     }
/* 56 */     if (!target.m_21023_((MobEffect)JujutsucraftModMobEffects.NEUTRALIZATION.get())) return false;
/*    */     
/* 58 */     if (entity.getPersistentData().m_128471_("Failed") || entity.getPersistentData().m_128471_("Cover")) return false; 
/* 59 */     if (entity.getPersistentData().m_128471_("onlyLiving") && target.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:not_living")))) return false;
/*    */     
/* 61 */     double friendNum = entity.getPersistentData().m_128459_("friend_num");
/* 62 */     if (friendNum != 0.0D && friendNum == target.getPersistentData().m_128459_("friend_num")) return false;
/*    */     
/* 64 */     double myRanged = entity.getPersistentData().m_128459_("NameRanged_ranged");
/* 65 */     double myName = entity.getPersistentData().m_128459_("NameRanged");
/* 66 */     double targetName = target.getPersistentData().m_128459_("NameRanged");
/* 67 */     double targetRanged = target.getPersistentData().m_128459_("NameRanged_ranged");
/*    */     
/* 69 */     if (myRanged != 0.0D && (myRanged == targetName || myRanged == targetRanged)) return false; 
/* 70 */     if (myName != 0.0D && (myName == targetName || myName == targetRanged)) return false;
/*    */     
/* 72 */     ItemStack helmet = target.m_6844_(EquipmentSlot.HEAD);
/* 73 */     if (helmet.m_41720_() == JujutsucraftModItems.MAHORAGA_WHEEL_HELMET.get() || helmet.m_41720_() == JujutsucraftModItems.MAHORAGA_BODY_HELMET.get()) {
/* 74 */       boolean isMahoraga = false;
/* 75 */       if (target instanceof Player) { Player pTarget = (Player)target;
/* 76 */         JujutsucraftModVariables.PlayerVariables pVars = (JujutsucraftModVariables.PlayerVariables)pTarget.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/* 77 */         isMahoraga = (pVars.PlayerCurseTechnique == 16.0D || pVars.PlayerCurseTechnique2 == 16.0D); }
/*    */       else
/* 79 */       { isMahoraga = target instanceof net.mcreator.jujutsucraft.entity.EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity; }
/*    */ 
/*    */       
/* 82 */       if (isMahoraga && helmet.m_41784_().m_128459_("domain" + Math.round(entity.getPersistentData().m_128459_("skill_domain"))) >= 100.0D) {
/* 83 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 87 */     if (entity instanceof net.mcreator.jujutsucraft.entity.OkkotsuYutaCullingGameEntity) {
/* 88 */       boolean old_domainAttack = entity.getPersistentData().m_128471_("DomainAttack");
/* 89 */       entity.getPersistentData().m_128379_("DomainAttack", false);
/* 90 */       boolean canAttack = LogicAttackProcedure.execute(world, entity, entityiterator);
/* 91 */       entity.getPersistentData().m_128379_("DomainAttack", old_domainAttack);
/* 92 */       if (!canAttack) return false;
/*    */     
/*    */     } 
/* 95 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicAttackDomainProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */