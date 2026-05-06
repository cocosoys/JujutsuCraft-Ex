/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.procedures.AIZeninNaoyaCursedSpirit1Procedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagCursedSpritProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SpawnLevel4Procedure;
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
/*     */ import net.minecraft.world.entity.ai.goal.MoveBackToVillageGoal;
/*     */ import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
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
/*     */ public class ZeninNaoyaCursedSpiritEntity extends Monster implements GeoEntity {
/*  67 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(ZeninNaoyaCursedSpiritEntity.class, EntityDataSerializers.f_135035_);
/*  68 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(ZeninNaoyaCursedSpiritEntity.class, EntityDataSerializers.f_135030_);
/*  69 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(ZeninNaoyaCursedSpiritEntity.class, EntityDataSerializers.f_135030_);
/*  70 */   public static final EntityDataAccessor<Integer> DATA_form = SynchedEntityData.m_135353_(ZeninNaoyaCursedSpiritEntity.class, EntityDataSerializers.f_135028_);
/*  71 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  75 */   public String animationprocedure = "empty"; String prevAnim;
/*     */   
/*     */   public ZeninNaoyaCursedSpiritEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  78 */     this((EntityType<ZeninNaoyaCursedSpiritEntity>)JujutsucraftModEntities.ZENIN_NAOYA_CURSED_SPIRIT.get(), world);
/*     */   }
/*     */   
/*     */   public ZeninNaoyaCursedSpiritEntity(EntityType<ZeninNaoyaCursedSpiritEntity> type, Level world) {
/*  82 */     super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 326 */     this.prevAnim = "empty"; this.f_21364_ = 50; m_21557_(false); m_274367_(0.6F); m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.NAOYA_CURSED_SPIRIT_BODY_CHESTPLATE.get()));
/*     */   } protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "naoya_cursed_spirit1"); this.f_19804_.m_135372_(DATA_form, Integer.valueOf(0)); } public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); } public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); } public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected void m_8099_() { super.m_8099_(); this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2D, true) { protected double m_6639_(LivingEntity entity) { return 0.0D; } public boolean m_8036_() { double x = ZeninNaoyaCursedSpiritEntity.this.m_20185_(); double y = ZeninNaoyaCursedSpiritEntity.this.m_20186_(); double z = ZeninNaoyaCursedSpiritEntity.this.m_20189_(); ZeninNaoyaCursedSpiritEntity zeninNaoyaCursedSpiritEntity = ZeninNaoyaCursedSpiritEntity.this; Level world = ZeninNaoyaCursedSpiritEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)zeninNaoyaCursedSpiritEntity)); } }
/*     */       ); this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0])); this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false) { public boolean m_8036_() { double x = ZeninNaoyaCursedSpiritEntity.this.m_20185_(); double y = ZeninNaoyaCursedSpiritEntity.this.m_20186_(); double z = ZeninNaoyaCursedSpiritEntity.this.m_20189_(); ZeninNaoyaCursedSpiritEntity zeninNaoyaCursedSpiritEntity = ZeninNaoyaCursedSpiritEntity.this; Level world = ZeninNaoyaCursedSpiritEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)zeninNaoyaCursedSpiritEntity)); } public boolean m_8045_() { double x = ZeninNaoyaCursedSpiritEntity.this.m_20185_(); double y = ZeninNaoyaCursedSpiritEntity.this.m_20186_(); double z = ZeninNaoyaCursedSpiritEntity.this.m_20189_(); ZeninNaoyaCursedSpiritEntity zeninNaoyaCursedSpiritEntity = ZeninNaoyaCursedSpiritEntity.this; Level world = ZeninNaoyaCursedSpiritEntity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)zeninNaoyaCursedSpiritEntity)); } }
/* 329 */       ); this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false) { public boolean m_8036_() { double x = ZeninNaoyaCursedSpiritEntity.this.m_20185_(); double y = ZeninNaoyaCursedSpiritEntity.this.m_20186_(); double z = ZeninNaoyaCursedSpiritEntity.this.m_20189_(); ZeninNaoyaCursedSpiritEntity zeninNaoyaCursedSpiritEntity = ZeninNaoyaCursedSpiritEntity.this; Level world = ZeninNaoyaCursedSpiritEntity.this.m_9236_(); return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)zeninNaoyaCursedSpiritEntity)); } public boolean m_8045_() { double x = ZeninNaoyaCursedSpiritEntity.this.m_20185_(); double y = ZeninNaoyaCursedSpiritEntity.this.m_20186_(); double z = ZeninNaoyaCursedSpiritEntity.this.m_20189_(); ZeninNaoyaCursedSpiritEntity zeninNaoyaCursedSpiritEntity = ZeninNaoyaCursedSpiritEntity.this; Level world = ZeninNaoyaCursedSpiritEntity.this.m_9236_(); return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)zeninNaoyaCursedSpiritEntity)); } }); this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D)); this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this)); this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this)); this.f_21345_.m_25352_(8, (Goal)new MoveBackToVillageGoal((PathfinderMob)this, 0.6D, false)); this.f_21345_.m_25352_(9, (Goal)new OpenDoorGoal((Mob)this, true)); this.f_21345_.m_25352_(10, (Goal)new OpenDoorGoal((Mob)this, false)); } public MobType m_6336_() { return MobType.f_21640_; } public SoundEvent m_7975_(DamageSource ds) { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt")); } public SoundEvent m_5592_() { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death")); } public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) { SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag); SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this); return retval; } private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 330 */     if (!syncedAnim.equals("undefined")) {
/* 331 */       this.animationprocedure = syncedAnim;
/* 332 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 334 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 335 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 336 */         event.getController().forceAnimationReset();
/* 337 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 338 */         this.prevAnim = this.animationprocedure;
/* 339 */         return PlayState.CONTINUE;
/* 340 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 341 */         this.animationprocedure = "empty";
/* 342 */         this.prevAnim = "empty";
/* 343 */         return PlayState.STOP;
/*     */       } 
/* 345 */       return PlayState.CONTINUE;
/*     */     } 
/* 347 */     this.prevAnim = "empty";
/* 348 */     return PlayState.STOP; }
/*     */   public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); compound.m_128405_("Dataform", ((Integer)this.f_19804_.m_135370_(DATA_form)).intValue()); }
/*     */   public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  if (compound.m_128441_("Dataform")) this.f_19804_.m_135381_(DATA_form, Integer.valueOf(compound.m_128451_("Dataform")));  }
/*     */   public void m_6075_() { super.m_6075_(); AIZeninNaoyaCursedSpirit1Procedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this); m_6210_(); }
/*     */   public EntityDimensions m_6972_(Pose p_33597_) { ZeninNaoyaCursedSpiritEntity zeninNaoyaCursedSpiritEntity = this; Level world = m_9236_(); double x = m_20185_(); double y = zeninNaoyaCursedSpiritEntity.m_20186_(); double z = zeninNaoyaCursedSpiritEntity.m_20189_(); float customWidth = calculateCustomWidth((Entity)zeninNaoyaCursedSpiritEntity); float customHeight = calculateCustomHeight((Entity)zeninNaoyaCursedSpiritEntity); return EntityDimensions.m_20395_(customWidth, customHeight); }
/* 353 */   private float calculateCustomWidth(Entity entity) { int entityForm = ((Integer)entity.m_20088_().m_135370_(DATA_form)).intValue(); switch (entityForm) { case 2: return 1.2F;case 3: return 0.6F; }  return 2.5F; } protected void m_6153_() { this.f_20919_++;
/* 354 */     if (this.f_20919_ == 20)
/* 355 */     { m_142687_(Entity.RemovalReason.KILLED);
/* 356 */       m_21226_(); }  }
/*     */   private float calculateCustomHeight(Entity entity) { int entityForm = ((Integer)entity.m_20088_().m_135370_(DATA_form)).intValue(); switch (entityForm) { case 2: return 3.1F;case 3: return 1.8F; }  return 3.0F; }
/*     */   public static void init() { SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.ZENIN_NAOYA_CURSED_SPIRIT.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> { int x = pos.m_123341_(); int y = pos.m_123342_(); int z = pos.m_123343_(); return SpawnLevel4Procedure.execute((LevelAccessor)world); }); }
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.3D); builder = builder.m_22268_(Attributes.f_22276_, 200.0D); builder = builder.m_22268_(Attributes.f_22284_, 5.0D); builder = builder.m_22268_(Attributes.f_22281_, 1.0D); builder = builder.m_22268_(Attributes.f_22277_, 16.0D); builder = builder.m_22268_(Attributes.f_22278_, 0.5D); builder = builder.m_22268_(Attributes.f_22282_, 0.5D); return builder; }
/*     */   private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) { if ((event.isMoving() || event.getLimbSwingAmount() <= -0.15F || event.getLimbSwingAmount() >= 0.15F) && !m_5912_() && !m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));  if (m_21224_()) return event.setAndContinue(RawAnimation.begin().thenPlay("death"));  if (m_6144_()) return event.setAndContinue(RawAnimation.begin().thenLoop("guard"));  if (m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  if (m_5912_() && event.isMoving()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  return event.setAndContinue(RawAnimation.begin().thenLoop("idle")); }  return PlayState.STOP; }
/* 361 */   private PlayState attackingPredicate(AnimationState event) { double d1 = m_20185_() - this.f_19790_; double d0 = m_20189_() - this.f_19792_; float velocity = (float)Math.sqrt(d1 * d1 + d0 * d0); if (m_21324_(event.getPartialTick()) > 0.0F && !this.swinging) { this.swinging = true; this.lastSwing = m_9236_().m_46467_(); }  if (this.swinging && this.lastSwing + 7L <= m_9236_().m_46467_()) this.swinging = false;  if (this.swinging && event.getController().getAnimationState() == AnimationController.State.STOPPED) { event.getController().forceAnimationReset(); return event.setAndContinue(RawAnimation.begin().thenPlay("punch_right")); }  return PlayState.CONTINUE; } public String getSyncedAnimation() { return (String)this.f_19804_.m_135370_(ANIMATION); }
/*     */ 
/*     */   
/*     */   public void setAnimation(String animation) {
/* 365 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 366 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 371 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 1, this::movementPredicate) });
/* 372 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "attacking", 1, this::attackingPredicate) });
/* 373 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 1, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 378 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\ZeninNaoyaCursedSpiritEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */