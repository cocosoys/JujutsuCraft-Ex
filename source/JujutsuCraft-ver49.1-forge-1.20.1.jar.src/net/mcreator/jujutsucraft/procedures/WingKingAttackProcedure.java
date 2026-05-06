/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletBloodProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class WingKingAttackProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  23 */     if (entity == null)
/*     */       return; 
/*  25 */     boolean logic_a = false;
/*  26 */     boolean pitch = false;
/*  27 */     double x_pos = 0.0D;
/*  28 */     double y_pos = 0.0D;
/*  29 */     double z_pos = 0.0D;
/*  30 */     double yaw = 0.0D;
/*  31 */     double picth = 0.0D;
/*  32 */     double yaw2 = 0.0D;
/*  33 */     double pitch2 = 0.0D;
/*  34 */     double damage = 0.0D;
/*  35 */     if (entity.getPersistentData().m_128459_("cnt2") <= 3.0D) {
/*  36 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  37 */         Mob mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  38 */         Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  39 */         mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*  40 */         RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*  41 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  42 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 5, false, false));  }
/*     */       
/*  44 */       }  if (entity.getPersistentData().m_128459_("cnt1") > 3.0D && 
/*  45 */         entity.getPersistentData().m_128459_("cnt1") % 3.0D == 1.0D) {
/*  46 */         entity.getPersistentData().m_128347_("Damage", 1.5D);
/*  47 */         DamageFixProcedure.execute(entity);
/*  48 */         damage = entity.getPersistentData().m_128459_("Damage");
/*  49 */         yaw = entity.m_146908_();
/*  50 */         picth = entity.m_146909_();
/*  51 */         if (entity.getPersistentData().m_128459_("cnt2") % 2.0D == 1.0D) {
/*  52 */           yaw2 = yaw + 112.5D;
/*     */         } else {
/*  54 */           yaw2 = yaw - 112.5D;
/*     */         } 
/*  56 */         pitch2 = entity.getPersistentData().m_128459_("cnt2") * -22.5D;
/*     */         
/*  58 */         Entity entity1 = entity;
/*  59 */         entity1.m_146922_((float)yaw2);
/*  60 */         entity1.m_146926_((float)pitch2);
/*  61 */         entity1.m_5618_(entity1.m_146908_());
/*  62 */         entity1.m_5616_(entity1.m_146908_());
/*  63 */         entity1.f_19859_ = entity1.m_146908_();
/*  64 */         entity1.f_19860_ = entity1.m_146909_();
/*  65 */         if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  66 */           _entity.f_20884_ = _entity.m_146908_();
/*  67 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */         
/*  71 */         Entity _shootFrom = entity;
/*  72 */         Level projectileLevel = _shootFrom.m_9236_();
/*  73 */         if (!projectileLevel.m_5776_()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  83 */           Projectile _entityToSpawn = (new Object() { public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) { BulletBloodProjectileEntity bulletBloodProjectileEntity = new BulletBloodProjectileEntity((EntityType)JujutsucraftModEntities.BULLET_BLOOD_PROJECTILE.get(), level); bulletBloodProjectileEntity.m_5602_(shooter); bulletBloodProjectileEntity.m_36781_(damage); bulletBloodProjectileEntity.m_36735_(knockback); bulletBloodProjectileEntity.m_20225_(true); return (Projectile)bulletBloodProjectileEntity; } }).getArrow(projectileLevel, entity, (float)damage, 0);
/*  84 */           _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1D, _shootFrom.m_20189_());
/*  85 */           _entityToSpawn.m_6686_((_shootFrom.m_20154_()).f_82479_, (_shootFrom.m_20154_()).f_82480_, (_shootFrom.m_20154_()).f_82481_, 1.0F, 0.0F);
/*  86 */           projectileLevel.m_7967_((Entity)_entityToSpawn);
/*     */         } 
/*     */         
/*  89 */         if (world instanceof Level) { Level _level = (Level)world;
/*  90 */           if (!_level.m_5776_()) {
/*  91 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/*  93 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */ 
/*     */         
/*  97 */         Entity _ent = entity;
/*  98 */         _ent.m_146922_((float)yaw);
/*  99 */         _ent.m_146926_((float)picth);
/* 100 */         _ent.m_5618_(_ent.m_146908_());
/* 101 */         _ent.m_5616_(_ent.m_146908_());
/* 102 */         _ent.f_19859_ = _ent.m_146908_();
/* 103 */         _ent.f_19860_ = _ent.m_146909_();
/* 104 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 105 */           _entity.f_20884_ = _entity.m_146908_();
/* 106 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */         
/* 109 */         if (entity.getPersistentData().m_128459_("cnt1") > 5.0D) {
/* 110 */           entity.getPersistentData().m_128347_("cnt1", 2.0D);
/* 111 */           entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*     */         }
/*     */       
/*     */       }
/*     */     
/* 116 */     } else if (entity.getPersistentData().m_128459_("cnt1") > 15.0D) {
/* 117 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     } 
/*     */     
/* 120 */     entity.getPersistentData().m_128347_("Damage", 9.0D);
/* 121 */     DamageFixProcedure.execute(entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WingKingAttackProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */