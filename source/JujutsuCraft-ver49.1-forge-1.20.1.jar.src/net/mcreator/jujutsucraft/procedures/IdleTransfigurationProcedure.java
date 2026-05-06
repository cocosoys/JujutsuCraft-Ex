/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.commands.arguments.EntityAnchorArgument;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class IdleTransfigurationProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 28 */     if (entity == null)
/*    */       return; 
/* 30 */     Entity target_entity = null;
/* 31 */     double distance = 0.0D;
/* 32 */     double range = 0.0D;
/* 33 */     double x_pos = 0.0D;
/* 34 */     double pitch = 0.0D;
/* 35 */     double y_pos = 0.0D;
/* 36 */     double z_pos = 0.0D;
/* 37 */     double yaw = 0.0D;
/* 38 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 39 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 40 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/* 41 */      if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 42 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 2, 3, false, false));  }
/* 43 */      Mob _mobEnt = (Mob)entity; LivingEntity livingEntity = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/* 44 */     if (livingEntity instanceof LivingEntity) {
/* 45 */       entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(livingEntity.m_20185_(), livingEntity.m_20186_() + livingEntity.m_20206_() * 0.75D, livingEntity.m_20189_()));
/*    */     }
/* 47 */     range = ReturnEntitySizeProcedure.execute(entity);
/* 48 */     yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 49 */     pitch = Math.toRadians(entity.m_146909_());
/* 50 */     distance = (2.0F + entity.m_20205_());
/* 51 */     x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/* 52 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * distance;
/* 53 */     z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/* 54 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 55 */       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_PURPLE.get(), x_pos, y_pos, z_pos, (int)(1.0D * range), 0.1D * range, 0.1D * range, 0.1D * range, 0.1D); }
/*    */     
/* 57 */     if (entity instanceof LivingEntity) { LivingEntity _livingEntity20 = (LivingEntity)entity; if (_livingEntity20.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/* 58 */         _livingEntity20.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(618.0D);  }
/* 59 */      PlayAnimationProcedure.execute(world, entity);
/* 60 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D && 
/* 61 */       world instanceof Level) { Level _level = (Level)world;
/* 62 */       if (!_level.m_5776_()) {
/* 63 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:slow_motion_end")), SoundSource.NEUTRAL, 1.0F, 1.2F);
/*    */       } else {
/* 65 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:slow_motion_end")), SoundSource.NEUTRAL, 1.0F, 1.2F, false);
/*    */       }  }
/*    */ 
/*    */     
/* 69 */     if (entity.getPersistentData().m_128459_("cnt1") == 6.0D) {
/* 70 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 71 */         _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/* 72 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 73 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.ATTACKING.get(), 1, 1, false, false));  }
/* 74 */        entity.getPersistentData().m_128347_("Damage", 21.0D);
/* 75 */       entity.getPersistentData().m_128347_("Range", distance * 2.5D);
/* 76 */       entity.getPersistentData().m_128347_("effect", 2.0D);
/* 77 */       entity.getPersistentData().m_128347_("knockback", 0.1D);
/* 78 */       entity.getPersistentData().m_128347_("effect", 12.0D);
/* 79 */       entity.getPersistentData().m_128347_("effectConfirm", 2.0D);
/* 80 */       entity.getPersistentData().m_128379_("onlyLiving", true);
/* 81 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 82 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 83 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123808_, x_pos, y_pos, z_pos, 15, 0.1D, 0.1D, 0.1D, 4.0D); }
/*    */     
/* 85 */     }  if (entity.getPersistentData().m_128459_("cnt1") > 12.0D) {
/* 86 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 87 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)(entity.getPersistentData().m_128459_("COOLDOWN_TICKS") * 2.0D), 0, false, false));  }
/* 88 */        entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\IdleTransfigurationProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */