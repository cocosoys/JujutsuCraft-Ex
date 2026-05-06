/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class KechizuPoizonProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     double dis = 0.0D;
/* 20 */     double x_pos = 0.0D;
/* 21 */     double y_pos = 0.0D;
/* 22 */     double z_pos = 0.0D;
/* 23 */     double y_power = 0.0D;
/* 24 */     double z_power = 0.0D;
/* 25 */     double x_power = 0.0D;
/* 26 */     double range = 0.0D;
/* 27 */     double distance = 0.0D;
/* 28 */     double pitch = 0.0D;
/* 29 */     double yaw = 0.0D;
/* 30 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 31 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D && 
/* 32 */       entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 33 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 10, false, false));  }
/*    */     
/* 35 */     if (entity.getPersistentData().m_128459_("cnt1") > 5.0D) {
/* 36 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/* 37 */       if (entity.getPersistentData().m_128459_("cnt2") == 1.0D && 
/* 38 */         world instanceof Level) { Level _level = (Level)world;
/* 39 */         if (!_level.m_5776_()) {
/* 40 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.75F, 0.75F);
/*    */         } else {
/* 42 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.75F, 0.75F, false);
/*    */         }  }
/*    */ 
/*    */       
/* 46 */       range = ReturnEntitySizeProcedure.execute(entity);
/* 47 */       yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 48 */       pitch = Math.toRadians(entity.m_146909_());
/* 49 */       distance = 0.75D * range;
/* 50 */       x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/* 51 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * distance;
/* 52 */       z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/* 53 */       x_power = (entity.m_20154_()).f_82479_;
/* 54 */       y_power = (entity.m_20154_()).f_82480_;
/* 55 */       z_power = (entity.m_20154_()).f_82481_;
/* 56 */       entity.getPersistentData().m_128347_("Damage", 12.0D);
/* 57 */       entity.getPersistentData().m_128347_("Range", 6.0D * range);
/* 58 */       entity.getPersistentData().m_128347_("knockback", 0.2D);
/* 59 */       entity.getPersistentData().m_128347_("effect", 11.0D);
/* 60 */       RangeAttackProcedure.execute(world, x_pos + x_power * 2.0D * range, y_pos + y_power * 2.0D * range, z_pos + z_power * 2.0D * range, entity);
/* 61 */       ParticleGeneratorProcedure.execute(world, range * 0.1D, 12.0D * range, 30.0D, 2.0D, x_pos, x_pos + x_power, y_pos, y_pos + y_power, z_pos, z_pos + z_power, "jujutsucraft:particle_blood_red");
/*    */     } 
/* 63 */     if (entity.getPersistentData().m_128459_("cnt1") > 15.0D)
/* 64 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KechizuPoizonProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */