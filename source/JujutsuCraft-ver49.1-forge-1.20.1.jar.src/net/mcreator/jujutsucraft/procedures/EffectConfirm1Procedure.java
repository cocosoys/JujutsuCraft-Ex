/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.util.Mth;
/*    */ import net.minecraft.util.RandomSource;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class EffectConfirm1Procedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/* 25 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 27 */     double x_pos = 0.0D;
/* 28 */     double y_pos = 0.0D;
/* 29 */     double z_pos = 0.0D;
/* 30 */     double size_height = 0.0D;
/* 31 */     double size_width = 0.0D;
/* 32 */     x_pos = entityiterator.m_20185_();
/* 33 */     y_pos = entityiterator.m_20186_() + entity.m_20206_() * 0.5D;
/* 34 */     z_pos = entityiterator.m_20189_();
/* 35 */     size_width = entityiterator.m_20205_() * 0.3D;
/* 36 */     size_height = entityiterator.m_20206_() * 0.3D;
/* 37 */     if (world instanceof Level) { Level _level = (Level)world;
/* 38 */       if (!_level.m_5776_()) {
/* 39 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.5F, 
/* 40 */             (float)Mth.m_216263_(RandomSource.m_216327_(), 1.0D, 1.5D));
/*    */       } else {
/* 42 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 0.5F, (float)Mth.m_216263_(RandomSource.m_216327_(), 1.0D, 1.5D), false);
/*    */       }  }
/*    */     
/* 45 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 46 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19610_, 1, 0, false, false));  }
/* 47 */      for (Entity _player : new ArrayList(world.m_6907_())) {
/* 48 */       if (CanSeeSukunaSlashProcedure.execute(world, entity, _player)) {
/*    */         
/* 50 */         Entity _ent = _player;
/* 51 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 52 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent
/* 53 */                 .m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent
/* 54 */                 .m_9236_().m_7654_(), _ent), "particle jujutsucraft:particle_slash " + x_pos + " " + y_pos + " " + z_pos + " " + size_width + " " + size_height + " " + size_width + " 0 " + 
/*    */               
/* 56 */               Math.round((size_height + size_width) * 1.5D) + " normal");
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 61 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 62 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123797_, x_pos, y_pos, z_pos, (int)Math.max(1L, Math.round((size_height + size_width) * 1.5D)), size_width, size_height, size_width, 0.5D); }
/* 63 */      if (entityiterator.m_6084_())
/* 64 */       Effect1Procedure.execute(world, entity, entityiterator); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectConfirm1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */