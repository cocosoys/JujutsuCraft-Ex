/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.EntityItemEntityDiesProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.EntityItemOnEntityTickUpdateProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.EntityItemOnInitialEntitySpawnProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.EntityItemRightClickedOnEntityProcedure;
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
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityItemEntity
/*     */   extends PathfinderMob
/*     */ {
/*  44 */   public static final EntityDataAccessor<Boolean> DATA_domain_decoration = SynchedEntityData.m_135353_(EntityItemEntity.class, EntityDataSerializers.f_135035_);
/*     */   
/*     */   public EntityItemEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  47 */     this((EntityType<EntityItemEntity>)JujutsucraftModEntities.ENTITY_ITEM.get(), world);
/*     */   }
/*     */   
/*     */   public EntityItemEntity(EntityType<EntityItemEntity> type, Level world) {
/*  51 */     super(type, world);
/*  52 */     m_274367_(0.0F);
/*  53 */     this.f_21364_ = 0;
/*  54 */     m_21557_(false);
/*  55 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  60 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  65 */     super.m_8097_();
/*  66 */     this.f_19804_.m_135372_(DATA_domain_decoration, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  71 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  77 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  82 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public double m_6049_() {
/*  87 */     return -0.35D;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  92 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  93 */       return false; 
/*  94 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  95 */       return false; 
/*  96 */     if (damagesource.m_7640_() instanceof Player)
/*  97 */       return false; 
/*  98 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  99 */       return false; 
/* 100 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/* 101 */       return false; 
/* 102 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/* 103 */       return false; 
/* 104 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/* 105 */       return false; 
/* 106 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/* 107 */       return false; 
/* 108 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/* 109 */       return false; 
/* 110 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/* 111 */       return false; 
/* 112 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/* 113 */       return false; 
/* 114 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/* 115 */       return false; 
/* 116 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 117 */       return false; 
/* 118 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/* 123 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 128 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6667_(DamageSource source) {
/* 133 */     super.m_6667_(source);
/* 134 */     EntityItemEntityDiesProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 139 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 140 */     EntityItemOnInitialEntitySpawnProcedure.execute((Entity)this);
/* 141 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 146 */     super.m_7380_(compound);
/* 147 */     compound.m_128379_("Datadomain_decoration", ((Boolean)this.f_19804_.m_135370_(DATA_domain_decoration)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 152 */     super.m_7378_(compound);
/* 153 */     if (compound.m_128441_("Datadomain_decoration")) {
/* 154 */       this.f_19804_.m_135381_(DATA_domain_decoration, Boolean.valueOf(compound.m_128471_("Datadomain_decoration")));
/*     */     }
/*     */   }
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 159 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 160 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 161 */     super.m_6071_(sourceentity, hand);
/* 162 */     double x = m_20185_();
/* 163 */     double y = m_20186_();
/* 164 */     double z = m_20189_();
/* 165 */     EntityItemEntity entityItemEntity = this;
/* 166 */     Level world = m_9236_();
/*     */     
/* 168 */     EntityItemRightClickedOnEntityProcedure.execute((LevelAccessor)world, (Entity)entityItemEntity, (Entity)sourceentity);
/* 169 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 174 */     super.m_6075_();
/* 175 */     EntityItemOnEntityTickUpdateProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 180 */     return false;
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
/* 195 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 196 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 197 */     builder = builder.m_22268_(Attributes.f_22276_, 10.0D);
/* 198 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 199 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 200 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 201 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityItemEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */