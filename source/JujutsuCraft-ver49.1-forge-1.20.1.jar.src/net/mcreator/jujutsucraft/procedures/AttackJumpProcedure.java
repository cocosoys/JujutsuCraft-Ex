/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.tags.TagKey;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class AttackJumpProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  23 */     if (entity == null)
/*     */       return; 
/*  25 */     boolean SUCCESS = false;
/*  26 */     double x_pos = 0.0D;
/*  27 */     double y_pos = 0.0D;
/*  28 */     double z_pos = 0.0D;
/*  29 */     double yaw = 0.0D;
/*  30 */     double pitch = 0.0D;
/*  31 */     double dis = 0.0D;
/*  32 */     double d = 0.0D;
/*  33 */     double strength = 0.0D;
/*  34 */     double loop_num = 0.0D;
/*  35 */     double range = 0.0D;
/*  36 */     double x_power = 0.0D;
/*  37 */     double y_power = 0.0D;
/*  38 */     double z_power = 0.0D;
/*  39 */     double distance = 0.0D;
/*  40 */     Entity target_entity = null;
/*  41 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  42 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT.get(), (int)entity.getPersistentData().m_128459_("COOLDOWN_TICKS"), 0, false, false));  }
/*  43 */      entity.f_19789_ = 0.0F;
/*  44 */     Mob _mobEnt = (Mob)entity; LivingEntity livingEntity = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/*  45 */     if (livingEntity instanceof LivingEntity) {
/*  46 */       RotateEntityProcedure.execute(livingEntity.m_20185_(), livingEntity.m_20186_() + livingEntity.m_20206_() * 0.5D, livingEntity.m_20189_(), entity);
/*     */     }
/*  48 */     entity.getPersistentData().m_128347_("cnt5", entity.getPersistentData().m_128459_("cnt5") + 1.0D);
/*  49 */     if (entity.getPersistentData().m_128459_("cnt5") == 1.0D) {
/*  50 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  51 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 9, false, false));  }
/*  52 */        if (entity instanceof LivingEntity) { LivingEntity _livingEntity13 = (LivingEntity)entity; if (_livingEntity13.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  53 */           _livingEntity13.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-10.0D);  }
/*  54 */        if (entity instanceof LivingEntity) { LivingEntity _livingEntity14 = (LivingEntity)entity; if (_livingEntity14.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  55 */           _livingEntity14.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(0.0D);  }
/*  56 */        PlayAnimationProcedure.execute(world, entity);
/*     */     } 
/*  58 */     if (entity.getPersistentData().m_128459_("cnt5") >= 10.0D) {
/*  59 */       if (entity.getPersistentData().m_128459_("cnt5") == 10.0D) {
/*  60 */         entity.getPersistentData().m_128347_("cnt3", 1.0D);
/*  61 */         dis = 6.0D;
/*  62 */         if (livingEntity instanceof LivingEntity) {
/*  63 */           x_pos = livingEntity.m_20185_();
/*  64 */           y_pos = livingEntity.m_20186_() + (livingEntity.m_20206_() * 0.0F);
/*  65 */           z_pos = livingEntity.m_20189_();
/*     */         } else {
/*  67 */           for (int index0 = 0; index0 < 6; index0++) {
/*  68 */             x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  69 */             y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  70 */             z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*     */             
/*  72 */             Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/*  73 */             List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(6.0D), e -> true);
/*  74 */             for (Entity entityiterator : _entfound) {
/*  75 */               if (entity != entityiterator && 
/*  76 */                 LogicAttackProcedure.execute(world, entity, entityiterator) && !entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo")))) {
/*  77 */                 SUCCESS = true;
/*  78 */                 x_pos = entityiterator.m_20185_();
/*  79 */                 y_pos = entityiterator.m_20186_() + (entityiterator.m_20206_() * 0.0F);
/*  80 */                 z_pos = entityiterator.m_20189_();
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */             
/*  86 */             if (SUCCESS) {
/*     */               break;
/*     */             }
/*  89 */             dis += 6.0D;
/*     */           } 
/*     */         } 
/*  92 */         x_power = x_pos - entity.m_20185_();
/*  93 */         y_power = y_pos - entity.m_20186_() + (entity.m_20206_() * 0.0F);
/*  94 */         z_power = z_pos - entity.m_20189_();
/*  95 */         distance = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/*  96 */         if (distance > 1.0D) {
/*  97 */           x_power /= distance;
/*  98 */           y_power /= distance;
/*  99 */           z_power /= distance;
/*     */         } 
/* 101 */         entity.getPersistentData().m_128347_("x_power", x_power * 1.0D);
/* 102 */         entity.getPersistentData().m_128347_("z_power", z_power * 1.0D);
/* 103 */         entity.getPersistentData().m_128347_("cnt7", distance / 2.0D);
/* 104 */         entity.getPersistentData().m_128347_("cnt9", y_pos - entity.m_20186_() + (entity.m_20206_() * 0.0F));
/* 105 */         entity.getPersistentData().m_128347_("cnt10", Math.max(Math.sqrt(distance) * 1.5D, 2.0D));
/*     */       } 
/* 107 */       entity.getPersistentData().m_128347_("y_power", (entity
/* 108 */           .getPersistentData().m_128459_("cnt9") / entity.getPersistentData().m_128459_("cnt7") + entity.getPersistentData().m_128459_("cnt10") * 4.0D / entity.getPersistentData().m_128459_("cnt7") - entity
/* 109 */           .getPersistentData().m_128459_("cnt10") * 8.0D / entity.getPersistentData().m_128459_("cnt7") * entity.getPersistentData().m_128459_("cnt7") * (entity.getPersistentData().m_128459_("cnt5") - 9.0D)) * 0.5D);
/* 110 */       AttackOverheadProcedure.execute(world, x, y, z, entity);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackJumpProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */