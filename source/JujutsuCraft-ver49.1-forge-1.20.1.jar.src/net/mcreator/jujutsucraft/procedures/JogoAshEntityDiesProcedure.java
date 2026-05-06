/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class JogoAshEntityDiesProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 13 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123755_, x, y + 1.0D, z, 20, 0.2D, 0.4D, 0.2D, 0.2D); }
/* 14 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 15 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123783_, x, y + 1.0D, z, 60, 0.2D, 0.4D, 0.2D, 0.2D); }
/* 16 */      if (!entity.m_9236_().m_5776_())
/* 17 */       entity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JogoAshEntityDiesProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */