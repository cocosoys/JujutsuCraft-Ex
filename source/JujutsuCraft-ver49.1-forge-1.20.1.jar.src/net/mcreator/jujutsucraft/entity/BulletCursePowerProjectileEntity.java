/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletCursePowerProjectileProjectileHitsLivingEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletCursePowerWhileBulletFlyingTickProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletSkeletonBulletHitsBlockProcedure;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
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
/*     */ import net.minecraft.world.level.block.Blocks;
/*     */ import net.minecraft.world.phys.BlockHitResult;
/*     */ import net.minecraft.world.phys.EntityHitResult;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ @OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
/*     */ public class BulletCursePowerProjectileEntity extends AbstractArrow implements ItemSupplier {
/*  32 */   public static final ItemStack PROJECTILE_ITEM = new ItemStack((ItemLike)Blocks.f_50016_);
/*     */   
/*     */   public BulletCursePowerProjectileEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  35 */     super((EntityType)JujutsucraftModEntities.BULLET_CURSE_POWER_PROJECTILE.get(), world);
/*     */   }
/*     */   
/*     */   public BulletCursePowerProjectileEntity(EntityType<? extends BulletCursePowerProjectileEntity> type, Level world) {
/*  39 */     super(type, world);
/*     */   }
/*     */   
/*     */   public BulletCursePowerProjectileEntity(EntityType<? extends BulletCursePowerProjectileEntity> type, double x, double y, double z, Level world) {
/*  43 */     super(type, x, y, z, world);
/*     */   }
/*     */   
/*     */   public BulletCursePowerProjectileEntity(EntityType<? extends BulletCursePowerProjectileEntity> type, LivingEntity entity, Level world) {
/*  47 */     super(type, entity, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  52 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   public ItemStack m_7846_() {
/*  58 */     return PROJECTILE_ITEM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack m_7941_() {
/*  63 */     return PROJECTILE_ITEM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_7761_(LivingEntity entity) {
/*  68 */     super.m_7761_(entity);
/*  69 */     entity.m_21317_(entity.m_21234_() - 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_5790_(EntityHitResult entityHitResult) {
/*  74 */     super.m_5790_(entityHitResult);
/*  75 */     BulletCursePowerProjectileProjectileHitsLivingEntityProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this, m_19749_());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8060_(BlockHitResult blockHitResult) {
/*  80 */     super.m_8060_(blockHitResult);
/*  81 */     BulletSkeletonBulletHitsBlockProcedure.execute((LevelAccessor)m_9236_(), blockHitResult.m_82425_().m_123341_(), blockHitResult.m_82425_().m_123342_(), blockHitResult.m_82425_().m_123343_(), m_19749_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8119_() {
/*  86 */     super.m_8119_();
/*  87 */     BulletCursePowerWhileBulletFlyingTickProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), m_19749_(), (Entity)this);
/*  88 */     if (this.f_36703_)
/*  89 */       m_146870_(); 
/*     */   }
/*     */   
/*     */   public static BulletCursePowerProjectileEntity shoot(Level world, LivingEntity entity, RandomSource source) {
/*  93 */     return shoot(world, entity, source, 1.0F, 5.0D, 5);
/*     */   }
/*     */   
/*     */   public static BulletCursePowerProjectileEntity shoot(Level world, LivingEntity entity, RandomSource source, float pullingPower) {
/*  97 */     return shoot(world, entity, source, pullingPower * 1.0F, 5.0D, 5);
/*     */   }
/*     */   
/*     */   public static BulletCursePowerProjectileEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
/* 101 */     BulletCursePowerProjectileEntity entityarrow = new BulletCursePowerProjectileEntity((EntityType<? extends BulletCursePowerProjectileEntity>)JujutsucraftModEntities.BULLET_CURSE_POWER_PROJECTILE.get(), entity, world);
/* 102 */     entityarrow.m_6686_((entity.m_20252_(1.0F)).f_82479_, (entity.m_20252_(1.0F)).f_82480_, (entity.m_20252_(1.0F)).f_82481_, power * 2.0F, 0.0F);
/* 103 */     entityarrow.m_20225_(true);
/* 104 */     entityarrow.m_36762_(false);
/* 105 */     entityarrow.m_36781_(damage);
/* 106 */     entityarrow.m_36735_(knockback);
/* 107 */     world.m_7967_((Entity)entityarrow);
/* 108 */     world.m_6263_(null, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.PLAYERS, 1.0F, 1.0F / (random.m_188501_() * 0.5F + 1.0F) + power / 2.0F);
/* 109 */     return entityarrow;
/*     */   }
/*     */   
/*     */   public static BulletCursePowerProjectileEntity shoot(LivingEntity entity, LivingEntity target) {
/* 113 */     BulletCursePowerProjectileEntity entityarrow = new BulletCursePowerProjectileEntity((EntityType<? extends BulletCursePowerProjectileEntity>)JujutsucraftModEntities.BULLET_CURSE_POWER_PROJECTILE.get(), entity, entity.m_9236_());
/* 114 */     double dx = target.m_20185_() - entity.m_20185_();
/* 115 */     double dy = target.m_20186_() + target.m_20192_() - 1.1D;
/* 116 */     double dz = target.m_20189_() - entity.m_20189_();
/* 117 */     entityarrow.m_6686_(dx, dy - entityarrow.m_20186_() + Math.hypot(dx, dz) * 0.20000000298023224D, dz, 2.0F, 12.0F);
/* 118 */     entityarrow.m_20225_(true);
/* 119 */     entityarrow.m_36781_(5.0D);
/* 120 */     entityarrow.m_36735_(5);
/* 121 */     entityarrow.m_36762_(false);
/* 122 */     entity.m_9236_().m_7967_((Entity)entityarrow);
/* 123 */     entity.m_9236_().m_6263_(null, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.PLAYERS, 1.0F, 1.0F / (RandomSource.m_216327_().m_188501_() * 0.5F + 1.0F));
/* 124 */     return entityarrow;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\BulletCursePowerProjectileEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */