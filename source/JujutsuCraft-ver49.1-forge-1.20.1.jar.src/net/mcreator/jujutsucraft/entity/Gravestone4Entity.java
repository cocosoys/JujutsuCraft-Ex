/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIGravestoneProcedure;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Gravestone4Entity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public Gravestone4Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  31 */     this((EntityType<Gravestone4Entity>)JujutsucraftModEntities.GRAVESTONE_4.get(), world);
/*     */   }
/*     */   
/*     */   public Gravestone4Entity(EntityType<Gravestone4Entity> type, Level world) {
/*  35 */     super(type, world);
/*  36 */     m_274367_(0.6F);
/*  37 */     this.f_21364_ = 0;
/*  38 */     m_21557_(false);
/*  39 */     m_21530_();
/*  40 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  45 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  50 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  56 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  61 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  66 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  67 */       return false; 
/*  68 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  69 */       return false; 
/*  70 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  71 */       return false; 
/*  72 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  73 */       return false; 
/*  74 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  75 */       return false; 
/*  76 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  77 */       return false; 
/*  78 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  79 */       return false; 
/*  80 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  81 */       return false; 
/*  82 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  83 */       return false; 
/*  84 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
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
/* 108 */     AIGravestoneProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 113 */     double x = m_20185_();
/* 114 */     double y = m_20186_();
/* 115 */     double z = m_20189_();
/* 116 */     Level world = m_9236_();
/* 117 */     Gravestone4Entity gravestone4Entity = this;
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
/*     */   
/*     */   protected void m_6138_() {}
/*     */ 
/*     */   
/*     */   public boolean m_7337_(Entity entity) {
/* 136 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5829_() {
/* 141 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 146 */     return super.m_6972_(pose).m_20388_(3.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 153 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 154 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 155 */     builder = builder.m_22268_(Attributes.f_22276_, 10.0D);
/* 156 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 157 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 158 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 159 */     builder = builder.m_22268_(Attributes.f_22278_, 2.0D);
/* 160 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\Gravestone4Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */