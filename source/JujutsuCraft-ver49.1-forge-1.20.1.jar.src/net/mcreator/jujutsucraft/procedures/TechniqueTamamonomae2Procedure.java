/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class TechniqueTamamonomae2Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  18 */     if (entity == null)
/*     */       return; 
/*  20 */     boolean tamamo_no_mae = false;
/*  21 */     double damage = 0.0D;
/*  22 */     double z_power = 0.0D;
/*  23 */     double y_power = 0.0D;
/*  24 */     double x_power = 0.0D;
/*  25 */     double x_pos = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double z_pos = 0.0D;
/*  28 */     double pitch = 0.0D;
/*  29 */     double yaw = 0.0D;
/*  30 */     double dis = 0.0D;
/*  31 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  32 */     entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  33 */     if (entity.getPersistentData().m_128459_("cnt5") == 0.0D) {
/*  34 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  35 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123745_, x, y + entity.m_20206_() * 0.5D, z, 20, 0.2D, 0.2D, 0.2D, 0.0D); }
/*  36 */        Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  37 */         Mob mob = (Mob)entity;
/*  38 */         mob = (Mob)entity;
/*  39 */         mob = (Mob)entity; mob = (Mob)entity;
/*  40 */         mob = (Mob)entity;
/*  41 */         x_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123341_();
/*  42 */         mob = (Mob)entity;
/*  43 */         mob = (Mob)entity;
/*  44 */         mob = (Mob)entity; mob = (Mob)entity;
/*  45 */         mob = (Mob)entity;
/*  46 */         y_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123342_();
/*  47 */         mob = (Mob)entity;
/*  48 */         mob = (Mob)entity;
/*  49 */         mob = (Mob)entity; mob = (Mob)entity;
/*  50 */         mob = (Mob)entity;
/*  51 */         z_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123343_();
/*  52 */         RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */       } 
/*  54 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  55 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  56 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  57 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 5, false, false));  }
/*  58 */        _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  59 */         Mob mob = (Mob)entity;
/*  60 */         mob = (Mob)entity;
/*  61 */         mob = (Mob)entity; mob = (Mob)entity;
/*  62 */         mob = (Mob)entity;
/*  63 */         x_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123341_();
/*  64 */         mob = (Mob)entity;
/*  65 */         mob = (Mob)entity;
/*  66 */         mob = (Mob)entity; mob = (Mob)entity;
/*  67 */         mob = (Mob)entity;
/*  68 */         y_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123342_();
/*  69 */         mob = (Mob)entity;
/*  70 */         mob = (Mob)entity;
/*  71 */         mob = (Mob)entity; mob = (Mob)entity;
/*  72 */         mob = (Mob)entity;
/*  73 */         z_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123343_();
/*  74 */         entity.getPersistentData().m_128379_("canFly", true);
/*  75 */         GetPowerForwardProcedure.execute(x_pos, y_pos, z_pos, entity);
/*  76 */         dis = GetDistanceProcedure.execute(entity);
/*  77 */         if (dis < 7.0D || dis > 9.0D)
/*  78 */         { if (dis < 7.0D) {
/*  79 */             x_power = entity.getPersistentData().m_128459_("x_power") * -0.25D;
/*  80 */             z_power = entity.getPersistentData().m_128459_("x_power") * -0.25D;
/*  81 */           } else if (dis > 9.0D) {
/*  82 */             x_power = entity.getPersistentData().m_128459_("x_power") * 0.25D;
/*  83 */             z_power = entity.getPersistentData().m_128459_("x_power") * 0.25D;
/*     */           } 
/*  85 */           mob = (Mob)entity;
/*  86 */           Mob mob1 = (Mob)entity;
/*  87 */           Mob mob2 = (Mob)entity, mob3 = (Mob)entity;
/*  88 */           Mob mob4 = (Mob)entity; if (entity.m_20186_() > (((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob1.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob3.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob4.m_5448_() : null))
/*  89 */             .m_82425_().m_123342_() + 8))
/*  90 */           { y_power = -0.25D; }
/*  91 */           else { Mob mob5 = (Mob)entity;
/*  92 */             Mob mob6 = (Mob)entity;
/*  93 */             Mob mob7 = (Mob)entity, mob8 = (Mob)entity;
/*  94 */             Mob mob9 = (Mob)entity; if (entity.m_20186_() < (((entity instanceof Mob) ? mob5.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob6.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob7.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob8.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob9.m_5448_() : null))
/*  95 */               .m_82425_().m_123342_() + 6)) {
/*  96 */               y_power = 0.25D;
/*     */             } else {
/*  98 */               y_power = 0.0D;
/*     */             }  }
/* 100 */            entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 101 */           if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 102 */               _entity.m_7292_(new MobEffectInstance(MobEffects.f_19609_, 3, 0, false, false));  }
/*     */            }
/* 104 */         else { entity.getPersistentData().m_128347_("cnt1", Math.max(entity.getPersistentData().m_128459_("cnt1"), 15.0D));
/* 105 */           entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D)); }
/*     */       
/*     */       } else {
/* 108 */         entity.getPersistentData().m_128347_("cnt1", Math.max(entity.getPersistentData().m_128459_("cnt1"), 15.0D));
/* 109 */         entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */       } 
/* 111 */       if (entity.getPersistentData().m_128459_("cnt1") > 30.0D) {
/* 112 */         entity.getPersistentData().m_128347_("cnt1", 0.0D);
/* 113 */         entity.getPersistentData().m_128347_("cnt5", 1.0D);
/*     */       } 
/*     */     } else {
/* 116 */       WingKingAttackProcedure.execute(world, x, y, z, entity);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueTamamonomae2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */