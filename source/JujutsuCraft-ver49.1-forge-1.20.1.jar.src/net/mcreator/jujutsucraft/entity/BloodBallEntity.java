/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIBloodBallProcedure;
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
/*     */ 
/*     */ public class BloodBallEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public BloodBallEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  34 */     this((EntityType<BloodBallEntity>)JujutsucraftModEntities.BLOOD_BALL.get(), world);
/*     */   }
/*     */   
/*     */   public BloodBallEntity(EntityType<BloodBallEntity> type, Level world) {
/*  38 */     super(type, world);
/*  39 */     m_274367_(0.6F);
/*  40 */     this.f_21364_ = 0;
/*  41 */     m_21557_(false);
/*  42 */     m_21530_();
/*  43 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  48 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  53 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  58 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  64 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  69 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/*  74 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  79 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  80 */       return false; 
/*  81 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  82 */       return false; 
/*  83 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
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
/* 121 */     AIBloodBallProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 126 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7324_(Entity entityIn) {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_6138_() {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 143 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 147 */     super.m_8107_();
/* 148 */     m_20242_(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 155 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 156 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 157 */     builder = builder.m_22268_(Attributes.f_22276_, 20.0D);
/* 158 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 159 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 160 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 161 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 162 */     builder = builder.m_22268_(Attributes.f_22280_, 0.0D);
/* 163 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\BloodBallEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */