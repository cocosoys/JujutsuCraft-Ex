/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class CancelCursedTechniqueEffectStartedappliedProcedure {
/*    */   public static void execute(Entity entity) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     double skill_keep = 0.0D;
/* 19 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 20 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.INFINITY_EFFECT.get()); }
/* 21 */      if (entity.m_6084_() && 
/* 22 */       entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))) && !entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:no_cursed_technique")))) {
/*    */       
/* 24 */       Entity _ent = entity;
/* 25 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 26 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 27 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s"); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CancelCursedTechniqueEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */