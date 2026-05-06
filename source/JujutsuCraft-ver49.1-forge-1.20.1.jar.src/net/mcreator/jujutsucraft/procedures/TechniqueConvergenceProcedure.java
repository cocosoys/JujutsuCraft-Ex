/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class TechniqueConvergenceProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 26 */     if (entity == null)
/*    */       return; 
/* 28 */     boolean water = false;
/* 29 */     double x_pos = 0.0D;
/* 30 */     double y_pos = 0.0D;
/* 31 */     double z_pos = 0.0D;
/* 32 */     double picth = 0.0D;
/* 33 */     double yaw = 0.0D;
/* 34 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*    */     
/* 36 */     water = (entity instanceof net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity || ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 6.0D || ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 6.0D);
/* 37 */     yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 38 */     picth = Math.toRadians(entity.m_146909_());
/* 39 */     x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(picth) * (0.6D + entity.m_20205_());
/* 40 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(picth) * -1.0D * (0.6D + entity.m_20205_());
/* 41 */     z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(picth) * (0.6D + entity.m_20205_());
/* 42 */     if (entity instanceof LivingEntity) { LivingEntity _livingEntity12 = (LivingEntity)entity; if (_livingEntity12.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/* 43 */         _livingEntity12.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(20.0D);  }
/* 44 */      PlayAnimationProcedure.execute(world, entity);
/* 45 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/* 46 */       entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 47 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 48 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 9, false, false));  }
/* 49 */        if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/* 50 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 51 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/* 52 */          entity.getPersistentData().m_128347_("cnt3", 1.0D);
/* 53 */         if (world instanceof Level) { Level _level = (Level)world;
/* 54 */           if (!_level.m_5776_()) {
/* 55 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast_far")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */           } else {
/* 57 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast_far")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */           }  }
/*    */         
/* 60 */         if (world instanceof Level) { Level _level = (Level)world;
/* 61 */           if (!_level.m_5776_()) {
/* 62 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast_far")), SoundSource.NEUTRAL, 1.0F, 1.2F);
/*    */           } else {
/* 64 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast_far")), SoundSource.NEUTRAL, 1.0F, 1.2F, false);
/*    */           }  }
/*    */         
/* 67 */         if (world instanceof Level) { Level _level = (Level)world;
/* 68 */           if (!_level.m_5776_()) {
/* 69 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.extinguish")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */           } else {
/* 71 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.extinguish")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */           }  }
/*    */         
/* 74 */         if (water)
/* 75 */         { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 76 */             _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_WATER.get(), x_pos, y_pos, z_pos, 5, 0.0D, 0.0D, 0.0D, 0.5D); }
/*    */            }
/* 78 */         else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 79 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x_pos, y_pos, z_pos, 5, 0.0D, 0.0D, 0.0D, 0.5D); }
/*    */       
/*    */       } 
/*    */     } 
/* 83 */     if (entity.getPersistentData().m_128459_("cnt1") <= 15.0D && 
/* 84 */       world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 85 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, 1, 0.0D, 0.0D, 0.0D, 0.0D); }
/*    */     
/* 87 */     if (entity.getPersistentData().m_128459_("cnt1") > 20.0D) {
/* 88 */       ConvergenceEffectStartedappliedProcedure.execute(world, x, y, z, entity);
/* 89 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueConvergenceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */