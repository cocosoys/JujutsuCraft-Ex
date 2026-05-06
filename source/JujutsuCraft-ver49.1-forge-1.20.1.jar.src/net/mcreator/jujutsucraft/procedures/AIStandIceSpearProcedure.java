/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class AIStandIceSpearProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     double x_pos = 0.0D;
/* 20 */     double y_pos = 0.0D;
/* 21 */     double z_pos = 0.0D;
/* 22 */     double speed = 0.0D;
/* 23 */     if (entity.getPersistentData().m_128459_("move") == 1.0D) {
/* 24 */       AIStandIceSpear2Procedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 26 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 27 */       if (entity.m_20096_()) {
/* 28 */         entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 29 */         entity.getPersistentData().m_128347_("cnt4", 0.0D);
/* 30 */         if (entity.getPersistentData().m_128459_("cnt3") > 20.0D) {
/*    */           
/* 32 */           Entity _ent = entity;
/* 33 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 34 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 35 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*    */           }
/*    */         } 
/*    */         
/* 39 */         entity.m_20256_(new Vec3(0.0D, entity.m_20184_().m_7098_(), 0.0D));
/* 40 */         if (entity.getPersistentData().m_128459_("cnt2") > 10.0D) {
/* 41 */           if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 42 */               _level.m_254849_(null, x, y, z, 0.0F, Level.ExplosionInteraction.NONE);  }
/* 43 */            if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 44 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123815_, x, y, z, 8, 0.2D, 0.2D, 0.2D, 0.2D); }
/* 45 */            if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 46 */             _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_ICE.get(), x, y, z, 4, 0.2D, 0.2D, 0.2D, 0.2D); }
/* 47 */            entity.getPersistentData().m_128347_("Damage", 20.0D);
/* 48 */           entity.getPersistentData().m_128347_("Range", 5.0D * ReturnEntitySizeProcedure.execute(entity));
/* 49 */           entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 50 */           entity.getPersistentData().m_128347_("effect", 14.0D);
/* 51 */           RangeAttackProcedure.execute(world, x, y, z, entity);
/* 52 */           entity.getPersistentData().m_128347_("BlockRange", 2.0D);
/* 53 */           entity.getPersistentData().m_128347_("BlockDamage", 4.0D);
/* 54 */           BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/*    */         } 
/* 56 */         entity.getPersistentData().m_128347_("cnt2", 0.0D);
/*    */       } else {
/* 58 */         entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/* 59 */         entity.getPersistentData().m_128347_("cnt3", 0.0D);
/* 60 */         entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/* 61 */         if (entity.getPersistentData().m_128459_("cnt4") > 100.0D) {
/*    */           
/* 63 */           Entity _ent = entity;
/* 64 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 65 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 66 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*    */           }
/*    */         } 
/*    */         
/* 70 */         if (entity.getPersistentData().m_128459_("cnt2") > 10.0D) {
/* 71 */           BulletDomainHit2Procedure.execute(world, entity);
/* 72 */           entity.getPersistentData().m_128347_("Damage", 20.0D);
/* 73 */           entity.getPersistentData().m_128347_("Range", 5.0D * ReturnEntitySizeProcedure.execute(entity));
/* 74 */           entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 75 */           entity.getPersistentData().m_128347_("effect", 14.0D);
/* 76 */           RangeAttackProcedure.execute(world, x, entity.m_20186_() + entity.m_20206_() * 0.5D, z, entity);
/*    */         } 
/*    */       } 
/* 79 */       if (entity.getPersistentData().m_128459_("cnt1") > 200.0D) {
/*    */         
/* 81 */         Entity _ent = entity;
/* 82 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 83 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 84 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s"); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIStandIceSpearProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */