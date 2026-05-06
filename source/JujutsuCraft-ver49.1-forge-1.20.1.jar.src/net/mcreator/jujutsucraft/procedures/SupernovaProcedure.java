/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SupernovaProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  32 */     if (entity == null)
/*     */       return; 
/*  34 */     double dis = 0.0D;
/*  35 */     double x_pos = 0.0D;
/*  36 */     double y_pos = 0.0D;
/*  37 */     double z_pos = 0.0D;
/*  38 */     double yaw = 0.0D;
/*  39 */     double picth = 0.0D;
/*  40 */     double yaw2 = 0.0D;
/*  41 */     double pitch2 = 0.0D;
/*  42 */     double HP = 0.0D;
/*  43 */     boolean logic_a = false;
/*  44 */     boolean pitch = false;
/*  45 */     boolean tick = false;
/*  46 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  47 */     entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/*  48 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  49 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 4, false, false));  }
/*  50 */      yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  51 */     picth = Math.toRadians(entity.m_146909_());
/*  52 */     x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(picth) * (0.6D + entity.m_20205_());
/*  53 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(picth) * -1.0D * (0.6D + entity.m_20205_());
/*  54 */     z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(picth) * (0.6D + entity.m_20205_());
/*  55 */     if (entity instanceof LivingEntity) { LivingEntity _livingEntity14 = (LivingEntity)entity; if (_livingEntity14.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  56 */         _livingEntity14.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(20.0D);  }
/*  57 */      PlayAnimationProcedure.execute(world, entity);
/*  58 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  59 */       entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  60 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  61 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 9, false, false));  }
/*  62 */        if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/*  63 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  64 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  65 */          entity.getPersistentData().m_128347_("cnt3", 1.0D);
/*  66 */         if (world instanceof Level) { Level _level = (Level)world;
/*  67 */           if (!_level.m_5776_()) {
/*  68 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast_far")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/*  70 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast_far")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */         
/*  73 */         if (world instanceof Level) { Level _level = (Level)world;
/*  74 */           if (!_level.m_5776_()) {
/*  75 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast_far")), SoundSource.NEUTRAL, 1.0F, 1.2F);
/*     */           } else {
/*  77 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.blast_far")), SoundSource.NEUTRAL, 1.0F, 1.2F, false);
/*     */           }  }
/*     */         
/*  80 */         if (world instanceof Level) { Level _level = (Level)world;
/*  81 */           if (!_level.m_5776_()) {
/*  82 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.extinguish")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/*  84 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.extinguish")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */         
/*  87 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  88 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x_pos, y_pos, z_pos, 5, 0.0D, 0.0D, 0.0D, 0.5D); }
/*     */       
/*     */       } 
/*  91 */     }  if (entity.getPersistentData().m_128459_("cnt1") <= 15.0D && 
/*  92 */       world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  93 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, 1, 0.0D, 0.0D, 0.0D, 0.0D); }
/*     */     
/*  95 */     if (entity.getPersistentData().m_128459_("cnt4") > 0.0D) {
/*  96 */       entity.getPersistentData().m_128347_("cnt5", entity.getPersistentData().m_128459_("cnt5") + 1.0D);
/*  97 */       entity.getPersistentData().m_128347_("cnt4", -6.0D);
/*  98 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  99 */         entity.getPersistentData().m_128379_("PRESS_Z", false);
/* 100 */         if (GetDistanceProcedure.execute(entity) < 8.0D) {
/* 101 */           entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */         }
/*     */       } 
/* 104 */       if (entity.getPersistentData().m_128471_("PRESS_Z") || entity.getPersistentData().m_128459_("cnt5") <= 1.0D) {
/* 105 */         logic_a = false;
/* 106 */         if (entity.getPersistentData().m_128459_("NameRanged") != 0.0D) {
/*     */           
/* 108 */           Vec3 _center = new Vec3(x, y, z);
/* 109 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(25.0D), e -> true);
/* 110 */           for (Entity entityiterator : _entfound) {
/* 111 */             if (entity != entityiterator && 
/* 112 */               entityiterator instanceof net.mcreator.jujutsucraft.entity.BloodBallEntity && 
/* 113 */               entity.getPersistentData().m_128459_("NameRanged") == entityiterator.getPersistentData().m_128459_("NameRanged_ranged")) {
/* 114 */               entityiterator.getPersistentData().m_128379_("explode", true);
/* 115 */               logic_a = true;
/*     */ 
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 124 */       if (entity.getPersistentData().m_128459_("cnt5") >= 2.0D && (
/* 125 */         !logic_a || !entity.getPersistentData().m_128471_("PRESS_Z"))) {
/* 126 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/* 127 */         if (entity instanceof net.minecraft.world.entity.player.Player) {
/*     */           
/* 129 */           boolean _setval = true;
/* 130 */           entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */                 capability.noChangeTechnique = _setval;
/*     */                 
/*     */                 capability.syncPlayerVariables(entity);
/*     */               });
/* 135 */           KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SupernovaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */