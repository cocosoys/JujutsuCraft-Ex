/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.tags.TagKey;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Blocks;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LightningStrike2Procedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  31 */     if (entity == null)
/*     */       return; 
/*  33 */     boolean logic_a = false;
/*  34 */     boolean logic_attack = false;
/*  35 */     BlockState block_a = Blocks.f_50016_.m_49966_();
/*  36 */     double dis = 0.0D;
/*  37 */     double x_pos = 0.0D;
/*  38 */     double y_pos = 0.0D;
/*  39 */     double z_pos = 0.0D;
/*  40 */     double power = 0.0D;
/*  41 */     double x_power = 0.0D;
/*  42 */     double y_power = 0.0D;
/*  43 */     double z_power = 0.0D;
/*  44 */     double x_dis = 0.0D;
/*  45 */     double damage = 0.0D;
/*  46 */     double distance = 0.0D;
/*  47 */     double range = 0.0D;
/*  48 */     double z_dis = 0.0D;
/*  49 */     double yaw = 0.0D;
/*  50 */     double pitch = 0.0D;
/*  51 */     double y_dis = 0.0D;
/*  52 */     double block_num = 0.0D;
/*  53 */     entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  54 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  55 */       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE.get(), entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), 4, entity.m_20205_() * 0.25D, entity
/*  56 */           .m_20206_() * 0.25D, entity.m_20205_() * 0.25D, 1.5D); }
/*  57 */      if (entity.getPersistentData().m_128459_("cnt2") == 1.0D && 
/*  58 */       world instanceof Level) { Level _level = (Level)world;
/*  59 */       if (!_level.m_5776_()) {
/*  60 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */       } else {
/*  62 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */       }  }
/*     */ 
/*     */     
/*  66 */     logic_attack = (entity.getPersistentData().m_128459_("cnt2") > 180.0D);
/*  67 */     if (entity.getPersistentData().m_128459_("cnt2") % 10.0D == 1.0D) {
/*  68 */       range = Math.min(Math.max(entity.getPersistentData().m_128459_("cnt2") * 0.25D, 5.0D), 20.0D);
/*  69 */       block_num = 0.0D;
/*  70 */       x_pos = Math.round(entity.m_20185_() - range);
/*  71 */       for (int index0 = 0; index0 < (int)Math.round(range * 2.0D); index0++) {
/*  72 */         x_dis = Math.pow(x_pos - entity.m_20185_(), 2.0D);
/*  73 */         y_pos = Math.round(entity.m_20186_() + entity.m_20206_() * 0.5D + range);
/*  74 */         for (int index1 = 0; index1 < (int)Math.round(range * 2.0D); index1++) {
/*  75 */           y_dis = Math.pow(y_pos - entity.m_20186_() + entity.m_20206_() * 0.5D, 2.0D);
/*  76 */           z_pos = Math.round(entity.m_20189_() - range);
/*  77 */           for (int index2 = 0; index2 < (int)Math.round(range * 2.0D); index2++) {
/*  78 */             z_dis = Math.pow(z_pos - entity.m_20189_(), 2.0D);
/*  79 */             distance = Math.sqrt(x_dis + y_dis + z_dis);
/*  80 */             if (distance < range) {
/*  81 */               block_a = world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos));
/*  82 */               if (block_a.m_60734_() instanceof net.minecraft.world.level.block.LiquidBlock || block_a.m_60734_() instanceof net.minecraft.world.level.block.SimpleWaterloggedBlock) {
/*  83 */                 block_num++;
/*  84 */                 entity.getPersistentData().m_128347_("Damage", 10.0D);
/*  85 */                 entity.getPersistentData().m_128347_("Range", 1.0D);
/*  86 */                 RangeAttackProcedure.execute(world, x_pos + 0.5D, y_pos + 0.5D, z_pos + 0.5D, entity);
/*     */               } 
/*  88 */               if (world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos))) {
/*  89 */                 if (Math.random() < 0.05D) {
/*  90 */                   block_a = world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos));
/*  91 */                   if ((block_a.m_60734_() instanceof net.minecraft.world.level.block.LiquidBlock || block_a.m_60734_() instanceof net.minecraft.world.level.block.SimpleWaterloggedBlock) && 
/*  92 */                     world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  93 */                     _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos - 1.0D, z_pos, 1, 0.25D, 0.25D, 0.25D, 0.0D); }
/*     */                 
/*     */                 } 
/*  96 */                 if (world.m_204166_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_203656_(TagKey.m_203882_(Registries.f_256952_, new ResourceLocation("minecraft:ocean")))) {
/*  97 */                   entity.getPersistentData().m_128347_("Damage", 6.0D);
/*  98 */                   entity.getPersistentData().m_128347_("Range", 1.0D);
/*  99 */                   entity.getPersistentData().m_128347_("effect", 16.0D);
/* 100 */                   entity.getPersistentData().m_128347_("effectConfirm", 2.0D);
/* 101 */                   entity.getPersistentData().m_128379_("onlyLiving", true);
/* 102 */                   RangeAttackProcedure.execute(world, x_pos + 0.5D, y_pos + 0.5D, z_pos + 0.5D, entity);
/*     */                 } 
/*     */               } 
/*     */             } 
/* 106 */             z_pos = Math.round(z_pos + 1.0D);
/*     */           } 
/* 108 */           y_pos = Math.round(y_pos - 1.0D);
/*     */         } 
/* 110 */         x_pos = Math.round(x_pos + 1.0D);
/*     */       } 
/* 112 */       if (Math.sqrt(block_num) > 15.0D * range / 20.0D) {
/* 113 */         entity.getPersistentData().m_128347_("cnt3", Math.sqrt(Math.sqrt(block_num)));
/* 114 */         if (logic_attack) {
/* 115 */           entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") * 1.5D);
/*     */         }
/*     */       }
/* 118 */       else if (!logic_attack) {
/* 119 */         entity.getPersistentData().m_128347_("BlockRange", 6.0D);
/* 120 */         entity.getPersistentData().m_128347_("BlockDamage", 0.01D);
/* 121 */         entity.getPersistentData().m_128379_("noParticle", true);
/* 122 */         BlockDestroyAllDirectionProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/* 123 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       } 
/*     */     } 
/*     */     
/* 127 */     if (entity instanceof net.minecraft.world.entity.player.Player) {
/*     */ 
/*     */       
/* 130 */       double _setval = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePowerChange - Math.min(Math.max(2.0D, entity.getPersistentData().m_128459_("cnt3")), 12.0D);
/* 131 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.PlayerCursePowerChange = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/* 136 */       if (!logic_attack && 
/* 137 */         ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePower < 20.0D) {
/* 138 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       }
/*     */       
/* 141 */       if (!logic_attack && !entity.getPersistentData().m_128471_("PRESS_Z")) {
/* 142 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       }
/*     */     } 
/* 145 */     if (logic_attack) {
/* 146 */       entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/* 147 */       block_num = entity.getPersistentData().m_128459_("cnt3");
/* 148 */       x_pos = entity.m_20185_();
/* 149 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 150 */       z_pos = entity.m_20189_();
/* 151 */       entity.getPersistentData().m_128347_("Damage", 36.0D + block_num * 1.5D);
/* 152 */       entity.getPersistentData().m_128347_("Range", 36.0D + block_num * 1.5D);
/* 153 */       entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 154 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 155 */       range = Math.max(entity.getPersistentData().m_128459_("Range") * 0.2D, 10.0D);
/* 156 */       if (entity.getPersistentData().m_128459_("cnt4") > 5.0D) {
/* 157 */         range = Math.min(range, 8.0D);
/* 158 */         for (int index3 = 0; index3 < 64; index3++) {
/* 159 */           x_pos += (Math.random() - 0.5D) * range * 2.0D;
/* 160 */           y_pos += (Math.random() - 0.5D) * range * 2.0D;
/* 161 */           z_pos += (Math.random() - 0.5D) * range * 2.0D;
/* 162 */           block_a = world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos));
/* 163 */           if (block_a.m_60734_() instanceof net.minecraft.world.level.block.LiquidBlock || block_a.m_60734_() instanceof net.minecraft.world.level.block.SimpleWaterloggedBlock) {
/*     */             break;
/*     */           }
/*     */         } 
/* 167 */         for (int index4 = 0; index4 < (int)Math.min(entity.getPersistentData().m_128459_("cnt4"), 12.0D); index4++) {
/* 168 */           block_a = world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos));
/* 169 */           if ((!(block_a.m_60734_() instanceof net.minecraft.world.level.block.LiquidBlock) && !(block_a.m_60734_() instanceof net.minecraft.world.level.block.SimpleWaterloggedBlock)) || 
/* 170 */             world.m_46859_(BlockPos.m_274561_(x_pos, y_pos + 1.0D, z_pos))) {
/*     */             break;
/*     */           }
/* 173 */           y_pos++;
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 180 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 181 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, (int)Math.max(Math.min(Math.pow(range, 2.5D), 75.0D), 40.0D), range, range, range, 1.0D); }
/* 182 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 183 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, (int)Math.max(Math.min(Math.pow(range, 2.5D), 50.0D), 25.0D), range, range, range, 0.5D); }
/* 184 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 185 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_WATER.get(), x_pos, y_pos, z_pos, (int)Math.max(Math.min(Math.pow(range, 2.5D), 150.0D), 75.0D), range, range, range, 1.0D); }
/* 186 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 187 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_WATER_2.get(), x_pos, y_pos, z_pos, (int)Math.max(Math.min(Math.pow(range, 2.5D), 75.0D), 40.0D), range, range, range, 1.0D); }
/* 188 */        if (world instanceof Level) { Level _level = (Level)world;
/* 189 */         if (!_level.m_5776_()) {
/* 190 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 5.0F, 0.5F);
/*     */         } else {
/* 192 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 5.0F, 0.5F, false);
/*     */         }  }
/*     */       
/* 195 */       if (world instanceof Level) { Level _level = (Level)world;
/* 196 */         if (!_level.m_5776_()) {
/* 197 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 5.0F, 0.75F);
/*     */         } else {
/* 199 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 5.0F, 0.75F, false);
/*     */         }  }
/*     */       
/* 202 */       if (world instanceof Level) { Level _level = (Level)world;
/* 203 */         if (!_level.m_5776_()) {
/* 204 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 5.0F, 1.0F);
/*     */         } else {
/* 206 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 5.0F, 1.0F, false);
/*     */         }  }
/*     */       
/* 209 */       range = Math.min(range, 8.0D);
/* 210 */       block_a = world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos));
/* 211 */       if (!(block_a.m_60734_() instanceof net.minecraft.world.level.block.LiquidBlock) && !(block_a.m_60734_() instanceof net.minecraft.world.level.block.SimpleWaterloggedBlock)) {
/* 212 */         for (int index5 = 0; index5 < 64; index5++) {
/* 213 */           x_pos += (Math.random() - 0.5D) * range * 2.0D;
/* 214 */           y_pos += (Math.random() - 0.5D) * range * 2.0D;
/* 215 */           z_pos += (Math.random() - 0.5D) * range * 2.0D;
/* 216 */           block_a = world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos));
/* 217 */           if (block_a.m_60734_() instanceof net.minecraft.world.level.block.LiquidBlock || block_a.m_60734_() instanceof net.minecraft.world.level.block.SimpleWaterloggedBlock) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */       }
/* 222 */       entity.getPersistentData().m_128347_("BlockRange", 8.0D);
/* 223 */       entity.getPersistentData().m_128347_("BlockDamage", 2.0D);
/* 224 */       entity.getPersistentData().m_128379_("noParticle", true);
/* 225 */       BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */     } 
/* 227 */     if (entity.getPersistentData().m_128459_("cnt2") > 210.0D) {
/* 228 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 229 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), 400, (entity instanceof net.mcreator.jujutsucraft.entity.KashimoHajimeEntity) ? 1 : 0, false, false));  }
/* 230 */        entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LightningStrike2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */