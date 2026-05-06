/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.util.Mth;
/*    */ import net.minecraft.util.RandomSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class BulletFlameWhileBulletFlyingTickProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/* 11 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 13 */     double old_skill = 0.0D;
/* 14 */     double num = 0.0D;
/* 15 */     double x_pos = 0.0D;
/* 16 */     double y_pos = 0.0D;
/* 17 */     double z_pos = 0.0D;
/* 18 */     double x_power = 0.0D;
/* 19 */     double y_power = 0.0D;
/* 20 */     double z_power = 0.0D;
/* 21 */     double dis = 0.0D;
/* 22 */     double range = 0.0D;
/* 23 */     double old_cooldown = 0.0D;
/* 24 */     BulletDomainHitProcedure.execute(world, entity, immediatesourceentity);
/* 25 */     immediatesourceentity.getPersistentData().m_128347_("cnt_life", immediatesourceentity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/* 26 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/* 27 */       immediatesourceentity.m_20242_(true);
/* 28 */       immediatesourceentity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6"));
/* 29 */       immediatesourceentity.getPersistentData().m_128347_("skill", entity.getPersistentData().m_128459_("skill"));
/* 30 */       immediatesourceentity.getPersistentData().m_128347_("COOLDOWN_TICKS", entity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/* 31 */       immediatesourceentity.getPersistentData().m_128347_("old_x", x - immediatesourceentity.m_20184_().m_7096_());
/* 32 */       immediatesourceentity.getPersistentData().m_128347_("old_y", y - immediatesourceentity.m_20184_().m_7098_());
/* 33 */       immediatesourceentity.getPersistentData().m_128347_("old_z", z - immediatesourceentity.m_20184_().m_7094_());
/* 34 */       immediatesourceentity.getPersistentData().m_128347_("Damage", 15.0D * (1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D));
/* 35 */       immediatesourceentity.getPersistentData().m_128347_("x_power", immediatesourceentity.m_20184_().m_7096_());
/* 36 */       immediatesourceentity.getPersistentData().m_128347_("y_power", immediatesourceentity.m_20184_().m_7098_());
/* 37 */       immediatesourceentity.getPersistentData().m_128347_("z_power", immediatesourceentity.m_20184_().m_7094_());
/*    */     } 
/* 39 */     if (!immediatesourceentity.getPersistentData().m_128471_("Stop")) {
/* 40 */       x_power = immediatesourceentity.getPersistentData().m_128459_("x_power") - immediatesourceentity.m_20184_().m_7096_();
/* 41 */       y_power = immediatesourceentity.getPersistentData().m_128459_("y_power") - immediatesourceentity.m_20184_().m_7098_();
/* 42 */       z_power = immediatesourceentity.getPersistentData().m_128459_("z_power") - immediatesourceentity.m_20184_().m_7094_();
/* 43 */       x_power = immediatesourceentity.m_20184_().m_7096_() + Math.min(Math.abs(x_power), 0.1D) * ((x_power > 0.0D) ? true : -1);
/* 44 */       y_power = immediatesourceentity.m_20184_().m_7098_() + Math.min(Math.abs(y_power), 0.1D) * ((y_power > 0.0D) ? true : -1);
/* 45 */       z_power = immediatesourceentity.m_20184_().m_7094_() + Math.min(Math.abs(z_power), 0.1D) * ((z_power > 0.0D) ? true : -1);
/* 46 */       immediatesourceentity.m_20256_(new Vec3(x_power, y_power, z_power));
/*    */     } else {
/* 48 */       immediatesourceentity.getPersistentData().m_128379_("Stop", false);
/*    */     } 
/* 50 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 51 */     old_cooldown = entity.getPersistentData().m_128459_("COOLDOWN_TICKS");
/* 52 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/* 53 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", immediatesourceentity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/* 54 */     x_pos = immediatesourceentity.getPersistentData().m_128459_("old_x");
/* 55 */     y_pos = immediatesourceentity.getPersistentData().m_128459_("old_y");
/* 56 */     z_pos = immediatesourceentity.getPersistentData().m_128459_("old_z");
/* 57 */     x_power = x - x_pos;
/* 58 */     y_power = y - y_pos;
/* 59 */     z_power = z - z_pos;
/* 60 */     dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 61 */     if (dis > 1.0D) {
/* 62 */       x_power /= dis;
/* 63 */       y_power /= dis;
/* 64 */       z_power /= dis;
/*    */     } 
/* 66 */     for (int index0 = 0; index0 < (int)Math.round(Math.max(dis, 1.0D) * 5.0D); index0++) {
/* 67 */       if (num > 0.0D) {
/* 68 */         num = -4.0D;
/* 69 */         entity.getPersistentData().m_128347_("Damage", immediatesourceentity.getPersistentData().m_128459_("Damage"));
/* 70 */         entity.getPersistentData().m_128347_("Range", 3.0D);
/* 71 */         entity.getPersistentData().m_128347_("effect", 10.0D);
/* 72 */         entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 73 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 74 */         AIBulletProcedure.execute();
/*    */       } 
/* 76 */       if (Math.random() < 0.25D) {
/* 77 */         ParticleGeneratorProcedure.execute(world, 1.0D, 1.0D, 25.0D, Mth.m_216263_(RandomSource.m_216327_(), 0.0D, Math.min(dis, 1.0D)), x_pos, x_pos + x_power, y_pos, y_pos + y_power, z_pos, z_pos + z_power, "flame");
/*    */       }
/* 79 */       x_pos += x_power * 0.2D;
/* 80 */       y_pos += y_power * 0.2D;
/* 81 */       z_pos += z_power * 0.2D;
/*    */     } 
/* 83 */     immediatesourceentity.getPersistentData().m_128347_("old_x", x);
/* 84 */     immediatesourceentity.getPersistentData().m_128347_("old_y", y);
/* 85 */     immediatesourceentity.getPersistentData().m_128347_("old_z", z);
/* 86 */     entity.getPersistentData().m_128347_("skill", old_skill);
/* 87 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", old_cooldown);
/* 88 */     immediatesourceentity.getPersistentData().m_128347_("Damage", Math.max(immediatesourceentity.getPersistentData().m_128459_("Damage") * 0.99D, 10.0D));
/* 89 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > 40.0D && 
/* 90 */       !immediatesourceentity.m_9236_().m_5776_())
/* 91 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletFlameWhileBulletFlyingTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */