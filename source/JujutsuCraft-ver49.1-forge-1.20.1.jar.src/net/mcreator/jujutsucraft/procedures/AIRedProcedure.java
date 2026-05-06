/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.RedEntity;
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
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIRedProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  18 */     if (entity == null)
/*     */       return; 
/*  20 */     double z_pos = 0.0D;
/*  21 */     double x_pos = 0.0D;
/*  22 */     double y_pos = 0.0D;
/*  23 */     double distance = 0.0D;
/*  24 */     double CNT6 = 0.0D;
/*  25 */     double power = 0.0D;
/*  26 */     double y_power = 0.0D;
/*  27 */     double z_power = 0.0D;
/*  28 */     double x_power = 0.0D;
/*  29 */     double range = 0.0D;
/*  30 */     AIBlueRedProcedure.execute(world, entity);
/*  31 */     if (entity instanceof RedEntity) { RedEntity _datEntL0 = (RedEntity)entity; if (((Boolean)_datEntL0.m_20088_().m_135370_(RedEntity.DATA_flag_start)).booleanValue()) {
/*  32 */         CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  33 */         entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  34 */         if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  35 */           entity.getPersistentData().m_128347_("cnt_bullet_hit", 15.0D);
/*  36 */           BulletDomainHit2Procedure.execute(world, entity);
/*  37 */           if (world instanceof Level) { Level _level = (Level)world;
/*  38 */             if (!_level.m_5776_()) {
/*  39 */               _level.m_5594_(null, BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.5F, 1.0F);
/*     */             } else {
/*  41 */               _level.m_7785_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.5F, 1.0F, false);
/*     */             }  }
/*     */           
/*  44 */           if (world instanceof Level) { Level _level = (Level)world;
/*  45 */             if (!_level.m_5776_()) {
/*  46 */               _level.m_5594_(null, BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.5F, 0.75F);
/*     */             } else {
/*  48 */               _level.m_7785_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.5F, 0.75F, false);
/*     */             }  }
/*     */           
/*  51 */           if (world instanceof Level) { Level _level = (Level)world;
/*  52 */             if (!_level.m_5776_()) {
/*  53 */               _level.m_5594_(null, BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.5F, 0.5F);
/*     */             } else {
/*  55 */               _level.m_7785_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 2.5F, 0.5F, false);
/*     */             }  }
/*     */           
/*  58 */           entity.getPersistentData().m_128347_("x_pos", entity.m_20185_());
/*  59 */           entity.getPersistentData().m_128347_("y_pos", entity.m_20186_());
/*  60 */           entity.getPersistentData().m_128347_("z_pos", entity.m_20189_());
/*     */         } 
/*  62 */         for (int index0 = 0; index0 < 8; index0++) {
/*  63 */           entity.getPersistentData().m_128347_("x_pos", entity.getPersistentData().m_128459_("x_pos") + entity.getPersistentData().m_128459_("x_power") * 0.25D);
/*  64 */           entity.getPersistentData().m_128347_("y_pos", entity.getPersistentData().m_128459_("y_pos") + entity.getPersistentData().m_128459_("y_power") * 0.25D);
/*  65 */           entity.getPersistentData().m_128347_("z_pos", entity.getPersistentData().m_128459_("z_pos") + entity.getPersistentData().m_128459_("z_power") * 0.25D);
/*  66 */           x_pos = entity.getPersistentData().m_128459_("x_pos");
/*  67 */           y_pos = entity.getPersistentData().m_128459_("y_pos");
/*  68 */           z_pos = entity.getPersistentData().m_128459_("z_pos");
/*  69 */           entity.getPersistentData().m_128347_("Damage", 40.0D);
/*  70 */           entity.getPersistentData().m_128347_("Damage", Math.max(entity.getPersistentData().m_128459_("Damage") * Math.pow(0.99D, entity.getPersistentData().m_128459_("cnt_life")), 28.0D));
/*  71 */           entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * CNT6);
/*  72 */           entity.getPersistentData().m_128347_("Range", 10.0D * CNT6);
/*  73 */           entity.getPersistentData().m_128347_("knockback", 2.0D * CNT6);
/*  74 */           entity.getPersistentData().m_128347_("effect", 0.0D);
/*  75 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*  76 */           entity.getPersistentData().m_128347_("BlockRange", 6.0D * CNT6);
/*  77 */           entity.getPersistentData().m_128347_("BlockDamage", 10.0D * CNT6);
/*  78 */           entity.getPersistentData().m_128379_("noParticle", true);
/*  79 */           BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*  80 */           entity.getPersistentData().m_128379_("noEffect", true);
/*     */         } 
/*  82 */         entity.getPersistentData().m_128379_("noEffect", false);
/*  83 */         entity.getPersistentData().m_128347_("BlockRange", 12.0D);
/*  84 */         entity.getPersistentData().m_128347_("BlockDamage", 0.33D);
/*  85 */         entity.getPersistentData().m_128379_("noParticle", true);
/*  86 */         BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*  87 */         entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  88 */         if (entity.getPersistentData().m_128459_("cnt1") == 3.0D) {
/*  89 */           entity.getPersistentData().m_128347_("BlockRange", 24.0D * CNT6);
/*  90 */           entity.getPersistentData().m_128347_("BlockDamage", 0.33D);
/*  91 */           entity.getPersistentData().m_128379_("noParticle", true);
/*  92 */           BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */         } 
/*  94 */         range = ReturnEntitySizeProcedure.execute(entity);
/*  95 */         ParticleGeneratorProcedure.execute(world, range * 0.1D, 40.0D * range, 30.0D, 8.0D, entity.m_20185_(), entity.m_20185_() + entity.getPersistentData().m_128459_("x_power"), entity.m_20186_(), entity.m_20186_() + entity.getPersistentData().m_128459_("y_power"), entity
/*  96 */             .m_20189_(), entity.m_20189_() + entity.getPersistentData().m_128459_("z_power"), "minecraft:cloud");
/*  97 */         if (entity.getPersistentData().m_128459_("cnt1") < 6.0D) {
/*  98 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  99 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123747_, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (int)(30.0D * CNT6), 4.0D, 4.0D, 4.0D, 1.0D); }
/* 100 */            entity.getPersistentData().m_128347_("Damage", 40.0D * CNT6);
/* 101 */           entity.getPersistentData().m_128347_("Range", 16.0D * CNT6);
/* 102 */           entity.getPersistentData().m_128347_("knockback", 4.0D * CNT6);
/* 103 */           entity.getPersistentData().m_128347_("effect", 0.0D);
/* 104 */           entity.getPersistentData().m_128347_("y_knockback", 0.65D);
/* 105 */           RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() - 1.5D, entity.m_20189_(), entity);
/*     */         } 
/* 107 */         if (entity.getPersistentData().m_128459_("cnt1") > 8.0D * CNT6 && 
/* 108 */           !entity.m_9236_().m_5776_())
/* 109 */           entity.m_146870_(); 
/*     */       }  }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */