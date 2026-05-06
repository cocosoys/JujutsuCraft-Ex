/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AILiquidMetalProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.Pose;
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
/*     */ public class LiquidMetalEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public LiquidMetalEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  36 */     this((EntityType<LiquidMetalEntity>)JujutsucraftModEntities.LIQUID_METAL.get(), world);
/*     */   }
/*     */   
/*     */   public LiquidMetalEntity(EntityType<LiquidMetalEntity> type, Level world) {
/*  40 */     super(type, world);
/*  41 */     m_274367_(0.6F);
/*  42 */     this.f_21364_ = 0;
/*  43 */     m_21557_(false);
/*  44 */     m_21530_();
/*  45 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  50 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  55 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  60 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  66 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  71 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/*  76 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  81 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  82 */       return false; 
/*  83 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  84 */       return false; 
/*  85 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  86 */       return false; 
/*  87 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  88 */       return false; 
/*  89 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  90 */       return false; 
/*  91 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  92 */       return false; 
/*  93 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  94 */       return false; 
/*  95 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  96 */       return false; 
/*  97 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/*  98 */       return false; 
/*  99 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/* 100 */       return false; 
/* 101 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/* 102 */       return false; 
/* 103 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 104 */       return false; 
/* 105 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/* 110 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 115 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 120 */     super.m_6075_();
/* 121 */     AILiquidMetalProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 122 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 127 */     double x = m_20185_();
/* 128 */     double y = m_20186_();
/* 129 */     double z = m_20189_();
/* 130 */     Level world = m_9236_();
/* 131 */     LiquidMetalEntity liquidMetalEntity = this;
/* 132 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 137 */     LiquidMetalEntity liquidMetalEntity = this;
/* 138 */     Level world = m_9236_();
/* 139 */     double x = m_20185_();
/* 140 */     double y = m_20186_();
/* 141 */     double z = m_20189_();
/* 142 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)liquidMetalEntity));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 151 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 155 */     super.m_8107_();
/* 156 */     m_20242_(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 163 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 164 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 165 */     builder = builder.m_22268_(Attributes.f_22276_, 100.0D);
/* 166 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 167 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 168 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 169 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 170 */     builder = builder.m_22268_(Attributes.f_22280_, 0.0D);
/* 171 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\LiquidMetalEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */