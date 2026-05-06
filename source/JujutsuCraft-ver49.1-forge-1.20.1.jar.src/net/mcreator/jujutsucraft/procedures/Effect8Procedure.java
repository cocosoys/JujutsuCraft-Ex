/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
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
/*    */ public class Effect8Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entityiterator) {
/* 20 */     if (entityiterator == null)
/*    */       return; 
/* 22 */     double x_pos = 0.0D;
/* 23 */     double y_pos = 0.0D;
/* 24 */     double z_pos = 0.0D;
/* 25 */     Entity entity_a = null;
/* 26 */     entity_a = entityiterator;
/* 27 */     x_pos = entity_a.m_20185_();
/* 28 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 29 */     z_pos = entity_a.m_20189_();
/* 30 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 31 */       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CLAWS.get(), x_pos, y_pos, z_pos, 1, 0.2D, 0.2D, 0.2D, 0.0D); }
/* 32 */      if (!entity_a.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("minecraft:skeletons"))) && !entity_a.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:not_living")))) {
/* 33 */       if (entity_a.getPersistentData().m_128471_("CursedSpirit"))
/* 34 */       { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 35 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_PURPLE.get(), x_pos, y_pos, z_pos, 3, 0.2D, 0.2D, 0.2D, 0.25D); }
/*    */          }
/* 37 */       else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 38 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x_pos, y_pos, z_pos, 3, 0.2D, 0.2D, 0.2D, 0.25D); }
/*    */       
/* 40 */       if (world instanceof Level) { Level _level = (Level)world;
/* 41 */         if (!_level.m_5776_()) {
/* 42 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.25F, 1.0F);
/*    */         } else {
/* 44 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.25F, 1.0F, false);
/*    */         }  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect8Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */