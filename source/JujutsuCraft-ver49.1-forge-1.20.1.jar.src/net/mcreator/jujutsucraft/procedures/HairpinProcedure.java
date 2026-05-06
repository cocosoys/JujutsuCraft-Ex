/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class HairpinProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     String targetUUID = "";
/*  30 */     Entity entity_a = null;
/*  31 */     boolean SUCCESS = false;
/*  32 */     boolean player = false;
/*  33 */     double x_pos = 0.0D;
/*  34 */     double y_pos = 0.0D;
/*  35 */     double z_pos = 0.0D;
/*  36 */     double range = 0.0D;
/*  37 */     double x_power = 0.0D;
/*  38 */     double y_power = 0.0D;
/*  39 */     double z_power = 0.0D;
/*  40 */     double NUM1 = 0.0D;
/*  41 */     double CNT6 = 0.0D;
/*  42 */     double dis = 0.0D;
/*  43 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  44 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  45 */       LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == ItemStack.f_41583_.m_41720_())
/*  46 */       { if (world instanceof Level) { Level _level = (Level)world;
/*  47 */           if (!_level.m_5776_()) {
/*  48 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast")), SoundSource.NEUTRAL, 1.0F, 1.22F);
/*     */           } else {
/*  50 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast")), SoundSource.NEUTRAL, 1.0F, 1.22F, false);
/*     */           }  }
/*     */         
/*  53 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  54 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); }  }
/*  55 */       else { LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41720_() == ItemStack.f_41583_.m_41720_()) {
/*  56 */           if (world instanceof Level) { Level _level = (Level)world;
/*  57 */             if (!_level.m_5776_()) {
/*  58 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast")), SoundSource.NEUTRAL, 1.0F, 1.22F);
/*     */             } else {
/*  60 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast")), SoundSource.NEUTRAL, 1.0F, 1.22F, false);
/*     */             }  }
/*     */           
/*  63 */           if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  64 */             _entity.m_21011_(InteractionHand.OFF_HAND, true); } 
/*     */         }  }
/*     */     
/*  67 */     }  if (entity.getPersistentData().m_128459_("cnt1") > 5.0D) {
/*     */       
/*  69 */       Vec3 _center = new Vec3(x, y, z);
/*  70 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(32.0D), e -> true);
/*  71 */       for (Entity entityiterator : _entfound) {
/*  72 */         if (entity != entityiterator && 
/*  73 */           entityiterator.getPersistentData().m_128459_("Nail") > 0.0D) {
/*  74 */           Projectile _projEnt = (Projectile)entityiterator; if (((entityiterator instanceof Projectile) ? _projEnt.m_20184_().m_82553_() : 0.0D) > 0.0D) {
/*  75 */             SUCCESS = true;
/*  76 */             x_pos = entityiterator.m_20185_();
/*  77 */             y_pos = entityiterator.m_20186_() + entityiterator.m_20206_();
/*  78 */             z_pos = entityiterator.m_20189_();
/*  79 */             x_power = (entityiterator.m_20154_()).f_82479_;
/*  80 */             y_power = (entityiterator.m_20154_()).f_82480_;
/*  81 */             z_power = (entityiterator.m_20154_()).f_82481_;
/*  82 */             CNT6 = 1.0D;
/*  83 */             if (!entityiterator.m_9236_().m_5776_())
/*  84 */               entityiterator.m_146870_();  break;
/*     */           } 
/*  86 */           if (LogicAttackProcedure.execute(world, entity, entityiterator)) {
/*  87 */             SUCCESS = true;
/*  88 */             x_pos = entityiterator.m_20185_();
/*  89 */             y_pos = entityiterator.m_20186_() + entityiterator.m_20206_();
/*  90 */             z_pos = entityiterator.m_20189_();
/*  91 */             x_power = (Math.random() - 0.5D) * 2.0D;
/*  92 */             y_power = (Math.random() - 0.5D) * 2.0D;
/*  93 */             z_power = (Math.random() - 0.5D) * 2.0D;
/*  94 */             CNT6 = Math.sqrt(entityiterator.getPersistentData().m_128459_("Nail"));
/*  95 */             entityiterator.getPersistentData().m_128347_("Nail", 0.0D);
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 102 */       if (SUCCESS) {
/* 103 */         range = 1.0D * CNT6;
/* 104 */         if (world instanceof Level) { Level _level = (Level)world;
/* 105 */           if (!_level.m_5776_()) {
/* 106 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, (float)range, 1.0F);
/*     */           } else {
/* 108 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, (float)range, 1.0F, false);
/*     */           }  }
/*     */         
/* 111 */         if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 112 */             _level.m_254849_(null, x_pos, y_pos, z_pos, 0.0F, Level.ExplosionInteraction.NONE);  }
/* 113 */          if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 114 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE.get(), x_pos, y_pos, z_pos, (int)(10.0D * CNT6), 0.25D * range, 0.25D * range, 0.25D * range, 1.0D * range); }
/* 115 */          if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 116 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLACK_FLASH_1.get(), x_pos, y_pos, z_pos, (int)(5.0D * CNT6), 0.25D * range, 0.25D * range, 0.25D * range, 1.0D * range); }
/* 117 */          x_pos -= x_power * 0.25D * 16.0D * range;
/* 118 */         y_pos -= y_power * 0.25D * 16.0D * range;
/* 119 */         z_pos -= z_power * 0.25D * 16.0D * range;
/* 120 */         for (int index0 = 0; index0 < (int)(32.0D * range); index0++) {
/* 121 */           NUM1++;
/* 122 */           if (NUM1 > 0.0D) {
/* 123 */             entity.getPersistentData().m_128347_("Damage", 13.0D * CNT6);
/* 124 */             entity.getPersistentData().m_128347_("Range", 3.0D * CNT6);
/* 125 */             entity.getPersistentData().m_128347_("effect", 1.0D);
/* 126 */             entity.getPersistentData().m_128347_("effectConfirm", 2.0D);
/* 127 */             entity.getPersistentData().m_128379_("ignore", true);
/* 128 */             RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 129 */             entity.getPersistentData().m_128347_("BlockRange", 1.0D * CNT6);
/* 130 */             entity.getPersistentData().m_128347_("BlockDamage", 2.0D * CNT6);
/* 131 */             BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 132 */             NUM1 = -4.0D;
/*     */           } 
/* 134 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 135 */             _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE.get(), x_pos, y_pos, z_pos, (int)(1.0D + CNT6), 0.1D * range, 0.1D * range, 0.1D * range, 0.0D); }
/* 136 */            x_pos += x_power * 0.25D;
/* 137 */           y_pos += y_power * 0.25D;
/* 138 */           z_pos += z_power * 0.25D;
/*     */         } 
/*     */       } else {
/* 141 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/* 142 */         if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*     */ 
/*     */           
/* 145 */           double _setval = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePowerChange + ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechniqueCost;
/* 146 */           entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */                 capability.PlayerCursePowerChange = _setval;
/*     */                 
/*     */                 capability.syncPlayerVariables(entity);
/*     */               });
/*     */         } 
/*     */       } 
/*     */     } 
/* 154 */     if (entity.getPersistentData().m_128459_("cnt1") > 15.0D)
/* 155 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HairpinProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */