/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIWoodenSpearProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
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
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.Pose;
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
/*     */ public class WoodenSpear2Entity
/*     */   extends PathfinderMob
/*     */ {
/*  43 */   public static final EntityDataAccessor<Boolean> DATA_stone = SynchedEntityData.m_135353_(WoodenSpear2Entity.class, EntityDataSerializers.f_135035_);
/*     */   
/*     */   public WoodenSpear2Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  46 */     this((EntityType<WoodenSpear2Entity>)JujutsucraftModEntities.WOODEN_SPEAR_2.get(), world);
/*     */   }
/*     */   
/*     */   public WoodenSpear2Entity(EntityType<WoodenSpear2Entity> type, Level world) {
/*  50 */     super(type, world);
/*  51 */     m_274367_(0.6F);
/*  52 */     this.f_21364_ = 0;
/*  53 */     m_21557_(true);
/*  54 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  59 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  64 */     super.m_8097_();
/*  65 */     this.f_19804_.m_135372_(DATA_stone, Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  70 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  75 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  80 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  85 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  90 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  91 */       return false; 
/*  92 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  93 */       return false; 
/*  94 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  95 */       return false; 
/*  96 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  97 */       return false; 
/*  98 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 103 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 104 */     WoodenSpear2OnInitialEntitySpawnProcedure.execute((Entity)this);
/* 105 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 110 */     super.m_7380_(compound);
/* 111 */     compound.m_128379_("Datastone", ((Boolean)this.f_19804_.m_135370_(DATA_stone)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 116 */     super.m_7378_(compound);
/* 117 */     if (compound.m_128441_("Datastone")) {
/* 118 */       this.f_19804_.m_135381_(DATA_stone, Boolean.valueOf(compound.m_128471_("Datastone")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 123 */     super.m_6075_();
/* 124 */     AIWoodenSpearProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 125 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7337_(Entity entity) {
/* 130 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5829_() {
/* 135 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 140 */     WoodenSpear2Entity woodenSpear2Entity = this;
/* 141 */     Level world = m_9236_();
/* 142 */     double x = m_20185_();
/* 143 */     double y = m_20186_();
/* 144 */     double z = m_20189_();
/* 145 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)woodenSpear2Entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 152 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 153 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 154 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 155 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 156 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 157 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 158 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 159 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\WoodenSpear2Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */