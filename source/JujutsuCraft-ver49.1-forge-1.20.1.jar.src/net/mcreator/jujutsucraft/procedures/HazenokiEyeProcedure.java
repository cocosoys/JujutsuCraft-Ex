/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.BulletEyeEntity;
/*    */ import net.mcreator.jujutsucraft.entity.BulletToothEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.entity.projectile.Projectile;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ public class HazenokiEyeProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     double x_pos = 0.0D;
/* 20 */     double y_pos = 0.0D;
/* 21 */     double z_pos = 0.0D;
/* 22 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 23 */       _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/* 24 */      Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/* 25 */       Mob mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/* 26 */       Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/* 27 */       mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/* 28 */       RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*    */     } 
/*    */     
/* 31 */     Entity _shootFrom = entity;
/* 32 */     Level projectileLevel = _shootFrom.m_9236_();
/* 33 */     if (!projectileLevel.m_5776_()) {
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
/* 54 */       Projectile _entityToSpawn = (entity.getPersistentData().m_128459_("skill") == 4510.0D) ? (new Object() { public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) { BulletEyeEntity bulletEyeEntity = new BulletEyeEntity((EntityType)JujutsucraftModEntities.BULLET_EYE.get(), level); bulletEyeEntity.m_5602_(shooter); bulletEyeEntity.m_36781_(damage); bulletEyeEntity.m_36735_(knockback); bulletEyeEntity.m_20225_(true); bulletEyeEntity.m_36762_(true); return (Projectile)bulletEyeEntity; } }).getArrow(projectileLevel, entity, 0.0F, 0) : (new Object() { public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) { BulletToothEntity bulletToothEntity = new BulletToothEntity((EntityType)JujutsucraftModEntities.BULLET_TOOTH.get(), level); bulletToothEntity.m_5602_(shooter); bulletToothEntity.m_36781_(damage); bulletToothEntity.m_36735_(knockback); bulletToothEntity.m_20225_(true); bulletToothEntity.m_36762_(true); return (Projectile)bulletToothEntity; } }).getArrow(projectileLevel, entity, 0.0F, 0);
/* 55 */       _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1D, _shootFrom.m_20189_());
/* 56 */       _entityToSpawn.m_6686_((_shootFrom.m_20154_()).f_82479_, (_shootFrom.m_20154_()).f_82480_, (_shootFrom.m_20154_()).f_82481_, 3.0F, 0.0F);
/* 57 */       projectileLevel.m_7967_((Entity)_entityToSpawn);
/*    */     } 
/*    */     
/* 60 */     entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HazenokiEyeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */