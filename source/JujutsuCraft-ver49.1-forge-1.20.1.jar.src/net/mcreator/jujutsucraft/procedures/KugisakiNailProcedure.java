/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.mcreator.jujutsucraft.entity.BulletNailEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.Container;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.entity.projectile.AbstractArrow;
/*    */ import net.minecraft.world.entity.projectile.Projectile;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class KugisakiNailProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 25 */     if (entity == null)
/*    */       return; 
/* 27 */     double x_pos = 0.0D;
/* 28 */     double y_pos = 0.0D;
/* 29 */     double z_pos = 0.0D;
/* 30 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 31 */       _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/* 32 */      LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HAMMER.get() && 
/* 33 */       world instanceof Level) { Level _level = (Level)world;
/* 34 */       if (!_level.m_5776_()) {
/* 35 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.place")), SoundSource.NEUTRAL, 0.5F, 1.5F);
/*    */       } else {
/* 37 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.place")), SoundSource.NEUTRAL, 0.5F, 1.5F, false);
/*    */       }  }
/*    */ 
/*    */     
/* 41 */     Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/* 42 */       Mob mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/* 43 */       Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/* 44 */       mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/* 45 */       RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*    */     } 
/* 47 */     entity.getPersistentData().m_128347_("Damage", 0.5D);
/* 48 */     DamageFixProcedure.execute(entity);
/*    */     
/* 50 */     Entity _shootFrom = entity;
/* 51 */     Level projectileLevel = _shootFrom.m_9236_();
/* 52 */     if (!projectileLevel.m_5776_()) {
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
/* 64 */       Projectile _entityToSpawn = (new Object() { public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) { BulletNailEntity bulletNailEntity = new BulletNailEntity((EntityType)JujutsucraftModEntities.BULLET_NAIL.get(), level); bulletNailEntity.m_5602_(shooter); bulletNailEntity.m_36781_(damage); bulletNailEntity.m_36735_(knockback); bulletNailEntity.m_20225_(true); bulletNailEntity.m_36762_(true); ((AbstractArrow)bulletNailEntity).f_36705_ = AbstractArrow.Pickup.ALLOWED; return (Projectile)bulletNailEntity; } }).getArrow(projectileLevel, entity, (float)entity.getPersistentData().m_128459_("Damage"), 0);
/* 65 */       _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1D, _shootFrom.m_20189_());
/* 66 */       _entityToSpawn.m_6686_((_shootFrom.m_20154_()).f_82479_, (_shootFrom.m_20154_()).f_82480_, (_shootFrom.m_20154_()).f_82481_, 3.0F, 0.0F);
/* 67 */       projectileLevel.m_7967_((Entity)_entityToSpawn);
/*    */     } 
/*    */     
/* 70 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 71 */       ItemStack _stktoremove = new ItemStack((ItemLike)JujutsucraftModItems.NAIL.get());
/* 72 */       _player.m_150109_().m_36022_(p -> (_stktoremove.m_41720_() == p.m_41720_()), 1, (Container)_player.f_36095_.m_39730_()); }
/*    */     
/* 74 */     entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KugisakiNailProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */