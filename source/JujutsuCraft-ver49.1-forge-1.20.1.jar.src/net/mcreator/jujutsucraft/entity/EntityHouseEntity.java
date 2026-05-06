/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIHouseProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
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
/*     */ public class EntityHouseEntity
/*     */   extends PathfinderMob
/*     */   implements GeoEntity
/*     */ {
/*  40 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(EntityHouseEntity.class, EntityDataSerializers.f_135035_);
/*  41 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(EntityHouseEntity.class, EntityDataSerializers.f_135030_);
/*  42 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(EntityHouseEntity.class, EntityDataSerializers.f_135030_);
/*  43 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  47 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  50 */   public EntityHouseEntity(PlayMessages.SpawnEntity packet, Level world) { this((EntityType<EntityHouseEntity>)JujutsucraftModEntities.ENTITY_HOUSE.get(), world); }
/*     */   protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "reggie_house"); }
/*     */   public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); }
/*     */   public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); }
/*  54 */   public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } public EntityHouseEntity(EntityType<EntityHouseEntity> type, Level world) { super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 172 */     this.prevAnim = "empty"; this.f_21364_ = 0; m_21557_(false); m_274367_(0.6F); m_21530_(); }
/*     */   protected void m_8099_() { super.m_8099_(); }
/*     */   public MobType m_6336_() { return MobType.f_21640_; }
/* 175 */   public boolean m_6785_(double distanceToClosestPlayer) { return false; } public boolean m_6469_(DamageSource source, float amount) { if (source.m_276093_(DamageTypes.f_268631_)) return false;  if (source.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || source.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud) return false;  if (source.m_276093_(DamageTypes.f_268671_)) return false;  if (source.m_276093_(DamageTypes.f_268585_)) return false;  if (source.m_276093_(DamageTypes.f_268722_)) return false;  if (source.m_276093_(DamageTypes.f_268493_)) return false;  if (source.m_276093_(DamageTypes.f_268641_)) return false;  return super.m_6469_(source, amount); } private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 176 */     if (!syncedAnim.equals("undefined")) {
/* 177 */       this.animationprocedure = syncedAnim;
/* 178 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 180 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 181 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 182 */         event.getController().forceAnimationReset();
/* 183 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 184 */         this.prevAnim = this.animationprocedure;
/* 185 */         return PlayState.CONTINUE;
/* 186 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 187 */         this.animationprocedure = "empty";
/* 188 */         this.prevAnim = "empty";
/* 189 */         return PlayState.STOP;
/*     */       } 
/* 191 */       return PlayState.CONTINUE;
/*     */     } 
/* 193 */     this.prevAnim = "empty";
/* 194 */     return PlayState.STOP; } public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); } public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture")) setTexture(compound.m_128461_("Texture"));  } public void m_6075_() { super.m_6075_(); AIHouseProcedure.execute((LevelAccessor)m_9236_(), (Entity)this); m_6210_(); } public EntityDimensions m_6972_(Pose p_33597_) { return super.m_6972_(p_33597_).m_20388_(10.0F); }
/*     */   public void m_8107_() { super.m_8107_(); m_21203_(); }
/*     */   public static void init() {}
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.0D); builder = builder.m_22268_(Attributes.f_22276_, 400.0D); builder = builder.m_22268_(Attributes.f_22284_, 0.0D); builder = builder.m_22268_(Attributes.f_22281_, 3.0D); builder = builder.m_22268_(Attributes.f_22277_, 0.0D); builder = builder.m_22268_(Attributes.f_22278_, 30.0D); return builder; }
/*     */   private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) { if (!m_20096_()) return event.setAndContinue(RawAnimation.begin().thenLoop("fall"));  return event.setAndContinue(RawAnimation.begin().thenLoop("idle")); }  return PlayState.STOP; }
/* 199 */   protected void m_6153_() { this.f_20919_++;
/* 200 */     if (this.f_20919_ == 10) {
/* 201 */       m_142687_(Entity.RemovalReason.KILLED);
/* 202 */       m_21226_();
/*     */     }  }
/*     */ 
/*     */   
/*     */   public String getSyncedAnimation() {
/* 207 */     return (String)this.f_19804_.m_135370_(ANIMATION);
/*     */   }
/*     */   
/*     */   public void setAnimation(String animation) {
/* 211 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 212 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 217 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 4, this::movementPredicate) });
/* 218 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 4, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 223 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityHouseEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */