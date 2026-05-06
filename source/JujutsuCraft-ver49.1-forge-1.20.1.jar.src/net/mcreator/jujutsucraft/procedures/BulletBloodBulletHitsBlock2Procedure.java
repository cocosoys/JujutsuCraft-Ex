/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.util.Mth;
/*    */ import net.minecraft.util.RandomSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec2;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class BulletBloodBulletHitsBlock2Procedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/* 22 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 24 */     double CNT6 = 0.0D;
/* 25 */     double old_skill = 0.0D;
/* 26 */     double range = 0.0D;
/* 27 */     CNT6 = 1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D;
/* 28 */     range = 1.0D + ReturnEntitySizeProcedure.execute(immediatesourceentity);
/* 29 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 30 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/* 31 */     if (immediatesourceentity.getPersistentData().m_128459_("skill") != 2307.0D) {
/* 32 */       entity.getPersistentData().m_128347_("BlockDamage", 2.0D * CNT6);
/* 33 */       entity.getPersistentData().m_128347_("BlockRange", 1.0D * range);
/* 34 */       entity.getPersistentData().m_128379_("noParticle", true);
/* 35 */       BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/*    */     } 
/* 37 */     entity.getPersistentData().m_128347_("Damage", immediatesourceentity.getPersistentData().m_128459_("Damage"));
/* 38 */     entity.getPersistentData().m_128347_("knockback", 0.25D * CNT6);
/* 39 */     entity.getPersistentData().m_128347_("Range", 4.0D * range);
/* 40 */     entity.getPersistentData().m_128379_("attack", false);
/* 41 */     if (immediatesourceentity.getPersistentData().m_128459_("skill") == 1018.0D) {
/* 42 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 43 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_blood_red ~ ~ ~ " + range * 0.1D + " " + range * 0.1D + " " + range * 0.1D + " " + 0.25D * CNT6 + " " + 
/* 44 */             Math.round(8.0D * CNT6 * range) + " force"); }
/* 45 */        if (world instanceof Level) { Level _level = (Level)world;
/* 46 */         if (!_level.m_5776_()) {
/* 47 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), 
/* 48 */               (float)Mth.m_216263_(RandomSource.m_216327_(), 0.8D, 10.0D));
/*    */         } else {
/* 50 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), (float)Mth.m_216263_(RandomSource.m_216327_(), 0.8D, 10.0D), false);
/*    */         }  }
/*    */       
/* 53 */       entity.getPersistentData().m_128347_("effect", 11.0D);
/* 54 */     } else if (immediatesourceentity.getPersistentData().m_128459_("skill") == 2307.0D) {
/* 55 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 56 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:cockroach ~ ~ ~ " + range * 0.1D + " " + range * 0.1D + " " + range * 0.1D + " " + 0.25D * CNT6 + " " + 
/* 57 */             Math.round(8.0D * CNT6 * range) + " force"); }
/* 58 */        if (world instanceof Level) { Level _level = (Level)world;
/* 59 */         if (!_level.m_5776_()) {
/* 60 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.step")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), 
/* 61 */               (float)Mth.m_216263_(RandomSource.m_216327_(), 0.8D, 10.0D));
/*    */         } else {
/* 63 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.step")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), (float)Mth.m_216263_(RandomSource.m_216327_(), 0.8D, 10.0D), false);
/*    */         }  }
/*    */       
/* 66 */       entity.getPersistentData().m_128347_("effect", 1.0D);
/* 67 */     } else if (immediatesourceentity.getPersistentData().m_128459_("skill") == 3912.0D) {
/* 68 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 69 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_liquid_metal ~ ~ ~ " + range * 0.1D + " " + range * 0.1D + " " + range * 0.1D + " " + 0.25D * CNT6 + " " + 
/* 70 */             Math.round(8.0D * CNT6 * range) + " force"); }
/* 71 */        if (world instanceof Level) { Level _level = (Level)world;
/* 72 */         if (!_level.m_5776_()) {
/* 73 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), 
/* 74 */               (float)Mth.m_216263_(RandomSource.m_216327_(), 0.8D, 10.0D));
/*    */         } else {
/* 76 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), (float)Mth.m_216263_(RandomSource.m_216327_(), 0.8D, 10.0D), false);
/*    */         }  }
/*    */       
/* 79 */       entity.getPersistentData().m_128347_("effect", 0.0D);
/*    */     } else {
/* 81 */       entity.getPersistentData().m_128347_("effect", 0.0D);
/*    */     } 
/* 83 */     RangeAttackProcedure.execute(world, x, y, z, entity);
/* 84 */     entity.getPersistentData().m_128347_("skill", old_skill);
/* 85 */     if (!immediatesourceentity.m_9236_().m_5776_())
/* 86 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletBloodBulletHitsBlock2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */