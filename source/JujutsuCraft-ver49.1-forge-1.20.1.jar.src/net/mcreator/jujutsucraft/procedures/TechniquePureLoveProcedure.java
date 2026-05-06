/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ 
/*     */ public class TechniquePureLoveProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  19 */     if (entity == null)
/*     */       return; 
/*  21 */     double dis = 0.0D;
/*  22 */     double x_pos = 0.0D;
/*  23 */     double y_pos = 0.0D;
/*  24 */     double z_pos = 0.0D;
/*  25 */     double yaw = 0.0D;
/*  26 */     double picth = 0.0D;
/*  27 */     double HP = 0.0D;
/*  28 */     boolean logic_a = false;
/*  29 */     boolean noControl = false;
/*  30 */     boolean summon = false;
/*  31 */     Entity entity_rika = null;
/*  32 */     Entity target_entity = null;
/*  33 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  34 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  35 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 4, false, false));  }
/*  36 */      if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  37 */       entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  38 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  39 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.ZONE.get(), 100, 0, false, false));  }
/*  40 */        if (entity.getPersistentData().m_128459_("friend_num") != 0.0D) {
/*  41 */         entity_rika = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("RIKA_UUID"));
/*  42 */         if ((entity_rika instanceof net.mcreator.jujutsucraft.entity.RikaEntity || entity_rika instanceof net.mcreator.jujutsucraft.entity.Rika2Entity) && 
/*  43 */           entity.getPersistentData().m_128459_("friend_num") == entity_rika.getPersistentData().m_128459_("friend_num")) {
/*     */           
/*  45 */           Entity _ent = entity_rika;
/*  46 */           _ent.m_146922_(entity.m_146908_());
/*  47 */           _ent.m_146926_(entity.m_146909_());
/*  48 */           _ent.m_5618_(_ent.m_146908_());
/*  49 */           _ent.m_5616_(_ent.m_146908_());
/*  50 */           _ent.f_19859_ = _ent.m_146908_();
/*  51 */           _ent.f_19860_ = _ent.m_146909_();
/*  52 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  53 */             _entity.f_20884_ = _entity.m_146908_();
/*  54 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */           
/*  58 */           _ent = entity_rika;
/*  59 */           _ent.m_6021_(entity
/*  60 */               .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(-5.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_()
/*  61 */               .m_123341_(), entity
/*  62 */               .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(-5.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_()
/*  63 */               .m_123342_(), entity
/*  64 */               .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(-5.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_()
/*  65 */               .m_123343_());
/*  66 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  67 */             _serverPlayer.f_8906_.m_9774_(entity
/*  68 */                 .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(-5.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_()
/*  69 */                 .m_123341_(), entity
/*  70 */                 .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(-5.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_()
/*  71 */                 .m_123342_(), entity
/*  72 */                 .m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(-5.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_()
/*  73 */                 .m_123343_(), _ent
/*  74 */                 .m_146908_(), _ent.m_146909_()); }
/*     */           
/*  76 */           entity_rika.getPersistentData().m_128347_("skill", 0.0D);
/*  77 */           entity_rika.getPersistentData().m_128347_("skill_num", 10.0D);
/*  78 */           entity_rika.getPersistentData().m_128379_("flag_attack", true);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/*  83 */       entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*     */     } 
/*  85 */     Mob _mobEnt = (Mob)entity; LivingEntity livingEntity = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/*  86 */     if (entity.getPersistentData().m_128459_("cnt1") < 80.0D) {
/*  87 */       if (livingEntity instanceof LivingEntity) {
/*  88 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  89 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 40, 20, false, false));  }
/*  90 */          entity.getPersistentData().m_128379_("PRESS_Z", false);
/*  91 */         if (livingEntity.getPersistentData().m_128459_("skill") == 1815.0D) {
/*  92 */           if (livingEntity.getPersistentData().m_128459_("cnt1") < 80.0D) {
/*  93 */             entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */           } else {
/*  95 */             entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */           } 
/*     */         } else {
/*  98 */           if (livingEntity.getPersistentData().m_128459_("skill") == 0.0D) {
/*  99 */             if (GetDistanceProcedure.execute(entity) >= 10.0D) {
/* 100 */               entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */             } else {
/* 102 */               entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */             } 
/*     */           }
/* 105 */           if (livingEntity.getPersistentData().m_128459_("skill") > 0.0D) {
/* 106 */             if (livingEntity.getPersistentData().m_128471_("PRESS_Z")) {
/* 107 */               entity.getPersistentData().m_128379_("PRESS_Z", true);
/*     */             } else {
/* 109 */               entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */             } 
/*     */           }
/*     */         } 
/* 113 */         if (entity.getPersistentData().m_128459_("cnt2") >= 180.0D) {
/* 114 */           entity.getPersistentData().m_128379_("PRESS_Z", false);
/*     */         }
/*     */       } 
/* 117 */       if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/* 118 */         entity.getPersistentData().m_128347_("cnt1", Math.min(entity.getPersistentData().m_128459_("cnt1"), 78.0D));
/*     */       }
/*     */     } 
/* 121 */     if (entity.getPersistentData().m_128459_("cnt1") == 90.0D && 
/* 122 */       entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 123 */       _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*     */     
/* 125 */     if (entity.getPersistentData().m_128459_("cnt1") > 100.0D)
/* 126 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniquePureLoveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */