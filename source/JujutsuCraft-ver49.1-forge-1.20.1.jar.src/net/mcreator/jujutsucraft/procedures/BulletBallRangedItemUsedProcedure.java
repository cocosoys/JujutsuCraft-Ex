/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.BulletBallProjectileEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.minecraft.world.Container;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.entity.projectile.Projectile;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ public class BulletBallRangedItemUsedProcedure {
/*    */   public static void execute(Entity entity, ItemStack itemstack) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     double old_select = 0.0D;
/* 20 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 21 */       _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*    */     
/* 23 */     Entity _shootFrom = entity;
/* 24 */     Level projectileLevel = _shootFrom.m_9236_();
/* 25 */     if (!projectileLevel.m_5776_()) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 35 */       Projectile _entityToSpawn = (new Object() { public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) { BulletBallProjectileEntity bulletBallProjectileEntity = new BulletBallProjectileEntity((EntityType)JujutsucraftModEntities.BULLET_BALL_PROJECTILE.get(), level); bulletBallProjectileEntity.m_5602_(shooter); bulletBallProjectileEntity.m_36781_(damage); bulletBallProjectileEntity.m_36735_(knockback); bulletBallProjectileEntity.m_20225_(true); return (Projectile)bulletBallProjectileEntity; } }).getArrow(projectileLevel, entity, 0.0F, 0);
/* 36 */       _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1D, _shootFrom.m_20189_());
/* 37 */       _entityToSpawn.m_6686_((_shootFrom.m_20154_()).f_82479_, (_shootFrom.m_20154_()).f_82480_, (_shootFrom.m_20154_()).f_82481_, 1.0F, 0.0F);
/* 38 */       projectileLevel.m_7967_((Entity)_entityToSpawn);
/*    */     } 
/*    */     
/* 41 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 42 */       _player.m_36335_().m_41524_(itemstack.m_41720_(), 21); }
/* 43 */      if (entity instanceof Player) { Player _player = (Player)entity;
/* 44 */       ItemStack _stktoremove = itemstack;
/* 45 */       _player.m_150109_().m_36022_(p -> (_stktoremove.m_41720_() == p.m_41720_()), 1, (Container)_player.f_36095_.m_39730_()); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletBallRangedItemUsedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */