/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class BulletKitchenKnifeWhileProjectileFlyingTickProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/*  8 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 10 */     double repeat_num = 0.0D;
/* 11 */     double damage = 0.0D;
/* 12 */     double y_power = 0.0D;
/* 13 */     double z_power = 0.0D;
/* 14 */     double old_skill = 0.0D;
/* 15 */     double x_power = 0.0D;
/* 16 */     double old_cooldown = 0.0D;
/* 17 */     double x_pos = 0.0D;
/* 18 */     double y_pos = 0.0D;
/* 19 */     double z_pos = 0.0D;
/* 20 */     double dis = 0.0D;
/* 21 */     immediatesourceentity.getPersistentData().m_128347_("cnt_life", immediatesourceentity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/* 22 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/* 23 */       immediatesourceentity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6"));
/* 24 */       immediatesourceentity.getPersistentData().m_128347_("skill", entity.getPersistentData().m_128459_("skill"));
/* 25 */       immediatesourceentity.getPersistentData().m_128347_("COOLDOWN_TICKS", entity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/* 26 */       immediatesourceentity.getPersistentData().m_128347_("old_x", x - immediatesourceentity.m_20184_().m_7096_());
/* 27 */       immediatesourceentity.getPersistentData().m_128347_("old_y", y - immediatesourceentity.m_20184_().m_7098_());
/* 28 */       immediatesourceentity.getPersistentData().m_128347_("old_z", z - immediatesourceentity.m_20184_().m_7094_());
/* 29 */       immediatesourceentity.getPersistentData().m_128347_("speed", Math.sqrt(immediatesourceentity.m_20184_().m_7096_() * immediatesourceentity.m_20184_().m_7096_() + immediatesourceentity
/* 30 */             .m_20184_().m_7098_() * immediatesourceentity.m_20184_().m_7098_() + immediatesourceentity.m_20184_().m_7094_() * immediatesourceentity.m_20184_().m_7094_()));
/* 31 */       immediatesourceentity.getPersistentData().m_128347_("Damage", 13.0D * (1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D));
/*    */     } 
/* 33 */     x_pos = immediatesourceentity.getPersistentData().m_128459_("old_x");
/* 34 */     y_pos = immediatesourceentity.getPersistentData().m_128459_("old_y");
/* 35 */     z_pos = immediatesourceentity.getPersistentData().m_128459_("old_z");
/* 36 */     x_power = x - x_pos;
/* 37 */     y_power = y - y_pos;
/* 38 */     z_power = z - z_pos;
/* 39 */     dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 40 */     if (dis > 0.1D) {
/* 41 */       old_skill = entity.getPersistentData().m_128459_("skill");
/* 42 */       old_cooldown = entity.getPersistentData().m_128459_("COOLDOWN_TICKS");
/* 43 */       entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/* 44 */       entity.getPersistentData().m_128347_("COOLDOWN_TICKS", immediatesourceentity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/* 45 */       x_power /= dis;
/* 46 */       y_power /= dis;
/* 47 */       z_power /= dis;
/* 48 */       repeat_num = Math.round(Math.max(dis * 5.0D, 1.0D));
/* 49 */       damage = immediatesourceentity.getPersistentData().m_128459_("Damage");
/* 50 */       for (int index0 = 0; index0 < (int)repeat_num; index0++) {
/* 51 */         dis++;
/* 52 */         if (dis > 0.0D) {
/* 53 */           dis = -5.0D;
/* 54 */           entity.getPersistentData().m_128347_("Damage", damage);
/* 55 */           entity.getPersistentData().m_128347_("Range", 2.0D);
/* 56 */           entity.getPersistentData().m_128347_("knockback", 0.25D);
/* 57 */           entity.getPersistentData().m_128347_("effect", 1.0D);
/* 58 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*    */         } 
/* 60 */         x_pos += x_power * 0.2D;
/* 61 */         y_pos += y_power * 0.2D;
/* 62 */         z_pos += z_power * 0.2D;
/*    */       } 
/* 64 */       entity.getPersistentData().m_128347_("skill", old_skill);
/* 65 */       entity.getPersistentData().m_128347_("COOLDOWN_TICKS", old_cooldown);
/*    */     } 
/* 67 */     immediatesourceentity.getPersistentData().m_128347_("old_x", x);
/* 68 */     immediatesourceentity.getPersistentData().m_128347_("old_y", y);
/* 69 */     immediatesourceentity.getPersistentData().m_128347_("old_z", z);
/* 70 */     immediatesourceentity.getPersistentData().m_128347_("Damage", Math.max(immediatesourceentity.getPersistentData().m_128459_("Damage") * 0.99D, 10.0D));
/* 71 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > ((immediatesourceentity.getPersistentData().m_128459_("skill") == 4405.0D) ? 30 : 'È') && 
/* 72 */       !immediatesourceentity.m_9236_().m_5776_())
/* 73 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletKitchenKnifeWhileProjectileFlyingTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */