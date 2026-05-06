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
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIGarudaBallProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  21 */     if (entity == null)
/*     */       return; 
/*  23 */     boolean logic_attack = false;
/*  24 */     boolean big = false;
/*  25 */     double x_pos = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double z_pos = 0.0D;
/*  28 */     double rad = 0.0D;
/*  29 */     double rad_now = 0.0D;
/*  30 */     double dis = 0.0D;
/*  31 */     double z_power = 0.0D;
/*  32 */     double y_power = 0.0D;
/*  33 */     double x_power = 0.0D;
/*  34 */     double power = 0.0D;
/*  35 */     double entity_size = 0.0D;
/*  36 */     double distance = 0.0D;
/*  37 */     double pitch = 0.0D;
/*  38 */     double yaw = 0.0D;
/*  39 */     double CNT6 = 0.0D;
/*  40 */     double range = 0.0D;
/*  41 */     x_pos = entity.m_20185_();
/*  42 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D;
/*  43 */     z_pos = entity.m_20189_();
/*  44 */     entity_size = ReturnEntitySizeProcedure.execute(entity);
/*  45 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  46 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.STAR_RAGE.get(), 5, 9, false, false));  }
/*  47 */      power = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  48 */     if (entity.getPersistentData().m_128459_("cnt6") > 0.0D) {
/*  49 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  50 */       if (entity.getPersistentData().m_128459_("cnt1") <= 3.0D) {
/*  51 */         if (world instanceof Level) { Level _level = (Level)world;
/*  52 */           if (!_level.m_5776_()) {
/*  53 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 4.0F, 1.5F);
/*     */           } else {
/*  55 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 4.0F, 1.5F, false);
/*     */           }  }
/*     */         
/*  58 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  59 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, (int)(25.0D * entity_size), 0.1D * entity_size, 0.1D * entity_size, 0.1D * entity_size, 1.0D); }
/*  60 */          if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  61 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, (int)(25.0D * entity_size), 0.1D * entity_size, 0.1D * entity_size, 0.1D * entity_size, 1.0D); }
/*     */       
/*  63 */       }  if (world instanceof Level) { Level _level = (Level)world;
/*  64 */         if (!_level.m_5776_()) {
/*  65 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 4.0F, 0.75F);
/*     */         } else {
/*  67 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 4.0F, 0.75F, false);
/*     */         }  }
/*     */       
/*  70 */       if (world instanceof Level) { Level _level = (Level)world;
/*  71 */         if (!_level.m_5776_()) {
/*  72 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 4.0F, 1.0F);
/*     */         } else {
/*  74 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 4.0F, 1.0F, false);
/*     */         }  }
/*     */       
/*  77 */       if (!entity.getPersistentData().m_128471_("Stop")) {
/*  78 */         entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 2.0D, entity.getPersistentData().m_128459_("y_power") * 2.0D, entity.getPersistentData().m_128459_("z_power") * 2.0D));
/*  79 */         entity.getPersistentData().m_128347_("BlockRange", 4.0D * power * entity_size);
/*  80 */         entity.getPersistentData().m_128347_("BlockDamage", 18.0D * power);
/*  81 */         entity.getPersistentData().m_128347_("knockback", 1.5D);
/*  82 */         entity.getPersistentData().m_128379_("noParticle", true);
/*  83 */         entity.getPersistentData().m_128379_("ExtinctionBlock", true);
/*  84 */         BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*  85 */         dis = ReturnEntitySizeProcedure.execute(entity);
/*  86 */         entity.getPersistentData().m_128347_("Damage", 30.0D);
/*  87 */         if (entity.getPersistentData().m_128459_("cnt_life") > 0.0D) {
/*  88 */           for (int index0 = 0; index0 < (int)Math.round(entity.getPersistentData().m_128459_("cnt_life")); index0++) {
/*  89 */             entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * 0.99D);
/*  90 */             if (entity.getPersistentData().m_128459_("Damage") < 24.0D) {
/*  91 */               entity.getPersistentData().m_128347_("Damage", 24.0D);
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         }
/*  96 */         entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * power);
/*  97 */         entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  98 */         entity.getPersistentData().m_128347_("Range", 8.0D * entity_size);
/*  99 */         entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 100 */         entity.getPersistentData().m_128347_("effect", 1.0D);
/* 101 */         entity.getPersistentData().m_128347_("effectConfirm", 2.0D);
/* 102 */         entity.getPersistentData().m_128379_("attack", true);
/* 103 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 104 */         ParticleGeneratorProcedure.execute(world, entity_size * 1.0D, 16.0D * entity_size, 45.0D, 16.0D, x_pos, x_pos - entity.getPersistentData().m_128459_("x_power"), y_pos, y_pos - entity.getPersistentData().m_128459_("y_power"), z_pos, z_pos - entity
/* 105 */             .getPersistentData().m_128459_("z_power"), "minecraft:crit");
/*     */       } else {
/* 107 */         entity.getPersistentData().m_128379_("Stop", true);
/*     */       } 
/* 109 */       if (entity.getPersistentData().m_128459_("cnt1") > 15.0D) {
/* 110 */         entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 111 */         entity.getPersistentData().m_128347_("despawn_flag", 1.0D);
/* 112 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIGarudaBallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */