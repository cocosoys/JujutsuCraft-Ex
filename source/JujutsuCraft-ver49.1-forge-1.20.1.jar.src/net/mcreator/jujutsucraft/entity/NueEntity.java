/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AINueProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.DieTenShadowsTechniqueProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.TenShadowsTechniqueProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResult;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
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
/*     */ import net.minecraft.world.entity.ai.goal.FloatGoal;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
/*     */ import net.minecraft.world.entity.ai.navigation.PathNavigation;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ import software.bernie.geckolib.animatable.GeoEntity;
/*     */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*     */ import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
/*     */ import software.bernie.geckolib.core.animation.AnimatableManager;
/*     */ import software.bernie.geckolib.core.animation.AnimationController;
/*     */ import software.bernie.geckolib.core.animation.AnimationState;
/*     */ import software.bernie.geckolib.core.animation.RawAnimation;
/*     */ import software.bernie.geckolib.core.object.PlayState;
/*     */ import software.bernie.geckolib.util.GeckoLibUtil;
/*     */ 
/*     */ public class NueEntity
/*     */   extends Monster
/*     */   implements GeoEntity {
/*  74 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(NueEntity.class, EntityDataSerializers.f_135035_);
/*  75 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(NueEntity.class, EntityDataSerializers.f_135030_);
/*  76 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(NueEntity.class, EntityDataSerializers.f_135030_);
/*  77 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  81 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  84 */   public NueEntity(PlayMessages.SpawnEntity packet, Level world) { this((EntityType<NueEntity>)JujutsucraftModEntities.NUE.get(), world); } protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "nue"); } public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); } public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); } public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected PathNavigation m_6037_(Level world) { return (PathNavigation)new FlyingPathNavigation((Mob)this, world); } protected void m_8099_() { super.m_8099_(); this.f_21345_.m_25352_(1, new Goal() { public boolean m_8036_() { if (NueEntity.this.m_5448_() != null && !NueEntity.this.m_21566_().m_24995_()) { double x = NueEntity.this.m_20185_(); double y = NueEntity.this.m_20186_(); double z = NueEntity.this.m_20189_(); NueEntity nueEntity = NueEntity.this; Level world = NueEntity.this.m_9236_(); return LogicAttackTargetProcedure.execute((Entity)nueEntity); }  return false; } public boolean m_8045_() { return (NueEntity.this.m_21566_().m_24995_() && NueEntity.this.m_5448_() != null && NueEntity.this.m_5448_().m_6084_()); } public void m_8056_() { LivingEntity livingentity = NueEntity.this.m_5448_(); Vec3 vec3d = livingentity.m_20299_(1.0F); NueEntity.this.f_21342_.m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 2.0D); } public void m_8037_() { LivingEntity livingentity = NueEntity.this.m_5448_(); if (NueEntity.this.m_20191_().m_82381_(livingentity.m_20191_())) { NueEntity.this.m_7327_((Entity)livingentity); } else { double d0 = NueEntity.this.m_20280_((Entity)livingentity); if (d0 < 0.0D) { Vec3 vec3d = livingentity.m_20299_(1.0F); NueEntity.this.f_21342_.m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 2.0D); }  }  } }
/*     */       ); this.f_21345_.m_25352_(2, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.4D, true) { protected double m_6639_(LivingEntity entity) { return 0.0D; } public boolean m_8036_() { double x = NueEntity.this.m_20185_(); double y = NueEntity.this.m_20186_(); double z = NueEntity.this.m_20189_(); NueEntity nueEntity = NueEntity.this; Level world = NueEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)nueEntity)); } }
/*     */       ); this.f_21346_.m_25352_(3, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0])); this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false) { public boolean m_8036_() { double x = NueEntity.this.m_20185_(); double y = NueEntity.this.m_20186_(); double z = NueEntity.this.m_20189_(); NueEntity nueEntity = NueEntity.this; Level world = NueEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)nueEntity)); } public boolean m_8045_() { double x = NueEntity.this.m_20185_(); double y = NueEntity.this.m_20186_(); double z = NueEntity.this.m_20189_(); NueEntity nueEntity = NueEntity.this; Level world = NueEntity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)nueEntity)); } }
/*     */       ); this.f_21346_.m_25352_(5, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false) { public boolean m_8036_() { double x = NueEntity.this.m_20185_(); double y = NueEntity.this.m_20186_(); double z = NueEntity.this.m_20189_(); NueEntity nueEntity = NueEntity.this; Level world = NueEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)nueEntity)); } public boolean m_8045_() { double x = NueEntity.this.m_20185_(); double y = NueEntity.this.m_20186_(); double z = NueEntity.this.m_20189_(); NueEntity nueEntity = NueEntity.this; Level world = NueEntity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)nueEntity)); } }
/*  88 */       ); this.f_21345_.m_25352_(6, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D)); this.f_21345_.m_25352_(7, (Goal)new RandomLookAroundGoal((Mob)this)); this.f_21345_.m_25352_(8, (Goal)new FloatGoal((Mob)this)); } public MobType m_6336_() { return MobType.f_21640_; } public NueEntity(EntityType<NueEntity> type, Level world) { super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 409 */     this.prevAnim = "empty"; this.f_21364_ = 0; m_21557_(false); m_274367_(0.6F); m_21530_(); this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true); }
/*     */   public boolean m_6785_(double distanceToClosestPlayer) { return false; }
/*     */   public double m_6048_() { return super.m_6048_() + -2.5D; }
/* 412 */   public SoundEvent m_7975_(DamageSource ds) { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt")); } public SoundEvent m_5592_() { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death")); } public boolean m_142535_(float l, float d, DamageSource source) { return false; } public boolean m_6469_(DamageSource source, float amount) { if (source.m_276093_(DamageTypes.f_268671_)) return false;  if (source.m_276093_(DamageTypes.f_268450_)) return false;  return super.m_6469_(source, amount); } private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 413 */     if (!syncedAnim.equals("undefined")) {
/* 414 */       this.animationprocedure = syncedAnim;
/* 415 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 417 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 418 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 419 */         event.getController().forceAnimationReset();
/* 420 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 421 */         this.prevAnim = this.animationprocedure;
/* 422 */         return PlayState.CONTINUE;
/* 423 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 424 */         this.animationprocedure = "empty";
/* 425 */         this.prevAnim = "empty";
/* 426 */         return PlayState.STOP;
/*     */       } 
/* 428 */       return PlayState.CONTINUE;
/*     */     } 
/* 430 */     this.prevAnim = "empty";
/* 431 */     return PlayState.STOP; } public void m_6667_(DamageSource source) { super.m_6667_(source); DieTenShadowsTechniqueProcedure.execute((LevelAccessor)m_9236_(), (Entity)this); } public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) { SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag); SetTagProcedure.execute((LevelAccessor)world, (Entity)this); return retval; } public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); } public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  } public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) { ItemStack itemstack = sourceentity.m_21120_(hand); InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_()); super.m_6071_(sourceentity, hand); sourceentity.m_20329_((Entity)this); double x = m_20185_(); double y = m_20186_(); double z = m_20189_(); NueEntity nueEntity = this; Level world = m_9236_(); TenShadowsTechniqueProcedure.execute((LevelAccessor)world, x, y, z, (Entity)nueEntity, (Entity)sourceentity); return retval; } public void m_6075_() { super.m_6075_(); AINueProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this); m_6210_(); } public EntityDimensions m_6972_(Pose p_33597_) { NueEntity nueEntity = this; Level world = m_9236_(); double x = m_20185_(); double y = nueEntity.m_20186_(); double z = nueEntity.m_20189_(); return super.m_6972_(p_33597_).m_20388_((float)SizeByNBTProcedure.execute((Entity)nueEntity)); } public void m_7023_(Vec3 dir) { Entity entity = m_20197_().isEmpty() ? null : m_20197_().get(0); if (m_20160_()) { m_146922_(entity.m_146908_()); this.f_19859_ = m_146908_(); m_146926_(entity.m_146909_() * 0.5F); m_19915_(m_146908_(), m_146909_()); this.f_20883_ = entity.m_146908_(); this.f_20885_ = entity.m_146908_(); if (entity instanceof LivingEntity) { LivingEntity passenger = (LivingEntity)entity; m_7910_((float)m_21133_(Attributes.f_22279_)); float forward = passenger.f_20902_; float strafe = 0.0F; super.m_7023_(new Vec3(strafe, 0.0D, forward)); }  double d1 = m_20185_() - this.f_19854_; double d0 = m_20189_() - this.f_19856_; float f1 = (float)Math.sqrt(d1 * d1 + d0 * d0) * 4.0F; if (f1 > 1.0F) f1 = 1.0F;  this.f_267362_.m_267771_(this.f_267362_.m_267731_() + (f1 - this.f_267362_.m_267731_()) * 0.4F); this.f_267362_.m_267590_(this.f_267362_.m_267756_() + this.f_267362_.m_267731_()); m_267651_(true); return; }  super.m_7023_(dir); } protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {} public void m_20242_(boolean ignored) { super.m_20242_(true); }
/*     */   public void m_8107_() { super.m_8107_(); m_20242_(true); }
/*     */   public static void init() {}
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.3D); builder = builder.m_22268_(Attributes.f_22276_, 125.0D); builder = builder.m_22268_(Attributes.f_22284_, 5.0D); builder = builder.m_22268_(Attributes.f_22281_, 1.0D); builder = builder.m_22268_(Attributes.f_22277_, 16.0D); builder = builder.m_22268_(Attributes.f_22278_, 0.25D); builder = builder.m_22268_(Attributes.f_22282_, 0.5D); builder = builder.m_22268_(Attributes.f_22280_, 0.3D); return builder; }
/*     */   private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) { if (event.isMoving() || event.getLimbSwingAmount() <= -0.15F || event.getLimbSwingAmount() >= 0.15F) return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));  if (m_21224_()) return event.setAndContinue(RawAnimation.begin().thenPlay("death"));  if (m_6144_()) return event.setAndContinue(RawAnimation.begin().thenLoop("guard"));  return event.setAndContinue(RawAnimation.begin().thenLoop("idle")); }  return PlayState.STOP; }
/* 436 */   protected void m_6153_() { this.f_20919_++;
/* 437 */     if (this.f_20919_ == 20) {
/* 438 */       m_142687_(Entity.RemovalReason.KILLED);
/* 439 */       m_21226_();
/*     */     }  }
/*     */ 
/*     */   
/*     */   public String getSyncedAnimation() {
/* 444 */     return (String)this.f_19804_.m_135370_(ANIMATION);
/*     */   }
/*     */   
/*     */   public void setAnimation(String animation) {
/* 448 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 449 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 454 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 1, this::movementPredicate) });
/* 455 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 1, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 460 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\NueEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */