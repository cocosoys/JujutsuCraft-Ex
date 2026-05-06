/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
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
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class MeimeiDomainExpansionProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 18 */     if (entity == null)
/*    */       return; 
/* 20 */     double num1 = 0.0D;
/* 21 */     double x_pos = 0.0D;
/* 22 */     double y_pos = 0.0D;
/* 23 */     double z_pos = 0.0D;
/* 24 */     double dis = 0.0D;
/* 25 */     double num2 = 0.0D;
/* 26 */     dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/* 27 */     entity.getPersistentData().m_128347_("select", 11.0D);
/* 28 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/* 29 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D && 
/* 30 */       entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/* 31 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/* 32 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*    */       }
/* 34 */       for (int index0 = 0; index0 < 12; index0++) {
/* 35 */         num1 = Math.toRadians(Math.random() * 720.0D);
/* 36 */         for (int index1 = 0; index1 < 32; index1++) {
/* 37 */           num2 = Math.random();
/* 38 */           if (num2 > 0.5D) {
/* 39 */             num2 *= dis - 4.0D;
/*    */             break;
/*    */           } 
/*    */         } 
/* 43 */         x_pos = entity.getPersistentData().m_128459_("x_pos_doma") + Math.sin(num1) * num2;
/* 44 */         y_pos = entity.getPersistentData().m_128459_("y_pos_doma") + 1.0D;
/* 45 */         z_pos = entity.getPersistentData().m_128459_("z_pos_doma") + Math.cos(num1) * num2;
/* 46 */         for (int index2 = 0; index2 < 16; index2++) {
/* 47 */           if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 48 */             y_pos++;
/* 49 */           } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/* 50 */             y_pos--;
/* 51 */           } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/* 52 */             y_pos = Math.floor(y_pos);
/*    */             break;
/*    */           } 
/*    */         } 
/* 56 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 57 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_TREE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 58 */           if (entityinstance != null) {
/* 59 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */             
/* 61 */             Entity _ent = entityinstance;
/* 62 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 63 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 64 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*    */             }
/*    */ 
/*    */             
/* 68 */             _ent = entityinstance;
/* 69 */             _ent.m_146922_((float)(Math.random() * 360.0D));
/* 70 */             _ent.m_146926_((float)((Math.random() - 0.5D) * 30.0D));
/* 71 */             _ent.m_5618_(_ent.m_146908_());
/* 72 */             _ent.m_5616_(_ent.m_146908_());
/* 73 */             _ent.f_19859_ = _ent.m_146908_();
/* 74 */             _ent.f_19860_ = _ent.m_146909_();
/* 75 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 76 */               _entity.f_20884_ = _entity.m_146908_();
/* 77 */               _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */             
/* 80 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 81 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 82 */             if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity23 = (LivingEntity)entityinstance; if (_livingEntity23.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 83 */                 _livingEntity23.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(2.0D + Math.random());  }
/* 84 */              _serverLevel.m_7967_(entityinstance);
/*    */           }  }
/*    */       
/*    */       } 
/*    */     } 
/*    */     
/* 90 */     PlayAnimationProcedure.execute(world, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MeimeiDomainExpansionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */