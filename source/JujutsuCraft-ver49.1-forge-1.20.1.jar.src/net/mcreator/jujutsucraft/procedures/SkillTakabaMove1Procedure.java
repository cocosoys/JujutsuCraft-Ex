/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ 
/*     */ public class SkillTakabaMove1Procedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  14 */     if (entity == null)
/*     */       return; 
/*  16 */     boolean logic_a = false;
/*  17 */     double x_pos = 0.0D;
/*  18 */     double y_pos = 0.0D;
/*  19 */     double z_pos = 0.0D;
/*  20 */     double yaw = 0.0D;
/*  21 */     double picth = 0.0D;
/*  22 */     double CNT6 = 0.0D;
/*  23 */     double tick = 0.0D;
/*  24 */     double x_power = 0.0D;
/*  25 */     double y_power = 0.0D;
/*  26 */     double z_power = 0.0D;
/*  27 */     double dis = 0.0D;
/*  28 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  29 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  30 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  31 */         Mob mob = (Mob)entity;
/*  32 */         mob = (Mob)entity;
/*  33 */         mob = (Mob)entity; mob = (Mob)entity;
/*  34 */         mob = (Mob)entity;
/*  35 */         x_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123341_();
/*  36 */         mob = (Mob)entity;
/*  37 */         mob = (Mob)entity;
/*  38 */         mob = (Mob)entity; mob = (Mob)entity;
/*  39 */         mob = (Mob)entity;
/*  40 */         y_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123342_();
/*  41 */         mob = (Mob)entity;
/*  42 */         mob = (Mob)entity;
/*  43 */         mob = (Mob)entity; mob = (Mob)entity;
/*  44 */         mob = (Mob)entity;
/*  45 */         z_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123343_();
/*     */       } else {
/*  47 */         x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  48 */         y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  49 */         z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*     */       } 
/*  51 */       logic_a = false;
/*  52 */       for (int index0 = 0; index0 < 255; index0++) {
/*  53 */         if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/*  54 */           logic_a = true;
/*     */           break;
/*     */         } 
/*  57 */         y_pos--;
/*     */       } 
/*  59 */       y_pos = y_pos - 1.0D - entity.m_20206_();
/*  60 */       if (logic_a) {
/*     */         
/*  62 */         Entity _ent = entity;
/*  63 */         _ent.m_6021_(x_pos, y_pos, z_pos);
/*  64 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  65 */           _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/*  67 */         entity.getPersistentData().m_128347_("cnt1", 0.0D);
/*  68 */         entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*     */       }
/*  70 */       else if (entity.getPersistentData().m_128459_("cnt1") > 20.0D) {
/*  71 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       } 
/*     */     } 
/*     */     
/*  75 */     if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/*  76 */       x_power = 0.0D;
/*  77 */       y_power = 0.3D;
/*  78 */       z_power = 0.0D;
/*  79 */       if (entity.getPersistentData().m_128459_("cnt1") < 5.0D) {
/*  80 */         if (entity.getPersistentData().m_128459_("cnt1") == 0.0D) {
/*  81 */           x_pos = x;
/*  82 */           y_pos = y;
/*  83 */           z_pos = z;
/*  84 */           for (int index1 = 0; index1 < 16; index1++) {
/*  85 */             if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_() && !world.m_8055_(BlockPos.m_274561_(x_pos + x_power, y_pos + y_power, z_pos + z_power)).m_60815_()) {
/*  86 */               world.m_46796_(2001, BlockPos.m_274561_(x_pos + x_power, y_pos + y_power, z_pos + z_power), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos))));
/*     */               break;
/*     */             } 
/*  89 */             x_pos += x_power;
/*  90 */             y_pos += y_power;
/*  91 */             z_pos += z_power;
/*     */           }
/*     */         
/*     */         }
/*     */       
/*  96 */       } else if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/*  97 */         logic_a = false;
/*  98 */         x_pos = x;
/*  99 */         y_pos = y;
/* 100 */         z_pos = z;
/* 101 */         for (int index2 = 0; index2 < 3; index2++) {
/* 102 */           entity.getPersistentData().m_128347_("Damage", 10.0D);
/* 103 */           entity.getPersistentData().m_128347_("knockback", 2.0D);
/* 104 */           entity.getPersistentData().m_128347_("Range", 3.0D);
/* 105 */           RangeAttackProcedure.execute(world, x_pos, y_pos + entity.m_20206_() * 0.5D, z_pos, entity);
/* 106 */           x_pos += x_power;
/* 107 */           y_pos += y_power;
/* 108 */           z_pos += z_power;
/*     */           
/* 110 */           Entity _ent = entity;
/* 111 */           _ent.m_6021_(x_pos, y_pos, z_pos);
/* 112 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 113 */             _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/* 115 */           if (entity.getPersistentData().m_128459_("cnt1") >= 9.0D && 
/* 116 */             !world.m_8055_(BlockPos.m_274561_(x_pos - x_power, y_pos - y_power, z_pos - z_power)).m_60815_()) {
/* 117 */             logic_a = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 122 */         if (logic_a) {
/* 123 */           x_pos = x;
/* 124 */           y_pos = y;
/* 125 */           z_pos = z;
/* 126 */           for (int index3 = 0; index3 < 16; index3++) {
/* 127 */             x_pos -= x_power;
/* 128 */             y_pos -= y_power;
/* 129 */             z_pos -= z_power;
/* 130 */             if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 131 */               world.m_46796_(2001, BlockPos.m_274561_(x_pos, y_pos, z_pos), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos))));
/*     */               break;
/*     */             } 
/*     */           } 
/* 135 */           entity.getPersistentData().m_128347_("cnt3", 1.0D);
/*     */         } 
/* 137 */         logic_a = true;
/*     */       } else {
/* 139 */         entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 140 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillTakabaMove1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */