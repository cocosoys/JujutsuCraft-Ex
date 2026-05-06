/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AttackBiteProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  23 */     if (entity == null)
/*     */       return; 
/*  25 */     boolean rotate = false;
/*  26 */     double x_pos = 0.0D;
/*  27 */     double y_pos = 0.0D;
/*  28 */     double z_pos = 0.0D;
/*  29 */     double HP = 0.0D;
/*  30 */     double yaw = 0.0D;
/*  31 */     double pitch = 0.0D;
/*  32 */     double level_jump = 0.0D;
/*  33 */     double level = 0.0D;
/*  34 */     double level_speed = 0.0D;
/*  35 */     double x_power = 0.0D;
/*  36 */     double y_power = 0.0D;
/*  37 */     double z_power = 0.0D;
/*  38 */     double dis = 0.0D;
/*  39 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  40 */     entity.getPersistentData().m_128347_("cnt_target", 1.0D);
/*  41 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  42 */       if (OnGroundProcedure.execute(world, entity)) {
/*  43 */         world.m_46796_(2001, BlockPos.m_274561_(x, y - 1.0D, z), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x, y - 1.0D, z))));
/*  44 */         entity.getPersistentData().m_128347_("cnt1", 0.0D);
/*  45 */         entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  46 */         Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  47 */           Mob mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  48 */           Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  49 */           mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*  50 */           RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */         } 
/*  52 */         entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/*  53 */         entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/*  54 */         entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/*  55 */         GetPowerFixProcedure.execute(entity);
/*  56 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  57 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 5, 9, false, false));  }
/*  58 */          if (world instanceof Level) { Level _level = (Level)world;
/*  59 */           if (!_level.m_5776_()) {
/*  60 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.zombie.break_wooden_door")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/*  62 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.zombie.break_wooden_door")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */         
/*  65 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  66 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, 10, 0.2D, 0.0D, 0.2D, 0.5D); }
/*     */       
/*  68 */       } else if (entity.getPersistentData().m_128459_("cnt1") > 200.0D) {
/*  69 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       } 
/*     */     } else {
/*     */       
/*  73 */       if (entity.getPersistentData().m_128459_("cnt1") >= 5.0D) {
/*  74 */         if (entity.getPersistentData().m_128459_("cnt1") < 10.0D) {
/*  75 */           if (entity.getPersistentData().m_128459_("cnt1") == 5.0D) {
/*  76 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  77 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, 20, 0.2D, 0.0D, 0.2D, 0.5D); }
/*  78 */              if (world instanceof Level) { Level _level = (Level)world;
/*  79 */               if (!_level.m_5776_()) {
/*  80 */                 _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 0.5F, 0.5F);
/*     */               } else {
/*  82 */                 _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 0.5F, 0.5F, false);
/*     */               }  }
/*     */           
/*     */           } else {
/*  86 */             RotateEntityProcedure.execute(entity
/*  87 */                 .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() + entity
/*  88 */                 .m_20184_().m_7096_() * 16.0D, entity
/*  89 */                 .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() + entity
/*  90 */                 .m_20184_().m_7098_() * 16.0D, entity
/*  91 */                 .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() + entity
/*  92 */                 .m_20184_().m_7094_() * 16.0D, entity);
/*     */           } 
/*     */           
/*  95 */           if (entity.m_20096_()) {
/*  96 */             entity.m_20256_(new Vec3(entity
/*  97 */                   .getPersistentData().m_128459_("x_power") * 0.75D, Math.min(Math.max(entity.getPersistentData().m_128459_("y_power") * 0.75D, 0.5D), 1.5D), entity.getPersistentData().m_128459_("z_power") * 0.75D));
/*     */           } else {
/*  99 */             entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 0.75D, Math.min(entity.getPersistentData().m_128459_("y_power") * 0.75D, 1.5D), entity.getPersistentData().m_128459_("z_power") * 0.75D));
/*     */           }
/*     */         
/* 102 */         } else if (entity.m_20096_()) {
/* 103 */           entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 0.5D, entity.m_20184_().m_7098_(), entity.getPersistentData().m_128459_("z_power") * 0.5D));
/*     */         } 
/*     */         
/* 106 */         x_pos = entity.getPersistentData().m_128459_("old_x");
/* 107 */         y_pos = entity.getPersistentData().m_128459_("old_y");
/* 108 */         z_pos = entity.getPersistentData().m_128459_("old_z");
/* 109 */         x_power = x_pos - x;
/* 110 */         y_power = y_pos - y;
/* 111 */         z_power = z_pos - z;
/* 112 */         dis = Math.sqrt(Math.pow(x_power, 2.0D) + Math.pow(y_power, 2.0D) + Math.pow(z_power, 2.0D));
/* 113 */         if (dis > 0.0D) {
/* 114 */           x_power /= dis;
/* 115 */           y_power /= dis;
/* 116 */           z_power /= dis;
/* 117 */           entity.getPersistentData().m_128347_("cnt_target", 10.0D);
/* 118 */           for (int index0 = 0; index0 < (int)Math.round(dis); index0++) {
/* 119 */             entity.getPersistentData().m_128347_("Damage", 14.0D);
/* 120 */             entity.getPersistentData().m_128347_("Range", (3.0F + entity.m_20206_()));
/* 121 */             entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 122 */             entity.getPersistentData().m_128379_("attack", true);
/* 123 */             RangeAttackProcedure.execute(world, x_pos, y_pos + entity.m_20206_() * 0.5D, z_pos, entity);
/* 124 */             x_pos += x_power * 1.0D;
/* 125 */             y_pos += y_power * 1.0D;
/* 126 */             z_pos += z_power * 1.0D;
/*     */           } 
/* 128 */           entity.getPersistentData().m_128347_("cnt_target", 1.0D);
/*     */         } 
/* 130 */         entity.getPersistentData().m_128347_("old_x", x);
/* 131 */         entity.getPersistentData().m_128347_("old_y", y);
/* 132 */         entity.getPersistentData().m_128347_("old_z", z);
/* 133 */         if (entity.getPersistentData().m_128459_("cnt1") > 40.0D || (entity.getPersistentData().m_128459_("cnt1") > 25.0D && entity.m_20096_())) {
/* 134 */           entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */         }
/*     */       } 
/* 137 */       entity.getPersistentData().m_128379_("attack", true);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackBiteProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */