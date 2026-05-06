/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.entity.BulletFlameProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class JogoFlame1Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     double damage = 0.0D;
/*  30 */     double CNT6 = 0.0D;
/*  31 */     double picth = 0.0D;
/*  32 */     double x_pos = 0.0D;
/*  33 */     double y_pos = 0.0D;
/*  34 */     double z_pos = 0.0D;
/*  35 */     double yaw = 0.0D;
/*  36 */     Entity target = null;
/*  37 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  38 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  39 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 5, false, false));  }
/*  40 */      Mob _mobEnt = (Mob)entity; LivingEntity livingEntity = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/*  41 */     if (livingEntity instanceof LivingEntity && 
/*  42 */       entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  43 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 9, false, false));  }
/*     */     
/*  45 */     if (entity.getPersistentData().m_128459_("cnt1") <= 9.0D && 
/*  46 */       livingEntity instanceof LivingEntity) {
/*  47 */       entity.getPersistentData().m_128347_("x_pos", livingEntity.m_20185_());
/*  48 */       entity.getPersistentData().m_128347_("y_pos", livingEntity.m_20186_() + livingEntity.m_20206_() * 0.8D);
/*  49 */       entity.getPersistentData().m_128347_("z_pos", livingEntity.m_20189_());
/*     */     } 
/*     */     
/*  52 */     if (livingEntity instanceof LivingEntity) {
/*  53 */       RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos"), entity.getPersistentData().m_128459_("z_pos"), entity);
/*     */     }
/*  55 */     yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  56 */     picth = Math.toRadians(entity.m_146909_());
/*  57 */     x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(picth) * (1.5D + entity.m_20205_());
/*  58 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(picth) * -1.0D * (1.5D + entity.m_20205_());
/*  59 */     z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(picth) * (1.5D + entity.m_20205_());
/*  60 */     if (entity.getPersistentData().m_128459_("cnt1") < 10.0D) {
/*  61 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  62 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  63 */        if (livingEntity instanceof LivingEntity) {
/*  64 */         entity.getPersistentData().m_128379_("PRESS_Z", false);
/*  65 */         if (GetDistanceNearestEnemyProcedure.execute(world, entity) > 8.0D && (
/*  66 */           livingEntity.getPersistentData().m_128459_("skill") == 0.0D || (livingEntity.getPersistentData().m_128459_("skill") != 0.0D && livingEntity.getPersistentData().m_128471_("attack")) || livingEntity.getPersistentData().m_128459_("Damage") == 0.0D)) {
/*  67 */           entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */         }
/*     */         
/*  70 */         _mobEnt = (Mob)entity; if (((entity instanceof Mob) ? _mobEnt.m_5448_() : null).getPersistentData().m_128459_("skill") == 107.0D) {
/*  71 */           entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */         }
/*  73 */         if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D) {
/*  74 */           entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */         }
/*     */       } 
/*  77 */       if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/*  78 */         entity.getPersistentData().m_128347_("cnt1", Math.min(entity.getPersistentData().m_128459_("cnt1"), 8.0D));
/*     */       }
/*  80 */       if (entity.getPersistentData().m_128459_("cnt1") >= 8.0D) {
/*  81 */         if (entity.getPersistentData().m_128459_("cnt6") < 5.0D) {
/*  82 */           entity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6") + 0.1D);
/*     */         } else {
/*  84 */           entity.getPersistentData().m_128347_("cnt6", 5.0D);
/*  85 */           if (entity.getPersistentData().m_128459_("cnt7") == 0.0D) {
/*  86 */             entity.getPersistentData().m_128347_("cnt7", 1.0D);
/*  87 */             if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/*  88 */                 _level.m_254849_(null, x_pos, y_pos, z_pos, 0.0F, Level.ExplosionInteraction.NONE);  }
/*     */           
/*     */           } 
/*  91 */         }  if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D && 
/*  92 */           world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  93 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x_pos, y_pos, z_pos, 2, 0.1D, 0.1D, 0.1D, 0.1D); }
/*     */       
/*     */       } 
/*     */     } 
/*  97 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  98 */     if (entity instanceof LivingEntity) { LivingEntity _livingEntity57 = (LivingEntity)entity; if (_livingEntity57.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  99 */         _livingEntity57.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-4.0D);  }
/* 100 */      PlayAnimationProcedure.execute(world, entity);
/* 101 */     if (entity.getPersistentData().m_128459_("cnt1") < 10.0D) {
/* 102 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 103 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x_pos, y_pos, z_pos, (int)(2.0D * CNT6), 0.1D, 0.1D, 0.1D, 0.01D * CNT6); }
/* 104 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 105 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123799_, x_pos, y_pos, z_pos, (int)(2.0D * CNT6), 0.1D, 0.1D, 0.1D, 0.01D * CNT6); } 
/* 106 */     } else if (entity.getPersistentData().m_128459_("cnt1") < 25.0D * CNT6) {
/* 107 */       if (world instanceof Level) { Level _level = (Level)world;
/* 108 */         if (!_level.m_5776_()) {
/* 109 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */         } else {
/* 111 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */         }  }
/*     */       
/* 114 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 115 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x_pos, y_pos, z_pos, (int)(10.0D * CNT6), 0.1D, 0.1D, 0.1D, 0.25D * CNT6); }
/* 116 */        entity.getPersistentData().m_128347_("Damage", 1.5D * CNT6);
/* 117 */       DamageFixProcedure.execute(entity);
/* 118 */       damage = entity.getPersistentData().m_128459_("Damage");
/* 119 */       yaw = entity.m_146908_();
/* 120 */       picth = entity.m_146909_();
/* 121 */       for (int index0 = 0; index0 < 4; index0++) {
/*     */         
/* 123 */         Entity entity1 = entity;
/* 124 */         entity1.m_146922_((float)(yaw + (Math.random() - 0.5D) * 6.0D * CNT6));
/* 125 */         entity1.m_146926_((float)(picth + (Math.random() - 0.5D) * 6.0D * CNT6));
/* 126 */         entity1.m_5618_(entity1.m_146908_());
/* 127 */         entity1.m_5616_(entity1.m_146908_());
/* 128 */         entity1.f_19859_ = entity1.m_146908_();
/* 129 */         entity1.f_19860_ = entity1.m_146909_();
/* 130 */         if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/* 131 */           _entity.f_20884_ = _entity.m_146908_();
/* 132 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */         
/* 136 */         Entity _shootFrom = entity;
/* 137 */         Level projectileLevel = _shootFrom.m_9236_();
/* 138 */         if (!projectileLevel.m_5776_()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 150 */           Projectile _entityToSpawn = (new Object() { public Projectile getArrow(Level level, Entity shooter, float damage, int knockback, byte piercing) { BulletFlameProjectileEntity bulletFlameProjectileEntity = new BulletFlameProjectileEntity((EntityType)JujutsucraftModEntities.BULLET_FLAME_PROJECTILE.get(), level); bulletFlameProjectileEntity.m_5602_(shooter); bulletFlameProjectileEntity.m_36781_(damage); bulletFlameProjectileEntity.m_36735_(knockback); bulletFlameProjectileEntity.m_20225_(true); bulletFlameProjectileEntity.m_36767_(piercing); bulletFlameProjectileEntity.m_20254_(100); return (Projectile)bulletFlameProjectileEntity; } }).getArrow(projectileLevel, entity, (float)damage, 0, (byte)100);
/* 151 */           _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1D, _shootFrom.m_20189_());
/* 152 */           _entityToSpawn.m_6686_((_shootFrom.m_20154_()).f_82479_, (_shootFrom.m_20154_()).f_82480_, (_shootFrom.m_20154_()).f_82481_, (float)((2.5D + Math.random() * 0.2D) * CNT6), 0.0F);
/* 153 */           projectileLevel.m_7967_((Entity)_entityToSpawn);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 158 */       Entity _ent = entity;
/* 159 */       _ent.m_146922_((float)yaw);
/* 160 */       _ent.m_146926_((float)picth);
/* 161 */       _ent.m_5618_(_ent.m_146908_());
/* 162 */       _ent.m_5616_(_ent.m_146908_());
/* 163 */       _ent.f_19859_ = _ent.m_146908_();
/* 164 */       _ent.f_19860_ = _ent.m_146909_();
/* 165 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 166 */         _entity.f_20884_ = _entity.m_146908_();
/* 167 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/* 170 */       entity.getPersistentData().m_128347_("Damage", 15.0D * CNT6);
/* 171 */       entity.getPersistentData().m_128347_("Range", 5.0D * CNT6);
/* 172 */       entity.getPersistentData().m_128347_("knockback", 1.0D * CNT6);
/* 173 */       entity.getPersistentData().m_128347_("effect", 10.0D);
/* 174 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 175 */     } else if (entity.getPersistentData().m_128459_("cnt1") > 25.0D * CNT6 + 10.0D) {
/* 176 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JogoFlame1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */