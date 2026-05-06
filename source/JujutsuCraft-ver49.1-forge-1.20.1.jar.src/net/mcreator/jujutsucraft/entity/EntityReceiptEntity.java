/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.EntityReceiptOnEntityTickUpdateProcedure;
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
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityReceiptEntity
/*     */   extends PathfinderMob
/*     */ {
/*  37 */   public static final EntityDataAccessor<Integer> DATA_mode = SynchedEntityData.m_135353_(EntityReceiptEntity.class, EntityDataSerializers.f_135028_);
/*     */   
/*     */   public EntityReceiptEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  40 */     this((EntityType<EntityReceiptEntity>)JujutsucraftModEntities.ENTITY_RECEIPT.get(), world);
/*     */   }
/*     */   
/*     */   public EntityReceiptEntity(EntityType<EntityReceiptEntity> type, Level world) {
/*  44 */     super(type, world);
/*  45 */     m_274367_(0.6F);
/*  46 */     this.f_21364_ = 0;
/*  47 */     m_21557_(true);
/*  48 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  53 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  58 */     super.m_8097_();
/*  59 */     this.f_19804_.m_135372_(DATA_mode, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  64 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  69 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  74 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  75 */       return false; 
/*  76 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  77 */       return false; 
/*  78 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  79 */       return false; 
/*  80 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  81 */       return false; 
/*  82 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  83 */       return false; 
/*  84 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/*  89 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/*  90 */     SetNoAIandInvulnerableProcedure.execute((Entity)this);
/*  91 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/*  96 */     super.m_7380_(compound);
/*  97 */     compound.m_128405_("Datamode", ((Integer)this.f_19804_.m_135370_(DATA_mode)).intValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 102 */     super.m_7378_(compound);
/* 103 */     if (compound.m_128441_("Datamode")) {
/* 104 */       this.f_19804_.m_135381_(DATA_mode, Integer.valueOf(compound.m_128451_("Datamode")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 109 */     super.m_6075_();
/* 110 */     EntityReceiptOnEntityTickUpdateProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 115 */     return false;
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
/* 130 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 131 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 132 */     builder = builder.m_22268_(Attributes.f_22276_, 1.0D);
/* 133 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 134 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 135 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 136 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityReceiptEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */