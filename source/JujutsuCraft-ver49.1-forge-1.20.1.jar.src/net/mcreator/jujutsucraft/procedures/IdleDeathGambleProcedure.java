/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class IdleDeathGambleProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     double x_center = 0.0D;
/* 20 */     double z_center = 0.0D;
/* 21 */     double x_pos = 0.0D;
/* 22 */     double y_center = 0.0D;
/* 23 */     double y_pos = 0.0D;
/* 24 */     double z_pos = 0.0D;
/* 25 */     double yaw = 0.0D;
/* 26 */     double dis = 0.0D;
/* 27 */     entity.getPersistentData().m_128347_("Reserve", 0.0D);
/* 28 */     entity.getPersistentData().m_128347_("select", 29.0D);
/* 29 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/* 30 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/* 31 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/* 32 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*    */       }
/* 34 */       dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/* 35 */       yaw = 0.0D;
/* 36 */       x_center = entity.getPersistentData().m_128459_("x_pos_doma");
/* 37 */       y_center = entity.getPersistentData().m_128459_("y_pos_doma");
/* 38 */       z_center = entity.getPersistentData().m_128459_("z_pos_doma");
/* 39 */       y_pos = y_center;
/* 40 */       for (int index0 = 0; index0 < 12; index0++) {
/* 41 */         x_pos = x_center + Math.cos(Math.toRadians(yaw)) * (dis - 12.0D);
/* 42 */         z_pos = z_center + Math.sin(Math.toRadians(yaw)) * (dis - 12.0D);
/* 43 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 44 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.TICKET_GATE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 45 */           if (entityinstance != null) {
/* 46 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */             
/* 48 */             Entity _ent = entityinstance;
/* 49 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 50 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 51 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {Invulnerable:1b,NoAI:1b}");
/*    */             }
/*    */ 
/*    */             
/* 55 */             _ent = entityinstance;
/* 56 */             _ent.m_146922_((float)(yaw + 90.0D));
/* 57 */             _ent.m_146926_(0.0F);
/* 58 */             _ent.m_5618_(_ent.m_146908_());
/* 59 */             _ent.m_5616_(_ent.m_146908_());
/* 60 */             _ent.f_19859_ = _ent.m_146908_();
/* 61 */             _ent.f_19860_ = _ent.m_146909_();
/* 62 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 63 */               _entity.f_20884_ = _entity.m_146908_();
/* 64 */               _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */             
/* 67 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 68 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 69 */             _serverLevel.m_7967_(entityinstance);
/*    */           }  }
/*    */         
/* 72 */         yaw += 30.0D;
/*    */       } 
/*    */     } 
/* 75 */     PlayAnimationProcedure.execute(world, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\IdleDeathGambleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */