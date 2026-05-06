/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class MaxElephantFallProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     boolean rotate = false;
/* 14 */     boolean dis = false;
/* 15 */     double x_pos = 0.0D;
/* 16 */     double y_pos = 0.0D;
/* 17 */     double z_pos = 0.0D;
/* 18 */     double HP = 0.0D;
/* 19 */     double yaw = 0.0D;
/* 20 */     double pitch = 0.0D;
/* 21 */     double level_jump = 0.0D;
/* 22 */     double level = 0.0D;
/* 23 */     double level_speed = 0.0D;
/* 24 */     if (entity.m_20096_() && 
/* 25 */       entity.getPersistentData().m_128471_("flag_fall")) {
/* 26 */       HP = entity.getPersistentData().m_128459_("skill");
/* 27 */       entity.getPersistentData().m_128347_("skill", 1.0D);
/* 28 */       entity.getPersistentData().m_128379_("flag_fall", false);
/* 29 */       entity.getPersistentData().m_128347_("Damage", 14.0D);
/* 30 */       entity.getPersistentData().m_128347_("Range", (3.0F + entity.m_20205_()));
/* 31 */       entity.getPersistentData().m_128347_("knockback", 2.0D);
/* 32 */       entity.getPersistentData().m_128379_("swing", true);
/* 33 */       entity.getPersistentData().m_128379_("attack", true);
/* 34 */       RangeAttackProcedure.execute(world, x, y, z, entity);
/* 35 */       entity.getPersistentData().m_128347_("skill", HP);
/* 36 */       if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 37 */           _level.m_254849_(null, x, y, z, 0.0F, Level.ExplosionInteraction.NONE);  }
/* 38 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 39 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x, y, z, (int)(25.0D * ReturnEntitySizeProcedure.execute(entity)), 0.5D * entity.m_20205_(), 0.0D, 0.5D * entity.m_20205_(), 0.0D); }
/* 40 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 41 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, (int)(25.0D * ReturnEntitySizeProcedure.execute(entity)), 0.5D * entity.m_20205_(), 0.0D, 0.5D * entity.m_20205_(), 0.25D); }
/*    */     
/*    */     } 
/* 44 */     if (entity.m_20184_().m_7098_() < -0.25D) {
/* 45 */       entity.getPersistentData().m_128379_("flag_fall", true);
/*    */     } else {
/* 47 */       entity.getPersistentData().m_128379_("flag_fall", false);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MaxElephantFallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */