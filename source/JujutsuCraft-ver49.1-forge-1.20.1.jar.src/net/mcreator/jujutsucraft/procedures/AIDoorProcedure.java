/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraft.world.level.block.Blocks;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class AIDoorProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 20 */     if (entity == null)
/*    */       return; 
/* 22 */     boolean logic_a = false;
/* 23 */     double z_pos = 0.0D;
/* 24 */     double y_pos = 0.0D;
/* 25 */     double x_pos = 0.0D;
/* 26 */     double loop_num = 0.0D;
/* 27 */     double x_power = 0.0D;
/* 28 */     double y_power = 0.0D;
/* 29 */     double z_power = 0.0D;
/* 30 */     double speed = 0.0D;
/* 31 */     double entity_size = 0.0D;
/* 32 */     Entity owner_uuid = null;
/* 33 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 34 */     if (!entity.m_6084_() || entity.getPersistentData().m_128459_("cnt1") > 100.0D) {
/* 35 */       x_pos = entity.m_20185_();
/* 36 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 37 */       z_pos = entity.m_20189_();
/* 38 */       world.m_46796_(2001, BlockPos.m_274561_(x_pos, y_pos, z_pos), Block.m_49956_(Blocks.f_220836_.m_49966_()));
/* 39 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 40 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x_pos, y_pos, z_pos, 30, 0.5D, 1.0D, 0.5D, 0.0D); }
/* 41 */        if (world instanceof Level) { Level _level = (Level)world;
/* 42 */         if (!_level.m_5776_()) {
/* 43 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 1.0F, 0.5F);
/*    */         } else {
/* 45 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 1.0F, 0.5F, false);
/*    */         }  }
/*    */       
/* 48 */       HanakoSpawnCursedSpiritProcedure.execute(world, entity);
/*    */       
/* 50 */       Entity _ent = entity;
/* 51 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 52 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 53 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*    */       }
/*    */       
/* 56 */       if (!entity.m_9236_().m_5776_())
/* 57 */         entity.m_146870_(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIDoorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */