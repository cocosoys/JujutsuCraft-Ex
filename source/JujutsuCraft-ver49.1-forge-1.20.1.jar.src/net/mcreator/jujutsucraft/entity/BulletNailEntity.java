/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletNailProjectileHitsBlockProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletNailProjectileHitsLivingEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.BulletNailWhileProjectileFlyingTickProcedure;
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
/*     */ import net.minecraft.world.phys.BlockHitResult;
/*     */ import net.minecraft.world.phys.EntityHitResult;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ @OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
/*     */ public class BulletNailEntity extends AbstractArrow implements ItemSupplier {
/*  32 */   public static final ItemStack PROJECTILE_ITEM = new ItemStack((ItemLike)JujutsucraftModItems.NAIL.get());
/*     */   
/*     */   public BulletNailEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  35 */     super((EntityType)JujutsucraftModEntities.BULLET_NAIL.get(), world);
/*     */   }
/*     */   
/*     */   public BulletNailEntity(EntityType<? extends BulletNailEntity> type, Level world) {
/*  39 */     super(type, world);
/*     */   }
/*     */   
/*     */   public BulletNailEntity(EntityType<? extends BulletNailEntity> type, double x, double y, double z, Level world) {
/*  43 */     super(type, x, y, z, world);
/*     */   }
/*     */   
/*     */   public BulletNailEntity(EntityType<? extends BulletNailEntity> type, LivingEntity entity, Level world) {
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
/*  75 */     BulletNailProjectileHitsLivingEntityProcedure.execute(entityHitResult.m_82443_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8060_(BlockHitResult blockHitResult) {
/*  80 */     super.m_8060_(blockHitResult);
/*  81 */     BulletNailProjectileHitsBlockProcedure.execute((LevelAccessor)m_9236_(), blockHitResult.m_82425_().m_123341_(), blockHitResult.m_82425_().m_123342_(), blockHitResult.m_82425_().m_123343_());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8119_() {
/*  86 */     super.m_8119_();
/*  87 */     BulletNailWhileProjectileFlyingTickProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), m_19749_(), (Entity)this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static BulletNailEntity shoot(Level world, LivingEntity entity, RandomSource source) {
/*  93 */     return shoot(world, entity, source, 1.0F, 1.0D, 0);
/*     */   }
/*     */   
/*     */   public static BulletNailEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
/*  97 */     BulletNailEntity entityarrow = new BulletNailEntity((EntityType<? extends BulletNailEntity>)JujutsucraftModEntities.BULLET_NAIL.get(), entity, world);
/*  98 */     entityarrow.m_6686_((entity.m_20252_(1.0F)).f_82479_, (entity.m_20252_(1.0F)).f_82480_, (entity.m_20252_(1.0F)).f_82481_, power * 2.0F, 0.0F);
/*  99 */     entityarrow.m_20225_(true);
/* 100 */     entityarrow.m_36762_(true);
/* 101 */     entityarrow.m_36781_(damage);
/* 102 */     entityarrow.m_36735_(knockback);
/* 103 */     world.m_7967_((Entity)entityarrow);
/* 104 */     world.m_6263_(null, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.place")), SoundSource.PLAYERS, 1.0F, 1.0F / (random.m_188501_() * 0.5F + 1.0F) + power / 2.0F);
/* 105 */     return entityarrow;
/*     */   }
/*     */   
/*     */   public static BulletNailEntity shoot(LivingEntity entity, LivingEntity target) {
/* 109 */     BulletNailEntity entityarrow = new BulletNailEntity((EntityType<? extends BulletNailEntity>)JujutsucraftModEntities.BULLET_NAIL.get(), entity, entity.m_9236_());
/* 110 */     double dx = target.m_20185_() - entity.m_20185_();
/* 111 */     double dy = target.m_20186_() + target.m_20192_() - 1.1D;
/* 112 */     double dz = target.m_20189_() - entity.m_20189_();
/* 113 */     entityarrow.m_6686_(dx, dy - entityarrow.m_20186_() + Math.hypot(dx, dz) * 0.20000000298023224D, dz, 2.0F, 12.0F);
/* 114 */     entityarrow.m_20225_(true);
/* 115 */     entityarrow.m_36781_(1.0D);
/* 116 */     entityarrow.m_36735_(0);
/* 117 */     entityarrow.m_36762_(true);
/* 118 */     entity.m_9236_().m_7967_((Entity)entityarrow);
/* 119 */     entity.m_9236_().m_6263_(null, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.place")), SoundSource.PLAYERS, 1.0F, 1.0F / (RandomSource.m_216327_().m_188501_() * 0.5F + 1.0F));
/* 120 */     return entityarrow;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\BulletNailEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */