/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.EntityItemEntityDiesProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.EntityItemRightClickedOnEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetNoAIandInvulnerableProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.ThrowingItemOnEntityTickUpdateProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResult;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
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
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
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
/*     */ 
/*     */ 
/*     */ public class ThrowingItemEntity
/*     */   extends PathfinderMob
/*     */   implements GeoEntity
/*     */ {
/*  56 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(ThrowingItemEntity.class, EntityDataSerializers.f_135035_);
/*  57 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(ThrowingItemEntity.class, EntityDataSerializers.f_135030_);
/*  58 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(ThrowingItemEntity.class, EntityDataSerializers.f_135030_);
/*  59 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  63 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  66 */   public ThrowingItemEntity(PlayMessages.SpawnEntity packet, Level world) { this((EntityType<ThrowingItemEntity>)JujutsucraftModEntities.THROWING_ITEM.get(), world); }
/*     */   protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "clear"); }
/*     */   public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); }
/*     */   public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); }
/*  70 */   public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected void m_8099_() { super.m_8099_(); } public MobType m_6336_() { return MobType.f_21640_; } public ThrowingItemEntity(EntityType<ThrowingItemEntity> type, Level world) { super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 244 */     this.prevAnim = "empty"; this.f_21364_ = 0; m_21557_(false); m_274367_(0.6F); m_21530_(); }
/*     */   public boolean m_6785_(double distanceToClosestPlayer) { return false; }
/*     */   public boolean m_6469_(DamageSource source, float amount) { if (source.m_276093_(DamageTypes.f_268631_)) return false;  if (source.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow) return false;  if (source.m_7640_() instanceof Player) return false;  if (source.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || source.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud) return false;  if (source.m_276093_(DamageTypes.f_268671_)) return false;  if (source.m_276093_(DamageTypes.f_268585_)) return false;  if (source.m_276093_(DamageTypes.f_268722_)) return false;  if (source.m_276093_(DamageTypes.f_268450_)) return false;  if (source.m_276093_(DamageTypes.f_268565_)) return false;  if (source.m_276093_(DamageTypes.f_268714_)) return false;  if (source.m_276093_(DamageTypes.f_268526_)) return false;  if (source.m_276093_(DamageTypes.f_268482_)) return false;  if (source.m_276093_(DamageTypes.f_268493_)) return false;  if (source.m_276093_(DamageTypes.f_268641_)) return false;  return super.m_6469_(source, amount); }
/* 247 */   public void m_6667_(DamageSource source) { super.m_6667_(source); EntityItemEntityDiesProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this); } public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) { SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag); SetNoAIandInvulnerableProcedure.execute((Entity)this); return retval; } public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); } private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 248 */     if (!syncedAnim.equals("undefined")) {
/* 249 */       this.animationprocedure = syncedAnim;
/* 250 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 252 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 253 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 254 */         event.getController().forceAnimationReset();
/* 255 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 256 */         this.prevAnim = this.animationprocedure;
/* 257 */         return PlayState.CONTINUE;
/* 258 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 259 */         this.animationprocedure = "empty";
/* 260 */         this.prevAnim = "empty";
/* 261 */         return PlayState.STOP;
/*     */       } 
/* 263 */       return PlayState.CONTINUE;
/*     */     } 
/* 265 */     this.prevAnim = "empty";
/* 266 */     return PlayState.STOP; } public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  } public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) { ItemStack itemstack = sourceentity.m_21120_(hand); InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_()); super.m_6071_(sourceentity, hand); double x = m_20185_(); double y = m_20186_(); double z = m_20189_(); ThrowingItemEntity throwingItemEntity = this; Level world = m_9236_(); EntityItemRightClickedOnEntityProcedure.execute((LevelAccessor)world, (Entity)throwingItemEntity, (Entity)sourceentity); return retval; } public void m_6075_() { super.m_6075_(); ThrowingItemOnEntityTickUpdateProcedure.execute((LevelAccessor)m_9236_(), (Entity)this); m_6210_(); } public EntityDimensions m_6972_(Pose p_33597_) { ThrowingItemEntity throwingItemEntity = this; Level world = m_9236_(); double x = m_20185_(); double y = throwingItemEntity.m_20186_(); double z = throwingItemEntity.m_20189_(); return super.m_6972_(p_33597_).m_20388_((float)SizeByNBTProcedure.execute((Entity)throwingItemEntity)); } public boolean m_6094_() { return false; } protected void m_7324_(Entity entityIn) {} protected void m_6138_() {}
/*     */   public void m_8107_() { super.m_8107_(); m_21203_(); }
/*     */   public static void init() {}
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.3D); builder = builder.m_22268_(Attributes.f_22276_, 10.0D); builder = builder.m_22268_(Attributes.f_22284_, 0.0D); builder = builder.m_22268_(Attributes.f_22281_, 0.0D); builder = builder.m_22268_(Attributes.f_22277_, 16.0D); return builder; }
/*     */   private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) return event.setAndContinue(RawAnimation.begin().thenLoop("idle"));  return PlayState.STOP; }
/* 271 */   protected void m_6153_() { this.f_20919_++;
/* 272 */     if (this.f_20919_ == 1) {
/* 273 */       m_142687_(Entity.RemovalReason.KILLED);
/* 274 */       m_21226_();
/*     */     }  }
/*     */ 
/*     */   
/*     */   public String getSyncedAnimation() {
/* 279 */     return (String)this.f_19804_.m_135370_(ANIMATION);
/*     */   }
/*     */   
/*     */   public void setAnimation(String animation) {
/* 283 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 284 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 289 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 4, this::movementPredicate) });
/* 290 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 4, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 295 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\ThrowingItemEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */