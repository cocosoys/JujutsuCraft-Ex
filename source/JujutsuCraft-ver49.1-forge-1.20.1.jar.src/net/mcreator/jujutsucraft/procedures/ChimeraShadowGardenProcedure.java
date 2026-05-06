/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class ChimeraShadowGardenProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     double pitch_s = 0.0D;
/*  30 */     double yaw_s = 0.0D;
/*  31 */     double x_pos = 0.0D;
/*  32 */     double pitch = 0.0D;
/*  33 */     double y_pos = 0.0D;
/*  34 */     double z_pos = 0.0D;
/*  35 */     double yaw = 0.0D;
/*  36 */     double dis = 0.0D;
/*  37 */     if (entity.getPersistentData().m_128459_("cnt5") == 0.0D) {
/*  38 */       if (entity instanceof net.mcreator.jujutsucraft.entity.FushiguroMegumiEntity || entity instanceof net.mcreator.jujutsucraft.entity.FushiguroMegumiShibuyaEntity) {
/*  39 */         if (entity.m_20096_()) {
/*  40 */           entity.getPersistentData().m_128347_("cnt5", 1.0D);
/*     */         }
/*     */       } else {
/*  43 */         entity.getPersistentData().m_128347_("cnt5", 1.0D);
/*     */       } 
/*     */     }
/*  46 */     if (entity.getPersistentData().m_128459_("cnt5") > 0.0D) {
/*  47 */       entity.getPersistentData().m_128347_("select", 6.0D);
/*  48 */       DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  49 */       if (entity.getPersistentData().m_128459_("cnt1") > 0.0D) {
/*  50 */         if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  51 */           if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  52 */             _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  53 */            if (world instanceof Level) { Level _level = (Level)world;
/*  54 */             if (!_level.m_5776_()) {
/*  55 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 4.0F, 0.8F);
/*     */             } else {
/*  57 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 4.0F, 0.8F, false);
/*     */             }  }
/*     */         
/*     */         } 
/*  61 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  62 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x, y, z, 40, 3.0D, 0.0D, 3.0D, 0.05D); }
/*  63 */          entity.m_20256_(new Vec3(0.0D, Math.min(entity.m_20184_().m_7098_(), 0.0D), 0.0D));
/*  64 */         if (entity.getPersistentData().m_128459_("cnt1") > 33.0D && 
/*  65 */           entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  66 */           dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  67 */           if (world instanceof Level) { Level _level = (Level)world;
/*  68 */             if (!_level.m_5776_()) {
/*  69 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_portal.spawn")), SoundSource.NEUTRAL, 4.0F, 0.8F);
/*     */             } else {
/*  71 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_portal.spawn")), SoundSource.NEUTRAL, 4.0F, 0.8F, false);
/*     */             }  }
/*     */           
/*  74 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  75 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x, y, z, 40, 3.0D, 0.0D, 3.0D, 0.25D); }
/*  76 */            yaw_s = entity.m_146908_();
/*  77 */           pitch_s = entity.m_146909_();
/*  78 */           RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos_doma"), entity.getPersistentData().m_128459_("y_pos_doma"), entity.getPersistentData().m_128459_("z_pos_doma"), entity);
/*     */           
/*  80 */           Entity _ent = entity;
/*  81 */           _ent.m_146922_(entity.m_146908_());
/*  82 */           _ent.m_146926_(0.0F);
/*  83 */           _ent.m_5618_(_ent.m_146908_());
/*  84 */           _ent.m_5616_(_ent.m_146908_());
/*  85 */           _ent.f_19859_ = _ent.m_146908_();
/*  86 */           _ent.f_19860_ = _ent.m_146909_();
/*  87 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  88 */             _entity.f_20884_ = _entity.m_146908_();
/*  89 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/*  92 */           yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  93 */           pitch = Math.toRadians(entity.m_146909_());
/*  94 */           x_pos = entity.getPersistentData().m_128459_("x_pos_doma") - Math.cos(yaw) * Math.cos(pitch) * (dis - 8.0D);
/*  95 */           y_pos = entity.getPersistentData().m_128459_("y_pos_doma") + entity.m_20206_() * 0.75D - Math.sin(pitch) * -1.0D * (dis - 8.0D);
/*  96 */           z_pos = entity.getPersistentData().m_128459_("z_pos_doma") - Math.sin(yaw) * Math.cos(pitch) * (dis - 8.0D);
/*  97 */           if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  98 */             entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */           }
/* 100 */           if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 101 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_CHIMERA_SHADOW_GARDEN.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 102 */             if (entityinstance != null) {
/* 103 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */               
/* 105 */               Entity entity1 = entityinstance;
/* 106 */               if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/* 107 */                 entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), 
/* 108 */                       (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1.m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */               }
/*     */ 
/*     */ 
/*     */               
/* 113 */               entity1 = entityinstance;
/* 114 */               entity1.m_146922_(entity.m_146908_());
/* 115 */               entity1.m_146926_(0.0F);
/* 116 */               entity1.m_5618_(entity1.m_146908_());
/* 117 */               entity1.m_5616_(entity1.m_146908_());
/* 118 */               entity1.f_19859_ = entity1.m_146908_();
/* 119 */               entity1.f_19860_ = entity1.m_146909_();
/* 120 */               if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/* 121 */                 _entity.f_20884_ = _entity.m_146908_();
/* 122 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/* 125 */               entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 126 */               entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 127 */               _serverLevel.m_7967_(entityinstance);
/*     */             }  }
/*     */ 
/*     */           
/* 131 */           _ent = entity;
/* 132 */           _ent.m_146922_((float)yaw_s);
/* 133 */           _ent.m_146926_((float)pitch_s);
/* 134 */           _ent.m_5618_(_ent.m_146908_());
/* 135 */           _ent.m_5616_(_ent.m_146908_());
/* 136 */           _ent.f_19859_ = _ent.m_146908_();
/* 137 */           _ent.f_19860_ = _ent.m_146909_();
/* 138 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 139 */             _entity.f_20884_ = _entity.m_146908_();
/* 140 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */         
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 146 */       PlayAnimationProcedure.execute(world, entity);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChimeraShadowGardenProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */