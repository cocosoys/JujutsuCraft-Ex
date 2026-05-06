/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIEarthenInsectTranceProcedure;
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
/*     */ public class EarthenInsectTranceEntity
/*     */   extends PathfinderMob implements GeoEntity {
/*  41 */   public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.m_135353_(EarthenInsectTranceEntity.class, EntityDataSerializers.f_135035_);
/*  42 */   public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.m_135353_(EarthenInsectTranceEntity.class, EntityDataSerializers.f_135030_);
/*  43 */   public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.m_135353_(EarthenInsectTranceEntity.class, EntityDataSerializers.f_135030_);
/*  44 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   private boolean swinging;
/*     */   private boolean lastloop;
/*     */   private long lastSwing;
/*  48 */   public String animationprocedure = "empty"; String prevAnim;
/*     */   
/*     */   public EarthenInsectTranceEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  51 */     this((EntityType<EarthenInsectTranceEntity>)JujutsucraftModEntities.EARTHEN_INSECT_TRANCE.get(), world);
/*     */   }
/*     */   
/*     */   public EarthenInsectTranceEntity(EntityType<EarthenInsectTranceEntity> type, Level world) {
/*  55 */     super(type, world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 178 */     this.prevAnim = "empty"; this.f_21364_ = 0; m_21557_(false); m_274367_(0.6F); m_21530_();
/*     */   } protected void m_8097_() { super.m_8097_(); this.f_19804_.m_135372_(SHOOT, Boolean.valueOf(false)); this.f_19804_.m_135372_(ANIMATION, "undefined"); this.f_19804_.m_135372_(TEXTURE, "earthen_insect_trance"); } public void setTexture(String texture) { this.f_19804_.m_135381_(TEXTURE, texture); } public String getTexture() { return (String)this.f_19804_.m_135370_(TEXTURE); } public Packet<ClientGamePacketListener> m_5654_() { return NetworkHooks.getEntitySpawningPacket((Entity)this); } protected void m_8099_() { super.m_8099_(); } public MobType m_6336_() { return MobType.f_21640_; } public boolean m_6785_(double distanceToClosestPlayer) { return false; } public SoundEvent m_7975_(DamageSource ds) { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt")); }
/*     */   public SoundEvent m_5592_() { return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death")); }
/* 181 */   private PlayState procedurePredicate(AnimationState event) { String syncedAnim = (String)this.f_19804_.m_135370_(ANIMATION);
/* 182 */     if (!syncedAnim.equals("undefined")) {
/* 183 */       this.animationprocedure = syncedAnim;
/* 184 */       this.f_19804_.m_135381_(ANIMATION, "undefined");
/*     */     } 
/* 186 */     if (!this.animationprocedure.equals("empty") && !this.animationprocedure.equals("undefined")) {
/* 187 */       if (!this.animationprocedure.equals(this.prevAnim)) {
/* 188 */         event.getController().forceAnimationReset();
/* 189 */         event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 190 */         this.prevAnim = this.animationprocedure;
/* 191 */         return PlayState.CONTINUE;
/* 192 */       }  if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 193 */         this.animationprocedure = "empty";
/* 194 */         this.prevAnim = "empty";
/* 195 */         return PlayState.STOP;
/*     */       } 
/* 197 */       return PlayState.CONTINUE;
/*     */     } 
/* 199 */     this.prevAnim = "empty";
/* 200 */     return PlayState.STOP; }
/*     */   public boolean m_6469_(DamageSource source, float amount) { if (source.m_276093_(DamageTypes.f_268671_)) return false;  return super.m_6469_(source, amount); }
/*     */   public void m_7380_(CompoundTag compound) { super.m_7380_(compound); compound.m_128359_("Texture", getTexture()); }
/*     */   public void m_7378_(CompoundTag compound) { super.m_7378_(compound); if (compound.m_128441_("Texture"))
/*     */       setTexture(compound.m_128461_("Texture"));  }
/* 205 */   public void m_6075_() { super.m_6075_(); AIEarthenInsectTranceProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this); m_6210_(); } protected void m_6153_() { this.f_20919_++;
/* 206 */     if (this.f_20919_ == 20)
/* 207 */     { m_142687_(Entity.RemovalReason.KILLED);
/* 208 */       m_21226_(); }  }
/*     */   public EntityDimensions m_6972_(Pose p_33597_) { return super.m_6972_(p_33597_).m_20388_(1.0F); }
/*     */   public void m_8107_() { super.m_8107_(); m_21203_(); }
/*     */   public static void init() {}
/*     */   public static AttributeSupplier.Builder createAttributes() { AttributeSupplier.Builder builder = Mob.m_21552_(); builder = builder.m_22268_(Attributes.f_22279_, 0.3D); builder = builder.m_22268_(Attributes.f_22276_, 20.0D); builder = builder.m_22268_(Attributes.f_22284_, 0.0D); builder = builder.m_22268_(Attributes.f_22281_, 3.0D); builder = builder.m_22268_(Attributes.f_22277_, 16.0D); return builder; } private PlayState movementPredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) { if ((event.isMoving() || event.getLimbSwingAmount() <= -0.15F || event.getLimbSwingAmount() >= 0.15F) && !m_5912_() && !m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));  if (m_20142_()) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  if (m_5912_() && event.isMoving())
/* 213 */         return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));  return event.setAndContinue(RawAnimation.begin().thenLoop("idle")); }  return PlayState.STOP; } public String getSyncedAnimation() { return (String)this.f_19804_.m_135370_(ANIMATION); }
/*     */ 
/*     */   
/*     */   public void setAnimation(String animation) {
/* 217 */     this.f_19804_.m_135381_(ANIMATION, animation);
/* 218 */     this.animationprocedure = animation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 223 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "movement", 0, this::movementPredicate) });
/* 224 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedure", 0, this::procedurePredicate) });
/*     */   }
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 229 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EarthenInsectTranceEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */