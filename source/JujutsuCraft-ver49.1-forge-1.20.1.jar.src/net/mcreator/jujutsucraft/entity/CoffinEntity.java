/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AICoffinProcedure;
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
/*     */ import net.minecraft.world.entity.PathfinderMob;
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
/*     */ public class CoffinEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public CoffinEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  30 */     this((EntityType<CoffinEntity>)JujutsucraftModEntities.COFFIN.get(), world);
/*     */   }
/*     */   
/*     */   public CoffinEntity(EntityType<CoffinEntity> type, Level world) {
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
/*     */   public double m_6048_() {
/*  64 */     return super.m_6048_() + -2.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  69 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.wood.break"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  74 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.zombie.break_wooden_door"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  79 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  80 */       return false; 
/*  81 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  82 */       return false; 
/*  83 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  84 */       return false; 
/*  85 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  86 */       return false; 
/*  87 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/*  88 */       return false; 
/*  89 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/*  90 */       return false; 
/*  91 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  92 */       return false; 
/*  93 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/*  98 */     super.m_6075_();
/*  99 */     AICoffinProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 104 */     double x = m_20185_();
/* 105 */     double y = m_20186_();
/* 106 */     double z = m_20189_();
/* 107 */     Level world = m_9236_();
/* 108 */     CoffinEntity coffinEntity = this;
/* 109 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 114 */     return false;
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
/* 129 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 130 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 131 */     builder = builder.m_22268_(Attributes.f_22276_, 100.0D);
/* 132 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 133 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 134 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 135 */     builder = builder.m_22268_(Attributes.f_22278_, 10.0D);
/* 136 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CoffinEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */