/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AIJogoHeadProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     boolean logic_a = false;
/*  27 */     double x_knockback = 0.0D;
/*  28 */     double y_knockback = 0.0D;
/*  29 */     double z_knockback = 0.0D;
/*  30 */     double dis = 0.0D;
/*  31 */     double Power = 0.0D;
/*  32 */     double speed = 0.0D;
/*  33 */     double y_power = 0.0D;
/*  34 */     if (entity.m_20096_()) {
/*  35 */       entity.getPersistentData().m_128347_("yaw", (Math.random() - 0.5D) * 2.0D);
/*  36 */       entity.getPersistentData().m_128347_("pitch", (Math.random() - 0.5D) * 2.0D);
/*     */     }
/*  38 */     else if (!entity.getPersistentData().m_128471_("Stop")) {
/*  39 */       speed = Math.sqrt(Math.pow(entity.m_20184_().m_7096_(), 2.0D) + Math.pow(entity.m_20184_().m_7094_(), 2.0D));
/*  40 */       for (int index0 = 0; index0 < 45; index0++) {
/*     */         
/*  42 */         Entity _ent = entity;
/*  43 */         _ent.m_146922_((float)(entity.m_146908_() + entity.getPersistentData().m_128459_("yaw") * speed));
/*  44 */         _ent.m_146926_((float)(entity.m_146909_() + entity.getPersistentData().m_128459_("pitch") * speed));
/*  45 */         _ent.m_5618_(_ent.m_146908_());
/*  46 */         _ent.m_5616_(_ent.m_146908_());
/*  47 */         _ent.f_19859_ = _ent.m_146908_();
/*  48 */         _ent.f_19860_ = _ent.m_146909_();
/*  49 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  50 */           _entity.f_20884_ = _entity.m_146908_();
/*  51 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  57 */     entity.getPersistentData().m_128347_("cnt_x", entity.getPersistentData().m_128459_("cnt_x") + 1.0D);
/*  58 */     if (entity.getPersistentData().m_128459_("cnt_x") >= 5.0D) {
/*     */       
/*  60 */       Vec3 _center = new Vec3(x, y + entity.m_20206_() * 0.5D, z);
/*  61 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_((entity.m_20205_() * 2.0F) / 2.0D), e -> true);
/*  62 */       for (Entity entityiterator : _entfound) {
/*  63 */         if (entity != entityiterator && entityiterator.m_6084_()) {
/*  64 */           entity.getPersistentData().m_128347_("cnt_x", 0.0D);
/*  65 */           Power = Math.sqrt(Math.pow(entityiterator.m_20184_().m_7096_(), 2.0D) + Math.pow(entityiterator.m_20184_().m_7094_(), 2.0D)) * 2.0D;
/*  66 */           if (Power > 0.2D || entityiterator instanceof net.minecraft.world.entity.player.Player) {
/*  67 */             if (entityiterator instanceof net.minecraft.world.entity.player.Player) {
/*  68 */               Power = Math.max(Power, 0.1D);
/*     */             }
/*  70 */             Power = Math.max(Power * 2.0D, 0.5D);
/*  71 */             logic_a = true;
/*  72 */             if (!entityiterator.m_20096_()) {
/*  73 */               Power *= 2.0D;
/*  74 */               y_power = 0.6D;
/*     */             } else {
/*  76 */               y_power = 0.3D;
/*     */             } 
/*  78 */             x_knockback = entity.m_20185_() - entityiterator.m_20185_();
/*  79 */             y_knockback = entity.m_20186_() - entityiterator.m_20186_();
/*  80 */             z_knockback = entity.m_20189_() - entityiterator.m_20189_();
/*  81 */             dis = Math.abs(x_knockback) + Math.abs(y_knockback) + Math.abs(z_knockback);
/*  82 */             if (dis != 0.0D) {
/*  83 */               x_knockback = x_knockback / dis * 3.0D;
/*  84 */               y_knockback = y_knockback / dis * 3.0D;
/*  85 */               z_knockback = z_knockback / dis * 3.0D;
/*     */             } else {
/*  87 */               x_knockback = 0.0D;
/*  88 */               y_knockback = 0.0D;
/*  89 */               z_knockback = 0.0D;
/*     */             } 
/*  91 */             x_knockback = x_knockback * Power + entityiterator.m_20184_().m_7096_() * 2.0D;
/*  92 */             y_knockback = Math.min((y_knockback + y_power) * Power, 2.0D);
/*  93 */             z_knockback = z_knockback * Power + entityiterator.m_20184_().m_7094_() * 2.0D;
/*  94 */             entity.m_20256_(new Vec3(x_knockback, y_knockback, z_knockback));
/*  95 */             if (Power > 1.0D) {
/*  96 */               if (world instanceof Level) { Level _level = (Level)world;
/*  97 */                 if (!_level.m_5776_()) {
/*  98 */                   _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:punch")), SoundSource.NEUTRAL, 0.25F, 0.5F);
/*     */                 } else {
/* 100 */                   _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:punch")), SoundSource.NEUTRAL, 0.25F, 0.5F, false);
/*     */                 }  }
/*     */               
/* 103 */               if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 104 */                 _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_SHOCK_HIT.get(), x, y, z, 0, 0.1D, 0.1D, 0.1D, 0.0D); }
/*     */             
/* 106 */             }  if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 107 */               _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_PURPLE.get(), x, y + 0.25D, z, (int)Math.round(Math.min(Power * 2.0D, 10.0D)), 0.1D, 0.1D, 0.1D, 0.1D + Power * 0.25D); }
/*     */           
/*     */           } 
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIJogoHeadProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */