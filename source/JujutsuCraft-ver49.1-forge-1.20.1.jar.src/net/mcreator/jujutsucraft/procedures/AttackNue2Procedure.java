/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class AttackNue2Procedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  23 */     if (entity == null)
/*     */       return; 
/*  25 */     boolean logic_a = false;
/*  26 */     ItemStack item_a = ItemStack.f_41583_;
/*  27 */     double y_pos = 0.0D;
/*  28 */     double z_pos = 0.0D;
/*  29 */     double x_pos = 0.0D;
/*  30 */     double dis = 0.0D;
/*  31 */     double picth = 0.0D;
/*  32 */     double yaw = 0.0D;
/*  33 */     double HP = 0.0D;
/*  34 */     entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  35 */     if (entity.getPersistentData().m_128459_("cnt2") % 3.0D == 1.0D) {
/*  36 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*     */     }
/*  38 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  39 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  40 */      if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  41 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 5, false, false));  }
/*  42 */      if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  43 */       dis = 0.0D;
/*  44 */       for (int index0 = 0; index0 < 32; index0++) {
/*  45 */         x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  46 */         y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  47 */         z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*  48 */         logic_a = false;
/*     */         
/*  50 */         Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/*  51 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(Math.min(4.0D + dis, 16.0D) / 2.0D), e -> true);
/*  52 */         for (Entity entityiterator : _entfound) {
/*  53 */           if (entity != entityiterator && 
/*  54 */             LogicAttackProcedure.execute(world, entity, entityiterator)) {
/*  55 */             logic_a = true;
/*     */ 
/*     */             
/*  58 */             x_pos = entityiterator.m_9236_().m_45547_(new ClipContext(entityiterator.m_20299_(1.0F), entityiterator.m_20299_(1.0F).m_82549_(entityiterator.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entityiterator)).m_82425_().m_123341_();
/*     */ 
/*     */             
/*  61 */             y_pos = entityiterator.m_9236_().m_45547_(new ClipContext(entityiterator.m_20299_(1.0F), entityiterator.m_20299_(1.0F).m_82549_(entityiterator.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entityiterator)).m_82425_().m_123342_();
/*     */ 
/*     */             
/*  64 */             z_pos = entityiterator.m_9236_().m_45547_(new ClipContext(entityiterator.m_20299_(1.0F), entityiterator.m_20299_(1.0F).m_82549_(entityiterator.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entityiterator)).m_82425_().m_123343_();
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */         
/*  70 */         if (logic_a) {
/*     */           break;
/*     */         }
/*  73 */         dis += 2.0D;
/*     */       } 
/*  75 */       entity.getPersistentData().m_128347_("x_pos", x_pos);
/*  76 */       entity.getPersistentData().m_128347_("y_pos", y_pos);
/*  77 */       entity.getPersistentData().m_128347_("z_pos", z_pos);
/*  78 */       x_pos = entity.getPersistentData().m_128459_("x_pos");
/*  79 */       y_pos = entity.getPersistentData().m_128459_("y_pos");
/*  80 */       z_pos = entity.getPersistentData().m_128459_("z_pos");
/*  81 */     } else if (entity.getPersistentData().m_128459_("cnt1") <= 3.0D) {
/*  82 */       x_pos = entity.getPersistentData().m_128459_("x_pos") + (Math.random() - 0.5D) * 48.0D;
/*  83 */       y_pos = entity.getPersistentData().m_128459_("y_pos") + (Math.random() - 0.5D) * 48.0D;
/*  84 */       z_pos = entity.getPersistentData().m_128459_("z_pos") + (Math.random() - 0.5D) * 48.0D;
/*  85 */     } else if (entity.getPersistentData().m_128459_("cnt1") <= 6.0D) {
/*  86 */       x_pos = entity.m_20185_() + (Math.random() - 0.5D) * 64.0D;
/*  87 */       y_pos = entity.m_20186_() + (Math.random() - 0.5D) * 64.0D;
/*  88 */       z_pos = entity.m_20189_() + (Math.random() - 0.5D) * 64.0D;
/*     */     } 
/*  90 */     if (entity.getPersistentData().m_128459_("cnt1") <= 6.0D) {
/*  91 */       if (entity.getPersistentData().m_128459_("cnt1") > 3.0D && 
/*  92 */         !world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/*  93 */         for (int index1 = 0; index1 < 16 && 
/*  94 */           !world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_(); index1++) {
/*  95 */           y_pos--;
/*     */         }
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 102 */       if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 103 */         for (int index2 = 0; index2 < 16 && 
/* 104 */           world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_(); index2++) {
/* 105 */           y_pos++;
/*     */         }
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 111 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 112 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.THUNDER_IMPACT.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 113 */         if (entityinstance != null) {
/* 114 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 115 */           SetRangedAmmoProcedure.execute(entity, entityinstance);
/* 116 */           _serverLevel.m_7967_(entityinstance);
/*     */         }  }
/*     */     
/* 119 */     } else if (entity.getPersistentData().m_128459_("cnt1") > 25.0D) {
/* 120 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackNue2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */