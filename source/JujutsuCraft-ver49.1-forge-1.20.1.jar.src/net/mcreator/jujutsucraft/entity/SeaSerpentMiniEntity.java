/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AISeaSerpentProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.control.FlyingMoveControl;
/*     */ import net.minecraft.world.entity.ai.control.MoveControl;
/*     */ import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
/*     */ import net.minecraft.world.entity.ai.navigation.PathNavigation;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.LevelReader;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraftforge.common.ForgeMod;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class SeaSerpentMiniEntity extends PathfinderMob {
/*     */   public SeaSerpentMiniEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  35 */     this((EntityType<SeaSerpentMiniEntity>)JujutsucraftModEntities.SEA_SERPENT_MINI.get(), world);
/*     */   }
/*     */   
/*     */   public SeaSerpentMiniEntity(EntityType<SeaSerpentMiniEntity> type, Level world) {
/*  39 */     super(type, world);
/*  40 */     m_274367_(0.6F);
/*  41 */     this.f_21364_ = 0;
/*  42 */     m_21557_(false);
/*  43 */     m_21530_();
/*  44 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  49 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  54 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  59 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  65 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  70 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public double m_6048_() {
/*  75 */     return super.m_6048_() + -0.5D;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  80 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  85 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/*  90 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  95 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  96 */       return false; 
/*  97 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  98 */       return false; 
/*  99 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 104 */     super.m_6075_();
/* 105 */     AISeaSerpentProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6914_(LevelReader world) {
/* 110 */     return world.m_45784_((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6040_() {
/* 115 */     double x = m_20185_();
/* 116 */     double y = m_20186_();
/* 117 */     double z = m_20189_();
/* 118 */     Level world = m_9236_();
/* 119 */     SeaSerpentMiniEntity seaSerpentMiniEntity = this;
/* 120 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 129 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 133 */     super.m_8107_();
/* 134 */     m_20242_(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 141 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 142 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 143 */     builder = builder.m_22268_(Attributes.f_22276_, 15.0D);
/* 144 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 145 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 146 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 147 */     builder = builder.m_22268_(Attributes.f_22282_, 0.1D);
/* 148 */     builder = builder.m_22268_(Attributes.f_22280_, 0.3D);
/* 149 */     builder = builder.m_22268_((Attribute)ForgeMod.SWIM_SPEED.get(), 0.3D);
/* 150 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\SeaSerpentMiniEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */