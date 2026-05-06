/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIFlameTigerProcedure;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FlameTigerEntity
/*     */   extends Monster
/*     */ {
/*     */   public FlameTigerEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  30 */     this((EntityType<FlameTigerEntity>)JujutsucraftModEntities.FLAME_TIGER.get(), world);
/*     */   }
/*     */   
/*     */   public FlameTigerEntity(EntityType<FlameTigerEntity> type, Level world) {
/*  34 */     super(type, world);
/*  35 */     m_274367_(0.6F);
/*  36 */     this.f_21364_ = 0;
/*  37 */     m_21557_(false);
/*  38 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  43 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  48 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  54 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  59 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  64 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  69 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  74 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  75 */       return false; 
/*  76 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  77 */       return false; 
/*  78 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  79 */       return false; 
/*  80 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  81 */       return false; 
/*  82 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  83 */       return false; 
/*  84 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  85 */       return false; 
/*  86 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/*  87 */       return false; 
/*  88 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/*  89 */       return false; 
/*  90 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  91 */       return false; 
/*  92 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/*  97 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 102 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 107 */     super.m_6075_();
/* 108 */     AIFlameTigerProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 113 */     double x = m_20185_();
/* 114 */     double y = m_20186_();
/* 115 */     double z = m_20189_();
/* 116 */     Level world = m_9236_();
/* 117 */     FlameTigerEntity flameTigerEntity = this;
/* 118 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 123 */     return false;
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
/* 138 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 139 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 140 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 141 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 142 */     builder = builder.m_22268_(Attributes.f_22281_, 3.0D);
/* 143 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 144 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 145 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\FlameTigerEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */