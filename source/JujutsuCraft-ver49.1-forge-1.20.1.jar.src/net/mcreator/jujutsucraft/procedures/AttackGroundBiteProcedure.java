/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ public class AttackGroundBiteProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  21 */     if (entity == null)
/*     */       return; 
/*  23 */     boolean logic_a = false;
/*  24 */     double x_pos = 0.0D;
/*  25 */     double y_pos = 0.0D;
/*  26 */     double z_pos = 0.0D;
/*  27 */     double entity_height = 0.0D;
/*  28 */     double z_power = 0.0D;
/*  29 */     entity.f_19789_ = 0.0F;
/*  30 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  31 */     entity_height = (entity.m_20206_() * 5.0F + 1.0F);
/*  32 */     if (entity.getPersistentData().m_128459_("cnt2") <= 2.0D) {
/*  33 */       if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  34 */         if (entity.m_20096_()) {
/*  35 */           entity.getPersistentData().m_128347_("cnt1", 0.0D);
/*  36 */           entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  37 */           entity.getPersistentData().m_128347_("y_pos", y);
/*     */         }
/*  39 */         else if (entity.getPersistentData().m_128459_("cnt1") > 200.0D) {
/*  40 */           entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */         }
/*     */       
/*  43 */       } else if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/*  44 */         entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  45 */         entity.getPersistentData().m_128347_("cnt2", 2.0D);
/*     */       } else {
/*     */         
/*  48 */         Entity _ent = entity;
/*  49 */         _ent.m_6021_(x, y - 0.5D, z);
/*  50 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  51 */           _serverPlayer.f_8906_.m_9774_(x, y - 0.5D, z, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/*  53 */         y_pos = y - 1.0D;
/*  54 */         for (int index0 = 0; index0 < (int)Math.round(entity_height) && 
/*  55 */           y_pos <= entity.getPersistentData().m_128459_("y_pos"); index0++) {
/*     */ 
/*     */           
/*  58 */           if (world.m_8055_(BlockPos.m_274561_(x, y_pos, z)).m_60815_() && !world.m_8055_(BlockPos.m_274561_(x, y_pos + 1.0D, z)).m_60815_()) {
/*  59 */             world.m_46796_(2001, BlockPos.m_274561_(x, y_pos + 0.5D, z), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x, y_pos, z))));
/*     */             break;
/*     */           } 
/*  62 */           y_pos++;
/*     */         } 
/*  64 */         if (y < entity.getPersistentData().m_128459_("y_pos") - entity_height) {
/*  65 */           Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  66 */             Mob mob = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_20185_();
/*  67 */             mob = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_20186_();
/*  68 */             mob = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob.m_5448_() : null).m_20189_();
/*     */           } else {
/*  70 */             x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(16.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  71 */             y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(16.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  72 */             z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(16.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*     */           } 
/*  74 */           for (int index1 = 0; index1 < 255; index1++) {
/*  75 */             if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/*  76 */               entity.getPersistentData().m_128347_("y_pos", y_pos);
/*  77 */               y_pos -= entity_height;
/*     */               break;
/*     */             } 
/*  80 */             y_pos--;
/*     */           } 
/*     */           
/*  83 */           Entity entity1 = entity;
/*  84 */           entity1.m_6021_(x_pos, y_pos, z_pos);
/*  85 */           if (entity1 instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)entity1;
/*  86 */             _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, entity1.m_146908_(), entity1.m_146909_()); }
/*     */           
/*  88 */           entity.getPersistentData().m_128347_("cnt1", 0.0D);
/*  89 */           entity.getPersistentData().m_128347_("cnt2", 3.0D);
/*     */         }
/*     */       
/*     */       } 
/*  93 */     } else if (entity.getPersistentData().m_128459_("cnt2") == 3.0D) {
/*  94 */       if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade15Entity) {
/*  95 */         PlayAnimationEntity2Procedure.execute(entity, "right_arm_up");
/*     */       }
/*  97 */       entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */       
/*  99 */       Entity _ent = entity;
/* 100 */       _ent.m_6021_(x, y + 1.5D, z);
/* 101 */       if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 102 */         _serverPlayer.f_8906_.m_9774_(x, y + 1.5D, z, _ent.m_146908_(), _ent.m_146909_()); }
/*     */       
/* 104 */       y_pos = y;
/* 105 */       for (int index2 = 0; index2 < 6 && 
/* 106 */         world.m_8055_(BlockPos.m_274561_(x, y_pos, z)).m_60815_(); index2++) {
/*     */ 
/*     */         
/* 109 */         if (!world.m_8055_(BlockPos.m_274561_(x, y_pos + 1.0D, z)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x, y_pos, z)).m_60815_()) {
/* 110 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 111 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y_pos, z, 5, 0.5D, 0.5D, 0.5D, 0.5D); }
/* 112 */            if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 113 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x, y_pos, z, 5, 0.5D, 0.5D, 0.5D, 0.5D); }
/* 114 */            world.m_46796_(2001, BlockPos.m_274561_(x, y_pos + 0.5D, z), Block.m_49956_(world.m_8055_(BlockPos.m_274561_(x, y_pos, z))));
/*     */           break;
/*     */         } 
/* 117 */         y_pos--;
/*     */       } 
/* 119 */       entity.getPersistentData().m_128347_("Damage", 14.0D);
/* 120 */       entity.getPersistentData().m_128347_("knockback", 1.5D);
/* 121 */       entity.getPersistentData().m_128347_("Range", 3.0D * ReturnEntitySizeProcedure.execute(entity));
/* 122 */       entity.getPersistentData().m_128347_("effect", 1.0D);
/* 123 */       entity.getPersistentData().m_128379_("attack", true);
/* 124 */       RangeAttackProcedure.execute(world, x, y, z, entity);
/* 125 */       if (y > entity.getPersistentData().m_128459_("y_pos") + 2.0D) {
/* 126 */         entity.getPersistentData().m_128347_("cnt2", 4.0D);
/*     */       }
/* 128 */       if (entity.m_146909_() > -80.0F) {
/*     */         
/* 130 */         Entity entity1 = entity;
/* 131 */         if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/* 132 */           entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1
/* 133 */                 .m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "tp @s ~ ~ ~ ~ ~-20");
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 138 */       entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 139 */       if (entity.getPersistentData().m_128459_("cnt3") > 10.0D) {
/* 140 */         if (entity.getPersistentData().m_128459_("cnt3") > 20.0D) {
/* 141 */           entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */         }
/* 143 */         if (entity.m_146909_() < -10.0F)
/*     */         {
/* 145 */           Entity _ent = entity;
/* 146 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 147 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 148 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "tp @s ~ ~ ~ ~ ~10");
/*     */           }
/*     */         }
/* 151 */         else if (entity.m_146909_() > 10.0F)
/*     */         {
/* 153 */           Entity _ent = entity;
/* 154 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 155 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 156 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "tp @s ~ ~ ~ ~ ~-10");
/*     */           }
/*     */         }
/*     */       
/*     */       }
/* 161 */       else if (entity.m_146909_() > -80.0F) {
/*     */         
/* 163 */         Entity _ent = entity;
/* 164 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 165 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 166 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "tp @s ~ ~ ~ ~ ~-20");
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 173 */     entity.getPersistentData().m_128347_("Damage", 0.0D);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackGroundBiteProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */