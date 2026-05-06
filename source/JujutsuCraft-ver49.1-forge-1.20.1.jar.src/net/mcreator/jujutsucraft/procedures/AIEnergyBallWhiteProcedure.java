/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIEnergyBallWhiteProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  26 */     if (entity == null)
/*     */       return; 
/*  28 */     Entity entity_a = null;
/*  29 */     double x_pos = 0.0D;
/*  30 */     double y_pos = 0.0D;
/*  31 */     double z_pos = 0.0D;
/*  32 */     double dis = 0.0D;
/*  33 */     double z_power = 0.0D;
/*  34 */     double y_power = 0.0D;
/*  35 */     double x_power = 0.0D;
/*  36 */     double speed = 0.0D;
/*  37 */     double CNT6 = 0.0D;
/*  38 */     double speed2 = 0.0D;
/*  39 */     double range_fix = 0.0D;
/*  40 */     double range = 0.0D;
/*  41 */     double d = 0.0D;
/*  42 */     boolean logic_attack = false;
/*  43 */     boolean granite = false;
/*  44 */     boolean energy_wave = false;
/*  45 */     boolean logic_b = false;
/*  46 */     boolean logic_a = false;
/*  47 */     boolean skull = false;
/*  48 */     boolean flame = false;
/*  49 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  50 */     x_pos = entity.m_20185_();
/*  51 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  52 */     z_pos = entity.m_20189_();
/*  53 */     energy_wave = (entity.getPersistentData().m_128459_("skill") >= 700.0D && entity.getPersistentData().m_128459_("skill") < 800.0D);
/*  54 */     granite = (entity.getPersistentData().m_128459_("skill") >= 1200.0D && entity.getPersistentData().m_128459_("skill") < 1300.0D);
/*  55 */     flame = (entity.getPersistentData().m_128459_("skill") >= 400.0D && entity.getPersistentData().m_128459_("skill") < 500.0D);
/*  56 */     entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  57 */     if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/*  58 */       logic_attack = false;
/*  59 */       entity.getPersistentData().m_128379_("Stop", false);
/*  60 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && energy_wave && 
/*  61 */         LogicOwnerExistProcedure.execute(world, entity)) {
/*  62 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  63 */           logic_attack = true;
/*  64 */           entity.getPersistentData().m_128347_("cnt6", Math.max(entity.getPersistentData().m_128459_("cnt6"), entity_a.getPersistentData().m_128459_("cnt6")));
/*  65 */           entity.getPersistentData().m_128347_("x_power", entity_a.getPersistentData().m_128459_("x_power"));
/*  66 */           entity.getPersistentData().m_128347_("y_power", entity_a.getPersistentData().m_128459_("y_power"));
/*  67 */           entity.getPersistentData().m_128347_("z_power", entity_a.getPersistentData().m_128459_("z_power"));
/*     */           
/*  69 */           Entity _ent = entity;
/*  70 */           _ent.m_146922_(entity_a.m_146908_());
/*  71 */           _ent.m_146926_(entity_a.m_146909_());
/*  72 */           _ent.m_5618_(_ent.m_146908_());
/*  73 */           _ent.m_5616_(_ent.m_146908_());
/*  74 */           _ent.f_19859_ = _ent.m_146908_();
/*  75 */           _ent.f_19860_ = _ent.m_146909_();
/*  76 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  77 */             _entity.f_20884_ = _entity.m_146908_();
/*  78 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */           
/*  82 */           _ent = entity;
/*  83 */           _ent.m_6021_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"));
/*  84 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  85 */             _serverPlayer.f_8906_.m_9774_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"), _ent.m_146908_(), _ent
/*  86 */                 .m_146909_()); }
/*     */         
/*     */         } 
/*  89 */         if (entity_a.getPersistentData().m_128459_("skill") <= 0.0D) {
/*  90 */           logic_attack = false;
/*     */         }
/*     */       } 
/*     */       
/*  94 */       if (!logic_attack || !entity.m_6084_()) {
/*  95 */         entity.getPersistentData().m_128347_("cnt3", 1.0D);
/*  96 */         if (world instanceof Level) { Level _level = (Level)world;
/*  97 */           if (!_level.m_5776_()) {
/*  98 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.0F, 0.5F);
/*     */           } else {
/* 100 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.0F, 0.5F, false);
/*     */           }  }
/*     */       
/*     */       } 
/*     */     } 
/* 105 */     if (entity.getPersistentData().m_128459_("cnt3") != 0.0D) {
/* 106 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 107 */       entity.getPersistentData().m_128347_("x_knockback", entity.m_20184_().m_7096_() * 1.0D);
/* 108 */       entity.getPersistentData().m_128347_("z_knockback", entity.m_20184_().m_7094_() * 1.0D);
/* 109 */       CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/* 110 */       range_fix = 1.0D;
/* 111 */       RotateEntityProcedure.execute(entity.m_20185_() + entity.getPersistentData().m_128459_("x_power") * 50.0D, entity.m_20186_() + entity.m_20206_() * 0.9D + entity.getPersistentData().m_128459_("y_power") * 50.0D, entity
/* 112 */           .m_20189_() + entity.getPersistentData().m_128459_("z_power") * 50.0D, entity);
/* 113 */       if (energy_wave) {
/* 114 */         ParticleGeneratorCircleProcedure.execute(world, 18.0D * range, entity.m_146909_(), 0.0D * range, 1.0D * range, 4.0D, entity.m_20185_(), entity.m_20185_() - entity.getPersistentData().m_128459_("x_power") * range, entity.m_20186_() + entity.m_20206_() * 0.5D, entity
/* 115 */             .m_20186_() + entity.m_20206_() * 0.5D - entity.getPersistentData().m_128459_("y_power") * range, entity.m_146908_(), entity.m_20189_(), entity.m_20189_() - entity.getPersistentData().m_128459_("z_power") * range, "jujutsucraft:particle_thunder_blue");
/*     */       }
/*     */       
/* 118 */       if (entity.getPersistentData().m_128471_("Stop")) {
/* 119 */         entity.getPersistentData().m_128379_("Stop", false);
/* 120 */         speed = 0.0D;
/* 121 */         speed2 = 0.0D;
/*     */       } else {
/* 123 */         speed = energy_wave ? 3.0D : 1.25D;
/* 124 */         speed2 = 0.25D;
/* 125 */         BulletDomainHit2Procedure.execute(world, entity);
/*     */       } 
/* 127 */       if (granite && entity_a instanceof LivingEntity) {
/* 128 */         entity.getPersistentData().m_128379_("free", true);
/* 129 */         GetPowerForwardProcedure.execute(entity_a
/* 130 */             .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(48.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_(), entity_a
/* 131 */             .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(48.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_(), entity_a
/* 132 */             .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(48.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_(), entity);
/*     */ 
/*     */         
/* 135 */         x_power = entity.m_20184_().m_7096_() + Math.min(speed2, Math.abs(entity.m_20184_().m_7096_() - entity.getPersistentData().m_128459_("x_power") * speed)) * ((entity.m_20184_().m_7096_() > entity.getPersistentData().m_128459_("x_power") * speed) ? -1 : true);
/*     */         
/* 137 */         y_power = entity.m_20184_().m_7098_() + Math.min(speed2, Math.abs(entity.m_20184_().m_7098_() - entity.getPersistentData().m_128459_("y_power") * speed)) * ((entity.m_20184_().m_7098_() > entity.getPersistentData().m_128459_("y_power") * speed) ? -1 : true);
/*     */         
/* 139 */         z_power = entity.m_20184_().m_7094_() + Math.min(speed2, Math.abs(entity.m_20184_().m_7094_() - entity.getPersistentData().m_128459_("z_power") * speed)) * ((entity.m_20184_().m_7094_() > entity.getPersistentData().m_128459_("z_power") * speed) ? -1 : true);
/*     */       } else {
/* 141 */         x_power = entity.getPersistentData().m_128459_("x_power") * speed;
/* 142 */         y_power = entity.getPersistentData().m_128459_("y_power") * speed;
/* 143 */         z_power = entity.getPersistentData().m_128459_("z_power") * speed;
/*     */       } 
/* 145 */       entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 146 */       dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 147 */       if (dis > 1.0D) {
/* 148 */         x_power /= dis;
/* 149 */         y_power /= dis;
/* 150 */         z_power /= dis;
/*     */       } else {
/* 152 */         dis = 1.0D;
/*     */       } 
/* 154 */       for (int index0 = 0; index0 < (int)dis; index0++) {
/* 155 */         range = ReturnEntitySizeProcedure.execute(entity);
/* 156 */         x_pos = entity.m_20185_();
/* 157 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 158 */         z_pos = entity.m_20189_();
/* 159 */         if (granite) {
/* 160 */           entity.getPersistentData().m_128347_("Damage", 20.0D);
/* 161 */         } else if (energy_wave) {
/* 162 */           entity.getPersistentData().m_128347_("Damage", 24.0D);
/* 163 */         } else if (flame) {
/* 164 */           entity.getPersistentData().m_128347_("Damage", 17.0D);
/* 165 */           entity.getPersistentData().m_128347_("effect", 10.0D);
/*     */         } else {
/* 167 */           entity.getPersistentData().m_128347_("Damage", 10.0D);
/*     */         } 
/* 169 */         if (entity.getPersistentData().m_128459_("cnt_life") > 0.0D) {
/* 170 */           entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * Math.pow(0.99D, Math.min(entity.getPersistentData().m_128459_("cnt_life"), 25.0D)));
/*     */         }
/* 172 */         entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * CNT6);
/* 173 */         entity.getPersistentData().m_128347_("Range", 3.0D * range_fix);
/* 174 */         entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 175 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */         
/* 177 */         Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 178 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(entity.getPersistentData().m_128459_("Range") / 2.0D), e -> true);
/* 179 */         for (Entity entityiterator : _entfound) {
/* 180 */           if (entity != entityiterator && 
/* 181 */             entityiterator.m_6084_() && 
/* 182 */             LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 183 */             logic_b = true;
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */         
/* 190 */         d = Math.sqrt(1.0D + entity.getPersistentData().m_128459_("Damage"));
/* 191 */         if (logic_b || entity.m_5830_() || !entity.m_6084_()) {
/* 192 */           entity.getPersistentData().m_128379_("Stop", true);
/* 193 */           range = d * 0.25D + 3.0D * range_fix;
/* 194 */           entity.getPersistentData().m_128347_("Damage", 15.0D * CNT6);
/* 195 */           entity.getPersistentData().m_128347_("Range", range * 2.0D);
/* 196 */           entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 197 */           if (flame) {
/* 198 */             entity.getPersistentData().m_128347_("effect", 10.0D);
/*     */           } else {
/* 200 */             entity.getPersistentData().m_128347_("effect", 0.0D);
/*     */           } 
/* 202 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 203 */           entity.getPersistentData().m_128347_("BlockDamage", d * 1.0D);
/* 204 */           entity.getPersistentData().m_128347_("BlockRange", range);
/* 205 */           entity.getPersistentData().m_128379_("noParticle", true);
/* 206 */           if (flame) {
/* 207 */             entity.getPersistentData().m_128347_("effect", 3.0D);
/*     */           }
/* 209 */           BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 210 */           if (world instanceof Level) { Level _level = (Level)world;
/* 211 */             if (!_level.m_5776_()) {
/* 212 */               _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(range * 0.5D), 1.0F);
/*     */             } else {
/* 214 */               _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(range * 0.5D), 1.0F, false);
/*     */             }  }
/*     */           
/* 217 */           if (granite)
/* 218 */           { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 219 */               _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 220 */                     (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_blue ~ ~ ~ " + range * 0.25D + " " + range * 0.25D + " " + range * 0.25D + " 1 " + 
/* 221 */                   Math.round(5.0D * range) + " force"); }  }
/* 222 */           else if (energy_wave)
/* 223 */           { if (world instanceof Level) { Level _level = (Level)world;
/* 224 */               if (!_level.m_5776_()) {
/* 225 */                 _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:thunder_impact")), SoundSource.NEUTRAL, (float)(range * 0.5D), 1.0F);
/*     */               } else {
/* 227 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:thunder_impact")), SoundSource.NEUTRAL, (float)(range * 0.5D), 1.0F, false);
/*     */               }  }
/*     */             
/* 230 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 231 */               _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 232 */                     (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_thunder_blue ~ ~ ~ " + range * 0.25D + " " + range * 0.25D + " " + range * 0.25D + " 1 " + 
/* 233 */                   Math.round(5.0D * range) + " force"); }  }
/* 234 */           else if (flame && 
/* 235 */             world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 236 */             _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 237 */                   (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle flame ~ ~ ~ " + range * 0.25D + " " + range * 0.25D + " " + range * 0.25D + " 1 " + 
/* 238 */                 Math.round(5.0D * range) + " force"); }
/*     */           
/* 240 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 241 */             _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 242 */                   (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle explosion ~ ~ ~ " + range * 0.75D + " " + range * 0.75D + " " + range * 0.75D + " 1 " + 
/* 243 */                 Math.round(10.0D * range) + " force"); }
/* 244 */            entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") - 1.0D);
/* 245 */           entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*     */           
/*     */           break;
/*     */         } 
/* 249 */         Entity _ent = entity;
/* 250 */         _ent.m_6021_(entity.m_20185_() + x_power * 1.0D, entity.m_20186_() + y_power * 1.0D, entity.m_20189_() + z_power * 1.0D);
/* 251 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 252 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power * 1.0D, entity.m_20186_() + y_power * 1.0D, entity.m_20189_() + z_power * 1.0D, _ent.m_146908_(), _ent.m_146909_()); }
/*     */       
/*     */       } 
/* 255 */       if ((entity.getPersistentData().m_128459_("cnt1") > (granite ? 35 : 15) || entity.getPersistentData().m_128459_("cnt2") > 5.0D * CNT6) && 
/* 256 */         !entity.m_9236_().m_5776_()) {
/* 257 */         entity.m_146870_();
/*     */       }
/*     */     } 
/* 260 */     entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/* 261 */     if (entity.getPersistentData().m_128459_("cnt_life") > 1.0D) {
/* 262 */       x_pos = entity.getPersistentData().m_128459_("old_x");
/* 263 */       y_pos = entity.getPersistentData().m_128459_("old_y");
/* 264 */       z_pos = entity.getPersistentData().m_128459_("old_z");
/* 265 */       x_power = entity.m_20185_() - x_pos;
/* 266 */       y_power = entity.m_20186_() - y_pos;
/* 267 */       z_power = entity.m_20189_() - z_pos;
/* 268 */       dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 269 */       if (dis > 1.0D) {
/* 270 */         x_power /= dis;
/* 271 */         y_power /= dis;
/* 272 */         z_power /= dis;
/*     */       } 
/* 274 */       range = ReturnEntitySizeProcedure.execute(entity);
/* 275 */       for (int index1 = 0; index1 < (int)Math.max(dis * 4.0D, 1.0D); index1++) {
/* 276 */         if (flame)
/* 277 */         { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 278 */             _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 279 */                   (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:flame ~ ~ ~ 0.25 0.25 0.25 0.01 2 force"); }
/*     */           
/* 281 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 282 */             _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 283 */                   (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:end_rod ~ ~ ~ 0.25 0.25 0.25 0.01 2 force"); }
/*     */            }
/* 285 */         else if (granite && 
/* 286 */           world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 287 */           _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 288 */                 (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_blue ~ ~ ~ 0.25 0.25 0.25 0.01 2 force"); }
/*     */ 
/*     */         
/* 291 */         if (energy_wave) {
/* 292 */           ParticleGeneratorProcedure.execute(world, range * 1.0D, 2.0D * range, 22.5D, 4.0D, x_pos, x_pos - x_power, y_pos, y_pos - y_power, z_pos, z_pos - z_power, "minecraft:cloud");
/*     */         }
/* 294 */         x_pos += x_power * 0.25D;
/* 295 */         y_pos += y_power * 0.25D;
/* 296 */         z_pos += z_power * 0.25D;
/*     */       } 
/*     */     } 
/* 299 */     entity.getPersistentData().m_128347_("old_x", entity.m_20185_());
/* 300 */     entity.getPersistentData().m_128347_("old_y", entity.m_20186_());
/* 301 */     entity.getPersistentData().m_128347_("old_z", entity.m_20189_());
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIEnergyBallWhiteProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */