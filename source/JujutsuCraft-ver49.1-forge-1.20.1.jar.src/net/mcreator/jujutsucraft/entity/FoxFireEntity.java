/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIEmberInsectsProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.control.FlyingMoveControl;
/*     */ import net.minecraft.world.entity.ai.control.MoveControl;
/*     */ import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
/*     */ import net.minecraft.world.entity.ai.navigation.PathNavigation;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FoxFireEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public FoxFireEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  33 */     this((EntityType<FoxFireEntity>)JujutsucraftModEntities.FOX_FIRE.get(), world);
/*     */   }
/*     */   
/*     */   public FoxFireEntity(EntityType<FoxFireEntity> type, Level world) {
/*  37 */     super(type, world);
/*  38 */     m_274367_(0.6F);
/*  39 */     this.f_21364_ = 0;
/*  40 */     m_21557_(false);
/*  41 */     m_21530_();
/*  42 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  47 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  52 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  57 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  63 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  68 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/*  73 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  78 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  79 */       return false; 
/*  80 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  81 */       return false; 
/*  82 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  83 */       return false; 
/*  84 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  85 */       return false; 
/*  86 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  87 */       return false; 
/*  88 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  89 */       return false; 
/*  90 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  91 */       return false; 
/*  92 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  93 */       return false; 
/*  94 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/*  95 */       return false; 
/*  96 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/*  97 */       return false; 
/*  98 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/*  99 */       return false; 
/* 100 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 101 */       return false; 
/* 102 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/* 107 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 112 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 117 */     super.m_6075_();
/* 118 */     AIEmberInsectsProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 123 */     double x = m_20185_();
/* 124 */     double y = m_20186_();
/* 125 */     double z = m_20189_();
/* 126 */     Level world = m_9236_();
/* 127 */     FoxFireEntity foxFireEntity = this;
/* 128 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 137 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 141 */     super.m_8107_();
/* 142 */     m_20242_(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 149 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 150 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 151 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 152 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 153 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 154 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 155 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 156 */     builder = builder.m_22268_(Attributes.f_22280_, 0.0D);
/* 157 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\FoxFireEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */