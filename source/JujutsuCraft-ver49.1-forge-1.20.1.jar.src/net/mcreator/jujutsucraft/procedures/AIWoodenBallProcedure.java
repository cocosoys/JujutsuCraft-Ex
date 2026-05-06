/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.level.block.Blocks;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class AIWoodenBallProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  17 */     if (entity == null)
/*     */       return; 
/*  19 */     boolean logic_a = false;
/*  20 */     boolean attack = false;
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
/*  35 */     double tick = 0.0D;
/*  36 */     Entity entity_a = null;
/*  37 */     if (entity.m_6084_()) {
/*  38 */       if (entity.getPersistentData().m_128459_("move") == 0.0D) {
/*  39 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  40 */           LogicOwnerExistProcedure.execute(world, entity)) {
/*  41 */           entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  42 */           if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  43 */             if (entity.getPersistentData().m_128459_("position_pitch") == 0.0D) {
/*  44 */               entity.getPersistentData().m_128347_("cnt_x", Math.max(entity.getPersistentData().m_128459_("cnt_x"), 2.0D));
/*     */             }
/*  46 */             if (entity.getPersistentData().m_128459_("cnt_x") == 0.0D) {
/*  47 */               if (entity_a.getPersistentData().m_128459_("skill") != 0.0D && 
/*  48 */                 entity_a.getPersistentData().m_128471_("attack")) {
/*  49 */                 entity.getPersistentData().m_128347_("cnt_x", 1.0D);
/*     */               }
/*     */             }
/*  52 */             else if (entity.getPersistentData().m_128459_("cnt_x") == 1.0D) {
/*  53 */               if (entity_a.getPersistentData().m_128459_("skill") == 0.0D) {
/*  54 */                 entity.getPersistentData().m_128347_("cnt_x", 2.0D);
/*     */               }
/*     */             } else {
/*  57 */               entity.getPersistentData().m_128347_("cnt_x", entity.getPersistentData().m_128459_("cnt_x") + 1.0D);
/*  58 */               if (entity.getPersistentData().m_128459_("cnt_x") > 10.0D) {
/*  59 */                 ResetCounterProcedure.execute(entity);
/*  60 */                 entity.getPersistentData().m_128347_("cnt_x", 0.0D);
/*  61 */                 entity.getPersistentData().m_128347_("cnt_x2", entity.getPersistentData().m_128459_("cnt_x2") + 1.0D);
/*  62 */                 entity.getPersistentData().m_128347_("move", entity.getPersistentData().m_128459_("cnt_x2"));
/*     */                 
/*  64 */                 Entity entity1 = entity;
/*  65 */                 if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  66 */                   entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), 
/*  67 */                         (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1.m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "data merge entity @s {NoAI:1b}");
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             
/*  72 */             logic_a = true;
/*  73 */             yaw = entity_a.m_146908_();
/*  74 */             pitch = entity_a.m_146909_();
/*  75 */             x_power = entity.m_20185_();
/*  76 */             y_power = entity.m_20186_();
/*  77 */             z_power = entity.m_20189_();
/*  78 */             x_target = entity_a.m_20185_() + Math.cos(Math.toRadians(yaw + 90.0D + entity.getPersistentData().m_128459_("position_yaw"))) * 5.0D;
/*  79 */             y_target = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D + entity.getPersistentData().m_128459_("position_pitch");
/*  80 */             z_target = entity_a.m_20189_() + Math.sin(Math.toRadians(yaw + 90.0D + entity.getPersistentData().m_128459_("position_yaw"))) * 5.0D;
/*  81 */             if (Math.abs(x_target - x_power) > 0.5D) {
/*  82 */               x_target = x_power + ((x_power > x_target) ? -0.5D : 0.5D);
/*     */             }
/*  84 */             if (Math.abs(y_target - y_power) > 0.5D) {
/*  85 */               y_target = y_power + ((y_power > y_target) ? -0.5D : 0.5D);
/*     */             }
/*  87 */             if (Math.abs(z_target - z_power) > 0.5D) {
/*  88 */               z_target = z_power + ((z_power > z_target) ? -0.5D : 0.5D);
/*     */             }
/*     */             
/*  91 */             Entity _ent = entity;
/*  92 */             _ent.m_6021_(x_target, y_target, z_target);
/*  93 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  94 */               _serverPlayer.f_8906_.m_9774_(x_target, y_target, z_target, _ent.m_146908_(), _ent.m_146909_()); }
/*     */             
/*  96 */             entity.m_20256_(new Vec3(entity_a.m_20184_().m_7096_(), entity_a.m_20096_() ? 0.0D : entity_a.m_20184_().m_7098_(), entity_a.m_20184_().m_7094_()));
/*     */             
/*  98 */             _ent = entity;
/*  99 */             _ent.m_146922_(entity_a.m_146908_());
/* 100 */             _ent.m_146926_(entity_a.m_146909_());
/* 101 */             _ent.m_5618_(_ent.m_146908_());
/* 102 */             _ent.m_5616_(_ent.m_146908_());
/* 103 */             _ent.f_19859_ = _ent.m_146908_();
/* 104 */             _ent.f_19860_ = _ent.m_146909_();
/* 105 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 106 */               _entity.f_20884_ = _entity.m_146908_();
/* 107 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */           
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 113 */         if (!logic_a)
/*     */         {
/* 115 */           Entity _ent = entity;
/* 116 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 117 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 118 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*     */           }
/*     */         }
/*     */       
/*     */       }
/* 123 */       else if (entity.getPersistentData().m_128459_("move") < 5.0D) {
/* 124 */         AIWoodenBall1Procedure.execute(world, entity);
/*     */       } else {
/* 126 */         AIWoodenBall1Procedure.execute(world, entity);
/* 127 */         if (entity.getPersistentData().m_128459_("move") == 0.0D)
/*     */         {
/* 129 */           Entity _ent = entity;
/* 130 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 131 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 132 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*     */           }
/*     */         }
/*     */       
/*     */       } 
/*     */     } else {
/*     */       
/* 139 */       world.m_46796_(2001, BlockPos.m_274561_(x, y + entity.m_20206_() * 0.5D, z), Block.m_49956_(Blocks.f_49999_.m_49966_()));
/* 140 */       if (!entity.m_9236_().m_5776_())
/* 141 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIWoodenBallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */