/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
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
/*    */ public class EffectCursedSpeechGetCrushedProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/* 22 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 24 */     double x_pos = 0.0D;
/* 25 */     double y_pos = 0.0D;
/* 26 */     double z_pos = 0.0D;
/* 27 */     double range = 0.0D;
/* 28 */     EffectCursedSpeech1Procedure.execute(entity, entityiterator);
/* 29 */     x_pos = entityiterator.m_20185_();
/* 30 */     y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 31 */     z_pos = entityiterator.m_20189_();
/* 32 */     range = ReturnEntitySizeProcedure.execute(entityiterator);
/* 33 */     if (world instanceof Level) { Level _level = (Level)world;
/* 34 */       if (!_level.m_5776_()) {
/* 35 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */       } else {
/* 37 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */       }  }
/*    */     
/* 40 */     for (int index0 = 0; index0 < (int)(36.0D * range); index0++) {
/* 41 */       ParticleGeneratorCircleProcedure.execute(world, 1.0D, Mth.m_216263_(RandomSource.m_216327_(), 0.0D, 360.0D), 2.0D * range, 0.0D, 2.0D, x_pos, x_pos, y_pos, y_pos, Mth.m_216263_(RandomSource.m_216327_(), 0.0D, 360.0D), z_pos, z_pos, "minecraft:enchanted_hit");
/*    */     }
/* 43 */     for (int index1 = 0; index1 < 3; index1++) {
/* 44 */       Effect1Procedure.execute(world, entity, entityiterator);
/* 45 */       if (!entityiterator.m_6084_()) {
/*    */         break;
/*    */       }
/*    */     } 
/* 49 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 50 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 10, false, false));  }
/* 51 */      if (!entityiterator.m_6084_()) {
/*    */       
/* 53 */       Entity _ent = entityiterator;
/* 54 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 55 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 56 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale delay set pehkui:height 1 @s");
/*    */       }
/*    */ 
/*    */       
/* 60 */       _ent = entityiterator;
/* 61 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 62 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 63 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale set pehkui:height 0.01 @s"); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectCursedSpeechGetCrushedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */