/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIFlameArrowProcedure;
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
/*     */ public class FlameArrowEntity
/*     */   extends PathfinderMob
/*     */ {
/*  34 */   public static final EntityDataAccessor<Boolean> DATA_sync = SynchedEntityData.m_135353_(FlameArrowEntity.class, EntityDataSerializers.f_135035_);
/*  35 */   public static final EntityDataAccessor<Boolean> DATA_sync2 = SynchedEntityData.m_135353_(FlameArrowEntity.class, EntityDataSerializers.f_135035_);
/*     */   
/*     */   public FlameArrowEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  38 */     this((EntityType<FlameArrowEntity>)JujutsucraftModEntities.FLAME_ARROW.get(), world);
/*     */   }
/*     */   
/*     */   public FlameArrowEntity(EntityType<FlameArrowEntity> type, Level world) {
/*  42 */     super(type, world);
/*  43 */     m_274367_(0.6F);
/*  44 */     this.f_21364_ = 0;
/*  45 */     m_21557_(true);
/*  46 */     m_21530_();
/*  47 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  52 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  57 */     super.m_8097_();
/*  58 */     this.f_19804_.m_135372_(DATA_sync, Boolean.valueOf(false));
/*  59 */     this.f_19804_.m_135372_(DATA_sync2, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  64 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  69 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  74 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/*  79 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  84 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  85 */       return false; 
/*  86 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  87 */       return false; 
/*  88 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  89 */       return false; 
/*  90 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  91 */       return false; 
/*  92 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/*  97 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 102 */     super.m_7380_(compound);
/* 103 */     compound.m_128379_("Datasync", ((Boolean)this.f_19804_.m_135370_(DATA_sync)).booleanValue());
/* 104 */     compound.m_128379_("Datasync2", ((Boolean)this.f_19804_.m_135370_(DATA_sync2)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 109 */     super.m_7378_(compound);
/* 110 */     if (compound.m_128441_("Datasync"))
/* 111 */       this.f_19804_.m_135381_(DATA_sync, Boolean.valueOf(compound.m_128471_("Datasync"))); 
/* 112 */     if (compound.m_128441_("Datasync2")) {
/* 113 */       this.f_19804_.m_135381_(DATA_sync2, Boolean.valueOf(compound.m_128471_("Datasync2")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 118 */     super.m_6075_();
/* 119 */     AIFlameArrowProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 128 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 132 */     super.m_8107_();
/* 133 */     m_20242_(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 140 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 141 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 142 */     builder = builder.m_22268_(Attributes.f_22276_, 400.0D);
/* 143 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 144 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 145 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 146 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 147 */     builder = builder.m_22268_(Attributes.f_22280_, 0.3D);
/* 148 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\FlameArrowEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */