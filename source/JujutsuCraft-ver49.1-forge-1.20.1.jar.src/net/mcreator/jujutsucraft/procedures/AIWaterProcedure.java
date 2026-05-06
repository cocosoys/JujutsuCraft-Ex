/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.entity.EntityWaterEntity;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.Holder;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.HitResult;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIWaterProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  25 */     if (entity == null)
/*     */       return; 
/*  27 */     boolean logic_b = false;
/*  28 */     boolean logic_a = false;
/*  29 */     Entity entity_a = null;
/*  30 */     double range = 0.0D;
/*  31 */     double rnd = 0.0D;
/*  32 */     double x_pos = 0.0D;
/*  33 */     double z_pos = 0.0D;
/*  34 */     double speed = 0.0D;
/*  35 */     double yaw = 0.0D;
/*  36 */     double y_power = 0.0D;
/*  37 */     double z_power = 0.0D;
/*  38 */     double size = 0.0D;
/*  39 */     double x_power = 0.0D;
/*  40 */     double y_pos = 0.0D;
/*  41 */     double pitch = 0.0D;
/*  42 */     if (entity.getPersistentData().m_128459_("skill") == 1016.0D)
/*  43 */     { if (entity instanceof EntityWaterEntity) { EntityWaterEntity _datEntSetI = (EntityWaterEntity)entity;
/*  44 */         _datEntSetI.m_20088_().m_135381_(EntityWaterEntity.DATA_type, Integer.valueOf(1)); }  }
/*  45 */     else if (entity.getPersistentData().m_128459_("skill") == 409.0D)
/*  46 */     { if (entity instanceof EntityWaterEntity) { EntityWaterEntity _datEntSetI = (EntityWaterEntity)entity;
/*  47 */         _datEntSetI.m_20088_().m_135381_(EntityWaterEntity.DATA_type, Integer.valueOf(2)); }
/*     */        }
/*  49 */     else if (entity instanceof EntityWaterEntity) { EntityWaterEntity _datEntSetI = (EntityWaterEntity)entity;
/*  50 */       _datEntSetI.m_20088_().m_135381_(EntityWaterEntity.DATA_type, Integer.valueOf(0)); }
/*     */     
/*  52 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  53 */     x_pos = entity.m_20185_();
/*  54 */     y_pos = entity.m_20186_() + (entity.m_20206_() * 0.0F);
/*  55 */     z_pos = entity.m_20189_();
/*  56 */     x_power = entity.m_20184_().m_7096_();
/*  57 */     y_power = entity.m_20184_().m_7098_();
/*  58 */     z_power = entity.m_20184_().m_7094_();
/*  59 */     speed = Math.max(Math.min(Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power), 2.0D), -2.0D);
/*  60 */     EntityWaterEntity _datEntI = (EntityWaterEntity)entity; if (((entity instanceof EntityWaterEntity) ? ((Integer)_datEntI.m_20088_().m_135370_(EntityWaterEntity.DATA_type)).intValue() : 0) == 2)
/*  61 */     { ParticleGeneratorProcedure.execute(world, range * 2.0D, 1.0D * range, 25.0D, 2.0D * speed, x_pos, x_pos + x_power, y_pos, y_pos + y_power, z_pos, z_pos + z_power, "jujutsucraft:particle_magma"); }
/*  62 */     else { EntityWaterEntity entityWaterEntity = (EntityWaterEntity)entity; if (((entity instanceof EntityWaterEntity) ? ((Integer)entityWaterEntity.m_20088_().m_135370_(EntityWaterEntity.DATA_type)).intValue() : false) == true) {
/*  63 */         ParticleGeneratorProcedure.execute(world, range * 2.0D, 2.0D * range, 25.0D, 0.5D * speed, x_pos, x_pos + x_power, y_pos, y_pos + y_power, z_pos, z_pos + z_power, "jujutsucraft:particle_blood_2");
/*  64 */         if (entity.m_20071_() && 
/*  65 */           !entity.m_9236_().m_5776_()) {
/*  66 */           entity.m_146870_();
/*     */         }
/*     */       } else {
/*  69 */         ParticleGeneratorProcedure.execute(world, range * 2.0D, 2.0D * range, 25.0D, 0.5D * speed, x_pos, x_pos + x_power, y_pos, y_pos + y_power, z_pos, z_pos + z_power, "jujutsucraft:particle_water_2");
/*  70 */         ParticleGeneratorProcedure.execute(world, range * 2.0D, 2.0D * range, 25.0D, 0.5D * speed, x_pos, x_pos + x_power, y_pos, y_pos + y_power, z_pos, z_pos + z_power, "jujutsucraft:particle_water");
/*     */       }  }
/*  72 */      if (entity.m_6084_()) {
/*  73 */       size = ReturnEntitySizeProcedure.execute(entity);
/*  74 */       entity.getPersistentData().m_128347_("cnt_x", entity.getPersistentData().m_128459_("cnt_x") + 1.0D);
/*  75 */       entity.getPersistentData().m_128347_("cnt_x2", entity.getPersistentData().m_128459_("cnt_x2") + 1.0D);
/*  76 */       _datEntI = (EntityWaterEntity)entity; if (((entity instanceof EntityWaterEntity) ? ((Integer)_datEntI.m_20088_().m_135370_(EntityWaterEntity.DATA_type)).intValue() : 0) == 2) {
/*  77 */         entity.getPersistentData().m_128347_("Damage", 9.0D);
/*  78 */         entity.getPersistentData().m_128347_("Range", 5.0D + size);
/*  79 */         entity.getPersistentData().m_128347_("effect", 10.0D);
/*  80 */         entity.getPersistentData().m_128347_("knockback", 0.5D);
/*  81 */         RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + (entity.m_20206_() / 2.0F), entity.m_20189_(), entity);
/*     */       } else {
/*  83 */         entity.getPersistentData().m_128347_("Damage", 7.0D);
/*  84 */         entity.getPersistentData().m_128347_("Range", 5.0D + size);
/*  85 */         EntityWaterEntity entityWaterEntity = (EntityWaterEntity)entity; entity.getPersistentData().m_128347_("effect", ((((entity instanceof EntityWaterEntity) ? ((Integer)entityWaterEntity.m_20088_().m_135370_(EntityWaterEntity.DATA_type)).intValue() : false) == true) ? 11 : false));
/*  86 */         entity.getPersistentData().m_128347_("knockback", 0.5D);
/*  87 */         RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + (entity.m_20206_() / 2.0F), entity.m_20189_(), entity);
/*     */       } 
/*  89 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  90 */         entity.m_20096_()) {
/*  91 */         x_power = entity.m_20185_() + entity.m_20184_().m_7096_() * 16.0D;
/*  92 */         y_power = entity.m_20186_() + (entity.m_20206_() / 2.0F) + entity.m_20184_().m_7098_() * 16.0D;
/*  93 */         z_power = entity.m_20189_() + entity.m_20184_().m_7094_() * 16.0D;
/*  94 */         RotateEntityProcedure.execute(x_power, y_power, z_power, entity);
/*  95 */         logic_b = false;
/*  96 */         if (entity.getPersistentData().m_128459_("cnt_x2") > 10.0D) {
/*  97 */           entity.getPersistentData().m_128347_("cnt_x2", Math.random() * 5.0D);
/*  98 */           _datEntI = (EntityWaterEntity)entity; if (((entity instanceof EntityWaterEntity) ? ((Integer)_datEntI.m_20088_().m_135370_(EntityWaterEntity.DATA_type)).intValue() : 0) == 2)
/*  99 */           { if (world instanceof Level) { Level _level = (Level)world;
/* 100 */               if (!_level.m_5776_()) {
/* 101 */                 _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.lava.ambient")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */               } else {
/* 103 */                 _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.lava.ambient")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */               }  }
/*     */             
/* 106 */             if (Math.random() < 0.1D) {
/* 107 */               if (world instanceof Level) { Level _level = (Level)world;
/* 108 */                 if (!_level.m_5776_()) {
/* 109 */                   _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.lava.pop")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */                 } else {
/* 111 */                   _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.lava.pop")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */                 }  }
/*     */               
/* 114 */               entity.getPersistentData().m_128347_("BlockRange", 3.0D);
/* 115 */               entity.getPersistentData().m_128347_("BlockDamage", 2.0D);
/* 116 */               entity.getPersistentData().m_128379_("noParticle", true);
/* 117 */               EntityWaterEntity entityWaterEntity = (EntityWaterEntity)entity; if (((entity instanceof EntityWaterEntity) ? ((Integer)entityWaterEntity.m_20088_().m_135370_(EntityWaterEntity.DATA_type)).intValue() : 0) == 2) {
/* 118 */                 entity.getPersistentData().m_128347_("effect", 3.0D);
/*     */               }
/* 120 */               BlockDestroyAllDirectionProcedure.execute(world, x, y, z, entity);
/*     */             }
/*     */              }
/* 123 */           else if (world instanceof Level) { Level _level = (Level)world;
/* 124 */             if (!_level.m_5776_()) {
/* 125 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.water.ambient")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */             } else {
/* 127 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.water.ambient")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */             }  }
/*     */ 
/*     */           
/* 131 */           _datEntI = (EntityWaterEntity)entity; if (((entity instanceof EntityWaterEntity) ? ((Integer)_datEntI.m_20088_().m_135370_(EntityWaterEntity.DATA_type)).intValue() : false) && 
/* 132 */             entity.getPersistentData().m_128459_("friend_num") != 0.0D && 
/* 133 */             LogicOwnerExistProcedure.execute(world, entity)) {
/* 134 */             entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 135 */             if (entity.getPersistentData().m_128459_("friend_num") == entity_a.getPersistentData().m_128459_("friend_num")) {
/* 136 */               logic_b = true;
/* 137 */               entity.getPersistentData().m_128347_("x_pos", entity_a
/* 138 */                   .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a))
/* 139 */                   .m_82425_().m_123341_());
/* 140 */               entity.getPersistentData().m_128347_("y_pos", entity_a
/* 141 */                   .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a))
/* 142 */                   .m_82425_().m_123342_());
/* 143 */               entity.getPersistentData().m_128347_("z_pos", entity_a
/* 144 */                   .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a))
/* 145 */                   .m_82425_().m_123343_());
/* 146 */               GetPowerForwardProcedure.execute(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos"), entity.getPersistentData().m_128459_("z_pos"), entity);
/* 147 */               RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos"), entity.getPersistentData().m_128459_("z_pos"), entity);
/* 148 */               entity.m_20256_(new Vec3(entity
/* 149 */                     .getPersistentData().m_128459_("x_power") * 0.5D, entity.getPersistentData().m_128459_("y_power") * 0.75D + 0.25D, entity.getPersistentData().m_128459_("z_power") * 0.5D));
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 155 */         if (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(2.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_6662_() == HitResult.Type.BLOCK) {
/* 156 */           yaw = entity.m_146908_();
/* 157 */           pitch = 0.0D;
/* 158 */           rnd = 10.0D;
/* 159 */           logic_a = false;
/* 160 */           for (int index0 = 0; index0 < 8; index0++) {
/* 161 */             for (int index1 = 0; index1 < 32; index1++) {
/*     */               
/* 163 */               Entity _ent = entity;
/* 164 */               _ent.m_146922_((float)(yaw + (Math.random() - 0.5D) * rnd));
/* 165 */               _ent.m_146926_((float)(pitch + (Math.random() - 0.5D) * rnd));
/* 166 */               _ent.m_5618_(_ent.m_146908_());
/* 167 */               _ent.m_5616_(_ent.m_146908_());
/* 168 */               _ent.f_19859_ = _ent.m_146908_();
/* 169 */               _ent.f_19860_ = _ent.m_146909_();
/* 170 */               if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 171 */                 _entity.f_20884_ = _entity.m_146908_();
/* 172 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/* 175 */               if (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(2.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
/* 176 */                 .m_6662_() != HitResult.Type.BLOCK) {
/* 177 */                 logic_a = true;
/*     */                 break;
/*     */               } 
/*     */             } 
/* 181 */             if (logic_a) {
/*     */               break;
/*     */             }
/* 184 */             rnd += 10.0D;
/*     */           } 
/* 186 */           entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/* 187 */           entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/* 188 */           entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/*     */         } 
/* 190 */         if (logic_a || !logic_b) {
/* 191 */           entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 0.75D, entity.getPersistentData().m_128459_("y_power") * 0.75D, entity.getPersistentData().m_128459_("z_power") * 0.75D));
/*     */         }
/*     */       } 
/*     */       
/* 195 */       _datEntI = (EntityWaterEntity)entity; if ((entity instanceof EntityWaterEntity) ? ((Integer)_datEntI.m_20088_().m_135370_(EntityWaterEntity.DATA_type)).intValue() : false) {
/* 196 */         BulletDomainHit2Procedure.execute(world, entity);
/*     */       }
/* 198 */       if (entity.getPersistentData().m_128459_("cnt_x") > 80.0D) {
/* 199 */         entity.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268433_)), 9999.0F);
/*     */       }
/*     */     } else {
/* 202 */       _datEntI = (EntityWaterEntity)entity; if (((entity instanceof EntityWaterEntity) ? ((Integer)_datEntI.m_20088_().m_135370_(EntityWaterEntity.DATA_type)).intValue() : 0) == 2) {
/* 203 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 204 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123744_, x, y, z, 5, 0.2D, 0.2D, 0.2D, 0.05D); }
/* 205 */          if (world instanceof Level) { Level _level = (Level)world;
/* 206 */           if (!_level.m_5776_()) {
/* 207 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.extinguish")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/* 209 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.extinguish")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */       
/*     */       } else {
/* 213 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 214 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, 5, 0.2D, 0.2D, 0.2D, 0.05D); }
/* 215 */          if (world instanceof Level) { Level _level = (Level)world;
/* 216 */           if (!_level.m_5776_()) {
/* 217 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash.high_speed")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/* 219 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash.high_speed")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */       
/*     */       } 
/* 223 */       if (!entity.m_9236_().m_5776_())
/* 224 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIWaterProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */