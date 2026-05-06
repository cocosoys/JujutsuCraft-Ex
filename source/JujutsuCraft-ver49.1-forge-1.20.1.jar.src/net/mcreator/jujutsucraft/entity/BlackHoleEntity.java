/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIBlueProcedure;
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
/*     */ 
/*     */ public class BlackHoleEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public BlackHoleEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  37 */     this((EntityType<BlackHoleEntity>)JujutsucraftModEntities.BLACK_HOLE.get(), world);
/*     */   }
/*     */   
/*     */   public BlackHoleEntity(EntityType<BlackHoleEntity> type, Level world) {
/*  41 */     super(type, world);
/*  42 */     m_274367_(0.6F);
/*  43 */     this.f_21364_ = 0;
/*  44 */     m_21557_(false);
/*  45 */     m_21530_();
/*  46 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  51 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  56 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  61 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  67 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  72 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/*  77 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  82 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  83 */       return false; 
/*  84 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  85 */       return false; 
/*  86 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  87 */       return false; 
/*  88 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  89 */       return false; 
/*  90 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  91 */       return false; 
/*  92 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  93 */       return false; 
/*  94 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  95 */       return false; 
/*  96 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  97 */       return false; 
/*  98 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  99 */       return false; 
/* 100 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/* 101 */       return false; 
/* 102 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/* 103 */       return false; 
/* 104 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/* 105 */       return false; 
/* 106 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 107 */       return false; 
/* 108 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/* 113 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 118 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 123 */     super.m_6075_();
/* 124 */     AIBlueProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 125 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 130 */     double x = m_20185_();
/* 131 */     double y = m_20186_();
/* 132 */     double z = m_20189_();
/* 133 */     Level world = m_9236_();
/* 134 */     BlackHoleEntity blackHoleEntity = this;
/* 135 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 140 */     BlackHoleEntity blackHoleEntity = this;
/* 141 */     Level world = m_9236_();
/* 142 */     double x = m_20185_();
/* 143 */     double y = m_20186_();
/* 144 */     double z = m_20189_();
/* 145 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)blackHoleEntity));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 154 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 158 */     super.m_8107_();
/* 159 */     m_20242_(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 166 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 167 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 168 */     builder = builder.m_22268_(Attributes.f_22276_, 250.0D);
/* 169 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 170 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 171 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 172 */     builder = builder.m_22268_(Attributes.f_22278_, 15.0D);
/* 173 */     builder = builder.m_22268_(Attributes.f_22280_, 0.0D);
/* 174 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\BlackHoleEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */