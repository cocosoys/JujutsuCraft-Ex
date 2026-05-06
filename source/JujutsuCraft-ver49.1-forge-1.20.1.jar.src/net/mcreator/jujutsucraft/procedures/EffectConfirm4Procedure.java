/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class EffectConfirm4Procedure {
/*    */   public static void execute(Entity entityiterator) {
/* 11 */     if (entityiterator == null)
/*    */       return; 
/* 13 */     double x_pos = 0.0D;
/* 14 */     double y_pos = 0.0D;
/* 15 */     double z_pos = 0.0D;
/* 16 */     Entity entity_a = null;
/* 17 */     entity_a = entityiterator;
/* 18 */     if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a;
/* 19 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.INFINITY_EFFECT.get()); }
/* 20 */      if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a;
/* 21 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.COMEDIAN.get()); }
/* 22 */      if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a;
/* 23 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.STAR_RAGE.get()); }
/* 24 */      if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a;
/* 25 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT.get()); }
/* 26 */      if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a;
/* 27 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT.get()); }
/* 28 */      if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a;
/* 29 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE.get()); }
/* 30 */      if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a;
/* 31 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD.get()); }
/* 32 */      entity_a.getPersistentData().m_128347_("Damage", 0.0D);
/* 33 */     if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a; if (!_entity.m_9236_().m_5776_())
/* 34 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.UNSTABLE.get(), 40, 0, false, false));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectConfirm4Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */