/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AISLOTProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetNoAIandInvulnerableProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
/*     */ import net.minecraft.world.DifficultyInstance;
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
/*     */ 
/*     */ public class SlotEntity
/*     */   extends PathfinderMob
/*     */   implements GeoEntity
/*     */ {
/*  50 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(SlotEntity.class, EntityDataSerializers.f_135035_);
/*  51 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(SlotEntity.class, EntityDataSerializers.f_135030_);
/*  52 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(SlotEntity.class, EntityDataSerializers.f_135030_);
/*  53 */   public static final EntityDataAccessor<Integer> DATA_SLOT_MODE = SynchedEntityData.m_135353_(SlotEntity.class, EntityDataSerializers.f_135028_);
/*  54 */   public static final EntityDataAccessor<Integer> DATA_SLOT_NUM = SynchedEntityData.m_135353_(SlotEntity.class, EntityDataSerializers.f_135028_);
/*  55 */   public static final EntityDataAccessor<String> DATA_ANIMATION_NAME = SynchedEntityData.m_135353_(SlotEntity.class, EntityDataSerializers.f_135030_);
/*  56 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  60 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  63 */   public SlotEntity(PlayMessages.SpawnEntity packet, Level world) { this((EntityType<SlotEntity>)JujutsucraftModEntities.SLOT.get(), world); }
/*     */   protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "slot_machine"); this.f_19804_.m_135372_(DATA_SLOT_MODE, Integer.valueOf(0)); this.f_19804_.m_135372_(DATA_SLOT_NUM, Integer.valueOf(0)); this.f_19804_.m_135372_(DATA_ANIMATION_NAME, ""); }
/*     */   public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); }
/*     */   public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); }
/*  67 */   public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected void m_8099_() { super.m_8099_(); } public SlotEntity(EntityType<SlotEntity> type, Level world) { super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 228 */     this.prevAnim = "empty"; this.f_21364_ = 0; m_21557_(false); m_274367_(0.6F); m_21530_(); }
/*     */   public MobType m_6336_() { return MobType.f_21640_; }
/*     */   public boolean m_6785_(double distanceToClosestPlayer) { return false; }
/* 231 */   public boolean m_6469_(DamageSource source, float amount) { if (source.m_276093_(DamageTypes.f_268631_)) return false;  if (source.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow) return false;  if (source.m_7640_() instanceof net.minecraft.world.entity.player.Player) return false;  if (source.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || source.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud) return false;  if (source.m_276093_(DamageTypes.f_268671_)) return false;  if (source.m_276093_(DamageTypes.f_268585_)) return false;  if (source.m_276093_(DamageTypes.f_268722_)) return false;  if (source.m_276093_(DamageTypes.f_268450_)) return false;  if (source.m_276093_(DamageTypes.f_268565_)) return false;  if (source.m_276093_(DamageTypes.f_268714_)) return false;  if (source.m_276093_(DamageTypes.f_268526_)) return false;  if (source.m_276093_(DamageTypes.f_268482_)) return false;  if (source.m_276093_(DamageTypes.f_268493_)) return false;  if (source.m_276093_(DamageTypes.f_268641_)) return false;  return super.m_6469_(source, amount); } public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) { SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag); SetNoAIandInvulnerableProcedure.execute((Entity)this); return retval; } public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); compound.m_128405_("DataSLOT_MODE", ((Integer)this.f_19804_.m_135370_(DATA_SLOT_MODE)).intValue()); compound.m_128405_("DataSLOT_NUM", ((Integer)this.f_19804_.m_135370_(DATA_SLOT_NUM)).intValue()); compound.m_128359_("DataANIMATION_NAME", (String)this.f_19804_.m_135370_(DATA_ANIMATION_NAME)); } private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 232 */     if (!syncedAnim.equals("undefined")) {
/* 233 */       this.animationprocedure = syncedAnim;
/* 234 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 236 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 237 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 238 */         event.getController().forceAnimationReset();
/* 239 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 240 */         this.prevAnim = this.animationprocedure;
/* 241 */         return PlayState.CONTINUE;
/* 242 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 243 */         this.animationprocedure = "empty";
/* 244 */         this.prevAnim = "empty";
/* 245 */         return PlayState.STOP;
/*     */       } 
/* 247 */       return PlayState.CONTINUE;
/*     */     } 
/* 249 */     this.prevAnim = "empty";
/* 250 */     return PlayState.STOP; } public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  if (compound.m_128441_("DataSLOT_MODE")) this.f_19804_.m_135381_(DATA_SLOT_MODE, Integer.valueOf(compound.m_128451_("DataSLOT_MODE")));  if (compound.m_128441_("DataSLOT_NUM")) this.f_19804_.m_135381_(DATA_SLOT_NUM, Integer.valueOf(compound.m_128451_("DataSLOT_NUM")));  if (compound.m_128441_("DataANIMATION_NAME")) this.f_19804_.m_135381_(DATA_ANIMATION_NAME, compound.m_128461_("DataANIMATION_NAME"));  } public void m_6075_() { super.m_6075_(); AISLOTProcedure.execute((LevelAccessor)m_9236_(), (Entity)this); m_6210_(); } public EntityDimensions m_6972_(Pose p_33597_) { return super.m_6972_(p_33597_).m_20388_(1.5F); } public boolean m_6094_() { return false; } protected void m_7324_(Entity entityIn) {} protected void m_6138_() {}
/*     */   public void m_8107_() { super.m_8107_(); m_21203_(); }
/*     */   public static void init() {}
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.0D); builder = builder.m_22268_(Attributes.f_22276_, 20.0D); builder = builder.m_22268_(Attributes.f_22284_, 0.0D); builder = builder.m_22268_(Attributes.f_22281_, 0.0D); builder = builder.m_22268_(Attributes.f_22277_, 16.0D); builder = builder.m_22268_(Attributes.f_22278_, 1.0D); return builder; }
/*     */   private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) return event.setAndContinue(RawAnimation.begin().thenLoop("idle"));  return PlayState.STOP; }
/* 255 */   protected void m_6153_() { this.f_20919_++;
/* 256 */     if (this.f_20919_ == 1) {
/* 257 */       m_142687_(Entity.RemovalReason.KILLED);
/* 258 */       m_21226_();
/*     */     }  }
/*     */ 
/*     */   
/*     */   public String getSyncedAnimation() {
/* 263 */     return (String)this.f_19804_.m_135370_(ANIMATION);
/*     */   }
/*     */   
/*     */   public void setAnimation(String animation) {
/* 267 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 268 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 273 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 4, this::movementPredicate) });
/* 274 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 4, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 279 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\SlotEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */