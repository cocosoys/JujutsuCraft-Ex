/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class AIWoodenSpear2Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  20 */     if (entity == null)
/*     */       return; 
/*  22 */     boolean logic_a = false;
/*  23 */     boolean attack = false;
/*  24 */     Entity entity_a = null;
/*  25 */     double x_pos = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double z_pos = 0.0D;
/*  28 */     double yaw = 0.0D;
/*  29 */     double pitch = 0.0D;
/*  30 */     double x_power = 0.0D;
/*  31 */     double y_power = 0.0D;
/*  32 */     double z_power = 0.0D;
/*  33 */     double x_target = 0.0D;
/*  34 */     double y_target = 0.0D;
/*  35 */     double z_target = 0.0D;
/*  36 */     double yaw_cal = 0.0D;
/*  37 */     double pitch_cal = 0.0D;
/*  38 */     double move_power = 0.0D;
/*  39 */     double CNT6 = 0.0D;
/*  40 */     double distance = 0.0D;
/*  41 */     attack = false;
/*  42 */     x_power = entity.getPersistentData().m_128459_("x_power");
/*  43 */     y_power = entity.getPersistentData().m_128459_("y_power");
/*  44 */     z_power = entity.getPersistentData().m_128459_("z_power");
/*  45 */     if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D) {
/*  46 */       yaw = (entity.m_146908_() % 360.0F);
/*  47 */       pitch = entity.m_146909_();
/*  48 */       if (LogicOwnerExistProcedure.execute(world, entity)) {
/*  49 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  50 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  51 */           Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  52 */             Mob mob1 = (Mob)entity_a; x_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  53 */             Mob mob2 = (Mob)entity_a; mob1 = (Mob)entity_a; y_pos = ((entity_a instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  54 */             mob1 = (Mob)entity_a; z_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*     */           } else {
/*     */             
/*  57 */             x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(48.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */             
/*  59 */             y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(48.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */             
/*  61 */             z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(48.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/*     */           } 
/*     */         } 
/*     */       } 
/*  65 */       RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */       
/*  67 */       Entity entity1 = entity;
/*  68 */       entity1.m_146922_(entity.m_146908_() % 360.0F);
/*  69 */       entity1.m_146926_(entity.m_146909_());
/*  70 */       entity1.m_5618_(entity1.m_146908_());
/*  71 */       entity1.m_5616_(entity1.m_146908_());
/*  72 */       entity1.f_19859_ = entity1.m_146908_();
/*  73 */       entity1.f_19860_ = entity1.m_146909_();
/*  74 */       if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  75 */         _entity.f_20884_ = _entity.m_146908_();
/*  76 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/*  79 */       move_power = (entity.getPersistentData().m_128459_("cnt3") < 20.0D) ? 8.0D : 16.0D;
/*  80 */       yaw_cal = entity.m_146908_() - yaw;
/*  81 */       if ((yaw_cal >= 180.0D && yaw_cal < 360.0D) || (yaw_cal >= -180.0D && yaw_cal < 0.0D)) {
/*  82 */         yaw -= Math.min(360.0D - Math.abs(yaw_cal), Math.abs(yaw_cal)) / move_power;
/*     */       } else {
/*  84 */         yaw += Math.min(360.0D - Math.abs(yaw_cal), Math.abs(yaw_cal)) / move_power;
/*     */       } 
/*  86 */       pitch_cal = Math.abs(pitch - entity.m_146909_());
/*  87 */       if (pitch > entity.m_146909_()) {
/*  88 */         pitch -= pitch_cal / move_power;
/*     */       } else {
/*  90 */         pitch += pitch_cal / move_power;
/*     */       } 
/*     */       
/*  93 */       entity1 = entity;
/*  94 */       entity1.m_146922_((float)yaw);
/*  95 */       entity1.m_146926_((float)pitch);
/*  96 */       entity1.m_5618_(entity1.m_146908_());
/*  97 */       entity1.m_5616_(entity1.m_146908_());
/*  98 */       entity1.f_19859_ = entity1.m_146908_();
/*  99 */       entity1.f_19860_ = entity1.m_146909_();
/* 100 */       if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/* 101 */         _entity.f_20884_ = _entity.m_146908_();
/* 102 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */     
/*     */     } 
/*     */     
/* 106 */     yaw = entity.m_146908_();
/* 107 */     pitch = entity.m_146909_();
/*     */     
/* 109 */     Entity _ent = entity;
/* 110 */     _ent.m_146922_((float)yaw);
/* 111 */     _ent.m_146926_((float)pitch);
/* 112 */     _ent.m_5618_(_ent.m_146908_());
/* 113 */     _ent.m_5616_(_ent.m_146908_());
/* 114 */     _ent.f_19859_ = _ent.m_146908_();
/* 115 */     _ent.f_19860_ = _ent.m_146909_();
/* 116 */     if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 117 */       _entity.f_20884_ = _entity.m_146908_();
/* 118 */       _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */     
/* 121 */     entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 1.0D);
/* 122 */     entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 1.0D);
/* 123 */     entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 1.0D);
/*     */     
/* 125 */     _ent = entity;
/* 126 */     _ent.m_146922_((float)yaw);
/* 127 */     _ent.m_146926_((float)pitch);
/* 128 */     _ent.m_5618_(_ent.m_146908_());
/* 129 */     _ent.m_5616_(_ent.m_146908_());
/* 130 */     _ent.f_19859_ = _ent.m_146908_();
/* 131 */     _ent.f_19860_ = _ent.m_146909_();
/* 132 */     if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 133 */       _entity.f_20884_ = _entity.m_146908_();
/* 134 */       _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */     
/* 137 */     if (entity.getPersistentData().m_128459_("cnt3") < 20.0D) {
/* 138 */       attack = false;
/*     */     } else {
/* 140 */       if (entity.getPersistentData().m_128459_("cnt4") == 0.0D) {
/* 141 */         entity.getPersistentData().m_128347_("cnt4", 1.0D);
/* 142 */         if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 143 */             _level.m_254849_(null, x, y, z, 0.0F, Level.ExplosionInteraction.NONE);  }
/*     */       
/* 145 */       }  attack = true;
/* 146 */       for (int index0 = 0; index0 < 2; index0++) {
/* 147 */         x_pos = entity.m_20185_();
/* 148 */         y_pos = entity.m_20186_();
/* 149 */         z_pos = entity.m_20189_();
/* 150 */         entity.getPersistentData().m_128347_("Damage", 15.0D);
/* 151 */         entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 152 */         entity.getPersistentData().m_128347_("Range", 3.0D);
/* 153 */         entity.getPersistentData().m_128347_("effect", 1.0D);
/* 154 */         RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/* 155 */         x_pos += x_power;
/* 156 */         y_pos += y_power;
/* 157 */         z_pos += z_power;
/* 158 */         if (entity.getPersistentData().m_128471_("Stop")) {
/* 159 */           entity.getPersistentData().m_128379_("Stop", false);
/* 160 */           attack = false;
/*     */           break;
/*     */         } 
/* 163 */         if (!entity.m_5830_()) {
/*     */           
/* 165 */           Entity entity1 = entity;
/* 166 */           entity1.m_6021_(x_pos, y_pos, z_pos);
/* 167 */           if (entity1 instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)entity1;
/* 168 */             _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, entity1.m_146908_(), entity1.m_146909_()); }
/*     */           
/* 170 */           if (entity.m_5830_()) {
/* 171 */             if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 172 */                 _level.m_254849_(null, x_pos, y_pos, z_pos, 0.0F, Level.ExplosionInteraction.NONE);  }
/* 173 */              if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 174 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, 8, 0.5D, 0.5D, 0.5D, 0.5D); }
/* 175 */              if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 176 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, 8, 0.5D, 0.5D, 0.5D, 0.5D); }
/* 177 */              world.m_46796_(2001, BlockPos.m_274561_(x_pos, y_pos, z_pos), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos))));
/* 178 */             entity.getPersistentData().m_128347_("BlockRange", (1.0F * entity.m_20205_()));
/* 179 */             entity.getPersistentData().m_128347_("BlockDamage", (entity.m_20205_() * 1.0F) * CNT6);
/* 180 */             BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */           } 
/*     */         } else {
/* 183 */           entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 2.0D);
/* 184 */           attack = false;
/*     */           break;
/*     */         } 
/*     */       } 
/* 188 */       BulletDomainHit2Procedure.execute(world, entity);
/*     */     } 
/* 190 */     if (entity.getPersistentData().m_128459_("cnt3") > 60.0D) {
/*     */       
/* 192 */       _ent = entity;
/* 193 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 194 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 195 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*     */       }
/*     */     } 
/*     */     
/* 199 */     if (attack) {
/* 200 */       entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 201 */       entity.getPersistentData().m_128347_("knockback", 0.5D);
/*     */     } else {
/* 203 */       entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 204 */       entity.getPersistentData().m_128347_("knockback", 0.1D);
/* 205 */       entity.getPersistentData().m_128347_("target_type", 1.0D);
/*     */     } 
/* 207 */     entity.getPersistentData().m_128347_("Damage", 15.0D);
/* 208 */     entity.getPersistentData().m_128347_("Range", 3.0D);
/* 209 */     entity.getPersistentData().m_128347_("effect", 1.0D);
/* 210 */     RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/* 211 */     entity.getPersistentData().m_128347_("target_type", 0.0D);
/* 212 */     entity.getPersistentData().m_128347_("Damage", 0.0D);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIWoodenSpear2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */