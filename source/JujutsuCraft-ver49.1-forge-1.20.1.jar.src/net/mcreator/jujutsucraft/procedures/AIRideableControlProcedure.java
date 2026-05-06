/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class AIRideableControlProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/* 12 */     if (entity == null)
/*    */       return; 
/* 14 */     double speed = 0.0D;
/* 15 */     Entity owner_uuid = null;
/* 16 */     owner_uuid = entity.m_146895_();
/* 17 */     if (owner_uuid instanceof LivingEntity) {
/* 18 */       entity.f_19789_ = 0.0F;
/* 19 */       owner_uuid.f_19789_ = 0.0F;
/*    */       
/* 21 */       Entity _ent = entity;
/* 22 */       _ent.m_146922_(owner_uuid.m_146908_());
/* 23 */       _ent.m_146926_(owner_uuid.m_146909_());
/* 24 */       _ent.m_5618_(_ent.m_146908_());
/* 25 */       _ent.m_5616_(_ent.m_146908_());
/* 26 */       _ent.f_19859_ = _ent.m_146908_();
/* 27 */       _ent.f_19860_ = _ent.m_146909_();
/* 28 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 29 */         _entity.f_20884_ = _entity.m_146908_();
/* 30 */         _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */       
/* 33 */       if (owner_uuid instanceof net.minecraft.world.entity.player.Player) {
/* 34 */         if (owner_uuid.getPersistentData().m_128471_("PRESS_SPACE") && 
/* 35 */           entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 36 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19620_, 5, 19, false, false));  }
/*    */         
/* 38 */         if (owner_uuid.getPersistentData().m_128471_("PRESS_W")) {
/* 39 */           if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 40 */               _entity.m_7292_(new MobEffectInstance(MobEffects.f_19591_, 10, 9, false, false));  }
/* 41 */            speed = Math.sqrt(Math.pow(entity.m_20184_().m_7096_(), 2.0D) + Math.pow(entity.m_20184_().m_7098_(), 2.0D) + Math.pow(entity.m_20184_().m_7094_(), 2.0D));
/* 42 */           speed = Math.min(speed + 0.2D, 1.25D);
/* 43 */           entity.m_20256_(new Vec3((owner_uuid.m_20154_()).f_82479_ * speed, (owner_uuid.m_20154_()).f_82480_ * speed, (owner_uuid.m_20154_()).f_82481_ * speed));
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRideableControlProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */