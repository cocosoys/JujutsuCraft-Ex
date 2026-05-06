/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class AIMahoragaDogFrogProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 14 */     if (entity == null)
/*    */       return; 
/* 16 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 17 */     if (entity.getPersistentData().m_128459_("cnt1") > 10.0D) {
/*    */       
/* 19 */       Entity _ent = entity;
/* 20 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 21 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 22 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:0b}");
/*    */       }
/*    */     } 
/*    */     
/* 26 */     if (entity.getPersistentData().m_128459_("cnt1") > 100.0D) {
/*    */       
/* 28 */       Entity _ent = entity;
/* 29 */       _ent.m_6021_(x, y - 0.5D, z);
/* 30 */       if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 31 */         _serverPlayer.f_8906_.m_9774_(x, y - 0.5D, z, _ent.m_146908_(), _ent.m_146909_()); }
/*    */       
/* 33 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 34 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x, y, z, 10, 0.25D, 0.5D, 0.25D, 0.0D); }
/* 35 */        if (world.m_8055_(BlockPos.m_274561_(x, y, z)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x, y + 1.0D, z)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x, y + 2.0D, z)).m_60815_()) {
/* 36 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 37 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x, y, z, 20, 0.25D, 0.5D, 0.25D, 0.0D); }
/* 38 */          if (!entity.m_9236_().m_5776_())
/* 39 */           entity.m_146870_(); 
/*    */       } 
/*    */     } 
/* 42 */     if (entity.getPersistentData().m_128459_("cnt1") > 110.0D && 
/* 43 */       !entity.m_9236_().m_5776_())
/* 44 */       entity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMahoragaDogFrogProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */