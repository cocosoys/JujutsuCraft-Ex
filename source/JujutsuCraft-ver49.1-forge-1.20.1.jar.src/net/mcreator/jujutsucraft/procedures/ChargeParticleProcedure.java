/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class ChargeParticleProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity, double mode) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double entity_size = 0.0D;
/* 16 */     double select_color = 0.0D;
/* 17 */     entity_size = ReturnEntitySizeProcedure.execute(entity);
/* 18 */     if (mode == 0.0D) {
/* 19 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 20 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123797_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(2.0D * entity_size), entity.m_20205_() * 0.5D, entity.m_20206_() * 0.5D, entity.m_20205_() * 0.5D, 0.0D); }
/*    */     
/* 22 */     } else if (mode == 1.0D) {
/* 23 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 24 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123808_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(2.0D * entity_size), entity.m_20205_() * 0.5D, entity.m_20206_() * 0.5D, entity
/* 25 */             .m_20205_() * 0.5D, 0.0D); }
/*    */     
/* 27 */     } else if (mode == 10.0D) {
/* 28 */       select_color = ReturnEnergyColorProcedure.execute(entity);
/* 29 */       if (select_color == 1.0D)
/* 30 */       { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 31 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE.get(), entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(1.0D * entity_size), entity
/* 32 */               .m_20205_() * 0.5D, entity.m_20206_() * 0.5D, entity.m_20205_() * 0.5D, 0.0D); }  }
/* 33 */       else if (select_color == 2.0D)
/* 34 */       { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 35 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_ORANGE.get(), entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(1.0D * entity_size), entity
/* 36 */               .m_20205_() * 0.5D, entity.m_20206_() * 0.5D, entity.m_20205_() * 0.5D, 0.0D); }  }
/* 37 */       else if (select_color == 3.0D)
/* 38 */       { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 39 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_RED.get(), entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(1.0D * entity_size), entity
/* 40 */               .m_20205_() * 0.5D, entity.m_20206_() * 0.5D, entity.m_20205_() * 0.5D, 0.0D); }  }
/* 41 */       else if (select_color == 4.0D)
/* 42 */       { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 43 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_GREEN.get(), entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(1.0D * entity_size), entity
/* 44 */               .m_20205_() * 0.5D, entity.m_20206_() * 0.5D, entity.m_20205_() * 0.5D, 0.0D); }  }
/* 45 */       else if (select_color == 5.0D)
/* 46 */       { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 47 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_PURPLE.get(), entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(1.0D * entity_size), entity
/* 48 */               .m_20205_() * 0.5D, entity.m_20206_() * 0.5D, entity.m_20205_() * 0.5D, 0.0D); }
/*    */          }
/* 50 */       else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 51 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123808_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(2.0D * entity_size), entity.m_20205_() * 0.5D, entity.m_20206_() * 0.5D, entity
/* 52 */             .m_20205_() * 0.5D, 0.0D); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChargeParticleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */