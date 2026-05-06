/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIWaterProcedure;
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
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.goal.FloatGoal;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityWaterEntity
/*     */   extends PathfinderMob
/*     */ {
/*  36 */   public static final EntityDataAccessor<Integer> DATA_type = SynchedEntityData.m_135353_(EntityWaterEntity.class, EntityDataSerializers.f_135028_);
/*     */   
/*     */   public EntityWaterEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  39 */     this((EntityType<EntityWaterEntity>)JujutsucraftModEntities.ENTITY_WATER.get(), world);
/*     */   }
/*     */   
/*     */   public EntityWaterEntity(EntityType<EntityWaterEntity> type, Level world) {
/*  43 */     super(type, world);
/*  44 */     m_274367_(0.6F);
/*  45 */     this.f_21364_ = 0;
/*  46 */     m_21557_(false);
/*  47 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  52 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  57 */     super.m_8097_();
/*  58 */     this.f_19804_.m_135372_(DATA_type, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  63 */     super.m_8099_();
/*  64 */     this.f_21345_.m_25352_(1, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  69 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  74 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  79 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  84 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  89 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  90 */       return false; 
/*  91 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  92 */       return false; 
/*  93 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  94 */       return false; 
/*  95 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  96 */       return false; 
/*  97 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  98 */       return false; 
/*  99 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/* 100 */       return false; 
/* 101 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/* 102 */       return false; 
/* 103 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/* 104 */       return false; 
/* 105 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/* 106 */       return false; 
/* 107 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/* 108 */       return false; 
/* 109 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 110 */       return false; 
/* 111 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 116 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 121 */     super.m_7380_(compound);
/* 122 */     compound.m_128405_("Datatype", ((Integer)this.f_19804_.m_135370_(DATA_type)).intValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 127 */     super.m_7378_(compound);
/* 128 */     if (compound.m_128441_("Datatype")) {
/* 129 */       this.f_19804_.m_135381_(DATA_type, Integer.valueOf(compound.m_128451_("Datatype")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 134 */     super.m_6075_();
/* 135 */     AIWaterProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 140 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7324_(Entity entityIn) {}
/*     */ 
/*     */   
/*     */   protected void m_6138_() {}
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */ 
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 155 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 156 */     builder = builder.m_22268_(Attributes.f_22279_, 0.35D);
/* 157 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 158 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 159 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 160 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 161 */     builder = builder.m_22268_(Attributes.f_22278_, 1.0D);
/* 162 */     builder = builder.m_22268_(Attributes.f_22282_, 1.0D);
/* 163 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityWaterEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */