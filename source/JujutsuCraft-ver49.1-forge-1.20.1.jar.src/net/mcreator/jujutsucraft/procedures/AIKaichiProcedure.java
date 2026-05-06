/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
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
/*     */ public class AIKaichiProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     Entity entity_a = null;
/*  30 */     boolean logic_attack = false;
/*  31 */     boolean skull = false;
/*  32 */     boolean logic_a = false;
/*  33 */     double y_power = 0.0D;
/*  34 */     double z_power = 0.0D;
/*  35 */     double x_power = 0.0D;
/*  36 */     double loop_num = 0.0D;
/*  37 */     double x_pos = 0.0D;
/*  38 */     double y_pos = 0.0D;
/*  39 */     double z_pos = 0.0D;
/*  40 */     double dis = 0.0D;
/*  41 */     double speed = 0.0D;
/*  42 */     double size = 0.0D;
/*  43 */     double pitch = 0.0D;
/*  44 */     double pitch_cal = 0.0D;
/*  45 */     double yaw = 0.0D;
/*  46 */     double yaw_cal = 0.0D;
/*  47 */     entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  48 */     if (entity.getPersistentData().m_128459_("cnt_life") > 10.0D) {
/*  49 */       if (entity instanceof net.mcreator.jujutsucraft.entity.KaichiEntity) {
/*  50 */         PlayAnimationEntity2Procedure.execute(entity, "spin");
/*     */       }
/*  52 */       if (world instanceof Level) { Level _level = (Level)world;
/*  53 */         if (!_level.m_5776_()) {
/*  54 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 2.0F);
/*     */         } else {
/*  56 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 2.0F, false);
/*     */         }  }
/*     */     
/*     */     } 
/*  60 */     size = ReturnEntitySizeProcedure.execute(entity);
/*  61 */     x_pos = entity.m_20185_();
/*  62 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  63 */     z_pos = entity.m_20189_();
/*  64 */     if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/*  65 */       logic_attack = false;
/*  66 */       entity.getPersistentData().m_128379_("Stop", false);
/*  67 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  68 */         LogicOwnerExistProcedure.execute(world, entity)) {
/*  69 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  70 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged") && entity_a.getPersistentData().m_128459_("skill") > 0.0D) {
/*  71 */           logic_attack = true;
/*  72 */           entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */           
/*  74 */           Entity _ent = entity;
/*  75 */           _ent.m_146922_(entity_a.m_146908_());
/*  76 */           _ent.m_146926_(entity_a.m_146909_());
/*  77 */           _ent.m_5618_(_ent.m_146908_());
/*  78 */           _ent.m_5616_(_ent.m_146908_());
/*  79 */           _ent.f_19859_ = _ent.m_146908_();
/*  80 */           _ent.f_19860_ = _ent.m_146909_();
/*  81 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  82 */             _entity.f_20884_ = _entity.m_146908_();
/*  83 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/*  86 */           entity.getPersistentData().m_128347_("x_power", entity_a.getPersistentData().m_128459_("x_power"));
/*  87 */           entity.getPersistentData().m_128347_("y_power", entity_a.getPersistentData().m_128459_("y_power"));
/*  88 */           entity.getPersistentData().m_128347_("z_power", entity_a.getPersistentData().m_128459_("z_power"));
/*     */           
/*  90 */           _ent = entity;
/*  91 */           _ent.m_6021_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"));
/*  92 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  93 */             _serverPlayer.f_8906_.m_9774_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"), _ent.m_146908_(), _ent
/*  94 */                 .m_146909_()); }
/*     */           
/*  96 */           if (!entity.m_6084_()) {
/*  97 */             entity_a.getPersistentData().m_128347_("skill", 0.0D);
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 102 */       if (!logic_attack || !entity.m_6084_()) {
/* 103 */         entity.getPersistentData().m_128347_("cnt3", 1.0D);
/* 104 */         if (world instanceof Level) { Level _level = (Level)world;
/* 105 */           if (!_level.m_5776_()) {
/* 106 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/* 108 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */         
/* 111 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 112 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), 10, 0.25D, 0.25D, 0.25D, 0.5D); }
/*     */       
/* 114 */       }  if (entity.getPersistentData().m_128459_("cnt_life") > 10.0D) {
/* 115 */         entity.getPersistentData().m_128347_("Damage", 6.0D);
/* 116 */         entity.getPersistentData().m_128347_("Range", 2.0D * size);
/* 117 */         entity.getPersistentData().m_128347_("knockback", 0.25D);
/* 118 */         entity.getPersistentData().m_128347_("effect", 1.0D);
/* 119 */         RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/*     */       } 
/*     */     } else {
/* 122 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 123 */       if (!entity.getPersistentData().m_128471_("Stop")) {
/* 124 */         x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/* 125 */         y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/* 126 */         z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/* 127 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/* 128 */           LogicOwnerExistProcedure.execute(world, entity)) {
/* 129 */           entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 130 */           if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/* 131 */             Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/* 132 */               Mob mob = (Mob)entity_a;
/* 133 */               mob = (Mob)entity_a;
/* 134 */               mob = (Mob)entity_a; mob = (Mob)entity_a;
/* 135 */               mob = (Mob)entity_a;
/* 136 */               x_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123341_();
/* 137 */               mob = (Mob)entity_a;
/* 138 */               mob = (Mob)entity_a;
/* 139 */               mob = (Mob)entity_a; mob = (Mob)entity_a;
/* 140 */               mob = (Mob)entity_a;
/* 141 */               y_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123342_();
/* 142 */               mob = (Mob)entity_a;
/* 143 */               mob = (Mob)entity_a;
/* 144 */               mob = (Mob)entity_a; mob = (Mob)entity_a;
/* 145 */               mob = (Mob)entity_a;
/* 146 */               z_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123343_();
/*     */             } else {
/* 148 */               dis = 8.0D;
/* 149 */               logic_a = false;
/* 150 */               for (int index0 = 0; index0 < 8; index0++) {
/*     */                 
/* 152 */                 x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */                 
/* 154 */                 y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */                 
/* 156 */                 z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/*     */                 
/* 158 */                 Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 159 */                 List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(8.0D), e -> true);
/* 160 */                 for (Entity entityiterator : _entfound) {
/* 161 */                   if (entity != entityiterator && 
/* 162 */                     LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 163 */                     logic_a = true;
/* 164 */                     x_pos = entityiterator.m_20185_();
/* 165 */                     y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 166 */                     z_pos = entityiterator.m_20189_();
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } 
/*     */                 
/* 172 */                 dis += 8.0D;
/* 173 */                 if (logic_a) {
/*     */                   break;
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 181 */         x_power = entity.m_20185_() - x_pos;
/* 182 */         y_power = entity.m_20186_() - y_pos;
/* 183 */         z_power = entity.m_20189_() - z_pos;
/* 184 */         dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 185 */         if (dis > 10.0D && (
/* 186 */           entity.getPersistentData().m_128459_("cnt1") % 3.0D == 1.0D || dis > 32.0D)) {
/* 187 */           RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 188 */           yaw = (entity.m_146908_() % 360.0F);
/* 189 */           pitch = entity.m_146909_();
/* 190 */           if (entity.getPersistentData().m_128459_("cnt1") % 9.0D != 1.0D && dis <= 32.0D) {
/* 191 */             for (int index1 = 0; index1 < 32; index1++) {
/*     */               
/* 193 */               Entity _ent = entity;
/* 194 */               _ent.m_146922_((float)((yaw + (Math.random() - 0.5D) * 90.0D) % 360.0D));
/* 195 */               _ent.m_146926_((float)(pitch + (Math.random() - 0.5D) * 45.0D));
/* 196 */               _ent.m_5618_(_ent.m_146908_());
/* 197 */               _ent.m_5616_(_ent.m_146908_());
/* 198 */               _ent.f_19859_ = _ent.m_146908_();
/* 199 */               _ent.f_19860_ = _ent.m_146909_();
/* 200 */               if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 201 */                 _entity.f_20884_ = _entity.m_146908_();
/* 202 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/* 205 */               if (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(16.0D)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity))
/* 206 */                 .m_6662_() != HitResult.Type.BLOCK) {
/*     */                 break;
/*     */               }
/*     */             } 
/*     */           }
/* 211 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 212 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), 4, 0.25D, 0.25D, 0.25D, 0.2D); }
/*     */         
/*     */         } 
/* 215 */         speed = 6.0D;
/* 216 */         entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * speed);
/* 217 */         entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * speed);
/* 218 */         entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * speed);
/* 219 */         x_power = entity.getPersistentData().m_128459_("x_power");
/* 220 */         y_power = entity.getPersistentData().m_128459_("y_power");
/* 221 */         z_power = entity.getPersistentData().m_128459_("z_power");
/* 222 */         entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 223 */         dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 224 */         if (dis > 1.0D) {
/* 225 */           x_power /= dis;
/* 226 */           y_power /= dis;
/* 227 */           z_power /= dis;
/*     */         } else {
/* 229 */           dis = 1.0D;
/*     */         } 
/* 231 */         x_pos = entity.m_20185_();
/* 232 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 233 */         z_pos = entity.m_20189_();
/* 234 */         for (int index2 = 0; index2 < (int)Math.round(dis); index2++) {
/* 235 */           entity.getPersistentData().m_128347_("Damage", 15.0D);
/* 236 */           entity.getPersistentData().m_128347_("Range", 3.0D * size);
/* 237 */           entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 238 */           entity.getPersistentData().m_128347_("effect", 1.0D);
/* 239 */           entity.getPersistentData().m_128379_("attack", true);
/* 240 */           RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/*     */           
/* 242 */           Entity _ent = entity;
/* 243 */           _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_());
/* 244 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 245 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/* 247 */           if (entity.m_5830_()) {
/*     */             
/* 249 */             _ent = entity;
/* 250 */             _ent.m_6021_(entity.m_20185_() - x_power, entity.m_20186_(), entity.m_20189_());
/* 251 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 252 */               _serverPlayer.f_8906_.m_9774_(entity.m_20185_() - x_power, entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/*     */           } 
/*     */           
/* 256 */           _ent = entity;
/* 257 */           _ent.m_6021_(entity.m_20185_(), entity.m_20186_() + y_power, entity.m_20189_());
/* 258 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 259 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() + y_power, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/* 261 */           if (entity.m_5830_()) {
/*     */             
/* 263 */             _ent = entity;
/* 264 */             _ent.m_6021_(entity.m_20185_(), entity.m_20186_() - y_power, entity.m_20189_());
/* 265 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 266 */               _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() - y_power, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/*     */           } 
/*     */           
/* 270 */           _ent = entity;
/* 271 */           _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() + z_power);
/* 272 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 273 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/* 275 */           if (entity.m_5830_()) {
/*     */             
/* 277 */             _ent = entity;
/* 278 */             _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() - z_power);
/* 279 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 280 */               _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() - z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/*     */           } 
/*     */         } 
/* 284 */         entity.getPersistentData().m_128347_("BlockRange", 1.0D * size);
/* 285 */         entity.getPersistentData().m_128347_("BlockDamage", 4.0D * (1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.15D));
/* 286 */         entity.getPersistentData().m_128379_("noParticle", true);
/* 287 */         BlockDestroyAllDirectionProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/* 288 */         BulletDomainHit2Procedure.execute(world, entity);
/*     */       } else {
/* 290 */         entity.getPersistentData().m_128379_("Stop", true);
/*     */       } 
/* 292 */       if (entity.getPersistentData().m_128459_("cnt1") > 50.0D && 
/* 293 */         !entity.m_9236_().m_5776_())
/* 294 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIKaichiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */