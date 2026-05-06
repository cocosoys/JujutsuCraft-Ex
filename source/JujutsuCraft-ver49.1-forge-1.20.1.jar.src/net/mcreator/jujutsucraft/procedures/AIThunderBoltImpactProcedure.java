/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec2;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class AIThunderBoltImpactProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 21 */     if (entity == null)
/*    */       return; 
/* 23 */     boolean logic_attack = false;
/* 24 */     boolean type = false;
/* 25 */     double x_pos = 0.0D;
/* 26 */     double y_pos = 0.0D;
/* 27 */     double z_pos = 0.0D;
/* 28 */     double rad = 0.0D;
/* 29 */     double tsuki7_mode = 0.0D;
/* 30 */     double range = 0.0D;
/* 31 */     double cnt1_local = 0.0D;
/* 32 */     double rad_now = 0.0D;
/* 33 */     double dis = 0.0D;
/* 34 */     double cnt2 = 0.0D;
/* 35 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 36 */     entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 37 */     if (entity.getPersistentData().m_128459_("cnt1") < 10.0D) {
/* 38 */       x_pos = x;
/* 39 */       y_pos = y;
/* 40 */       z_pos = z;
/* 41 */       if (entity.getPersistentData().m_128459_("cnt1") < 3.0D && 
/* 42 */         world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 43 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123747_, x_pos, y_pos, z_pos, 50, 5.0D, 5.0D, 5.0D, 1.0D); }
/*    */     
/*    */     } else {
/* 46 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/* 47 */       if (entity.getPersistentData().m_128459_("cnt2") < 15.0D) {
/* 48 */         x_pos = x;
/* 49 */         y_pos = y;
/* 50 */         z_pos = z;
/* 51 */         entity.getPersistentData().m_128347_("skill", 705.0D);
/* 52 */         entity.getPersistentData().m_128347_("Damage", 15.0D);
/* 53 */         entity.getPersistentData().m_128347_("Range", 8.0D);
/* 54 */         entity.getPersistentData().m_128347_("knockback", 0.25D);
/* 55 */         entity.getPersistentData().m_128347_("effect", 9.0D);
/* 56 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 57 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 58 */           _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_thunder_purple ~ ~ ~ 0 0 0 2 50 force"); }
/*    */         
/* 60 */         if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/* 61 */           entity.getPersistentData().m_128347_("BlockRange", 10.0D);
/* 62 */           entity.getPersistentData().m_128347_("BlockDamage", 0.25D);
/* 63 */           entity.getPersistentData().m_128379_("noParticle", true);
/* 64 */           BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 65 */           if (world instanceof Level) { Level _level = (Level)world;
/* 66 */             if (!_level.m_5776_()) {
/* 67 */               _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */             } else {
/* 69 */               _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */             }  }
/*    */           
/* 72 */           if (world instanceof Level) { Level _level = (Level)world;
/* 73 */             if (!_level.m_5776_()) {
/* 74 */               _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.thunder")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */             } else {
/* 76 */               _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.thunder")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */             }  }
/*    */           
/* 79 */           if (world instanceof Level) { Level _level = (Level)world;
/* 80 */             if (!_level.m_5776_()) {
/* 81 */               _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.impact")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */             } else {
/* 83 */               _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.impact")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */             }  }
/*    */         
/*    */         } 
/*    */       } 
/* 88 */       if (entity.getPersistentData().m_128459_("cnt2") > 30.0D && 
/* 89 */         !entity.m_9236_().m_5776_())
/* 90 */         entity.m_146870_(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIThunderBoltImpactProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */