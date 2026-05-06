/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ 
/*    */ public class Effect4Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/* 26 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 28 */     double x_pos = 0.0D;
/* 29 */     double y_pos = 0.0D;
/* 30 */     double z_pos = 0.0D;
/* 31 */     double speed = 0.0D;
/* 32 */     double size_width = 0.0D;
/* 33 */     double size_height = 0.0D;
/* 34 */     x_pos = entityiterator.m_20185_();
/* 35 */     y_pos = entityiterator.m_20186_() + entity.m_20206_() * 0.5D;
/* 36 */     z_pos = entityiterator.m_20189_();
/* 37 */     speed = 1.0D + entityiterator.getPersistentData().m_128459_("cnt6") * 0.2D;
/* 38 */     size_width = entityiterator.m_20205_() * 0.3D;
/* 39 */     size_height = entityiterator.m_20206_() * 0.3D;
/* 40 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 41 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19610_, 10, 1, false, false));  }
/* 42 */      if (world instanceof Level) { Level _level = (Level)world;
/* 43 */       if (!_level.m_5776_()) {
/* 44 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 1.0F, 1.5F);
/*    */       } else {
/* 46 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 1.0F, 1.5F, false);
/*    */       }  }
/*    */     
/* 49 */     if (world instanceof Level) { Level _level = (Level)world;
/* 50 */       if (!_level.m_5776_()) {
/* 51 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 1.0F, 1.25F);
/*    */       } else {
/* 53 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 1.0F, 1.25F, false);
/*    */       }  }
/*    */     
/* 56 */     if (world instanceof Level) { Level _level = (Level)world;
/* 57 */       if (!_level.m_5776_()) {
/* 58 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */       } else {
/* 60 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */       }  }
/*    */     
/* 63 */     if (world instanceof Level) { Level _level = (Level)world;
/* 64 */       if (!_level.m_5776_()) {
/* 65 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.0F, 1.2F);
/*    */       } else {
/* 67 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.0F, 1.2F, false);
/*    */       }  }
/*    */     
/* 70 */     if (entity.getPersistentData().m_128459_("skill") == 106.0D)
/* 71 */     { for (Entity _player : new ArrayList(world.m_6907_())) {
/* 72 */         if (CanSeeSukunaSlashProcedure.execute(world, entity, _player))
/*    */         {
/* 74 */           Entity _ent = _player;
/* 75 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 76 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent
/* 77 */                   .m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent
/* 78 */                   .m_9236_().m_7654_(), _ent), "particle jujutsucraft:particle_slash " + x_pos + " " + y_pos + " " + z_pos + " " + size_width + " " + size_height + " " + size_width + " 0 " + 
/* 79 */                 Math.round(4.0D * speed) + " normal");
/*    */           }
/*    */         }
/*    */       
/*    */       }
/*    */        }
/* 85 */     else if (entity.getPersistentData().m_128459_("skill") == 2108.0D && 
/* 86 */       world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 87 */       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_DISMANTLE_ITADORI.get(), x_pos, y_pos, z_pos, (int)(2.0D * speed), size_width, size_height, size_width, 0.0D * speed); }
/*    */     
/* 89 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 90 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123797_, x_pos, y_pos, z_pos, (int)(2.0D * speed), size_width, size_height, size_width, 0.5D); }
/* 91 */      Effect1Procedure.execute(world, entity, entityiterator);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect4Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */