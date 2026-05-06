/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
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
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AngelDomainExpansionProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     Entity entity_a = null;
/*  27 */     double x_pos = 0.0D;
/*  28 */     double pitch = 0.0D;
/*  29 */     double y_pos = 0.0D;
/*  30 */     double z_pos = 0.0D;
/*  31 */     double yaw = 0.0D;
/*  32 */     double dis = 0.0D;
/*  33 */     dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  34 */     entity.getPersistentData().m_128347_("select", 28.0D);
/*  35 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  36 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D && 
/*  37 */       entity.getPersistentData().m_128459_("cnt1") > 33.0D && 
/*  38 */       entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  39 */       if (world instanceof Level) { Level _level = (Level)world;
/*  40 */         if (!_level.m_5776_()) {
/*  41 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.bell.use")), SoundSource.NEUTRAL, 1.5F, 1.0F);
/*     */         } else {
/*  43 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.bell.use")), SoundSource.NEUTRAL, 1.5F, 1.0F, false);
/*     */         }  }
/*     */       
/*  46 */       yaw = entity.m_146908_();
/*  47 */       pitch = entity.m_146909_();
/*  48 */       RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos_doma"), entity.getPersistentData().m_128459_("y_pos_doma"), entity.getPersistentData().m_128459_("z_pos_doma"), entity);
/*     */       
/*  50 */       Entity _ent = entity;
/*  51 */       _ent.m_146922_(entity.m_146908_());
/*  52 */       _ent.m_146926_(0.0F);
/*  53 */       _ent.m_5618_(_ent.m_146908_());
/*  54 */       _ent.m_5616_(_ent.m_146908_());
/*  55 */       _ent.f_19859_ = _ent.m_146908_();
/*  56 */       _ent.f_19860_ = _ent.m_146909_();
/*  57 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  58 */         _entity.f_20884_ = _entity.m_146908_();
/*  59 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */       
/*  63 */       x_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_());
/*     */       
/*  65 */       z_pos = (entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis - 8.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
/*  66 */       x_pos = entity.getPersistentData().m_128459_("x_pos_doma") + x_pos;
/*  67 */       z_pos = entity.getPersistentData().m_128459_("z_pos_doma") + z_pos;
/*  68 */       y_pos = entity.getPersistentData().m_128459_("y_pos_doma");
/*  69 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  70 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */       }
/*  72 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  73 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_TEMPLE_MAIN.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  74 */         if (entityinstance != null) {
/*  75 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */           
/*  77 */           Entity entity1 = entityinstance;
/*  78 */           if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  79 */             entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1
/*  80 */                   .m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */           }
/*     */ 
/*     */           
/*  84 */           entity1 = entityinstance;
/*  85 */           entity1.m_146922_(entity.m_146908_());
/*  86 */           entity1.m_146926_(0.0F);
/*  87 */           entity1.m_5618_(entity1.m_146908_());
/*  88 */           entity1.m_5616_(entity1.m_146908_());
/*  89 */           entity1.f_19859_ = entity1.m_146908_();
/*  90 */           entity1.f_19860_ = entity1.m_146909_();
/*  91 */           if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  92 */             _entity.f_20884_ = _entity.m_146908_();
/*  93 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/*  96 */           entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/*  97 */           entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/*  98 */           if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity33 = (LivingEntity)entityinstance; if (_livingEntity33.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/*  99 */               _livingEntity33.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(2.0D);  }
/* 100 */            _serverLevel.m_7967_(entityinstance);
/*     */         }  }
/*     */ 
/*     */       
/* 104 */       _ent = entity;
/* 105 */       _ent.m_146922_((float)yaw);
/* 106 */       _ent.m_146926_((float)pitch);
/* 107 */       _ent.m_5618_(_ent.m_146908_());
/* 108 */       _ent.m_5616_(_ent.m_146908_());
/* 109 */       _ent.f_19859_ = _ent.m_146908_();
/* 110 */       _ent.f_19860_ = _ent.m_146909_();
/* 111 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 112 */         _entity.f_20884_ = _entity.m_146908_();
/* 113 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */     
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 119 */     PlayAnimationProcedure.execute(world, entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AngelDomainExpansionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */