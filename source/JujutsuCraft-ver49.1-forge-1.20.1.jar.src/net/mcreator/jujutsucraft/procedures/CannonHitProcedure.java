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
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec2;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class CannonHitProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/* 20 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 22 */     double old_skill = 0.0D;
/* 23 */     double CNT6 = 0.0D;
/* 24 */     double range = 0.0D;
/* 25 */     CNT6 = 1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D;
/* 26 */     range = 1.0D + ReturnEntitySizeProcedure.execute(immediatesourceentity);
/* 27 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 28 */     entity.getPersistentData().m_128347_("skill", immediatesourceentity.getPersistentData().m_128459_("skill"));
/* 29 */     entity.getPersistentData().m_128347_("BlockDamage", 4.5D * CNT6);
/* 30 */     entity.getPersistentData().m_128347_("BlockRange", 3.0D * range);
/* 31 */     entity.getPersistentData().m_128379_("noParticle", true);
/* 32 */     BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/* 33 */     entity.getPersistentData().m_128347_("Damage", immediatesourceentity.getPersistentData().m_128459_("Damage"));
/* 34 */     entity.getPersistentData().m_128347_("knockback", 0.25D * CNT6);
/* 35 */     entity.getPersistentData().m_128347_("Range", 4.0D * range);
/* 36 */     entity.getPersistentData().m_128379_("attack", false);
/* 37 */     RangeAttackProcedure.execute(world, x, y, z, entity);
/* 38 */     entity.getPersistentData().m_128347_("skill", old_skill);
/* 39 */     if (world instanceof Level) { Level _level = (Level)world;
/* 40 */       if (!_level.m_5776_()) {
/* 41 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), 0.8F);
/*    */       } else {
/* 43 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(1.5D * CNT6), 0.8F, false);
/*    */       }  }
/*    */     
/* 46 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 47 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:explosion ~ ~ ~ " + range * 1.0D + " " + range * 1.0D + " " + range * 1.0D + " " + 0.25D * CNT6 + " " + 
/* 48 */           Math.round(10.0D * CNT6 * range) + " force"); }
/* 49 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 50 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:cloud ~ ~ ~ " + range * 1.0D + " " + range * 1.0D + " " + range * 1.0D + " " + 0.5D * CNT6 + " " + 
/* 51 */           Math.round(5.0D * CNT6 * range) + " force"); }
/* 52 */      if (!immediatesourceentity.m_9236_().m_5776_())
/* 53 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CannonHitProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */