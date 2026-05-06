/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class Effect13Procedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/* 16 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 18 */     Entity entity_a = null;
/* 19 */     double x_pos = 0.0D;
/* 20 */     double y_pos = 0.0D;
/* 21 */     double z_pos = 0.0D;
/* 22 */     double speed = 0.0D;
/* 23 */     entity_a = entityiterator;
/* 24 */     x_pos = entity_a.m_20185_();
/* 25 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 26 */     z_pos = entity_a.m_20189_();
/* 27 */     speed = 2.0D;
/* 28 */     if (world instanceof Level) { Level _level = (Level)world;
/* 29 */       if (!_level.m_5776_()) {
/* 30 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.5F);
/*    */       } else {
/* 32 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.5F, false);
/*    */       }  }
/*    */     
/* 35 */     if (world instanceof Level) { Level _level = (Level)world;
/* 36 */       if (!_level.m_5776_()) {
/* 37 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.75F);
/*    */       } else {
/* 39 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 0.75F, false);
/*    */       }  }
/*    */     
/* 42 */     if (world instanceof Level) { Level _level = (Level)world;
/* 43 */       if (!_level.m_5776_()) {
/* 44 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*    */       } else {
/* 46 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*    */       }  }
/*    */     
/* 49 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 50 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, (int)(15.0D * speed), 1.0D, 3.0D, 1.0D, 0.25D * speed); }
/* 51 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 52 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, (int)(15.0D * speed), 1.0D, 1.5D, 1.0D, 0.25D * speed); }
/* 53 */      Effect1Procedure.execute(world, entity, entityiterator);
/* 54 */     entity.getPersistentData().m_128347_("BlockRange", 5.0D);
/* 55 */     entity.getPersistentData().m_128347_("BlockDamage", 15.0D);
/* 56 */     BlockDestroyAllDirectionProcedure.execute(world, x_pos, entity_a.m_20186_() + (entity_a.m_20206_() * 0.0F), z_pos, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect13Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */