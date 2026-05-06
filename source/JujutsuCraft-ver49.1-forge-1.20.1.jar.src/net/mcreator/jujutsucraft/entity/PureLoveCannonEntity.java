/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIPureLoveCannonProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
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
/*     */ public class PureLoveCannonEntity
/*     */   extends PathfinderMob
/*     */ {
/*  39 */   public static final EntityDataAccessor<Boolean> DATA_move = SynchedEntityData.m_135353_(PureLoveCannonEntity.class, EntityDataSerializers.f_135035_);
/*     */   
/*     */   public PureLoveCannonEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  42 */     this((EntityType<PureLoveCannonEntity>)JujutsucraftModEntities.PURE_LOVE_CANNON.get(), world);
/*     */   }
/*     */   
/*     */   public PureLoveCannonEntity(EntityType<PureLoveCannonEntity> type, Level world) {
/*  46 */     super(type, world);
/*  47 */     m_274367_(0.6F);
/*  48 */     this.f_21364_ = 0;
/*  49 */     m_21557_(false);
/*  50 */     m_21530_();
/*  51 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  56 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  61 */     super.m_8097_();
/*  62 */     this.f_19804_.m_135372_(DATA_move, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  67 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  72 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  78 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  83 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/*  88 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  93 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  94 */       return false; 
/*  95 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  96 */       return false; 
/*  97 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  98 */       return false; 
/*  99 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/* 100 */       return false; 
/* 101 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/* 102 */       return false; 
/* 103 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/* 104 */       return false; 
/* 105 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/* 106 */       return false; 
/* 107 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/* 108 */       return false; 
/* 109 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/* 110 */       return false; 
/* 111 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/* 112 */       return false; 
/* 113 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/* 114 */       return false; 
/* 115 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 116 */       return false; 
/* 117 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/* 122 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 127 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 132 */     super.m_7380_(compound);
/* 133 */     compound.m_128379_("Datamove", ((Boolean)this.f_19804_.m_135370_(DATA_move)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 138 */     super.m_7378_(compound);
/* 139 */     if (compound.m_128441_("Datamove")) {
/* 140 */       this.f_19804_.m_135381_(DATA_move, Boolean.valueOf(compound.m_128471_("Datamove")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 145 */     super.m_6075_();
/* 146 */     AIPureLoveCannonProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 147 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 152 */     double x = m_20185_();
/* 153 */     double y = m_20186_();
/* 154 */     double z = m_20189_();
/* 155 */     Level world = m_9236_();
/* 156 */     PureLoveCannonEntity pureLoveCannonEntity = this;
/* 157 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 162 */     PureLoveCannonEntity pureLoveCannonEntity = this;
/* 163 */     Level world = m_9236_();
/* 164 */     double x = m_20185_();
/* 165 */     double y = m_20186_();
/* 166 */     double z = m_20189_();
/* 167 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)pureLoveCannonEntity));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 176 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 180 */     super.m_8107_();
/* 181 */     m_20242_(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 188 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 189 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 190 */     builder = builder.m_22268_(Attributes.f_22276_, 400.0D);
/* 191 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 192 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 193 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 194 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 195 */     builder = builder.m_22268_(Attributes.f_22280_, 0.0D);
/* 196 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\PureLoveCannonEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */