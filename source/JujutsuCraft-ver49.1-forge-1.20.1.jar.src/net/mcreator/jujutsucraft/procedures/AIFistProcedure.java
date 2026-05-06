/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class AIFistProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     boolean logic_a = false;
/*  27 */     Entity entity_a = null;
/*  28 */     double z_pos = 0.0D;
/*  29 */     double y_pos = 0.0D;
/*  30 */     double x_pos = 0.0D;
/*  31 */     double move = 0.0D;
/*  32 */     double amount = 0.0D;
/*  33 */     double CNT6 = 0.0D;
/*  34 */     double entity_size = 0.0D;
/*  35 */     double speed = 0.0D;
/*  36 */     double distance = 0.0D;
/*  37 */     double y_power = 0.0D;
/*  38 */     double z_power = 0.0D;
/*  39 */     double size = 0.0D;
/*  40 */     double x_power = 0.0D;
/*  41 */     double dis = 0.0D;
/*  42 */     double damage = 0.0D;
/*  43 */     if (entity.m_6084_()) {
/*  44 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  45 */       move = entity.getPersistentData().m_128459_("move");
/*  46 */       entity_size = ReturnEntitySizeProcedure.execute(entity) * 1.2D;
/*  47 */       CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  48 */       if (entity.getPersistentData().m_128459_("cnt6") >= 10.0D) {
/*  49 */         entity_size *= 1.5D;
/*     */       }
/*  51 */       if (entity.getPersistentData().m_128459_("cnt1") < 10.0D) {
/*  52 */         if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  53 */           entity.getPersistentData().m_128347_("cnt1", 10.0D);
/*     */         }
/*  55 */         entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  56 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  57 */           LogicOwnerExistProcedure.execute(world, entity)) {
/*  58 */           entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  59 */           if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  60 */             Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  61 */               Mob mob = (Mob)entity_a;
/*  62 */               mob = (Mob)entity_a;
/*  63 */               mob = (Mob)entity_a; mob = (Mob)entity_a;
/*  64 */               mob = (Mob)entity_a;
/*  65 */               x_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123341_();
/*  66 */               mob = (Mob)entity_a;
/*  67 */               mob = (Mob)entity_a;
/*  68 */               mob = (Mob)entity_a; mob = (Mob)entity_a;
/*  69 */               mob = (Mob)entity_a;
/*  70 */               y_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123342_();
/*  71 */               mob = (Mob)entity_a;
/*  72 */               mob = (Mob)entity_a;
/*  73 */               mob = (Mob)entity_a; mob = (Mob)entity_a;
/*  74 */               mob = (Mob)entity_a;
/*  75 */               z_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123343_();
/*  76 */               RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */             } else {
/*  78 */               x_pos = entity.m_20185_() + (entity_a.m_20154_()).f_82479_ * 64.0D;
/*  79 */               y_pos = entity.m_20186_() + entity.m_20206_() * 0.9D + (entity_a.m_20154_()).f_82480_ * 64.0D;
/*  80 */               z_pos = entity.m_20189_() + (entity_a.m_20154_()).f_82481_ * 64.0D;
/*     */             } 
/*  82 */             x_pos += entity.getPersistentData().m_128459_("x_pos");
/*  83 */             y_pos += entity.getPersistentData().m_128459_("y_pos");
/*  84 */             z_pos += entity.getPersistentData().m_128459_("z_pos");
/*     */           } 
/*     */         } 
/*     */         
/*  88 */         entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/*  89 */         entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/*  90 */         entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/*     */       } 
/*  92 */       if (entity.getPersistentData().m_128459_("cnt1") >= 10.0D) {
/*  93 */         amount = (move == 2.0D) ? 1.0D : 5.0D;
/*  94 */         distance = entity.m_20205_() * 0.5D;
/*  95 */         speed = 0.7D + entity.getPersistentData().m_128459_("speed");
/*  96 */         x_power = entity.getPersistentData().m_128459_("x_power") * speed;
/*  97 */         y_power = entity.getPersistentData().m_128459_("y_power") * speed;
/*  98 */         z_power = entity.getPersistentData().m_128459_("z_power") * speed;
/*  99 */         x_pos = entity.m_20185_();
/* 100 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 101 */         z_pos = entity.m_20189_();
/* 102 */         if (entity.getPersistentData().m_128459_("cnt1") == 10.0D && 
/* 103 */           world instanceof Level) { Level _level = (Level)world;
/* 104 */           if (!_level.m_5776_()) {
/* 105 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, (float)(0.5D * Math.pow(CNT6, 2.0D)), 0.75F);
/*     */           } else {
/* 107 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, (float)(0.5D * Math.pow(CNT6, 2.0D)), 0.75F, false);
/*     */           }  }
/*     */ 
/*     */         
/* 111 */         entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 112 */         if (!entity.getPersistentData().m_128471_("Stop")) {
/* 113 */           dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 114 */           if (dis > 1.0D) {
/* 115 */             x_power /= dis;
/* 116 */             y_power /= dis;
/* 117 */             z_power /= dis;
/*     */           } else {
/* 119 */             dis = 1.0D;
/*     */           } 
/* 121 */           x_pos = entity.m_20185_();
/* 122 */           y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 123 */           z_pos = entity.m_20189_();
/* 124 */           if (move == 0.0D) {
/* 125 */             entity.getPersistentData().m_128347_("Damage", 18.0D * CNT6);
/* 126 */             entity.getPersistentData().m_128347_("knockback", 0.5D * CNT6);
/* 127 */             if (entity.getPersistentData().m_128459_("cnt_life") > 0.0D) {
/* 128 */               for (int index0 = 0; index0 < (int)Math.round(entity.getPersistentData().m_128459_("cnt_life")); index0++) {
/* 129 */                 entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * 0.99D);
/* 130 */                 if (entity.getPersistentData().m_128459_("Damage") < 14.0D) {
/* 131 */                   entity.getPersistentData().m_128347_("Damage", 14.0D);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             }
/* 136 */           } else if (move == 1.0D) {
/* 137 */             entity.getPersistentData().m_128347_("Damage", 15.0D * CNT6);
/* 138 */             entity.getPersistentData().m_128347_("knockback", 1.0D * CNT6);
/* 139 */             if (entity.getPersistentData().m_128459_("cnt_life") > 0.0D) {
/* 140 */               for (int index1 = 0; index1 < (int)Math.round(entity.getPersistentData().m_128459_("cnt_life")); index1++) {
/* 141 */                 entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * 0.99D);
/* 142 */                 if (entity.getPersistentData().m_128459_("Damage") < 11.0D) {
/* 143 */                   entity.getPersistentData().m_128347_("Damage", 11.0D);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             }
/* 148 */           } else if (move == 2.0D) {
/* 149 */             entity.getPersistentData().m_128347_("Damage", 10.0D * CNT6);
/* 150 */             entity.getPersistentData().m_128347_("knockback", 0.25D * CNT6);
/*     */           } 
/* 152 */           damage = entity.getPersistentData().m_128459_("Damage");
/* 153 */           for (int index2 = 0; index2 < (int)Math.round(dis); index2++) {
/* 154 */             entity.getPersistentData().m_128347_("Damage", damage);
/* 155 */             entity.getPersistentData().m_128347_("Range", 3.0D * entity_size);
/* 156 */             entity.getPersistentData().m_128379_("attack", false);
/* 157 */             RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 158 */             if (move == 1.0D) {
/* 159 */               entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 160 */               KnockbackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */             } 
/* 162 */             if (entity.m_5830_() || InsideSolidCalculateProcedure.execute(world, entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power, entity.m_20206_(), entity.m_20205_())) {
/* 163 */               if (!InsideSolidCalculateProcedure.execute(world, entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_() + z_power, entity.m_20206_(), entity.m_20205_())) {
/*     */                 
/* 165 */                 Entity _ent = entity;
/* 166 */                 _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_() + z_power);
/* 167 */                 if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 168 */                   _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */               
/*     */               } else {
/* 171 */                 entity.getPersistentData().m_128347_("BlockRange", 2.0D * entity_size);
/* 172 */                 entity.getPersistentData().m_128347_("BlockDamage", 4.0D * CNT6);
/* 173 */                 entity.getPersistentData().m_128379_("noParticle", true);
/* 174 */                 entity.getPersistentData().m_128379_("noEffect", true);
/* 175 */                 BlockDestroyAllDirectionProcedure.execute(world, entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power, entity);
/* 176 */                 if (InsideSolidCalculateProcedure.execute(world, entity.m_20185_() + x_power, entity.m_20186_() + entity.m_20206_() * 0.25D + y_power, entity.m_20189_() + z_power, entity.m_20206_() * 0.5D, entity.m_20205_() * 0.5D)) {
/*     */                   break;
/*     */                 }
/*     */               } 
/*     */             } else {
/*     */               
/* 182 */               Entity _ent = entity;
/* 183 */               _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power);
/* 184 */               if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 185 */                 _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */             
/*     */             } 
/*     */           } 
/* 189 */           BulletDomainHit2Procedure.execute(world, entity);
/* 190 */           if (entity.m_5830_() || InsideSolidCalculateProcedure.execute(world, entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power, entity.m_20206_(), entity.m_20205_()) || !entity.m_6084_()) {
/* 191 */             distance = entity.m_20205_() * 0.5D;
/* 192 */             x_pos = entity.m_20185_() + x_power * distance;
/* 193 */             y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D + y_power * distance;
/* 194 */             z_pos = entity.m_20189_() + z_power * distance;
/* 195 */             if (world instanceof Level) { Level _level = (Level)world;
/* 196 */               if (!_level.m_5776_()) {
/* 197 */                 _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, (float)CNT6, 1.0F);
/*     */               } else {
/* 199 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, (float)CNT6, 1.0F, false);
/*     */               }  }
/*     */             
/* 202 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 203 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, (int)(4.0D * CNT6 * entity_size), 1.0D * entity_size, 1.0D * entity_size, 1.0D * entity_size, 0.25D * CNT6); }
/* 204 */              if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 205 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, (int)(2.0D * CNT6 * entity_size), 1.0D * entity_size, 1.0D * entity_size, 1.0D * entity_size, 0.5D * CNT6); }
/* 206 */              entity.getPersistentData().m_128347_("BlockRange", 2.0D * entity_size);
/* 207 */             entity.getPersistentData().m_128347_("BlockDamage", 4.0D * CNT6);
/* 208 */             entity.getPersistentData().m_128379_("noParticle", true);
/* 209 */             entity.getPersistentData().m_128379_("noEffect", true);
/* 210 */             BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 211 */             if (entity.getPersistentData().m_128459_("cnt6") > 5.0D && 
/* 212 */               entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/* 213 */               entity.getPersistentData().m_128347_("cnt3", 1.0D);
/* 214 */               if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 215 */                 _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BIG_SMOKE.get(), x_pos, y_pos, z_pos, (int)(25.0D * CNT6 * entity_size), 1.0D * entity_size, 1.0D * entity_size, 1.0D * entity_size, 1.0D * CNT6); }
/*     */               
/* 217 */               if (world instanceof Level) { Level _level = (Level)world;
/* 218 */                 if (!_level.m_5776_()) {
/* 219 */                   _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, (float)CNT6, 1.0F);
/*     */                 } else {
/* 221 */                   _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, (float)CNT6, 1.0F, false);
/*     */                 }  }
/*     */               
/* 224 */               entity.getPersistentData().m_128347_("Damage", 15.0D * CNT6);
/* 225 */               entity.getPersistentData().m_128347_("knockback", 1.0D * CNT6);
/* 226 */               entity.getPersistentData().m_128347_("Range", 6.0D * entity_size);
/* 227 */               RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */             } 
/*     */             
/* 230 */             entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 2.0D);
/*     */           } 
/*     */         } else {
/* 233 */           entity.getPersistentData().m_128379_("Stop", false);
/*     */         } 
/* 235 */         entity.getPersistentData().m_128347_("x_knockback", 0.0D);
/* 236 */         entity.getPersistentData().m_128347_("y_knockback", 0.0D);
/* 237 */         entity.getPersistentData().m_128347_("z_knockback", 0.0D);
/* 238 */         entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*     */       } 
/* 240 */       if (entity.getPersistentData().m_128459_("cnt1") > 40.0D + entity.getPersistentData().m_128459_("cnt6") && 
/* 241 */         !entity.m_9236_().m_5776_())
/* 242 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIFistProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */