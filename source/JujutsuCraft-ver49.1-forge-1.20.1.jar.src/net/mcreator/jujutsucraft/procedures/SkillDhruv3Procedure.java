/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class SkillDhruv3Procedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     boolean logic_a = false;
/*  27 */     Entity entity_a = null;
/*  28 */     double x_pos = 0.0D;
/*  29 */     double y_pos = 0.0D;
/*  30 */     double z_pos = 0.0D;
/*  31 */     double yaw = 0.0D;
/*  32 */     double num1 = 0.0D;
/*  33 */     double range = 0.0D;
/*  34 */     double num2 = 0.0D;
/*  35 */     double pitch = 0.0D;
/*  36 */     double HP = 0.0D;
/*  37 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  38 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D) {
/*  39 */       entity.getPersistentData().m_128347_("cnt1", -4.0D);
/*  40 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  41 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  42 */         Mob mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  43 */         Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  44 */         mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*  45 */         RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */       } 
/*  47 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  48 */         _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  49 */        if (entity.getPersistentData().m_128459_("friend_num") == 0.0D) {
/*  50 */         entity.getPersistentData().m_128347_("friend_num", Math.random());
/*     */       }
/*  52 */       yaw = entity.m_146908_();
/*  53 */       pitch = entity.m_146909_();
/*     */       
/*  55 */       Entity _ent = entity;
/*  56 */       _ent.m_146922_((float)(yaw + (Math.random() - 0.5D) * 180.0D));
/*  57 */       _ent.m_146926_((float)(pitch - Math.random() * 45.0D));
/*  58 */       _ent.m_5618_(_ent.m_146908_());
/*  59 */       _ent.m_5616_(_ent.m_146908_());
/*  60 */       _ent.f_19859_ = _ent.m_146908_();
/*  61 */       _ent.f_19860_ = _ent.m_146909_();
/*  62 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  63 */         _entity.f_20884_ = _entity.m_146908_();
/*  64 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/*  67 */       x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(4.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  68 */       y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(4.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  69 */       z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(4.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*  70 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  71 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.SHIKIGAMI_RIKA_DHRUV.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  72 */         if (entityinstance != null) {
/*  73 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*  74 */           SetRangedAmmoProcedure.execute(entity, entityinstance);
/*     */           
/*  76 */           Entity entity1 = entityinstance;
/*  77 */           entity1.m_146922_((float)yaw);
/*  78 */           entity1.m_146926_((float)pitch);
/*  79 */           entity1.m_5618_(entity1.m_146908_());
/*  80 */           entity1.m_5616_(entity1.m_146908_());
/*  81 */           entity1.f_19859_ = entity1.m_146908_();
/*  82 */           entity1.f_19860_ = entity1.m_146909_();
/*  83 */           if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  84 */             _entity.f_20884_ = _entity.m_146908_();
/*  85 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/*  88 */           entityinstance.getPersistentData().m_128347_("old_x", entity.m_20185_());
/*  89 */           entityinstance.getPersistentData().m_128347_("old_y", entity.m_20186_());
/*  90 */           entityinstance.getPersistentData().m_128347_("old_z", entity.m_20189_());
/*  91 */           entityinstance.getPersistentData().m_128347_("mode", 1.0D);
/*  92 */           entityinstance.getPersistentData().m_128347_("skill", 1.0D);
/*  93 */           entityinstance.getPersistentData().m_128347_("cnt1", 50.0D);
/*  94 */           _serverLevel.m_7967_(entityinstance);
/*     */         }  }
/*     */       
/*  97 */       if (world instanceof Level) { Level _level = (Level)world;
/*  98 */         if (!_level.m_5776_()) {
/*  99 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.bat.takeoff")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */         } else {
/* 101 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.bat.takeoff")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */         }  }
/*     */       
/* 104 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 105 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_RED.get(), x_pos, y_pos + 0.25D, z_pos, 8, 0.2D, 0.2D, 0.2D, 0.0D); }
/*     */       
/* 107 */       _ent = entity;
/* 108 */       _ent.m_146922_((float)yaw);
/* 109 */       _ent.m_146926_((float)pitch);
/* 110 */       _ent.m_5618_(_ent.m_146908_());
/* 111 */       _ent.m_5616_(_ent.m_146908_());
/* 112 */       _ent.f_19859_ = _ent.m_146908_();
/* 113 */       _ent.f_19860_ = _ent.m_146909_();
/* 114 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 115 */         _entity.f_20884_ = _entity.m_146908_();
/* 116 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */     
/*     */     } 
/*     */     
/* 120 */     if (entity.getPersistentData().m_128459_("cnt2") > 3.0D)
/* 121 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillDhruv3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */