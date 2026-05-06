/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.tags.BlockTags;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class BulletHitProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity immediatesourceentity) {
/* 20 */     if (immediatesourceentity == null)
/*    */       return; 
/* 22 */     double old_skill = 0.0D;
/* 23 */     double d = 0.0D;
/* 24 */     d = Math.sqrt(immediatesourceentity.getPersistentData().m_128459_("Damage"));
/* 25 */     if (!(immediatesourceentity instanceof net.mcreator.jujutsucraft.entity.BulletKitchenKnifeEntity) && 
/* 26 */       world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 27 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, (int)(4.0D * (1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.2D)), 0.1D, 0.1D, 0.1D, immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D); }
/*    */     
/* 29 */     if (world.m_8055_(BlockPos.m_274561_(x, y, z)).m_204336_(BlockTags.create(new ResourceLocation("minecraft:ores/iron")))) {
/* 30 */       if (world instanceof Level) { Level _level = (Level)world;
/* 31 */         if (!_level.m_5776_()) {
/* 32 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.place")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */         } else {
/* 34 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.place")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */         }  }
/*    */     
/*    */     } else {
/* 38 */       if (world instanceof Level) { Level _level = (Level)world;
/* 39 */         if (!_level.m_5776_()) {
/* 40 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.5F, (float)(0.5D + Math.random()));
/*    */         } else {
/* 42 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.5F, (float)(0.5D + Math.random()), false);
/*    */         }  }
/*    */       
/* 45 */       if (world instanceof Level) { Level _level = (Level)world;
/* 46 */         if (!_level.m_5776_()) {
/* 47 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.zombie.break_wooden_door")), SoundSource.NEUTRAL, 0.5F, (float)(0.5D + Math.random()));
/*    */         } else {
/* 49 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.zombie.break_wooden_door")), SoundSource.NEUTRAL, 0.5F, (float)(0.5D + Math.random()), false);
/*    */         }  }
/*    */       
/* 52 */       world.m_46796_(2001, BlockPos.m_274561_(x, y, z), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x, y, z))));
/*    */     } 
/* 54 */     if (!immediatesourceentity.m_9236_().m_5776_())
/* 55 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletHitProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */