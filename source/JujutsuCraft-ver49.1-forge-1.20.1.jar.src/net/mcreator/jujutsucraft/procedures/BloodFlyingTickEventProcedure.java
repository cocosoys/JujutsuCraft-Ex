/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ public class BloodFlyingTickEventProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/*  20 */     if (entity == null || immediatesourceentity == null)
/*     */       return; 
/*  22 */     double dis = 0.0D;
/*  23 */     double x_pos = 0.0D;
/*  24 */     double y_pos = 0.0D;
/*  25 */     double z_pos = 0.0D;
/*  26 */     double power = 0.0D;
/*  27 */     double repeat_num = 0.0D;
/*  28 */     double x_power = 0.0D;
/*  29 */     double y_power = 0.0D;
/*  30 */     double z_power = 0.0D;
/*  31 */     double old_skill = 0.0D;
/*  32 */     double old_cooldown = 0.0D;
/*  33 */     double damage = 0.0D;
/*  34 */     double num = 0.0D;
/*  35 */     BulletDomainHitProcedure.execute(world, entity, immediatesourceentity);
/*  36 */     immediatesourceentity.getPersistentData().m_128347_("cnt_life", immediatesourceentity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  37 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/*  38 */       immediatesourceentity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6"));
/*  39 */       immediatesourceentity.getPersistentData().m_128347_("skill", entity.getPersistentData().m_128459_("skill"));
/*  40 */       immediatesourceentity.getPersistentData().m_128347_("COOLDOWN_TICKS", entity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/*  41 */       immediatesourceentity.getPersistentData().m_128347_("old_x", x - immediatesourceentity.m_20184_().m_7096_());
/*  42 */       immediatesourceentity.getPersistentData().m_128347_("old_y", y - immediatesourceentity.m_20184_().m_7098_());
/*  43 */       immediatesourceentity.getPersistentData().m_128347_("old_z", z - immediatesourceentity.m_20184_().m_7094_());
/*  44 */       immediatesourceentity.getPersistentData().m_128347_("speed", Math.sqrt(immediatesourceentity.m_20184_().m_7096_() * immediatesourceentity.m_20184_().m_7096_() + immediatesourceentity
/*  45 */             .m_20184_().m_7098_() * immediatesourceentity.m_20184_().m_7098_() + immediatesourceentity.m_20184_().m_7094_() * immediatesourceentity.m_20184_().m_7094_()));
/*  46 */       immediatesourceentity.getPersistentData().m_128347_("Damage", 15.0D * (1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D));
/*  47 */       immediatesourceentity.m_20242_(true);
/*     */     } 
/*  49 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") < 20.0D) {
/*  50 */       if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") < 5.0D && 
/*  51 */         immediatesourceentity.getPersistentData().m_128459_("skill") == 1018.0D && 
/*  52 */         world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  53 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x, y, z, 5, 0.1D, 0.1D, 0.1D, 0.5D); }
/*     */ 
/*     */       
/*  56 */       x_power = entity.m_20185_() - x;
/*  57 */       y_power = entity.m_20186_() - y;
/*  58 */       z_power = entity.m_20189_() - z;
/*  59 */       dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/*  60 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  61 */         Mob mob5 = (Mob)entity;
/*  62 */         Mob mob4 = (Mob)entity;
/*  63 */         Mob mob3 = (Mob)entity, mob2 = (Mob)entity;
/*  64 */         Mob mob1 = (Mob)entity;
/*  65 */         x_power = ((entity instanceof Mob) ? mob5.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob4.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob3.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob2.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob1.m_5448_() : null)).m_82425_().m_123341_() - x;
/*  66 */         mob5 = (Mob)entity;
/*  67 */         mob4 = (Mob)entity;
/*  68 */         mob3 = (Mob)entity; mob2 = (Mob)entity;
/*  69 */         mob1 = (Mob)entity;
/*  70 */         y_power = ((entity instanceof Mob) ? mob5.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob4.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob3.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob2.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob1.m_5448_() : null)).m_82425_().m_123342_() - y;
/*  71 */         mob5 = (Mob)entity;
/*  72 */         mob4 = (Mob)entity;
/*  73 */         mob3 = (Mob)entity; mob2 = (Mob)entity;
/*  74 */         mob1 = (Mob)entity;
/*  75 */         z_power = ((entity instanceof Mob) ? mob5.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob4.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob3.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob2.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob1.m_5448_() : null)).m_82425_().m_123343_() - z;
/*     */       } else {
/*  77 */         x_power = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 1.5D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - x;
/*  78 */         y_power = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 1.5D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() - y;
/*  79 */         z_power = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 1.5D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - z;
/*     */       } 
/*  81 */       dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/*  82 */       if (dis != 0.0D) {
/*  83 */         x_power = x_power / dis * 3.0D;
/*  84 */         y_power = y_power / dis * 3.0D;
/*  85 */         z_power = z_power / dis * 3.0D;
/*  86 */         if (immediatesourceentity.m_20184_().m_7096_() > x_power) {
/*  87 */           x_power = immediatesourceentity.m_20184_().m_7096_() - 0.15D;
/*     */         } else {
/*  89 */           x_power = immediatesourceentity.m_20184_().m_7096_() + 0.15D;
/*     */         } 
/*  91 */         if (immediatesourceentity.m_20184_().m_7098_() > y_power) {
/*  92 */           y_power = immediatesourceentity.m_20184_().m_7098_() - 0.15D;
/*     */         } else {
/*  94 */           y_power = immediatesourceentity.m_20184_().m_7098_() + 0.15D;
/*     */         } 
/*  96 */         if (immediatesourceentity.m_20184_().m_7094_() > z_power) {
/*  97 */           z_power = immediatesourceentity.m_20184_().m_7094_() - 0.15D;
/*     */         } else {
/*  99 */           z_power = immediatesourceentity.m_20184_().m_7094_() + 0.15D;
/*     */         } 
/* 101 */         immediatesourceentity.m_20256_(new Vec3(x_power, y_power, z_power));
/*     */       } 
/*     */     } 
/* 104 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 105 */     old_cooldown = entity.getPersistentData().m_128459_("COOLDOWN_TICKS");
/* 106 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/* 107 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", immediatesourceentity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/* 108 */     x_pos = immediatesourceentity.getPersistentData().m_128459_("old_x");
/* 109 */     y_pos = immediatesourceentity.getPersistentData().m_128459_("old_y");
/* 110 */     z_pos = immediatesourceentity.getPersistentData().m_128459_("old_z");
/* 111 */     x_power = x - x_pos;
/* 112 */     y_power = y - y_pos;
/* 113 */     z_power = z - z_pos;
/* 114 */     dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 115 */     if (dis > 0.0D) {
/* 116 */       x_power /= dis;
/* 117 */       y_power /= dis;
/* 118 */       z_power /= dis;
/*     */     } 
/* 120 */     damage = immediatesourceentity.getPersistentData().m_128459_("Damage");
/* 121 */     repeat_num = Math.round(Math.max(dis * 5.0D, 1.0D));
/* 122 */     for (int index0 = 0; index0 < (int)repeat_num; index0++) {
/* 123 */       dis++;
/* 124 */       if (immediatesourceentity.getPersistentData().m_128459_("skill") == 1018.0D)
/* 125 */       { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 126 */           _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle dust 0.471 0.000 0.000 1 ~ ~ ~ 0 0 0 1 1 force"); }
/*     */          }
/* 128 */       else if (immediatesourceentity.getPersistentData().m_128459_("skill") == 2307.0D)
/* 129 */       { if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > 2.0D) {
/* 130 */           ParticleGeneratorProcedure.execute(world, 0.1D, 1.0D, 25.0D, 0.5D, x_pos, x_pos + x_power, y_pos, y_pos + y_power, z_pos, z_pos + z_power, (Math.random() < 0.25D) ? "minecraft:squid_ink" : "jujutsucraft:particle_cockroach");
/*     */         } }
/* 132 */       else if (immediatesourceentity.getPersistentData().m_128459_("skill") == 3912.0D && 
/* 133 */         world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 134 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle dust 0.000 0.000 0.000 1 ~ ~ ~ 0 0 0 1 1 force"); }
/*     */ 
/*     */       
/* 137 */       if (dis > 0.0D) {
/* 138 */         dis = -5.0D;
/* 139 */         entity.getPersistentData().m_128347_("Damage", damage);
/* 140 */         entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 141 */         if (immediatesourceentity.getPersistentData().m_128459_("skill") == 1018.0D) {
/* 142 */           entity.getPersistentData().m_128347_("Range", 0.0D);
/* 143 */           entity.getPersistentData().m_128347_("effect", 11.0D);
/* 144 */         } else if (immediatesourceentity.getPersistentData().m_128459_("skill") == 2307.0D) {
/* 145 */           entity.getPersistentData().m_128347_("Range", 4.0D);
/* 146 */           entity.getPersistentData().m_128347_("effect", 1.0D);
/*     */         } else {
/* 148 */           entity.getPersistentData().m_128347_("Range", 0.0D);
/* 149 */           entity.getPersistentData().m_128347_("effect", 0.0D);
/*     */         } 
/* 151 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 152 */         AIBulletProcedure.execute();
/*     */       } 
/* 154 */       x_pos += x_power * 0.2D;
/* 155 */       y_pos += y_power * 0.2D;
/* 156 */       z_pos += z_power * 0.2D;
/*     */     } 
/* 158 */     immediatesourceentity.getPersistentData().m_128347_("old_x", x);
/* 159 */     immediatesourceentity.getPersistentData().m_128347_("old_y", y);
/* 160 */     immediatesourceentity.getPersistentData().m_128347_("old_z", z);
/* 161 */     entity.getPersistentData().m_128347_("skill", old_skill);
/* 162 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", old_cooldown);
/* 163 */     immediatesourceentity.getPersistentData().m_128347_("Damage", Math.max(immediatesourceentity.getPersistentData().m_128459_("Damage") * 0.99D, 9.0D));
/* 164 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > 80.0D && 
/* 165 */       !immediatesourceentity.m_9236_().m_5776_())
/* 166 */       immediatesourceentity.m_146870_(); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BloodFlyingTickEventProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */