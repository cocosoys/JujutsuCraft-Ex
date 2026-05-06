/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.TraceableEntity;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class DetectEnemyProjectileProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity, Entity entityiterator) {
/* 10 */     if (entity == null || entityiterator == null)
/* 11 */       return false; 
/* 12 */     double dx = 0.0D;
/* 13 */     double dy = 0.0D;
/* 14 */     double dz = 0.0D;
/* 15 */     double move_x = 0.0D;
/* 16 */     double move_y = 0.0D;
/* 17 */     double move_z = 0.0D;
/* 18 */     if (!(entityiterator instanceof net.minecraft.world.entity.projectile.Projectile)) {
/* 19 */       return false;
/*    */     }
/* 21 */     TraceableEntity _traceableEntity = (TraceableEntity)entityiterator; if (((entityiterator instanceof TraceableEntity) ? _traceableEntity.m_19749_() : null) == entity) {
/* 22 */       return false;
/*    */     }
/* 24 */     Vec3 vel = entityiterator.m_20184_();
/* 25 */     dx = entity.m_20185_() - entityiterator.m_20185_();
/* 26 */     dy = entity.m_20186_() + entity.m_20206_() * 0.5D - entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 27 */     dz = entity.m_20189_() - entityiterator.m_20189_();
/* 28 */     if (dx * vel.f_82479_ + dy * vel.f_82480_ + dz * vel.f_82481_ <= 0.0D) {
/* 29 */       return false;
/*    */     }
/* 31 */     move_x = entityiterator.m_20184_().m_7096_();
/* 32 */     move_y = entityiterator.m_20184_().m_7098_();
/* 33 */     move_z = entityiterator.m_20184_().m_7094_();
/* 34 */     if (move_x * move_x + move_y * move_y + move_z * move_z < 0.02D) {
/* 35 */       return false;
/*    */     }
/* 37 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DetectEnemyProjectileProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */