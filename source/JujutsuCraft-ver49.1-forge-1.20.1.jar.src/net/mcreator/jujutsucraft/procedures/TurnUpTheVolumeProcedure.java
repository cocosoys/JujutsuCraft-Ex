/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class TurnUpTheVolumeProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 21 */     if (entity == null)
/*    */       return; 
/* 23 */     boolean logic_a = false;
/* 24 */     boolean logic_attack = false;
/* 25 */     double dis = 0.0D;
/* 26 */     double x_pos = 0.0D;
/* 27 */     double y_pos = 0.0D;
/* 28 */     double z_pos = 0.0D;
/* 29 */     double yaw = 0.0D;
/* 30 */     double picth = 0.0D;
/* 31 */     double power = 0.0D;
/* 32 */     double repeat_num = 0.0D;
/* 33 */     double x_power = 0.0D;
/* 34 */     double y_power = 0.0D;
/* 35 */     double z_power = 0.0D;
/* 36 */     double max_power = 0.0D;
/* 37 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 38 */     x_pos = entity.m_20185_();
/* 39 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 40 */     z_pos = entity.m_20189_();
/* 41 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*    */       
/* 43 */       Entity _ent = entity;
/* 44 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 45 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 46 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "effect give @s jujutsucraft:zone 252 0 false");
/*    */       }
/*    */ 
/*    */       
/* 50 */       _ent = entity;
/* 51 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 52 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 53 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "effect give @s slowness 1 4 true");
/*    */       }
/*    */       
/* 56 */       if (world instanceof Level) { Level _level = (Level)world;
/* 57 */         if (!_level.m_5776_()) {
/* 58 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */         } else {
/* 60 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */         }  }
/*    */       
/* 63 */       if (world instanceof Level) { Level _level = (Level)world;
/* 64 */         if (!_level.m_5776_()) {
/* 65 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.0F, 0.5F);
/*    */         } else {
/* 67 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.0F, 0.5F, false);
/*    */         }  }
/*    */ 
/*    */       
/* 71 */       boolean _setval = true;
/* 72 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.noChangeTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/* 77 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*    */     } 
/* 79 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 80 */       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE.get(), x_pos, entity.m_20186_(), z_pos, 15, 0.25D, 0.1D, 0.25D, 1.5D); }
/* 81 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 82 */       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE.get(), x_pos, entity.m_20186_(), z_pos, 15, 0.25D, 0.1D, 0.25D, 1.5D); }
/* 83 */      if (entity.getPersistentData().m_128459_("cnt1") % 4.0D == 1.0D) {
/* 84 */       entity.getPersistentData().m_128347_("BlockRange", Math.min(6.0D, entity.getPersistentData().m_128459_("cnt1") * 1.5D));
/* 85 */       entity.getPersistentData().m_128347_("BlockDamage", 2.0D * Math.max(1.0D - entity.getPersistentData().m_128459_("cnt1") / 8.0D, 0.05D));
/* 86 */       entity.getPersistentData().m_128379_("noParticle", true);
/* 87 */       BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*    */     } 
/* 89 */     if (entity.getPersistentData().m_128459_("cnt1") > 25.0D)
/* 90 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TurnUpTheVolumeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */