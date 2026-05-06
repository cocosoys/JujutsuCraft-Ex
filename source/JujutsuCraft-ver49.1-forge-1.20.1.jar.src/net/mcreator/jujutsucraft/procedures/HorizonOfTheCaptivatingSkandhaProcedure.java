/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class HorizonOfTheCaptivatingSkandhaProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  18 */     if (entity == null)
/*     */       return; 
/*  20 */     double x_center = 0.0D;
/*  21 */     double num1 = 0.0D;
/*  22 */     double z_center = 0.0D;
/*  23 */     double x_pos = 0.0D;
/*  24 */     double pitch = 0.0D;
/*  25 */     double y_center = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double z_pos = 0.0D;
/*  28 */     double yaw = 0.0D;
/*  29 */     double dis = 0.0D;
/*  30 */     double num2 = 0.0D;
/*  31 */     entity.getPersistentData().m_128347_("select", 8.0D);
/*  32 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  33 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D) {
/*  34 */       if (entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  35 */         if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  36 */           entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */         }
/*  38 */         dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  39 */         yaw = entity.m_146908_();
/*  40 */         pitch = entity.m_146909_();
/*  41 */         num1 = -80.0D;
/*  42 */         RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos_doma"), entity.getPersistentData().m_128459_("y_pos_doma"), entity.getPersistentData().m_128459_("z_pos_doma"), entity);
/*  43 */         num2 = entity.m_146908_();
/*     */ 
/*     */         
/*  46 */         x_center = entity.getPersistentData().m_128459_("x_pos_doma") + entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 0.4D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*     */ 
/*     */         
/*  49 */         y_center = entity.getPersistentData().m_128459_("y_pos_doma") + entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 0.4D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*     */ 
/*     */         
/*  52 */         z_center = entity.getPersistentData().m_128459_("z_pos_doma") + entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 0.4D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*  53 */         for (int index0 = 0; index0 < 8; index0++) {
/*     */           
/*  55 */           Entity entity1 = entity;
/*  56 */           entity1.m_146922_((float)(num2 + num1));
/*  57 */           entity1.m_146926_(0.0F);
/*  58 */           entity1.m_5618_(entity1.m_146908_());
/*  59 */           entity1.m_5616_(entity1.m_146908_());
/*  60 */           entity1.f_19859_ = entity1.m_146908_();
/*  61 */           entity1.f_19860_ = entity1.m_146909_();
/*  62 */           if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  63 */             _entity.f_20884_ = _entity.m_146908_();
/*  64 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  69 */           x_pos = x_center + entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 0.6D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  70 */           y_pos = y_center + 2.0D;
/*     */ 
/*     */           
/*  73 */           z_pos = z_center + entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis * 0.6D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*  74 */           for (int index1 = 0; index1 < 100; index1++) {
/*  75 */             if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/*  76 */               y_pos++;
/*  77 */             } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/*  78 */               y_pos--;
/*  79 */             } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/*  80 */               y_pos++;
/*     */               break;
/*     */             } 
/*     */           } 
/*  84 */           y_pos--;
/*  85 */           if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  86 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.PALM_TREE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  87 */             if (entityinstance != null) {
/*  88 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */               
/*  90 */               Entity entity2 = entityinstance;
/*  91 */               if (!entity2.m_9236_().m_5776_() && entity2.m_20194_() != null) {
/*  92 */                 entity2.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity2.m_20182_(), entity2.m_20155_(), (entity2.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity2.m_9236_() : null, 4, entity2
/*  93 */                       .m_7755_().getString(), entity2.m_5446_(), entity2.m_9236_().m_7654_(), entity2), "data merge entity @s {Invulnerable:1b}");
/*     */               }
/*     */ 
/*     */               
/*  97 */               entity2 = entityinstance;
/*  98 */               entity2.m_146922_(entity.m_146908_());
/*  99 */               entity2.m_146926_(0.0F);
/* 100 */               entity2.m_5618_(entity2.m_146908_());
/* 101 */               entity2.m_5616_(entity2.m_146908_());
/* 102 */               entity2.f_19859_ = entity2.m_146908_();
/* 103 */               entity2.f_19860_ = entity2.m_146909_();
/* 104 */               if (entity2 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity2;
/* 105 */                 _entity.f_20884_ = _entity.m_146908_();
/* 106 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/* 109 */               entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 110 */               entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 111 */               _serverLevel.m_7967_(entityinstance);
/*     */             }  }
/*     */           
/* 114 */           num1 += 22.0D;
/*     */         } 
/*     */         
/* 117 */         Entity _ent = entity;
/* 118 */         _ent.m_146922_((float)yaw);
/* 119 */         _ent.m_146926_((float)pitch);
/* 120 */         _ent.m_5618_(_ent.m_146908_());
/* 121 */         _ent.m_5616_(_ent.m_146908_());
/* 122 */         _ent.f_19859_ = _ent.m_146908_();
/* 123 */         _ent.f_19860_ = _ent.m_146909_();
/* 124 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 125 */           _entity.f_20884_ = _entity.m_146908_();
/* 126 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } 
/*     */       
/* 130 */       PlayAnimationProcedure.execute(world, entity);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HorizonOfTheCaptivatingSkandhaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */