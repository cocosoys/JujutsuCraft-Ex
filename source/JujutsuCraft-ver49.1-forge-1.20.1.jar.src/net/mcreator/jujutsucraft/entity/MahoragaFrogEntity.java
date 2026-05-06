/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIMahoragaDogFrogProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.MahoragaDogOnInitialEntitySpawnProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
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
/*     */ 
/*     */ 
/*     */ public class MahoragaFrogEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public MahoragaFrogEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  40 */     this((EntityType<MahoragaFrogEntity>)JujutsucraftModEntities.MAHORAGA_FROG.get(), world);
/*     */   }
/*     */   
/*     */   public MahoragaFrogEntity(EntityType<MahoragaFrogEntity> type, Level world) {
/*  44 */     super(type, world);
/*  45 */     m_274367_(0.6F);
/*  46 */     this.f_21364_ = 0;
/*  47 */     m_21557_(false);
/*  48 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  53 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  58 */     super.m_8099_();
/*     */   }
/*     */ 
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
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  74 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  79 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  84 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  85 */       return false; 
/*  86 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  87 */       return false; 
/*  88 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  89 */       return false; 
/*  90 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  91 */       return false; 
/*  92 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  93 */       return false; 
/*  94 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  95 */       return false; 
/*  96 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  97 */       return false; 
/*  98 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  99 */       return false; 
/* 100 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/* 101 */       return false; 
/* 102 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/* 103 */       return false; 
/* 104 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/* 105 */       return false; 
/* 106 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/* 107 */       return false; 
/* 108 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 109 */       return false; 
/* 110 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/* 115 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 120 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 125 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 126 */     MahoragaDogOnInitialEntitySpawnProcedure.execute((LevelAccessor)world, m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 127 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 132 */     super.m_6075_();
/* 133 */     AIMahoragaDogFrogProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 138 */     return false;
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
/* 153 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 154 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 155 */     builder = builder.m_22268_(Attributes.f_22276_, 30.0D);
/* 156 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 157 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 158 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 159 */     builder = builder.m_22268_(Attributes.f_22278_, 0.25D);
/* 160 */     builder = builder.m_22268_(Attributes.f_22282_, 0.25D);
/* 161 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\MahoragaFrogEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */