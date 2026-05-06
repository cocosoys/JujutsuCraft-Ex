/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.entity.EntityTsuchigumoEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class SummonShikigamiTsuchigumoProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     boolean logic_a = false;
/*  27 */     boolean logic_b = false;
/*  28 */     double x_pos = 0.0D;
/*  29 */     double y_pos = 0.0D;
/*  30 */     double z_pos = 0.0D;
/*  31 */     double yaw = 0.0D;
/*  32 */     double picth = 0.0D;
/*  33 */     double NUM_SUM = 0.0D;
/*  34 */     double dis = 0.0D;
/*  35 */     double HP = 0.0D;
/*  36 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  37 */     if (entity.getPersistentData().m_128459_("cnt1") > 5.0D && entity.getPersistentData().m_128459_("cnt1") < 26.0D) {
/*  38 */       yaw = entity.m_146908_();
/*  39 */       picth = entity.m_146909_();
/*  40 */       if (entity.getPersistentData().m_128459_("friend_num") == 0.0D) {
/*  41 */         entity.getPersistentData().m_128347_("friend_num", Math.random());
/*     */       }
/*     */       
/*  44 */       Entity _ent = entity;
/*  45 */       _ent.m_146922_((float)(yaw + Math.random() * 180.0D - 90.0D));
/*  46 */       _ent.m_146926_((float)(Math.random() * 22.5D - 11.25D));
/*  47 */       _ent.m_5618_(_ent.m_146908_());
/*  48 */       _ent.m_5616_(_ent.m_146908_());
/*  49 */       _ent.f_19859_ = _ent.m_146908_();
/*  50 */       _ent.f_19860_ = _ent.m_146909_();
/*  51 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  52 */         _entity.f_20884_ = _entity.m_146908_();
/*  53 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/*  56 */       dis = 1.0D + Math.random() * 5.0D;
/*  57 */       x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() + Math.random() - 0.5D;
/*     */       
/*  59 */       y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() + Math.random() - 0.5D;
/*     */       
/*  61 */       z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() + Math.random() - 0.5D;
/*     */ 
/*     */       
/*  64 */       _ent = entity;
/*  65 */       _ent.m_146922_((float)yaw);
/*  66 */       _ent.m_146926_((float)picth);
/*  67 */       _ent.m_5618_(_ent.m_146908_());
/*  68 */       _ent.m_5616_(_ent.m_146908_());
/*  69 */       _ent.f_19859_ = _ent.m_146908_();
/*  70 */       _ent.f_19860_ = _ent.m_146909_();
/*  71 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  72 */         _entity.f_20884_ = _entity.m_146908_();
/*  73 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/*  76 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  77 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x_pos, y_pos, z_pos, 10, 0.25D, 0.25D, 0.25D, 0.0D); }
/*  78 */        if (world instanceof Level) { Level _level = (Level)world;
/*  79 */         if (!_level.m_5776_()) {
/*  80 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.ambient")), SoundSource.NEUTRAL, 0.5F, 0.5F);
/*     */         } else {
/*  82 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.ambient")), SoundSource.NEUTRAL, 0.5F, 0.5F, false);
/*     */         }  }
/*     */       
/*  85 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  86 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_TSUCHIGUMO.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  87 */         if (entityinstance != null) {
/*  88 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*  89 */           SetRangedAmmoProcedure.execute(entity, entityinstance);
/*     */           
/*  91 */           Entity entity1 = entityinstance;
/*  92 */           entity1.m_146922_(entity.m_146908_());
/*  93 */           entity1.m_146926_(entity.m_146909_());
/*  94 */           entity1.m_5618_(entity1.m_146908_());
/*  95 */           entity1.m_5616_(entity1.m_146908_());
/*  96 */           entity1.f_19859_ = entity1.m_146908_();
/*  97 */           entity1.f_19860_ = entity1.m_146909_();
/*  98 */           if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  99 */             _entity.f_20884_ = _entity.m_146908_();
/* 100 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/* 103 */           entityinstance.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_);
/* 104 */           entityinstance.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_);
/* 105 */           entityinstance.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_);
/* 106 */           entityinstance.getPersistentData().m_128379_("Shikigami", true);
/* 107 */           if (entityinstance instanceof EntityTsuchigumoEntity) { EntityTsuchigumoEntity _datEntSetI = (EntityTsuchigumoEntity)entityinstance;
/* 108 */             _datEntSetI.m_20088_().m_135381_(EntityTsuchigumoEntity.DATA_model, Integer.valueOf(Mth.m_216271_(RandomSource.m_216327_(), 0, 3))); }
/* 109 */            _serverLevel.m_7967_(entityinstance);
/*     */         }  }
/*     */     
/*     */     } 
/* 113 */     if (entity.getPersistentData().m_128459_("cnt1") > 35.0D)
/* 114 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonShikigamiTsuchigumoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */