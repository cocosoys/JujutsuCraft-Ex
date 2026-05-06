/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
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
/*    */ 
/*    */ public class Effect7Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 19 */     if (entity == null)
/*    */       return; 
/* 21 */     double x_pos = 0.0D;
/* 22 */     double y_pos = 0.0D;
/* 23 */     double z_pos = 0.0D;
/* 24 */     double amount = 0.0D;
/* 25 */     double speed = 0.0D;
/* 26 */     speed = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.2D;
/* 27 */     amount = 0.1D * speed;
/* 28 */     if (entity instanceof net.mcreator.jujutsucraft.entity.FoxFireEntity) {
/* 29 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 30 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123745_, x, y, z, 20, 0.1D, 0.1D, 0.1D, 0.25D * speed); }
/* 31 */        if (world instanceof Level) { Level _level = (Level)world;
/* 32 */         if (!_level.m_5776_()) {
/* 33 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */         } else {
/* 35 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */         }  }
/*    */       
/* 38 */       if (world instanceof Level) { Level _level = (Level)world;
/* 39 */         if (!_level.m_5776_()) {
/* 40 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.firecharge.use")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */         } else {
/* 42 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.firecharge.use")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */         }  }
/*    */       
/* 45 */       if (!entity.m_9236_().m_5776_())
/* 46 */         entity.m_146870_(); 
/*    */     } else {
/* 48 */       if (entity instanceof net.mcreator.jujutsucraft.entity.EmberInsectEntity) {
/* 49 */         amount = 1.0D;
/* 50 */         entity.getPersistentData().m_128347_("BlockDamage", 2.0D);
/* 51 */         entity.getPersistentData().m_128347_("BlockRange", 3.0D);
/* 52 */         BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/* 53 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 54 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x, y, z, 25, 1.0D, 1.0D, 1.0D, 0.25D); }
/* 55 */          if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 56 */             _level.m_254849_(null, x, y, z, 0.0F, Level.ExplosionInteraction.NONE);  }
/* 57 */          if (!entity.m_9236_().m_5776_())
/* 58 */           entity.m_146870_(); 
/*    */       } 
/* 60 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 61 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, (int)(20.0D * amount), 0.5D, 0.5D, 0.5D, 0.25D * speed); }
/* 62 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 63 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123755_, x, y, z, (int)(20.0D * amount), 0.5D, 0.5D, 0.5D, 0.25D * speed); }
/* 64 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 65 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123756_, x, y, z, (int)(30.0D * amount), 0.5D, 0.5D, 0.5D, 0.25D * speed); }
/* 66 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 67 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x, y, z, (int)(60.0D * amount), 0.5D, 0.5D, 0.5D, 0.25D * speed); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect7Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */