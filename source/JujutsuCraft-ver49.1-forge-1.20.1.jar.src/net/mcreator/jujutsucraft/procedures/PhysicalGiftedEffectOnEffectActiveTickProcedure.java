/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.Blocks;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class PhysicalGiftedEffectOnEffectActiveTickProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 26 */     if (entity == null)
/*    */       return; 
/* 28 */     double x_power = 0.0D;
/* 29 */     double z_power = 0.0D;
/* 30 */     double speed = 0.0D;
/* 31 */     double width = 0.0D;
/* 32 */     if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity; if (livingEntity.m_6084_()) {
/*    */ 
/*    */         
/* 35 */         MobEffectInstance giftedEffect = livingEntity.m_21124_((MobEffect)JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT.get());
/* 36 */         int giftedAmp = (giftedEffect != null) ? giftedEffect.m_19564_() : 0;
/* 37 */         if (livingEntity.f_19797_ % 10 == 0) {
/* 38 */           if (!livingEntity.m_21023_(MobEffects.f_19598_)) {
/*    */             
/* 40 */             Entity _ent = entity;
/* 41 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 42 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 43 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "effect give @s minecraft:haste infinite 0 true");
/*    */             }
/*    */           } 
/*    */           
/* 47 */           if (giftedAmp >= 3) {
/* 48 */             if (livingEntity.m_21023_((MobEffect)JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD.get()))
/* 49 */               livingEntity.m_21195_((MobEffect)JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD.get()); 
/* 50 */             if (livingEntity.m_21023_(MobEffects.f_19604_))
/* 51 */               livingEntity.m_21195_(MobEffects.f_19604_); 
/* 52 */             if (livingEntity.m_21023_(MobEffects.f_19614_))
/* 53 */               livingEntity.m_21195_(MobEffects.f_19614_); 
/* 54 */             if (livingEntity.m_21023_(MobEffects.f_19615_))
/* 55 */               livingEntity.m_21195_(MobEffects.f_19615_); 
/* 56 */             if (!livingEntity.m_21023_(MobEffects.f_19611_)) {
/*    */               
/* 58 */               Entity _ent = entity;
/* 59 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 60 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 61 */                       .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "effect give @s minecraft:night_vision infinite 0 true");
/*    */               }
/*    */             } 
/*    */             
/* 65 */             if (entity.m_20096_()) {
/* 66 */               MobEffectInstance doubleJump = livingEntity.m_21124_((MobEffect)JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT.get());
/* 67 */               int currentAmp = (doubleJump != null) ? doubleJump.m_19564_() : -1;
/* 68 */               if (currentAmp < 4) {
/* 69 */                 livingEntity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT.get(), 999999, currentAmp + 1, false, false));
/* 70 */               } else if (doubleJump.m_19557_() < 20) {
/* 71 */                 livingEntity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT.get(), 999999, 4, false, false));
/*    */               } 
/*    */             } 
/*    */           } 
/*    */         } 
/* 76 */         if (entity.m_20142_() && 
/* 77 */           world.m_8055_(BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_() - 0.1D, entity.m_20189_())).m_60734_() == Blocks.f_49990_ && world
/* 78 */           .m_8055_(BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_() + 1.0D, entity.m_20189_())).m_60734_() != Blocks.f_49990_) {
/* 79 */           x_power = entity.m_20184_().m_7096_();
/* 80 */           z_power = entity.m_20184_().m_7094_();
/* 81 */           speed = 1.0D;
/* 82 */           width = entity.m_20205_() * 0.25D;
/* 83 */           if (world instanceof Level) { Level _level = (Level)world;
/* 84 */             if (!_level.m_5776_()) {
/* 85 */               _level.m_5594_(null, BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash.high_speed")), SoundSource.NEUTRAL, (float)(width * 8.0D), 2.0F);
/*    */             } else {
/*    */               
/* 88 */               _level.m_7785_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash.high_speed")), SoundSource.NEUTRAL, (float)(width * 8.0D), 2.0F, false);
/*    */             }  }
/*    */           
/* 91 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 92 */             _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_WATER.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (int)Math.round(width * 35.0D), width, 0.0D, width, speed); }
/* 93 */            entity.m_20256_(new Vec3((entity.m_20154_()).f_82479_ * 2.0D, Math.max(entity.m_20184_().m_7098_(), 0.025D), (entity.m_20154_()).f_82481_ * 2.0D));
/*    */         } 
/*    */         return;
/*    */       }  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PhysicalGiftedEffectOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */