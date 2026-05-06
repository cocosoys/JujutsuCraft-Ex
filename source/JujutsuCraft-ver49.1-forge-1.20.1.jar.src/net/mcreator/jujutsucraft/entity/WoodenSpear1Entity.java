/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIWoodenSpearProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.WoodenSpear2OnInitialEntitySpawnProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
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
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WoodenSpear1Entity
/*     */   extends PathfinderMob
/*     */ {
/*  40 */   public static final EntityDataAccessor<Boolean> DATA_stone = SynchedEntityData.m_135353_(WoodenSpear1Entity.class, EntityDataSerializers.f_135035_);
/*     */   
/*     */   public WoodenSpear1Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  43 */     this((EntityType<WoodenSpear1Entity>)JujutsucraftModEntities.WOODEN_SPEAR_1.get(), world);
/*     */   }
/*     */   
/*     */   public WoodenSpear1Entity(EntityType<WoodenSpear1Entity> type, Level world) {
/*  47 */     super(type, world);
/*  48 */     m_274367_(0.6F);
/*  49 */     this.f_21364_ = 0;
/*  50 */     m_21557_(true);
/*  51 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  56 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  61 */     super.m_8097_();
/*  62 */     this.f_19804_.m_135372_(DATA_stone, Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  67 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  72 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  77 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  82 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  87 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  88 */       return false; 
/*  89 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  90 */       return false; 
/*  91 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  92 */       return false; 
/*  93 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  94 */       return false; 
/*  95 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 100 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 101 */     WoodenSpear2OnInitialEntitySpawnProcedure.execute((Entity)this);
/* 102 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 107 */     super.m_7380_(compound);
/* 108 */     compound.m_128379_("Datastone", ((Boolean)this.f_19804_.m_135370_(DATA_stone)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 113 */     super.m_7378_(compound);
/* 114 */     if (compound.m_128441_("Datastone")) {
/* 115 */       this.f_19804_.m_135381_(DATA_stone, Boolean.valueOf(compound.m_128471_("Datastone")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 120 */     super.m_6075_();
/* 121 */     AIWoodenSpearProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7337_(Entity entity) {
/* 126 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5829_() {
/* 131 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 138 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 139 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 140 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 141 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 142 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 143 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 144 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 145 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\WoodenSpear1Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */