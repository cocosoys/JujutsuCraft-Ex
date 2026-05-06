/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIRockFragmentProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RockFragmentEntity
/*     */   extends PathfinderMob
/*     */ {
/*  36 */   public static final EntityDataAccessor<Boolean> DATA_Magma = SynchedEntityData.m_135353_(RockFragmentEntity.class, EntityDataSerializers.f_135035_);
/*     */   
/*     */   public RockFragmentEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  39 */     this((EntityType<RockFragmentEntity>)JujutsucraftModEntities.ROCK_FRAGMENT.get(), world);
/*     */   }
/*     */   
/*     */   public RockFragmentEntity(EntityType<RockFragmentEntity> type, Level world) {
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
/*  58 */     this.f_19804_.m_135372_(DATA_Magma, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  63 */     super.m_8099_();
/*     */   }
/*     */ 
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
/*  79 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.stone.break"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  84 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:stone_crash"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  89 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  90 */       return false; 
/*  91 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  92 */       return false; 
/*  93 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  94 */       return false; 
/*  95 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  96 */       return false; 
/*  97 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  98 */       return false; 
/*  99 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 104 */     super.m_7380_(compound);
/* 105 */     compound.m_128379_("DataMagma", ((Boolean)this.f_19804_.m_135370_(DATA_Magma)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 110 */     super.m_7378_(compound);
/* 111 */     if (compound.m_128441_("DataMagma")) {
/* 112 */       this.f_19804_.m_135381_(DATA_Magma, Boolean.valueOf(compound.m_128471_("DataMagma")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 117 */     super.m_6075_();
/* 118 */     AIRockFragmentProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 119 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 124 */     double x = m_20185_();
/* 125 */     double y = m_20186_();
/* 126 */     double z = m_20189_();
/* 127 */     Level world = m_9236_();
/* 128 */     RockFragmentEntity rockFragmentEntity = this;
/* 129 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7337_(Entity entity) {
/* 134 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5829_() {
/* 139 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 144 */     RockFragmentEntity rockFragmentEntity = this;
/* 145 */     Level world = m_9236_();
/* 146 */     double x = m_20185_();
/* 147 */     double y = m_20186_();
/* 148 */     double z = m_20189_();
/* 149 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)rockFragmentEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 156 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 157 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 158 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 159 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 160 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 161 */     builder = builder.m_22268_(Attributes.f_22277_, 0.0D);
/* 162 */     builder = builder.m_22268_(Attributes.f_22278_, 3.0D);
/* 163 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\RockFragmentEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */