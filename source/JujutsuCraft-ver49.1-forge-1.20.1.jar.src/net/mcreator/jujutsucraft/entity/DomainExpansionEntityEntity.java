/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIDomainExpansionEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.DomainExpansionEntityOnInitialEntitySpawnProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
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
/*     */ 
/*     */ 
/*     */ public class DomainExpansionEntityEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public DomainExpansionEntityEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  37 */     this((EntityType<DomainExpansionEntityEntity>)JujutsucraftModEntities.DOMAIN_EXPANSION_ENTITY.get(), world);
/*     */   }
/*     */   
/*     */   public DomainExpansionEntityEntity(EntityType<DomainExpansionEntityEntity> type, Level world) {
/*  41 */     super(type, world);
/*  42 */     m_274367_(0.6F);
/*  43 */     this.f_21364_ = 0;
/*  44 */     m_21557_(true);
/*  45 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  50 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  55 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  60 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  65 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  66 */       return false; 
/*  67 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  68 */       return false; 
/*  69 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  70 */       return false; 
/*  71 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  72 */       return false; 
/*  73 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  74 */       return false; 
/*  75 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  76 */       return false; 
/*  77 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  78 */       return false; 
/*  79 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  80 */       return false; 
/*  81 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  82 */       return false; 
/*  83 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/*  84 */       return false; 
/*  85 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/*  86 */       return false; 
/*  87 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/*  88 */       return false; 
/*  89 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  90 */       return false; 
/*  91 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 101 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 106 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 107 */     DomainExpansionEntityOnInitialEntitySpawnProcedure.execute((Entity)this);
/* 108 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 113 */     super.m_6075_();
/* 114 */     AIDomainExpansionEntityProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 119 */     return false;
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
/* 134 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 135 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 136 */     builder = builder.m_22268_(Attributes.f_22276_, 100.0D);
/* 137 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 138 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 139 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 140 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\DomainExpansionEntityEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */