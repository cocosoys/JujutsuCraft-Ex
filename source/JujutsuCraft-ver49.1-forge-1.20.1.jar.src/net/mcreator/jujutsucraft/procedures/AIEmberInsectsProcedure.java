/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.tags.TagKey;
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
/*     */ public class AIEmberInsectsProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  30 */     if (entity == null)
/*     */       return; 
/*  32 */     double z_pos = 0.0D;
/*  33 */     double y_pos = 0.0D;
/*  34 */     double x_pos = 0.0D;
/*  35 */     double x_power = 0.0D;
/*  36 */     double y_power = 0.0D;
/*  37 */     double z_power = 0.0D;
/*  38 */     double dis = 0.0D;
/*  39 */     double yaw = 0.0D;
/*  40 */     double pitch = 0.0D;
/*  41 */     double CNT6 = 0.0D;
/*  42 */     double speed = 0.0D;
/*  43 */     double start_time = 0.0D;
/*  44 */     boolean logic_a = false;
/*  45 */     boolean logic_b = false;
/*  46 */     boolean reverse = false;
/*  47 */     boolean FoxFire = false;
/*  48 */     boolean SUCCESS = false;
/*  49 */     Entity entity_a = null;
/*  50 */     Entity entity_b = null;
/*  51 */     FoxFire = entity instanceof net.mcreator.jujutsucraft.entity.FoxFireEntity;
/*  52 */     start_time = FoxFire ? 15.0D : 10.0D;
/*  53 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  54 */     x_pos = entity.m_20185_() + (entity.m_20154_()).f_82479_ * 64.0D;
/*  55 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.9D + (entity.m_20154_()).f_82480_ * 64.0D;
/*  56 */     z_pos = entity.m_20189_() + (entity.m_20154_()).f_82481_ * 64.0D;
/*  57 */     if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  58 */       LogicOwnerExistProcedure.execute(world, entity)) {
/*  59 */       entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  60 */       Mob _mobEnt = (Mob)entity_a; LivingEntity livingEntity = (entity_a instanceof Mob) ? _mobEnt.m_5448_() : null;
/*  61 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  62 */         if (entity.getPersistentData().m_128459_("cnt1") == start_time || (entity.getPersistentData().m_128459_("cnt1") > start_time && Math.random() < 0.2D)) {
/*  63 */           dis = 6.0D;
/*  64 */           for (int index0 = 0; index0 < 8; index0++) {
/*  65 */             x_pos = entity_a.m_20185_() + (entity_a.m_20154_()).f_82479_ * dis;
/*  66 */             y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.9D + (entity_a.m_20154_()).f_82480_ * dis;
/*  67 */             z_pos = entity_a.m_20189_() + (entity_a.m_20154_()).f_82481_ * dis;
/*     */             
/*  69 */             Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/*  70 */             List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(6.0D), e -> true);
/*  71 */             for (Entity entityiterator : _entfound) {
/*  72 */               if (entity != entityiterator && 
/*  73 */                 LogicAttackProcedure.execute(world, entity_a, entityiterator) && !entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo")))) {
/*  74 */                 SUCCESS = true;
/*  75 */                 x_pos = entityiterator.m_20185_();
/*  76 */                 y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/*  77 */                 z_pos = entityiterator.m_20189_();
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */             
/*  83 */             if (SUCCESS || entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity))
/*  84 */               .m_6662_() == HitResult.Type.BLOCK) {
/*     */               break;
/*     */             }
/*  87 */             dis += 6.0D;
/*     */           } 
/*  89 */           entity.getPersistentData().m_128347_("x_pos", x_pos);
/*  90 */           entity.getPersistentData().m_128347_("y_pos", y_pos);
/*  91 */           entity.getPersistentData().m_128347_("z_pos", z_pos);
/*  92 */           x_pos = entity.getPersistentData().m_128459_("x_pos");
/*  93 */           y_pos = entity.getPersistentData().m_128459_("y_pos");
/*  94 */           z_pos = entity.getPersistentData().m_128459_("z_pos");
/*     */         } 
/*  96 */         if (entity.getPersistentData().m_128459_("cnt1") <= start_time) {
/*  97 */           if (FoxFire && 
/*  98 */             world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  99 */             _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE.get(), x, y + entity.m_20206_() * 0.5D, z, 4, 0.1D, 0.1D, 0.1D, 0.1D); }
/*     */           
/* 101 */           entity.m_20256_(new Vec3(entity_a.m_20184_().m_7096_(), entity_a.m_20096_() ? 0.0D : entity_a.m_20184_().m_7098_(), entity_a.m_20184_().m_7094_()));
/* 102 */           if (entity.getPersistentData().m_128459_("cnt1") < start_time) {
/*     */             
/* 104 */             Entity _ent = entity;
/* 105 */             _ent.m_146922_(entity_a.m_146908_());
/* 106 */             _ent.m_146926_(entity_a.m_146909_());
/* 107 */             _ent.m_5618_(_ent.m_146908_());
/* 108 */             _ent.m_5616_(_ent.m_146908_());
/* 109 */             _ent.f_19859_ = _ent.m_146908_();
/* 110 */             _ent.f_19860_ = _ent.m_146909_();
/* 111 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 112 */               _entity.f_20884_ = _entity.m_146908_();
/* 113 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/*     */           }
/* 117 */           else if (dis > 32.0D && entity.getPersistentData().m_128459_("move") == 0.0D) {
/* 118 */             x_pos = entity_a.m_20185_() + (entity_a.m_20154_()).f_82479_ * -8.0D;
/* 119 */             y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.9D + (entity_a.m_20154_()).f_82480_ * -8.0D;
/* 120 */             z_pos = entity_a.m_20189_() + (entity_a.m_20154_()).f_82481_ * -8.0D;
/* 121 */             RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */             
/* 123 */             Entity _ent = entity;
/* 124 */             _ent.m_146922_(entity.m_146908_() + 180.0F);
/* 125 */             _ent.m_146926_(entity.m_146909_() * -1.0F);
/* 126 */             _ent.m_5618_(_ent.m_146908_());
/* 127 */             _ent.m_5616_(_ent.m_146908_());
/* 128 */             _ent.f_19859_ = _ent.m_146908_();
/* 129 */             _ent.f_19860_ = _ent.m_146909_();
/* 130 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 131 */               _entity.f_20884_ = _entity.m_146908_();
/* 132 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/* 135 */             x_pos = entity.m_20185_() + (entity.m_20154_()).f_82479_ * 64.0D;
/* 136 */             y_pos = entity.m_20186_() + entity.m_20206_() * 0.9D + (entity.m_20154_()).f_82480_ * 64.0D;
/* 137 */             z_pos = entity.m_20189_() + (entity.m_20154_()).f_82481_ * 64.0D;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 144 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/* 145 */     if (entity.getPersistentData().m_128459_("cnt1") >= start_time) {
/* 146 */       entity.getPersistentData().m_128379_("canFly", true);
/* 147 */       GetPowerForwardProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 148 */       if (FoxFire)
/* 149 */       { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 150 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123745_, x, y + entity.m_20206_() * 0.5D, z, 1, 0.1D, 0.1D, 0.1D, 0.1D); }
/*     */          }
/* 152 */       else if (entity.getPersistentData().m_128459_("move") != 0.0D && 
/* 153 */         world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 154 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x, y + entity.m_20206_() * 0.5D, z, 1, 0.1D, 0.1D, 0.1D, 0.1D); }
/*     */ 
/*     */       
/* 157 */       if (entity.getPersistentData().m_128459_("cnt1") == start_time) {
/* 158 */         if (entity.getPersistentData().m_128459_("move") == 0.0D) {
/* 159 */           if (world instanceof Level) { Level _level = (Level)world;
/* 160 */             if (!_level.m_5776_()) {
/* 161 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.0F);
/*     */             } else {
/* 163 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.0F, false);
/*     */             }  }
/*     */         
/*     */         } else {
/* 167 */           if (world instanceof Level) { Level _level = (Level)world;
/* 168 */             if (!_level.m_5776_()) {
/* 169 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.25F);
/*     */             } else {
/* 171 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.25F, false);
/*     */             }  }
/*     */           
/* 174 */           if (world instanceof Level) { Level _level = (Level)world;
/* 175 */             if (!_level.m_5776_()) {
/* 176 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 0.5F, 1.25F);
/*     */             } else {
/* 178 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 0.5F, 1.25F, false);
/*     */             }  }
/*     */         
/*     */         } 
/* 182 */         if (!FoxFire && 
/* 183 */           entity.getPersistentData().m_128459_("cnt6") >= 0.0D && 
/* 184 */           world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 185 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y + entity.m_20206_() * 0.5D, z, 5, 0.1D, 0.1D, 0.1D, 0.5D); }
/*     */ 
/*     */         
/* 188 */         x_power = entity.getPersistentData().m_128459_("x_power") * (1.0D + entity.getPersistentData().m_128459_("speed"));
/* 189 */         y_power = entity.getPersistentData().m_128459_("y_power") * (1.0D + entity.getPersistentData().m_128459_("speed"));
/* 190 */         z_power = entity.getPersistentData().m_128459_("z_power") * (1.0D + entity.getPersistentData().m_128459_("speed"));
/*     */       } else {
/* 192 */         if (FoxFire) {
/* 193 */           speed = 0.075D;
/*     */         } else {
/* 195 */           speed = (entity.getPersistentData().m_128459_("move") == 0.0D) ? 0.125D : 0.05D;
/*     */         } 
/* 197 */         if (entity.m_20184_().m_7096_() > entity.getPersistentData().m_128459_("x_power") * (1.0D + entity.getPersistentData().m_128459_("speed"))) {
/* 198 */           x_power = entity.m_20184_().m_7096_() - speed;
/*     */         } else {
/* 200 */           x_power = entity.m_20184_().m_7096_() + speed;
/*     */         } 
/* 202 */         if (entity.m_20184_().m_7098_() > entity.getPersistentData().m_128459_("y_power") * (1.0D + entity.getPersistentData().m_128459_("speed"))) {
/* 203 */           y_power = entity.m_20184_().m_7098_() - speed;
/*     */         } else {
/* 205 */           y_power = entity.m_20184_().m_7098_() + speed;
/*     */         } 
/* 207 */         if (entity.m_20184_().m_7094_() > entity.getPersistentData().m_128459_("z_power") * (1.0D + entity.getPersistentData().m_128459_("speed"))) {
/* 208 */           z_power = entity.m_20184_().m_7094_() - speed;
/*     */         } else {
/* 210 */           z_power = entity.m_20184_().m_7094_() + speed;
/*     */         } 
/*     */       } 
/* 213 */       if (!entity.getPersistentData().m_128471_("Stop")) {
/* 214 */         entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 215 */         BulletDomainHit2Procedure.execute(world, entity);
/* 216 */         RotateEntityProcedure.execute(entity.m_20185_() + entity.m_20184_().m_7096_() * 32.0D, entity.m_20186_() + entity.m_20206_() * 0.9D + entity.m_20184_().m_7098_() * 32.0D, entity.m_20189_() + entity.m_20184_().m_7094_() * 32.0D, entity);
/*     */       } else {
/* 218 */         entity.getPersistentData().m_128379_("Stop", false);
/*     */       } 
/* 220 */       entity.getPersistentData().m_128347_("Damage", (15.0D + entity.getPersistentData().m_128459_("cnt1") * 0.01D) * Math.max(CNT6, 0.75D));
/* 221 */       entity.getPersistentData().m_128347_("Range", 2.5D);
/* 222 */       entity.getPersistentData().m_128347_("knockback", FoxFire ? 0.1D : (1.0D * Math.max(CNT6, 0.75D)));
/* 223 */       entity.getPersistentData().m_128347_("effect", 7.0D);
/* 224 */       RangeAttackProcedure.execute(world, x, y + entity.m_20206_() * 0.5D, z, entity);
/*     */     } 
/* 226 */     dis = Math.sqrt(entity.getPersistentData().m_128459_("x_power") * entity.getPersistentData().m_128459_("x_power") + entity.getPersistentData().m_128459_("y_power") * entity.getPersistentData().m_128459_("y_power") + entity
/* 227 */         .getPersistentData().m_128459_("z_power") * entity.getPersistentData().m_128459_("z_power"));
/* 228 */     if (dis < 0.01D) {
/* 229 */       dis = 1.0D;
/*     */     }
/* 231 */     if (entity.getPersistentData().m_128459_("cnt1") > 80.0D || (entity.getPersistentData().m_128459_("cnt1") > 50.0D && entity.getPersistentData().m_128459_("move") != 0.0D) || !entity.m_6084_() || (world
/* 232 */       .m_8055_(BlockPos.m_274561_(x + entity.getPersistentData().m_128459_("x_power") / dis, y + entity.getPersistentData().m_128459_("y_power") / dis, z + entity.getPersistentData().m_128459_("z_power") / dis)).m_60815_() && entity
/* 233 */       .getPersistentData().m_128459_("cnt1") > 10.0D)) {
/* 234 */       entity.getPersistentData().m_128347_("Damage", 15.0D * Math.max(CNT6, 0.75D));
/* 235 */       entity.getPersistentData().m_128347_("Range", 5.0D);
/* 236 */       entity.getPersistentData().m_128347_("knockback", FoxFire ? 0.1D : (1.0D * Math.max(CNT6, 0.75D)));
/* 237 */       RangeAttackProcedure.execute(world, x, y + entity.m_20206_() * 0.5D, z, entity);
/* 238 */       entity.getPersistentData().m_128347_("effect", 3.0D);
/* 239 */       Effect7Procedure.execute(world, x, y + entity.m_20206_() * 0.5D, z, entity);
/* 240 */       entity.getPersistentData().m_128347_("effect", 0.0D);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIEmberInsectsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */