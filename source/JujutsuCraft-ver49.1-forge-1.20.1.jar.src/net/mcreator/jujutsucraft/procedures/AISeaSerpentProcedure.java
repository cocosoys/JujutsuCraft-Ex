/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.HitResult;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AISeaSerpentProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  30 */     if (entity == null)
/*     */       return; 
/*  32 */     Entity entity_a = null;
/*  33 */     double z_pos = 0.0D;
/*  34 */     double y_pos = 0.0D;
/*  35 */     double x_pos = 0.0D;
/*  36 */     double y_power = 0.0D;
/*  37 */     double x_power = 0.0D;
/*  38 */     double dis = 0.0D;
/*  39 */     double yaw = 0.0D;
/*  40 */     double pitch = 0.0D;
/*  41 */     double yaw_cal = 0.0D;
/*  42 */     double pitch_cal = 0.0D;
/*  43 */     double z_power = 0.0D;
/*  44 */     double CNT6 = 0.0D;
/*  45 */     double entity_size = 0.0D;
/*  46 */     double strength = 0.0D;
/*  47 */     double speed = 0.0D;
/*  48 */     double size = 0.0D;
/*  49 */     boolean logic_a = false;
/*  50 */     boolean logic_b = false;
/*  51 */     boolean logic_c = false;
/*  52 */     boolean SUCCESS = false;
/*  53 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  54 */     x_pos = entity.m_20185_();
/*  55 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  56 */     z_pos = entity.m_20189_();
/*  57 */     if (entity.m_6084_()) {
/*  58 */       BulletDomainHit2Procedure.execute(world, entity);
/*  59 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  60 */       if (entity.getPersistentData().m_128459_("movement") == 1.0D) {
/*  61 */         AISeaSerpent2Procedure.execute(world, x, y, z, entity);
/*     */       } else {
/*  63 */         if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  64 */           x_power = entity.getPersistentData().m_128459_("x_power");
/*  65 */           y_power = entity.getPersistentData().m_128459_("y_power");
/*  66 */           z_power = entity.getPersistentData().m_128459_("z_power");
/*  67 */           for (int index0 = 0; index0 < 2; index0++) {
/*     */             
/*  69 */             Entity _ent = entity;
/*  70 */             _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power);
/*  71 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  72 */               _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */             
/*  74 */             if (entity.getPersistentData().m_128459_("cnt1") >= 8.0D && (
/*  75 */               !entity.m_5830_() || entity.getPersistentData().m_128459_("cnt1") >= 16.0D)) {
/*  76 */               x_pos = entity.m_20185_();
/*  77 */               y_pos = entity.m_20186_();
/*  78 */               z_pos = entity.m_20189_();
/*  79 */               if (world instanceof Level) { Level _level = (Level)world;
/*  80 */                 if (!_level.m_5776_()) {
/*  81 */                   _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 1.0F, (float)CNT6);
/*     */                 } else {
/*  83 */                   _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 1.0F, (float)CNT6, false);
/*     */                 }  }
/*     */               
/*  86 */               if (world instanceof Level) { Level _level = (Level)world;
/*  87 */                 if (!_level.m_5776_()) {
/*  88 */                   _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash")), SoundSource.NEUTRAL, 2.0F, (float)CNT6);
/*     */                 } else {
/*  90 */                   _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash")), SoundSource.NEUTRAL, 2.0F, (float)CNT6, false);
/*     */                 }  }
/*     */               
/*  93 */               if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  94 */                 _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_WATER.get(), x_pos, y_pos, z_pos, (int)((20.0F * entity.m_20205_()) * CNT6), 1.0D, 1.0D, 1.0D, 2.0D); }
/*  95 */                if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  96 */                 _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_WATER_2.get(), x_pos, y_pos, z_pos, (int)((20.0F * entity.m_20205_()) * CNT6), 1.0D, 1.0D, 1.0D, 1.0D); }
/*  97 */                entity.getPersistentData().m_128347_("cnt1", 0.0D);
/*  98 */               if (entity instanceof net.mcreator.jujutsucraft.entity.BathynomusGiganteusEntity) {
/*  99 */                 entity.getPersistentData().m_128347_("cnt2", 2.0D); break;
/*     */               } 
/* 101 */               entity.getPersistentData().m_128347_("cnt2", ((Math.random() < 0.3D) ? 2 : true));
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 108 */         if (entity.getPersistentData().m_128459_("cnt2") != 0.0D) {
/* 109 */           entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/* 110 */           size = ReturnEntitySizeProcedure.execute(entity);
/* 111 */           if (!entity.getPersistentData().m_128471_("Stop")) {
/* 112 */             if (!(entity instanceof net.mcreator.jujutsucraft.entity.BathynomusGiganteusEntity) || entity.getPersistentData().m_128459_("cnt1") < 15.0D) {
/* 113 */               dis = 32.0D;
/* 114 */               x_pos = entity.m_20185_() + (entity.m_20154_()).f_82479_ * dis;
/* 115 */               y_pos = entity.m_20186_() + entity.m_20206_() * 0.9D + (entity.m_20154_()).f_82480_ * dis;
/* 116 */               z_pos = entity.m_20189_() + (entity.m_20154_()).f_82481_ * dis;
/* 117 */               if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/* 118 */                 LogicOwnerExistProcedure.execute(world, entity)) {
/* 119 */                 entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 120 */                 if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/* 121 */                   LivingEntity livingEntity; Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/* 122 */                     Mob mob = (Mob)entity_a; livingEntity = (entity_a instanceof Mob) ? mob.m_5448_() : null;
/* 123 */                     x_pos = livingEntity.m_20185_();
/* 124 */                     y_pos = livingEntity.m_20186_() + livingEntity.m_20206_() * 0.5D;
/* 125 */                     z_pos = livingEntity.m_20189_();
/*     */                   } else {
/* 127 */                     dis = 8.0D;
/* 128 */                     logic_a = false;
/* 129 */                     for (int index1 = 0; index1 < 2; index1++) {
/* 130 */                       x_pos = livingEntity.m_20185_() + (livingEntity.m_20154_()).f_82479_ * dis;
/* 131 */                       y_pos = livingEntity.m_20186_() + livingEntity.m_20206_() * 0.9D + (livingEntity.m_20154_()).f_82480_ * dis;
/* 132 */                       z_pos = livingEntity.m_20189_() + (livingEntity.m_20154_()).f_82481_ * dis;
/*     */                       
/* 134 */                       Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 135 */                       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(12.0D), e -> true);
/* 136 */                       for (Entity entityiterator : _entfound) {
/* 137 */                         if (entity != entityiterator && 
/* 138 */                           LogicAttackProcedure.execute(world, (Entity)livingEntity, entityiterator)) {
/* 139 */                           logic_a = true;
/* 140 */                           x_pos = entityiterator.m_20185_();
/* 141 */                           y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 142 */                           z_pos = entityiterator.m_20189_();
/*     */                           
/*     */                           break;
/*     */                         } 
/*     */                       } 
/*     */                       
/* 148 */                       if (logic_a || livingEntity.m_9236_()
/* 149 */                         .m_45547_(new ClipContext(livingEntity.m_20299_(1.0F), livingEntity.m_20299_(1.0F).m_82549_(livingEntity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)livingEntity))
/* 150 */                         .m_6662_() == HitResult.Type.BLOCK) {
/*     */                         break;
/*     */                       }
/* 153 */                       dis += 16.0D;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */               
/* 159 */               yaw = (entity.m_146908_() % 360.0F);
/* 160 */               pitch = entity.m_146909_();
/* 161 */               RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 162 */               dis = Math.sqrt((entity.m_20185_() - x_pos) * (entity.m_20185_() - x_pos) + (entity.m_20186_() - y_pos) * (entity.m_20186_() - y_pos) + (entity.m_20189_() - z_pos) * (entity.m_20189_() - z_pos));
/* 163 */               if (dis < 0.0D || dis > 14.0D) {
/*     */                 
/* 165 */                 Entity _ent = entity;
/* 166 */                 _ent.m_146922_(entity.m_146908_() % 360.0F);
/* 167 */                 _ent.m_146926_(entity.m_146909_());
/* 168 */                 _ent.m_5618_(_ent.m_146908_());
/* 169 */                 _ent.m_5616_(_ent.m_146908_());
/* 170 */                 _ent.f_19859_ = _ent.m_146908_();
/* 171 */                 _ent.f_19860_ = _ent.m_146909_();
/* 172 */                 if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 173 */                   _entity.f_20884_ = _entity.m_146908_();
/* 174 */                   _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */                 
/* 177 */                 yaw_cal = entity.m_146908_() - yaw;
/* 178 */                 yaw += Math.min(360.0D - Math.abs(yaw_cal), Math.abs(yaw_cal)) / (((yaw_cal >= 180.0D && yaw_cal < 360.0D) || (yaw_cal >= -180.0D && yaw_cal < 0.0D)) ? -6 : 6);
/* 179 */                 pitch = entity.m_146909_();
/*     */                 
/* 181 */                 _ent = entity;
/* 182 */                 _ent.m_146922_((float)yaw);
/* 183 */                 _ent.m_146926_((float)pitch);
/* 184 */                 _ent.m_5618_(_ent.m_146908_());
/* 185 */                 _ent.m_5616_(_ent.m_146908_());
/* 186 */                 _ent.f_19859_ = _ent.m_146908_();
/* 187 */                 _ent.f_19860_ = _ent.m_146909_();
/* 188 */                 if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 189 */                   _entity.f_20884_ = _entity.m_146908_();
/* 190 */                   _entity.f_20886_ = _entity.m_146908_(); }
/*     */               
/*     */               } 
/*     */             } 
/*     */ 
/*     */ 
/*     */             
/* 197 */             speed = (entity.getPersistentData().m_128459_("cnt_life") == 1.0D) ? 1.0D : Math.min(1.0D, 
/* 198 */                 Math.sqrt(entity.m_20184_().m_7096_() * entity.m_20184_().m_7096_() + entity.m_20184_().m_7098_() * entity.m_20184_().m_7098_() + entity.m_20184_().m_7094_() * entity.m_20184_().m_7094_()) + 0.2D);
/* 199 */             entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * speed);
/* 200 */             entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * speed);
/* 201 */             entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * speed);
/* 202 */             x_power = entity.getPersistentData().m_128459_("x_power");
/* 203 */             y_power = entity.getPersistentData().m_128459_("y_power");
/* 204 */             z_power = entity.getPersistentData().m_128459_("z_power");
/* 205 */             entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 206 */             dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 207 */             if (dis > 1.0D) {
/* 208 */               x_power /= dis;
/* 209 */               y_power /= dis;
/* 210 */               z_power /= dis;
/*     */             } else {
/* 212 */               dis = 1.0D;
/*     */             } 
/* 214 */             speed = Math.min(Math.sqrt(entity.m_20184_().m_7096_() * entity.m_20184_().m_7096_() + entity.m_20184_().m_7098_() * entity.m_20184_().m_7098_() + entity.m_20184_().m_7094_() * entity.m_20184_().m_7094_()), 3.0D);
/* 215 */             entity.getPersistentData().m_128347_("cnt_attack", entity.getPersistentData().m_128459_("cnt_attack") + 1.0D);
/* 216 */             for (int index2 = 0; index2 < (int)Math.round(dis); index2++) {
/* 217 */               logic_c = false;
/* 218 */               if (entity.getPersistentData().m_128459_("cnt_attack") > 0.0D) {
/* 219 */                 if (entity instanceof net.mcreator.jujutsucraft.entity.BathynomusGiganteusEntity) {
/* 220 */                   entity.getPersistentData().m_128347_("Damage", 18.0D * CNT6);
/* 221 */                 } else if (entity instanceof net.mcreator.jujutsucraft.entity.SeaSerpentMiniEntity) {
/* 222 */                   entity.getPersistentData().m_128347_("Damage", 9.0D * CNT6);
/*     */                 } else {
/* 224 */                   entity.getPersistentData().m_128347_("Damage", 13.5D * CNT6);
/*     */                 } 
/* 226 */                 entity.getPersistentData().m_128347_("knockback", 0.25D);
/* 227 */                 entity.getPersistentData().m_128347_("Range", Math.max(1.0F + entity.m_20205_(), 2.0F));
/* 228 */                 entity.getPersistentData().m_128347_("effect", 1.0D);
/* 229 */                 entity.getPersistentData().m_128379_("swing", true);
/* 230 */                 RangeAttackProcedure.execute(world, entity.m_20185_() + (entity.m_20154_()).f_82479_ * entity.m_20205_() * 0.25D, entity.m_20186_() + entity.m_20206_() * 0.5D + (entity.m_20154_()).f_82480_ * entity.m_20205_() * 0.25D, entity
/* 231 */                     .m_20189_() + (entity.m_20154_()).f_82481_ * entity.m_20205_() * 0.25D, entity);
/* 232 */                 if (entity.getPersistentData().m_128459_("cnt_attack") < 0.0D) {
/* 233 */                   if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 234 */                     _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/* 235 */                    logic_c = true;
/*     */                 } 
/*     */               } 
/* 238 */               if (entity.getPersistentData().m_128471_("Stop")) {
/* 239 */                 entity.getPersistentData().m_128379_("Stop", false);
/* 240 */                 logic_a = false;
/*     */                 break;
/*     */               } 
/* 243 */               logic_b = false;
/*     */               
/* 245 */               Entity _ent = entity;
/* 246 */               _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_());
/* 247 */               if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 248 */                 _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */               
/* 250 */               if (InsideSolidProcedure.execute(world, entity)) {
/*     */                 
/* 252 */                 _ent = entity;
/* 253 */                 _ent.m_6021_(entity.m_20185_() - x_power, entity.m_20186_(), entity.m_20189_());
/* 254 */                 if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 255 */                   _serverPlayer.f_8906_.m_9774_(entity.m_20185_() - x_power, entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */                 
/* 257 */                 logic_b = true;
/*     */               } 
/*     */               
/* 260 */               _ent = entity;
/* 261 */               _ent.m_6021_(entity.m_20185_(), entity.m_20186_() + y_power, entity.m_20189_());
/* 262 */               if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 263 */                 _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() + y_power, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */               
/* 265 */               if (InsideSolidProcedure.execute(world, entity)) {
/*     */                 
/* 267 */                 _ent = entity;
/* 268 */                 _ent.m_6021_(entity.m_20185_(), entity.m_20186_() - y_power, entity.m_20189_());
/* 269 */                 if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 270 */                   _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() - y_power, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */                 
/* 272 */                 logic_b = true;
/*     */               } 
/*     */               
/* 275 */               _ent = entity;
/* 276 */               _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() + z_power);
/* 277 */               if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 278 */                 _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */               
/* 280 */               if (InsideSolidProcedure.execute(world, entity)) {
/*     */                 
/* 282 */                 _ent = entity;
/* 283 */                 _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() - z_power);
/* 284 */                 if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 285 */                   _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() - z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */                 
/* 287 */                 logic_b = true;
/*     */               } 
/* 289 */               if ((entity.m_5830_() || logic_b) && (
/* 290 */                 entity.getPersistentData().m_128459_("cnt1") % 20.0D == 10.0D || logic_c)) {
/* 291 */                 if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 292 */                   _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/* 293 */                  entity.getPersistentData().m_128347_("BlockRange", (1.0F * entity.m_20205_()));
/* 294 */                 entity.getPersistentData().m_128347_("BlockDamage", Math.max(entity.m_20205_() * 0.5D * CNT6, 0.5D));
/* 295 */                 BlockDestroyAllDirectionProcedure.execute(world, entity.m_20185_() + (entity.m_20154_()).f_82479_ * entity.m_20205_() * 0.25D, entity
/* 296 */                     .m_20186_() + entity.m_20206_() * 0.5D + (entity.m_20154_()).f_82480_ * entity.m_20205_() * 0.25D, entity.m_20189_() + (entity.m_20154_()).f_82481_ * entity.m_20205_() * 0.25D, entity);
/*     */               } 
/*     */             } 
/*     */             
/* 300 */             entity.getPersistentData().m_128347_("x_knockback", 0.0D);
/* 301 */             entity.getPersistentData().m_128347_("y_knockback", 0.0D);
/* 302 */             entity.getPersistentData().m_128347_("z_knockback", 0.0D);
/*     */           } else {
/* 304 */             entity.getPersistentData().m_128379_("Stop", true);
/*     */           } 
/*     */         } 
/* 307 */         if (entity instanceof net.mcreator.jujutsucraft.entity.BathynomusGiganteusEntity) {
/* 308 */           if (entity.getPersistentData().m_128459_("cnt1") > 60.0D && 
/* 309 */             !entity.m_9236_().m_5776_()) {
/* 310 */             entity.m_146870_();
/*     */           }
/* 312 */         } else if (entity instanceof net.mcreator.jujutsucraft.entity.SeaSerpentMiniEntity) {
/* 313 */           if (entity.getPersistentData().m_128459_("cnt1") > 80.0D && 
/* 314 */             !entity.m_9236_().m_5776_()) {
/* 315 */             entity.m_146870_();
/*     */           }
/*     */         }
/* 318 */         else if (entity.getPersistentData().m_128459_("cnt1") > 80.0D && 
/* 319 */           !entity.m_9236_().m_5776_()) {
/* 320 */           entity.m_146870_();
/*     */         }
/*     */       
/*     */       }
/*     */     
/* 325 */     } else if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/* 326 */       entity.getPersistentData().m_128347_("cnt3", 1.0D);
/* 327 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 328 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x_pos, y_pos, z_pos, (int)(2.0F * (entity.m_20206_() + entity.m_20205_())), entity.m_20205_() * 0.1D, entity
/* 329 */             .m_20206_() * 0.1D, entity.m_20205_() * 0.1D, 1.0D); }
/* 330 */        if (world instanceof Level) { Level _level = (Level)world;
/* 331 */         if (!_level.m_5776_()) {
/* 332 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.5F, (float)(0.5D + Math.random()));
/*     */         } else {
/* 334 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.5F, (float)(0.5D + Math.random()), false);
/*     */         }  }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AISeaSerpentProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */