/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.tags.TagKey;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Blocks;
/*     */ import net.minecraftforge.event.entity.living.LivingEvent;
/*     */ import net.minecraftforge.eventbus.api.Event;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber
/*     */ public class BlasterAwayProcedure
/*     */ {
/*     */   @SubscribeEvent
/*     */   public static void onEntityTick(LivingEvent.LivingTickEvent event) {
/*  32 */     execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), (Entity)event.getEntity());
/*     */   }
/*     */   
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  36 */     execute(null, world, entity);
/*     */   }
/*     */   
/*     */   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
/*  40 */     if (entity == null)
/*     */       return; 
/*  42 */     boolean inWater = false;
/*  43 */     double vx = 0.0D;
/*  44 */     double vy = 0.0D;
/*  45 */     double vz = 0.0D;
/*  46 */     double x_step = 0.0D;
/*  47 */     double x_pos = 0.0D;
/*  48 */     double velocity = 0.0D;
/*  49 */     double z_pos = 0.0D;
/*  50 */     double speedVel = 0.0D;
/*  51 */     double z_step = 0.0D;
/*  52 */     double spread = 0.0D;
/*  53 */     double pSpeed = 0.0D;
/*  54 */     double size = 0.0D;
/*  55 */     double bbHeight = 0.0D;
/*  56 */     double vSq = 0.0D;
/*  57 */     double y_step = 0.0D;
/*  58 */     double y_pos = 0.0D;
/*  59 */     double bbWidth = 0.0D;
/*  60 */     if (!(entity instanceof LivingEntity)) {
/*     */       return;
/*     */     }
/*  63 */     if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))) && !(entity instanceof net.mcreator.jujutsucraft.entity.EntityCrystalEntity) && !(entity instanceof net.mcreator.jujutsucraft.entity.RockFragmentEntity)) {
/*     */       return;
/*     */     }
/*  66 */     if (entity instanceof LivingEntity) { LivingEntity _livEnt4 = (LivingEntity)entity; if (_livEnt4.m_21023_((MobEffect)JujutsucraftModMobEffects.HIGH_SPEED.get()))
/*     */         return;  }
/*     */     
/*  69 */     vx = entity.m_20184_().m_7096_();
/*  70 */     vy = entity.m_20184_().m_7098_();
/*  71 */     vz = entity.m_20184_().m_7094_();
/*  72 */     vSq = vx * vx + vy * vy + vz * vz;
/*  73 */     if (vSq < 4.8D) {
/*     */       return;
/*     */     }
/*  76 */     size = Math.min(ReturnEntitySizeProcedure.execute(entity), 1.0D);
/*  77 */     if (vSq * size < 4.8D) {
/*     */       return;
/*     */     }
/*  80 */     velocity = Math.sqrt(vSq);
/*  81 */     speedVel = velocity * size;
/*  82 */     x_pos = entity.m_20185_();
/*  83 */     y_pos = entity.m_20186_();
/*  84 */     z_pos = entity.m_20189_();
/*  85 */     x_step = vx / velocity;
/*  86 */     y_step = vy / velocity;
/*  87 */     z_step = vz / velocity;
/*  88 */     bbHeight = entity.m_20206_();
/*  89 */     bbWidth = entity.m_20205_();
/*  90 */     CompoundTag data = entity.getPersistentData();
/*     */     
/*  92 */     int particleCount = (int)Math.round(speedVel * 10.0D);
/*  93 */     spread = speedVel / 4.0D;
/*  94 */     pSpeed = speedVel / 8.0D;
/*  95 */     int loopCount = (int)Math.round(velocity);
/*  96 */     for (int index0 = 0; index0 < loopCount; index0++) {
/*  97 */       BlockPos pos = BlockPos.m_274561_(x_pos, y_pos, z_pos);
/*  98 */       inWater = (world.m_8055_(pos).m_60734_() == Blocks.f_49990_);
/*  99 */       if (inWater || InsideSolidCalculateProcedure.execute(world, x_pos, y_pos, z_pos, bbHeight, bbWidth)) {
/* 100 */         data.m_128347_("knockback", speedVel - 2.0D);
/* 101 */         if (inWater) {
/* 102 */           if (world instanceof ServerLevel) { ServerLevel sl = (ServerLevel)world;
/* 103 */             sl.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, particleCount, spread, spread, spread, pSpeed);
/* 104 */             sl.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_WATER.get(), x_pos, y_pos, z_pos, particleCount, spread, spread, spread, pSpeed); }
/*     */           
/* 106 */           data.m_128347_("BlockDamage", 0.0D);
/* 107 */           data.m_128347_("BlockRange", 0.0D);
/*     */         } else {
/* 109 */           if (world instanceof ServerLevel) { ServerLevel sl = (ServerLevel)world;
/* 110 */             sl.m_8767_((ParticleOptions)ParticleTypes.f_123797_, x_pos, y_pos, z_pos, particleCount, spread, spread, spread, pSpeed); }
/*     */           
/* 112 */           if (world instanceof Level) { Level lvl = (Level)world; if (!lvl.m_5776_())
/* 113 */               lvl.m_254849_(null, x_pos, y_pos, z_pos, 0.0F, Level.ExplosionInteraction.NONE);  }
/*     */           
/* 115 */           data.m_128347_("BlockDamage", speedVel * 0.5D);
/* 116 */           data.m_128347_("BlockRange", Math.min(bbWidth * speedVel, Math.max(4.0D, bbWidth)));
/*     */         } 
/* 118 */         BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 119 */         data.m_128379_("noEffect", true);
/* 120 */         if (inWater || InsideSolidCalculateProcedure.execute(world, x_pos, y_pos, z_pos, bbHeight, bbWidth)) {
/*     */           break;
/*     */         }
/*     */       } 
/* 124 */       x_pos += x_step;
/* 125 */       y_pos += y_step;
/* 126 */       z_pos += z_step;
/*     */     } 
/* 128 */     data.m_128379_("noEffect", false);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BlasterAwayProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */