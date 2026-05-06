/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class SuperNovaItadoriProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  21 */     if (entity == null)
/*     */       return; 
/*  23 */     double dis = 0.0D;
/*  24 */     double x_pos = 0.0D;
/*  25 */     double y_pos = 0.0D;
/*  26 */     double z_pos = 0.0D;
/*  27 */     double distance = 0.0D;
/*  28 */     double pitch = 0.0D;
/*  29 */     double yaw = 0.0D;
/*  30 */     double speed = 0.0D;
/*  31 */     double y_power = 0.0D;
/*  32 */     double z_power = 0.0D;
/*  33 */     double x_power = 0.0D;
/*  34 */     double range = 0.0D;
/*  35 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  36 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  37 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  38 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 10, false, false));  }
/*  39 */        if (world instanceof Level) { Level _level = (Level)world;
/*  40 */         if (!_level.m_5776_()) {
/*  41 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.75F, 0.75F);
/*     */         } else {
/*  43 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.75F, 0.75F, false);
/*     */         }  }
/*     */       
/*  46 */       yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  47 */       pitch = Math.toRadians(entity.m_146909_());
/*  48 */       distance = (1.0F + entity.m_20205_());
/*  49 */       x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/*  50 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.9D + Math.sin(pitch) * -1.0D * distance;
/*  51 */       z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/*  52 */       entity.getPersistentData().m_128347_("x_pos", x_pos);
/*  53 */       entity.getPersistentData().m_128347_("y_pos", y_pos);
/*  54 */       entity.getPersistentData().m_128347_("z_pos", z_pos);
/*  55 */       entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_);
/*  56 */       entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_);
/*  57 */       entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_);
/*     */     } 
/*  59 */     dis = ReturnEntitySizeProcedure.execute(entity);
/*  60 */     x_pos = entity.getPersistentData().m_128459_("x_pos");
/*  61 */     y_pos = entity.getPersistentData().m_128459_("y_pos");
/*  62 */     z_pos = entity.getPersistentData().m_128459_("z_pos");
/*  63 */     if (entity.getPersistentData().m_128459_("cnt1") < 10.0D) {
/*  64 */       ParticleGeneratorProcedure.execute(world, dis * 0.1D, 2.0D * dis, 30.0D, 2.0D, entity.m_20185_(), entity.m_20185_() + entity.getPersistentData().m_128459_("x_power"), entity.m_20186_() + entity.m_20206_() * 0.9D, entity
/*  65 */           .m_20186_() + entity.m_20206_() * 0.9D + entity.getPersistentData().m_128459_("y_power"), entity.m_20189_(), entity.m_20189_() + entity.getPersistentData().m_128459_("z_power"), "jujutsucraft:particle_blood_red");
/*  66 */       speed = 0.5D;
/*     */ 
/*     */ 
/*     */       
/*  70 */       if (!world.m_8055_(BlockPos.m_274561_(entity.getPersistentData().m_128459_("x_pos") + entity.getPersistentData().m_128459_("x_power") * speed, entity.getPersistentData().m_128459_("y_pos"), entity.getPersistentData().m_128459_("z_pos"))).m_60815_()) {
/*  71 */         entity.getPersistentData().m_128347_("x_pos", entity.getPersistentData().m_128459_("x_pos") + entity.getPersistentData().m_128459_("x_power") * speed);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  76 */       if (!world.m_8055_(BlockPos.m_274561_(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos") + entity.getPersistentData().m_128459_("y_power") * speed, entity.getPersistentData().m_128459_("z_pos"))).m_60815_()) {
/*  77 */         entity.getPersistentData().m_128347_("y_pos", entity.getPersistentData().m_128459_("y_pos") + entity.getPersistentData().m_128459_("y_power") * speed);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  82 */       if (!world.m_8055_(BlockPos.m_274561_(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos"), entity.getPersistentData().m_128459_("z_pos") + entity.getPersistentData().m_128459_("z_power") * speed)).m_60815_()) {
/*  83 */         entity.getPersistentData().m_128347_("z_pos", entity.getPersistentData().m_128459_("z_pos") + entity.getPersistentData().m_128459_("z_power") * speed);
/*     */       }
/*     */     } else {
/*  86 */       if (world instanceof Level) { Level _level = (Level)world;
/*  87 */         if (!_level.m_5776_()) {
/*  88 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, (float)(1.5D * dis), 1.0F);
/*     */         } else {
/*  90 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, (float)(1.5D * dis), 1.0F, false);
/*     */         }  }
/*     */       
/*  93 */       if (world instanceof Level) { Level _level = (Level)world;
/*  94 */         if (!_level.m_5776_()) {
/*  95 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, (float)(1.5D * dis), 0.75F);
/*     */         } else {
/*  97 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, (float)(1.5D * dis), 0.75F, false);
/*     */         }  }
/*     */       
/* 100 */       if (world instanceof Level) { Level _level = (Level)world;
/* 101 */         if (!_level.m_5776_()) {
/* 102 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, (float)(1.5D * dis), 0.5F);
/*     */         } else {
/* 104 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, (float)(1.5D * dis), 0.5F, false);
/*     */         }  }
/*     */       
/* 107 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 108 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x_pos, y_pos, z_pos, (int)(25.0D * dis), 0.1D * dis, 0.1D * dis, 0.1D * dis, 1.0D); }
/* 109 */        entity.getPersistentData().m_128347_("Damage", 15.0D);
/* 110 */       entity.getPersistentData().m_128347_("Range", 8.0D * dis);
/* 111 */       entity.getPersistentData().m_128347_("knockback", 0.75D);
/* 112 */       entity.getPersistentData().m_128347_("effect", 15.0D);
/* 113 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 114 */       entity.getPersistentData().m_128347_("BlockRange", Math.min(entity.getPersistentData().m_128459_("cnt1") - 9.0D, 4.0D) * dis);
/* 115 */       entity.getPersistentData().m_128347_("BlockDamage", 0.2D);
/* 116 */       BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 117 */       if (entity.getPersistentData().m_128459_("cnt1") > 14.0D)
/* 118 */         entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SuperNovaItadoriProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */