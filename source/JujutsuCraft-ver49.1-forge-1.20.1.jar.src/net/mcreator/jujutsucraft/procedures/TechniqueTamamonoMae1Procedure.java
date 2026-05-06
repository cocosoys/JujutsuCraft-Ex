/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class TechniqueTamamonoMae1Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  25 */     if (entity == null)
/*     */       return; 
/*  27 */     boolean tamamo_no_mae = false;
/*  28 */     double num1 = 0.0D;
/*  29 */     double num2 = 0.0D;
/*  30 */     double num3 = 0.0D;
/*  31 */     double x_pos = 0.0D;
/*  32 */     double y_pos = 0.0D;
/*  33 */     double z_pos = 0.0D;
/*  34 */     double x_center = 0.0D;
/*  35 */     double rad = 0.0D;
/*  36 */     double rad_now = 0.0D;
/*  37 */     double yaw_now = 0.0D;
/*  38 */     double z_center = 0.0D;
/*  39 */     double y_center = 0.0D;
/*  40 */     double dis = 0.0D;
/*  41 */     double range = 0.0D;
/*  42 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  43 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  44 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 2, 3, false, false));  }
/*  45 */      if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  46 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  47 */      range = ReturnEntitySizeProcedure.execute(entity);
/*  48 */     x_pos = entity.m_20185_();
/*  49 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  50 */     z_pos = entity.m_20189_();
/*  51 */     x_center = entity.m_20185_();
/*  52 */     y_center = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  53 */     z_center = entity.m_20189_();
/*  54 */     dis = 2.25D * range;
/*  55 */     if (entity.getPersistentData().m_128459_("cnt1") >= 10.0D) {
/*  56 */       dis += 1.0D * range * (entity.getPersistentData().m_128459_("cnt1") - 9.0D);
/*     */     }
/*  58 */     if (world instanceof Level) { Level _level = (Level)world;
/*  59 */       if (!_level.m_5776_()) {
/*  60 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.firecharge.use")), SoundSource.NEUTRAL, 2.0F, 0.9F);
/*     */       } else {
/*  62 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.firecharge.use")), SoundSource.NEUTRAL, 2.0F, 0.9F, false);
/*     */       }  }
/*     */     
/*  65 */     entity.getPersistentData().m_128347_("Damage", 15.0D);
/*  66 */     entity.getPersistentData().m_128347_("Range", 6.0D + dis);
/*  67 */     entity.getPersistentData().m_128347_("knockback", 1.0D);
/*  68 */     RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*  69 */     entity.getPersistentData().m_128347_("BlockRange", (6.0D + dis) * 0.5D);
/*  70 */     entity.getPersistentData().m_128347_("BlockDamage", 0.2D);
/*  71 */     BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*  72 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  73 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle minecraft:soul_fire_flame ~ ~ ~ " + range * 0.5D + " " + range * 0.5D + " " + range * 0.5D + " 0.3 " + 
/*  74 */           Math.round(15.0D * range) + " force"); }
/*  75 */      for (int index0 = 0; index0 < 2; index0++) {
/*  76 */       rad = (Math.random() - 0.5D) * 180.0D;
/*  77 */       rad_now = Math.toRadians(entity.m_146909_() + (Math.random() - 0.5D) * 180.0D);
/*  78 */       yaw_now = Math.toRadians(entity.m_146908_() + rad);
/*  79 */       num1 = entity.m_146908_() - rad;
/*  80 */       for (int index1 = 0; index1 < 72; index1++) {
/*  81 */         rad = Math.toRadians(num1 + entity.getPersistentData().m_128459_("cnt3"));
/*  82 */         x_pos = x_center + Math.cos(rad) * (Math.cos(rad_now) + Math.abs(Math.sin(yaw_now) * Math.sin(rad_now))) * dis;
/*  83 */         y_pos = y_center + Math.sin(Math.toRadians(entity.getPersistentData().m_128459_("cnt3"))) * Math.sin(rad_now) * -1.0D * dis;
/*  84 */         z_pos = z_center + Math.sin(rad) * (Math.cos(rad_now) + Math.abs(Math.cos(yaw_now) * Math.sin(rad_now))) * dis;
/*  85 */         if (Math.random() < 0.5D) {
/*  86 */           if (Math.random() < 0.5D)
/*  87 */           { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  88 */               _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/*  89 */                     (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle dust 0.3 0.3 1.0 1 ~ ~ ~ 0.05 0.05 0.05 0 1 force"); }
/*     */             
/*     */              }
/*  92 */           else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  93 */             _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/*  94 */                   (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle dust 0.6 0.6 1.0 1 ~ ~ ~ 0.05 0.05 0.05 0 1 force"); }
/*     */         
/*     */         }
/*     */         
/*  98 */         entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 6.0D * Math.random());
/*     */       } 
/* 100 */       entity.getPersistentData().m_128347_("cnt3", 0.0D);
/*     */     } 
/* 102 */     if (entity.getPersistentData().m_128459_("cnt1") > 15.0D)
/* 103 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueTamamonoMae1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */