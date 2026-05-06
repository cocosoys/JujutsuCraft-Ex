/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.ClipContext;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class TechniqueMucusProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 20 */     if (entity == null)
/*    */       return; 
/* 22 */     double dis = 0.0D;
/* 23 */     double x_pos = 0.0D;
/* 24 */     double y_pos = 0.0D;
/* 25 */     double z_pos = 0.0D;
/* 26 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 27 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D && 
/* 28 */       entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 29 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 10, false, false));  }
/*    */     
/* 31 */     if (entity.getPersistentData().m_128459_("cnt1") > 5.0D) {
/* 32 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/* 33 */       if (entity.getPersistentData().m_128459_("cnt2") == 1.0D && 
/* 34 */         world instanceof Level) { Level _level = (Level)world;
/* 35 */         if (!_level.m_5776_()) {
/* 36 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.75F, 0.75F);
/*    */         } else {
/* 38 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.75F, 0.75F, false);
/*    */         }  }
/*    */ 
/*    */       
/* 42 */       dis = Math.min(entity.getPersistentData().m_128459_("cnt2") * 0.75D, 8.0D);
/* 43 */       x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/* 44 */       y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/* 45 */       z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/* 46 */       entity.getPersistentData().m_128347_("Damage", 12.0D);
/* 47 */       entity.getPersistentData().m_128347_("Range", 6.0D);
/* 48 */       entity.getPersistentData().m_128347_("knockback", 0.2D);
/* 49 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 50 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 51 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123763_, x_pos, y_pos, z_pos, 20, Math.min((dis + 1.0D) * 0.2D, 0.75D), Math.min((dis + 1.0D) * 0.2D, 0.75D), Math.min((dis + 1.0D) * 0.2D, 0.75D), 0.05D); }
/*    */     
/* 53 */     }  if (entity.getPersistentData().m_128459_("cnt1") > 15.0D)
/* 54 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueMucusProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */