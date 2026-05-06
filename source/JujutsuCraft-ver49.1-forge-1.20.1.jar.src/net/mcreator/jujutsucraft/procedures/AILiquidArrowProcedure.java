/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.BulletBloodProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.tags.TagKey;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class AILiquidArrowProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  35 */     if (entity == null)
/*     */       return; 
/*  37 */     Entity entity_a = null;
/*  38 */     boolean logic_a = false;
/*  39 */     boolean SUCCESS = false;
/*  40 */     double z_pos = 0.0D;
/*  41 */     double y_pos = 0.0D;
/*  42 */     double x_pos = 0.0D;
/*  43 */     double loop_num = 0.0D;
/*  44 */     double x_power = 0.0D;
/*  45 */     double y_power = 0.0D;
/*  46 */     double z_power = 0.0D;
/*  47 */     double pitch = 0.0D;
/*  48 */     double yaw = 0.0D;
/*  49 */     double CNT6 = 0.0D;
/*  50 */     double damage = 0.0D;
/*  51 */     double picth = 0.0D;
/*  52 */     double yaw2 = 0.0D;
/*  53 */     double pitch2 = 0.0D;
/*  54 */     double dis = 0.0D;
/*  55 */     double num1 = 0.0D;
/*  56 */     double num2 = 0.0D;
/*  57 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  58 */     num1 = Math.toRadians(Math.random() * 360.0D);
/*  59 */     num2 = 1.5D;
/*  60 */     for (int index0 = 0; index0 < 72; index0++) {
/*  61 */       x_pos = x + Math.sin(num1) * num2;
/*  62 */       y_pos = y;
/*  63 */       z_pos = z + Math.cos(num1) * num2;
/*  64 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  65 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_liquid_metal ~ ~ ~ 0.1 0.1 0.1 0 0 force"); }
/*     */       
/*  67 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  68 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle dust 0.000 0.000 0.000 1 ~ ~ ~ 0.1 0.1 0.1 1 1 force"); }
/*     */       
/*  70 */       num1 += Math.toRadians(Math.random() * 10.0D);
/*     */     } 
/*  72 */     if (entity.getPersistentData().m_128459_("cnt1") > 10.0D) {
/*  73 */       if (LogicOwnerExistProcedure.execute(world, entity)) {
/*  74 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  75 */         if (entity_a instanceof LivingEntity) {
/*  76 */           Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  77 */             Mob mob1 = (Mob)entity_a; x_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  78 */             Mob mob2 = (Mob)entity_a; mob1 = (Mob)entity_a; y_pos = ((entity_a instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  79 */             mob1 = (Mob)entity_a; z_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*     */           } else {
/*  81 */             dis = 6.0D;
/*  82 */             for (int index1 = 0; index1 < 8; index1++) {
/*     */               
/*  84 */               x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */               
/*  86 */               y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */               
/*  88 */               z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/*     */               
/*  90 */               Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/*  91 */               List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(6.0D), e -> true);
/*  92 */               for (Entity entityiterator : _entfound) {
/*  93 */                 if (entity != entityiterator && 
/*  94 */                   LogicAttackProcedure.execute(world, entity, entityiterator) && !entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo")))) {
/*  95 */                   SUCCESS = true;
/*  96 */                   x_pos = entityiterator.m_20185_();
/*  97 */                   y_pos = entityiterator.m_20186_() + entityiterator.m_20206_();
/*  98 */                   z_pos = entityiterator.m_20189_();
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */               
/* 104 */               if (SUCCESS) {
/*     */                 break;
/*     */               }
/* 107 */               dis += 6.0D;
/*     */             } 
/*     */           } 
/* 110 */           RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */         } 
/*     */       } 
/* 113 */       if (entity.getPersistentData().m_128459_("cnt1") <= 20.0D) {
/* 114 */         entity.getPersistentData().m_128347_("Damage", 1.5D);
/* 115 */         DamageFixProcedure.execute(entity);
/* 116 */         damage = entity.getPersistentData().m_128459_("Damage");
/* 117 */         yaw = entity.m_146908_();
/* 118 */         picth = entity.m_146909_();
/* 119 */         yaw2 = yaw + Mth.m_216263_(RandomSource.m_216327_(), -45.0D, 45.0D);
/* 120 */         pitch2 = 0.0D;
/*     */         
/* 122 */         Entity entity1 = entity;
/* 123 */         entity1.m_146922_((float)yaw2);
/* 124 */         entity1.m_146926_((float)pitch2);
/* 125 */         entity1.m_5618_(entity1.m_146908_());
/* 126 */         entity1.m_5616_(entity1.m_146908_());
/* 127 */         entity1.f_19859_ = entity1.m_146908_();
/* 128 */         entity1.f_19860_ = entity1.m_146909_();
/* 129 */         if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/* 130 */           _entity.f_20884_ = _entity.m_146908_();
/* 131 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */         
/* 135 */         Entity _shootFrom = entity;
/* 136 */         Level projectileLevel = _shootFrom.m_9236_();
/* 137 */         if (!projectileLevel.m_5776_()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 147 */           Projectile _entityToSpawn = (new Object() { public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) { BulletBloodProjectileEntity bulletBloodProjectileEntity = new BulletBloodProjectileEntity((EntityType)JujutsucraftModEntities.BULLET_BLOOD_PROJECTILE.get(), level); bulletBloodProjectileEntity.m_5602_(shooter); bulletBloodProjectileEntity.m_36781_(damage); bulletBloodProjectileEntity.m_36735_(knockback); bulletBloodProjectileEntity.m_20225_(true); return (Projectile)bulletBloodProjectileEntity; } }).getArrow(projectileLevel, entity, (float)damage, 0);
/* 148 */           _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1D, _shootFrom.m_20189_());
/* 149 */           _entityToSpawn.m_6686_((_shootFrom.m_20154_()).f_82479_, (_shootFrom.m_20154_()).f_82480_, (_shootFrom.m_20154_()).f_82481_, 1.5F, 0.0F);
/* 150 */           projectileLevel.m_7967_((Entity)_entityToSpawn);
/*     */         } 
/*     */         
/* 153 */         if (world instanceof Level) { Level _level = (Level)world;
/* 154 */           if (!_level.m_5776_()) {
/* 155 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/* 157 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */ 
/*     */         
/* 161 */         Entity _ent = entity;
/* 162 */         _ent.m_146922_((float)yaw);
/* 163 */         _ent.m_146926_((float)picth);
/* 164 */         _ent.m_5618_(_ent.m_146908_());
/* 165 */         _ent.m_5616_(_ent.m_146908_());
/* 166 */         _ent.f_19859_ = _ent.m_146908_();
/* 167 */         _ent.f_19860_ = _ent.m_146909_();
/* 168 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 169 */           _entity.f_20884_ = _entity.m_146908_();
/* 170 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } 
/*     */       
/* 174 */       if (entity.getPersistentData().m_128459_("cnt1") > 40.0D)
/* 175 */         entity.getPersistentData().m_128347_("move", 0.0D); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AILiquidArrowProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */