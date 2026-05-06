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
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraft.world.level.block.Blocks;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ 
/*    */ public class Effect1Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/* 23 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 25 */     boolean living = false;
/* 26 */     double x_pos = 0.0D;
/* 27 */     double y_pos = 0.0D;
/* 28 */     double z_pos = 0.0D;
/* 29 */     double amount = 0.0D;
/* 30 */     Entity entity_a = null;
/* 31 */     entity_a = entityiterator;
/* 32 */     x_pos = entity_a.m_20185_();
/* 33 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 34 */     z_pos = entity_a.m_20189_();
/* 35 */     if (!entity_a.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:not_living")))) {
/* 36 */       if (entity_a.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("minecraft:skeletons")))) {
/* 37 */         if (!entity_a.m_6084_()) {
/* 38 */           world.m_46796_(2001, BlockPos.m_274561_(x_pos, y_pos, z_pos), Block.m_49956_(Blocks.f_50453_.m_49966_()));
/*    */         }
/*    */       } else {
/* 41 */         if (!entity_a.m_6084_()) {
/* 42 */           amount = 10.0D;
/*    */         } else {
/* 44 */           amount = 0.5D;
/*    */         } 
/* 46 */         if (Math.random() < amount) {
/* 47 */           if (entity_a.getPersistentData().m_128471_("CursedSpirit"))
/* 48 */           { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 49 */               _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_PURPLE.get(), x_pos, y_pos, z_pos, (int)(amount * 2.0D), 0.2D, 0.2D, 0.2D, 0.25D); }
/*    */              }
/* 51 */           else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 52 */             _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x_pos, y_pos, z_pos, (int)(amount * 2.0D), 0.2D, 0.2D, 0.2D, 0.25D); }
/*    */         
/*    */         }
/*    */       } 
/* 56 */       if (entity instanceof net.mcreator.jujutsucraft.entity.CrowEntity && 
/* 57 */         world instanceof Level) { Level _level = (Level)world;
/* 58 */         if (!_level.m_5776_()) {
/* 59 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.75F, 1.0F);
/*    */         } else {
/* 61 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.75F, 1.0F, false);
/*    */         }  }
/*    */     
/*    */     } 
/*    */     
/* 66 */     if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))))
/* 67 */       entity.getPersistentData().m_128347_("cnt_attack", -20.0D); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */