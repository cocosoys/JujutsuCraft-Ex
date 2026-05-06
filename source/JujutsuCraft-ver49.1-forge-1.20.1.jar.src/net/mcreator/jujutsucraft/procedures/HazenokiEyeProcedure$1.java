/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.BulletEyeEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.projectile.Projectile;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */ {
/*    */   public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) {
/* 36 */     BulletEyeEntity bulletEyeEntity = new BulletEyeEntity((EntityType)JujutsucraftModEntities.BULLET_EYE.get(), level);
/* 37 */     bulletEyeEntity.m_5602_(shooter);
/* 38 */     bulletEyeEntity.m_36781_(damage);
/* 39 */     bulletEyeEntity.m_36735_(knockback);
/* 40 */     bulletEyeEntity.m_20225_(true);
/* 41 */     bulletEyeEntity.m_36762_(true);
/* 42 */     return (Projectile)bulletEyeEntity;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HazenokiEyeProcedure$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */