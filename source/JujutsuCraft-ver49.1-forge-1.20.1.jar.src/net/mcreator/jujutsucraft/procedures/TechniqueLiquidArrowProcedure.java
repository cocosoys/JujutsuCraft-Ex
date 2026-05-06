/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ public class TechniqueLiquidArrowProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     boolean logic_a = false;
/* 14 */     boolean strong = false;
/* 15 */     Entity entity_a = null;
/* 16 */     double x_pos = 0.0D;
/* 17 */     double y_pos = 0.0D;
/* 18 */     double z_pos = 0.0D;
/* 19 */     double HP = 0.0D;
/* 20 */     double pitch = 0.0D;
/* 21 */     double yaw = 0.0D;
/* 22 */     double picth = 0.0D;
/* 23 */     double CNT6 = 0.0D;
/* 24 */     double strength = 0.0D;
/* 25 */     double x_target = 0.0D;
/* 26 */     double degree = 0.0D;
/* 27 */     double y_target = 0.0D;
/* 28 */     double z_target = 0.0D;
/* 29 */     double dis = 0.0D;
/* 30 */     double y_power = 0.0D;
/* 31 */     double z_power = 0.0D;
/* 32 */     double x_power = 0.0D;
/* 33 */     double height = 0.0D;
/* 34 */     if (LocateLiquidMetalProcedure.execute(world, entity)) {
/* 35 */       entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("LIQUID_METAL_UUID"));
/* 36 */       if (entity_a instanceof net.mcreator.jujutsucraft.entity.LiquidMetalEntity && 
/* 37 */         entity.getPersistentData().m_128459_("NameRanged") == entity_a.getPersistentData().m_128459_("NameRanged_ranged")) {
/* 38 */         entity_a.getPersistentData().m_128347_("move", 1.0D);
/* 39 */         yaw = entity.m_146908_();
/* 40 */         pitch = entity.m_146909_();
/* 41 */         dis = 5.0D;
/* 42 */         height = 1.0D;
/* 43 */         x_target = entity.m_20185_() + Math.cos(Math.toRadians(yaw + 90.0D + degree)) * dis;
/* 44 */         y_target = entity.m_20186_() + entity.m_20206_() * 0.25D + height;
/* 45 */         z_target = entity.m_20189_() + Math.sin(Math.toRadians(yaw + 90.0D + degree)) * dis;
/*    */         
/* 47 */         Entity _ent = entity_a;
/* 48 */         _ent.m_6021_(x_target, y_target, z_target);
/* 49 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 50 */           _serverPlayer.f_8906_.m_9774_(x_target, y_target, z_target, _ent.m_146908_(), _ent.m_146909_()); }
/*    */       
/*    */       } 
/*    */     } 
/*    */     
/* 55 */     entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueLiquidArrowProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */