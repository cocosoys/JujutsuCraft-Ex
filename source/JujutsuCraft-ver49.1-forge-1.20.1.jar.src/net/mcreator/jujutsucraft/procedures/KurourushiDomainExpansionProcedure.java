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
/*    */ public class KurourushiDomainExpansionProcedure {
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
/* 26 */     double dis = 0.0D;
/* 27 */     double num2 = 0.0D;
/* 28 */     dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/* 29 */     x_center = entity.getPersistentData().m_128459_("x_pos_doma");
/* 30 */     y_center = entity.getPersistentData().m_128459_("y_pos_doma");
/* 31 */     z_center = entity.getPersistentData().m_128459_("z_pos_doma");
/* 32 */     entity.getPersistentData().m_128347_("select", 23.0D);
/* 33 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/* 34 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D && 
/* 35 */       entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/* 36 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/* 37 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*    */       }
/* 39 */       for (int index0 = 0; index0 < 16; index0++) {
/* 40 */         num1 = Math.toRadians(Math.random() * 720.0D);
/* 41 */         for (int index1 = 0; index1 < 32; index1++) {
/* 42 */           num2 = Math.random();
/* 43 */           if (num2 > 0.5D) {
/* 44 */             num2 *= dis - 3.0D;
/*    */             break;
/*    */           } 
/*    */         } 
/* 48 */         x_pos = x_center + Math.sin(num1) * num2;
/* 49 */         y_pos = y_center + 1.0D;
/* 50 */         z_pos = z_center + Math.cos(num1) * num2;
/* 51 */         for (int index2 = 0; index2 < 100; index2++) {
/* 52 */           if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 53 */             y_pos++;
/* 54 */           } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/* 55 */             y_pos--;
/* 56 */           } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/* 57 */             y_pos = Math.floor(y_pos);
/*    */             break;
/*    */           } 
/*    */         } 
/* 61 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 62 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_COCKROACH_EGGS.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 63 */           if (entityinstance != null) {
/* 64 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */             
/* 66 */             Entity _ent = entityinstance;
/* 67 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 68 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 69 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*    */             }
/*    */ 
/*    */             
/* 73 */             _ent = entityinstance;
/* 74 */             _ent.m_146922_((float)(Math.random() * 360.0D));
/* 75 */             _ent.m_146926_((float)((Math.random() - 0.5D) * 30.0D));
/* 76 */             _ent.m_5618_(_ent.m_146908_());
/* 77 */             _ent.m_5616_(_ent.m_146908_());
/* 78 */             _ent.f_19859_ = _ent.m_146908_();
/* 79 */             _ent.f_19860_ = _ent.m_146909_();
/* 80 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 81 */               _entity.f_20884_ = _entity.m_146908_();
/* 82 */               _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */             
/* 85 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 86 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 87 */             _serverLevel.m_7967_(entityinstance);
/*    */           }  }
/*    */       
/*    */       } 
/*    */     } 
/*    */     
/* 93 */     PlayAnimationProcedure.execute(world, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KurourushiDomainExpansionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */