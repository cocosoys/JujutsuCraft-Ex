/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIFistProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.FistOnInitialEntitySpawnProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.Pose;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.control.FlyingMoveControl;
/*     */ import net.minecraft.world.entity.ai.control.MoveControl;
/*     */ import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
/*     */ import net.minecraft.world.entity.ai.navigation.PathNavigation;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class FistEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public FistEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  43 */     this((EntityType<FistEntity>)JujutsucraftModEntities.FIST.get(), world);
/*     */   }
/*     */   
/*     */   public FistEntity(EntityType<FistEntity> type, Level world) {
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
/*     */   protected PathNavigation m_6037_(Level world) {
/*  62 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  67 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  73 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  78 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  83 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  88 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/*  93 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/*  98 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/*  99 */     FistOnInitialEntitySpawnProcedure.execute((Entity)this);
/* 100 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 105 */     super.m_6075_();
/* 106 */     AIFistProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/* 107 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 112 */     FistEntity fistEntity = this;
/* 113 */     Level world = m_9236_();
/* 114 */     double x = m_20185_();
/* 115 */     double y = m_20186_();
/* 116 */     double z = m_20189_();
/* 117 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)fistEntity));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 126 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 130 */     super.m_8107_();
/* 131 */     m_20242_(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 138 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 139 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 140 */     builder = builder.m_22268_(Attributes.f_22276_, 80.0D);
/* 141 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 142 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 143 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 144 */     builder = builder.m_22268_(Attributes.f_22280_, 0.3D);
/* 145 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\FistEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */