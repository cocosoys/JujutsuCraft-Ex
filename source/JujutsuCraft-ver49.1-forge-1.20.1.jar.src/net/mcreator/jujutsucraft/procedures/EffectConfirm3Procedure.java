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
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class EffectConfirm3Procedure {
/*    */   public static void execute(Entity entityiterator) {
/* 17 */     if (entityiterator == null)
/*    */       return; 
/* 19 */     double x_pos = 0.0D;
/* 20 */     double y_pos = 0.0D;
/* 21 */     double z_pos = 0.0D;
/* 22 */     Entity entity_a = null;
/* 23 */     entity_a = entityiterator;
/* 24 */     entity_a.getPersistentData().m_128347_("Damage", 0.0D);
/* 25 */     if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a;
/* 26 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.INFINITY_EFFECT.get()); }
/* 27 */      if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a;
/* 28 */       _entity.m_21195_(MobEffects.f_19606_); }
/* 29 */      if (entity_a.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo")))) {
/*    */       
/* 31 */       Entity _ent = entity_a;
/* 32 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 33 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 34 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s"); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectConfirm3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */