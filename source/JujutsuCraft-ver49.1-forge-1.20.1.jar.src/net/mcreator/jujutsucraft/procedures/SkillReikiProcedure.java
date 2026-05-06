/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class SkillReikiProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 21 */     if (entity == null)
/*    */       return; 
/* 23 */     double x_pos = 0.0D;
/* 24 */     double y_pos = 0.0D;
/* 25 */     double z_pos = 0.0D;
/* 26 */     double power = 0.0D;
/* 27 */     String STR1 = "";
/* 28 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 29 */     x_pos = entity.m_20185_();
/* 30 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 31 */     z_pos = entity.m_20189_();
/* 32 */     if (world instanceof Level) { Level _level = (Level)world;
/* 33 */       if (!_level.m_5776_()) {
/* 34 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */       } else {
/* 36 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */       }  }
/*    */     
/* 39 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 40 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123772_, x_pos, y_pos, z_pos, 20, 0.5D, 0.5D, 0.5D, 0.1D); }
/* 41 */      if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 42 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.EFFECT_REIKI.get(), 3600, 0, true, true));  }
/*    */     
/* 44 */     boolean _setval = true;
/* 45 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.noChangeTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 50 */     KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/* 51 */     entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillReikiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */