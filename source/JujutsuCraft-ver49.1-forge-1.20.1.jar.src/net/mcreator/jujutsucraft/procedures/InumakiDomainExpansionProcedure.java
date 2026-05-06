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
/*    */ public class InumakiDomainExpansionProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     Entity entity_a = null;
/* 20 */     double x_pos = 0.0D;
/* 21 */     double pitch = 0.0D;
/* 22 */     double y_pos = 0.0D;
/* 23 */     double z_pos = 0.0D;
/* 24 */     double yaw = 0.0D;
/* 25 */     double dis = 0.0D;
/* 26 */     dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/* 27 */     entity.getPersistentData().m_128347_("select", 3.0D);
/* 28 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/* 29 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D && 
/* 30 */       entity.getPersistentData().m_128459_("cnt1") > 33.0D && 
/* 31 */       entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/* 32 */       x_pos = entity.getPersistentData().m_128459_("x_pos_doma");
/* 33 */       y_pos = Math.floor(entity.getPersistentData().m_128459_("y_pos_doma"));
/* 34 */       z_pos = entity.getPersistentData().m_128459_("z_pos_doma");
/* 35 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/* 36 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*    */       }
/* 38 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 39 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_DOMAIN_INUMAKI.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 40 */         if (entityinstance != null) {
/* 41 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */           
/* 43 */           Entity _ent = entityinstance;
/* 44 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 45 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 46 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*    */           }
/*    */ 
/*    */           
/* 50 */           _ent = entityinstance;
/* 51 */           _ent.m_146922_(entity.m_146908_());
/* 52 */           _ent.m_146926_(0.0F);
/* 53 */           _ent.m_5618_(_ent.m_146908_());
/* 54 */           _ent.m_5616_(_ent.m_146908_());
/* 55 */           _ent.f_19859_ = _ent.m_146908_();
/* 56 */           _ent.f_19860_ = _ent.m_146909_();
/* 57 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 58 */             _entity.f_20884_ = _entity.m_146908_();
/* 59 */             _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */           
/* 62 */           entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 63 */           entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 64 */           _serverLevel.m_7967_(entityinstance);
/*    */         }  }
/*    */     
/*    */     } 
/*    */ 
/*    */     
/* 70 */     PlayAnimationProcedure.execute(world, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InumakiDomainExpansionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */