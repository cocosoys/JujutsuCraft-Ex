/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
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
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class SummonRatProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  21 */     if (entity == null)
/*     */       return; 
/*  23 */     boolean logic_a = false;
/*  24 */     boolean logic_b = false;
/*  25 */     double x_pos = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double z_pos = 0.0D;
/*  28 */     double yaw = 0.0D;
/*  29 */     double picth = 0.0D;
/*  30 */     double NUM_SUM = 0.0D;
/*  31 */     double dis = 0.0D;
/*  32 */     double HP = 0.0D;
/*  33 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  34 */     if (entity.getPersistentData().m_128459_("cnt1") > 5.0D && entity.getPersistentData().m_128459_("cnt1") < 26.0D) {
/*  35 */       yaw = entity.m_146908_();
/*  36 */       picth = entity.m_146909_();
/*  37 */       if (entity.getPersistentData().m_128459_("friend_num") == 0.0D) {
/*  38 */         entity.getPersistentData().m_128347_("friend_num", Math.random());
/*     */       }
/*     */       
/*  41 */       Entity _ent = entity;
/*  42 */       _ent.m_146922_((float)(yaw + Math.random() * 180.0D - 90.0D));
/*  43 */       _ent.m_146926_((float)(Math.random() * 22.5D - 11.25D));
/*  44 */       _ent.m_5618_(_ent.m_146908_());
/*  45 */       _ent.m_5616_(_ent.m_146908_());
/*  46 */       _ent.f_19859_ = _ent.m_146908_();
/*  47 */       _ent.f_19860_ = _ent.m_146909_();
/*  48 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  49 */         _entity.f_20884_ = _entity.m_146908_();
/*  50 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/*  53 */       dis = 1.0D + Math.random() * 5.0D;
/*  54 */       x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() + Math.random() - 0.5D;
/*     */       
/*  56 */       y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() + Math.random() - 0.5D;
/*     */       
/*  58 */       z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() + Math.random() - 0.5D;
/*     */ 
/*     */       
/*  61 */       _ent = entity;
/*  62 */       _ent.m_146922_((float)yaw);
/*  63 */       _ent.m_146926_((float)picth);
/*  64 */       _ent.m_5618_(_ent.m_146908_());
/*  65 */       _ent.m_5616_(_ent.m_146908_());
/*  66 */       _ent.f_19859_ = _ent.m_146908_();
/*  67 */       _ent.f_19860_ = _ent.m_146909_();
/*  68 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  69 */         _entity.f_20884_ = _entity.m_146908_();
/*  70 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/*  73 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  74 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x_pos, y_pos, z_pos, 10, 0.25D, 0.25D, 0.25D, 0.0D); }
/*  75 */        if (world instanceof Level) { Level _level = (Level)world;
/*  76 */         if (!_level.m_5776_()) {
/*  77 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.ambient")), SoundSource.NEUTRAL, 0.5F, 0.5F);
/*     */         } else {
/*  79 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.ambient")), SoundSource.NEUTRAL, 0.5F, 0.5F, false);
/*     */         }  }
/*     */       
/*  82 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  83 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_323.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  84 */         if (entityinstance != null) {
/*  85 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*  86 */           SetRangedAmmoProcedure.execute(entity, entityinstance);
/*     */           
/*  88 */           Entity entity1 = entityinstance;
/*  89 */           entity1.m_146922_(entity.m_146908_());
/*  90 */           entity1.m_146926_(entity.m_146909_());
/*  91 */           entity1.m_5618_(entity1.m_146908_());
/*  92 */           entity1.m_5616_(entity1.m_146908_());
/*  93 */           entity1.f_19859_ = entity1.m_146908_();
/*  94 */           entity1.f_19860_ = entity1.m_146909_();
/*  95 */           if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  96 */             _entity.f_20884_ = _entity.m_146908_();
/*  97 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/* 100 */           entityinstance.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_);
/* 101 */           entityinstance.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_);
/* 102 */           entityinstance.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_);
/* 103 */           entityinstance.getPersistentData().m_128379_("Shikigami", true);
/* 104 */           _serverLevel.m_7967_(entityinstance);
/*     */         }  }
/*     */     
/*     */     } 
/* 108 */     if (entity.getPersistentData().m_128459_("cnt1") > 35.0D)
/* 109 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonRatProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */