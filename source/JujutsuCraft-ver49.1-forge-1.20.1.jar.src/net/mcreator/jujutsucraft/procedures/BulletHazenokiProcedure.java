/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ public class BulletHazenokiProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/* 10 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 12 */     double dis = 0.0D;
/* 13 */     double x_pos = 0.0D;
/* 14 */     double y_pos = 0.0D;
/* 15 */     double z_pos = 0.0D;
/* 16 */     double power = 0.0D;
/* 17 */     double repeat_num = 0.0D;
/* 18 */     double x_power = 0.0D;
/* 19 */     double y_power = 0.0D;
/* 20 */     double z_power = 0.0D;
/* 21 */     double old_skill = 0.0D;
/* 22 */     double old_cooldown = 0.0D;
/* 23 */     double damage = 0.0D;
/* 24 */     double num = 0.0D;
/* 25 */     BulletDomainHitProcedure.execute(world, entity, immediatesourceentity);
/* 26 */     immediatesourceentity.getPersistentData().m_128347_("cnt_life", immediatesourceentity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/* 27 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/* 28 */       immediatesourceentity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6") + ((immediatesourceentity instanceof net.mcreator.jujutsucraft.entity.BulletEyeEntity) ? 5 : false));
/* 29 */       immediatesourceentity.getPersistentData().m_128347_("skill", entity.getPersistentData().m_128459_("skill"));
/* 30 */       immediatesourceentity.getPersistentData().m_128347_("COOLDOWN_TICKS", entity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/* 31 */       immediatesourceentity.getPersistentData().m_128347_("old_x", x - immediatesourceentity.m_20184_().m_7096_());
/* 32 */       immediatesourceentity.getPersistentData().m_128347_("old_y", y - immediatesourceentity.m_20184_().m_7098_());
/* 33 */       immediatesourceentity.getPersistentData().m_128347_("old_z", z - immediatesourceentity.m_20184_().m_7094_());
/* 34 */       immediatesourceentity.getPersistentData().m_128347_("speed", Math.sqrt(immediatesourceentity.m_20184_().m_7096_() * immediatesourceentity.m_20184_().m_7096_() + immediatesourceentity
/* 35 */             .m_20184_().m_7098_() * immediatesourceentity.m_20184_().m_7098_() + immediatesourceentity.m_20184_().m_7094_() * immediatesourceentity.m_20184_().m_7094_()));
/* 36 */       immediatesourceentity.getPersistentData().m_128347_("Damage", 15.0D * (1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D));
/*    */     } 
/* 38 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > 20.0D) {
/* 39 */       BulletHazenokiHitProcedure.execute(world, x, y, z, entity, immediatesourceentity);
/* 40 */       if (!immediatesourceentity.m_9236_().m_5776_())
/* 41 */         immediatesourceentity.m_146870_(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletHazenokiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */