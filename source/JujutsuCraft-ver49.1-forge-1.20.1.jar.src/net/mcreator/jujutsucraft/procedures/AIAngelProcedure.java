/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class AIAngelProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     Entity entity_a = null;
/* 13 */     double num1 = 0.0D;
/* 14 */     double x_pos = 0.0D;
/* 15 */     double y_pos = 0.0D;
/* 16 */     double z_pos = 0.0D;
/* 17 */     double num2 = 0.0D;
/* 18 */     double num3 = 0.0D;
/* 19 */     if (LogicOwnerExistProcedure.execute(world, entity)) {
/* 20 */       entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 21 */       num3 = GetHeightFromGroundProcedure.execute(world, entity);
/* 22 */       RotateEntityProcedure.execute(entity_a.m_20185_(), entity_a.m_20186_(), entity_a.m_20189_(), entity);
/*    */       
/* 24 */       Entity _ent = entity;
/* 25 */       _ent.m_146922_(entity.m_146908_() + 90.0F);
/* 26 */       _ent.m_146926_((float)(45.0D * (Math.min(num3, 16.0D) / 16.0D - 0.5D)));
/* 27 */       _ent.m_5618_(_ent.m_146908_());
/* 28 */       _ent.m_5616_(_ent.m_146908_());
/* 29 */       _ent.f_19859_ = _ent.m_146908_();
/* 30 */       _ent.f_19860_ = _ent.m_146909_();
/* 31 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 32 */         _entity.f_20884_ = _entity.m_146908_();
/* 33 */         _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */       
/* 36 */       entity.m_20256_(new Vec3((entity.m_20154_()).f_82479_ * 0.25D, (entity.m_20154_()).f_82480_ * 0.25D, (entity.m_20154_()).f_82481_ * 0.25D));
/*    */     }
/* 38 */     else if (!entity.m_9236_().m_5776_()) {
/* 39 */       entity.m_146870_();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIAngelProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */