/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class TechniqueEarthenInsectTranceProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  26 */     if (entity == null)
/*     */       return; 
/*  28 */     boolean logic_a = false;
/*  29 */     double x_pos = 0.0D;
/*  30 */     double y_pos = 0.0D;
/*  31 */     double z_pos = 0.0D;
/*  32 */     double yaw = 0.0D;
/*  33 */     double num1 = 0.0D;
/*  34 */     double range = 0.0D;
/*  35 */     double num2 = 0.0D;
/*  36 */     double pitch = 0.0D;
/*  37 */     double num3 = 0.0D;
/*  38 */     double HP = 0.0D;
/*  39 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  40 */     if (entity.getPersistentData().m_128459_("cnt1") <= 11.0D)
/*  41 */     { if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  42 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  43 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  44 */          if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/*  45 */             _player.m_5661_((Component)Component.m_237113_("「" + Component.m_237115_("jujutsu.message.kurourushi1").getString() + "」「" + 
/*  46 */                   Component.m_237115_("jujutsu.message.kurourushi1").getString() + "」「" + Component.m_237115_("jujutsu.message.kurourushi1").getString() + "」"), false);  }
/*     */       
/*     */       }  }
/*  49 */     else { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  50 */         _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*     */       
/*  52 */       Vec3 _center = new Vec3(x, y, z);
/*  53 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(32.0D), e -> true);
/*  54 */       for (Entity entityiterator : _entfound) {
/*  55 */         if (entityiterator instanceof net.mcreator.jujutsucraft.entity.EarthenInsectTranceEntity && 
/*  56 */           entityiterator.getPersistentData().m_128461_("OWNER_UUID").equals(entity.m_20149_()) && 
/*  57 */           entity.getPersistentData().m_128459_("NameRanged") == entityiterator.getPersistentData().m_128459_("NameRanged_ranged")) {
/*     */           
/*  59 */           Entity entity2 = entityiterator;
/*  60 */           if (!entity2.m_9236_().m_5776_() && entity2.m_20194_() != null) {
/*  61 */             entity2.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity2.m_20182_(), entity2.m_20155_(), 
/*  62 */                   (entity2.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity2.m_9236_() : null, 4, entity2.m_7755_().getString(), entity2.m_5446_(), entity2.m_9236_().m_7654_(), entity2), "kill @s");
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  70 */       yaw = entity.m_146908_();
/*  71 */       pitch = entity.m_146909_();
/*     */       
/*  73 */       Entity entity1 = entity;
/*  74 */       entity1.m_146922_(entity.m_146908_() + 45.0F);
/*  75 */       entity1.m_146926_(-22.5F);
/*  76 */       entity1.m_5618_(entity1.m_146908_());
/*  77 */       entity1.m_5616_(entity1.m_146908_());
/*  78 */       entity1.f_19859_ = entity1.m_146908_();
/*  79 */       entity1.f_19860_ = entity1.m_146909_();
/*  80 */       if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/*  81 */         _entity.f_20884_ = _entity.m_146908_();
/*  82 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/*  85 */       num1 = 0.0D;
/*  86 */       for (int index0 = 0; index0 < 2; index0++) {
/*  87 */         x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(3.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  88 */         y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(3.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  89 */         z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(3.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*  90 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  91 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, x_pos, y_pos, z_pos, 20, 0.25D, 0.25D, 0.25D, 0.0D); }
/*  92 */          if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  93 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.EARTHEN_INSECT_TRANCE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  94 */           if (entityinstance != null) {
/*  95 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*  96 */             SetRangedAmmoProcedure.execute(entity, entityinstance);
/*     */             
/*  98 */             Entity entity3 = entityinstance;
/*  99 */             entity3.m_146922_(entity.m_146908_());
/* 100 */             entity3.m_146926_(entity.m_146909_());
/* 101 */             entity3.m_5618_(entity3.m_146908_());
/* 102 */             entity3.m_5616_(entity3.m_146908_());
/* 103 */             entity3.f_19859_ = entity3.m_146908_();
/* 104 */             entity3.f_19860_ = entity3.m_146909_();
/* 105 */             if (entity3 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity3;
/* 106 */               _entity.f_20884_ = _entity.m_146908_();
/* 107 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/* 110 */             if (num1 == 0.0D) {
/* 111 */               entityinstance.getPersistentData().m_128347_("position_yaw", -45.0D);
/* 112 */               entityinstance.getPersistentData().m_128347_("position_pitch", -0.2D);
/* 113 */             } else if (num1 == 1.0D) {
/* 114 */               entityinstance.getPersistentData().m_128347_("position_yaw", 45.0D);
/* 115 */               entityinstance.getPersistentData().m_128347_("position_pitch", -0.2D);
/*     */             } else {
/* 117 */               entityinstance.getPersistentData().m_128347_("position_yaw", (Math.random() - 0.5D) * 360.0D);
/* 118 */               entityinstance.getPersistentData().m_128347_("position_pitch", -0.2D);
/*     */             } 
/* 120 */             entityinstance.getPersistentData().m_128347_("cnt_x", 100.0D);
/* 121 */             _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */ 
/*     */         
/* 125 */         Entity entity2 = entity;
/* 126 */         entity2.m_146922_(entity.m_146908_() - 90.0F);
/* 127 */         entity2.m_146926_(-22.5F);
/* 128 */         entity2.m_5618_(entity2.m_146908_());
/* 129 */         entity2.m_5616_(entity2.m_146908_());
/* 130 */         entity2.f_19859_ = entity2.m_146908_();
/* 131 */         entity2.f_19860_ = entity2.m_146909_();
/* 132 */         if (entity2 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity2;
/* 133 */           _entity.f_20884_ = _entity.m_146908_();
/* 134 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */         
/* 137 */         num1++;
/*     */       } 
/*     */       
/* 140 */       Entity _ent = entity;
/* 141 */       _ent.m_146922_((float)yaw);
/* 142 */       _ent.m_146926_((float)pitch);
/* 143 */       _ent.m_5618_(_ent.m_146908_());
/* 144 */       _ent.m_5616_(_ent.m_146908_());
/* 145 */       _ent.f_19859_ = _ent.m_146908_();
/* 146 */       _ent.f_19860_ = _ent.m_146909_();
/* 147 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 148 */         _entity.f_20884_ = _entity.m_146908_();
/* 149 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/* 152 */       entity.getPersistentData().m_128347_("skill", 0.0D); }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueEarthenInsectTranceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */