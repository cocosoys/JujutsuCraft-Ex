/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIGravestoneProcedure;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityAwajiKnotEntity
/*     */   extends PathfinderMob
/*     */ {
/*  34 */   public static final EntityDataAccessor<Integer> DATA_size = SynchedEntityData.m_135353_(EntityAwajiKnotEntity.class, EntityDataSerializers.f_135028_);
/*     */   
/*     */   public EntityAwajiKnotEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  37 */     this((EntityType<EntityAwajiKnotEntity>)JujutsucraftModEntities.ENTITY_AWAJI_KNOT.get(), world);
/*     */   }
/*     */   
/*     */   public EntityAwajiKnotEntity(EntityType<EntityAwajiKnotEntity> type, Level world) {
/*  41 */     super(type, world);
/*  42 */     m_274367_(0.6F);
/*  43 */     this.f_21364_ = 0;
/*  44 */     m_21557_(true);
/*  45 */     m_21530_();
/*  46 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  51 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  56 */     super.m_8097_();
/*  57 */     this.f_19804_.m_135372_(DATA_size, Integer.valueOf(10));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  62 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  67 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  72 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  73 */       return false; 
/*  74 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  75 */       return false; 
/*  76 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  77 */       return false; 
/*  78 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  79 */       return false; 
/*  80 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  81 */       return false; 
/*  82 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  83 */       return false; 
/*  84 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  85 */       return false; 
/*  86 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  87 */       return false; 
/*  88 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  89 */       return false; 
/*  90 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/*  91 */       return false; 
/*  92 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/*  93 */       return false; 
/*  94 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/*  95 */       return false; 
/*  96 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  97 */       return false; 
/*  98 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/* 103 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 108 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 113 */     super.m_7380_(compound);
/* 114 */     compound.m_128405_("Datasize", ((Integer)this.f_19804_.m_135370_(DATA_size)).intValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 119 */     super.m_7378_(compound);
/* 120 */     if (compound.m_128441_("Datasize")) {
/* 121 */       this.f_19804_.m_135381_(DATA_size, Integer.valueOf(compound.m_128451_("Datasize")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 126 */     super.m_6075_();
/* 127 */     AIGravestoneProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 132 */     double x = m_20185_();
/* 133 */     double y = m_20186_();
/* 134 */     double z = m_20189_();
/* 135 */     Level world = m_9236_();
/* 136 */     EntityAwajiKnotEntity entityAwajiKnotEntity = this;
/* 137 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 142 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7324_(Entity entityIn) {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_6138_() {}
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 155 */     return super.m_6972_(pose).m_20388_(2.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 162 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 163 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 164 */     builder = builder.m_22268_(Attributes.f_22276_, 8.0D);
/* 165 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 166 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 167 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 168 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 169 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityAwajiKnotEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */