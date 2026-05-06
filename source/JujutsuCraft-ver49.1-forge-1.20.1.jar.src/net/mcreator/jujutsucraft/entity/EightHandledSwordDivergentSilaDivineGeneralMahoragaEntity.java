/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.procedures.AIEightHandledSwrodDivergentSilaDivineGeneralMahoragaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.DieTenShadowsTechniqueProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.TenShadowsTechniqueProcedure;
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
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.Pose;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ItemLike;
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
/*     */ public class EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity extends Monster implements GeoEntity {
/*  65 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.class, EntityDataSerializers.f_135035_);
/*  66 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.class, EntityDataSerializers.f_135030_);
/*  67 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.class, EntityDataSerializers.f_135030_);
/*  68 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  72 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  75 */   public EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity(PlayMessages.SpawnEntity packet, Level world) { this((EntityType<EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity>)JujutsucraftModEntities.EIGHT_HANDLED_SWORD_DIVERGENT_SILA_DIVINE_GENERAL_MAHORAGA.get(), world); } protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "mahoraga"); } public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); } public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); } public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected void m_8099_() { super.m_8099_(); this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.4D, true) { protected double m_6639_(LivingEntity entity) { return 0.0D; } public boolean m_8036_() { double x = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20185_(); double y = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20186_(); double z = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20189_(); EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this; Level world = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity)); } }
/*     */       ); this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0])); this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false) { public boolean m_8036_() { double x = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20185_(); double y = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20186_(); double z = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20189_(); EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this; Level world = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity)); } public boolean m_8045_() { double x = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20185_(); double y = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20186_(); double z = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20189_(); EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this; Level world = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity)); } }
/*     */       ); this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false) {
/*     */           public boolean m_8036_() { double x = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20185_(); double y = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20186_(); double z = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20189_(); EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this; Level world = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity)); } public boolean m_8045_() { double x = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20185_(); double y = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20186_(); double z = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_20189_(); EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this; Level world = EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity)); }
/*  79 */         }); this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D)); this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this)); } public EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity(EntityType<EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity> type, Level world) { super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 292 */     this.prevAnim = "empty"; this.f_21364_ = 0; m_21557_(false); m_274367_(1.6F); m_21530_(); m_8061_(EquipmentSlot.MAINHAND, new ItemStack((ItemLike)JujutsucraftModItems.SWORD_OF_EXTERMINATION.get())); m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.MAHORAGA_BODY_HELMET.get())); m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.MAHORAGA_BODY_CHESTPLATE.get())); m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.MAHORAGA_BODY_LEGGINGS.get())); }
/*     */   public MobType m_6336_() { return MobType.f_21640_; }
/*     */   public boolean m_6785_(double distanceToClosestPlayer) { return false; }
/* 295 */   public SoundEvent m_7975_(DamageSource ds) { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt")); } public SoundEvent m_5592_() { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death")); } private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 296 */     if (!syncedAnim.equals("undefined")) {
/* 297 */       this.animationprocedure = syncedAnim;
/* 298 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 300 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 301 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 302 */         event.getController().forceAnimationReset();
/* 303 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 304 */         this.prevAnim = this.animationprocedure;
/* 305 */         return PlayState.CONTINUE;
/* 306 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 307 */         this.animationprocedure = "empty";
/* 308 */         this.prevAnim = "empty";
/* 309 */         return PlayState.STOP;
/*     */       } 
/* 311 */       return PlayState.CONTINUE;
/*     */     } 
/* 313 */     this.prevAnim = "empty";
/* 314 */     return PlayState.STOP; } public void m_6667_(DamageSource source) { super.m_6667_(source); DieTenShadowsTechniqueProcedure.execute((LevelAccessor)m_9236_(), (Entity)this); } public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) { SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag); SetTagProcedure.execute((LevelAccessor)world, (Entity)this); return retval; } public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); } public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  } public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) { ItemStack itemstack = sourceentity.m_21120_(hand); InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_()); super.m_6071_(sourceentity, hand); double x = m_20185_(); double y = m_20186_(); double z = m_20189_(); EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity = this; Level world = m_9236_(); TenShadowsTechniqueProcedure.execute((LevelAccessor)world, x, y, z, (Entity)eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity, (Entity)sourceentity); return retval; } public void m_6075_() { super.m_6075_(); AIEightHandledSwrodDivergentSilaDivineGeneralMahoragaProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this); m_6210_(); }
/*     */   public EntityDimensions m_6972_(Pose p_33597_) { EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity = this; Level world = m_9236_(); double x = m_20185_(); double y = eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.m_20186_(); double z = eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.m_20189_(); return super.m_6972_(p_33597_).m_20388_((float)SizeByNBTProcedure.execute((Entity)eightHandledSwordDivergentSilaDivineGeneralMahoragaEntity)); }
/*     */   public static void init() {}
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.25D); builder = builder.m_22268_(Attributes.f_22276_, 480.0D); builder = builder.m_22268_(Attributes.f_22284_, 10.0D); builder = builder.m_22268_(Attributes.f_22281_, 3.0D); builder = builder.m_22268_(Attributes.f_22277_, 40.0D); builder = builder.m_22268_(Attributes.f_22278_, 1.0D); builder = builder.m_22268_(Attributes.f_22282_, 1.0D); return builder; }
/*     */   private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) { if ((event.isMoving() || event.getLimbSwingAmount() <= -0.15F || event.getLimbSwingAmount() >= 0.15F) && !m_5912_() && !m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));  if (m_21224_()) return event.setAndContinue(RawAnimation.begin().thenPlay("death"));  if (m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  if (m_5912_() && event.isMoving()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  return event.setAndContinue(RawAnimation.begin().thenLoop("idle")); }  return PlayState.STOP; }
/* 319 */   protected void m_6153_() { this.f_20919_++;
/* 320 */     if (this.f_20919_ == 40) {
/* 321 */       m_142687_(Entity.RemovalReason.KILLED);
/* 322 */       m_21226_();
/*     */     }  }
/*     */ 
/*     */   
/*     */   public String getSyncedAnimation() {
/* 327 */     return (String)this.f_19804_.m_135370_(ANIMATION);
/*     */   }
/*     */   
/*     */   public void setAnimation(String animation) {
/* 331 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 332 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 337 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 1, this::movementPredicate) });
/* 338 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 1, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 343 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */