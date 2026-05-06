/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class JogoFlame2Procedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  22 */     if (entity == null)
/*     */       return; 
/*  24 */     double CNT6 = 0.0D;
/*  25 */     double x_pos = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double z_pos = 0.0D;
/*  28 */     Entity target = null;
/*  29 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  30 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  31 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 5, false, false));  }
/*  32 */      x_pos = entity.m_20185_();
/*  33 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  34 */     z_pos = entity.m_20189_();
/*  35 */     Mob _mobEnt = (Mob)entity; LivingEntity livingEntity = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/*  36 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D && 
/*  37 */       world instanceof Level) { Level _level = (Level)world;
/*  38 */       if (!_level.m_5776_()) {
/*  39 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.ambient")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */       } else {
/*  41 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.ambient")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */       }  }
/*     */ 
/*     */     
/*  45 */     if (entity.getPersistentData().m_128459_("cnt1") <= 5.0D) {
/*  46 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  47 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  48 */        if (livingEntity instanceof LivingEntity) {
/*  49 */         entity.getPersistentData().m_128379_("PRESS_Z", false);
/*  50 */         if (GetDistanceProcedure.execute(entity) > 12.0D && (
/*  51 */           livingEntity.getPersistentData().m_128459_("skill") == 0.0D || (livingEntity.getPersistentData().m_128459_("skill") != 0.0D && livingEntity.getPersistentData().m_128471_("attack")) || livingEntity.getPersistentData().m_128459_("Damage") == 0.0D)) {
/*  52 */           entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */         }
/*     */         
/*  55 */         if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D) {
/*  56 */           entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */         }
/*     */       } 
/*  59 */       if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/*  60 */         entity.getPersistentData().m_128347_("cnt1", Math.min(entity.getPersistentData().m_128459_("cnt1"), 4.0D));
/*     */       }
/*  62 */       if (entity.getPersistentData().m_128459_("cnt1") >= 4.0D) {
/*  63 */         if (entity.getPersistentData().m_128459_("cnt6") < 5.0D) {
/*  64 */           entity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6") + 0.1D);
/*     */         } else {
/*  66 */           entity.getPersistentData().m_128347_("cnt6", 5.0D);
/*  67 */           if (entity.getPersistentData().m_128459_("cnt7") == 0.0D) {
/*  68 */             entity.getPersistentData().m_128347_("cnt7", 1.0D);
/*  69 */             if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/*  70 */                 _level.m_254849_(null, x_pos, y_pos, z_pos, 0.0F, Level.ExplosionInteraction.NONE);  }
/*  71 */              if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  72 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x_pos, y_pos, z_pos, 20, 0.5D, 0.5D, 0.5D, 0.5D); }
/*     */           
/*     */           } 
/*  75 */         }  if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D && 
/*  76 */           world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  77 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x_pos, y_pos, z_pos, 5, 0.5D, 0.5D, 0.5D, 0.5D); }
/*     */       
/*     */       } 
/*  80 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  81 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x_pos, y_pos, z_pos, 5, 4.0D, 4.0D, 4.0D, 0.0D); }
/*     */     
/*  83 */     }  CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  84 */     if (entity.getPersistentData().m_128459_("cnt1") > 5.0D) {
/*  85 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  86 */       if (entity.getPersistentData().m_128459_("cnt2") <= 2.0D + entity.getPersistentData().m_128459_("cnt6") * 0.5D) {
/*  87 */         if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/*  88 */           if (world instanceof Level) { Level _level = (Level)world;
/*  89 */             if (!_level.m_5776_()) {
/*  90 */               _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */             } else {
/*  92 */               _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */             }  }
/*     */           
/*  95 */           PlayAnimationProcedure.execute(world, entity);
/*     */         } 
/*  97 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  98 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x_pos, y_pos, z_pos, (int)(20.0D * CNT6), 0.5D, 0.5D, 0.5D, 0.5D * CNT6); }
/*  99 */          if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 100 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123755_, x_pos, y_pos, z_pos, (int)(20.0D * CNT6), 0.5D, 0.5D, 0.5D, 0.5D * CNT6); }
/*     */       
/* 102 */       }  entity.getPersistentData().m_128347_("Damage", (15.0D + entity.getPersistentData().m_128459_("cnt2") * 0.1D) * CNT6);
/* 103 */       entity.getPersistentData().m_128347_("Range", Math.min(24.0D, entity.getPersistentData().m_128459_("cnt2") * 3.0D) * CNT6);
/* 104 */       entity.getPersistentData().m_128347_("knockback", 0.1D * CNT6);
/* 105 */       entity.getPersistentData().m_128347_("effect", 10.0D);
/* 106 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 107 */       if (entity.getPersistentData().m_128459_("cnt2") % 4.0D == 1.0D) {
/* 108 */         entity.getPersistentData().m_128347_("BlockRange", Math.min(12.0D, entity.getPersistentData().m_128459_("cnt2") * 1.5D) * CNT6);
/* 109 */         entity.getPersistentData().m_128347_("BlockDamage", 2.0D * CNT6 * Math.max(1.0D - entity.getPersistentData().m_128459_("cnt2") / 8.0D * CNT6, 0.05D));
/* 110 */         entity.getPersistentData().m_128347_("effect", 3.0D);
/* 111 */         entity.getPersistentData().m_128379_("noParticle", true);
/* 112 */         BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */       } 
/* 114 */       if (entity.getPersistentData().m_128459_("cnt2") > 8.0D * CNT6)
/* 115 */         entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JogoFlame2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */