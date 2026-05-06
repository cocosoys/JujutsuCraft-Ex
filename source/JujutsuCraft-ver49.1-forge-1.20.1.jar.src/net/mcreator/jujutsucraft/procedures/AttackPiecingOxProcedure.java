/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AttackPiecingOxProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  25 */     if (entity == null)
/*     */       return; 
/*  27 */     boolean rotate = false;
/*  28 */     double x_pos = 0.0D;
/*  29 */     double y_pos = 0.0D;
/*  30 */     double z_pos = 0.0D;
/*  31 */     double HP = 0.0D;
/*  32 */     double yaw = 0.0D;
/*  33 */     double pitch = 0.0D;
/*  34 */     double level_jump = 0.0D;
/*  35 */     double level = 0.0D;
/*  36 */     double level_speed = 0.0D;
/*  37 */     double x_power = 0.0D;
/*  38 */     double y_power = 0.0D;
/*  39 */     double z_power = 0.0D;
/*  40 */     double dis = 0.0D;
/*  41 */     double speed = 0.0D;
/*  42 */     Entity entity_a = null;
/*  43 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  44 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.HIGH_SPEED.get(), 5, 0, false, false));  }
/*  45 */      entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  46 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  47 */       if (OnGroundProcedure.execute(world, entity)) {
/*  48 */         world.m_46796_(2001, BlockPos.m_274561_(x, y - 1.0D, z), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x, y - 1.0D, z))));
/*  49 */         entity.getPersistentData().m_128347_("cnt1", 0.0D);
/*  50 */         entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  51 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  52 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 5, 9, false, false));  }
/*  53 */          if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/*  54 */             _level.m_254849_(null, x, y, z, 0.0F, Level.ExplosionInteraction.NONE);  }
/*  55 */          if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  56 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, 20, 0.1D, 0.0D, 0.1D, 0.5D); }
/*     */       
/*  58 */       } else if (entity.getPersistentData().m_128459_("cnt1") > 200.0D) {
/*  59 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       } 
/*     */     } else {
/*     */       
/*  63 */       if (entity.getPersistentData().m_128459_("cnt1") >= 5.0D) {
/*  64 */         if (entity.getPersistentData().m_128459_("cnt1") == 5.0D) {
/*  65 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  66 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, 20, 0.1D, 0.0D, 0.1D, 0.5D); }
/*  67 */            if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  68 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x, y, z, 20, 1.0D, 0.0D, 1.0D, 0.5D); }
/*  69 */            if (world instanceof Level) { Level _level = (Level)world;
/*  70 */             if (!_level.m_5776_()) {
/*  71 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.0F, 0.5F);
/*     */             } else {
/*  73 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.0F, 0.5F, false);
/*     */             }  }
/*     */           
/*  76 */           if (world instanceof Level) { Level _level = (Level)world;
/*  77 */             if (!_level.m_5776_()) {
/*  78 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.0F, 0.75F);
/*     */             } else {
/*  80 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.0F, 0.75F, false);
/*     */             }  }
/*     */           
/*  83 */           entity_a = entity;
/*  84 */           if (entity.m_20160_() && 
/*  85 */             entity.m_146895_() instanceof LivingEntity) {
/*  86 */             entity_a = entity.m_146895_();
/*     */           }
/*     */           
/*  89 */           Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  90 */             Mob mob1 = (Mob)entity_a; x_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  91 */             Mob mob2 = (Mob)entity_a; mob1 = (Mob)entity_a; y_pos = ((entity_a instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  92 */             mob1 = (Mob)entity_a; z_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*  93 */             RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */             
/*  95 */             Entity _ent = entity_a;
/*  96 */             _ent.m_146922_(entity.m_146908_());
/*  97 */             _ent.m_146926_(entity.m_146909_());
/*  98 */             _ent.m_5618_(_ent.m_146908_());
/*  99 */             _ent.m_5616_(_ent.m_146908_());
/* 100 */             _ent.f_19859_ = _ent.m_146908_();
/* 101 */             _ent.f_19860_ = _ent.m_146909_();
/* 102 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 103 */               _entity.f_20884_ = _entity.m_146908_();
/* 104 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */           
/*     */           } 
/*     */           
/* 108 */           entity.getPersistentData().m_128347_("x_power", (entity_a.m_20154_()).f_82479_ * 3.0D);
/* 109 */           entity.getPersistentData().m_128347_("y_power", (entity_a.m_20154_()).f_82480_ * 3.0D);
/* 110 */           entity.getPersistentData().m_128347_("z_power", (entity_a.m_20154_()).f_82481_ * 3.0D);
/* 111 */           if (entity instanceof net.mcreator.jujutsucraft.entity.TruckEntity) {
/* 112 */             entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_power") * 1.5D);
/* 113 */             entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_power") * 1.5D);
/* 114 */             entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_power") * 1.5D);
/*     */           } 
/*     */         } 
/* 117 */         x_pos = entity.getPersistentData().m_128459_("old_x");
/* 118 */         y_pos = entity.getPersistentData().m_128459_("old_y");
/* 119 */         z_pos = entity.getPersistentData().m_128459_("old_z");
/* 120 */         x_power = x_pos - x;
/* 121 */         y_power = y_pos - y;
/* 122 */         z_power = z_pos - z;
/* 123 */         dis = Math.sqrt(Math.pow(x_power, 2.0D) + Math.pow(y_power, 2.0D) + Math.pow(z_power, 2.0D));
/* 124 */         if (dis > 0.0D) {
/* 125 */           x_power /= dis;
/* 126 */           y_power /= dis;
/* 127 */           z_power /= dis;
/* 128 */           entity.getPersistentData().m_128347_("x_knockback", entity.getPersistentData().m_128459_("x_power") * 1.0D);
/* 129 */           entity.getPersistentData().m_128347_("y_knockback", 0.5D);
/* 130 */           entity.getPersistentData().m_128347_("z_knockback", entity.getPersistentData().m_128459_("z_power") * 1.0D);
/* 131 */           for (int index0 = 0; index0 < (int)Math.round(dis); index0++) {
/* 132 */             entity.getPersistentData().m_128347_("Damage", 15.0D * (1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D));
/* 133 */             entity.getPersistentData().m_128347_("Range", (3.0F + entity.m_20206_()));
/* 134 */             entity.getPersistentData().m_128347_("knockback", 0.1D);
/* 135 */             entity.getPersistentData().m_128379_("attack", true);
/* 136 */             RangeAttackProcedure.execute(world, x_pos, y_pos + entity.m_20206_() * 0.5D, z_pos, entity);
/* 137 */             entity.getPersistentData().m_128347_("Range", (3.0F + entity.m_20206_()));
/* 138 */             entity.getPersistentData().m_128347_("effect", -1.0D);
/* 139 */             entity.getPersistentData().m_128347_("knockback", ((entity.getPersistentData().m_128459_("cnt1") <= 13.0D) ? true : 2));
/* 140 */             KnockbackProcedure.execute(world, x_pos, y_pos + entity.m_20206_() * 0.5D, z_pos, entity);
/* 141 */             x_pos += x_power * 1.0D;
/* 142 */             y_pos += y_power * 1.0D;
/* 143 */             z_pos += z_power * 1.0D;
/*     */           } 
/* 145 */           entity.getPersistentData().m_128347_("x_knockback", 0.0D);
/* 146 */           entity.getPersistentData().m_128347_("y_knockback", 0.0D);
/* 147 */           entity.getPersistentData().m_128347_("z_knockback", 0.0D);
/*     */         } 
/* 149 */         entity.getPersistentData().m_128347_("old_x", x);
/* 150 */         entity.getPersistentData().m_128347_("old_y", y);
/* 151 */         entity.getPersistentData().m_128347_("old_z", z);
/* 152 */         entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 1.5D, Math.min(entity.getPersistentData().m_128459_("y_power") * 1.5D, 1.5D), entity.getPersistentData().m_128459_("z_power") * 1.5D));
/* 153 */         if (entity.m_20160_() && 
/* 154 */           entity.m_146895_() instanceof LivingEntity) {
/* 155 */           entity.m_146895_()
/* 156 */             .m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 1.5D, Math.min(entity.getPersistentData().m_128459_("y_power") * 1.5D, 1.5D), entity.getPersistentData().m_128459_("z_power") * 1.5D));
/*     */         }
/*     */         
/* 159 */         if (entity.getPersistentData().m_128459_("cnt1") > 13.0D) {
/* 160 */           entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 161 */           if (entity.getPersistentData().m_128459_("cnt1") > 25.0D) {
/* 162 */             entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */           }
/*     */         } 
/*     */       } 
/* 166 */       entity.getPersistentData().m_128379_("attack", true);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackPiecingOxProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */