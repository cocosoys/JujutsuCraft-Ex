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
/*     */ public class TimeCellMoonPalaceProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  18 */     if (entity == null)
/*     */       return; 
/*  20 */     double x_pos = 0.0D;
/*  21 */     double pitch = 0.0D;
/*  22 */     double y_pos = 0.0D;
/*  23 */     double z_pos = 0.0D;
/*  24 */     double yaw = 0.0D;
/*  25 */     double dis = 0.0D;
/*  26 */     entity.getPersistentData().m_128347_("select", 19.0D);
/*  27 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  28 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D && 
/*  29 */       entity.getPersistentData().m_128459_("cnt1") > 33.0D && 
/*  30 */       entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  31 */       dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  32 */       yaw = entity.m_146908_();
/*  33 */       pitch = entity.m_146909_();
/*  34 */       RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos_doma"), entity.getPersistentData().m_128459_("y_pos_doma"), entity.getPersistentData().m_128459_("z_pos_doma"), entity);
/*     */       
/*  36 */       Entity _ent = entity;
/*  37 */       _ent.m_146922_(entity.m_146908_());
/*  38 */       _ent.m_146926_(0.0F);
/*  39 */       _ent.m_5618_(_ent.m_146908_());
/*  40 */       _ent.m_5616_(_ent.m_146908_());
/*  41 */       _ent.f_19859_ = _ent.m_146908_();
/*  42 */       _ent.f_19860_ = _ent.m_146909_();
/*  43 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  44 */         _entity.f_20884_ = _entity.m_146908_();
/*  45 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */       
/*  49 */       x_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 10.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_());
/*     */       
/*  51 */       y_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 10.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_());
/*     */       
/*  53 */       z_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 10.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
/*  54 */       x_pos = entity.getPersistentData().m_128459_("x_pos_doma") + x_pos;
/*  55 */       y_pos = entity.getPersistentData().m_128459_("y_pos_doma") + y_pos;
/*  56 */       z_pos = entity.getPersistentData().m_128459_("z_pos_doma") + z_pos;
/*  57 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  58 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */       }
/*  60 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  61 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_TIME_CELL_MOON_PALACE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  62 */         if (entityinstance != null) {
/*  63 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */           
/*  65 */           Entity entity1 = entityinstance;
/*  66 */           if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  67 */             entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1
/*  68 */                   .m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */           }
/*     */ 
/*     */           
/*  72 */           entity1 = entityinstance;
/*  73 */           entity1.m_146922_(entity.m_146908_());
/*  74 */           entity1.m_146926_(0.0F);
/*  75 */           entity1.m_5618_(entity1.m_146908_());
/*  76 */           entity1.m_5616_(entity1.m_146908_());
/*  77 */           entity1.f_19859_ = entity1.m_146908_();
/*  78 */           entity1.f_19860_ = entity1.m_146909_();
/*  79 */           if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  80 */             _entity.f_20884_ = _entity.m_146908_();
/*  81 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/*  84 */           entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/*  85 */           entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/*  86 */           _serverLevel.m_7967_(entityinstance);
/*     */         }  }
/*     */ 
/*     */       
/*  90 */       _ent = entity;
/*  91 */       _ent.m_146922_((float)yaw);
/*  92 */       _ent.m_146926_((float)pitch);
/*  93 */       _ent.m_5618_(_ent.m_146908_());
/*  94 */       _ent.m_5616_(_ent.m_146908_());
/*  95 */       _ent.f_19859_ = _ent.m_146908_();
/*  96 */       _ent.f_19860_ = _ent.m_146909_();
/*  97 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  98 */         _entity.f_20884_ = _entity.m_146908_();
/*  99 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */     
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 105 */     PlayAnimationProcedure.execute(world, entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TimeCellMoonPalaceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */