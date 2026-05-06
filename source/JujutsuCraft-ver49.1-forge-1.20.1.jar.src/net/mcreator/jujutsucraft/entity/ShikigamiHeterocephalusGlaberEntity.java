/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIShikigamiDhruvLakdawallaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.DieRikaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.ShikigamiRightClickedOnEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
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
/*     */ import net.minecraft.world.entity.ai.goal.FloatGoal;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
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
/*     */ public class ShikigamiHeterocephalusGlaberEntity
/*     */   extends Monster implements GeoEntity {
/*  65 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(ShikigamiHeterocephalusGlaberEntity.class, EntityDataSerializers.f_135035_);
/*  66 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(ShikigamiHeterocephalusGlaberEntity.class, EntityDataSerializers.f_135030_);
/*  67 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(ShikigamiHeterocephalusGlaberEntity.class, EntityDataSerializers.f_135030_);
/*  68 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  72 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  75 */   public ShikigamiHeterocephalusGlaberEntity(PlayMessages.SpawnEntity packet, Level world) { this((EntityType<ShikigamiHeterocephalusGlaberEntity>)JujutsucraftModEntities.SHIKIGAMI_HETEROCEPHALUS_GLABER.get(), world); } protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "shikigami_dhruvrakdawala1"); } public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); } public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); } public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected void m_8099_() { super.m_8099_(); this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2D, true) { protected double m_6639_(LivingEntity entity) { return 0.0D; } public boolean m_8036_() { double x = ShikigamiHeterocephalusGlaberEntity.this.m_20185_(); double y = ShikigamiHeterocephalusGlaberEntity.this.m_20186_(); double z = ShikigamiHeterocephalusGlaberEntity.this.m_20189_(); ShikigamiHeterocephalusGlaberEntity shikigamiHeterocephalusGlaberEntity = ShikigamiHeterocephalusGlaberEntity.this; Level world = ShikigamiHeterocephalusGlaberEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)shikigamiHeterocephalusGlaberEntity)); } }
/*     */       ); this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0])); this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false) { public boolean m_8036_() { double x = ShikigamiHeterocephalusGlaberEntity.this.m_20185_(); double y = ShikigamiHeterocephalusGlaberEntity.this.m_20186_(); double z = ShikigamiHeterocephalusGlaberEntity.this.m_20189_(); ShikigamiHeterocephalusGlaberEntity shikigamiHeterocephalusGlaberEntity = ShikigamiHeterocephalusGlaberEntity.this; Level world = ShikigamiHeterocephalusGlaberEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)shikigamiHeterocephalusGlaberEntity)); } public boolean m_8045_() { double x = ShikigamiHeterocephalusGlaberEntity.this.m_20185_(); double y = ShikigamiHeterocephalusGlaberEntity.this.m_20186_(); double z = ShikigamiHeterocephalusGlaberEntity.this.m_20189_(); ShikigamiHeterocephalusGlaberEntity shikigamiHeterocephalusGlaberEntity = ShikigamiHeterocephalusGlaberEntity.this; Level world = ShikigamiHeterocephalusGlaberEntity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)shikigamiHeterocephalusGlaberEntity)); } }
/*     */       ); this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false) {
/*     */           public boolean m_8036_() { double x = ShikigamiHeterocephalusGlaberEntity.this.m_20185_(); double y = ShikigamiHeterocephalusGlaberEntity.this.m_20186_(); double z = ShikigamiHeterocephalusGlaberEntity.this.m_20189_(); ShikigamiHeterocephalusGlaberEntity shikigamiHeterocephalusGlaberEntity = ShikigamiHeterocephalusGlaberEntity.this; Level world = ShikigamiHeterocephalusGlaberEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)shikigamiHeterocephalusGlaberEntity)); } public boolean m_8045_() { double x = ShikigamiHeterocephalusGlaberEntity.this.m_20185_(); double y = ShikigamiHeterocephalusGlaberEntity.this.m_20186_(); double z = ShikigamiHeterocephalusGlaberEntity.this.m_20189_(); ShikigamiHeterocephalusGlaberEntity shikigamiHeterocephalusGlaberEntity = ShikigamiHeterocephalusGlaberEntity.this; Level world = ShikigamiHeterocephalusGlaberEntity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)shikigamiHeterocephalusGlaberEntity)); }
/*  79 */         }); this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 0.8D)); this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this)); this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this)); } public ShikigamiHeterocephalusGlaberEntity(EntityType<ShikigamiHeterocephalusGlaberEntity> type, Level world) { super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 301 */     this.prevAnim = "empty"; this.f_21364_ = 0; m_21557_(false); m_274367_(0.6F); m_21530_(); }
/*     */   public MobType m_6336_() { return MobType.f_21640_; }
/*     */   public boolean m_6785_(double distanceToClosestPlayer) { return false; }
/* 304 */   public SoundEvent m_7975_(DamageSource ds) { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt")); } public SoundEvent m_5592_() { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death")); } public boolean m_6469_(DamageSource source, float amount) { if (source.m_276093_(DamageTypes.f_268671_)) return false;  if (source.m_276093_(DamageTypes.f_268722_)) return false;  return super.m_6469_(source, amount); } private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 305 */     if (!syncedAnim.equals("undefined")) {
/* 306 */       this.animationprocedure = syncedAnim;
/* 307 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 309 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 310 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 311 */         event.getController().forceAnimationReset();
/* 312 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 313 */         this.prevAnim = this.animationprocedure;
/* 314 */         return PlayState.CONTINUE;
/* 315 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 316 */         this.animationprocedure = "empty";
/* 317 */         this.prevAnim = "empty";
/* 318 */         return PlayState.STOP;
/*     */       } 
/* 320 */       return PlayState.CONTINUE;
/*     */     } 
/* 322 */     this.prevAnim = "empty";
/* 323 */     return PlayState.STOP; } public void m_6667_(DamageSource source) { super.m_6667_(source); DieRikaProcedure.execute((LevelAccessor)m_9236_(), (Entity)this); } public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) { SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag); SetTagProcedure.execute((LevelAccessor)world, (Entity)this); return retval; } public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); } public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  } public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) { ItemStack itemstack = sourceentity.m_21120_(hand); InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_()); super.m_6071_(sourceentity, hand); double x = m_20185_(); double y = m_20186_(); double z = m_20189_(); ShikigamiHeterocephalusGlaberEntity shikigamiHeterocephalusGlaberEntity = this; Level world = m_9236_(); ShikigamiRightClickedOnEntityProcedure.execute((LevelAccessor)world, (Entity)shikigamiHeterocephalusGlaberEntity, (Entity)sourceentity); return retval; } public void m_6075_() { super.m_6075_(); AIShikigamiDhruvLakdawallaProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this); m_6210_(); }
/*     */   public EntityDimensions m_6972_(Pose p_33597_) { ShikigamiHeterocephalusGlaberEntity shikigamiHeterocephalusGlaberEntity = this; Level world = m_9236_(); double x = m_20185_(); double y = shikigamiHeterocephalusGlaberEntity.m_20186_(); double z = shikigamiHeterocephalusGlaberEntity.m_20189_(); return super.m_6972_(p_33597_).m_20388_((float)SizeByNBTProcedure.execute((Entity)shikigamiHeterocephalusGlaberEntity)); }
/*     */   public static void init() {}
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.3D); builder = builder.m_22268_(Attributes.f_22276_, 300.0D); builder = builder.m_22268_(Attributes.f_22284_, 0.0D); builder = builder.m_22268_(Attributes.f_22281_, 1.0D); builder = builder.m_22268_(Attributes.f_22277_, 16.0D); builder = builder.m_22268_(Attributes.f_22278_, 2.5D); builder = builder.m_22268_(Attributes.f_22282_, 1.5D); return builder; }
/*     */   private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) { if ((event.isMoving() || event.getLimbSwingAmount() <= -0.15F || event.getLimbSwingAmount() >= 0.15F) && !m_5912_() && !m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));  if (m_21224_()) return event.setAndContinue(RawAnimation.begin().thenPlay("death"));  if (m_6144_()) return event.setAndContinue(RawAnimation.begin().thenLoop("guard"));  if (m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  if (m_5912_() && event.isMoving()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  return event.setAndContinue(RawAnimation.begin().thenLoop("idle")); }  return PlayState.STOP; }
/* 328 */   protected void m_6153_() { this.f_20919_++;
/* 329 */     if (this.f_20919_ == 20) {
/* 330 */       m_142687_(Entity.RemovalReason.KILLED);
/* 331 */       m_21226_();
/*     */     }  }
/*     */ 
/*     */   
/*     */   public String getSyncedAnimation() {
/* 336 */     return (String)this.f_19804_.m_135370_(ANIMATION);
/*     */   }
/*     */   
/*     */   public void setAnimation(String animation) {
/* 340 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 341 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 346 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 1, this::movementPredicate) });
/* 347 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 1, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 352 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\ShikigamiHeterocephalusGlaberEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */