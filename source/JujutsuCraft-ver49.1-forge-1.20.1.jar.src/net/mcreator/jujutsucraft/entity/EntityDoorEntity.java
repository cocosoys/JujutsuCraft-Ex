/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIDoorProcedure;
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
/*     */ public class EntityDoorEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public EntityDoorEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  30 */     this((EntityType<EntityDoorEntity>)JujutsucraftModEntities.ENTITY_DOOR.get(), world);
/*     */   }
/*     */   
/*     */   public EntityDoorEntity(EntityType<EntityDoorEntity> type, Level world) {
/*  34 */     super(type, world);
/*  35 */     m_274367_(0.6F);
/*  36 */     this.f_21364_ = 0;
/*  37 */     m_21557_(true);
/*  38 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  43 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  48 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  53 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public double m_6048_() {
/*  58 */     return super.m_6048_() + -2.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  63 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.wood.break"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  68 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.zombie.break_wooden_door"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  73 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  74 */       return false; 
/*  75 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  76 */       return false; 
/*  77 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  78 */       return false; 
/*  79 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  80 */       return false; 
/*  81 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/*  82 */       return false; 
/*  83 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/*  84 */       return false; 
/*  85 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  86 */       return false; 
/*  87 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/*  92 */     super.m_6075_();
/*  93 */     AIDoorProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/*  98 */     double x = m_20185_();
/*  99 */     double y = m_20186_();
/* 100 */     double z = m_20189_();
/* 101 */     Level world = m_9236_();
/* 102 */     EntityDoorEntity entityDoorEntity = this;
/* 103 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 108 */     return false;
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
/*     */   public boolean m_7337_(Entity entity) {
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5829_() {
/* 126 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 133 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 134 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 135 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 136 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 137 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 138 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 139 */     builder = builder.m_22268_(Attributes.f_22278_, 10.0D);
/* 140 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityDoorEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */