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
/*    */ public class BulletFlameBulletHitsBlockProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/* 23 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 25 */     double old_skill = 0.0D;
/* 26 */     double CNT6 = 0.0D;
/* 27 */     double range = 0.0D;
/* 28 */     CNT6 = 1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D;
/* 29 */     range = 1.0D + ReturnEntitySizeProcedure.execute(immediatesourceentity);
/* 30 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 31 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/* 32 */     entity.getPersistentData().m_128347_("BlockDamage", 4.0D * CNT6);
/* 33 */     entity.getPersistentData().m_128347_("BlockRange", 2.0D * range);
/* 34 */     entity.getPersistentData().m_128347_("effect", 3.0D);
/* 35 */     entity.getPersistentData().m_128379_("noParticle", true);
/* 36 */     BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/* 37 */     entity.getPersistentData().m_128347_("Damage", immediatesourceentity.getPersistentData().m_128459_("Damage"));
/* 38 */     entity.getPersistentData().m_128347_("knockback", 0.25D * CNT6);
/* 39 */     entity.getPersistentData().m_128347_("Range", 4.0D * range);
/* 40 */     entity.getPersistentData().m_128347_("effect", 10.0D);
/* 41 */     entity.getPersistentData().m_128379_("attack", false);
/* 42 */     RangeAttackProcedure.execute(world, x, y, z, entity);
/* 43 */     entity.getPersistentData().m_128347_("skill", old_skill);
/* 44 */     if (world.m_6106_().m_5470_().m_46207_(GameRules.f_46132_) && 
/* 45 */       Math.random() < 0.1D && 
/* 46 */       !world.m_8055_(BlockPos.m_274561_(x, y, z)).m_60815_() && 
/* 47 */       world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 48 */       FallingBlockEntity.m_201971_((Level)_level, BlockPos.m_274561_(x, y, z), Blocks.f_50083_.m_49966_()); }
/*    */ 
/*    */ 
/*    */     
/* 52 */     if (world instanceof Level) { Level _level = (Level)world;
/* 53 */       if (!_level.m_5776_()) {
/* 54 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), 1.0F);
/*    */       } else {
/* 56 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), 1.0F, false);
/*    */       }  }
/*    */     
/* 59 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 60 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:explosion ~ ~ ~ " + range * 2.0D + " " + range * 2.0D + " " + range * 2.0D + " " + 0.25D * CNT6 + " " + 
/* 61 */           Math.round(2.0D * CNT6 * range) + " force"); }
/* 62 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 63 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:cloud ~ ~ ~ " + range * 1.0D + " " + range * 1.0D + " " + range * 1.0D + " " + 0.25D * CNT6 + " " + 
/* 64 */           Math.round(4.0D * CNT6 * range) + " force"); }
/* 65 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 66 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:flame ~ ~ ~ " + range * 1.0D + " " + range * 1.0D + " " + range * 1.0D + " " + 0.25D * CNT6 + " " + 
/* 67 */           Math.round(8.0D * CNT6 * range) + " force"); }
/* 68 */      if (!immediatesourceentity.m_9236_().m_5776_())
/* 69 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletFlameBulletHitsBlockProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */