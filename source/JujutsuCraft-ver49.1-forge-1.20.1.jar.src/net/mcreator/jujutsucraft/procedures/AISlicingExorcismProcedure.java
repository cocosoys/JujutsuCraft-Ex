/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.Holder;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AISlicingExorcismProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  30 */     if (entity == null)
/*     */       return; 
/*  32 */     boolean logic_a = false;
/*  33 */     Entity entity_a = null;
/*  34 */     double z_pos = 0.0D;
/*  35 */     double y_pos = 0.0D;
/*  36 */     double x_pos = 0.0D;
/*  37 */     double loop_num = 0.0D;
/*  38 */     double x_power = 0.0D;
/*  39 */     double y_power = 0.0D;
/*  40 */     double z_power = 0.0D;
/*  41 */     double pitch = 0.0D;
/*  42 */     double yaw = 0.0D;
/*  43 */     double CNT6 = 0.0D;
/*  44 */     if (world instanceof Level) { Level _level = (Level)world;
/*  45 */       if (!_level.m_5776_()) {
/*  46 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.25F);
/*     */       } else {
/*  48 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.25F, false);
/*     */       }  }
/*     */     
/*  51 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  52 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  53 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  54 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D) {
/*  55 */         if (LogicOwnerExistProcedure.execute(world, entity)) {
/*  56 */           entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  57 */           if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  58 */             if (entity_a.getPersistentData().m_128459_("skill") > 0.0D) {
/*  59 */               entity.m_20256_(new Vec3(entity_a.m_20184_().m_7096_(), entity_a.m_20096_() ? 0.0D : entity_a.m_20184_().m_7098_(), entity_a.m_20184_().m_7094_()));
/*     */               
/*  61 */               Entity _ent = entity;
/*  62 */               _ent.m_146922_(entity_a.m_146908_());
/*  63 */               _ent.m_146926_(entity_a.m_146909_());
/*  64 */               _ent.m_5618_(_ent.m_146908_());
/*  65 */               _ent.m_5616_(_ent.m_146908_());
/*  66 */               _ent.f_19859_ = _ent.m_146908_();
/*  67 */               _ent.f_19860_ = _ent.m_146909_();
/*  68 */               if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  69 */                 _entity.f_20884_ = _entity.m_146908_();
/*  70 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/*  73 */               yaw = Math.toRadians((entity_a.m_146908_() + 90.0F));
/*  74 */               pitch = Math.toRadians(entity_a.m_146909_());
/*     */               
/*  76 */               _ent = entity;
/*  77 */               _ent.m_6021_(entity_a.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * (1.0F + entity_a.m_20205_()), entity_a.m_20186_() + entity_a.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * (1.0F + entity_a.m_20205_()), entity_a
/*  78 */                   .m_20189_() + Math.sin(yaw) * Math.cos(pitch) * (1.0F + entity_a.m_20205_()));
/*  79 */               if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  80 */                 _serverPlayer.f_8906_.m_9774_(entity_a.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * (1.0F + entity_a.m_20205_()), entity_a
/*  81 */                     .m_20186_() + entity_a.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * (1.0F + entity_a.m_20205_()), entity_a.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * (1.0F + entity_a.m_20205_()), _ent.m_146908_(), _ent
/*  82 */                     .m_146909_()); }
/*     */               
/*  84 */               entity.getPersistentData().m_128347_("cnt6", Math.max(entity.getPersistentData().m_128459_("cnt6"), entity_a.getPersistentData().m_128459_("cnt6")));
/*  85 */               entity.getPersistentData().m_128347_("cnt1", 0.0D);
/*     */             } else {
/*  87 */               Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  88 */                 Mob mob = (Mob)entity_a;
/*  89 */                 mob = (Mob)entity_a;
/*  90 */                 mob = (Mob)entity_a; mob = (Mob)entity_a;
/*  91 */                 mob = (Mob)entity_a;
/*  92 */                 x_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123341_();
/*  93 */                 mob = (Mob)entity_a;
/*  94 */                 mob = (Mob)entity_a;
/*  95 */                 mob = (Mob)entity_a; mob = (Mob)entity_a;
/*  96 */                 mob = (Mob)entity_a;
/*  97 */                 y_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123342_();
/*  98 */                 mob = (Mob)entity_a;
/*  99 */                 mob = (Mob)entity_a;
/* 100 */                 mob = (Mob)entity_a; mob = (Mob)entity_a;
/* 101 */                 mob = (Mob)entity_a;
/* 102 */                 z_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123343_();
/*     */               } else {
/*     */                 
/* 105 */                 x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */                 
/* 107 */                 y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */                 
/* 109 */                 z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/*     */               } 
/* 111 */               RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 112 */               entity.getPersistentData().m_128347_("yaw", entity.m_146908_());
/* 113 */               entity.getPersistentData().m_128347_("pitch", entity.m_146909_());
/* 114 */               entity.getPersistentData().m_128347_("yaw_fix", 0.0D);
/* 115 */               entity.getPersistentData().m_128347_("pitch_fix", 0.0D);
/* 116 */               entity.getPersistentData().m_128347_("old_x", x);
/* 117 */               entity.getPersistentData().m_128347_("old_y", y);
/* 118 */               entity.getPersistentData().m_128347_("old_z", z);
/* 119 */               entity.getPersistentData().m_128347_("cnt1", 14.0D);
/* 120 */               entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*     */             } 
/*     */           } else {
/* 123 */             entity.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_286979_)), 9999.0F);
/*     */           } 
/*     */         } else {
/* 126 */           entity.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_286979_)), 9999.0F);
/*     */         } 
/*     */       } else {
/* 129 */         entity.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_286979_)), 9999.0F);
/*     */       }
/*     */     
/* 132 */     } else if (entity.getPersistentData().m_128459_("cnt1") >= 15.0D) {
/* 133 */       if (entity.getPersistentData().m_128459_("cnt2") > 0.0D) {
/* 134 */         entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/* 135 */         if (entity.getPersistentData().m_128459_("cnt2") > 1.0D) {
/* 136 */           entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 137 */           entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 138 */           if (entity.getPersistentData().m_128459_("move") == 0.0D) {
/* 139 */             if (entity.getPersistentData().m_128459_("cnt3") % 2.0D == 1.0D) {
/* 140 */               entity.getPersistentData().m_128347_("yaw_fix", 30.0D + Math.random() * 22.5D);
/*     */             } else {
/* 142 */               entity.getPersistentData().m_128347_("yaw_fix", (30.0D + Math.random() * 22.5D) * -1.0D);
/*     */             } 
/* 144 */             if (entity.getPersistentData().m_128459_("cnt3") % 6.0D <= 2.0D) {
/* 145 */               entity.getPersistentData().m_128347_("pitch_fix", 20.0D + Math.random() * 10.0D);
/*     */             } else {
/* 147 */               entity.getPersistentData().m_128347_("pitch_fix", (20.0D + Math.random() * 10.0D) * -1.0D);
/*     */             } 
/*     */           } 
/*     */         } 
/* 151 */         x_pos = entity.getPersistentData().m_128459_("old_x");
/* 152 */         y_pos = entity.getPersistentData().m_128459_("old_y");
/* 153 */         z_pos = entity.getPersistentData().m_128459_("old_z");
/* 154 */         x_power = x - x_pos;
/* 155 */         y_power = y - y_pos;
/* 156 */         z_power = z - z_pos;
/* 157 */         loop_num = Math.sqrt(Math.pow(x_power, 2.0D) + Math.pow(y_power, 2.0D) + Math.pow(z_power, 2.0D));
/* 158 */         if (loop_num > 0.0D) {
/* 159 */           x_power /= loop_num;
/* 160 */           y_power /= loop_num;
/* 161 */           z_power /= loop_num;
/* 162 */           for (int index0 = 0; index0 < (int)Math.ceil(loop_num * 10.0D); index0++) {
/* 163 */             if (Math.abs(entity.m_20184_().m_7096_()) > Math.abs(entity.m_20184_().m_7094_()))
/* 164 */             { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 165 */                 _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 166 */                       (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle dust 0.471 0.000 0.000 1 ~ ~ ~ 0.0 0.0 0.2 1 1 force"); }
/*     */               
/*     */                }
/* 169 */             else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 170 */               _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 171 */                     (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle dust 0.471 0.000 0.000 1 ~ ~ ~ 0.2 0.0 0.0 1 1 force"); }
/*     */ 
/*     */             
/* 174 */             x_pos += x_power * 0.1D;
/* 175 */             y_pos += y_power * 0.1D;
/* 176 */             z_pos += z_power * 0.1D;
/*     */           } 
/*     */         } 
/* 179 */         entity.getPersistentData().m_128347_("old_x", x);
/* 180 */         entity.getPersistentData().m_128347_("old_y", y);
/* 181 */         entity.getPersistentData().m_128347_("old_z", z);
/* 182 */         if (!entity.getPersistentData().m_128471_("Stop")) {
/*     */           
/* 184 */           Entity _ent = entity;
/* 185 */           _ent.m_146922_((float)(entity.getPersistentData().m_128459_("yaw") + entity.getPersistentData().m_128459_("yaw_fix")));
/* 186 */           _ent.m_146926_((float)(entity.getPersistentData().m_128459_("pitch") + entity.getPersistentData().m_128459_("pitch_fix")));
/* 187 */           _ent.m_5618_(_ent.m_146908_());
/* 188 */           _ent.m_5616_(_ent.m_146908_());
/* 189 */           _ent.f_19859_ = _ent.m_146908_();
/* 190 */           _ent.f_19860_ = _ent.m_146909_();
/* 191 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 192 */             _entity.f_20884_ = _entity.m_146908_();
/* 193 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/* 196 */           entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/* 197 */           entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/* 198 */           entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/* 199 */           entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 0.75D, entity.getPersistentData().m_128459_("y_power") * 0.75D, entity.getPersistentData().m_128459_("z_power") * 0.75D));
/* 200 */           BulletDomainHit2Procedure.execute(world, entity);
/*     */         } else {
/* 202 */           entity.getPersistentData().m_128379_("Stop", false);
/*     */         } 
/*     */       } 
/* 205 */       entity.getPersistentData().m_128347_("Damage", 18.0D * CNT6);
/* 206 */       entity.getPersistentData().m_128347_("Range", 4.0D);
/* 207 */       entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 208 */       entity.getPersistentData().m_128347_("effect", 11.0D);
/* 209 */       RangeAttackProcedure.execute(world, x, y, z, entity);
/* 210 */       entity.getPersistentData().m_128347_("BlockRange", 1.0D);
/* 211 */       entity.getPersistentData().m_128347_("BlockDamage", 1.0D * CNT6);
/* 212 */       BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/*     */     } 
/*     */     
/* 215 */     if (entity.m_20071_()) {
/* 216 */       entity.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268433_)), 9999.0F);
/*     */     }
/* 218 */     if (!entity.m_6084_() || entity.getPersistentData().m_128459_("cnt1") > 45.0D) {
/* 219 */       x_pos = entity.m_20185_();
/* 220 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 221 */       z_pos = entity.m_20189_();
/* 222 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 223 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x_pos, y_pos, z_pos, 10, 0.2D, 0.2D, 0.2D, 0.1D); }
/* 224 */        if (!entity.m_9236_().m_5776_())
/* 225 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AISlicingExorcismProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */