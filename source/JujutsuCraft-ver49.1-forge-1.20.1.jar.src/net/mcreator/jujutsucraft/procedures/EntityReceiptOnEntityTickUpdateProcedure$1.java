/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletKitchenKnifeEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */ {
/*     */   public Projectile getArrow(Level level, Entity shooter, float damage, int knockback, byte piercing) {
/* 100 */     BulletKitchenKnifeEntity bulletKitchenKnifeEntity = new BulletKitchenKnifeEntity((EntityType)JujutsucraftModEntities.BULLET_KITCHEN_KNIFE.get(), level);
/* 101 */     bulletKitchenKnifeEntity.m_5602_(shooter);
/* 102 */     bulletKitchenKnifeEntity.m_36781_(damage);
/* 103 */     bulletKitchenKnifeEntity.m_36735_(knockback);
/* 104 */     bulletKitchenKnifeEntity.m_20225_(true);
/* 105 */     bulletKitchenKnifeEntity.m_36767_(piercing);
/* 106 */     bulletKitchenKnifeEntity.m_36762_(true);
/* 107 */     return (Projectile)bulletKitchenKnifeEntity;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityReceiptOnEntityTickUpdateProcedure$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */