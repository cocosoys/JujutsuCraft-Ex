/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AIMoonDregsMove1Procedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     boolean logic_a = false;
/*  27 */     boolean attack = false;
/*  28 */     Entity entity_a = null;
/*  29 */     double x_pos = 0.0D;
/*  30 */     double y_pos = 0.0D;
/*  31 */     double z_pos = 0.0D;
/*  32 */     double yaw = 0.0D;
/*  33 */     double pitch = 0.0D;
/*  34 */     double x_power = 0.0D;
/*  35 */     double y_power = 0.0D;
/*  36 */     double z_power = 0.0D;
/*  37 */     double x_target = 0.0D;
/*  38 */     double y_target = 0.0D;
/*  39 */     double z_target = 0.0D;
/*  40 */     double yaw_cal = 0.0D;
/*  41 */     double pitch_cal = 0.0D;
/*  42 */     double move_power = 0.0D;
/*  43 */     double dis = 0.0D;
/*  44 */     double tick = 0.0D;
/*  45 */     double z_fix = 0.0D;
/*  46 */     double num1 = 0.0D;
/*  47 */     double x_fix = 0.0D;
/*  48 */     double y_fix = 0.0D;
/*  49 */     double old_distance = 0.0D;
/*  50 */     double distance = 0.0D;
/*  51 */     double num2 = 0.0D;
/*  52 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  53 */     dis = (entity.m_20205_() * 2.0F);
/*  54 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  55 */       entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  56 */       entity.getPersistentData().m_128347_("x_pos", entity
/*  57 */           .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_());
/*  58 */       entity.getPersistentData().m_128347_("y_pos", entity
/*  59 */           .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_());
/*  60 */       entity.getPersistentData().m_128347_("z_pos", entity
/*  61 */           .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
/*  62 */       entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_pos") + (entity.m_20154_()).f_82479_);
/*  63 */       entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_pos") + (entity.m_20154_()).f_82480_);
/*  64 */       entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_pos") + (entity.m_20154_()).f_82481_);
/*  65 */       if (entity.getPersistentData().m_128459_("friend_num") != 0.0D && 
/*  66 */         LogicOwnerExistProcedure.execute(world, entity)) {
/*  67 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  68 */         if (entity.getPersistentData().m_128459_("friend_num") == entity_a.getPersistentData().m_128459_("friend_num")) {
/*  69 */           Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  70 */             Mob mob1 = (Mob)entity_a; x_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  71 */             Mob mob2 = (Mob)entity_a; mob1 = (Mob)entity_a; y_pos = ((entity_a instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  72 */             mob1 = (Mob)entity_a; z_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*     */           } else {
/*     */             
/*  75 */             x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */             
/*  77 */             y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */             
/*  79 */             z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/*     */           } 
/*  81 */           RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*  82 */           entity.getPersistentData().m_128347_("x_pos", x_pos);
/*  83 */           entity.getPersistentData().m_128347_("y_pos", y_pos);
/*  84 */           entity.getPersistentData().m_128347_("z_pos", z_pos);
/*  85 */           entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_pos") + (entity.m_20154_()).f_82479_);
/*  86 */           entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_pos") + (entity.m_20154_()).f_82480_);
/*  87 */           entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_pos") + (entity.m_20154_()).f_82481_);
/*     */         } 
/*     */       } 
/*     */       
/*  91 */       logic_a = false;
/*  92 */       x_pos = entity.m_20185_();
/*  93 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  94 */       z_pos = entity.m_20189_();
/*  95 */       x_power = (entity.m_20154_()).f_82479_ * 4.0D;
/*  96 */       y_power = (entity.m_20154_()).f_82480_ * 4.0D;
/*  97 */       z_power = (entity.m_20154_()).f_82481_ * 4.0D;
/*  98 */       for (int index0 = 0; index0 < 10; index0++) {
/*  99 */         x_pos += x_power;
/* 100 */         y_pos += y_power;
/* 101 */         z_pos += z_power;
/*     */         
/* 103 */         Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 104 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(5.0D), e -> true);
/* 105 */         for (Entity entityiterator : _entfound) {
/* 106 */           if (entity != entityiterator && 
/* 107 */             LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 108 */             logic_a = true;
/* 109 */             num1 = Math.toRadians(Math.random() * 720.0D);
/* 110 */             num2 = entityiterator.m_20205_() * 0.5D + dis * 4.0D;
/* 111 */             x_fix = Math.sin(num1) * num2;
/* 112 */             y_fix = (entityiterator.m_20206_() + 2.0F) * Math.random() + 1.0D;
/* 113 */             z_fix = Math.cos(num1) * num2;
/* 114 */             entity.getPersistentData().m_128347_("x_pos", entityiterator.m_20185_() + x_fix);
/* 115 */             entity.getPersistentData().m_128347_("y_pos", entityiterator.m_20186_() + y_fix);
/* 116 */             entity.getPersistentData().m_128347_("z_pos", entityiterator.m_20189_() + z_fix);
/* 117 */             entity.getPersistentData().m_128347_("x_power", entityiterator.m_20185_());
/* 118 */             entity.getPersistentData().m_128347_("y_power", entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D);
/* 119 */             entity.getPersistentData().m_128347_("z_power", entityiterator.m_20189_());
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */         
/* 125 */         if (logic_a) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/* 130 */     if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/* 131 */       RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 132 */       x_pos = entity.getPersistentData().m_128459_("x_pos");
/* 133 */       y_pos = entity.getPersistentData().m_128459_("y_pos");
/* 134 */       z_pos = entity.getPersistentData().m_128459_("z_pos");
/* 135 */       x_power = (entity.m_20154_()).f_82479_ * 1.0D;
/* 136 */       y_power = (entity.m_20154_()).f_82480_ * 1.0D;
/* 137 */       z_power = (entity.m_20154_()).f_82481_ * 1.0D;
/* 138 */       old_distance = 9999.0D;
/* 139 */       for (int index1 = 0; index1 < 3; index1++) {
/* 140 */         distance = Math.sqrt(Math.pow(entity.m_20185_() - x_pos, 2.0D) + Math.pow(entity.m_20186_() - y_pos, 2.0D) + Math.pow(entity.m_20189_() - z_pos, 2.0D));
/* 141 */         if (distance > old_distance || distance < dis) {
/* 142 */           entity.getPersistentData().m_128347_("cnt2", 2.0D);
/*     */           
/*     */           break;
/*     */         } 
/* 146 */         Entity _ent = entity;
/* 147 */         _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power);
/* 148 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 149 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 151 */         old_distance = distance;
/*     */       } 
/*     */     } 
/*     */     
/* 155 */     if (entity.getPersistentData().m_128459_("cnt2") > 1.0D) {
/* 156 */       RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_power"), entity.getPersistentData().m_128459_("y_power"), entity.getPersistentData().m_128459_("z_power"), entity);
/* 157 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/* 158 */       if (entity.getPersistentData().m_128459_("cnt2") > 10.0D) {
/* 159 */         entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 160 */         if (entity.getPersistentData().m_128459_("cnt3") <= 5.0D) {
/* 161 */           x_pos = entity.m_20185_();
/* 162 */           y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 163 */           z_pos = entity.m_20189_();
/* 164 */           if (entity.getPersistentData().m_128459_("cnt3") == 1.0D) {
/* 165 */             if (world instanceof Level) { Level _level = (Level)world;
/* 166 */               if (!_level.m_5776_()) {
/* 167 */                 _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.5F);
/*     */               } else {
/* 169 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.5F, false);
/*     */               }  }
/*     */             
/* 172 */             if (entity instanceof net.mcreator.jujutsucraft.entity.MoonDregsEntity) {
/* 173 */               PlayAnimationEntity2Procedure.execute(entity, "punch_both");
/*     */             }
/*     */           } 
/* 176 */           x_power = (entity.m_20154_()).f_82479_ * dis;
/* 177 */           y_power = (entity.m_20154_()).f_82480_ * dis;
/* 178 */           z_power = (entity.m_20154_()).f_82481_ * dis;
/* 179 */           for (int index2 = 0; index2 < (int)entity.getPersistentData().m_128459_("cnt3"); index2++) {
/* 180 */             x_pos += x_power;
/* 181 */             y_pos += y_power;
/* 182 */             z_pos += z_power;
/*     */           } 
/* 184 */           entity.getPersistentData().m_128347_("Damage", 12.0D);
/* 185 */           entity.getPersistentData().m_128347_("Range", dis * 2.0D);
/* 186 */           entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 187 */           entity.getPersistentData().m_128347_("projectile_type", 1.0D);
/* 188 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 189 */           if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 190 */             entity.getPersistentData().m_128347_("BlockRange", dis);
/* 191 */             entity.getPersistentData().m_128347_("BlockDamage", 2.0D);
/* 192 */             BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */           } 
/*     */         } 
/* 195 */         if (entity.getPersistentData().m_128459_("cnt3") > 20.0D)
/* 196 */           entity.getPersistentData().m_128347_("move", 0.0D); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMoonDregsMove1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */