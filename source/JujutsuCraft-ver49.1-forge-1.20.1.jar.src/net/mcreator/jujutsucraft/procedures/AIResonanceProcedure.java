/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class AIResonanceProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 12 */     if (entity == null)
/*    */       return; 
/* 14 */     boolean SUCCESS = false;
/* 15 */     double CNT6 = 0.0D;
/* 16 */     double x_pos = 0.0D;
/* 17 */     double y_pos = 0.0D;
/* 18 */     double z_pos = 0.0D;
/* 19 */     double range_fix = 0.0D;
/* 20 */     double y_power = 0.0D;
/* 21 */     double z_power = 0.0D;
/* 22 */     double x_power = 0.0D;
/* 23 */     double range = 0.0D;
/* 24 */     double NUM1 = 0.0D;
/* 25 */     Entity entity_a = null;
/* 26 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 27 */     entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("TARGET"));
/* 28 */     if (entity_a instanceof LivingEntity) {
/*    */       
/* 30 */       Entity _ent = entity;
/* 31 */       _ent.m_6021_(entity_a.m_20185_() + entity.getPersistentData().m_128459_("x_pos"), entity_a.m_20186_() + entity.getPersistentData().m_128459_("y_pos"), entity_a.m_20189_() + entity.getPersistentData().m_128459_("z_pos"));
/* 32 */       if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 33 */         _serverPlayer.f_8906_.m_9774_(entity_a.m_20185_() + entity.getPersistentData().m_128459_("x_pos"), entity_a.m_20186_() + entity.getPersistentData().m_128459_("y_pos"), entity_a
/* 34 */             .m_20189_() + entity.getPersistentData().m_128459_("z_pos"), _ent.m_146908_(), _ent.m_146909_()); }
/*    */       
/* 36 */       if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a; if (!_entity.m_9236_().m_5776_())
/* 37 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 30, 9, false, false));  }
/*    */     
/* 39 */     }  x_pos = entity.m_20185_();
/* 40 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 41 */     z_pos = entity.m_20189_();
/* 42 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/* 43 */       entity.getPersistentData().m_128347_("Damage", 20.0D * CNT6);
/* 44 */       entity.getPersistentData().m_128347_("Range", 1.0D * range_fix);
/* 45 */       entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 46 */       entity.getPersistentData().m_128347_("effect", 1.0D);
/* 47 */       entity.getPersistentData().m_128347_("effectConfirm", 2.0D);
/* 48 */       entity.getPersistentData().m_128379_("ignore", true);
/* 49 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*    */     } 
/* 51 */     if (entity.getPersistentData().m_128459_("cnt1") > 20.0D && 
/* 52 */       !entity.m_9236_().m_5776_())
/* 53 */       entity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIResonanceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */