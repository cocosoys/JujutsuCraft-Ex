/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class AIFlameTigerProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     Entity entity_a = null;
/* 14 */     double start_time = 0.0D;
/* 15 */     double x_pos = 0.0D;
/* 16 */     double y_pos = 0.0D;
/* 17 */     double z_pos = 0.0D;
/* 18 */     double dis = 0.0D;
/* 19 */     boolean logic_b = false;
/* 20 */     boolean FoxFire = false;
/* 21 */     boolean flag = false;
/* 22 */     entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 23 */     if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/* 24 */       LogicOwnerExistProcedure.execute(world, entity)) {
/* 25 */       entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 26 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/* 27 */         flag = true;
/*    */         
/* 29 */         Entity _ent = entity;
/* 30 */         _ent.m_6021_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"));
/* 31 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 32 */           _serverPlayer.f_8906_.m_9774_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"), _ent.m_146908_(), _ent.m_146909_()); }
/*    */ 
/*    */         
/* 35 */         _ent = entity;
/* 36 */         _ent.m_146922_(entity_a.m_146908_());
/* 37 */         _ent.m_146926_(entity_a.m_146909_());
/* 38 */         _ent.m_5618_(_ent.m_146908_());
/* 39 */         _ent.m_5616_(_ent.m_146908_());
/* 40 */         _ent.f_19859_ = _ent.m_146908_();
/* 41 */         _ent.f_19860_ = _ent.m_146909_();
/* 42 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 43 */           _entity.f_20884_ = _entity.m_146908_();
/* 44 */           _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */         
/* 47 */         if (entity_a.getPersistentData().m_128459_("skill") <= 0.0D) {
/* 48 */           entity.getPersistentData().m_128379_("flag", true);
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 53 */     if (!flag) {
/* 54 */       entity.getPersistentData().m_128379_("flag", true);
/*    */     }
/* 56 */     if (entity.getPersistentData().m_128471_("flag")) {
/* 57 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 58 */       if (entity.getPersistentData().m_128459_("cnt1") > 8.0D && 
/* 59 */         !entity.m_9236_().m_5776_())
/* 60 */         entity.m_146870_(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIFlameTigerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */