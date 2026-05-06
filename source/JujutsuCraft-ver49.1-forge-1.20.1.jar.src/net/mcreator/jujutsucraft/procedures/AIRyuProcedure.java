/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIRyuProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     Entity entity_a = null;
/*  27 */     boolean logic_attack = false;
/*  28 */     boolean skull = false;
/*  29 */     boolean logic_a = false;
/*  30 */     double y_power = 0.0D;
/*  31 */     double z_power = 0.0D;
/*  32 */     double x_power = 0.0D;
/*  33 */     double loop_num = 0.0D;
/*  34 */     double x_pos = 0.0D;
/*  35 */     double y_pos = 0.0D;
/*  36 */     double z_pos = 0.0D;
/*  37 */     double dis = 0.0D;
/*  38 */     double speed = 0.0D;
/*  39 */     double size = 0.0D;
/*  40 */     double pitch = 0.0D;
/*  41 */     double pitch_cal = 0.0D;
/*  42 */     double yaw = 0.0D;
/*  43 */     double yaw_cal = 0.0D;
/*  44 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  45 */     entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  46 */     if (entity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/*  47 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  48 */         _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  49 */        if (world instanceof Level) { Level _level = (Level)world;
/*  50 */         if (!_level.m_5776_()) {
/*  51 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.ender_dragon.growl")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */         } else {
/*  53 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.ender_dragon.growl")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */         }  }
/*     */       
/*  56 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  57 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), 25, 0.25D, 0.25D, 0.25D, 0.5D); }
/*     */     
/*  59 */     }  size = ReturnEntitySizeProcedure.execute(entity);
/*  60 */     x_pos = entity.m_20185_();
/*  61 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  62 */     z_pos = entity.m_20189_();
/*  63 */     if (!entity.getPersistentData().m_128471_("Stop")) {
/*  64 */       x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  65 */       y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  66 */       z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*  67 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  68 */         LogicOwnerExistProcedure.execute(world, entity)) {
/*  69 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  70 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  71 */           Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  72 */             Mob mob = (Mob)entity_a;
/*  73 */             mob = (Mob)entity_a;
/*  74 */             mob = (Mob)entity_a; mob = (Mob)entity_a;
/*  75 */             mob = (Mob)entity_a;
/*  76 */             x_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123341_();
/*  77 */             mob = (Mob)entity_a;
/*  78 */             mob = (Mob)entity_a;
/*  79 */             mob = (Mob)entity_a; mob = (Mob)entity_a;
/*  80 */             mob = (Mob)entity_a;
/*  81 */             y_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123342_();
/*  82 */             mob = (Mob)entity_a;
/*  83 */             mob = (Mob)entity_a;
/*  84 */             mob = (Mob)entity_a; mob = (Mob)entity_a;
/*  85 */             mob = (Mob)entity_a;
/*  86 */             z_pos = ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity_a instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity_a instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123343_();
/*     */           } else {
/*  88 */             dis = 8.0D;
/*  89 */             logic_a = false;
/*  90 */             for (int index0 = 0; index0 < 8; index0++) {
/*     */               
/*  92 */               x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */               
/*  94 */               y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */               
/*  96 */               z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/*     */               
/*  98 */               Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/*  99 */               List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(12.0D), e -> true);
/* 100 */               for (Entity entityiterator : _entfound) {
/* 101 */                 if (entity != entityiterator && 
/* 102 */                   LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 103 */                   logic_a = true;
/* 104 */                   x_pos = entityiterator.m_20185_();
/* 105 */                   y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 106 */                   z_pos = entityiterator.m_20189_();
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */               
/* 112 */               dis += 8.0D;
/* 113 */               if (logic_a) {
/*     */                 break;
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 121 */       dis = Math.sqrt(Math.pow(entity.m_20185_() - x_pos, 2.0D) + Math.pow(entity.m_20186_() - y_pos, 2.0D) + Math.pow(entity.m_20189_() - z_pos, 2.0D));
/* 122 */       yaw = (entity.m_146908_() % 360.0F);
/* 123 */       pitch = entity.m_146909_();
/* 124 */       RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 125 */       if (dis < 0.0D || dis > 14.0D) {
/*     */         
/* 127 */         Entity _ent = entity;
/* 128 */         _ent.m_146922_(entity.m_146908_() % 360.0F);
/* 129 */         _ent.m_146926_(entity.m_146909_());
/* 130 */         _ent.m_5618_(_ent.m_146908_());
/* 131 */         _ent.m_5616_(_ent.m_146908_());
/* 132 */         _ent.f_19859_ = _ent.m_146908_();
/* 133 */         _ent.f_19860_ = _ent.m_146909_();
/* 134 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 135 */           _entity.f_20884_ = _entity.m_146908_();
/* 136 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */         
/* 139 */         yaw_cal = entity.m_146908_() - yaw;
/* 140 */         yaw += Math.min(360.0D - Math.abs(yaw_cal), Math.abs(yaw_cal)) / (((yaw_cal >= 180.0D && yaw_cal < 360.0D) || (yaw_cal >= -180.0D && yaw_cal < 0.0D)) ? -6 : 6);
/* 141 */         pitch = entity.m_146909_();
/*     */         
/* 143 */         _ent = entity;
/* 144 */         _ent.m_146922_((float)yaw);
/* 145 */         _ent.m_146926_((float)pitch);
/* 146 */         _ent.m_5618_(_ent.m_146908_());
/* 147 */         _ent.m_5616_(_ent.m_146908_());
/* 148 */         _ent.f_19859_ = _ent.m_146908_();
/* 149 */         _ent.f_19860_ = _ent.m_146909_();
/* 150 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 151 */           _entity.f_20884_ = _entity.m_146908_();
/* 152 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } 
/*     */       
/* 156 */       if (entity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/* 157 */         speed = 3.0D;
/*     */       } else {
/* 159 */         speed = Math.min(3.0D, Math.sqrt(Math.pow(entity.m_20184_().m_7096_(), 2.0D) + Math.pow(entity.m_20184_().m_7098_(), 2.0D) + Math.pow(entity.m_20184_().m_7094_(), 2.0D)) + 0.33D);
/*     */       } 
/* 161 */       entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * speed);
/* 162 */       entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * speed);
/* 163 */       entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * speed);
/* 164 */       x_power = entity.getPersistentData().m_128459_("x_power");
/* 165 */       y_power = entity.getPersistentData().m_128459_("y_power");
/* 166 */       z_power = entity.getPersistentData().m_128459_("z_power");
/* 167 */       entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 168 */       dis = Math.sqrt(Math.pow(x_power, 2.0D) + Math.pow(y_power, 2.0D) + Math.pow(z_power, 2.0D));
/* 169 */       if (dis > 1.0D) {
/* 170 */         x_power /= dis;
/* 171 */         y_power /= dis;
/* 172 */         z_power /= dis;
/*     */       } else {
/* 174 */         dis = 1.0D;
/*     */       } 
/* 176 */       x_pos = entity.m_20185_();
/* 177 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 178 */       z_pos = entity.m_20189_();
/* 179 */       entity.getPersistentData().m_128347_("x_knockback", entity.m_20184_().m_7096_());
/* 180 */       entity.getPersistentData().m_128347_("y_knockback", 0.5D);
/* 181 */       entity.getPersistentData().m_128347_("z_knockback", entity.m_20184_().m_7094_());
/* 182 */       speed = Math.min(Math.sqrt(Math.pow(entity.m_20184_().m_7096_(), 2.0D) + Math.pow(entity.m_20184_().m_7098_(), 2.0D) + Math.pow(entity.m_20184_().m_7094_(), 2.0D)), 3.0D);
/* 183 */       for (int index1 = 0; index1 < (int)Math.round(dis); index1++) {
/* 184 */         entity.getPersistentData().m_128347_("Damage", 15.0D + speed * 3.0D);
/* 185 */         entity.getPersistentData().m_128347_("Range", 3.0D * size);
/* 186 */         entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 187 */         entity.getPersistentData().m_128379_("attack", true);
/* 188 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 189 */         x_pos -= x_power;
/* 190 */         y_pos -= y_power;
/* 191 */         z_pos -= z_power;
/*     */       } 
/* 193 */       entity.getPersistentData().m_128347_("x_knockback", 0.0D);
/* 194 */       entity.getPersistentData().m_128347_("y_knockback", 0.0D);
/* 195 */       entity.getPersistentData().m_128347_("z_knockback", 0.0D);
/* 196 */       BulletDomainHit2Procedure.execute(world, entity);
/*     */     } else {
/* 198 */       entity.getPersistentData().m_128379_("Stop", true);
/*     */     } 
/* 200 */     if (entity.getPersistentData().m_128459_("cnt1") > 120.0D && 
/* 201 */       !entity.m_9236_().m_5776_())
/* 202 */       entity.m_146870_(); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRyuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */