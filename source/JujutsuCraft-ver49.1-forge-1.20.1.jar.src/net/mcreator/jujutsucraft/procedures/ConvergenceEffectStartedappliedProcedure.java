/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ConvergenceEffectStartedappliedProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 28 */     if (entity == null)
/*    */       return; 
/* 30 */     double x_pos = 0.0D;
/* 31 */     double y_pos = 0.0D;
/* 32 */     double z_pos = 0.0D;
/* 33 */     double yaw = 0.0D;
/* 34 */     double pitch = 0.0D;
/* 35 */     double num1 = 0.0D;
/* 36 */     double num2 = 0.0D;
/* 37 */     double num_blood = 0.0D;
/* 38 */     num1 = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique;
/* 39 */     num2 = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2;
/* 40 */     if ((entity instanceof net.minecraft.world.entity.player.Player) ? (num1 == 10.0D || num2 == 10.0D || num1 == 803.0D || num2 == 803.0D) : (entity instanceof net.mcreator.jujutsucraft.entity.ChosoEntity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade015Entity)) {
/* 41 */       yaw = entity.m_146908_();
/* 42 */       pitch = entity.m_146909_();
/* 43 */       x_pos = entity.m_20185_() + Math.cos(Math.toRadians(yaw + 90.0D)) * Math.cos(Math.toRadians(pitch)) * (1.0F + entity.m_20205_());
/* 44 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D + Math.sin(Math.toRadians(pitch)) * -1.0D * (1.0F + entity.m_20205_());
/* 45 */       z_pos = entity.m_20189_() + Math.sin(Math.toRadians(yaw + 90.0D)) * Math.cos(Math.toRadians(pitch)) * (1.0F + entity.m_20205_());
/*    */       
/* 47 */       Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 48 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(32.0D), e -> true);
/* 49 */       for (Entity entityiterator : _entfound) {
/* 50 */         if (entityiterator instanceof net.mcreator.jujutsucraft.entity.BloodBallEntity && 
/* 51 */           entityiterator.getPersistentData().m_128461_("OWNER_UUID").equals(entity.m_20149_())) {
/* 52 */           num_blood++;
/* 53 */           if (num_blood > 3.0D && 
/* 54 */             !entityiterator.m_9236_().m_5776_()) {
/* 55 */             entityiterator.m_146870_();
/*    */           }
/*    */         } 
/*    */       } 
/*    */ 
/*    */       
/* 61 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 62 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.BLOOD_BALL.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 63 */         if (entityinstance != null) {
/* 64 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 65 */           SetRangedAmmoProcedure.execute(entity, entityinstance);
/* 66 */           if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance; if (!_entity.m_9236_().m_5776_())
/* 67 */               _entity.m_7292_(new MobEffectInstance(MobEffects.f_19606_, 2147483647, 3, false, false));  }
/* 68 */            entityinstance.getPersistentData().m_128379_("death_painting", (num1 == 10.0D || num2 == 10.0D || num1 == 803.0D || num2 == 803.0D || entity.getPersistentData().m_128471_("CursedSpirit") || entity
/* 69 */               .m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("jujutsucraft:death_painting")))));
/* 70 */           _serverLevel.m_7967_(entityinstance);
/*    */         }  }
/*    */ 
/*    */       
/* 74 */       Entity _ent = entity;
/* 75 */       _ent.m_146922_((float)yaw);
/* 76 */       _ent.m_146926_((float)pitch);
/* 77 */       _ent.m_5618_(_ent.m_146908_());
/* 78 */       _ent.m_5616_(_ent.m_146908_());
/* 79 */       _ent.f_19859_ = _ent.m_146908_();
/* 80 */       _ent.f_19860_ = _ent.m_146909_();
/* 81 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 82 */         _entity.f_20884_ = _entity.m_146908_();
/* 83 */         _entity.f_20886_ = _entity.m_146908_(); }
/*    */     
/*    */     } 
/*    */     
/* 87 */     if (entity instanceof net.minecraft.world.entity.player.Player) {
/*    */       
/* 89 */       boolean _setval = true;
/* 90 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.noChangeTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/* 95 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ConvergenceEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */