/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ public class AttackGreatSerpentProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  22 */     if (entity == null)
/*     */       return; 
/*  24 */     boolean logic_a = false;
/*  25 */     double x_pos = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double z_pos = 0.0D;
/*  28 */     double entity_size = 0.0D;
/*  29 */     double picth = 0.0D;
/*  30 */     double yaw = 0.0D;
/*  31 */     entity_size = ReturnEntitySizeProcedure.execute(entity);
/*  32 */     entity.f_19789_ = 0.0F;
/*  33 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  34 */       entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */       
/*  36 */       Entity _ent = entity;
/*  37 */       _ent.m_6021_(x, y - 0.5D * entity_size, z);
/*  38 */       if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  39 */         _serverPlayer.f_8906_.m_9774_(x, y - 0.5D * entity_size, z, _ent.m_146908_(), _ent.m_146909_()); }
/*     */       
/*  41 */       y_pos = y + entity.m_20206_();
/*  42 */       for (int index0 = 0; index0 < 32; index0++) {
/*  43 */         if (!world.m_8055_(BlockPos.m_274561_(x, y_pos + 1.0D, z)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x, y_pos, z)).m_60815_()) {
/*  44 */           world.m_46796_(2001, BlockPos.m_274561_(x, y_pos + 0.5D, z), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x, y_pos, z))));
/*     */           break;
/*     */         } 
/*  47 */         y_pos--;
/*     */       } 
/*  49 */       if (world.m_8055_(BlockPos.m_274561_(x, y + entity.m_20206_() + 2.0D, z)).m_60815_() || y < 0.0D) {
/*  50 */         Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  51 */           Mob mob = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_20185_();
/*  52 */           mob = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_20186_();
/*  53 */           mob = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_20189_();
/*     */         } else {
/*     */           
/*  56 */           x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(16.0D * entity_size)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*     */           
/*  58 */           y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(16.0D * entity_size)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*     */           
/*  60 */           z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(16.0D * entity_size)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*     */         } 
/*  62 */         for (int index1 = 0; index1 < 128; index1++) {
/*  63 */           if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/*  64 */             y_pos -= 12.0D * entity_size;
/*     */             break;
/*     */           } 
/*  67 */           y_pos -= 1.0D * entity_size;
/*     */         } 
/*     */         
/*  70 */         Entity entity1 = entity;
/*  71 */         entity1.m_6021_(x_pos, y_pos, z_pos);
/*  72 */         if (entity1 instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)entity1;
/*  73 */           _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, entity1.m_146908_(), entity1.m_146909_()); }
/*     */         
/*  75 */         entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*     */       } 
/*     */     } else {
/*  78 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  79 */       if (entity.getPersistentData().m_128459_("cnt1") < 3.0D) {
/*  80 */         entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  81 */         y_pos = y;
/*  82 */         for (int index2 = 0; index2 < 32; index2++) {
/*  83 */           if (!world.m_8055_(BlockPos.m_274561_(x, y_pos + 1.0D, z)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x, y_pos, z)).m_60815_()) {
/*  84 */             world.m_46796_(2001, BlockPos.m_274561_(x, y_pos + 0.5D, z), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x, y_pos, z))));
/*     */             break;
/*     */           } 
/*  87 */           y_pos++;
/*     */         } 
/*  89 */       } else if (entity.getPersistentData().m_128459_("cnt1") < 45.0D) {
/*  90 */         entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  91 */         if (entity.getPersistentData().m_128459_("cnt1") < 14.0D) {
/*  92 */           if (entity.getPersistentData().m_128459_("cnt1") < 12.0D) {
/*  93 */             if (world.m_8055_(BlockPos.m_274561_(x, y + entity.m_20206_() + 0.25D, z)).m_60815_()) {
/*     */               
/*  95 */               Entity _ent = entity;
/*  96 */               _ent.m_6021_(x, y + 1.5D * entity_size, z);
/*  97 */               if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  98 */                 _serverPlayer.f_8906_.m_9774_(x, y + 1.5D * entity_size, z, _ent.m_146908_(), _ent.m_146909_()); }
/*     */             
/*     */             } else {
/* 101 */               entity.m_20256_(new Vec3(0.0D, 1.5D, 0.0D));
/*     */             } 
/*     */           }
/* 104 */           y_pos = y;
/* 105 */           for (int index3 = 0; index3 < 32; index3++) {
/* 106 */             if (!world.m_8055_(BlockPos.m_274561_(x, y_pos + 1.0D, z)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x, y_pos, z)).m_60815_()) {
/* 107 */               if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 108 */                   _level.m_254849_(null, x, y_pos, z, 0.0F, Level.ExplosionInteraction.NONE);  }
/* 109 */                if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 110 */                 _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y_pos, z, (int)(10.0D * entity_size), 0.5D * entity_size, 0.5D * entity_size, 0.5D * entity_size, 0.5D); }
/* 111 */                if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 112 */                 _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x, y_pos, z, (int)(10.0D * entity_size), 0.5D * entity_size, 0.5D * entity_size, 0.5D * entity_size, 0.5D); }
/* 113 */                world.m_46796_(2001, BlockPos.m_274561_(x, y_pos + 0.5D, z), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x, y_pos, z))));
/*     */               break;
/*     */             } 
/* 116 */             y_pos--;
/*     */           } 
/*     */         } 
/*     */         
/* 120 */         Vec3 _center = new Vec3(x, y + entity.m_20206_(), z);
/* 121 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(3.0D * entity_size / 2.0D), e -> true);
/* 122 */         for (Entity entityiterator : _entfound) {
/* 123 */           if (entity != entityiterator && 
/* 124 */             LogicAttackProcedure.execute(world, entity, entityiterator) && entityiterator instanceof net.minecraft.world.entity.player.Player && 
/* 125 */             !entityiterator.m_20159_()) {
/* 126 */             entityiterator.m_20329_(entity);
/* 127 */             entity.getPersistentData().m_128347_("cnt3", 1.0D);
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 133 */         if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/* 134 */           entity.getPersistentData().m_128347_("knockback", 1.0D);
/*     */         } else {
/* 136 */           entity.getPersistentData().m_128347_("cnt3", 0.0D);
/*     */         } 
/* 138 */         entity.getPersistentData().m_128347_("Damage", 10.0D);
/* 139 */         entity.getPersistentData().m_128347_("Range", 3.0D * entity_size);
/* 140 */         entity.getPersistentData().m_128347_("effect", 1.0D);
/* 141 */         entity.getPersistentData().m_128379_("swing", true);
/* 142 */         entity.getPersistentData().m_128379_("attack", true);
/* 143 */         RangeAttackProcedure.execute(world, x, y + entity.m_20206_(), z, entity);
/*     */       } else {
/* 145 */         entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 146 */         if (entity.getPersistentData().m_128459_("cnt3") > 10.0D) {
/*     */           
/* 148 */           Vec3 _center = new Vec3(x, y + entity.m_20206_(), z);
/* 149 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(3.0D * entity_size / 2.0D), e -> true);
/* 150 */           for (Entity entityiterator : _entfound) {
/* 151 */             if (entityiterator.m_20202_() == entity) {
/* 152 */               logic_a = true;
/* 153 */               entityiterator.m_20260_(true);
/*     */             } 
/*     */           } 
/*     */           
/* 157 */           if (entity.getPersistentData().m_128459_("cnt3") > 20.0D && !logic_a) {
/* 158 */             entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 163 */     entity.getPersistentData().m_128347_("Damage", 0.0D);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackGreatSerpentProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */