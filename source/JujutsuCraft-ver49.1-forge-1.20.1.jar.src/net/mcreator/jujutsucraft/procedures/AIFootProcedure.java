/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIFootProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double z, Entity entity) {
/*  19 */     if (entity == null)
/*     */       return; 
/*  21 */     boolean logic_a = false;
/*  22 */     double z_pos = 0.0D;
/*  23 */     double y_pos = 0.0D;
/*  24 */     double x_pos = 0.0D;
/*  25 */     double move = 0.0D;
/*  26 */     double amount = 0.0D;
/*  27 */     double CNT6 = 0.0D;
/*  28 */     double range = 0.0D;
/*  29 */     entity.f_19789_ = 0.0F;
/*  30 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  31 */     if (entity.m_6084_()) {
/*  32 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  33 */       CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  34 */       x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  35 */       y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  36 */       z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*  37 */       if (entity.getPersistentData().m_128459_("cnt2") < 10.0D) {
/*  38 */         if (entity.getPersistentData().m_128459_("cnt1") == 1.0D && 
/*  39 */           world instanceof Level) { Level _level = (Level)world;
/*  40 */           if (!_level.m_5776_()) {
/*  41 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 0.5F);
/*     */           } else {
/*  43 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 0.5F, false);
/*     */           }  }
/*     */ 
/*     */         
/*  47 */         if (!entity.getPersistentData().m_128471_("Stop") || entity.getPersistentData().m_128459_("cnt2") > 0.0D) {
/*  48 */           if (!InsideSolidCalculateProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.25D, entity.m_20189_(), entity.m_20206_() * 0.5D, entity.m_20205_() * 0.5D)) {
/*     */             
/*  50 */             Entity _ent = entity;
/*  51 */             _ent.m_6021_(x, entity.m_20186_() - 1.0D, z);
/*  52 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  53 */               _serverPlayer.f_8906_.m_9774_(x, entity.m_20186_() - 1.0D, z, _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/*     */           } 
/*  56 */           BulletDomainHit2Procedure.execute(world, entity);
/*  57 */           x_pos = x;
/*  58 */           y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  59 */           z_pos = z;
/*  60 */           if (InsideSolidCalculateProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.25D, entity.m_20189_(), entity.m_20206_() * 0.5D, entity.m_20205_() * 0.5D) || entity
/*  61 */             .getPersistentData().m_128459_("cnt2") > 0.0D) {
/*  62 */             entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  63 */             if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/*  64 */                 _level.m_254849_(null, x_pos, entity.m_20186_(), z_pos, 0.0F, Level.ExplosionInteraction.NONE);  }
/*  65 */              if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  66 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, entity.m_20186_(), z_pos, (int)(10.0D * range), 2.0D * range, 1.0D, 2.0D * range, 0.5D); }
/*  67 */              if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  68 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, entity.m_20186_(), z_pos, (int)(10.0D * range), 2.0D * range, 1.0D, 2.0D * range, 0.5D); }
/*  69 */              entity.getPersistentData().m_128347_("Damage", 20.0D * CNT6);
/*  70 */             entity.getPersistentData().m_128347_("knockback", 2.0D);
/*  71 */             entity.getPersistentData().m_128347_("Range", 4.0D * range);
/*  72 */             RangeAttackProcedure.execute(world, x_pos, entity.m_20186_(), z_pos, entity);
/*  73 */             entity.getPersistentData().m_128347_("BlockDamage", 2.0D * CNT6);
/*  74 */             entity.getPersistentData().m_128347_("BlockRange", 2.0D * range);
/*  75 */             BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*  76 */             entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*     */           } else {
/*  78 */             entity.getPersistentData().m_128347_("Damage", 17.0D * CNT6);
/*  79 */             entity.getPersistentData().m_128347_("knockback", 2.0D);
/*  80 */             entity.getPersistentData().m_128347_("Range", 4.0D * range);
/*  81 */             entity.getPersistentData().m_128347_("x_knockback", entity.m_20184_().m_7096_() * 1.25D);
/*  82 */             entity.getPersistentData().m_128347_("y_knockback", entity.m_20184_().m_7098_() * 1.25D);
/*  83 */             entity.getPersistentData().m_128347_("z_knockback", entity.m_20184_().m_7094_() * 1.25D);
/*  84 */             RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*  85 */             entity.getPersistentData().m_128347_("x_knockback", 0.0D);
/*  86 */             entity.getPersistentData().m_128347_("y_knockback", 0.0D);
/*  87 */             entity.getPersistentData().m_128347_("z_knockback", 0.0D);
/*  88 */             if (entity.getPersistentData().m_128459_("cnt1") > 50.0D && 
/*  89 */               !entity.m_9236_().m_5776_()) {
/*  90 */               entity.m_146870_();
/*     */             }
/*     */           } 
/*     */         } else {
/*  94 */           entity.getPersistentData().m_128379_("Stop", false);
/*     */         } 
/*     */       } else {
/*  97 */         entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  98 */         entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  99 */         if (entity.getPersistentData().m_128459_("cnt2") > 20.0D && 
/* 100 */           !entity.m_9236_().m_5776_())
/* 101 */           entity.m_146870_(); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIFootProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */