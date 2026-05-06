/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ 
/*    */ public class AINeedleProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 19 */     if (entity == null)
/*    */       return; 
/* 21 */     double CNT6 = 0.0D;
/* 22 */     double y_power = 0.0D;
/* 23 */     double z_power = 0.0D;
/* 24 */     double x_power = 0.0D;
/* 25 */     double x_pos = 0.0D;
/* 26 */     double y_pos = 0.0D;
/* 27 */     double z_pos = 0.0D;
/* 28 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 29 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/* 30 */     if (entity.getPersistentData().m_128459_("cnt1") == 4.0D) {
/* 31 */       entity.getPersistentData().m_128347_("cnt_bullet_hit", 15.0D);
/* 32 */       BulletDomainHit2Procedure.execute(world, entity);
/*    */     } 
/* 34 */     if (entity instanceof net.mcreator.jujutsucraft.entity.HanakoHandEntity && 
/* 35 */       world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 36 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x, y, z, (int)Math.max(entity.m_20205_() * 2.0F, 1.0F), entity.m_20205_() * 0.5D, 0.0D, entity.m_20205_() * 0.5D, 0.0D); }
/*    */     
/* 38 */     if (entity.getPersistentData().m_128459_("cnt1") >= 5.0D) {
/* 39 */       if (entity.getPersistentData().m_128459_("cnt1") == 5.0D) {
/* 40 */         if (entity instanceof net.mcreator.jujutsucraft.entity.NeedleEntity) {
/* 41 */           PlayAnimationEntity2Procedure.execute(entity, "attack");
/*    */         }
/* 43 */         if (entity instanceof net.mcreator.jujutsucraft.entity.HanakoHandEntity) {
/* 44 */           PlayAnimationEntity2Procedure.execute(entity, "attack");
/*    */         }
/* 46 */         if (world instanceof Level) { Level _level = (Level)world;
/* 47 */           if (!_level.m_5776_()) {
/* 48 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.0F);
/*    */           } else {
/* 50 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.0F, false);
/*    */           }  }
/*    */       
/*    */       } 
/* 54 */       if (entity.getPersistentData().m_128459_("cnt1") == 7.0D) {
/* 55 */         x_pos = entity.m_20185_();
/* 56 */         y_pos = entity.m_20186_();
/* 57 */         z_pos = entity.m_20189_();
/* 58 */         x_power = 0.0D;
/* 59 */         y_power = 1.0D;
/* 60 */         z_power = 0.0D;
/* 61 */         for (int index0 = 0; index0 < (int)Math.ceil(entity.m_20206_()); index0++) {
/* 62 */           entity.getPersistentData().m_128347_("Damage", 10.0D * CNT6);
/* 63 */           if (entity instanceof net.mcreator.jujutsucraft.entity.NeedleEntity) {
/* 64 */             entity.getPersistentData().m_128347_("effect", 1.0D);
/* 65 */             entity.getPersistentData().m_128347_("knockback", 0.01D);
/* 66 */             entity.getPersistentData().m_128347_("Range", 2.5D + (entity.m_20205_() * 2.0F));
/* 67 */           } else if (entity instanceof net.mcreator.jujutsucraft.entity.HanakoHandEntity) {
/* 68 */             entity.getPersistentData().m_128347_("effect", 5.0D);
/* 69 */             entity.getPersistentData().m_128347_("knockback", Math.min(Math.max(0.5D * Math.max(CNT6 * CNT6, 1.0D), 0.1D), 1.5D));
/* 70 */             entity.getPersistentData().m_128347_("Range", (4.0F + entity.m_20205_() * 2.0F));
/*    */           } 
/* 72 */           entity.getPersistentData().m_128347_("projectile_type", 1.0D);
/* 73 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 74 */           x_pos += x_power;
/* 75 */           y_pos += y_power;
/* 76 */           z_pos += z_power;
/*    */         } 
/*    */       } 
/* 79 */       if (entity.getPersistentData().m_128459_("cnt1") > 35.0D && 
/* 80 */         !entity.m_9236_().m_5776_()) {
/* 81 */         entity.m_146870_();
/*    */       }
/* 83 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AINeedleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */