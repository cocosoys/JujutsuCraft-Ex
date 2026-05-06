/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class BulletHumanProjectileWhileProjectileFlyingTickProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/*  8 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 10 */     Entity entity_a = null;
/* 11 */     double repeat_num = 0.0D;
/* 12 */     double damage = 0.0D;
/* 13 */     double y_power = 0.0D;
/* 14 */     double z_power = 0.0D;
/* 15 */     double old_skill = 0.0D;
/* 16 */     double x_power = 0.0D;
/* 17 */     double old_cooldown = 0.0D;
/* 18 */     double x_pos = 0.0D;
/* 19 */     double y_pos = 0.0D;
/* 20 */     double z_pos = 0.0D;
/* 21 */     double dis = 0.0D;
/* 22 */     immediatesourceentity.getPersistentData().m_128347_("cnt_life", immediatesourceentity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/* 23 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/* 24 */       immediatesourceentity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6"));
/* 25 */       immediatesourceentity.getPersistentData().m_128347_("skill", entity.getPersistentData().m_128459_("skill"));
/* 26 */       immediatesourceentity.getPersistentData().m_128347_("COOLDOWN_TICKS", entity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/* 27 */       immediatesourceentity.getPersistentData().m_128347_("old_x", x - immediatesourceentity.m_20184_().m_7096_());
/* 28 */       immediatesourceentity.getPersistentData().m_128347_("old_y", y - immediatesourceentity.m_20184_().m_7098_());
/* 29 */       immediatesourceentity.getPersistentData().m_128347_("old_z", z - immediatesourceentity.m_20184_().m_7094_());
/* 30 */       immediatesourceentity.getPersistentData().m_128347_("speed", Math.sqrt(immediatesourceentity.m_20184_().m_7096_() * immediatesourceentity.m_20184_().m_7096_() + immediatesourceentity
/* 31 */             .m_20184_().m_7098_() * immediatesourceentity.m_20184_().m_7098_() + immediatesourceentity.m_20184_().m_7094_() * immediatesourceentity.m_20184_().m_7094_()));
/* 32 */       immediatesourceentity.getPersistentData().m_128347_("Damage", 12.0D * (1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D));
/*    */     } 
/* 34 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 35 */     old_cooldown = entity.getPersistentData().m_128459_("COOLDOWN_TICKS");
/* 36 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/* 37 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", immediatesourceentity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/* 38 */     x_pos = immediatesourceentity.getPersistentData().m_128459_("old_x");
/* 39 */     y_pos = immediatesourceentity.getPersistentData().m_128459_("old_y");
/* 40 */     z_pos = immediatesourceentity.getPersistentData().m_128459_("old_z");
/* 41 */     x_power = x - x_pos;
/* 42 */     y_power = y - y_pos;
/* 43 */     z_power = z - z_pos;
/* 44 */     dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 45 */     if (dis > 0.0D) {
/* 46 */       x_power /= dis;
/* 47 */       y_power /= dis;
/* 48 */       z_power /= dis;
/*    */     } 
/* 50 */     repeat_num = Math.round(Math.max(dis * 5.0D, 1.0D));
/* 51 */     damage = immediatesourceentity.getPersistentData().m_128459_("Damage");
/* 52 */     for (int index0 = 0; index0 < (int)repeat_num; index0++) {
/* 53 */       dis++;
/* 54 */       if (dis > 0.0D) {
/* 55 */         dis = -5.0D;
/* 56 */         entity.getPersistentData().m_128347_("Damage", damage);
/* 57 */         entity.getPersistentData().m_128347_("Range", 2.0D);
/* 58 */         entity.getPersistentData().m_128347_("knockback", 0.25D);
/* 59 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 60 */         AIBulletProcedure.execute();
/*    */       } 
/* 62 */       x_pos += x_power * 0.2D;
/* 63 */       y_pos += y_power * 0.2D;
/* 64 */       z_pos += z_power * 0.2D;
/*    */     } 
/* 66 */     immediatesourceentity.getPersistentData().m_128347_("old_x", x);
/* 67 */     immediatesourceentity.getPersistentData().m_128347_("old_y", y);
/* 68 */     immediatesourceentity.getPersistentData().m_128347_("old_z", z);
/* 69 */     entity.getPersistentData().m_128347_("skill", old_skill);
/* 70 */     entity.getPersistentData().m_128347_("COOLDOWN_TICKS", old_cooldown);
/* 71 */     immediatesourceentity.getPersistentData().m_128347_("Damage", Math.max(immediatesourceentity.getPersistentData().m_128459_("Damage") * 0.99D, 9.0D));
/* 72 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > 30.0D && 
/* 73 */       !immediatesourceentity.m_9236_().m_5776_())
/* 74 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletHumanProjectileWhileProjectileFlyingTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */