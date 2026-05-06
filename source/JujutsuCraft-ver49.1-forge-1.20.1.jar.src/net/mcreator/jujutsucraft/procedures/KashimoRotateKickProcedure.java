/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.EntityAttackSlashEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.tags.TagKey;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class KashimoRotateKickProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  37 */     if (entity == null)
/*     */       return; 
/*  39 */     ItemStack item_b = ItemStack.f_41583_;
/*  40 */     ItemStack item_a = ItemStack.f_41583_;
/*  41 */     Entity target_entity = null;
/*  42 */     boolean sword = false;
/*  43 */     boolean logic_a = false;
/*  44 */     double old_cnt1 = 0.0D;
/*  45 */     double old_skill = 0.0D;
/*  46 */     double distance = 0.0D;
/*  47 */     double range = 0.0D;
/*  48 */     double x_pos = 0.0D;
/*  49 */     double pitch = 0.0D;
/*  50 */     double y_pos = 0.0D;
/*  51 */     double z_pos = 0.0D;
/*  52 */     double yaw = 0.0D;
/*  53 */     double dis = 0.0D;
/*  54 */     double yaw1 = 0.0D;
/*  55 */     double pitch1 = 0.0D;
/*  56 */     double y_power = 0.0D;
/*  57 */     double z_power = 0.0D;
/*  58 */     double x_power = 0.0D;
/*  59 */     entity.getPersistentData().m_128347_("cnt1", Math.max(entity.getPersistentData().m_128459_("cnt1") + 1.0D, 10.0D));
/*  60 */     entity.getPersistentData().m_128347_("cnt5", entity.getPersistentData().m_128459_("cnt5") + 1.0D);
/*  61 */     Mob _mobEnt = (Mob)entity; LivingEntity livingEntity = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/*  62 */     if (livingEntity instanceof LivingEntity) {
/*  63 */       RotateEntityProcedure.execute(livingEntity.m_20185_(), livingEntity.m_20186_() + livingEntity.m_20206_() * 0.5D, livingEntity.m_20189_(), entity);
/*     */     }
/*  65 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  66 */     sword = LogicSwordProcedure.execute(entity);
/*  67 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  68 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 2, 2, false, false));  }
/*  69 */      if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  70 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  71 */      entity.m_20256_(new Vec3(entity.m_20184_().m_7096_() * 0.5D, Math.min(entity.m_20184_().m_7098_() * 0.5D, Math.min(entity.m_20184_().m_7098_(), 0.1D)), entity.m_20184_().m_7094_() * 0.5D));
/*  72 */     old_cnt1 = entity.getPersistentData().m_128459_("cnt1");
/*  73 */     old_skill = entity.getPersistentData().m_128459_("skill");
/*  74 */     yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  75 */     pitch = Math.toRadians(entity.m_146909_());
/*  76 */     distance = (0.0F + entity.m_20205_());
/*  77 */     x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/*  78 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * distance;
/*  79 */     z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/*  80 */     if (entity.getPersistentData().m_128459_("cnt5") <= 100.0D) {
/*     */       
/*  82 */       LivingEntity _livEnt = (LivingEntity)entity; item_a = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_().m_41777_();
/*  83 */       _livEnt = (LivingEntity)entity; item_b = ((entity instanceof LivingEntity) ? _livEnt.m_21206_() : ItemStack.f_41583_).m_41777_().m_41777_();
/*  84 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  85 */         ItemStack _setstack = ItemStack.f_41583_.m_41777_();
/*  86 */         _setstack.m_41764_(1);
/*  87 */         _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/*  88 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  89 */           _player.m_150109_().m_6596_(); }
/*     */          }
/*  91 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  92 */         ItemStack _setstack = ItemStack.f_41583_.m_41777_();
/*  93 */         _setstack.m_41764_(1);
/*  94 */         _entity.m_21008_(InteractionHand.OFF_HAND, _setstack);
/*  95 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  96 */           _player.m_150109_().m_6596_(); }
/*     */          }
/*     */       
/*  99 */       if (entity.getPersistentData().m_128459_("cnt5") == 1.0D) {
/* 100 */         if (entity instanceof LivingEntity) { LivingEntity _livingEntity37 = (LivingEntity)entity; if (_livingEntity37.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/* 101 */             _livingEntity37.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-6.0D);  }
/* 102 */          if (entity instanceof LivingEntity) { LivingEntity _livingEntity38 = (LivingEntity)entity; if (_livingEntity38.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/* 103 */             _livingEntity38.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(1.0D);  }
/* 104 */          PlayAnimationProcedure.execute(world, entity);
/* 105 */         if (world instanceof Level) { Level _level = (Level)world;
/* 106 */           if (!_level.m_5776_()) {
/* 107 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.gravel.step")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */           } else {
/* 109 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.gravel.step")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */           }  }
/*     */         
/* 112 */         if (world instanceof Level) { Level _level = (Level)world;
/* 113 */           if (!_level.m_5776_()) {
/* 114 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.gravel.step")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */           } else {
/* 116 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.gravel.step")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */           }  }
/*     */         
/* 119 */         entity.getPersistentData().m_128347_("Damage", 6.0D);
/* 120 */         DamageFixProcedure.execute(entity);
/*     */       } 
/* 122 */       if (entity.getPersistentData().m_128459_("cnt5") >= 5.0D && entity.getPersistentData().m_128459_("cnt5") < 10.0D) {
/* 123 */         if (entity.getPersistentData().m_128459_("cnt5") == 5.0D) {
/* 124 */           if (world instanceof Level) { Level _level = (Level)world;
/* 125 */             if (_level.m_5776_()) {
/* 126 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */             } }
/*     */           
/* 129 */           entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/* 130 */           entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/* 131 */           entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/*     */         } 
/* 133 */         yaw1 = entity.m_146908_();
/* 134 */         pitch1 = entity.m_146909_();
/*     */         
/* 136 */         Entity _ent = entity;
/* 137 */         _ent.m_146922_((float)(yaw1 + (entity.getPersistentData().m_128459_("cnt5") - 4.0D) * 45.0D));
/* 138 */         _ent.m_146926_(0.0F);
/* 139 */         _ent.m_5618_(_ent.m_146908_());
/* 140 */         _ent.m_5616_(_ent.m_146908_());
/* 141 */         _ent.f_19859_ = _ent.m_146908_();
/* 142 */         _ent.f_19860_ = _ent.m_146909_();
/* 143 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 144 */           _entity.f_20884_ = _entity.m_146908_();
/* 145 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */         
/* 148 */         range = ReturnEntitySizeProcedure.execute(entity);
/* 149 */         range *= range;
/* 150 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 151 */         pitch = Math.toRadians(entity.m_146909_());
/* 152 */         dis = 2.5D * range;
/* 153 */         x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * dis;
/* 154 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D + Math.sin(pitch) * -1.0D * dis;
/* 155 */         z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * dis;
/* 156 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 157 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_ATTACK_SLASH.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 158 */           if (entityinstance != null) {
/* 159 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 160 */             SetRangedAmmoProcedure.execute(entity, entityinstance);
/*     */             
/* 162 */             Entity entity1 = entityinstance;
/* 163 */             if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/* 164 */               entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1
/* 165 */                     .m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "data merge entity @s {Invulnerable:1b,NoAI:1b}");
/*     */             }
/*     */ 
/*     */             
/* 169 */             entity1 = entityinstance;
/* 170 */             entity1.m_146922_(entity.m_146908_());
/* 171 */             entity1.m_146926_(entity.m_146909_());
/* 172 */             entity1.m_5618_(entity1.m_146908_());
/* 173 */             entity1.m_5616_(entity1.m_146908_());
/* 174 */             entity1.f_19859_ = entity1.m_146908_();
/* 175 */             entity1.f_19860_ = entity1.m_146909_();
/* 176 */             if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/* 177 */               _entity.f_20884_ = _entity.m_146908_();
/* 178 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/* 181 */             if (entityinstance instanceof EntityAttackSlashEntity) { EntityAttackSlashEntity animatable = (EntityAttackSlashEntity)entityinstance;
/* 182 */               animatable.setTexture("slash_white"); }
/* 183 */              if (entityinstance instanceof EntityAttackSlashEntity) {
/* 184 */               PlayAnimationEntity2Procedure.execute(entityinstance, "idle1");
/*     */             }
/* 186 */             if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity74 = (LivingEntity)entityinstance; if (_livingEntity74.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 187 */                 _livingEntity74.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(3.0D * range);  }
/*     */             
/* 189 */             entity1 = entityinstance;
/* 190 */             entity1.m_6021_(x_pos, y_pos, z_pos);
/* 191 */             if (entity1 instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)entity1;
/* 192 */               _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, entity1.m_146908_(), entity1.m_146909_()); }
/*     */             
/* 194 */             _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */         
/* 197 */         if (world instanceof Level) { Level _level = (Level)world;
/* 198 */           if (!_level.m_5776_()) {
/* 199 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(range * 1.0D), 1.0F);
/*     */           } else {
/* 201 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(range * 1.0D), 1.0F, false);
/*     */           }  }
/*     */ 
/*     */         
/* 205 */         _ent = entity;
/* 206 */         _ent.m_146922_((float)yaw1);
/* 207 */         _ent.m_146926_((float)pitch1);
/* 208 */         _ent.m_5618_(_ent.m_146908_());
/* 209 */         _ent.m_5616_(_ent.m_146908_());
/* 210 */         _ent.f_19859_ = _ent.m_146908_();
/* 211 */         _ent.f_19860_ = _ent.m_146909_();
/* 212 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 213 */           _entity.f_20884_ = _entity.m_146908_();
/* 214 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */         
/* 217 */         if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/* 218 */           x_power = entity.getPersistentData().m_128459_("x_power") * 1.0D;
/* 219 */           y_power = entity.getPersistentData().m_128459_("y_power") * 1.0D;
/* 220 */           z_power = entity.getPersistentData().m_128459_("z_power") * 1.0D;
/* 221 */           entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 222 */           StepBlockProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity, x_power, y_power, z_power);
/* 223 */           dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 224 */           if (dis != 0.0D) {
/* 225 */             x_power /= dis;
/* 226 */             y_power /= dis;
/* 227 */             z_power /= dis;
/*     */           } 
/* 229 */           x_pos = entity.m_20185_();
/* 230 */           y_pos = entity.m_20186_();
/* 231 */           z_pos = entity.m_20189_();
/* 232 */           for (int index0 = 0; index0 < (int)Math.max(dis, 1.0D); index0++) {
/*     */             
/* 234 */             Vec3 _center = new Vec3(x_pos, y_pos + entity.m_20206_() * 0.5D, z_pos);
/* 235 */             List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(entity.getPersistentData().m_128459_("Range") / 2.0D), e -> true);
/* 236 */             for (Entity entityiterator : _entfound) {
/* 237 */               if (entity != entityiterator && 
/* 238 */                 entityiterator instanceof LivingEntity && 
/* 239 */                 entityiterator.m_6084_() && !entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))) && 
/* 240 */                 LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 241 */                 logic_a = true;
/* 242 */                 distance = GetDistanceIteratorProcedure.execute(entity, entityiterator);
/*     */ 
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */ 
/*     */             
/* 250 */             if (logic_a) {
/*     */               break;
/*     */             }
/* 253 */             x_pos += x_power;
/* 254 */             y_pos += y_power;
/* 255 */             z_pos += z_power;
/*     */           } 
/* 257 */           entity.getPersistentData().m_128379_("attack", true);
/* 258 */           if (logic_a) {
/* 259 */             if (Math.round(distance) >= 1L) {
/* 260 */               x_pos = entity.m_20185_();
/* 261 */               y_pos = entity.m_20186_();
/* 262 */               z_pos = entity.m_20189_();
/* 263 */               for (int index1 = 0; index1 < (int)Math.round(distance); index1++) {
/* 264 */                 logic_a = true;
/* 265 */                 if (!InsideSolidCalculateProcedure.execute(world, x_pos + x_power, y_pos, z_pos, entity.m_20206_(), entity.m_20205_())) {
/* 266 */                   logic_a = false;
/* 267 */                   x_pos += x_power;
/*     */                 } 
/* 269 */                 if (!InsideSolidCalculateProcedure.execute(world, x_pos, y_pos + y_power, z_pos, entity.m_20206_(), entity.m_20205_())) {
/* 270 */                   logic_a = false;
/* 271 */                   y_pos += y_power;
/*     */                 } 
/* 273 */                 if (!InsideSolidCalculateProcedure.execute(world, x_pos, y_pos, z_pos + z_power, entity.m_20206_(), entity.m_20205_())) {
/* 274 */                   logic_a = false;
/* 275 */                   z_pos += z_power;
/*     */                 } 
/* 277 */                 if (logic_a) {
/*     */                   break;
/*     */                 }
/*     */               } 
/*     */               
/* 282 */               Entity entity1 = entity;
/* 283 */               entity1.m_6021_(x_pos, y_pos, z_pos);
/* 284 */               if (entity1 instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)entity1;
/* 285 */                 _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, entity1.m_146908_(), entity1.m_146909_()); }
/*     */             
/*     */             } 
/* 288 */             logic_a = true;
/*     */           } 
/* 290 */           if (logic_a || entity.getPersistentData().m_128459_("cnt5") >= 9.0D) {
/* 291 */             entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 292 */             entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */           } 
/*     */         } 
/*     */       } 
/* 296 */       if (entity.getPersistentData().m_128459_("cnt5") >= 10.0D) {
/* 297 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 298 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 9, false, false));  }
/* 299 */          entity.getPersistentData().m_128347_("cnt2", 0.0D);
/* 300 */         entity.getPersistentData().m_128347_("cnt5", Math.max(entity.getPersistentData().m_128459_("cnt5"), 100.0D));
/* 301 */         entity.getPersistentData().m_128347_("cnt6", Math.max(entity.getPersistentData().m_128459_("cnt6"), 3.5D));
/* 302 */         if (entity instanceof LivingEntity) { LivingEntity _livingEntity119 = (LivingEntity)entity; if (_livingEntity119.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/* 303 */             _livingEntity119.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(1.0D);  }
/* 304 */          AttackStrongPunchProcedure.execute(world, x, y, z, entity);
/* 305 */         if (entity instanceof LivingEntity) { LivingEntity _livingEntity120 = (LivingEntity)entity; if (_livingEntity120.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/* 306 */             _livingEntity120.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(0.0D);  }
/*     */       
/*     */       } 
/* 309 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 310 */         ItemStack _setstack = item_a.m_41777_();
/* 311 */         _setstack.m_41764_(item_a.m_41613_());
/* 312 */         _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 313 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 314 */           _player.m_150109_().m_6596_(); }
/*     */          }
/* 316 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 317 */         ItemStack _setstack = item_b.m_41777_();
/* 318 */         _setstack.m_41764_(item_b.m_41613_());
/* 319 */         _entity.m_21008_(InteractionHand.OFF_HAND, _setstack);
/* 320 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 321 */           _player.m_150109_().m_6596_(); }
/*     */          }
/*     */       
/* 324 */       entity.getPersistentData().m_128347_("cnt1", old_cnt1);
/* 325 */       entity.getPersistentData().m_128347_("skill", old_skill);
/*     */     }
/* 327 */     else if (entity.getPersistentData().m_128459_("cnt5") > 110.0D) {
/* 328 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KashimoRotateKickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */