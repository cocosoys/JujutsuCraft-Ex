/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIBlackFlashProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.EntityBlackFlashOnInitialEntitySpawnProcedure;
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
/*     */ public class EntityBlackFlashEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public EntityBlackFlashEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  37 */     this((EntityType<EntityBlackFlashEntity>)JujutsucraftModEntities.ENTITY_BLACK_FLASH.get(), world);
/*     */   }
/*     */   
/*     */   public EntityBlackFlashEntity(EntityType<EntityBlackFlashEntity> type, Level world) {
/*  41 */     super(type, world);
/*  42 */     m_274367_(0.6F);
/*  43 */     this.f_21364_ = 0;
/*  44 */     m_21557_(false);
/*  45 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  50 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  55 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  61 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  66 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public double m_6049_() {
/*  71 */     return -0.35D;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  76 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  77 */       return false; 
/*  78 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  79 */       return false; 
/*  80 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  81 */       return false; 
/*  82 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  83 */       return false; 
/*  84 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  85 */       return false; 
/*  86 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  87 */       return false; 
/*  88 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  89 */       return false; 
/*  90 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  91 */       return false; 
/*  92 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  93 */       return false; 
/*  94 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/*  95 */       return false; 
/*  96 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/*  97 */       return false; 
/*  98 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/*  99 */       return false; 
/* 100 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 101 */       return false; 
/* 102 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/* 107 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 112 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 117 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 118 */     EntityBlackFlashOnInitialEntitySpawnProcedure.execute((Entity)this);
/* 119 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 124 */     super.m_6075_();
/* 125 */     AIBlackFlashProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 130 */     return false;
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
/* 145 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 146 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 147 */     builder = builder.m_22268_(Attributes.f_22276_, 200.0D);
/* 148 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 149 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 150 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 151 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityBlackFlashEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */