/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ public class AITrueSphere1Procedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  16 */     if (entity == null)
/*     */       return; 
/*  18 */     boolean logic_a = false;
/*  19 */     boolean attack = false;
/*  20 */     Entity entity_a = null;
/*  21 */     double x_pos = 0.0D;
/*  22 */     double y_pos = 0.0D;
/*  23 */     double z_pos = 0.0D;
/*  24 */     double yaw = 0.0D;
/*  25 */     double pitch = 0.0D;
/*  26 */     double x_power = 0.0D;
/*  27 */     double y_power = 0.0D;
/*  28 */     double z_power = 0.0D;
/*  29 */     double x_target = 0.0D;
/*  30 */     double y_target = 0.0D;
/*  31 */     double z_target = 0.0D;
/*  32 */     double yaw_cal = 0.0D;
/*  33 */     double pitch_cal = 0.0D;
/*  34 */     double move_power = 0.0D;
/*  35 */     double dis = 0.0D;
/*  36 */     double tick = 0.0D;
/*  37 */     double z_fix = 0.0D;
/*  38 */     double num1 = 0.0D;
/*  39 */     double x_fix = 0.0D;
/*  40 */     double y_fix = 0.0D;
/*  41 */     double old_distance = 0.0D;
/*  42 */     double distance = 0.0D;
/*  43 */     double num2 = 0.0D;
/*  44 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  45 */     dis = (entity.m_20205_() * 1.0F);
/*  46 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  47 */       entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  48 */       entity.getPersistentData().m_128347_("x_pos", entity
/*  49 */           .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_());
/*  50 */       entity.getPersistentData().m_128347_("y_pos", entity
/*  51 */           .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_());
/*  52 */       entity.getPersistentData().m_128347_("z_pos", entity
/*  53 */           .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
/*  54 */       entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_pos") + (entity.m_20154_()).f_82479_);
/*  55 */       entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_pos") + (entity.m_20154_()).f_82480_);
/*  56 */       entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_pos") + (entity.m_20154_()).f_82481_);
/*  57 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  58 */         LogicOwnerExistProcedure.execute(world, entity)) {
/*  59 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  60 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  61 */           Mob _mobEnt = (Mob)entity_a; if ((entity_a instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  62 */             Mob mob1 = (Mob)entity_a; x_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  63 */             Mob mob2 = (Mob)entity_a; mob1 = (Mob)entity_a; y_pos = ((entity_a instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  64 */             mob1 = (Mob)entity_a; z_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*     */           } else {
/*     */             
/*  67 */             x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */             
/*  69 */             y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */             
/*  71 */             z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(32.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/*     */           } 
/*  73 */           RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*  74 */           entity.getPersistentData().m_128347_("x_pos", x_pos);
/*  75 */           entity.getPersistentData().m_128347_("y_pos", y_pos);
/*  76 */           entity.getPersistentData().m_128347_("z_pos", z_pos);
/*  77 */           entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_pos") + (entity.m_20154_()).f_82479_);
/*  78 */           entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_pos") + (entity.m_20154_()).f_82480_);
/*  79 */           entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_pos") + (entity.m_20154_()).f_82481_);
/*     */         } 
/*     */       } 
/*     */       
/*  83 */       logic_a = false;
/*  84 */       x_pos = entity.m_20185_();
/*  85 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  86 */       z_pos = entity.m_20189_();
/*  87 */       x_power = (entity.m_20154_()).f_82479_ * 4.0D;
/*  88 */       y_power = (entity.m_20154_()).f_82480_ * 4.0D;
/*  89 */       z_power = (entity.m_20154_()).f_82481_ * 4.0D;
/*  90 */       for (int index0 = 0; index0 < 10; index0++) {
/*  91 */         x_pos += x_power;
/*  92 */         y_pos += y_power;
/*  93 */         z_pos += z_power;
/*     */         
/*  95 */         Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/*  96 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(5.0D), e -> true);
/*  97 */         for (Entity entityiterator : _entfound) {
/*  98 */           if (entity != entityiterator && 
/*  99 */             LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 100 */             logic_a = true;
/* 101 */             entity.getPersistentData().m_128347_("x_pos", entityiterator.m_20185_());
/* 102 */             entity.getPersistentData().m_128347_("y_pos", entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D);
/* 103 */             entity.getPersistentData().m_128347_("z_pos", entityiterator.m_20189_());
/* 104 */             entity.getPersistentData().m_128347_("x_power", entityiterator.m_20185_());
/* 105 */             entity.getPersistentData().m_128347_("y_power", entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D);
/* 106 */             entity.getPersistentData().m_128347_("z_power", entityiterator.m_20189_());
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */         
/* 112 */         if (logic_a) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/* 117 */     if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/* 118 */       x_pos = entity.getPersistentData().m_128459_("x_pos");
/* 119 */       y_pos = entity.getPersistentData().m_128459_("y_pos");
/* 120 */       z_pos = entity.getPersistentData().m_128459_("z_pos");
/* 121 */       RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 122 */       x_power = (entity.m_20154_()).f_82479_ * 1.0D;
/* 123 */       y_power = (entity.m_20154_()).f_82480_ * 1.0D;
/* 124 */       z_power = (entity.m_20154_()).f_82481_ * 1.0D;
/* 125 */       old_distance = 9999.0D;
/* 126 */       for (int index1 = 0; index1 < 2; index1++) {
/* 127 */         distance = Math.sqrt(Math.pow(entity.m_20185_() - x_pos, 2.0D) + Math.pow(entity.m_20186_() - y_pos, 2.0D) + Math.pow(entity.m_20189_() - z_pos, 2.0D));
/* 128 */         if (distance > old_distance || distance < dis) {
/* 129 */           entity.getPersistentData().m_128347_("cnt2", 2.0D);
/* 130 */           entity.getPersistentData().m_128347_("cnt_bullet_hit", 15.0D);
/* 131 */           BulletDomainHit2Procedure.execute(world, entity);
/*     */           break;
/*     */         } 
/* 134 */         logic_a = entity.m_5830_();
/*     */         
/* 136 */         Entity _ent = entity;
/* 137 */         _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_());
/* 138 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 139 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 141 */         if (entity.m_5830_() && !logic_a) {
/*     */           
/* 143 */           _ent = entity;
/* 144 */           _ent.m_6021_(entity.m_20185_() - x_power, entity.m_20186_(), entity.m_20189_());
/* 145 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 146 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_() - x_power, entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/*     */         } 
/*     */         
/* 150 */         _ent = entity;
/* 151 */         _ent.m_6021_(entity.m_20185_(), entity.m_20186_() + y_power, entity.m_20189_());
/* 152 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 153 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() + y_power, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 155 */         if (entity.m_5830_() && !logic_a) {
/*     */           
/* 157 */           _ent = entity;
/* 158 */           _ent.m_6021_(entity.m_20185_(), entity.m_20186_() - y_power, entity.m_20189_());
/* 159 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 160 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() - y_power, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/*     */         } 
/*     */         
/* 164 */         _ent = entity;
/* 165 */         _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() + z_power);
/* 166 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 167 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 169 */         if (entity.m_5830_() && !logic_a) {
/*     */           
/* 171 */           _ent = entity;
/* 172 */           _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() - z_power);
/* 173 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 174 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() - z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/*     */         } 
/* 177 */         old_distance = distance;
/*     */       } 
/*     */       
/* 180 */       entity.getPersistentData().m_128347_("x_power", x_power);
/* 181 */       entity.getPersistentData().m_128347_("y_power", y_power);
/* 182 */       entity.getPersistentData().m_128347_("z_power", z_power);
/*     */     } 
/* 184 */     if (entity.getPersistentData().m_128459_("cnt2") > 1.0D) {
/* 185 */       x_power = entity.getPersistentData().m_128459_("x_power") * 1.0D;
/* 186 */       y_power = entity.getPersistentData().m_128459_("y_power") * 1.0D;
/* 187 */       z_power = entity.getPersistentData().m_128459_("z_power") * 1.0D;
/* 188 */       for (int index2 = 0; index2 < 2; index2++) {
/* 189 */         logic_a = entity.m_5830_();
/*     */         
/* 191 */         Entity _ent = entity;
/* 192 */         _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_());
/* 193 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 194 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 196 */         if (entity.m_5830_() && !logic_a) {
/*     */           
/* 198 */           _ent = entity;
/* 199 */           _ent.m_6021_(entity.m_20185_() - x_power, entity.m_20186_(), entity.m_20189_());
/* 200 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 201 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_() - x_power, entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/*     */         } 
/*     */         
/* 205 */         _ent = entity;
/* 206 */         _ent.m_6021_(entity.m_20185_(), entity.m_20186_() + y_power, entity.m_20189_());
/* 207 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 208 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() + y_power, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 210 */         if (entity.m_5830_() && !logic_a) {
/*     */           
/* 212 */           _ent = entity;
/* 213 */           _ent.m_6021_(entity.m_20185_(), entity.m_20186_() - y_power, entity.m_20189_());
/* 214 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 215 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() - y_power, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/*     */         } 
/*     */         
/* 219 */         _ent = entity;
/* 220 */         _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() + z_power);
/* 221 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 222 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/* 224 */         if (entity.m_5830_() && !logic_a) {
/*     */           
/* 226 */           _ent = entity;
/* 227 */           _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() - z_power);
/* 228 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 229 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_() - z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/*     */         } 
/*     */       } 
/* 233 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/* 234 */       if (entity.getPersistentData().m_128459_("cnt2") > 10.0D) {
/* 235 */         entity.getPersistentData().m_128347_("move", 0.0D);
/*     */       }
/* 237 */       entity.getPersistentData().m_128347_("cnt_bullet_hit", 15.0D);
/* 238 */       BulletDomainHit2Procedure.execute(world, entity);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITrueSphere1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */