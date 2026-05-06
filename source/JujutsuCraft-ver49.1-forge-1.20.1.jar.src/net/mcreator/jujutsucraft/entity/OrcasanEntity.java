/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIOrcaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OrcasanRightClickedOnEntityProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResult;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.entity.AgeableMob;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.Pose;
/*     */ import net.minecraft.world.entity.TamableAnimal;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.animal.Animal;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraftforge.event.ForgeEventFactory;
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
/*     */ public class OrcasanEntity
/*     */   extends TamableAnimal implements GeoEntity {
/*  53 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(OrcasanEntity.class, EntityDataSerializers.f_135035_);
/*  54 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(OrcasanEntity.class, EntityDataSerializers.f_135030_);
/*  55 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(OrcasanEntity.class, EntityDataSerializers.f_135030_);
/*  56 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  60 */   public String animationprocedure = "empty"; String prevAnim;
/*     */   
/*     */   public OrcasanEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  63 */     this((EntityType<OrcasanEntity>)JujutsucraftModEntities.ORCASAN.get(), world);
/*     */   }
/*     */   
/*     */   public OrcasanEntity(EntityType<OrcasanEntity> type, Level world) {
/*  67 */     super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 269 */     this.prevAnim = "empty"; this.f_21364_ = 0; m_21557_(false); m_274367_(0.6F); m_21530_();
/*     */   } protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "orca"); } public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); } public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); } public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected void m_8099_() { super.m_8099_(); } public MobType m_6336_() { return MobType.f_21640_; } public boolean m_6785_(double distanceToClosestPlayer) { return false; } public SoundEvent m_7975_(DamageSource ds) { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt")); } public SoundEvent m_5592_() { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death")); }
/*     */   public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); }
/* 272 */   private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 273 */     if (!syncedAnim.equals("undefined")) {
/* 274 */       this.animationprocedure = syncedAnim;
/* 275 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 277 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 278 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 279 */         event.getController().forceAnimationReset();
/* 280 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 281 */         this.prevAnim = this.animationprocedure;
/* 282 */         return PlayState.CONTINUE;
/* 283 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 284 */         this.animationprocedure = "empty";
/* 285 */         this.prevAnim = "empty";
/* 286 */         return PlayState.STOP;
/*     */       } 
/* 288 */       return PlayState.CONTINUE;
/*     */     } 
/* 290 */     this.prevAnim = "empty";
/* 291 */     return PlayState.STOP; }
/*     */   public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  }
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) { ItemStack itemstack = sourceentity.m_21120_(hand); InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_()); Item item = itemstack.m_41720_(); if (itemstack.m_41720_() instanceof net.minecraft.world.item.SpawnEggItem) { retval = super.m_6071_(sourceentity, hand); } else if (m_9236_().m_5776_()) { retval = ((m_21824_() && m_21830_((LivingEntity)sourceentity)) || m_6898_(itemstack)) ? InteractionResult.m_19078_(m_9236_().m_5776_()) : InteractionResult.PASS; } else if (m_21824_()) { if (m_21830_((LivingEntity)sourceentity)) if (item.m_41472_() && m_6898_(itemstack) && m_21223_() < m_21233_()) { m_142075_(sourceentity, hand, itemstack); m_5634_(item.m_41473_().m_38744_()); retval = InteractionResult.m_19078_(m_9236_().m_5776_()); } else if (m_6898_(itemstack) && m_21223_() < m_21233_()) { m_142075_(sourceentity, hand, itemstack); m_5634_(4.0F); retval = InteractionResult.m_19078_(m_9236_().m_5776_()); } else { retval = super.m_6071_(sourceentity, hand); }   } else if (m_6898_(itemstack)) { m_142075_(sourceentity, hand, itemstack); if (this.f_19796_.m_188503_(3) == 0 && !ForgeEventFactory.onAnimalTame((Animal)this, sourceentity)) { m_21828_(sourceentity); m_9236_().m_7605_((Entity)this, (byte)7); } else { m_9236_().m_7605_((Entity)this, (byte)6); }  m_21530_(); retval = InteractionResult.m_19078_(m_9236_().m_5776_()); } else { retval = super.m_6071_(sourceentity, hand); if (retval == InteractionResult.SUCCESS || retval == InteractionResult.CONSUME) m_21530_();  }  double x = m_20185_(); double y = m_20186_(); double z = m_20189_(); OrcasanEntity orcasanEntity = this; Level world = m_9236_(); OrcasanRightClickedOnEntityProcedure.execute((Entity)orcasanEntity, (Entity)sourceentity); return retval; }
/*     */   public void m_6075_() { super.m_6075_(); AIOrcaProcedure.execute((Entity)this); m_6210_(); }
/*     */   public EntityDimensions m_6972_(Pose p_33597_) { return super.m_6972_(p_33597_).m_20388_(1.0F); }
/* 296 */   public AgeableMob m_142606_(ServerLevel serverWorld, AgeableMob ageable) { OrcasanEntity retval = (OrcasanEntity)((EntityType)JujutsucraftModEntities.ORCASAN.get()).m_20615_((Level)serverWorld); retval.m_6518_((ServerLevelAccessor)serverWorld, serverWorld.m_6436_(retval.m_20183_()), MobSpawnType.BREEDING, null, null); return (AgeableMob)retval; } protected void m_6153_() { this.f_20919_++;
/* 297 */     if (this.f_20919_ == 20)
/* 298 */     { m_142687_(Entity.RemovalReason.KILLED);
/* 299 */       m_21226_(); }  }
/*     */   public boolean m_6898_(ItemStack stack) { return List.of().contains(stack.m_41720_()); }
/*     */   public void m_8107_() { super.m_8107_(); m_21203_(); }
/*     */   public static void init() {}
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.3D); builder = builder.m_22268_(Attributes.f_22276_, 20.0D); builder = builder.m_22268_(Attributes.f_22284_, 0.0D); builder = builder.m_22268_(Attributes.f_22281_, 1.0D); builder = builder.m_22268_(Attributes.f_22277_, 16.0D); return builder; }
/* 304 */   private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) { if ((event.isMoving() || event.getLimbSwingAmount() <= -0.15F || event.getLimbSwingAmount() >= 0.15F) && !m_5912_() && !m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));  if (m_21224_()) return event.setAndContinue(RawAnimation.begin().thenPlay("death"));  if (m_6144_()) return event.setAndContinue(RawAnimation.begin().thenLoop("guard"));  if (m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  if (m_5912_() && event.isMoving()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  return event.setAndContinue(RawAnimation.begin().thenLoop("idle")); }  return PlayState.STOP; } private PlayState attackingPredicate(AnimationState event) { double d1 = m_20185_() - this.f_19790_; double d0 = m_20189_() - this.f_19792_; float velocity = (float)Math.sqrt(d1 * d1 + d0 * d0); if (m_21324_(event.getPartialTick()) > 0.0F && !this.swinging) { this.swinging = true; this.lastSwing = m_9236_().m_46467_(); }  if (this.swinging && this.lastSwing + 7L <= m_9236_().m_46467_()) this.swinging = false;  if (this.swinging && event.getController().getAnimationState() == AnimationController.State.STOPPED) { event.getController().forceAnimationReset(); return event.setAndContinue(RawAnimation.begin().thenPlay("punch_right")); }  return PlayState.CONTINUE; } public String getSyncedAnimation() { return (String)this.f_19804_.m_135370_(ANIMATION); }
/*     */ 
/*     */   
/*     */   public void setAnimation(String animation) {
/* 308 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 309 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 314 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 1, this::movementPredicate) });
/* 315 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "attacking", 1, this::attackingPredicate) });
/* 316 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 1, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 321 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\OrcasanEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */