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
/*     */ public class ChosoDomainExpansionProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  18 */     if (entity == null)
/*     */       return; 
/*  20 */     double x_pos = 0.0D;
/*  21 */     double pitch = 0.0D;
/*  22 */     double y_pos = 0.0D;
/*  23 */     double z_pos = 0.0D;
/*  24 */     double yaw = 0.0D;
/*  25 */     double dis = 0.0D;
/*  26 */     dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  27 */     entity.getPersistentData().m_128347_("select", 10.0D);
/*  28 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  29 */     if (entity.getPersistentData().m_128459_("cnt1") > 33.0D) {
/*  30 */       if (entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  31 */         yaw = entity.m_146908_();
/*  32 */         pitch = entity.m_146909_();
/*  33 */         RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos_doma"), entity.getPersistentData().m_128459_("y_pos_doma"), entity.getPersistentData().m_128459_("z_pos_doma"), entity);
/*     */         
/*  35 */         Entity _ent = entity;
/*  36 */         _ent.m_146922_(entity.m_146908_());
/*  37 */         _ent.m_146926_(0.0F);
/*  38 */         _ent.m_5618_(_ent.m_146908_());
/*  39 */         _ent.m_5616_(_ent.m_146908_());
/*  40 */         _ent.f_19859_ = _ent.m_146908_();
/*  41 */         _ent.f_19860_ = _ent.m_146909_();
/*  42 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  43 */           _entity.f_20884_ = _entity.m_146908_();
/*  44 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */         
/*  48 */         x_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_());
/*     */         
/*  50 */         y_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_());
/*     */         
/*  52 */         z_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
/*  53 */         x_pos = entity.getPersistentData().m_128459_("x_pos_doma") + x_pos;
/*  54 */         y_pos = entity.getPersistentData().m_128459_("y_pos_doma") + y_pos;
/*  55 */         z_pos = entity.getPersistentData().m_128459_("z_pos_doma") + z_pos;
/*  56 */         if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  57 */           entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */         }
/*  59 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  60 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_HEART.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  61 */           if (entityinstance != null) {
/*  62 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             
/*  64 */             Entity entity1 = entityinstance;
/*  65 */             if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  66 */               entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1
/*  67 */                     .m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */             }
/*     */ 
/*     */             
/*  71 */             entity1 = entityinstance;
/*  72 */             entity1.m_146922_(entity.m_146908_());
/*  73 */             entity1.m_146926_(0.0F);
/*  74 */             entity1.m_5618_(entity1.m_146908_());
/*  75 */             entity1.m_5616_(entity1.m_146908_());
/*  76 */             entity1.f_19859_ = entity1.m_146908_();
/*  77 */             entity1.f_19860_ = entity1.m_146909_();
/*  78 */             if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  79 */               _entity.f_20884_ = _entity.m_146908_();
/*  80 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/*  83 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/*  84 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/*  85 */             _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */ 
/*     */         
/*  89 */         _ent = entity;
/*  90 */         _ent.m_146922_((float)yaw);
/*  91 */         _ent.m_146926_((float)pitch);
/*  92 */         _ent.m_5618_(_ent.m_146908_());
/*  93 */         _ent.m_5616_(_ent.m_146908_());
/*  94 */         _ent.f_19859_ = _ent.m_146908_();
/*  95 */         _ent.f_19860_ = _ent.m_146909_();
/*  96 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  97 */           _entity.f_20884_ = _entity.m_146908_();
/*  98 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/*     */       } 
/*     */     } else {
/*     */       
/* 104 */       Entity _ent = entity;
/* 105 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 106 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 107 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "effect give @s slowness 1 10 true");
/*     */       }
/*     */     } 
/*     */     
/* 111 */     PlayAnimationProcedure.execute(world, entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChosoDomainExpansionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */