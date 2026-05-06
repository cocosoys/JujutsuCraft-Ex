/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.HitResult;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AIRabbitProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  20 */     if (entity == null)
/*     */       return; 
/*  22 */     boolean logic_a = false;
/*  23 */     Entity entity_a = null;
/*  24 */     double rnd = 0.0D;
/*  25 */     double yaw = 0.0D;
/*  26 */     double pitch = 0.0D;
/*  27 */     double num1 = 0.0D;
/*  28 */     double speed = 0.0D;
/*  29 */     double entity_size = 0.0D;
/*  30 */     entity_size = ReturnEntitySizeProcedure.execute(entity);
/*  31 */     speed = (entity instanceof net.mcreator.jujutsucraft.entity.CockroachesEntity) ? 0.5D : 0.75D;
/*  32 */     if (entity.m_6084_()) {
/*  33 */       if (LogicOwnerExistProcedure.execute(world, entity)) {
/*  34 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*     */       } else {
/*  36 */         AIActiveProcedure.execute(world, x, y, z, entity);
/*     */       } 
/*  38 */       if (entity instanceof net.mcreator.jujutsucraft.entity.CockroachesEntity) {
/*  39 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  40 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_COCKROACH.get(), entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(2.0D * entity_size), 0.25D * entity_size, 0.25D * entity_size, 0.25D * entity_size, 0.1D); }
/*     */         
/*  42 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  43 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(1.0D * entity_size), 0.25D * entity_size, 0.25D * entity_size, 0.25D * entity_size, 0.0D); }
/*  44 */          if (entity.getPersistentData().m_128459_("skill") > -900.0D) {
/*  45 */           entity.getPersistentData().m_128347_("skill", 2306.0D);
/*  46 */           entity.getPersistentData().m_128347_("Damage", 9.0D);
/*  47 */           entity.getPersistentData().m_128347_("Range", (2.0F + entity.m_20205_()));
/*  48 */           entity.getPersistentData().m_128347_("knockback", 0.1D);
/*  49 */           entity.getPersistentData().m_128347_("effect", 1.0D);
/*  50 */           RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/*  51 */           entity.getPersistentData().m_128347_("skill", 0.0D);
/*  52 */           entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  53 */           if (entity.getPersistentData().m_128459_("cnt_life") > 120.0D && 
/*  54 */             !entity.m_9236_().m_5776_()) {
/*  55 */             entity.m_146870_();
/*     */           }
/*     */         } 
/*     */       } else {
/*  59 */         FollowEntityProcedure.execute(world, entity);
/*  60 */         entity.getPersistentData().m_128347_("Range", entity_size);
/*  61 */         entity.getPersistentData().m_128347_("knockback", 0.1D);
/*  62 */         KnockbackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/*     */       } 
/*  64 */       entity.getPersistentData().m_128347_("cnt_x", entity.getPersistentData().m_128459_("cnt_x") + 1.0D);
/*  65 */       if (entity.getPersistentData().m_128459_("skill") > -900.0D) {
/*  66 */         if (entity.getPersistentData().m_128459_("cnt_x") > 10.0D && entity.m_20096_()) {
/*  67 */           entity.getPersistentData().m_128347_("cnt_x", Math.random() * 5.0D);
/*  68 */           if (entity.getPersistentData().m_128459_("friend_num") != 0.0D) {
/*  69 */             if (LogicOwnerExistProcedure.execute(world, entity) && 
/*  70 */               entity.getPersistentData().m_128459_("friend_num") == entity_a.getPersistentData().m_128459_("friend_num")) {
/*  71 */               logic_a = true;
/*  72 */               if (entity instanceof net.mcreator.jujutsucraft.entity.RabbitEscapeEntity || entity instanceof net.mcreator.jujutsucraft.entity.CockroachesEntity) {
/*  73 */                 Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity && entity_a.getPersistentData().m_128459_("cnt_target") > 6.0D) {
/*  74 */                   Mob mob = (Mob)entity_a; entity.getPersistentData().m_128347_("x_pos", ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20185_());
/*  75 */                   mob = (Mob)entity_a; entity.getPersistentData().m_128347_("y_pos", ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20186_());
/*  76 */                   mob = (Mob)entity_a; entity.getPersistentData().m_128347_("z_pos", ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20189_());
/*     */                 } else {
/*  78 */                   entity.getPersistentData().m_128347_("x_pos", entity_a
/*  79 */                       .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a))
/*  80 */                       .m_82425_().m_123341_());
/*  81 */                   entity.getPersistentData().m_128347_("y_pos", entity_a
/*  82 */                       .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a))
/*  83 */                       .m_82425_().m_123342_());
/*  84 */                   entity.getPersistentData().m_128347_("z_pos", entity_a
/*  85 */                       .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a))
/*  86 */                       .m_82425_().m_123343_());
/*     */                 } 
/*     */               } else {
/*  89 */                 entity.getPersistentData().m_128347_("x_pos", entity.m_20185_() + (entity.m_20154_()).f_82479_ * 64.0D);
/*  90 */                 entity.getPersistentData().m_128347_("y_pos", entity.m_20186_() + (entity.m_20154_()).f_82480_ * 64.0D);
/*  91 */                 entity.getPersistentData().m_128347_("z_pos", entity.m_20189_() + (entity.m_20154_()).f_82481_ * 64.0D);
/*     */               } 
/*     */             } 
/*     */             
/*  95 */             if (logic_a) {
/*  96 */               RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos"), entity.getPersistentData().m_128459_("z_pos"), entity);
/*  97 */               GetPowerForwardProcedure.execute(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos"), entity.getPersistentData().m_128459_("z_pos"), entity);
/*  98 */               if (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(4.0D)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity))
/*  99 */                 .m_6662_() == HitResult.Type.BLOCK) {
/* 100 */                 entity.getPersistentData().m_128347_("y_power", Math.max(entity.getPersistentData().m_128459_("y_power"), 0.75D * 1.0D / speed));
/*     */               }
/* 102 */               entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * speed, Math.max(entity.getPersistentData().m_128459_("y_power") * speed, (entity instanceof net.mcreator.jujutsucraft.entity.CockroachesEntity) ? 0.1D : 0.25D), entity
/* 103 */                     .getPersistentData().m_128459_("z_power") * speed));
/*     */             } 
/*     */           } 
/*     */         } 
/* 107 */         if (entity instanceof net.mcreator.jujutsucraft.entity.RabbitEscapeEntity && !logic_a && 
/* 108 */           entity.m_20096_() && 
/* 109 */           entity.m_20184_().m_7096_() * entity.m_20184_().m_7096_() + entity.m_20184_().m_7094_() * entity.m_20184_().m_7094_() > 0.01D)
/* 110 */           entity.m_20256_(new Vec3(entity.m_20184_().m_7096_(), Math.max(entity.m_20184_().m_7098_(), 0.33D), entity.m_20184_().m_7094_())); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRabbitProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */