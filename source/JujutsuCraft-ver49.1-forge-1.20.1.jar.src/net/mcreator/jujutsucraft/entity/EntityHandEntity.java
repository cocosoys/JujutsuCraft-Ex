/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIChojuroHandProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.AlwayTrueProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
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
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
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
/*     */ 
/*     */ public class EntityHandEntity
/*     */   extends PathfinderMob
/*     */   implements GeoEntity
/*     */ {
/*  46 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(EntityHandEntity.class, EntityDataSerializers.f_135035_);
/*  47 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(EntityHandEntity.class, EntityDataSerializers.f_135030_);
/*  48 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(EntityHandEntity.class, EntityDataSerializers.f_135030_);
/*  49 */   public static final EntityDataAccessor<Boolean> DATA_Magma = SynchedEntityData.m_135353_(EntityHandEntity.class, EntityDataSerializers.f_135035_);
/*  50 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  54 */   public String animationprocedure = "empty"; String prevAnim;
/*     */   
/*     */   public EntityHandEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  57 */     this((EntityType<EntityHandEntity>)JujutsucraftModEntities.ENTITY_HAND.get(), world);
/*     */   }
/*     */   
/*     */   public EntityHandEntity(EntityType<EntityHandEntity> type, Level world) {
/*  61 */     super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     this.prevAnim = "empty"; this.f_21364_ = 0; m_21557_(false); m_274367_(0.6F); m_21530_();
/*     */   } protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "hand"); this.f_19804_.m_135372_(DATA_Magma, Boolean.valueOf(false)); } public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); } public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); } public boolean m_7337_(Entity entity) { return true; } public boolean m_5829_() { EntityHandEntity entityHandEntity = this; Level world = entityHandEntity.m_9236_(); double x = entityHandEntity.m_20185_(); double y = entityHandEntity.m_20186_(); double z = entityHandEntity.m_20189_(); return AlwayTrueProcedure.execute(); } public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected void m_8099_() { super.m_8099_(); } public MobType m_6336_() { return MobType.f_21640_; } public boolean m_6785_(double distanceToClosestPlayer) { return false; } public SoundEvent m_7975_(DamageSource ds) { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.break")); } public SoundEvent m_5592_() { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.break")); }
/*     */   public boolean m_6469_(DamageSource source, float amount) { if (source.m_276093_(DamageTypes.f_268631_)) return false;  if (source.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || source.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud) return false;  if (source.m_276093_(DamageTypes.f_268671_)) return false;  if (source.m_276093_(DamageTypes.f_268585_)) return false;  if (source.m_276093_(DamageTypes.f_268722_)) return false;  if (source.m_276093_(DamageTypes.f_268493_)) return false;  if (source.m_276093_(DamageTypes.f_268641_)) return false;  return super.m_6469_(source, amount); }
/* 244 */   private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 245 */     if (!syncedAnim.equals("undefined")) {
/* 246 */       this.animationprocedure = syncedAnim;
/* 247 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 249 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 250 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 251 */         event.getController().forceAnimationReset();
/* 252 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 253 */         this.prevAnim = this.animationprocedure;
/* 254 */         return PlayState.CONTINUE;
/* 255 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 256 */         this.animationprocedure = "empty";
/* 257 */         this.prevAnim = "empty";
/* 258 */         return PlayState.STOP;
/*     */       } 
/* 260 */       return PlayState.CONTINUE;
/*     */     } 
/* 262 */     this.prevAnim = "empty";
/* 263 */     return PlayState.STOP; }
/*     */   public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); compound.m_128379_("DataMagma", ((Boolean)this.f_19804_.m_135370_(DATA_Magma)).booleanValue()); }
/*     */   public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  if (compound.m_128441_("DataMagma")) this.f_19804_.m_135381_(DATA_Magma, Boolean.valueOf(compound.m_128471_("DataMagma")));  }
/*     */   public void m_6075_() { super.m_6075_(); AIChojuroHandProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this); m_6210_(); }
/*     */   public EntityDimensions m_6972_(Pose p_33597_) { EntityHandEntity entityHandEntity = this; Level world = m_9236_(); double x = m_20185_(); double y = entityHandEntity.m_20186_(); double z = entityHandEntity.m_20189_(); return super.m_6972_(p_33597_).m_20388_((float)SizeByNBTProcedure.execute((Entity)entityHandEntity)); }
/* 268 */   public boolean m_6094_() { return false; } protected void m_7324_(Entity entityIn) {} protected void m_6153_() { this.f_20919_++;
/* 269 */     if (this.f_20919_ == 1)
/* 270 */     { m_142687_(Entity.RemovalReason.KILLED);
/* 271 */       m_21226_(); }  }
/*     */   protected void m_6138_() {}
/*     */   public void m_8107_() { super.m_8107_(); m_21203_(); }
/*     */   public static void init() {}
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.0D); builder = builder.m_22268_(Attributes.f_22276_, 100.0D); builder = builder.m_22268_(Attributes.f_22284_, 0.0D); builder = builder.m_22268_(Attributes.f_22281_, 3.0D); builder = builder.m_22268_(Attributes.f_22277_, 16.0D); builder = builder.m_22268_(Attributes.f_22278_, 8.0D); return builder; } private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) return event.setAndContinue(RawAnimation.begin().thenLoop("idle"));  return PlayState.STOP; } private PlayState attackingPredicate(AnimationState event) { double d1 = m_20185_() - this.f_19790_; double d0 = m_20189_() - this.f_19792_; float velocity = (float)Math.sqrt(d1 * d1 + d0 * d0); if (m_21324_(event.getPartialTick()) > 0.0F && !this.swinging) { this.swinging = true; this.lastSwing = m_9236_().m_46467_(); }  if (this.swinging && this.lastSwing + 7L <= m_9236_().m_46467_())
/* 276 */       this.swinging = false;  if (this.swinging && event.getController().getAnimationState() == AnimationController.State.STOPPED) { event.getController().forceAnimationReset(); return event.setAndContinue(RawAnimation.begin().thenPlay("attack1")); }  return PlayState.CONTINUE; } public String getSyncedAnimation() { return (String)this.f_19804_.m_135370_(ANIMATION); }
/*     */ 
/*     */   
/*     */   public void setAnimation(String animation) {
/* 280 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 281 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 286 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 0, this::movementPredicate) });
/* 287 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "attacking", 0, this::attackingPredicate) });
/* 288 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 0, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 293 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityHandEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */