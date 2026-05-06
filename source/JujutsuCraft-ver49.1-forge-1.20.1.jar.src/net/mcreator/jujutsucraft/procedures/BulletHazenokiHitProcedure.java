/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityImpactWaveEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec2;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class BulletHazenokiHitProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/* 28 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 30 */     double old_skill = 0.0D;
/* 31 */     double CNT6 = 0.0D;
/* 32 */     double range = 0.0D;
/* 33 */     double HP = 0.0D;
/* 34 */     CNT6 = 1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D;
/* 35 */     range = (1.0D + ReturnEntitySizeProcedure.execute(immediatesourceentity)) * CNT6;
/* 36 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 37 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/* 38 */     if (immediatesourceentity instanceof net.mcreator.jujutsucraft.entity.BulletEyeEntity) {
/* 39 */       HP = 40.0D;
/* 40 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 41 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_IMPACT_WAVE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x, y, z), MobSpawnType.MOB_SUMMONED, false, false);
/* 42 */         if (entityinstance != null) {
/* 43 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 44 */           SetRangedAmmoProcedure.execute(entity, entityinstance);
/* 45 */           if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity7 = (LivingEntity)entityinstance; if (_livingEntity7.m_21204_().m_22171_(Attributes.f_22276_))
/* 46 */               _livingEntity7.m_21051_(Attributes.f_22276_).m_22100_(HP);  }
/* 47 */            if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance;
/* 48 */             _entity.m_21153_((float)HP); }
/* 49 */            entityinstance.getPersistentData().m_128347_("cnt6", immediatesourceentity.getPersistentData().m_128459_("cnt6"));
/* 50 */           if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity14 = (LivingEntity)entityinstance; if (_livingEntity14.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 51 */               _livingEntity14.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(0.1D);  }
/* 52 */            if (entityinstance instanceof EntityImpactWaveEntity) { EntityImpactWaveEntity animatable = (EntityImpactWaveEntity)entityinstance;
/* 53 */             animatable.setTexture("clear"); }
/* 54 */            if (entityinstance instanceof EntityImpactWaveEntity) { EntityImpactWaveEntity _datEntSetI = (EntityImpactWaveEntity)entityinstance;
/* 55 */             _datEntSetI.m_20088_().m_135381_(EntityImpactWaveEntity.DATA_mode, Integer.valueOf(1)); }
/* 56 */            _serverLevel.m_7967_(entityinstance);
/*    */         }  }
/*    */     
/*    */     } else {
/* 60 */       entity.getPersistentData().m_128347_("BlockDamage", 6.0D * CNT6);
/* 61 */       entity.getPersistentData().m_128347_("BlockRange", 6.0D * range);
/* 62 */       entity.getPersistentData().m_128379_("noParticle", true);
/* 63 */       BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/* 64 */       entity.getPersistentData().m_128347_("Damage", immediatesourceentity.getPersistentData().m_128459_("Damage"));
/* 65 */       entity.getPersistentData().m_128347_("knockback", 0.5D * CNT6);
/* 66 */       entity.getPersistentData().m_128347_("Range", 12.0D * range);
/* 67 */       entity.getPersistentData().m_128379_("attack", false);
/* 68 */       RangeAttackProcedure.execute(world, x, y, z, entity);
/*    */     } 
/* 70 */     entity.getPersistentData().m_128347_("skill", old_skill);
/* 71 */     if (world instanceof Level) { Level _level = (Level)world;
/* 72 */       if (!_level.m_5776_()) {
/* 73 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(2.0D * CNT6), 0.8F);
/*    */       } else {
/* 75 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(2.0D * CNT6), 0.8F, false);
/*    */       }  }
/*    */     
/* 78 */     if (world instanceof Level) { Level _level = (Level)world;
/* 79 */       if (!_level.m_5776_()) {
/* 80 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, (float)(2.0D * CNT6), 0.8F);
/*    */       } else {
/* 82 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, (float)(2.0D * CNT6), 0.8F, false);
/*    */       }  }
/*    */     
/* 85 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 86 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:explosion ~ ~ ~ " + range * 2.0D + " " + range * 2.0D + " " + range * 2.0D + " " + 0.5D * CNT6 + " " + 
/* 87 */           Math.round(20.0D * CNT6 * range) + " force"); }
/* 88 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 89 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_big_smoke ~ ~ ~ " + range * 0.1D + " " + range * 0.1D + " " + range * 0.1D + " " + 0.5D * CNT6 + " " + 
/* 90 */           Math.round(20.0D * CNT6 * range) + " force"); }
/* 91 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 92 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:cloud ~ ~ ~ " + range * 0.1D + " " + range * 0.1D + " " + range * 0.1D + " " + 1.0D * CNT6 + " " + 
/* 93 */           Math.round(10.0D * CNT6 * range) + " force"); }
/* 94 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 95 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:large_smoke ~ ~ ~ " + range * 0.1D + " " + range * 0.1D + " " + range * 0.1D + " " + 1.0D * CNT6 + " " + 
/* 96 */           Math.round(10.0D * CNT6 * range) + " force"); }
/* 97 */      if (!immediatesourceentity.m_9236_().m_5776_())
/* 98 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletHazenokiHitProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */