/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.WoodenBall1Entity;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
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
/*     */ public class AIWoodenBall1Procedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     boolean logic_a = false;
/*  30 */     boolean attack = false;
/*  31 */     Entity entity_a = null;
/*  32 */     double x_pos = 0.0D;
/*  33 */     double y_pos = 0.0D;
/*  34 */     double z_pos = 0.0D;
/*  35 */     double yaw = 0.0D;
/*  36 */     double pitch = 0.0D;
/*  37 */     double x_power = 0.0D;
/*  38 */     double y_power = 0.0D;
/*  39 */     double z_power = 0.0D;
/*  40 */     double x_target = 0.0D;
/*  41 */     double y_target = 0.0D;
/*  42 */     double z_target = 0.0D;
/*  43 */     double yaw_cal = 0.0D;
/*  44 */     double pitch_cal = 0.0D;
/*  45 */     double move_power = 0.0D;
/*  46 */     double dis = 0.0D;
/*  47 */     double tick = 0.0D;
/*  48 */     double z_fix = 0.0D;
/*  49 */     double num1 = 0.0D;
/*  50 */     double x_fix = 0.0D;
/*  51 */     double y_fix = 0.0D;
/*  52 */     double old_distance = 0.0D;
/*  53 */     double distance = 0.0D;
/*  54 */     double num2 = 0.0D;
/*  55 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  56 */     dis = (entity.m_20205_() * 2.0F);
/*  57 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  58 */       entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  59 */       entity.getPersistentData().m_128347_("x_pos", entity
/*  60 */           .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_());
/*  61 */       entity.getPersistentData().m_128347_("y_pos", entity
/*  62 */           .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_());
/*  63 */       entity.getPersistentData().m_128347_("z_pos", entity
/*  64 */           .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
/*  65 */       entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_pos") + (entity.m_20154_()).f_82479_);
/*  66 */       entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_pos") + (entity.m_20154_()).f_82480_);
/*  67 */       entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_pos") + (entity.m_20154_()).f_82481_);
/*  68 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  69 */         LogicOwnerExistProcedure.execute(world, entity)) {
/*  70 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  71 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  72 */           Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  73 */             Mob mob1 = (Mob)entity_a; x_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  74 */             Mob mob2 = (Mob)entity_a; mob1 = (Mob)entity_a; y_pos = ((entity_a instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  75 */             mob1 = (Mob)entity_a; z_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*     */           } else {
/*     */             
/*  78 */             x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */             
/*  80 */             y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */             
/*  82 */             z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/*     */           } 
/*  84 */           RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*  85 */           entity.getPersistentData().m_128347_("x_pos", x_pos);
/*  86 */           entity.getPersistentData().m_128347_("y_pos", y_pos);
/*  87 */           entity.getPersistentData().m_128347_("z_pos", z_pos);
/*  88 */           entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_pos") + (entity.m_20154_()).f_82479_);
/*  89 */           entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_pos") + (entity.m_20154_()).f_82480_);
/*  90 */           entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_pos") + (entity.m_20154_()).f_82481_);
/*     */         } 
/*     */       } 
/*     */       
/*  94 */       logic_a = false;
/*  95 */       x_pos = entity.m_20185_();
/*  96 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  97 */       z_pos = entity.m_20189_();
/*  98 */       x_power = (entity.m_20154_()).f_82479_ * 4.0D;
/*  99 */       y_power = (entity.m_20154_()).f_82480_ * 4.0D;
/* 100 */       z_power = (entity.m_20154_()).f_82481_ * 4.0D;
/* 101 */       for (int index0 = 0; index0 < 10; index0++) {
/* 102 */         x_pos += x_power;
/* 103 */         y_pos += y_power;
/* 104 */         z_pos += z_power;
/*     */         
/* 106 */         Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 107 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(5.0D), e -> true);
/* 108 */         for (Entity entityiterator : _entfound) {
/* 109 */           if (entity != entityiterator && 
/* 110 */             LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 111 */             logic_a = true;
/* 112 */             num1 = Math.toRadians(Math.random() * 720.0D);
/* 113 */             num2 = entityiterator.m_20205_() * 0.5D + dis * 4.0D;
/* 114 */             x_fix = Math.sin(num1) * num2;
/* 115 */             y_fix = (entityiterator.m_20206_() + 2.0F) * Math.random() + 1.0D;
/* 116 */             z_fix = Math.cos(num1) * num2;
/* 117 */             entity.getPersistentData().m_128347_("x_pos", entityiterator.m_20185_() + x_fix);
/* 118 */             entity.getPersistentData().m_128347_("y_pos", entityiterator.m_20186_() + y_fix);
/* 119 */             entity.getPersistentData().m_128347_("z_pos", entityiterator.m_20189_() + z_fix);
/* 120 */             entity.getPersistentData().m_128347_("x_power", entityiterator.m_20185_());
/* 121 */             entity.getPersistentData().m_128347_("y_power", entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D);
/* 122 */             entity.getPersistentData().m_128347_("z_power", entityiterator.m_20189_());
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */         
/* 128 */         if (logic_a) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/* 133 */     if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/* 134 */       x_pos = entity.getPersistentData().m_128459_("x_pos");
/* 135 */       y_pos = entity.getPersistentData().m_128459_("y_pos");
/* 136 */       z_pos = entity.getPersistentData().m_128459_("z_pos");
/* 137 */       RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 138 */       x_power = (entity.m_20154_()).f_82479_ * 1.0D;
/* 139 */       y_power = (entity.m_20154_()).f_82480_ * 1.0D;
/* 140 */       z_power = (entity.m_20154_()).f_82481_ * 1.0D;
/* 141 */       old_distance = 9999.0D;
/* 142 */       for (int index1 = 0; index1 < 3; index1++) {
/* 143 */         distance = Math.sqrt(Math.pow(entity.m_20185_() - x_pos, 2.0D) + Math.pow(entity.m_20186_() - y_pos, 2.0D) + Math.pow(entity.m_20189_() - z_pos, 2.0D));
/* 144 */         if (distance > old_distance || distance < dis) {
/* 145 */           entity.getPersistentData().m_128347_("cnt2", 2.0D);
/* 146 */           entity.getPersistentData().m_128347_("cnt_bullet_hit", 15.0D);
/* 147 */           BulletDomainHit2Procedure.execute(world, entity);
/*     */           
/*     */           break;
/*     */         } 
/* 151 */         Entity _ent = entity;
/* 152 */         _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power);
/* 153 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 154 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 156 */         old_distance = distance;
/*     */       } 
/*     */     } 
/*     */     
/* 160 */     if (entity.getPersistentData().m_128459_("cnt2") > 1.0D) {
/* 161 */       RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_power"), entity.getPersistentData().m_128459_("y_power"), entity.getPersistentData().m_128459_("z_power"), entity);
/* 162 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/* 163 */       if (entity.getPersistentData().m_128459_("cnt2") > 10.0D) {
/* 164 */         entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 165 */         if (entity.getPersistentData().m_128459_("cnt3") <= 8.0D) {
/* 166 */           x_pos = entity.m_20185_();
/* 167 */           y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 168 */           z_pos = entity.m_20189_();
/* 169 */           if (entity.getPersistentData().m_128459_("cnt3") == 1.0D) {
/* 170 */             if (world instanceof Level) { Level _level = (Level)world;
/* 171 */               if (!_level.m_5776_()) {
/* 172 */                 _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.5F);
/*     */               } else {
/* 174 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.5F, false);
/*     */               }  }
/*     */             
/* 177 */             if (world instanceof Level) { Level _level = (Level)world;
/* 178 */               if (!_level.m_5776_()) {
/* 179 */                 _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.bamboo_wood.break")), SoundSource.NEUTRAL, 0.5F, 1.5F);
/*     */               } else {
/* 181 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.bamboo_wood.break")), SoundSource.NEUTRAL, 0.5F, 1.5F, false);
/*     */               }  }
/*     */             
/* 184 */             if (entity instanceof WoodenBall1Entity) {
/* 185 */               ((WoodenBall1Entity)entity).setAnimation("empty");
/*     */             }
/* 187 */             if (entity instanceof WoodenBall1Entity) {
/* 188 */               PlayAnimationEntity2Procedure.execute(entity, "attack");
/*     */             }
/*     */           } 
/* 191 */           x_power = (entity.m_20154_()).f_82479_ * dis;
/* 192 */           y_power = (entity.m_20154_()).f_82480_ * dis;
/* 193 */           z_power = (entity.m_20154_()).f_82481_ * dis;
/* 194 */           for (int index2 = 0; index2 < (int)entity.getPersistentData().m_128459_("cnt3"); index2++) {
/* 195 */             x_pos += x_power;
/* 196 */             y_pos += y_power;
/* 197 */             z_pos += z_power;
/*     */           } 
/* 199 */           entity.getPersistentData().m_128347_("Damage", 12.0D);
/* 200 */           entity.getPersistentData().m_128347_("Range", dis * 2.0D);
/* 201 */           entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 202 */           entity.getPersistentData().m_128347_("projectile_type", 1.0D);
/* 203 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 204 */           if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 205 */             entity.getPersistentData().m_128347_("BlockRange", dis);
/* 206 */             entity.getPersistentData().m_128347_("BlockDamage", 2.0D);
/* 207 */             BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */           } 
/*     */         } 
/* 210 */         if (entity.getPersistentData().m_128459_("cnt3") > 20.0D) {
/* 211 */           entity.getPersistentData().m_128347_("move", 0.0D);
/* 212 */           if (entity.getPersistentData().m_128459_("position_pitch") == 0.0D) {
/*     */             
/* 214 */             Entity _ent = entity;
/* 215 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 216 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 217 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s"); 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIWoodenBall1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */