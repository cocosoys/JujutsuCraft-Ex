/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletBallProjectileProjectileHitsBlockProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletBallProjectileProjectileHitsLivingEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletBallProjectileWhileProjectileFlyingTickProcedure;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.projectile.AbstractArrow;
/*     */ import net.minecraft.world.entity.projectile.ItemSupplier;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.BlockHitResult;
/*     */ import net.minecraft.world.phys.EntityHitResult;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ 
/*     */ @OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
/*     */ public class BulletBallProjectileEntity extends AbstractArrow implements ItemSupplier {
/*  29 */   public static final ItemStack PROJECTILE_ITEM = new ItemStack((ItemLike)JujutsucraftModItems.BULLET_BALL.get());
/*     */   
/*     */   public BulletBallProjectileEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  32 */     super((EntityType)JujutsucraftModEntities.BULLET_BALL_PROJECTILE.get(), world);
/*     */   }
/*     */   
/*     */   public BulletBallProjectileEntity(EntityType<? extends BulletBallProjectileEntity> type, Level world) {
/*  36 */     super(type, world);
/*     */   }
/*     */   
/*     */   public BulletBallProjectileEntity(EntityType<? extends BulletBallProjectileEntity> type, double x, double y, double z, Level world) {
/*  40 */     super(type, x, y, z, world);
/*     */   }
/*     */   
/*     */   public BulletBallProjectileEntity(EntityType<? extends BulletBallProjectileEntity> type, LivingEntity entity, Level world) {
/*  44 */     super(type, entity, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  49 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   public ItemStack m_7846_() {
/*  55 */     return PROJECTILE_ITEM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack m_7941_() {
/*  60 */     return PROJECTILE_ITEM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_7761_(LivingEntity entity) {
/*  65 */     super.m_7761_(entity);
/*  66 */     entity.m_21317_(entity.m_21234_() - 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_5790_(EntityHitResult entityHitResult) {
/*  71 */     super.m_5790_(entityHitResult);
/*  72 */     BulletBallProjectileProjectileHitsLivingEntityProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), m_19749_());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8060_(BlockHitResult blockHitResult) {
/*  77 */     super.m_8060_(blockHitResult);
/*  78 */     BulletBallProjectileProjectileHitsBlockProcedure.execute((LevelAccessor)m_9236_(), blockHitResult.m_82425_().m_123341_(), blockHitResult.m_82425_().m_123342_(), blockHitResult.m_82425_().m_123343_(), m_19749_());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8119_() {
/*  83 */     super.m_8119_();
/*  84 */     BulletBallProjectileWhileProjectileFlyingTickProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), m_19749_(), (Entity)this);
/*  85 */     if (this.f_36703_)
/*  86 */       m_146870_(); 
/*     */   }
/*     */   
/*     */   public static BulletBallProjectileEntity shoot(Level world, LivingEntity entity, RandomSource source) {
/*  90 */     return shoot(world, entity, source, 1.0F, 0.0D, 0);
/*     */   }
/*     */   
/*     */   public static BulletBallProjectileEntity shoot(Level world, LivingEntity entity, RandomSource source, float pullingPower) {
/*  94 */     return shoot(world, entity, source, pullingPower * 1.0F, 0.0D, 0);
/*     */   }
/*     */   
/*     */   public static BulletBallProjectileEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
/*  98 */     BulletBallProjectileEntity entityarrow = new BulletBallProjectileEntity((EntityType<? extends BulletBallProjectileEntity>)JujutsucraftModEntities.BULLET_BALL_PROJECTILE.get(), entity, world);
/*  99 */     entityarrow.m_6686_((entity.m_20252_(1.0F)).f_82479_, (entity.m_20252_(1.0F)).f_82480_, (entity.m_20252_(1.0F)).f_82481_, power * 2.0F, 0.0F);
/* 100 */     entityarrow.m_20225_(true);
/* 101 */     entityarrow.m_36762_(true);
/* 102 */     entityarrow.m_36781_(damage);
/* 103 */     entityarrow.m_36735_(knockback);
/* 104 */     world.m_7967_((Entity)entityarrow);
/* 105 */     return entityarrow;
/*     */   }
/*     */   
/*     */   public static BulletBallProjectileEntity shoot(LivingEntity entity, LivingEntity target) {
/* 109 */     BulletBallProjectileEntity entityarrow = new BulletBallProjectileEntity((EntityType<? extends BulletBallProjectileEntity>)JujutsucraftModEntities.BULLET_BALL_PROJECTILE.get(), entity, entity.m_9236_());
/* 110 */     double dx = target.m_20185_() - entity.m_20185_();
/* 111 */     double dy = target.m_20186_() + target.m_20192_() - 1.1D;
/* 112 */     double dz = target.m_20189_() - entity.m_20189_();
/* 113 */     entityarrow.m_6686_(dx, dy - entityarrow.m_20186_() + Math.hypot(dx, dz) * 0.20000000298023224D, dz, 2.0F, 12.0F);
/* 114 */     entityarrow.m_20225_(true);
/* 115 */     entityarrow.m_36781_(0.0D);
/* 116 */     entityarrow.m_36735_(0);
/* 117 */     entityarrow.m_36762_(true);
/* 118 */     entity.m_9236_().m_7967_((Entity)entityarrow);
/* 119 */     return entityarrow;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\BulletBallProjectileEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */