/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class Effect6Procedure {
/*    */   public static void execute(LevelAccessor world, Entity entityiterator) {
/* 10 */     if (entityiterator == null)
/*    */       return; 
/* 12 */     double x_pos = 0.0D;
/* 13 */     double y_pos = 0.0D;
/* 14 */     double z_pos = 0.0D;
/* 15 */     Entity entity_a = null;
/* 16 */     entity_a = entityiterator;
/* 17 */     x_pos = entity_a.m_20185_();
/* 18 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 19 */     z_pos = entity_a.m_20189_();
/* 20 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 21 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123783_, x_pos, y_pos, z_pos, 20, 0.25D, 0.5D, 0.25D, 0.05D); }
/* 22 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 23 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x_pos, y_pos, z_pos, 10, 0.25D, 0.5D, 0.25D, 0.05D); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect6Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */