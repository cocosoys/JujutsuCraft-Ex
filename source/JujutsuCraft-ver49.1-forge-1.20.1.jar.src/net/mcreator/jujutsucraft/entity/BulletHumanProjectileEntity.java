/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletHitProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletHumanProjectileWhileProjectileFlyingTickProcedure;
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
/*     */ public class BulletHumanProjectileEntity extends AbstractArrow implements ItemSupplier {
/*  28 */   public static final ItemStack PROJECTILE_ITEM = new ItemStack((ItemLike)JujutsucraftModItems.HUMAN_STOCK.get());
/*     */   
/*     */   public BulletHumanProjectileEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  31 */     super((EntityType)JujutsucraftModEntities.BULLET_HUMAN_PROJECTILE.get(), world);
/*     */   }
/*     */   
/*     */   public BulletHumanProjectileEntity(EntityType<? extends BulletHumanProjectileEntity> type, Level world) {
/*  35 */     super(type, world);
/*     */   }
/*     */   
/*     */   public BulletHumanProjectileEntity(EntityType<? extends BulletHumanProjectileEntity> type, double x, double y, double z, Level world) {
/*  39 */     super(type, x, y, z, world);
/*     */   }
/*     */   
/*     */   public BulletHumanProjectileEntity(EntityType<? extends BulletHumanProjectileEntity> type, LivingEntity entity, Level world) {
/*  43 */     super(type, entity, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  48 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   public ItemStack m_7846_() {
/*  54 */     return PROJECTILE_ITEM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack m_7941_() {
/*  59 */     return PROJECTILE_ITEM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_7761_(LivingEntity entity) {
/*  64 */     super.m_7761_(entity);
/*  65 */     entity.m_21317_(entity.m_21234_() - 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_5790_(EntityHitResult entityHitResult) {
/*  70 */     super.m_5790_(entityHitResult);
/*  71 */     BulletHitProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8060_(BlockHitResult blockHitResult) {
/*  76 */     super.m_8060_(blockHitResult);
/*  77 */     BulletHitProcedure.execute((LevelAccessor)m_9236_(), blockHitResult.m_82425_().m_123341_(), blockHitResult.m_82425_().m_123342_(), blockHitResult.m_82425_().m_123343_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8119_() {
/*  82 */     super.m_8119_();
/*  83 */     BulletHumanProjectileWhileProjectileFlyingTickProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), m_19749_(), (Entity)this);
/*  84 */     if (this.f_36703_)
/*  85 */       m_146870_(); 
/*     */   }
/*     */   
/*     */   public static BulletHumanProjectileEntity shoot(Level world, LivingEntity entity, RandomSource source) {
/*  89 */     return shoot(world, entity, source, 2.0F, 6.0D, 0);
/*     */   }
/*     */   
/*     */   public static BulletHumanProjectileEntity shoot(Level world, LivingEntity entity, RandomSource source, float pullingPower) {
/*  93 */     return shoot(world, entity, source, pullingPower * 2.0F, 6.0D, 0);
/*     */   }
/*     */   
/*     */   public static BulletHumanProjectileEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
/*  97 */     BulletHumanProjectileEntity entityarrow = new BulletHumanProjectileEntity((EntityType<? extends BulletHumanProjectileEntity>)JujutsucraftModEntities.BULLET_HUMAN_PROJECTILE.get(), entity, world);
/*  98 */     entityarrow.m_6686_((entity.m_20252_(1.0F)).f_82479_, (entity.m_20252_(1.0F)).f_82480_, (entity.m_20252_(1.0F)).f_82481_, power * 2.0F, 0.0F);
/*  99 */     entityarrow.m_20225_(true);
/* 100 */     entityarrow.m_36762_(true);
/* 101 */     entityarrow.m_36781_(damage);
/* 102 */     entityarrow.m_36735_(knockback);
/* 103 */     world.m_7967_((Entity)entityarrow);
/* 104 */     return entityarrow;
/*     */   }
/*     */   
/*     */   public static BulletHumanProjectileEntity shoot(LivingEntity entity, LivingEntity target) {
/* 108 */     BulletHumanProjectileEntity entityarrow = new BulletHumanProjectileEntity((EntityType<? extends BulletHumanProjectileEntity>)JujutsucraftModEntities.BULLET_HUMAN_PROJECTILE.get(), entity, entity.m_9236_());
/* 109 */     double dx = target.m_20185_() - entity.m_20185_();
/* 110 */     double dy = target.m_20186_() + target.m_20192_() - 1.1D;
/* 111 */     double dz = target.m_20189_() - entity.m_20189_();
/* 112 */     entityarrow.m_6686_(dx, dy - entityarrow.m_20186_() + Math.hypot(dx, dz) * 0.20000000298023224D, dz, 4.0F, 12.0F);
/* 113 */     entityarrow.m_20225_(true);
/* 114 */     entityarrow.m_36781_(6.0D);
/* 115 */     entityarrow.m_36735_(0);
/* 116 */     entityarrow.m_36762_(true);
/* 117 */     entity.m_9236_().m_7967_((Entity)entityarrow);
/* 118 */     return entityarrow;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\BulletHumanProjectileEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */