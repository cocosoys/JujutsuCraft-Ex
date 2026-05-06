/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIBlueProcedure;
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
/*     */ public class BlueEntity
/*     */   extends PathfinderMob
/*     */ {
/*  39 */   public static final EntityDataAccessor<Boolean> DATA_flag_purple = SynchedEntityData.m_135353_(BlueEntity.class, EntityDataSerializers.f_135035_);
/*  40 */   public static final EntityDataAccessor<Boolean> DATA_flag_start = SynchedEntityData.m_135353_(BlueEntity.class, EntityDataSerializers.f_135035_);
/*     */   
/*     */   public BlueEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  43 */     this((EntityType<BlueEntity>)JujutsucraftModEntities.BLUE.get(), world);
/*     */   }
/*     */   
/*     */   public BlueEntity(EntityType<BlueEntity> type, Level world) {
/*  47 */     super(type, world);
/*  48 */     m_274367_(0.6F);
/*  49 */     this.f_21364_ = 0;
/*  50 */     m_21557_(false);
/*  51 */     m_21530_();
/*  52 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  57 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  62 */     super.m_8097_();
/*  63 */     this.f_19804_.m_135372_(DATA_flag_purple, Boolean.valueOf(false));
/*  64 */     this.f_19804_.m_135372_(DATA_flag_start, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  69 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  74 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  80 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  85 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/*  90 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  95 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  96 */       return false; 
/*  97 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  98 */       return false; 
/*  99 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/* 100 */       return false; 
/* 101 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/* 102 */       return false; 
/* 103 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/* 104 */       return false; 
/* 105 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/* 106 */       return false; 
/* 107 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/* 108 */       return false; 
/* 109 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/* 110 */       return false; 
/* 111 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/* 112 */       return false; 
/* 113 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/* 114 */       return false; 
/* 115 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/* 116 */       return false; 
/* 117 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 118 */       return false; 
/* 119 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/* 124 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 129 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 134 */     super.m_7380_(compound);
/* 135 */     compound.m_128379_("Dataflag_purple", ((Boolean)this.f_19804_.m_135370_(DATA_flag_purple)).booleanValue());
/* 136 */     compound.m_128379_("Dataflag_start", ((Boolean)this.f_19804_.m_135370_(DATA_flag_start)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 141 */     super.m_7378_(compound);
/* 142 */     if (compound.m_128441_("Dataflag_purple"))
/* 143 */       this.f_19804_.m_135381_(DATA_flag_purple, Boolean.valueOf(compound.m_128471_("Dataflag_purple"))); 
/* 144 */     if (compound.m_128441_("Dataflag_start")) {
/* 145 */       this.f_19804_.m_135381_(DATA_flag_start, Boolean.valueOf(compound.m_128471_("Dataflag_start")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 150 */     super.m_6075_();
/* 151 */     AIBlueProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 152 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 157 */     BlueEntity blueEntity = this;
/* 158 */     Level world = m_9236_();
/* 159 */     double x = m_20185_();
/* 160 */     double y = m_20186_();
/* 161 */     double z = m_20189_();
/* 162 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)blueEntity));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 171 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 175 */     super.m_8107_();
/* 176 */     m_20242_(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 183 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 184 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 185 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 186 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 187 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 188 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 189 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 190 */     builder = builder.m_22268_(Attributes.f_22280_, 0.0D);
/* 191 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\BlueEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */