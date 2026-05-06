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
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class HighSpeedMoveProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     boolean logic_b = false;
/*  30 */     boolean logic_a = false;
/*  31 */     double y_power = 0.0D;
/*  32 */     double z_power = 0.0D;
/*  33 */     double x_power = 0.0D;
/*  34 */     double range = 0.0D;
/*  35 */     double x_pos = 0.0D;
/*  36 */     double y_pos = 0.0D;
/*  37 */     double z_pos = 0.0D;
/*  38 */     double speed = 0.0D;
/*  39 */     entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  40 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  41 */     entity.f_19789_ = 0.0F;
/*  42 */     if (entity.getPersistentData().m_128459_("cnt2") < 2.0D) {
/*  43 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  44 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 3, 9, false, false));  }
/*  45 */        if (entity.getPersistentData().m_128459_("cnt2") == 1.0D && 
/*  46 */         entity.getPersistentData().m_128459_("cnt1") == 0.0D) {
/*  47 */         entity.getPersistentData().m_128347_("cnt1", (entity.getPersistentData().m_128471_("PRESS_S") ? -1 : true));
/*     */       }
/*     */     } else {
/*     */       
/*  51 */       entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/*  52 */       if (entity.getPersistentData().m_128459_("cnt3") == 1.0D) {
/*  53 */         if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade16Entity)
/*  54 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  55 */               _entity.m_7292_(new MobEffectInstance(MobEffects.f_19609_, 3, 0, false, false));  }
/*  56 */            if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  57 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(20.0D * range), 0.5D * range, 0.5D * range, 0.5D * range, 0.0D); }
/*     */            }
/*  59 */         else { if (world instanceof Level) { Level _level = (Level)world;
/*  60 */             if (!_level.m_5776_()) {
/*  61 */               _level.m_5594_(null, BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, (float)range, 1.0F);
/*     */             } else {
/*  63 */               _level.m_7785_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, (float)range, 1.0F, false);
/*     */             }  }
/*     */           
/*  66 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  67 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (int)(5.0D * range), 0.1D * range, 0.1D * range, 0.1D * range, 1.0D); }
/*     */            }
/*  69 */          x_pos = entity.m_20185_();
/*  70 */         y_pos = entity.m_20186_();
/*  71 */         z_pos = entity.m_20189_();
/*  72 */         speed = 0.5D * entity.getPersistentData().m_128459_("cnt1");
/*  73 */         x_power = (entity.m_20154_()).f_82479_ * speed;
/*  74 */         y_power = (entity.m_20154_()).f_82480_ * speed;
/*  75 */         z_power = (entity.m_20154_()).f_82481_ * speed;
/*  76 */         for (int index0 = 0; index0 < 48; index0++) {
/*  77 */           logic_a = true;
/*  78 */           logic_b = false;
/*  79 */           if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  80 */             entity.getPersistentData().m_128347_("Range", 3.0D * range);
/*     */             
/*  82 */             Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/*  83 */             List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(entity.getPersistentData().m_128459_("Range") / 2.0D), e -> true);
/*  84 */             for (Entity entityiterator : _entfound) {
/*  85 */               if (entity != entityiterator && 
/*  86 */                 entityiterator.m_6084_() && 
/*  87 */                 LogicAttackProcedure.execute(world, entity, entityiterator)) {
/*  88 */                 logic_b = true;
/*     */ 
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           
/*  96 */           if (logic_b) {
/*     */             break;
/*     */           }
/*  99 */           if (!InsideSolidCalculateProcedure.execute(world, x_pos + x_power, y_pos, z_pos, entity.m_20206_(), entity.m_20205_())) {
/* 100 */             logic_a = false;
/* 101 */             x_pos += x_power;
/*     */           } 
/* 103 */           if (!InsideSolidCalculateProcedure.execute(world, x_pos, y_pos, z_pos + z_power, entity.m_20206_(), entity.m_20205_())) {
/* 104 */             logic_a = false;
/* 105 */             z_pos += z_power;
/*     */           } 
/* 107 */           if (logic_a) {
/* 108 */             for (int index1 = 0; index1 < 4; index1++) {
/* 109 */               if (!InsideSolidCalculateProcedure.execute(world, x_pos, y_pos + 1.0D, z_pos, entity.m_20206_(), entity.m_20205_())) {
/* 110 */                 y_pos++;
/*     */               }
/* 112 */               if (!InsideSolidCalculateProcedure.execute(world, x_pos + x_power, y_pos + y_power, z_pos + z_power, entity.m_20206_(), entity.m_20205_())) {
/* 113 */                 logic_a = false;
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           }
/* 118 */           if (!InsideSolidCalculateProcedure.execute(world, x_pos, y_pos + y_power, z_pos, entity.m_20206_(), entity.m_20205_())) {
/* 119 */             logic_a = false;
/* 120 */             y_pos += y_power;
/*     */           } 
/* 122 */           if (logic_a) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */         
/* 127 */         Entity _ent = entity;
/* 128 */         _ent.m_6021_(x_pos, y_pos, z_pos);
/* 129 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 130 */           _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 132 */         if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade16Entity)
/* 133 */         { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 134 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(20.0D * range), 0.5D * range, 0.5D * range, 0.5D * range, 0.1D); }
/*     */            }
/* 136 */         else { if (world instanceof Level) { Level _level = (Level)world;
/* 137 */             if (!_level.m_5776_()) {
/* 138 */               _level.m_5594_(null, BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, (float)range, 1.0F);
/*     */             } else {
/* 140 */               _level.m_7785_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, (float)range, 1.0F, false);
/*     */             }  }
/*     */           
/* 143 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 144 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (int)(5.0D * range), 0.1D * range, 0.1D * range, 0.1D * range, 1.0D); }
/*     */            }
/* 146 */          if (entity instanceof Mob) { Mob _entity = (Mob)entity;
/* 147 */           _entity.m_21573_().m_26573_(); }
/*     */       
/* 149 */       }  if (entity.getPersistentData().m_128459_("cnt3") > 3.0D)
/* 150 */         entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HighSpeedMoveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */