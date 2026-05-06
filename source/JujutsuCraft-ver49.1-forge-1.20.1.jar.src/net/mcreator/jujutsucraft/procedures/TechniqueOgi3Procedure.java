/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TechniqueOgi3Procedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  25 */     if (entity == null)
/*     */       return; 
/*  27 */     boolean power = false;
/*  28 */     boolean mode_speed = false;
/*  29 */     double dis = 0.0D;
/*  30 */     double rad = 0.0D;
/*  31 */     double tsuki7_mode = 0.0D;
/*  32 */     double x_pos = 0.0D;
/*  33 */     double y_pos = 0.0D;
/*  34 */     double z_pos = 0.0D;
/*  35 */     double x_pos2 = 0.0D;
/*  36 */     double y_pos2 = 0.0D;
/*  37 */     double z_pos2 = 0.0D;
/*  38 */     double rad_now = 0.0D;
/*  39 */     double yaw_now = 0.0D;
/*  40 */     double x_center = 0.0D;
/*  41 */     double y_center = 0.0D;
/*  42 */     double z_center = 0.0D;
/*  43 */     double y_fix = 0.0D;
/*  44 */     double pitch = 0.0D;
/*  45 */     double yaw = 0.0D;
/*  46 */     double y_power = 0.0D;
/*  47 */     double z_power = 0.0D;
/*  48 */     double x_power = 0.0D;
/*  49 */     double range = 0.0D;
/*  50 */     double CNT6 = 0.0D;
/*  51 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  52 */     range = ReturnEntitySizeProcedure.execute(entity) * (1.0D + entity.getPersistentData().m_128459_("cnt10"));
/*  53 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  54 */     entity.f_19789_ = 0.0F;
/*  55 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D && 
/*  56 */       entity.m_20184_().m_7098_() >= -0.5D && entity.m_20184_().m_7098_() < 0.75D) {
/*  57 */       entity.m_20256_(new Vec3(entity.m_20184_().m_7096_(), 1.25D, entity.m_20184_().m_7094_()));
/*     */     }
/*     */     
/*  60 */     if ((entity.getPersistentData().m_128459_("cnt1") > 20.0D || entity.m_20184_().m_7098_() <= 0.0D) && 
/*  61 */       entity.getPersistentData().m_128459_("cnt4") == 0.0D) {
/*  62 */       entity.getPersistentData().m_128347_("cnt4", 1.0D);
/*  63 */       entity.getPersistentData().m_128347_("cnt5", 0.0D);
/*     */     } 
/*     */     
/*  66 */     if (entity.getPersistentData().m_128459_("cnt4") != 0.0D) {
/*  67 */       if (entity.getPersistentData().m_128459_("cnt5") == 0.0D) {
/*  68 */         Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  69 */           Mob mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  70 */           Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  71 */           mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*  72 */           RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */         } 
/*  74 */         entity.getPersistentData().m_128347_("cnt5", 1.0D);
/*  75 */         entity.getPersistentData().m_128347_("cnt2", (entity.m_146909_() - 120.0F));
/*  76 */         if (world instanceof Level) { Level _level = (Level)world;
/*  77 */           if (!_level.m_5776_()) {
/*  78 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/*  80 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */         
/*  83 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  84 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  85 */          yaw = entity.m_146908_();
/*  86 */         pitch = entity.m_146909_();
/*     */         
/*  88 */         Entity _ent = entity;
/*  89 */         _ent.m_146922_((float)yaw);
/*  90 */         _ent.m_146926_((float)Math.max(pitch, 45.0D));
/*  91 */         _ent.m_5618_(_ent.m_146908_());
/*  92 */         _ent.m_5616_(_ent.m_146908_());
/*  93 */         _ent.f_19859_ = _ent.m_146908_();
/*  94 */         _ent.f_19860_ = _ent.m_146909_();
/*  95 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  96 */           _entity.f_20884_ = _entity.m_146908_();
/*  97 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */         
/* 100 */         entity.getPersistentData().m_128379_("canFly", true);
/* 101 */         entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/* 102 */         entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/* 103 */         entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/* 104 */         GetPowerFixProcedure.execute(entity);
/*     */         
/* 106 */         _ent = entity;
/* 107 */         _ent.m_146922_((float)yaw);
/* 108 */         _ent.m_146926_((float)pitch);
/* 109 */         _ent.m_5618_(_ent.m_146908_());
/* 110 */         _ent.m_5616_(_ent.m_146908_());
/* 111 */         _ent.f_19859_ = _ent.m_146908_();
/* 112 */         _ent.f_19860_ = _ent.m_146909_();
/* 113 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 114 */           _entity.f_20884_ = _entity.m_146908_();
/* 115 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } else {
/*     */         
/* 119 */         entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 1.5D, entity.getPersistentData().m_128459_("y_power") * 1.5D, entity.getPersistentData().m_128459_("z_power") * 1.5D));
/*     */       } 
/* 121 */       for (int index0 = 0; index0 < 4; index0++) {
/* 122 */         dis = 2.0D;
/* 123 */         for (int index1 = 0;; index1++);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 165 */         entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + Math.random() * 10.0D);
/* 166 */         if (entity.getPersistentData().m_128459_("cnt2") > (entity.m_146909_() + 45.0F))
/* 167 */           entity.getPersistentData().m_128347_("cnt2", (entity.m_146909_() + 45.0F)); 
/*     */         continue;
/*     */       } 
/* 170 */       if (entity.m_20096_()) {
/* 171 */         entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/*     */       }
/*     */     } 
/* 174 */     if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/* 175 */       if (entity instanceof LivingEntity) { LivingEntity _livingEntity84 = (LivingEntity)entity; if (_livingEntity84.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/* 176 */           _livingEntity84.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-8.0D);  }
/* 177 */        if (entity instanceof LivingEntity) { LivingEntity _livingEntity85 = (LivingEntity)entity; if (_livingEntity85.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/* 178 */           _livingEntity85.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(2.0D);  }
/* 179 */        PlayAnimationProcedure.execute(world, entity);
/*     */     } else {
/* 181 */       entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 182 */       if (entity.getPersistentData().m_128459_("cnt6") == 0.0D) {
/* 183 */         entity.getPersistentData().m_128347_("cnt6", 1.0D);
/* 184 */         if (entity instanceof LivingEntity) { LivingEntity _livingEntity89 = (LivingEntity)entity; if (_livingEntity89.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/* 185 */             _livingEntity89.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(4.0D);  }
/* 186 */          PlayAnimationProcedure.execute(world, entity);
/*     */       } 
/*     */     } 
/* 189 */     if (entity.getPersistentData().m_128459_("cnt1") > 60.0D || entity.getPersistentData().m_128459_("cnt3") > 20.0D) {
/* 190 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     }
/* 192 */     entity.getPersistentData().m_128379_("attack", true);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueOgi3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */