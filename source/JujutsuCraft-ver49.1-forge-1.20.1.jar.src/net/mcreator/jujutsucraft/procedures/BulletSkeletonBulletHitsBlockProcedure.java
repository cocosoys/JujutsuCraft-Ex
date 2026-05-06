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
/*    */ import net.minecraft.world.entity.item.FallingBlockEntity;
/*    */ import net.minecraft.world.level.GameRules;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.Blocks;
/*    */ import net.minecraft.world.phys.Vec2;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class BulletSkeletonBulletHitsBlockProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/* 25 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 27 */     double CNT6 = 0.0D;
/* 28 */     double old_skill = 0.0D;
/* 29 */     double range = 0.0D;
/* 30 */     CNT6 = 1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D;
/* 31 */     range = 1.0D + ReturnEntitySizeProcedure.execute(immediatesourceentity);
/* 32 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 33 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/* 34 */     entity.getPersistentData().m_128347_("BlockDamage", 4.0D * CNT6);
/* 35 */     entity.getPersistentData().m_128347_("BlockRange", 2.0D * range);
/* 36 */     entity.getPersistentData().m_128379_("noParticle", true);
/* 37 */     if (immediatesourceentity.getPersistentData().m_128459_("skill") == 154.0D) {
/* 38 */       entity.getPersistentData().m_128347_("effect", 3.0D);
/*    */     }
/* 40 */     BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/* 41 */     entity.getPersistentData().m_128347_("Damage", immediatesourceentity.getPersistentData().m_128459_("Damage"));
/* 42 */     entity.getPersistentData().m_128347_("knockback", 0.25D * CNT6);
/* 43 */     entity.getPersistentData().m_128347_("Range", 4.0D * range);
/* 44 */     entity.getPersistentData().m_128379_("attack", false);
/* 45 */     if (immediatesourceentity.getPersistentData().m_128459_("skill") == 154.0D) {
/* 46 */       entity.getPersistentData().m_128347_("effect", 10.0D);
/*    */     }
/* 48 */     RangeAttackProcedure.execute(world, x, y, z, entity);
/* 49 */     entity.getPersistentData().m_128347_("skill", old_skill);
/* 50 */     if (immediatesourceentity.getPersistentData().m_128459_("skill") == 151.0D)
/* 51 */     { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 52 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:squid_ink ~ ~ ~ " + range * 1.0D + " " + range * 1.0D + " " + range * 1.0D + " " + 0.25D * CNT6 + " " + 
/* 53 */             Math.round(8.0D * CNT6 * range) + " force"); }
/* 54 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 55 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:soul ~ ~ ~ " + range * 1.0D + " " + range * 1.0D + " " + range * 1.0D + " " + 0.25D * CNT6 + " " + 
/* 56 */             Math.round(8.0D * CNT6 * range) + " force"); }  }
/* 57 */     else if (immediatesourceentity.getPersistentData().m_128459_("skill") == 154.0D)
/* 58 */     { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 59 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:soul_fire_flame ~ ~ ~ " + range * 1.0D + " " + range * 1.0D + " " + range * 1.0D + " " + 0.25D * CNT6 + " " + 
/* 60 */             Math.round(8.0D * CNT6 * range) + " force"); }
/* 61 */        if (world.m_6106_().m_5470_().m_46207_(GameRules.f_46132_) && 
/* 62 */         Math.random() < 0.1D && 
/* 63 */         !world.m_8055_(BlockPos.m_274561_(x, y, z)).m_60815_() && 
/* 64 */         world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 65 */         FallingBlockEntity.m_201971_((Level)_level, BlockPos.m_274561_(x, y, z), Blocks.f_50083_.m_49966_());
/*    */          }
/*    */       
/*    */        }
/*    */     
/* 70 */     else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 71 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_curse_power_orange ~ ~ ~ " + range * 1.0D + " " + range * 1.0D + " " + range * 1.0D + " " + 0.25D * CNT6 + " " + 
/* 72 */           Math.round(4.0D * CNT6 * range) + " force"); }
/*    */     
/* 74 */     if (world instanceof Level) { Level _level = (Level)world;
/* 75 */       if (!_level.m_5776_()) {
/* 76 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), 
/* 77 */             (float)Mth.m_216263_(RandomSource.m_216327_(), 0.75D, 1.0D));
/*    */       } else {
/* 79 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), (float)Mth.m_216263_(RandomSource.m_216327_(), 0.75D, 1.0D), false);
/*    */       }  }
/*    */     
/* 82 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 83 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:explosion ~ ~ ~ " + range * 1.0D + " " + range * 1.0D + " " + range * 1.0D + " " + 0.25D * CNT6 + " " + 
/* 84 */           Math.round(2.0D * CNT6 * range) + " force"); }
/* 85 */      if (!immediatesourceentity.m_9236_().m_5776_())
/* 86 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletSkeletonBulletHitsBlockProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */