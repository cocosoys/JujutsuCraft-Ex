/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.tags.TagKey;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class SpeedIsPowerProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  34 */     if (entity == null)
/*     */       return; 
/*  36 */     Entity target_entity = null;
/*  37 */     boolean SUCCESS = false;
/*  38 */     boolean logic_a = false;
/*  39 */     double d = 0.0D;
/*  40 */     double distance = 0.0D;
/*  41 */     double range = 0.0D;
/*  42 */     double x_pos = 0.0D;
/*  43 */     double z_pos = 0.0D;
/*  44 */     double yaw = 0.0D;
/*  45 */     double dis = 0.0D;
/*  46 */     double y_power = 0.0D;
/*  47 */     double z_power = 0.0D;
/*  48 */     double x_power = 0.0D;
/*  49 */     double y_pos = 0.0D;
/*  50 */     double pitch = 0.0D;
/*  51 */     double num1 = 0.0D;
/*  52 */     double CNT6 = 0.0D;
/*  53 */     entity.getPersistentData().m_128347_("cnt10", entity.getPersistentData().m_128459_("cnt10") + 1.0D);
/*  54 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  55 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  56 */     Mob _mobEnt = (Mob)entity; LivingEntity livingEntity = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/*  57 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  58 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19596_, 2, 9, false, false));  }
/*  59 */      if (entity.getPersistentData().m_128459_("cnt10") <= 20.0D) {
/*  60 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  61 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  62 */        if (entity instanceof net.minecraft.world.entity.player.Player) {
/*     */         
/*  64 */         double _setval = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePowerChange - 1.0D;
/*  65 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */               capability.PlayerCursePowerChange = _setval;
/*     */               
/*     */               capability.syncPlayerVariables(entity);
/*     */             });
/*     */       } 
/*  71 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  72 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19609_, 2, 1, false, false));  }
/*  73 */        entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  74 */       if (entity instanceof net.minecraft.world.entity.player.Player) {
/*  75 */         if (entity instanceof LivingEntity) { LivingEntity _livingEntity12 = (LivingEntity)entity; if (_livingEntity12.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  76 */             _livingEntity12.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-21.0D);  }
/*  77 */          if (entity instanceof LivingEntity) { LivingEntity _livingEntity13 = (LivingEntity)entity; if (_livingEntity13.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  78 */             _livingEntity13.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(0.0D);  }
/*  79 */          PlayAnimationProcedure.execute(world, entity);
/*     */       } 
/*  81 */       x_power = entity.m_20185_();
/*  82 */       y_power = entity.m_20186_();
/*  83 */       z_power = entity.m_20189_();
/*  84 */       distance = 16.0D * range * Mth.m_216263_(RandomSource.m_216327_(), 0.25D, 1.0D);
/*  85 */       for (int index0 = 0; index0 < (int)(8.0D * range); index0++) {
/*  86 */         yaw = Math.toRadians(Mth.m_216271_(RandomSource.m_216327_(), 0, 360));
/*  87 */         pitch = Math.toRadians(0.0D);
/*  88 */         x_pos = x_power + Math.cos(yaw) * Math.cos(pitch) * distance;
/*  89 */         y_pos = y_power + Math.sin(pitch) * -1.0D * distance;
/*  90 */         z_pos = z_power + Math.sin(yaw) * Math.cos(pitch) * distance;
/*  91 */         ParticleGeneratorProcedure.execute(world, 2.0D * range, 1.0D, 0.0D, Math.min(entity.getPersistentData().m_128459_("cnt6") * 1.0D + 5.0D, 10.0D), x_pos, x_pos + Math.cos(yaw + Math.toRadians(90.0D)) * Math.cos(pitch) * distance, y_pos, y_pos + 
/*  92 */             Math.sin(pitch) * -1.0D * distance, z_pos, z_pos + Math.sin(yaw + Math.toRadians(90.0D)) * Math.cos(pitch) * distance, "minecraft:cloud");
/*     */       } 
/*  94 */       if (world instanceof Level) { Level _level = (Level)world;
/*  95 */         if (!_level.m_5776_()) {
/*  96 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, (float)(2.0D * range), 
/*  97 */               (float)Mth.m_216263_(RandomSource.m_216327_(), 1.0D, 1.25D));
/*     */         } else {
/*  99 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, (float)(2.0D * range), (float)Mth.m_216263_(RandomSource.m_216327_(), 1.0D, 1.25D), false);
/*     */         }  }
/*     */ 
/*     */       
/* 103 */       if (world instanceof Level) { Level _level = (Level)world;
/* 104 */         if (!_level.m_5776_()) {
/* 105 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 
/* 106 */               (float)Mth.m_216263_(RandomSource.m_216327_(), 1.0D, 1.25D));
/*     */         } else {
/* 108 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 
/* 109 */               (float)Mth.m_216263_(RandomSource.m_216327_(), 1.0D, 1.25D), false);
/*     */         }  }
/*     */       
/* 112 */       if (entity.getPersistentData().m_128459_("cnt6") >= 5.0D) {
/* 113 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 114 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, (int)(1.0D * range), 0.1D * range, 0.1D * range, 0.1D * range, 0.5D); }
/* 115 */          if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 116 */             _level.m_254849_(null, x_pos, y_pos, z_pos, 0.0F, Level.ExplosionInteraction.NONE);  }
/*     */       
/* 118 */       }  entity.getPersistentData().m_128347_("BlockDamage", 2.0D);
/* 119 */       entity.getPersistentData().m_128347_("BlockRange", 1.0D * range);
/* 120 */       BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 121 */       if (entity.getPersistentData().m_128459_("cnt6") < 5.0D) {
/* 122 */         entity.getPersistentData().m_128347_("cnt6", Math.min(entity.getPersistentData().m_128459_("cnt6") + 0.25D, 5.0D));
/*     */       }
/* 124 */       if (entity.getPersistentData().m_128459_("cnt10") >= 20.0D) {
/* 125 */         if (livingEntity instanceof LivingEntity) {
/* 126 */           entity.getPersistentData().m_128379_("PRESS_Z", false);
/* 127 */           if (entity.getPersistentData().m_128459_("cnt6") < 5.0D) {
/* 128 */             entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */           }
/*     */         } 
/* 131 */         if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/* 132 */           entity.getPersistentData().m_128347_("cnt10", 19.0D);
/*     */         }
/*     */       } 
/*     */     } else {
/* 136 */       if (entity.getPersistentData().m_128459_("cnt10") <= 25.0D) {
/* 137 */         if (entity.getPersistentData().m_128459_("cnt10") == 21.0D) {
/* 138 */           if (entity instanceof LivingEntity) { LivingEntity _livingEntity41 = (LivingEntity)entity; if (_livingEntity41.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/* 139 */               _livingEntity41.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-7.0D);  }
/* 140 */            if (entity instanceof LivingEntity) { LivingEntity _livingEntity42 = (LivingEntity)entity; if (_livingEntity42.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/* 141 */               _livingEntity42.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(0.0D);  }
/* 142 */            PlayAnimationProcedure.execute(world, entity);
/* 143 */           if (livingEntity instanceof LivingEntity) {
/* 144 */             RotateEntityProcedure.execute(livingEntity.m_20185_(), livingEntity.m_20186_() + livingEntity.m_20206_() * 0.5D, livingEntity.m_20189_(), entity);
/*     */           }
/* 146 */           entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 9.0D);
/* 147 */           entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 9.0D);
/* 148 */           entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 9.0D);
/* 149 */           entity.getPersistentData().m_128347_("yaw", entity.m_146908_());
/* 150 */           entity.getPersistentData().m_128347_("pitch", entity.m_146909_());
/*     */         } 
/* 152 */         entity.getPersistentData().m_128347_("x_knockback", entity.getPersistentData().m_128459_("x_power"));
/* 153 */         entity.getPersistentData().m_128347_("y_knockback", entity.getPersistentData().m_128459_("y_power"));
/* 154 */         entity.getPersistentData().m_128347_("z_knockback", entity.getPersistentData().m_128459_("z_power"));
/* 155 */         x_power = entity.getPersistentData().m_128459_("x_power");
/* 156 */         y_power = entity.getPersistentData().m_128459_("y_power");
/* 157 */         z_power = entity.getPersistentData().m_128459_("z_power");
/* 158 */         dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 159 */         if (dis != 0.0D) {
/* 160 */           x_power /= dis;
/* 161 */           y_power /= dis;
/* 162 */           z_power /= dis;
/*     */         } 
/* 164 */         x_pos = entity.m_20185_();
/* 165 */         y_pos = entity.m_20186_();
/* 166 */         z_pos = entity.m_20189_();
/* 167 */         num1 = 0.0D;
/* 168 */         distance = 0.0D;
/* 169 */         for (int index1 = 0; index1 < (int)(1.0D + dis); index1++) {
/* 170 */           logic_a = false;
/* 171 */           num1++;
/* 172 */           if (num1 > 0.0D) {
/* 173 */             num1 = -2.0D;
/* 174 */             ParticleGeneratorCircleProcedure.execute(world, 18.0D * range, entity.getPersistentData().m_128459_("pitch"), 0.5D * range, 6.0D * range, 4.0D, x_pos, x_pos - x_power * range, y_pos, y_pos - y_power * range, entity
/* 175 */                 .getPersistentData().m_128459_("yaw"), z_pos, z_pos - z_power * range, "minecraft:cloud");
/*     */           } 
/* 177 */           if (!logic_a) {
/* 178 */             entity.getPersistentData().m_128347_("Damage", 26.0D * CNT6);
/* 179 */             entity.getPersistentData().m_128347_("knockback", 2.0D);
/* 180 */             entity.getPersistentData().m_128347_("Range", 4.0D * range);
/* 181 */             entity.getPersistentData().m_128347_("effect", 5.0D);
/* 182 */             entity.getPersistentData().m_128379_("attack", true);
/* 183 */             RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 184 */             entity.getPersistentData().m_128347_("knockback", 2.0D);
/* 185 */             entity.getPersistentData().m_128347_("Range", 4.0D * range);
/* 186 */             KnockbackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */             
/* 188 */             Vec3 _center = new Vec3(x_pos, y_pos + entity.m_20206_() * 0.5D, z_pos);
/* 189 */             List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(entity.getPersistentData().m_128459_("Range") / 2.0D), e -> true);
/* 190 */             for (Entity entityiterator : _entfound) {
/* 191 */               if (entity != entityiterator && 
/* 192 */                 entityiterator instanceof LivingEntity && 
/* 193 */                 entityiterator.m_6084_() && !entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))) && 
/* 194 */                 LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 195 */                 logic_a = true;
/* 196 */                 distance = GetDistanceIteratorProcedure.execute(entity, entityiterator);
/*     */ 
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 205 */           if (logic_a) {
/*     */             break;
/*     */           }
/* 208 */           logic_a = true;
/* 209 */           if (!InsideSolidCalculateProcedure.execute(world, x_pos + x_power, y_pos, z_pos, entity.m_20206_(), entity.m_20205_())) {
/* 210 */             logic_a = false;
/* 211 */             x_pos += x_power;
/*     */           } 
/* 213 */           if (!InsideSolidCalculateProcedure.execute(world, x_pos, y_pos + y_power, z_pos, entity.m_20206_(), entity.m_20205_())) {
/* 214 */             logic_a = false;
/* 215 */             y_pos += y_power;
/*     */           } 
/* 217 */           if (!InsideSolidCalculateProcedure.execute(world, x_pos, y_pos, z_pos + z_power, entity.m_20206_(), entity.m_20205_())) {
/* 218 */             logic_a = false;
/* 219 */             z_pos += z_power;
/*     */           } 
/* 221 */           if (logic_a) {
/* 222 */             logic_a = false;
/*     */             break;
/*     */           } 
/*     */         } 
/* 226 */         entity.getPersistentData().m_128379_("attack", true);
/*     */ 
/*     */         
/* 229 */         Entity _ent = entity;
/* 230 */         _ent.m_6021_(x_pos, y_pos, z_pos);
/* 231 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 232 */           _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 234 */         StepBlockProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity, entity.getPersistentData().m_128459_("x_power"), entity.getPersistentData().m_128459_("y_power"), entity
/* 235 */             .getPersistentData().m_128459_("z_power"));
/* 236 */         entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power"), entity.getPersistentData().m_128459_("y_power"), entity.getPersistentData().m_128459_("z_power")));
/*     */         
/* 238 */         if (world instanceof Level) { Level _level = (Level)world;
/* 239 */           if (!_level.m_5776_()) {
/* 240 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 0.5F);
/*     */           } else {
/* 242 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 0.5F, false);
/*     */           }  }
/*     */         
/* 245 */         if (world instanceof Level) { Level _level = (Level)world;
/* 246 */           if (!_level.m_5776_()) {
/* 247 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 0.75F);
/*     */           } else {
/* 249 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 0.75F, false);
/*     */           }  }
/*     */       
/*     */       } 
/* 253 */       if (livingEntity instanceof LivingEntity) {
/*     */         
/* 255 */         Entity _ent = entity;
/* 256 */         _ent.m_146922_((float)entity.getPersistentData().m_128459_("yaw"));
/* 257 */         _ent.m_146926_((float)entity.getPersistentData().m_128459_("pitch"));
/* 258 */         _ent.m_5618_(_ent.m_146908_());
/* 259 */         _ent.m_5616_(_ent.m_146908_());
/* 260 */         _ent.f_19859_ = _ent.m_146908_();
/* 261 */         _ent.f_19860_ = _ent.m_146909_();
/* 262 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 263 */           _entity.f_20884_ = _entity.m_146908_();
/* 264 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } 
/*     */       
/* 268 */       if (entity.getPersistentData().m_128459_("cnt10") == 26.0D) {
/* 269 */         entity.getPersistentData().m_128347_("x_knockback", entity.getPersistentData().m_128459_("x_power"));
/* 270 */         entity.getPersistentData().m_128347_("y_knockback", entity.getPersistentData().m_128459_("y_power"));
/* 271 */         entity.getPersistentData().m_128347_("z_knockback", entity.getPersistentData().m_128459_("z_power"));
/* 272 */         x_pos = entity.m_20185_();
/* 273 */         y_pos = entity.m_20186_();
/* 274 */         z_pos = entity.m_20189_();
/* 275 */         if (entity.getPersistentData().m_128459_("cnt10") == 20.0D) {
/* 276 */           if (world instanceof Level) { Level _level = (Level)world;
/* 277 */             if (!_level.m_5776_()) {
/* 278 */               _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 0.5F);
/*     */             } else {
/* 280 */               _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 0.5F, false);
/*     */             }  }
/*     */           
/* 283 */           if (world instanceof Level) { Level _level = (Level)world;
/* 284 */             if (!_level.m_5776_()) {
/* 285 */               _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 0.75F);
/*     */             } else {
/* 287 */               _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(2.0D * range), 0.75F, false);
/*     */             }  }
/*     */           
/* 290 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 291 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, (int)(25.0D * range), 0.1D * range, 0.1D * range, 0.1D * range, 2.0D); }
/*     */         
/* 293 */         }  entity.getPersistentData().m_128347_("Damage", 26.0D * CNT6);
/* 294 */         entity.getPersistentData().m_128347_("knockback", 2.0D);
/* 295 */         entity.getPersistentData().m_128347_("Range", 8.0D * range);
/* 296 */         entity.getPersistentData().m_128347_("effect", 5.0D);
/* 297 */         entity.getPersistentData().m_128379_("attack", true);
/* 298 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 299 */         entity.getPersistentData().m_128347_("knockback", 2.0D);
/* 300 */         entity.getPersistentData().m_128347_("Range", 8.0D * range);
/* 301 */         KnockbackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 302 */         d = Math.sqrt(entity.getPersistentData().m_128459_("Damage"));
/* 303 */         entity.getPersistentData().m_128347_("BlockDamage", Math.max(d * 0.25D, 1.0D));
/* 304 */         entity.getPersistentData().m_128347_("BlockRange", Math.max(1.0D * range, Math.max(d * 0.5D, 1.0D)));
/* 305 */         BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 306 */         entity.getPersistentData().m_128347_("knockback", 2.0D);
/* 307 */         entity.getPersistentData().m_128347_("Range", Math.max(2.0D * range, Math.max(d * 1.0D, 2.0D)));
/* 308 */         KnockbackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */       } 
/* 310 */       entity.getPersistentData().m_128347_("x_knockback", 0.0D);
/* 311 */       entity.getPersistentData().m_128347_("y_knockback", 0.0D);
/* 312 */       entity.getPersistentData().m_128347_("z_knockback", 0.0D);
/* 313 */       if (entity.getPersistentData().m_128459_("cnt10") > 30.0D)
/* 314 */         entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SpeedIsPowerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */