/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AvoidanceProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  22 */     if (entity == null)
/*     */       return; 
/*  24 */     boolean logic_a = false;
/*  25 */     double x_pos = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double z_pos = 0.0D;
/*  28 */     double dis = 0.0D;
/*  29 */     double yaw = 0.0D;
/*  30 */     double pitch = 0.0D;
/*  31 */     double distance = 0.0D;
/*  32 */     double y_power = 0.0D;
/*  33 */     double z_power = 0.0D;
/*  34 */     double x_power = 0.0D;
/*  35 */     double range = 0.0D;
/*  36 */     double CNT6 = 0.0D;
/*  37 */     double degree = 0.0D;
/*  38 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  39 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  40 */     if (entity.getPersistentData().m_128459_("cnt1") > 10.0D) {
/*  41 */       if (entity.getPersistentData().m_128459_("cnt2") > 0.0D) {
/*  42 */         entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */       }
/*  44 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     } else {
/*  46 */       if (entity.getPersistentData().m_128459_("cnt2") == 0.0D && 
/*  47 */         entity.m_20096_()) {
/*  48 */         entity.getPersistentData().m_128347_("cnt1", 3.0D);
/*  49 */         entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  50 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  51 */         if (entity instanceof LivingEntity) { LivingEntity _livingEntity11 = (LivingEntity)entity; if (_livingEntity11.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  52 */             _livingEntity11.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-20.0D);  }
/*  53 */          if (entity instanceof LivingEntity) { LivingEntity _livingEntity12 = (LivingEntity)entity; if (_livingEntity12.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  54 */             _livingEntity12.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(0.0D);  }
/*  55 */          if (!entity.getPersistentData().m_128471_("PRESS_A") && entity.getPersistentData().m_128471_("PRESS_D"))
/*  56 */         { if (entity instanceof LivingEntity) { LivingEntity _livingEntity15 = (LivingEntity)entity; if (_livingEntity15.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  57 */               _livingEntity15.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(1.0D);  }  }
/*  58 */         else if (entity.getPersistentData().m_128471_("PRESS_A") && !entity.getPersistentData().m_128471_("PRESS_D") && 
/*  59 */           entity instanceof LivingEntity) { LivingEntity _livingEntity18 = (LivingEntity)entity; if (_livingEntity18.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  60 */             _livingEntity18.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(2.0D);  }
/*     */         
/*  62 */         if (entity.getPersistentData().m_128471_("PRESS_W")) {
/*  63 */           degree = Math.toRadians(0.0D);
/*  64 */           if (!entity.getPersistentData().m_128471_("PRESS_A") && entity.getPersistentData().m_128471_("PRESS_D"))
/*  65 */           { degree += Math.toRadians(45.0D); }
/*  66 */           else if (entity.getPersistentData().m_128471_("PRESS_A") && !entity.getPersistentData().m_128471_("PRESS_D"))
/*  67 */           { degree -= Math.toRadians(45.0D); }
/*     */           
/*  69 */           else if (entity instanceof LivingEntity) { LivingEntity _livingEntity24 = (LivingEntity)entity; if (_livingEntity24.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  70 */               _livingEntity24.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(3.0D);  }
/*     */         
/*  72 */         } else if (entity.getPersistentData().m_128471_("PRESS_S")) {
/*  73 */           degree = Math.toRadians(180.0D);
/*  74 */           if (!entity.getPersistentData().m_128471_("PRESS_A") && entity.getPersistentData().m_128471_("PRESS_D")) {
/*  75 */             degree -= Math.toRadians(45.0D);
/*  76 */           } else if (entity.getPersistentData().m_128471_("PRESS_A") && !entity.getPersistentData().m_128471_("PRESS_D")) {
/*  77 */             degree += Math.toRadians(45.0D);
/*     */           } else {
/*  79 */             entity.getPersistentData().m_128347_("cnt3", 1.0D);
/*  80 */             if (entity instanceof LivingEntity) { LivingEntity _livingEntity31 = (LivingEntity)entity; if (_livingEntity31.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  81 */                 _livingEntity31.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(0.0D);  }
/*     */           
/*     */           } 
/*  84 */         } else if (!entity.getPersistentData().m_128471_("PRESS_A") && entity.getPersistentData().m_128471_("PRESS_D")) {
/*  85 */           degree += Math.toRadians(90.0D);
/*  86 */         } else if (entity.getPersistentData().m_128471_("PRESS_A") && !entity.getPersistentData().m_128471_("PRESS_D")) {
/*  87 */           degree -= Math.toRadians(90.0D);
/*     */         } else {
/*  89 */           degree = Math.toRadians(180.0D);
/*     */         } 
/*     */         
/*  92 */         yaw += degree;
/*  93 */         PlayAnimationProcedure.execute(world, entity);
/*  94 */         pitch = Math.toRadians(0.0D);
/*  95 */         distance = 999.0D;
/*  96 */         x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/*  97 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.9D + Math.sin(pitch) * -1.0D * distance;
/*  98 */         z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/*  99 */         GetPowerForwardProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 100 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 101 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (int)(10.0D * range), range * 0.25D, 0.1D, range * 0.25D, 0.5D); }
/*     */       
/*     */       } 
/* 104 */       if (entity.getPersistentData().m_128459_("cnt2") > 0.0D) {
/* 105 */         if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/* 106 */           if (world instanceof Level) { Level _level = (Level)world;
/* 107 */             if (!_level.m_5776_()) {
/* 108 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, 2.0F, 0.6F);
/*     */             } else {
/* 110 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, 2.0F, 0.6F, false);
/*     */             }  }
/*     */         
/* 113 */         } else if (entity.getPersistentData().m_128459_("cnt2") >= 7.0D) {
/* 114 */           if (entity.getPersistentData().m_128459_("cnt3") == 0.0D)
/* 115 */           { if (world instanceof Level) { Level _level = (Level)world;
/* 116 */               if (!_level.m_5776_()) {
/* 117 */                 _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.gravel.step")), SoundSource.NEUTRAL, 2.0F, 0.6F);
/*     */               } else {
/* 119 */                 _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.gravel.step")), SoundSource.NEUTRAL, 2.0F, 0.6F, false);
/*     */               }
/*     */                }
/*     */              }
/* 123 */           else if (world instanceof Level) { Level _level = (Level)world;
/* 124 */             if (!_level.m_5776_()) {
/* 125 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.stone.step")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */             } else {
/* 127 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.stone.step")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */             }  }
/*     */         
/*     */         } 
/*     */         
/* 132 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 133 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (int)(1.0D * range), range * 0.1D, 0.1D, range * 0.1D, 0.2D); }
/* 134 */          if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 135 */             _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.HIGH_SPEED.get(), 5, 0, false, false));  }
/* 136 */          x_power = entity.getPersistentData().m_128459_("x_power") * 0.75D;
/* 137 */         y_power = entity.getPersistentData().m_128459_("y_power") * 0.75D;
/* 138 */         z_power = entity.getPersistentData().m_128459_("z_power") * 0.75D;
/* 139 */         if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/* 140 */           EntityVectorProcedure.execute(entity, x_power, y_power, z_power);
/*     */         } else {
/* 142 */           entity.m_20256_(new Vec3(x_power, y_power, z_power));
/*     */         } 
/* 144 */         StepBlockProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity, x_power, y_power, z_power);
/* 145 */         dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 146 */         if (dis != 0.0D) {
/* 147 */           x_power /= dis;
/* 148 */           y_power /= dis;
/* 149 */           z_power /= dis;
/*     */         } 
/* 151 */         x_pos = entity.m_20185_();
/* 152 */         y_pos = entity.m_20186_();
/* 153 */         z_pos = entity.m_20189_();
/* 154 */         entity.getPersistentData().m_128347_("cnt6", -1.0D);
/* 155 */         for (int index0 = 0; index0 < (int)Math.max(dis, 1.0D); index0++) {
/*     */           
/* 157 */           entity.getPersistentData().m_128347_("Damage", 9.0D);
/* 158 */           entity.getPersistentData().m_128347_("Range", 4.0D * range);
/* 159 */           entity.getPersistentData().m_128347_("knockback", 0.75D);
/* 160 */           entity.getPersistentData().m_128347_("effect", 5.0D);
/* 161 */           entity.getPersistentData().m_128379_("attack", true);
/* 162 */           RangeAttackProcedure.execute(world, x_pos, y_pos + entity.m_20206_() * 0.5D, z_pos, entity);
/*     */           
/* 164 */           x_pos += x_power;
/* 165 */           y_pos += y_power;
/* 166 */           z_pos += z_power;
/*     */         } 
/* 168 */         entity.getPersistentData().m_128379_("attack", true);
/* 169 */         entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AvoidanceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */