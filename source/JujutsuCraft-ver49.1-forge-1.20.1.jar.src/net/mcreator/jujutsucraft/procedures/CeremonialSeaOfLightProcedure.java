/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CeremonialSeaOfLightProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 19 */     if (entity == null)
/*    */       return; 
/* 21 */     double x_center = 0.0D;
/* 22 */     double z_center = 0.0D;
/* 23 */     double num1 = 0.0D;
/* 24 */     double x_pos = 0.0D;
/* 25 */     double y_center = 0.0D;
/* 26 */     double y_pos = 0.0D;
/* 27 */     double z_pos = 0.0D;
/* 28 */     double num3 = 0.0D;
/* 29 */     double yaw = 0.0D;
/* 30 */     double dis = 0.0D;
/* 31 */     double num2 = 0.0D;
/* 32 */     entity.getPersistentData().m_128347_("select", 14.0D);
/* 33 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/* 34 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D) {
/* 35 */       dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/* 36 */       x_center = entity.getPersistentData().m_128459_("x_pos_doma");
/* 37 */       y_center = entity.getPersistentData().m_128459_("y_pos_doma");
/* 38 */       z_center = entity.getPersistentData().m_128459_("z_pos_doma");
/* 39 */       y_pos = y_center;
/* 40 */       if (entity.getPersistentData().m_128459_("cnt1") <= (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius) {
/* 41 */         num1 = Math.toRadians(Math.random() * 720.0D);
/* 42 */         num2 = entity.getPersistentData().m_128459_("cnt1") / 2.0D;
/* 43 */         num3 = Math.toRadians(8.0D);
/* 44 */         for (int index0 = 0; index0 < 90; index0++) {
/* 45 */           x_pos = x_center + Math.sin(num1) * num2;
/* 46 */           z_pos = z_center + Math.cos(num1) * num2;
/* 47 */           if (Math.random() < 0.25D && 
/* 48 */             world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 49 */             _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_FLOWER.get(), x_pos, y_pos, z_pos, 1, 0.25D, Math.max(num2 / 10.0D, 0.25D), 0.25D, 0.05D); }
/*    */           
/* 51 */           num1 += Math.random() * num3;
/*    */         } 
/*    */       } 
/* 54 */       if (entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/* 55 */         for (int index1 = 0; index1 < 8; index1++) {
/* 56 */           x_pos = x_center + Math.cos(Math.toRadians(yaw)) * (dis - 6.0D);
/* 57 */           z_pos = z_center + Math.sin(Math.toRadians(yaw)) * (dis - 6.0D);
/* 58 */           if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 59 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_TREE_HANAMI.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 60 */             if (entityinstance != null) {
/* 61 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */               
/* 63 */               Entity _ent = entityinstance;
/* 64 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 65 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 66 */                       .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*    */               }
/*    */ 
/*    */               
/* 70 */               _ent = entityinstance;
/* 71 */               _ent.m_146922_((float)(Math.random() * 360.0D));
/* 72 */               _ent.m_146926_(0.0F);
/* 73 */               _ent.m_5618_(_ent.m_146908_());
/* 74 */               _ent.m_5616_(_ent.m_146908_());
/* 75 */               _ent.f_19859_ = _ent.m_146908_();
/* 76 */               _ent.f_19860_ = _ent.m_146909_();
/* 77 */               if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 78 */                 _entity.f_20884_ = _entity.m_146908_();
/* 79 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */               
/* 82 */               entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 83 */               entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 84 */               _serverLevel.m_7967_(entityinstance);
/*    */             }  }
/*    */           
/* 87 */           yaw += 45.0D;
/*    */         } 
/*    */       }
/*    */     } 
/* 91 */     PlayAnimationProcedure.execute(world, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CeremonialSeaOfLightProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */