/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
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
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class SkillUzumakiMiniProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  28 */     if (entity == null)
/*     */       return; 
/*  30 */     String STR1 = "";
/*  31 */     String STR2 = "";
/*  32 */     boolean adult = false;
/*  33 */     boolean reChange = false;
/*  34 */     boolean player = false;
/*  35 */     double rnd = 0.0D;
/*  36 */     double lv_st = 0.0D;
/*  37 */     double lv_df = 0.0D;
/*  38 */     double count_spirit = 0.0D;
/*  39 */     double x_pos = 0.0D;
/*  40 */     double y_pos = 0.0D;
/*  41 */     double z_pos = 0.0D;
/*  42 */     double yaw = 0.0D;
/*  43 */     double pitch = 0.0D;
/*  44 */     double num1 = 0.0D;
/*  45 */     double x_dis = 0.0D;
/*  46 */     double y_dis = 0.0D;
/*  47 */     double z_dis = 0.0D;
/*  48 */     double distance = 0.0D;
/*  49 */     double range = 0.0D;
/*  50 */     double y_power = 0.0D;
/*  51 */     double z_power = 0.0D;
/*  52 */     double x_power = 0.0D;
/*  53 */     player = entity instanceof net.minecraft.world.entity.player.Player;
/*  54 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  55 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  56 */     if (entity.getPersistentData().m_128459_("cnt1") <= 10.0D) {
/*  57 */       yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  58 */       pitch = Math.toRadians(entity.m_146909_());
/*  59 */       x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * (1.0F + entity.m_20205_());
/*  60 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * (1.0F + entity.m_20205_());
/*  61 */       z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * (1.0F + entity.m_20205_());
/*  62 */       entity.getPersistentData().m_128347_("x_pos", x_pos);
/*  63 */       entity.getPersistentData().m_128347_("y_pos", y_pos);
/*  64 */       entity.getPersistentData().m_128347_("z_pos", z_pos);
/*  65 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  66 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 4, false, false));  }
/*  67 */        num1 = entity.getPersistentData().m_128459_("cnt1") / 19.5D;
/*  68 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  69 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x_pos, y_pos, z_pos, (int)(1.0D * num1), 0.1D * num1, 0.1D * num1, 0.1D * num1, 0.1D * num1); }
/*  70 */        y_pos = -200.0D - Math.random();
/*  71 */       if (entity.getPersistentData().m_128459_("cnt2") == 0.0D && 
/*  72 */         world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  73 */         Entity entityToSpawn = EntityType.f_20555_.m_262496_(_level, BlockPos.m_274561_(entity.m_20185_(), y_pos, entity.m_20189_()), MobSpawnType.MOB_SUMMONED);
/*  74 */         if (entityToSpawn != null) {
/*  75 */           entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */         } }
/*     */ 
/*     */       
/*  79 */       reChange = false;
/*     */       
/*  81 */       Vec3 _center = new Vec3(entity.m_20185_(), y_pos, entity.m_20189_());
/*  82 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.05D), e -> true);
/*  83 */       for (Entity entityiterator : _entfound) {
/*  84 */         if (entityiterator instanceof net.minecraft.world.entity.animal.Chicken && 
/*  85 */           y_pos == entityiterator.m_20186_()) {
/*  86 */           if (!entityiterator.m_9236_().m_5776_())
/*  87 */             entityiterator.m_146870_(); 
/*  88 */           reChange = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       
/*  94 */       if (reChange) {
/*  95 */         entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  96 */         if (world instanceof Level) { Level _level = (Level)world;
/*  97 */           if (!_level.m_5776_()) {
/*  98 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 1.0F, 0.5F);
/*     */           } else {
/* 100 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 1.0F, 0.5F, false);
/*     */           }  }
/*     */         
/* 103 */         if (world instanceof Level) { Level _level = (Level)world;
/* 104 */           if (!_level.m_5776_()) {
/* 105 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:slow_motion_end")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/* 107 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:slow_motion_end")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */         
/* 110 */         if (world instanceof Level) { Level _level = (Level)world;
/* 111 */           if (!_level.m_5776_()) {
/* 112 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:piano_horror")), SoundSource.NEUTRAL, 0.5F, 0.25F);
/*     */           } else {
/* 114 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:piano_horror")), SoundSource.NEUTRAL, 0.5F, 0.25F, false);
/*     */           }  }
/*     */       
/*     */       } 
/* 118 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/* 119 */         entity.getPersistentData().m_128379_("PRESS_Z", false);
/* 120 */         Mob mob1 = (Mob)entity; if (((entity instanceof Mob) ? mob1.m_5448_() : null).getPersistentData().m_128459_("skill") == 0.0D) {
/* 121 */           if (GetDistanceProcedure.execute(entity) >= 10.0D) {
/* 122 */             entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */           } else {
/* 124 */             entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */           } 
/*     */         }
/* 127 */         mob1 = (Mob)entity; if (((entity instanceof Mob) ? mob1.m_5448_() : null).getPersistentData().m_128459_("skill") > 0.0D) {
/* 128 */           Mob mob = (Mob)entity; if (((entity instanceof Mob) ? mob.m_5448_() : null).getPersistentData().m_128471_("PRESS_Z")) {
/* 129 */             entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */           } else {
/* 131 */             entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */           } 
/*     */         } 
/* 134 */         if (entity.getPersistentData().m_128459_("cnt4") >= 200.0D) {
/* 135 */           entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */         }
/* 137 */         mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/* 138 */         Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/* 139 */         mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/* 140 */         RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */       } 
/* 142 */       if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/* 143 */         entity.getPersistentData().m_128347_("cnt1", Math.min(entity.getPersistentData().m_128459_("cnt1"), 19.0D));
/* 144 */         entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/*     */       } 
/*     */     } else {
/* 147 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/* 148 */       entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 149 */       if (entity.getPersistentData().m_128459_("cnt3") == 1.0D) {
/* 150 */         entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/* 151 */         entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/* 152 */         entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/* 153 */         entity.getPersistentData().m_128347_("cnt5", entity.getPersistentData().m_128459_("x_pos"));
/* 154 */         entity.getPersistentData().m_128347_("cnt7", entity.getPersistentData().m_128459_("y_pos"));
/* 155 */         entity.getPersistentData().m_128347_("cnt8", entity.getPersistentData().m_128459_("z_pos"));
/*     */       } 
/* 157 */       x_pos = entity.getPersistentData().m_128459_("x_pos");
/* 158 */       y_pos = entity.getPersistentData().m_128459_("y_pos");
/* 159 */       z_pos = entity.getPersistentData().m_128459_("z_pos");
/* 160 */       x_dis = entity.getPersistentData().m_128459_("x_power") * 0.02D;
/* 161 */       y_dis = entity.getPersistentData().m_128459_("y_power") * 0.02D;
/* 162 */       z_dis = entity.getPersistentData().m_128459_("z_power") * 0.02D;
/* 163 */       distance = 0.0D;
/* 164 */       range = 5.0D + Math.min(rnd / 10.0D, 10.0D);
/* 165 */       rnd = 1.0D;
/* 166 */       for (int index0 = 0; index0 < 45; index0++) {
/* 167 */         distance++;
/* 168 */         if (distance > 0.0D) {
/* 169 */           distance = -5.0D;
/* 170 */           entity.getPersistentData().m_128347_("Damage", 24.0D);
/* 171 */           entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * Math.pow(0.98D, Math.max(entity.getPersistentData().m_128459_("cnt3") - 2.0D, 0.0D)));
/* 172 */           entity.getPersistentData().m_128347_("Range", 3.0D);
/* 173 */           entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 174 */           entity.getPersistentData().m_128347_("projectile_type", 1.0D);
/* 175 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */         } 
/* 177 */         if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 178 */           if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 179 */               _level.m_254849_(null, x_pos, y_pos, z_pos, 0.0F, Level.ExplosionInteraction.NONE);  }
/* 180 */            if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 181 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x_pos, y_pos, z_pos, 2, Math.sqrt(rnd) * 0.1D, Math.sqrt(rnd) * 0.1D, Math.sqrt(rnd) * 0.1D, Math.min(Math.sqrt(rnd) * 0.5D, 10.0D)); }
/* 182 */            if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 183 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, 1, Math.sqrt(rnd) * 0.1D, Math.sqrt(rnd) * 0.1D, Math.sqrt(rnd) * 0.1D, Math.min(Math.sqrt(rnd) * 0.5D, 10.0D)); }
/* 184 */            entity.getPersistentData().m_128347_("Damage", 24.0D);
/* 185 */           entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * Math.pow(0.98D, Math.max(entity.getPersistentData().m_128459_("cnt3") - 2.0D, 0.0D)));
/* 186 */           entity.getPersistentData().m_128347_("Range", 3.0D);
/* 187 */           entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 188 */           entity.getPersistentData().m_128347_("projectile_type", 1.0D);
/* 189 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 190 */           entity.getPersistentData().m_128347_("BlockRange", 3.0D);
/* 191 */           entity.getPersistentData().m_128347_("BlockDamage", 3.0D);
/* 192 */           BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 193 */           entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 2.0D);
/*     */           break;
/*     */         } 
/* 196 */         x_pos += x_dis;
/* 197 */         y_pos += y_dis;
/* 198 */         z_pos += z_dis;
/*     */       } 
/*     */       
/* 201 */       if (world instanceof Level) { Level _level = (Level)world;
/* 202 */         if (!_level.m_5776_()) {
/* 203 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 0.5F, 0.5F);
/*     */         } else {
/* 205 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 0.5F, 0.5F, false);
/*     */         }  }
/*     */       
/* 208 */       entity.getPersistentData().m_128347_("x_pos", x_pos);
/* 209 */       entity.getPersistentData().m_128347_("y_pos", y_pos);
/* 210 */       entity.getPersistentData().m_128347_("z_pos", z_pos);
/* 211 */       ParticleGeneratorProcedure.execute(world, Math.sqrt(rnd) * 0.1D, 2.0D * range, 5.0D, 4.0D, entity.getPersistentData().m_128459_("cnt5"), entity.getPersistentData().m_128459_("cnt5") + entity.getPersistentData().m_128459_("x_power"), entity
/* 212 */           .getPersistentData().m_128459_("cnt7"), entity.getPersistentData().m_128459_("cnt7") + entity.getPersistentData().m_128459_("y_power"), entity.getPersistentData().m_128459_("cnt8"), entity
/* 213 */           .getPersistentData().m_128459_("cnt8") + entity.getPersistentData().m_128459_("z_power"), "minecraft:soul");
/* 214 */       if (entity.getPersistentData().m_128459_("cnt2") > 20.0D)
/* 215 */         entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillUzumakiMiniProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */