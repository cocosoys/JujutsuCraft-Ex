/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIBlackFlashProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  20 */     if (entity == null)
/*     */       return; 
/*  22 */     double rad = 0.0D;
/*  23 */     double range = 0.0D;
/*  24 */     double x_pos = 0.0D;
/*  25 */     double y_pos = 0.0D;
/*  26 */     double z_pos = 0.0D;
/*  27 */     double soundPitch = 0.0D;
/*  28 */     double rad_now = 0.0D;
/*  29 */     double num1 = 0.0D;
/*  30 */     double num2 = 0.0D;
/*  31 */     double num3 = 0.0D;
/*  32 */     double pitch = 0.0D;
/*  33 */     double loop_num = 0.0D;
/*  34 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  35 */     if (entity.getPersistentData().m_128459_("cnt1") < 10.0D) {
/*  36 */       if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  37 */         soundPitch = 0.75D;
/*  38 */         for (int index0 = 0; index0 < 3; index0++) {
/*  39 */           if (world instanceof Level) { Level _level = (Level)world;
/*  40 */             if (!_level.m_5776_()) {
/*  41 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, (float)soundPitch);
/*     */             } else {
/*  43 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, (float)soundPitch, false);
/*     */             }  }
/*     */           
/*  46 */           soundPitch += 0.25D;
/*     */         } 
/*  48 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  49 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123747_, x, y + 1.0D, z, 10, 0.5D, 0.5D, 0.5D, 0.0D); }
/*     */       
/*  51 */       }  if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  52 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLACK_FLASH_1.get(), x, y + 1.0D, z, 3, 0.5D, 1.0D, 0.5D, 0.0D); } 
/*  53 */     } else if (entity.getPersistentData().m_128459_("cnt1") < 17.0D) {
/*  54 */       if (entity.getPersistentData().m_128459_("cnt1") == 10.0D) {
/*  55 */         soundPitch = 0.75D;
/*  56 */         for (int index1 = 0; index1 < 3; index1++) {
/*  57 */           if (world instanceof Level) { Level _level = (Level)world;
/*  58 */             if (!_level.m_5776_()) {
/*  59 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.thunder")), SoundSource.NEUTRAL, 1.0F, (float)soundPitch);
/*     */             } else {
/*  61 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.thunder")), SoundSource.NEUTRAL, 1.0F, (float)soundPitch, false);
/*     */             }  }
/*     */           
/*  64 */           if (world instanceof Level) { Level _level = (Level)world;
/*  65 */             if (!_level.m_5776_()) {
/*  66 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.impact")), SoundSource.NEUTRAL, 1.0F, (float)soundPitch);
/*     */             } else {
/*  68 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.impact")), SoundSource.NEUTRAL, 1.0F, (float)soundPitch, false);
/*     */             }  }
/*     */           
/*  71 */           soundPitch += 0.25D;
/*     */         } 
/*  73 */         entity.getPersistentData().m_128347_("BlockRange", 8.0D);
/*  74 */         entity.getPersistentData().m_128347_("BlockDamage", 0.25D);
/*  75 */         BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/*     */       } 
/*  77 */       loop_num = 5.0D + entity.getPersistentData().m_128459_("cnt1") * 2.0D;
/*  78 */       for (int index2 = 0; index2 < 2; index2++) {
/*  79 */         rad_now = Math.toRadians(Math.random() * 360.0D);
/*  80 */         pitch = Math.toRadians(0.0D);
/*  81 */         num1 = (Math.random() - 0.5D) * 1.6D;
/*  82 */         num2 = (Math.random() - 0.5D) * 1.6D;
/*  83 */         num3 = (Math.random() - 0.5D) * 1.6D;
/*  84 */         entity.getPersistentData().m_128347_("x_pos", x);
/*  85 */         entity.getPersistentData().m_128347_("y_pos", y + 1.0D);
/*  86 */         entity.getPersistentData().m_128347_("z_pos", z);
/*  87 */         entity.getPersistentData().m_128347_("cnt2", 0.0D);
/*  88 */         for (int index3 = 0; index3 < (int)loop_num; index3++) {
/*  89 */           x_pos = entity.getPersistentData().m_128459_("x_pos") + Math.cos(rad_now) * (Math.cos(pitch) + Math.abs(Math.sin(rad_now) * Math.sin(pitch))) * (entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  90 */           y_pos = entity.getPersistentData().m_128459_("y_pos") + Math.sin(pitch) * (entity.getPersistentData().m_128459_("cnt2") + 1.0D) * -1.0D;
/*  91 */           z_pos = entity.getPersistentData().m_128459_("z_pos") + Math.sin(rad_now) * (Math.cos(pitch) + Math.abs(Math.cos(rad_now) * Math.sin(pitch))) * (entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  92 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  93 */             _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLACK_FLASH_1.get(), x_pos, y_pos, z_pos, 1, 0.1D, 0.1D, 0.1D, 0.0D); }
/*  94 */            if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/*  95 */             if (!world.m_8055_(BlockPos.m_274561_(x_pos + 1.0D, y_pos + 0.0D, z_pos + 0.0D)).m_60815_() || !world.m_8055_(BlockPos.m_274561_(x_pos + -1.0D, y_pos + 0.0D, z_pos + 0.0D)).m_60815_() || 
/*  96 */               !world.m_8055_(BlockPos.m_274561_(x_pos + 0.0D, y_pos + 1.0D, z_pos + 0.0D)).m_60815_() || !world.m_8055_(BlockPos.m_274561_(x_pos + 0.0D, y_pos + -1.0D, z_pos + 0.0D)).m_60815_() || 
/*  97 */               !world.m_8055_(BlockPos.m_274561_(x_pos + 0.0D, y_pos + 0.0D, z_pos + 1.0D)).m_60815_() || !world.m_8055_(BlockPos.m_274561_(x_pos + 0.0D, y_pos + 0.0D, z_pos + -1.0D)).m_60815_()) {
/*  98 */               world.m_46796_(2001, BlockPos.m_274561_(x_pos, y_pos, z_pos), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos))));
/*     */             }
/* 100 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 101 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, 5, 0.25D, 0.25D, 0.25D, 0.0D); }
/*     */           
/* 103 */           }  entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 0.25D);
/* 104 */           if (entity.getPersistentData().m_128459_("cnt2") % 4.0D < 2.0D) {
/* 105 */             entity.getPersistentData().m_128347_("x_pos", entity.getPersistentData().m_128459_("x_pos") + num1);
/* 106 */             entity.getPersistentData().m_128347_("y_pos", entity.getPersistentData().m_128459_("y_pos") + num2);
/* 107 */             entity.getPersistentData().m_128347_("z_pos", entity.getPersistentData().m_128459_("z_pos") + num3);
/*     */           } else {
/* 109 */             entity.getPersistentData().m_128347_("x_pos", entity.getPersistentData().m_128459_("x_pos") - num1);
/* 110 */             entity.getPersistentData().m_128347_("y_pos", entity.getPersistentData().m_128459_("y_pos") - num2);
/* 111 */             entity.getPersistentData().m_128347_("z_pos", entity.getPersistentData().m_128459_("z_pos") - num3);
/*     */           }
/*     */         
/*     */         } 
/*     */       } 
/* 116 */     } else if (entity.getPersistentData().m_128459_("cnt1") > 20.0D) {
/* 117 */       x_pos = x + Math.random() * 16.0D - 8.0D;
/* 118 */       y_pos = y;
/* 119 */       z_pos = z + Math.random() * 16.0D - 8.0D;
/* 120 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 121 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLACK_FLASH_1.get(), x_pos, y_pos, z_pos, 40, 0.1D, 2.0D, 0.1D, 0.1D); }
/* 122 */        if (world instanceof Level) { Level _level = (Level)world;
/* 123 */         if (!_level.m_5776_()) {
/* 124 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 0.25F, 1.25F);
/*     */         } else {
/* 126 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 0.25F, 1.25F, false);
/*     */         }  }
/*     */       
/* 129 */       if (entity.getPersistentData().m_128459_("cnt1") > 25.0D && 
/* 130 */         !entity.m_9236_().m_5776_())
/* 131 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIBlackFlashProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */