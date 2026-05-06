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
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class KugisakiDomainExpansionProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  25 */     if (entity == null)
/*     */       return; 
/*  27 */     double pitch_s = 0.0D;
/*  28 */     double yaw_s = 0.0D;
/*  29 */     double num1 = 0.0D;
/*  30 */     double x_pos = 0.0D;
/*  31 */     double pitch = 0.0D;
/*  32 */     double y_pos = 0.0D;
/*  33 */     double z_pos = 0.0D;
/*  34 */     double yaw = 0.0D;
/*  35 */     double dis = 0.0D;
/*  36 */     entity.getPersistentData().m_128347_("select", 34.0D);
/*  37 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  38 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D) {
/*  39 */       if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  40 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  41 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  42 */          if (world instanceof Level) { Level _level = (Level)world;
/*  43 */           if (!_level.m_5776_()) {
/*  44 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 4.0F, 0.8F);
/*     */           } else {
/*  46 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, 4.0F, 0.8F, false);
/*     */           }  }
/*     */       
/*     */       } 
/*  50 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  51 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x, y, z, 40, 3.0D, 0.0D, 3.0D, 0.05D); }
/*  52 */        if (entity.getPersistentData().m_128459_("cnt1") > 33.0D && 
/*  53 */         entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  54 */         dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  55 */         if (world instanceof Level) { Level _level = (Level)world;
/*  56 */           if (!_level.m_5776_()) {
/*  57 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_portal.spawn")), SoundSource.NEUTRAL, 4.0F, 0.8F);
/*     */           } else {
/*  59 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_portal.spawn")), SoundSource.NEUTRAL, 4.0F, 0.8F, false);
/*     */           }  }
/*     */         
/*  62 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  63 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x, y, z, 40, 3.0D, 0.0D, 3.0D, 0.25D); }
/*  64 */          yaw_s = entity.m_146908_();
/*  65 */         pitch_s = entity.m_146909_();
/*  66 */         RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos_doma"), entity.getPersistentData().m_128459_("y_pos_doma"), entity.getPersistentData().m_128459_("z_pos_doma"), entity);
/*     */         
/*  68 */         Entity entity1 = entity;
/*  69 */         entity1.m_146922_(entity.m_146908_());
/*  70 */         entity1.m_146926_(0.0F);
/*  71 */         entity1.m_5618_(entity1.m_146908_());
/*  72 */         entity1.m_5616_(entity1.m_146908_());
/*  73 */         entity1.f_19859_ = entity1.m_146908_();
/*  74 */         entity1.f_19860_ = entity1.m_146909_();
/*  75 */         if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  76 */           _entity.f_20884_ = _entity.m_146908_();
/*  77 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */         
/*  80 */         num1 = 0.0D;
/*  81 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  82 */         pitch = Math.toRadians(entity.m_146909_());
/*  83 */         if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  84 */           entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */         }
/*  86 */         for (int index0 = 0; index0 < 8; index0++) {
/*  87 */           x_pos = entity.getPersistentData().m_128459_("x_pos_doma") - Math.cos(yaw) * Math.cos(pitch) * (dis - 8.0D);
/*  88 */           y_pos = entity.getPersistentData().m_128459_("y_pos_doma");
/*  89 */           z_pos = entity.getPersistentData().m_128459_("z_pos_doma") - Math.sin(yaw) * Math.cos(pitch) * (dis - 8.0D);
/*  90 */           if (num1 % 2.0D == 0.0D)
/*  91 */           { if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  92 */               Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_DOMAIN_KUGISAKI.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  93 */               if (entityinstance != null) {
/*  94 */                 entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */                 
/*  96 */                 Entity entity2 = entityinstance;
/*  97 */                 if (!entity2.m_9236_().m_5776_() && entity2.m_20194_() != null) {
/*  98 */                   entity2.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity2.m_20182_(), entity2.m_20155_(), 
/*  99 */                         (entity2.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity2.m_9236_() : null, 4, entity2.m_7755_().getString(), entity2.m_5446_(), entity2.m_9236_().m_7654_(), entity2), "data merge entity @s {Invulnerable:1b,NoAI:1b}");
/*     */                 }
/*     */ 
/*     */ 
/*     */                 
/* 104 */                 entity2 = entityinstance;
/* 105 */                 entity2.m_146922_((float)(Math.toDegrees(yaw) - 90.0D));
/* 106 */                 entity2.m_146926_(0.0F);
/* 107 */                 entity2.m_5618_(entity2.m_146908_());
/* 108 */                 entity2.m_5616_(entity2.m_146908_());
/* 109 */                 entity2.f_19859_ = entity2.m_146908_();
/* 110 */                 entity2.f_19860_ = entity2.m_146909_();
/* 111 */                 if (entity2 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity2;
/* 112 */                   _entity.f_20884_ = _entity.m_146908_();
/* 113 */                   _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */                 
/* 116 */                 entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 117 */                 entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 118 */                 _serverLevel.m_7967_(entityinstance);
/*     */               }
/*     */                }
/*     */              }
/* 122 */           else if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 123 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_TREE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 124 */             if (entityinstance != null) {
/* 125 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */               
/* 127 */               Entity entity2 = entityinstance;
/* 128 */               if (!entity2.m_9236_().m_5776_() && entity2.m_20194_() != null) {
/* 129 */                 entity2.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity2.m_20182_(), entity2.m_20155_(), 
/* 130 */                       (entity2.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity2.m_9236_() : null, 4, entity2.m_7755_().getString(), entity2.m_5446_(), entity2.m_9236_().m_7654_(), entity2), "data merge entity @s {Invulnerable:1b,NoAI:1b}");
/*     */               }
/*     */ 
/*     */ 
/*     */               
/* 135 */               entity2 = entityinstance;
/* 136 */               entity2.m_146922_((float)(Math.toDegrees(yaw) - 90.0D));
/* 137 */               entity2.m_146926_(0.0F);
/* 138 */               entity2.m_5618_(entity2.m_146908_());
/* 139 */               entity2.m_5616_(entity2.m_146908_());
/* 140 */               entity2.f_19859_ = entity2.m_146908_();
/* 141 */               entity2.f_19860_ = entity2.m_146909_();
/* 142 */               if (entity2 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity2;
/* 143 */                 _entity.f_20884_ = _entity.m_146908_();
/* 144 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/* 147 */               entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 148 */               entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 149 */               if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity46 = (LivingEntity)entityinstance; if (_livingEntity46.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 150 */                   _livingEntity46.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(2.5D);  }
/* 151 */                _serverLevel.m_7967_(entityinstance);
/*     */             }  }
/*     */ 
/*     */           
/* 155 */           yaw += Math.toRadians(45.0D);
/* 156 */           num1++;
/*     */         } 
/*     */         
/* 159 */         Entity _ent = entity;
/* 160 */         _ent.m_146922_((float)yaw_s);
/* 161 */         _ent.m_146926_((float)pitch_s);
/* 162 */         _ent.m_5618_(_ent.m_146908_());
/* 163 */         _ent.m_5616_(_ent.m_146908_());
/* 164 */         _ent.f_19859_ = _ent.m_146908_();
/* 165 */         _ent.f_19860_ = _ent.m_146909_();
/* 166 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 167 */           _entity.f_20884_ = _entity.m_146908_();
/* 168 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 174 */     PlayAnimationProcedure.execute(world, entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KugisakiDomainExpansionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */