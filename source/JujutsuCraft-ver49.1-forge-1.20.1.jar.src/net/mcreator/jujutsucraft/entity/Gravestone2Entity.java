/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIGravestoneProcedure;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Gravestone2Entity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public Gravestone2Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  29 */     this((EntityType<Gravestone2Entity>)JujutsucraftModEntities.GRAVESTONE_2.get(), world);
/*     */   }
/*     */   
/*     */   public Gravestone2Entity(EntityType<Gravestone2Entity> type, Level world) {
/*  33 */     super(type, world);
/*  34 */     m_274367_(0.6F);
/*  35 */     this.f_21364_ = 0;
/*  36 */     m_21557_(false);
/*  37 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  42 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  47 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  53 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  58 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  63 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  64 */       return false; 
/*  65 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  66 */       return false; 
/*  67 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  68 */       return false; 
/*  69 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  70 */       return false; 
/*  71 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  72 */       return false; 
/*  73 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  74 */       return false; 
/*  75 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  76 */       return false; 
/*  77 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  78 */       return false; 
/*  79 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  80 */       return false; 
/*  81 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/*  82 */       return false; 
/*  83 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/*  84 */       return false; 
/*  85 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/*  86 */       return false; 
/*  87 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  88 */       return false; 
/*  89 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/*  94 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/*  99 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 104 */     super.m_6075_();
/* 105 */     AIGravestoneProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 110 */     double x = m_20185_();
/* 111 */     double y = m_20186_();
/* 112 */     double z = m_20189_();
/* 113 */     Level world = m_9236_();
/* 114 */     Gravestone2Entity gravestone2Entity = this;
/* 115 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 120 */     return false;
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
/* 133 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5829_() {
/* 138 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 145 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 146 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 147 */     builder = builder.m_22268_(Attributes.f_22276_, 10.0D);
/* 148 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 149 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 150 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 151 */     builder = builder.m_22268_(Attributes.f_22278_, 2.0D);
/* 152 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\Gravestone2Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */