/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.entity.EntityImpactWaveEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class SkillEnergyWave1Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     double CNT6 = 0.0D;
/*  30 */     double HP = 0.0D;
/*  31 */     double range = 0.0D;
/*  32 */     double x_pos = 0.0D;
/*  33 */     double y_pos = 0.0D;
/*  34 */     double z_pos = 0.0D;
/*  35 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  36 */     entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  37 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  38 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  39 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  40 */      if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  41 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 5, 9, false, false));  }
/*  42 */      x_pos = entity.m_20185_();
/*  43 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  44 */     z_pos = entity.m_20189_();
/*  45 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  46 */     if (entity.getPersistentData().m_128459_("cnt1") < 15.0D) {
/*  47 */       if (entity.getPersistentData().m_128459_("cnt1") < 10.0D && 
/*  48 */         world instanceof Level) { Level _level = (Level)world;
/*  49 */         if (!_level.m_5776_()) {
/*  50 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.5F, 1.0F);
/*     */         } else {
/*  52 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.5F, 1.0F, false);
/*     */         }  }
/*     */ 
/*     */       
/*  56 */       if ((entity.getPersistentData().m_128459_("cnt1") == 1.0D || Math.random() < 0.25D) && 
/*  57 */         world instanceof Level) { Level _level = (Level)world;
/*  58 */         if (!_level.m_5776_()) {
/*  59 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 0.5F, 1.0F);
/*     */         } else {
/*  61 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 0.5F, 1.0F, false);
/*     */         }  }
/*     */ 
/*     */       
/*  65 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  66 */         entity.getPersistentData().m_128379_("PRESS_Z", true);
/*  67 */         Mob mob = (Mob)entity; if (((entity instanceof Mob) ? mob.m_5448_() : null).getPersistentData().m_128459_("skill") > 0.0D) {
/*  68 */           entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */         }
/*  70 */         if (entity instanceof LivingEntity) { LivingEntity _livEnt23 = (LivingEntity)entity; if (_livEnt23.m_21023_((MobEffect)JujutsucraftModMobEffects.DAMAGE_EFFECT.get()))
/*  71 */             entity.getPersistentData().m_128379_("PRESS_Z", false);  }
/*     */         
/*  73 */         if (GetDistanceProcedure.execute(entity) < 10.0D) {
/*  74 */           entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */         }
/*  76 */         if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D) {
/*  77 */           entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */         }
/*     */       } 
/*  80 */       if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/*  81 */         entity.getPersistentData().m_128347_("cnt1", Math.min(entity.getPersistentData().m_128459_("cnt1"), 13.0D));
/*  82 */         entity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6") + 0.1D);
/*     */       } 
/*  84 */       if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D) {
/*  85 */         ChargeParticleProcedure.execute(world, entity, 1.0D);
/*     */       } else {
/*  87 */         ChargeParticleProcedure.execute(world, entity, 0.0D);
/*     */       } 
/*  89 */       entity.getPersistentData().m_128347_("Damage", 6.0D);
/*  90 */       DamageFixProcedure.execute(entity);
/*     */     } 
/*  92 */     if (entity instanceof LivingEntity) { LivingEntity _livingEntity35 = (LivingEntity)entity; if (_livingEntity35.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  93 */         _livingEntity35.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(2015.0D);  }
/*  94 */      PlayAnimationProcedure.execute(world, entity);
/*  95 */     if (entity.getPersistentData().m_128459_("cnt1") > 20.0D && entity.getPersistentData().m_128459_("cnt1") < 60.0D) {
/*  96 */       entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  97 */       entity.getPersistentData().m_128347_("Damage", 12.0D * CNT6);
/*  98 */       DamageFixProcedure.execute(entity);
/*  99 */       if (entity.getPersistentData().m_128459_("cnt1") == 21.0D) {
/* 100 */         HP = 40.0D;
/* 101 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 102 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_IMPACT_WAVE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 103 */           if (entityinstance != null) {
/* 104 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 105 */             SetRangedAmmoProcedure.execute(entity, entityinstance);
/*     */             
/* 107 */             Entity _ent = entityinstance;
/* 108 */             _ent.m_146922_(entity.m_146908_());
/* 109 */             _ent.m_146926_(entity.m_146909_());
/* 110 */             _ent.m_5618_(_ent.m_146908_());
/* 111 */             _ent.m_5616_(_ent.m_146908_());
/* 112 */             _ent.f_19859_ = _ent.m_146908_();
/* 113 */             _ent.f_19860_ = _ent.m_146909_();
/* 114 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 115 */               _entity.f_20884_ = _entity.m_146908_();
/* 116 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/* 119 */             if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity47 = (LivingEntity)entityinstance; if (_livingEntity47.m_21204_().m_22171_(Attributes.f_22276_))
/* 120 */                 _livingEntity47.m_21051_(Attributes.f_22276_).m_22100_(HP);  }
/* 121 */              if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance;
/* 122 */               _entity.m_21153_((float)HP); }
/* 123 */              entityinstance.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6"));
/* 124 */             if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity54 = (LivingEntity)entityinstance; if (_livingEntity54.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 125 */                 _livingEntity54.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(0.1D);  }
/* 126 */              if (entityinstance instanceof EntityImpactWaveEntity) { EntityImpactWaveEntity animatable = (EntityImpactWaveEntity)entityinstance;
/* 127 */               animatable.setTexture("orange"); }
/* 128 */              _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */       
/*     */       } 
/* 132 */       if (entity.getPersistentData().m_128459_("cnt1") < 30.0D) {
/* 133 */         if (world instanceof Level) { Level _level = (Level)world;
/* 134 */           if (!_level.m_5776_()) {
/* 135 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.75F);
/*     */           } else {
/* 137 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.75F, false);
/*     */           }  }
/*     */         
/* 140 */         if (world instanceof Level) { Level _level = (Level)world;
/* 141 */           if (!_level.m_5776_()) {
/* 142 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */           } else {
/* 144 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */           }  }
/*     */         
/* 147 */         if (world instanceof Level) { Level _level = (Level)world;
/* 148 */           if (!_level.m_5776_()) {
/* 149 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 1.25F);
/*     */           } else {
/* 151 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 1.25F, false);
/*     */           }  }
/*     */       
/*     */       } 
/*     */     } 
/* 156 */     if (entity.getPersistentData().m_128459_("cnt1") > 60.0D)
/* 157 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillEnergyWave1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */