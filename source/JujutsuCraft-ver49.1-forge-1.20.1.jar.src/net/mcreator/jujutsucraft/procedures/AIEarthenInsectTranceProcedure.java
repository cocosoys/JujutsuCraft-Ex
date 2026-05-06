/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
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
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIEarthenInsectTranceProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     Entity entity_a = null;
/*  30 */     boolean logic_a = false;
/*  31 */     boolean logic_b = false;
/*  32 */     boolean reverse = false;
/*  33 */     boolean FoxFire = false;
/*  34 */     double z_pos = 0.0D;
/*  35 */     double y_pos = 0.0D;
/*  36 */     double x_pos = 0.0D;
/*  37 */     double x_power = 0.0D;
/*  38 */     double y_power = 0.0D;
/*  39 */     double z_power = 0.0D;
/*  40 */     double dis = 0.0D;
/*  41 */     double yaw = 0.0D;
/*  42 */     double pitch = 0.0D;
/*  43 */     double CNT6 = 0.0D;
/*  44 */     double speed = 0.0D;
/*  45 */     double start_time = 0.0D;
/*  46 */     double x_target = 0.0D;
/*  47 */     double y_target = 0.0D;
/*  48 */     double z_target = 0.0D;
/*  49 */     if (entity.m_6084_()) {
/*  50 */       if (entity.getPersistentData().m_128459_("move") == 0.0D) {
/*  51 */         entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  52 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  53 */           LogicOwnerExistProcedure.execute(world, entity)) {
/*  54 */           entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  55 */           if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  56 */             if (entity.getPersistentData().m_128459_("position_pitch") == 0.0D) {
/*  57 */               entity.getPersistentData().m_128347_("cnt_x", Math.max(entity.getPersistentData().m_128459_("cnt_x"), 2.0D));
/*     */             }
/*  59 */             if (entity.getPersistentData().m_128459_("cnt_x") == 0.0D) {
/*  60 */               if (entity_a.getPersistentData().m_128459_("skill") != 0.0D && 
/*  61 */                 entity_a.getPersistentData().m_128471_("attack")) {
/*  62 */                 entity.getPersistentData().m_128347_("cnt_x", 1.0D);
/*     */               }
/*     */             }
/*  65 */             else if (entity.getPersistentData().m_128459_("cnt_x") == 1.0D) {
/*  66 */               if (entity_a.getPersistentData().m_128459_("skill") == 0.0D) {
/*  67 */                 entity.getPersistentData().m_128347_("cnt_x", 2.0D);
/*     */               }
/*     */             } else {
/*  70 */               entity.getPersistentData().m_128347_("cnt_x", entity.getPersistentData().m_128459_("cnt_x") + 1.0D);
/*  71 */               if (entity.getPersistentData().m_128459_("cnt_x") > 10.0D) {
/*  72 */                 ResetCounterProcedure.execute(entity);
/*  73 */                 entity.getPersistentData().m_128347_("cnt_x", 0.0D);
/*  74 */                 entity.getPersistentData().m_128347_("cnt_x2", entity.getPersistentData().m_128459_("cnt_x2") + 1.0D);
/*  75 */                 entity.getPersistentData().m_128347_("move", entity.getPersistentData().m_128459_("cnt_x2"));
/*     */               } 
/*     */             } 
/*  78 */             logic_a = true;
/*  79 */             yaw = entity_a.m_146908_();
/*  80 */             pitch = entity_a.m_146909_();
/*  81 */             x_power = entity.m_20185_();
/*  82 */             y_power = entity.m_20186_();
/*  83 */             z_power = entity.m_20189_();
/*  84 */             x_target = entity_a.m_20185_() + Math.cos(Math.toRadians(yaw + 90.0D + entity.getPersistentData().m_128459_("position_yaw"))) * (2.75D + entity_a.m_20205_());
/*  85 */             y_target = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D + entity.getPersistentData().m_128459_("position_pitch");
/*  86 */             z_target = entity_a.m_20189_() + Math.sin(Math.toRadians(yaw + 90.0D + entity.getPersistentData().m_128459_("position_yaw"))) * (2.75D + entity_a.m_20205_());
/*  87 */             if (Math.abs(x_target - x_power) > 0.5D) {
/*  88 */               x_target = x_power + ((x_power > x_target) ? -0.5D : 0.5D);
/*     */             }
/*  90 */             if (Math.abs(y_target - y_power) > 0.5D) {
/*  91 */               y_target = y_power + ((y_power > y_target) ? -0.5D : 0.5D);
/*     */             }
/*  93 */             if (Math.abs(z_target - z_power) > 0.5D) {
/*  94 */               z_target = z_power + ((z_power > z_target) ? -0.5D : 0.5D);
/*     */             }
/*     */             
/*  97 */             Entity _ent = entity;
/*  98 */             _ent.m_6021_(x_target, y_target, z_target);
/*  99 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 100 */               _serverPlayer.f_8906_.m_9774_(x_target, y_target, z_target, _ent.m_146908_(), _ent.m_146909_()); }
/*     */             
/* 102 */             entity.m_20256_(new Vec3(entity_a.m_20184_().m_7096_(), entity_a.m_20096_() ? 0.0D : entity_a.m_20184_().m_7098_(), entity_a.m_20184_().m_7094_()));
/*     */             
/* 104 */             _ent = entity;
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
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 119 */         if (!logic_a || entity.getPersistentData().m_128459_("cnt_life") >= 600.0D) {
/*     */           
/* 121 */           Entity _ent = entity;
/* 122 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 123 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 124 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 129 */         entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 130 */         start_time = 1.0D;
/* 131 */         x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/* 132 */         y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/* 133 */         z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/* 134 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/* 135 */           LogicOwnerExistProcedure.execute(world, entity)) {
/* 136 */           entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 137 */           if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*     */             
/* 139 */             x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */             
/* 141 */             y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */             
/* 143 */             z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/* 144 */             dis = 8.0D;
/* 145 */             logic_a = false;
/* 146 */             for (int index0 = 0; index0 < 8; index0++) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 154 */               Vec3 _center = new Vec3(entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_(), entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_(), entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_());
/* 155 */               List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(8.0D), e -> true);
/* 156 */               for (Entity entityiterator : _entfound) {
/* 157 */                 if (entity != entityiterator && 
/* 158 */                   LogicAttackProcedure.execute(world, entity, entityiterator) && !entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo")))) {
/* 159 */                   logic_a = true;
/* 160 */                   x_pos = entityiterator.m_20185_();
/* 161 */                   y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 162 */                   z_pos = entityiterator.m_20189_();
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */               
/* 168 */               dis += 8.0D;
/* 169 */               if (logic_a) {
/*     */                 break;
/*     */               }
/*     */             } 
/* 173 */             if (entity.getPersistentData().m_128459_("cnt1") <= start_time) {
/* 174 */               RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 179 */         CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/* 180 */         if (entity.getPersistentData().m_128459_("cnt1") >= start_time) {
/* 181 */           entity.getPersistentData().m_128379_("canFly", true);
/* 182 */           GetPowerForwardProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 183 */           if (entity.getPersistentData().m_128459_("cnt1") == start_time) {
/* 184 */             if (world instanceof Level) { Level _level = (Level)world;
/* 185 */               if (!_level.m_5776_()) {
/* 186 */                 _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.0F);
/*     */               } else {
/* 188 */                 _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.0F, false);
/*     */               }  }
/*     */             
/* 191 */             x_power = entity.getPersistentData().m_128459_("x_power") * (1.0D + entity.getPersistentData().m_128459_("speed"));
/* 192 */             y_power = entity.getPersistentData().m_128459_("y_power") * (1.0D + entity.getPersistentData().m_128459_("speed"));
/* 193 */             z_power = entity.getPersistentData().m_128459_("z_power") * (1.0D + entity.getPersistentData().m_128459_("speed"));
/*     */           } else {
/* 195 */             speed = 0.125D;
/* 196 */             if (entity.m_20184_().m_7096_() > entity.getPersistentData().m_128459_("x_power") * (1.0D + entity.getPersistentData().m_128459_("speed"))) {
/* 197 */               x_power = entity.m_20184_().m_7096_() - speed;
/*     */             } else {
/* 199 */               x_power = entity.m_20184_().m_7096_() + speed;
/*     */             } 
/* 201 */             if (entity.m_20184_().m_7098_() > entity.getPersistentData().m_128459_("y_power") * (1.0D + entity.getPersistentData().m_128459_("speed"))) {
/* 202 */               y_power = entity.m_20184_().m_7098_() - speed;
/*     */             } else {
/* 204 */               y_power = entity.m_20184_().m_7098_() + speed;
/*     */             } 
/* 206 */             if (entity.m_20184_().m_7094_() > entity.getPersistentData().m_128459_("z_power") * (1.0D + entity.getPersistentData().m_128459_("speed"))) {
/* 207 */               z_power = entity.m_20184_().m_7094_() - speed;
/*     */             } else {
/* 209 */               z_power = entity.m_20184_().m_7094_() + speed;
/*     */             } 
/*     */           } 
/* 212 */           speed = Math.sqrt(Math.pow(x_power, 2.0D) + Math.pow(y_power, 2.0D) + Math.pow(z_power, 2.0D));
/* 213 */           if (speed < 1.5D * (1.0D + entity.getPersistentData().m_128459_("speed"))) {
/* 214 */             speed = 1.5D * (1.0D + entity.getPersistentData().m_128459_("speed")) / Math.max(speed, 0.01D);
/* 215 */             x_power *= speed;
/* 216 */             y_power *= speed;
/* 217 */             z_power *= speed;
/*     */           } 
/* 219 */           if (!entity.getPersistentData().m_128471_("Stop")) {
/* 220 */             entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 221 */             BulletDomainHit2Procedure.execute(world, entity);
/* 222 */             RotateEntityProcedure.execute(entity
/* 223 */                 .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() + entity
/* 224 */                 .m_20184_().m_7096_() * 10.0D, entity
/* 225 */                 .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() + entity
/* 226 */                 .m_20184_().m_7098_() * 10.0D, entity
/* 227 */                 .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() + entity
/* 228 */                 .m_20184_().m_7094_() * 10.0D, entity);
/*     */           } else {
/*     */             
/* 231 */             entity.getPersistentData().m_128379_("Stop", false);
/*     */           } 
/* 233 */           entity.getPersistentData().m_128347_("Damage", 9.0D * Math.max(CNT6, 0.75D));
/* 234 */           entity.getPersistentData().m_128347_("Range", 2.5D);
/* 235 */           entity.getPersistentData().m_128347_("knockback", 0.25D * Math.max(CNT6, 0.75D));
/* 236 */           entity.getPersistentData().m_128379_("attack", true);
/* 237 */           RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/*     */         } 
/* 239 */         if (entity.getPersistentData().m_128459_("cnt1") > 40.0D) {
/* 240 */           entity.getPersistentData().m_128347_("move", 0.0D);
/*     */         }
/*     */       } 
/*     */     }
/* 244 */     if (!entity.m_6084_() && 
/* 245 */       !entity.getPersistentData().m_128471_("flag_die")) {
/* 246 */       entity.getPersistentData().m_128379_("flag_die", true);
/* 247 */       if (world instanceof Level) { Level _level = (Level)world;
/* 248 */         if (!_level.m_5776_()) {
/* 249 */           _level.m_5594_(null, BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.5F, 1.0F);
/*     */         } else {
/*     */           
/* 252 */           _level.m_7785_(entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.5F, 1.0F, false);
/*     */         }  }
/*     */ 
/*     */       
/* 256 */       entity.getPersistentData().m_128347_("Damage", 12.0D * Math.max(CNT6, 0.75D));
/* 257 */       entity.getPersistentData().m_128347_("Range", 12.0D);
/* 258 */       entity.getPersistentData().m_128347_("knockback", 0.25D * Math.max(CNT6, 0.75D));
/* 259 */       entity.getPersistentData().m_128347_("effect", 15.0D);
/* 260 */       entity.getPersistentData().m_128347_("COOLDOWN_TICKS", 50.0D);
/* 261 */       entity.getPersistentData().m_128379_("attack", false);
/* 262 */       RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/* 263 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 264 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), 8, 0.125D, 0.125D, 0.125D, 0.25D); }
/* 265 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 266 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123763_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), 32, 0.125D, 0.125D, 0.125D, 0.5D); }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIEarthenInsectTranceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */