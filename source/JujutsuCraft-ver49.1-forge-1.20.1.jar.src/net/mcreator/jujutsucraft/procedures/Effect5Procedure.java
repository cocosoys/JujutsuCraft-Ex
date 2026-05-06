/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Effect5Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/* 23 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 25 */     double x_pos = 0.0D;
/* 26 */     double y_pos = 0.0D;
/* 27 */     double z_pos = 0.0D;
/* 28 */     Entity entity_a = null;
/* 29 */     entity_a = entityiterator;
/* 30 */     x_pos = entity_a.m_20185_();
/* 31 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 32 */     z_pos = entity_a.m_20189_();
/* 33 */     if (LogicSwordProcedure.execute(entity))
/* 34 */     { if (world instanceof Level) { Level _level = (Level)world;
/* 35 */         if (!_level.m_5776_()) {
/* 36 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, 0.3F, 1.0F);
/*    */         } else {
/* 38 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, 0.3F, 1.0F, false);
/*    */         }
/*    */          }
/*    */        }
/* 42 */     else if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:have_claws"))))
/* 43 */     { Effect8Procedure.execute(world, entityiterator); }
/*    */     
/* 45 */     else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 46 */       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_SHOCK_HIT.get(), x_pos, y_pos, z_pos, 1, 0.2D, 0.2D, 0.2D, 0.05D); }
/*    */ 
/*    */     
/* 49 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 50 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123797_, x_pos, y_pos, z_pos, (int)(4.0D * Math.max(entity.getPersistentData().m_128459_("knockback"), 0.25D)), 0.2D, 0.2D, 0.2D, 0.5D * Math.max(entity.getPersistentData().m_128459_("knockback"), 1.0D)); }
/* 51 */      if (entity instanceof net.mcreator.jujutsucraft.entity.MergedBeastAgitoEntity) {
/* 52 */       Effect9Procedure.execute(world, entityiterator);
/*    */     }
/* 54 */     if (entity instanceof net.mcreator.jujutsucraft.entity.MoonDregsEntity)
/* 55 */       Effect16Procedure.execute(entityiterator); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect5Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */