/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class RatExplodeProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     double num1 = 0.0D;
/*  27 */     double num2 = 0.0D;
/*  28 */     double num3 = 0.0D;
/*  29 */     double x_pos = 0.0D;
/*  30 */     double y_pos = 0.0D;
/*  31 */     double z_pos = 0.0D;
/*  32 */     double y_power = 0.0D;
/*  33 */     double z_power = 0.0D;
/*  34 */     double x_power = 0.0D;
/*  35 */     double range = 0.0D;
/*  36 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  37 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  38 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  39 */      if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  40 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 10, false, false));  }
/*  41 */      if (entity.getPersistentData().m_128459_("cnt1") < 15.0D && 
/*  42 */       entity.getPersistentData().m_128459_("cnt1") < 10.0D && 
/*  43 */       world instanceof Level) { Level _level = (Level)world;
/*  44 */       if (!_level.m_5776_()) {
/*  45 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.5F, 1.0F);
/*     */       } else {
/*  47 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.5F, 1.0F, false);
/*     */       }  }
/*     */ 
/*     */ 
/*     */     
/*  52 */     if (entity instanceof LivingEntity) { LivingEntity _livingEntity8 = (LivingEntity)entity; if (_livingEntity8.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  53 */         _livingEntity8.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(2015.0D);  }
/*  54 */      PlayAnimationProcedure.execute(world, entity);
/*  55 */     if (entity.getPersistentData().m_128459_("cnt1") > 15.0D && entity.getPersistentData().m_128459_("cnt1") < 25.0D) {
/*  56 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  57 */       if (entity.getPersistentData().m_128459_("cnt1") < 20.0D) {
/*  58 */         if (world instanceof Level) { Level _level = (Level)world;
/*  59 */           if (!_level.m_5776_()) {
/*  60 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, 2.0F, 0.5F);
/*     */           } else {
/*  62 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, 2.0F, 0.5F, false);
/*     */           }  }
/*     */         
/*  65 */         if (world instanceof Level) { Level _level = (Level)world;
/*  66 */           if (!_level.m_5776_()) {
/*  67 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.5F);
/*     */           } else {
/*  69 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.5F, false);
/*     */           }  }
/*     */         
/*  72 */         if (world instanceof Level) { Level _level = (Level)world;
/*  73 */           if (!_level.m_5776_()) {
/*  74 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.75F);
/*     */           } else {
/*  76 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.75F, false);
/*     */           }  }
/*     */         
/*  79 */         if (world instanceof Level) { Level _level = (Level)world;
/*  80 */           if (!_level.m_5776_()) {
/*  81 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */           } else {
/*  83 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */           }  }
/*     */       
/*     */       } 
/*  87 */       x_pos = entity.m_20185_();
/*  88 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  89 */       z_pos = entity.m_20189_();
/*  90 */       range = ReturnEntitySizeProcedure.execute(entity);
/*  91 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  92 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, (int)(15.0D * range), 1.5D * range, 1.5D * range, 1.5D * range, 1.0D); }
/*  93 */        for (int index0 = 0; index0 < (int)(32.0D * range); index0++) {
/*  94 */         ParticleGeneratorCircleProcedure.execute(world, 1.0D, 90.0D, 0.0D * range, 2.0D * range, Mth.m_216263_(RandomSource.m_216327_(), 0.0D, 4.0D) * range, x_pos, x_pos, entity.m_20186_(), entity.m_20186_(), 0.0D, z_pos, z_pos, 
/*  95 */             (Math.random() < 0.5D) ? "jujutsucraft:particle_flame_purple" : "sneeze");
/*  96 */         ParticleGeneratorCircleProcedure.execute(world, 1.0D, Mth.m_216263_(RandomSource.m_216327_(), -45.0D, 45.0D), 0.0D * range, 2.0D * range, Mth.m_216263_(RandomSource.m_216327_(), 0.0D, 3.0D) * range, x_pos, x_pos, y_pos, y_pos, 
/*  97 */             Mth.m_216263_(RandomSource.m_216327_(), -360.0D, 360.0D), z_pos, z_pos, (Math.random() < 0.5D) ? "jujutsucraft:particle_flame_purple" : "sneeze");
/*     */       } 
/*  99 */       entity.getPersistentData().m_128347_("Damage", 13.0D);
/* 100 */       entity.getPersistentData().m_128347_("Range", Math.min(entity.getPersistentData().m_128459_("cnt2") * 6.0D, 48.0D));
/* 101 */       entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 102 */       RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity);
/* 103 */       entity.getPersistentData().m_128347_("Damage", 14.0D);
/* 104 */       entity.getPersistentData().m_128347_("Range", Math.min(entity.getPersistentData().m_128459_("cnt2") * 6.0D, 32.0D));
/* 105 */       entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 106 */       RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity);
/* 107 */       entity.getPersistentData().m_128347_("BlockRange", Math.min(entity.getPersistentData().m_128459_("cnt2") * 6.0D, 32.0D));
/* 108 */       entity.getPersistentData().m_128347_("BlockDamage", 0.2D);
/* 109 */       BlockDestroyAllDirectionProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity);
/*     */     } 
/* 111 */     if (entity.getPersistentData().m_128459_("cnt1") > 35.0D)
/* 112 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\RatExplodeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */