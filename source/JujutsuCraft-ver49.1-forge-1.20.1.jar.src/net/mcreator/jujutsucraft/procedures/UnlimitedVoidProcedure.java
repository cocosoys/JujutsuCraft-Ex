/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class UnlimitedVoidProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     double x_pos = 0.0D;
/*  27 */     double pitch = 0.0D;
/*  28 */     double y_pos = 0.0D;
/*  29 */     double z_pos = 0.0D;
/*  30 */     double yaw = 0.0D;
/*  31 */     double dis = 0.0D;
/*  32 */     entity.getPersistentData().m_128347_("select", 2.0D);
/*  33 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  34 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D) {
/*  35 */       if (entity.getPersistentData().m_128459_("cnt1") == 1.0D && 
/*  36 */         world instanceof Level) { Level _level = (Level)world;
/*  37 */         if (!_level.m_5776_()) {
/*  38 */           _level.m_5594_(null, BlockPos.m_274561_(entity.getPersistentData().m_128459_("x_pos_doma"), entity.getPersistentData().m_128459_("y_pos_doma"), entity.getPersistentData().m_128459_("z_pos_doma")), (SoundEvent)ForgeRegistries.SOUND_EVENTS
/*  39 */               .getValue(new ResourceLocation("jujutsucraft:slow_motion_end")), SoundSource.NEUTRAL, 3.0F, 1.0F);
/*     */         } else {
/*  41 */           _level.m_7785_(entity.getPersistentData().m_128459_("x_pos_doma"), entity.getPersistentData().m_128459_("y_pos_doma"), entity.getPersistentData().m_128459_("z_pos_doma"), (SoundEvent)ForgeRegistries.SOUND_EVENTS
/*  42 */               .getValue(new ResourceLocation("jujutsucraft:slow_motion_end")), SoundSource.NEUTRAL, 3.0F, 1.0F, false);
/*     */         }  }
/*     */ 
/*     */       
/*  46 */       dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  47 */       if (entity.getPersistentData().m_128459_("cnt1") > 33.0D && 
/*  48 */         entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  49 */         yaw = entity.m_146908_();
/*  50 */         pitch = entity.m_146909_();
/*  51 */         Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  52 */           Mob mob = (Mob)entity; mob = (Mob)entity;
/*  53 */           mob = (Mob)entity; RotateEntityProcedure.execute(((entity instanceof Mob) ? mob.m_5448_() : null).m_20185_(), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20186_(), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20189_(), entity);
/*     */         } else {
/*  55 */           RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos_doma"), entity.getPersistentData().m_128459_("y_pos_doma"), entity.getPersistentData().m_128459_("z_pos_doma"), entity);
/*     */         } 
/*     */         
/*  58 */         Entity _ent = entity;
/*  59 */         _ent.m_146922_(entity.m_146908_());
/*  60 */         _ent.m_146926_(0.0F);
/*  61 */         _ent.m_5618_(_ent.m_146908_());
/*  62 */         _ent.m_5616_(_ent.m_146908_());
/*  63 */         _ent.f_19859_ = _ent.m_146908_();
/*  64 */         _ent.f_19860_ = _ent.m_146909_();
/*  65 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  66 */           _entity.f_20884_ = _entity.m_146908_();
/*  67 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */         
/*  71 */         x_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_());
/*     */         
/*  73 */         y_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_());
/*     */         
/*  75 */         z_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
/*  76 */         x_pos = entity.getPersistentData().m_128459_("x_pos_doma") + x_pos;
/*  77 */         y_pos = entity.getPersistentData().m_128459_("y_pos_doma") + y_pos + 3.0D;
/*  78 */         z_pos = entity.getPersistentData().m_128459_("z_pos_doma") + z_pos;
/*  79 */         if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  80 */           entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */         }
/*  82 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  83 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_UNLIMITED_VOID.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  84 */           if (entityinstance != null) {
/*  85 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             
/*  87 */             Entity entity1 = entityinstance;
/*  88 */             if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  89 */               entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1
/*  90 */                     .m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */             }
/*     */ 
/*     */             
/*  94 */             entity1 = entityinstance;
/*  95 */             entity1.m_146922_(entity.m_146908_());
/*  96 */             entity1.m_146926_(0.0F);
/*  97 */             entity1.m_5618_(entity1.m_146908_());
/*  98 */             entity1.m_5616_(entity1.m_146908_());
/*  99 */             entity1.f_19859_ = entity1.m_146908_();
/* 100 */             entity1.f_19860_ = entity1.m_146909_();
/* 101 */             if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/* 102 */               _entity.f_20884_ = _entity.m_146908_();
/* 103 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/* 106 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 107 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 108 */             _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */ 
/*     */         
/* 112 */         _ent = entity;
/* 113 */         _ent.m_146922_((float)yaw);
/* 114 */         _ent.m_146926_((float)pitch);
/* 115 */         _ent.m_5618_(_ent.m_146908_());
/* 116 */         _ent.m_5616_(_ent.m_146908_());
/* 117 */         _ent.f_19859_ = _ent.m_146908_();
/* 118 */         _ent.f_19860_ = _ent.m_146909_();
/* 119 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 120 */           _entity.f_20884_ = _entity.m_146908_();
/* 121 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 127 */     PlayAnimationProcedure.execute(world, entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\UnlimitedVoidProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */