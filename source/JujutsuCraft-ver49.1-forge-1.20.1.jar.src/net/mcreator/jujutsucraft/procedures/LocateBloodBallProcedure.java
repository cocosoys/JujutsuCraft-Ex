/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LocateBloodBallProcedure
/*    */ {
/*    */   public static boolean execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 14 */     if (entity == null)
/* 15 */       return false; 
/* 16 */     boolean logic_a = false;
/* 17 */     boolean pitch = false;
/* 18 */     double dis = 0.0D;
/* 19 */     double x_pos = 0.0D;
/* 20 */     double y_pos = 0.0D;
/* 21 */     double z_pos = 0.0D;
/* 22 */     double yaw = 0.0D;
/* 23 */     double picth = 0.0D;
/* 24 */     double yaw2 = 0.0D;
/* 25 */     double pitch2 = 0.0D;
/* 26 */     double HP = 0.0D;
/* 27 */     logic_a = false;
/* 28 */     if (entity.getPersistentData().m_128459_("NameRanged") != 0.0D) {
/*    */       
/* 30 */       Vec3 _center = new Vec3(x, y, z);
/* 31 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(25.0D), e -> true);
/* 32 */       for (Entity entityiterator : _entfound) {
/* 33 */         if (entity != entityiterator && 
/* 34 */           entityiterator instanceof net.mcreator.jujutsucraft.entity.BloodBallEntity && 
/* 35 */           entity.getPersistentData().m_128459_("NameRanged") == entityiterator.getPersistentData().m_128459_("NameRanged_ranged")) {
/* 36 */           logic_a = true;
/*    */ 
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 44 */     return logic_a;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LocateBloodBallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */