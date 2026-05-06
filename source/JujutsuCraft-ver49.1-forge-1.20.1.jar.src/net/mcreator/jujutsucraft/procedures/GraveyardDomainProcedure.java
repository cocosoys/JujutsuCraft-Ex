/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class GraveyardDomainProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     double x_center = 0.0D;
/*  27 */     double z_center = 0.0D;
/*  28 */     double num1 = 0.0D;
/*  29 */     double x_pos = 0.0D;
/*  30 */     double y_center = 0.0D;
/*  31 */     double y_pos = 0.0D;
/*  32 */     double z_pos = 0.0D;
/*  33 */     double num3 = 0.0D;
/*  34 */     double dis = 0.0D;
/*  35 */     double num2 = 0.0D;
/*  36 */     dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  37 */     x_center = entity.getPersistentData().m_128459_("x_pos_doma");
/*  38 */     y_center = entity.getPersistentData().m_128459_("y_pos_doma");
/*  39 */     z_center = entity.getPersistentData().m_128459_("z_pos_doma");
/*  40 */     entity.getPersistentData().m_128347_("select", 25.0D);
/*  41 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  42 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D) {
/*  43 */       if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  44 */         if (world instanceof Level) { Level _level = (Level)world;
/*  45 */           if (!_level.m_5776_()) {
/*  46 */             _level.m_5594_(null, BlockPos.m_274561_(x_center, y_center, z_center), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:slow_motion_end")), SoundSource.NEUTRAL, 2.0F, 0.5F);
/*     */           } else {
/*  48 */             _level.m_7785_(x_center, y_center, z_center, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:slow_motion_end")), SoundSource.NEUTRAL, 2.0F, 0.5F, false);
/*     */           }  }
/*     */         
/*  51 */         if (world instanceof Level) { Level _level = (Level)world;
/*  52 */           if (!_level.m_5776_()) {
/*  53 */             _level.m_5594_(null, BlockPos.m_274561_(x_center, y_center, z_center), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:piano_horror")), SoundSource.NEUTRAL, 2.0F, 0.5F);
/*     */           } else {
/*  55 */             _level.m_7785_(x_center, y_center, z_center, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:piano_horror")), SoundSource.NEUTRAL, 2.0F, 0.5F, false);
/*     */           }  }
/*     */       
/*     */       } 
/*  59 */       if (entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  60 */         if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  61 */           entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */         }
/*  63 */         for (int index0 = 0; index0 < 24; index0++) {
/*  64 */           num3++;
/*  65 */           num1 = Math.toRadians(Math.random() * 720.0D);
/*  66 */           for (int index1 = 0; index1 < 32; index1++) {
/*  67 */             num2 = Math.random();
/*  68 */             if (num2 > 0.5D) {
/*  69 */               num2 *= dis - 3.0D;
/*     */               break;
/*     */             } 
/*     */           } 
/*  73 */           x_pos = x_center + Math.sin(num1) * num2;
/*  74 */           y_pos = y_center + 1.0D;
/*  75 */           z_pos = z_center + Math.cos(num1) * num2;
/*  76 */           for (int index2 = 0; index2 < 16; index2++) {
/*  77 */             if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/*  78 */               y_pos++;
/*  79 */             } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/*  80 */               y_pos--;
/*  81 */             } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/*  82 */               y_pos = Math.floor(y_pos);
/*     */               break;
/*     */             } 
/*     */           } 
/*  86 */           if (num3 < 16.0D)
/*  87 */           { if (Math.random() < 0.5D)
/*  88 */             { if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  89 */                 Entity entityinstance = ((EntityType)JujutsucraftModEntities.GRAVESTONE_1.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  90 */                 if (entityinstance != null) {
/*  91 */                   entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */                   
/*  93 */                   Entity _ent = entityinstance;
/*  94 */                   if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  95 */                     _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/*  96 */                           (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */                   }
/*     */ 
/*     */ 
/*     */                   
/* 101 */                   _ent = entityinstance;
/* 102 */                   _ent.m_146922_((float)(Math.random() * 360.0D));
/* 103 */                   _ent.m_146926_((float)((Math.random() - 0.5D) * 30.0D));
/* 104 */                   _ent.m_5618_(_ent.m_146908_());
/* 105 */                   _ent.m_5616_(_ent.m_146908_());
/* 106 */                   _ent.f_19859_ = _ent.m_146908_();
/* 107 */                   _ent.f_19860_ = _ent.m_146909_();
/* 108 */                   if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 109 */                     _entity.f_20884_ = _entity.m_146908_();
/* 110 */                     _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */                   
/* 113 */                   entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 114 */                   entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 115 */                   _serverLevel.m_7967_(entityinstance);
/*     */                 }
/*     */                  }
/*     */                }
/* 119 */             else if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 120 */               Entity entityinstance = ((EntityType)JujutsucraftModEntities.GRAVESTONE_2.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 121 */               if (entityinstance != null) {
/* 122 */                 entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */                 
/* 124 */                 Entity _ent = entityinstance;
/* 125 */                 if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 126 */                   _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/* 127 */                         (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */                 }
/*     */ 
/*     */ 
/*     */                 
/* 132 */                 _ent = entityinstance;
/* 133 */                 _ent.m_146922_((float)(Math.random() * 360.0D));
/* 134 */                 _ent.m_146926_((float)((Math.random() - 0.5D) * 30.0D));
/* 135 */                 _ent.m_5618_(_ent.m_146908_());
/* 136 */                 _ent.m_5616_(_ent.m_146908_());
/* 137 */                 _ent.f_19859_ = _ent.m_146908_();
/* 138 */                 _ent.f_19860_ = _ent.m_146909_();
/* 139 */                 if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 140 */                   _entity.f_20884_ = _entity.m_146908_();
/* 141 */                   _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */                 
/* 144 */                 entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 145 */                 entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 146 */                 _serverLevel.m_7967_(entityinstance);
/*     */               }
/*     */                }
/*     */             
/*     */              }
/* 151 */           else if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 152 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_TREE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 153 */             if (entityinstance != null) {
/* 154 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */               
/* 156 */               Entity _ent = entityinstance;
/* 157 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 158 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/* 159 */                       (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */               }
/*     */ 
/*     */ 
/*     */               
/* 164 */               _ent = entityinstance;
/* 165 */               _ent.m_146922_((float)(Math.random() * 360.0D));
/* 166 */               _ent.m_146926_((float)((Math.random() - 0.5D) * 30.0D));
/* 167 */               _ent.m_5618_(_ent.m_146908_());
/* 168 */               _ent.m_5616_(_ent.m_146908_());
/* 169 */               _ent.f_19859_ = _ent.m_146908_();
/* 170 */               _ent.f_19860_ = _ent.m_146909_();
/* 171 */               if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 172 */                 _entity.f_20884_ = _entity.m_146908_();
/* 173 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/* 176 */               entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 177 */               entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 178 */               if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity48 = (LivingEntity)entityinstance; if (_livingEntity48.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 179 */                   _livingEntity48.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(2.0D);  }
/* 180 */                _serverLevel.m_7967_(entityinstance);
/*     */             }  }
/*     */         
/*     */         } 
/*     */       } 
/*     */       
/* 186 */       num1 = Math.toRadians(Math.random() * 360.0D);
/* 187 */       num2 = entity.getPersistentData().m_128459_("cnt1") * 0.5D;
/* 188 */       num3 = Math.toRadians(4.0D);
/* 189 */       for (int index3 = 0; index3 < 90; index3++) {
/* 190 */         x_pos = x_center + Math.sin(num1) * num2;
/* 191 */         y_pos = y_center;
/* 192 */         z_pos = z_center + Math.cos(num1) * num2;
/* 193 */         if (Math.random() < 0.5D && 
/* 194 */           world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 195 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x_pos, y_pos, z_pos, 1, 0.25D, Math.max(num2 / 10.0D, 0.25D), 0.25D, 0.0D); }
/*     */         
/* 197 */         if (Math.random() < 0.5D && 
/* 198 */           world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 199 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x_pos, y_pos, z_pos, 1, 0.25D, Math.max(num2 / 10.0D, 0.25D), 0.25D, 0.0D); }
/*     */         
/* 201 */         num1 += num3;
/*     */       } 
/*     */     } 
/* 204 */     PlayAnimationProcedure.execute(world, entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GraveyardDomainProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */