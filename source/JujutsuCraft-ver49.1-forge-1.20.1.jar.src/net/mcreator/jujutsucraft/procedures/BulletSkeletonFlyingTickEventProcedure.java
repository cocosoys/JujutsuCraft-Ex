/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class BulletSkeletonFlyingTickEventProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/*  14 */     if (entity == null || immediatesourceentity == null)
/*     */       return; 
/*  16 */     boolean logic_a = false;
/*  17 */     boolean logic_attack = false;
/*  18 */     double dis = 0.0D;
/*  19 */     double x_pos = 0.0D;
/*  20 */     double y_pos = 0.0D;
/*  21 */     double z_pos = 0.0D;
/*  22 */     double yaw = 0.0D;
/*  23 */     double picth = 0.0D;
/*  24 */     double power = 0.0D;
/*  25 */     double repeat_num = 0.0D;
/*  26 */     double x_power = 0.0D;
/*  27 */     double y_power = 0.0D;
/*  28 */     double z_power = 0.0D;
/*  29 */     double max_power = 0.0D;
/*  30 */     double energy = 0.0D;
/*  31 */     double old_skill = 0.0D;
/*  32 */     double range = 0.0D;
/*  33 */     double old_cooldown = 0.0D;
/*  34 */     immediatesourceentity.getPersistentData().m_128347_("cnt_life", immediatesourceentity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  35 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/*  36 */       immediatesourceentity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6"));
/*  37 */       immediatesourceentity.getPersistentData().m_128347_("skill", entity.getPersistentData().m_128459_("skill"));
/*  38 */       immediatesourceentity.getPersistentData().m_128347_("COOLDOWN_TICKS", entity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/*  39 */       immediatesourceentity.getPersistentData().m_128347_("old_x", x - immediatesourceentity.m_20184_().m_7096_());
/*  40 */       immediatesourceentity.getPersistentData().m_128347_("old_y", y - immediatesourceentity.m_20184_().m_7098_());
/*  41 */       immediatesourceentity.getPersistentData().m_128347_("old_z", z - immediatesourceentity.m_20184_().m_7094_());
/*  42 */       immediatesourceentity.getPersistentData().m_128347_("Damage", 15.0D);
/*  43 */       immediatesourceentity.m_20242_(true);
/*     */     } 
/*  45 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") < 20.0D) {
/*  46 */       x_power = entity.m_20185_() - x;
/*  47 */       y_power = entity.m_20186_() - y;
/*  48 */       z_power = entity.m_20189_() - z;
/*  49 */       dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/*  50 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  51 */         Mob mob5 = (Mob)entity;
/*  52 */         Mob mob4 = (Mob)entity;
/*  53 */         Mob mob3 = (Mob)entity, mob2 = (Mob)entity;
/*  54 */         Mob mob1 = (Mob)entity;
/*  55 */         x_power = ((entity instanceof Mob) ? mob5.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob4.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob3.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob2.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob1.m_5448_() : null)).m_82425_().m_123341_() - x;
/*  56 */         mob5 = (Mob)entity;
/*  57 */         mob4 = (Mob)entity;
/*  58 */         mob3 = (Mob)entity; mob2 = (Mob)entity;
/*  59 */         mob1 = (Mob)entity;
/*  60 */         y_power = ((entity instanceof Mob) ? mob5.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob4.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob3.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob2.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob1.m_5448_() : null)).m_82425_().m_123342_() - y;
/*  61 */         mob5 = (Mob)entity;
/*  62 */         mob4 = (Mob)entity;
/*  63 */         mob3 = (Mob)entity; mob2 = (Mob)entity;
/*  64 */         mob1 = (Mob)entity;
/*  65 */         z_power = ((entity instanceof Mob) ? mob5.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob4.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob3.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob2.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob1.m_5448_() : null)).m_82425_().m_123343_() - z;
/*     */       } else {
/*  67 */         x_power = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 1.5D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - x;
/*  68 */         y_power = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 1.5D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() - y;
/*  69 */         z_power = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 1.5D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - z;
/*     */       } 
/*  71 */       dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/*  72 */       if (dis != 0.0D) {
/*  73 */         x_power = x_power / dis * 1.25D;
/*  74 */         y_power = y_power / dis * 1.25D;
/*  75 */         z_power = z_power / dis * 1.25D;
/*  76 */         if (immediatesourceentity.m_20184_().m_7096_() > x_power) {
/*  77 */           x_power = immediatesourceentity.m_20184_().m_7096_() - 0.15D;
/*     */         } else {
/*  79 */           x_power = immediatesourceentity.m_20184_().m_7096_() + 0.15D;
/*     */         } 
/*  81 */         if (immediatesourceentity.m_20184_().m_7098_() > y_power) {
/*  82 */           y_power = immediatesourceentity.m_20184_().m_7098_() - 0.15D;
/*     */         } else {
/*  84 */           y_power = immediatesourceentity.m_20184_().m_7098_() + 0.15D;
/*     */         } 
/*  86 */         if (immediatesourceentity.m_20184_().m_7094_() > z_power) {
/*  87 */           z_power = immediatesourceentity.m_20184_().m_7094_() - 0.15D;
/*     */         } else {
/*  89 */           z_power = immediatesourceentity.m_20184_().m_7094_() + 0.15D;
/*     */         } 
/*  91 */         immediatesourceentity.m_20256_(new Vec3(x_power, y_power, z_power));
/*     */       } 
/*     */     } 
/*  94 */     old_skill = entity.getPersistentData().m_128459_("skill");
/*  95 */     old_cooldown = entity.getPersistentData().m_128459_("COOLDOWN_TICKS");
/*  96 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/*  97 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", immediatesourceentity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/*  98 */     x_pos = immediatesourceentity.getPersistentData().m_128459_("old_x");
/*  99 */     y_pos = immediatesourceentity.getPersistentData().m_128459_("old_y");
/* 100 */     z_pos = immediatesourceentity.getPersistentData().m_128459_("old_z");
/* 101 */     x_power = x - x_pos;
/* 102 */     y_power = y - y_pos;
/* 103 */     z_power = z - z_pos;
/* 104 */     dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 105 */     if (dis > 1.0D) {
/* 106 */       x_power /= dis;
/* 107 */       y_power /= dis;
/* 108 */       z_power /= dis;
/*     */     } 
/* 110 */     for (int index0 = 0; index0 < (int)Math.round(Math.max(dis * 2.0D, 1.0D)); index0++) {
/* 111 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 112 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x_pos, y_pos, z_pos, 1, 0.2D, 0.2D, 0.2D, 0.1D); }
/* 113 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 114 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x_pos, y_pos, z_pos, 1, 0.2D, 0.2D, 0.2D, 0.1D); }
/* 115 */        entity.getPersistentData().m_128347_("Damage", immediatesourceentity.getPersistentData().m_128459_("Damage"));
/* 116 */       entity.getPersistentData().m_128347_("Range", 3.0D);
/* 117 */       entity.getPersistentData().m_128347_("knockback", 0.25D);
/* 118 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 119 */       AIBulletProcedure.execute();
/* 120 */       x_pos += x_power * 0.5D;
/* 121 */       y_pos += y_power * 0.5D;
/* 122 */       z_pos += z_power * 0.5D;
/*     */     } 
/* 124 */     immediatesourceentity.getPersistentData().m_128347_("old_x", x);
/* 125 */     immediatesourceentity.getPersistentData().m_128347_("old_y", y);
/* 126 */     immediatesourceentity.getPersistentData().m_128347_("old_z", z);
/* 127 */     entity.getPersistentData().m_128347_("skill", old_skill);
/* 128 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", old_cooldown);
/* 129 */     immediatesourceentity.getPersistentData().m_128347_("Damage", Math.max(immediatesourceentity.getPersistentData().m_128459_("Damage") * 0.99D, 10.0D));
/* 130 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > 40.0D && 
/* 131 */       !immediatesourceentity.m_9236_().m_5776_())
/* 132 */       immediatesourceentity.m_146870_(); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletSkeletonFlyingTickEventProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */