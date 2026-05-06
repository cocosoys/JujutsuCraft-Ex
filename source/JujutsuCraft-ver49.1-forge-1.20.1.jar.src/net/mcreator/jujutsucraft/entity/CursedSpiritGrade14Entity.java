/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.procedures.AITeketekeProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagCursedSpritProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SpawnLevel3Procedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.DifficultyInstance;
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
/*     */ import net.minecraft.world.entity.SpawnPlacements;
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
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraft.world.level.levelgen.Heightmap;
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
/*     */ public class CursedSpiritGrade14Entity extends Monster implements GeoEntity {
/*  66 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(CursedSpiritGrade14Entity.class, EntityDataSerializers.f_135035_);
/*  67 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(CursedSpiritGrade14Entity.class, EntityDataSerializers.f_135030_);
/*  68 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(CursedSpiritGrade14Entity.class, EntityDataSerializers.f_135030_);
/*  69 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  73 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  76 */   public CursedSpiritGrade14Entity(PlayMessages.SpawnEntity packet, Level world) { this((EntityType<CursedSpiritGrade14Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_14.get(), world); } protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "teketeke"); } public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); } public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); } public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected void m_8099_() { super.m_8099_(); this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 2.0D, true) { protected double m_6639_(LivingEntity entity) { return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_()); } public boolean m_8036_() { double x = CursedSpiritGrade14Entity.this.m_20185_(); double y = CursedSpiritGrade14Entity.this.m_20186_(); double z = CursedSpiritGrade14Entity.this.m_20189_(); CursedSpiritGrade14Entity cursedSpiritGrade14Entity = CursedSpiritGrade14Entity.this; Level world = CursedSpiritGrade14Entity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade14Entity)); } }
/*     */       ); this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0])); this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false) { public boolean m_8036_() { double x = CursedSpiritGrade14Entity.this.m_20185_(); double y = CursedSpiritGrade14Entity.this.m_20186_(); double z = CursedSpiritGrade14Entity.this.m_20189_(); CursedSpiritGrade14Entity cursedSpiritGrade14Entity = CursedSpiritGrade14Entity.this; Level world = CursedSpiritGrade14Entity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade14Entity)); } public boolean m_8045_() { double x = CursedSpiritGrade14Entity.this.m_20185_(); double y = CursedSpiritGrade14Entity.this.m_20186_(); double z = CursedSpiritGrade14Entity.this.m_20189_(); CursedSpiritGrade14Entity cursedSpiritGrade14Entity = CursedSpiritGrade14Entity.this; Level world = CursedSpiritGrade14Entity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade14Entity)); } }
/*     */       ); this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false) {
/*     */           public boolean m_8036_() { double x = CursedSpiritGrade14Entity.this.m_20185_(); double y = CursedSpiritGrade14Entity.this.m_20186_(); double z = CursedSpiritGrade14Entity.this.m_20189_(); CursedSpiritGrade14Entity cursedSpiritGrade14Entity = CursedSpiritGrade14Entity.this; Level world = CursedSpiritGrade14Entity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade14Entity)); } public boolean m_8045_() { double x = CursedSpiritGrade14Entity.this.m_20185_(); double y = CursedSpiritGrade14Entity.this.m_20186_(); double z = CursedSpiritGrade14Entity.this.m_20189_(); CursedSpiritGrade14Entity cursedSpiritGrade14Entity = CursedSpiritGrade14Entity.this; Level world = CursedSpiritGrade14Entity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade14Entity)); }
/*  80 */         }); this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D)); this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this)); this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this)); } public CursedSpiritGrade14Entity(EntityType<CursedSpiritGrade14Entity> type, Level world) { super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 287 */     this.prevAnim = "empty"; this.f_21364_ = 20; m_21557_(false); m_274367_(0.6F); m_8061_(EquipmentSlot.MAINHAND, new ItemStack((ItemLike)JujutsucraftModItems.MAHITO_HAND_2.get())); m_8061_(EquipmentSlot.OFFHAND, new ItemStack((ItemLike)JujutsucraftModItems.MAHITO_HAND_2.get())); }
/*     */   public MobType m_6336_() { return MobType.f_21640_; }
/*     */   public void m_7355_(BlockPos pos, BlockState blockIn) { m_5496_((SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.skeleton.step")), 0.15F, 1.0F); }
/* 290 */   public SoundEvent m_7975_(DamageSource ds) { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt")); } public SoundEvent m_5592_() { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death")); } private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 291 */     if (!syncedAnim.equals("undefined")) {
/* 292 */       this.animationprocedure = syncedAnim;
/* 293 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 295 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 296 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 297 */         event.getController().forceAnimationReset();
/* 298 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 299 */         this.prevAnim = this.animationprocedure;
/* 300 */         return PlayState.CONTINUE;
/* 301 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 302 */         this.animationprocedure = "empty";
/* 303 */         this.prevAnim = "empty";
/* 304 */         return PlayState.STOP;
/*     */       } 
/* 306 */       return PlayState.CONTINUE;
/*     */     } 
/* 308 */     this.prevAnim = "empty";
/* 309 */     return PlayState.STOP; } public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) { SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag); SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this); return retval; } public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); } public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  } public void m_6075_() { super.m_6075_(); AITeketekeProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this); m_6210_(); } public EntityDimensions m_6972_(Pose p_33597_) { return super.m_6972_(p_33597_).m_20388_(1.2F); }
/*     */   public static void init() { SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_14.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> { int x = pos.m_123341_(); int y = pos.m_123342_(); int z = pos.m_123343_(); return SpawnLevel3Procedure.execute((LevelAccessor)world); }); }
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.3D); builder = builder.m_22268_(Attributes.f_22276_, 125.0D); builder = builder.m_22268_(Attributes.f_22284_, 4.0D); builder = builder.m_22268_(Attributes.f_22281_, 1.0D); builder = builder.m_22268_(Attributes.f_22277_, 32.0D); return builder; }
/*     */   private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) { if ((event.isMoving() || event.getLimbSwingAmount() <= -0.15F || event.getLimbSwingAmount() >= 0.15F) && !m_5912_() && !m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));  if (m_21224_()) return event.setAndContinue(RawAnimation.begin().thenPlay("death"));  if (m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  if (m_5912_() && event.isMoving()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  return event.setAndContinue(RawAnimation.begin().thenLoop("idle")); }  return PlayState.STOP; }
/*     */   private PlayState attackingPredicate(AnimationState event) { double d1 = m_20185_() - this.f_19790_; double d0 = m_20189_() - this.f_19792_; float velocity = (float)Math.sqrt(d1 * d1 + d0 * d0); if (m_21324_(event.getPartialTick()) > 0.0F && !this.swinging) { this.swinging = true; this.lastSwing = m_9236_().m_46467_(); }  if (this.swinging && this.lastSwing + 7L <= m_9236_().m_46467_()) this.swinging = false;  if (this.swinging && event.getController().getAnimationState() == AnimationController.State.STOPPED) { event.getController().forceAnimationReset(); return event.setAndContinue(RawAnimation.begin().thenPlay("attack")); }  return PlayState.CONTINUE; }
/* 314 */   protected void m_6153_() { this.f_20919_++;
/* 315 */     if (this.f_20919_ == 20) {
/* 316 */       m_142687_(Entity.RemovalReason.KILLED);
/* 317 */       m_21226_();
/*     */     }  }
/*     */ 
/*     */   
/*     */   public String getSyncedAnimation() {
/* 322 */     return (String)this.f_19804_.m_135370_(ANIMATION);
/*     */   }
/*     */   
/*     */   public void setAnimation(String animation) {
/* 326 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 327 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 332 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 1, this::movementPredicate) });
/* 333 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "attacking", 1, this::attackingPredicate) });
/* 334 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 1, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 339 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade14Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */