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
/*    */ public class ThreefoldAfflictionProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     double x_center = 0.0D;
/* 20 */     double z_center = 0.0D;
/* 21 */     double num1 = 0.0D;
/* 22 */     double x_pos = 0.0D;
/* 23 */     double y_center = 0.0D;
/* 24 */     double y_pos = 0.0D;
/* 25 */     double z_pos = 0.0D;
/* 26 */     double yaw = 0.0D;
/* 27 */     double dis = 0.0D;
/* 28 */     double num2 = 0.0D;
/* 29 */     entity.getPersistentData().m_128347_("select", 39.0D);
/* 30 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/* 31 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D && 
/* 32 */       entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/* 33 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/* 34 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*    */       }
/* 36 */       dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/* 37 */       yaw = 0.0D;
/* 38 */       x_center = entity.getPersistentData().m_128459_("x_pos_doma");
/* 39 */       y_center = entity.getPersistentData().m_128459_("y_pos_doma");
/* 40 */       z_center = entity.getPersistentData().m_128459_("z_pos_doma");
/* 41 */       y_pos = y_center + 2.0D;
/* 42 */       for (int index0 = 0; index0 < 12; index0++) {
/* 43 */         num1 = Math.toRadians(Math.random() * 720.0D);
/* 44 */         for (int index1 = 0; index1 < 32; index1++) {
/* 45 */           num2 = Math.random();
/* 46 */           if (num2 > 0.4D && num2 < 0.8D) {
/* 47 */             num2 *= dis - 3.0D;
/*    */             break;
/*    */           } 
/*    */         } 
/* 51 */         x_pos = x_center + Math.sin(num1) * num2;
/* 52 */         y_pos = y_center + 3.0D;
/* 53 */         z_pos = z_center + Math.cos(num1) * num2;
/* 54 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 55 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_THREEFOLD_AFFLICTION.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 56 */           if (entityinstance != null) {
/* 57 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */             
/* 59 */             Entity _ent = entityinstance;
/* 60 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 61 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 62 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*    */             }
/*    */ 
/*    */             
/* 66 */             _ent = entityinstance;
/* 67 */             _ent.m_146922_((float)(Math.random() * 360.0D));
/* 68 */             _ent.m_146926_((float)((Math.random() - 0.5D) * 70.0D));
/* 69 */             _ent.m_5618_(_ent.m_146908_());
/* 70 */             _ent.m_5616_(_ent.m_146908_());
/* 71 */             _ent.f_19859_ = _ent.m_146908_();
/* 72 */             _ent.f_19860_ = _ent.m_146909_();
/* 73 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 74 */               _entity.f_20884_ = _entity.m_146908_();
/* 75 */               _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */             
/* 78 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 79 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 80 */             _serverLevel.m_7967_(entityinstance);
/*    */           }  }
/*    */       
/*    */       } 
/*    */     } 
/*    */     
/* 86 */     PlayAnimationProcedure.execute(world, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ThreefoldAfflictionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */