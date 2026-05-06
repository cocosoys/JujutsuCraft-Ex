/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class BulletCursePowerWhileBulletFlyingTickProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/*  11 */     if (entity == null || immediatesourceentity == null)
/*     */       return; 
/*  13 */     double y_power = 0.0D;
/*  14 */     double z_power = 0.0D;
/*  15 */     double old_skill = 0.0D;
/*  16 */     double num = 0.0D;
/*  17 */     double x_power = 0.0D;
/*  18 */     double x_pos = 0.0D;
/*  19 */     double y_pos = 0.0D;
/*  20 */     double z_pos = 0.0D;
/*  21 */     double dis = 0.0D;
/*  22 */     double range = 0.0D;
/*  23 */     double old_cooldown = 0.0D;
/*  24 */     BulletDomainHitProcedure.execute(world, entity, immediatesourceentity);
/*  25 */     immediatesourceentity.getPersistentData().m_128347_("cnt_life", immediatesourceentity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  26 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/*  27 */       immediatesourceentity.m_20242_(true);
/*  28 */       immediatesourceentity.getPersistentData().m_128347_("skill", entity.getPersistentData().m_128459_("skill"));
/*  29 */       immediatesourceentity.getPersistentData().m_128347_("COOLDOWN_TICKS", entity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/*  30 */       if (entity.getPersistentData().m_128459_("cnt7") > 0.0D) {
/*  31 */         immediatesourceentity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("cnt7"));
/*  32 */         immediatesourceentity.getPersistentData().m_128347_("cnt6", 1.0D + entity.getPersistentData().m_128459_("cnt7") * 0.03D);
/*     */       } else {
/*  34 */         immediatesourceentity.getPersistentData().m_128347_("Damage", 13.0D * (1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D));
/*  35 */         immediatesourceentity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6"));
/*     */       } 
/*  37 */       immediatesourceentity.getPersistentData().m_128347_("bullet_power", entity.getPersistentData().m_128459_("Damage"));
/*  38 */       immediatesourceentity.getPersistentData().m_128347_("old_x", immediatesourceentity.m_20185_() - immediatesourceentity.m_20184_().m_7096_());
/*  39 */       immediatesourceentity.getPersistentData().m_128347_("old_y", immediatesourceentity.m_20186_() - immediatesourceentity.m_20184_().m_7098_());
/*  40 */       immediatesourceentity.getPersistentData().m_128347_("old_z", immediatesourceentity.m_20189_() - immediatesourceentity.m_20184_().m_7094_());
/*  41 */       immediatesourceentity.getPersistentData().m_128347_("x_power", immediatesourceentity.m_20184_().m_7096_());
/*  42 */       immediatesourceentity.getPersistentData().m_128347_("y_power", immediatesourceentity.m_20184_().m_7098_());
/*  43 */       immediatesourceentity.getPersistentData().m_128347_("z_power", immediatesourceentity.m_20184_().m_7094_());
/*     */     } 
/*  45 */     if (!immediatesourceentity.getPersistentData().m_128471_("Stop")) {
/*  46 */       x_power = immediatesourceentity.getPersistentData().m_128459_("x_power") - immediatesourceentity.m_20184_().m_7096_();
/*  47 */       y_power = immediatesourceentity.getPersistentData().m_128459_("y_power") - immediatesourceentity.m_20184_().m_7098_();
/*  48 */       z_power = immediatesourceentity.getPersistentData().m_128459_("z_power") - immediatesourceentity.m_20184_().m_7094_();
/*  49 */       x_power = immediatesourceentity.m_20184_().m_7096_() + Math.min(Math.abs(x_power), 0.1D) * ((x_power > 0.0D) ? true : -1);
/*  50 */       y_power = immediatesourceentity.m_20184_().m_7098_() + Math.min(Math.abs(y_power), 0.1D) * ((y_power > 0.0D) ? true : -1);
/*  51 */       z_power = immediatesourceentity.m_20184_().m_7094_() + Math.min(Math.abs(z_power), 0.1D) * ((z_power > 0.0D) ? true : -1);
/*  52 */       immediatesourceentity.m_20256_(new Vec3(x_power, y_power, z_power));
/*     */     } else {
/*  54 */       immediatesourceentity.getPersistentData().m_128379_("Stop", false);
/*     */     } 
/*  56 */     old_skill = entity.getPersistentData().m_128459_("skill");
/*  57 */     old_cooldown = entity.getPersistentData().m_128459_("COOLDOWN_TICKS");
/*  58 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/*  59 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", immediatesourceentity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/*  60 */     x_pos = immediatesourceentity.getPersistentData().m_128459_("old_x");
/*  61 */     y_pos = immediatesourceentity.getPersistentData().m_128459_("old_y");
/*  62 */     z_pos = immediatesourceentity.getPersistentData().m_128459_("old_z");
/*  63 */     x_power = x - x_pos;
/*  64 */     y_power = y - y_pos;
/*  65 */     z_power = z - z_pos;
/*  66 */     dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/*  67 */     if (dis > 1.0D) {
/*  68 */       x_power /= dis;
/*  69 */       y_power /= dis;
/*  70 */       z_power /= dis;
/*     */     } 
/*  72 */     for (int index0 = 0; index0 < (int)Math.round(Math.max(dis * 4.0D, 1.0D)); index0++) {
/*  73 */       num++;
/*  74 */       if (num > 0.0D) {
/*  75 */         num = -4.0D;
/*  76 */         entity.getPersistentData().m_128347_("Damage", immediatesourceentity.getPersistentData().m_128459_("Damage"));
/*  77 */         entity.getPersistentData().m_128347_("Range", 3.0D);
/*  78 */         entity.getPersistentData().m_128347_("knockback", 0.25D);
/*  79 */         if (immediatesourceentity.getPersistentData().m_128459_("skill") == 154.0D) {
/*  80 */           entity.getPersistentData().m_128347_("effect", 10.0D);
/*     */         }
/*  82 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*  83 */         AIBulletProcedure.execute();
/*     */       } 
/*  85 */       if (immediatesourceentity.getPersistentData().m_128459_("skill") == 154.0D) {
/*  86 */         ParticleGeneratorProcedure.execute(world, 1.0D, 1.0D, 5.0D, Mth.m_216263_(RandomSource.m_216327_(), 0.0D, Math.min(1.0D, dis)) * 2.0D, x_pos, x_pos + x_power, y_pos, y_pos + y_power, z_pos, z_pos + z_power, 
/*  87 */             (Math.random() < 0.5D) ? "minecraft:soul_fire_flame" : "jujutsucraft:particle_curse_power_blue");
/*     */       } else {
/*  89 */         ParticleGeneratorProcedure.execute(world, 1.0D, 1.0D, 5.0D, Mth.m_216263_(RandomSource.m_216327_(), 0.0D, Math.min(1.0D, dis)) * 2.0D, x_pos, x_pos + x_power, y_pos, y_pos + y_power, z_pos, z_pos + z_power, "jujutsucraft:particle_curse_power_orange");
/*     */       } 
/*  91 */       x_pos += x_power * 0.25D;
/*  92 */       y_pos += y_power * 0.25D;
/*  93 */       z_pos += z_power * 0.25D;
/*     */     } 
/*  95 */     immediatesourceentity.getPersistentData().m_128347_("old_x", x);
/*  96 */     immediatesourceentity.getPersistentData().m_128347_("old_y", y);
/*  97 */     immediatesourceentity.getPersistentData().m_128347_("old_z", z);
/*  98 */     entity.getPersistentData().m_128347_("skill", old_skill);
/*  99 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", old_cooldown);
/* 100 */     immediatesourceentity.getPersistentData().m_128347_("Damage", Math.max(immediatesourceentity.getPersistentData().m_128459_("Damage") * 0.99D, 9.0D));
/* 101 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > 40.0D && 
/* 102 */       !immediatesourceentity.m_9236_().m_5776_())
/* 103 */       immediatesourceentity.m_146870_(); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletCursePowerWhileBulletFlyingTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */