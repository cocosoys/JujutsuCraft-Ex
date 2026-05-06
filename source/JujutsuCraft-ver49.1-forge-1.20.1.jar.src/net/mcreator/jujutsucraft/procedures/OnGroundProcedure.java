/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class OnGroundProcedure {
/*    */   public static boolean execute(LevelAccessor world, Entity entity) {
/*  8 */     if (entity == null)
/*  9 */       return false; 
/* 10 */     double x_pos = 0.0D;
/* 11 */     double y_pos = 0.0D;
/* 12 */     double z_pos = 0.0D;
/* 13 */     double dis = 0.0D;
/* 14 */     double dis_change = 0.0D;
/* 15 */     boolean logic_onGround = false;
/* 16 */     logic_onGround = (entity.m_20096_() || entity.m_20072_());
/* 17 */     if (!logic_onGround) {
/* 18 */       logic_onGround = entity.getPersistentData().m_128471_("canFly");
/* 19 */       if (!logic_onGround && 
/* 20 */         InsideSolidCalculateProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity.m_20206_(), (entity.m_20205_() * 2.0F))) {
/* 21 */         logic_onGround = true;
/*    */       }
/*    */     } 
/*    */     
/* 25 */     return logic_onGround;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OnGroundProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */