/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIWombProfusionProcedure;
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
/*     */ public class EntityWombProfusionEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public EntityWombProfusionEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  31 */     this((EntityType<EntityWombProfusionEntity>)JujutsucraftModEntities.ENTITY_WOMB_PROFUSION.get(), world);
/*     */   }
/*     */   
/*     */   public EntityWombProfusionEntity(EntityType<EntityWombProfusionEntity> type, Level world) {
/*  35 */     super(type, world);
/*  36 */     m_274367_(0.6F);
/*  37 */     this.f_21364_ = 0;
/*  38 */     m_21557_(true);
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
/*     */   public MobType m_6336_() {
/*  50 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  55 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  60 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  61 */       return false; 
/*  62 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  63 */       return false; 
/*  64 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  65 */       return false; 
/*  66 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  67 */       return false; 
/*  68 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  69 */       return false; 
/*  70 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  71 */       return false; 
/*  72 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  73 */       return false; 
/*  74 */     if (damagesource.m_276093_(DamageTypes.f_268450_))
/*  75 */       return false; 
/*  76 */     if (damagesource.m_276093_(DamageTypes.f_268565_) || damagesource.m_276093_(DamageTypes.f_268448_))
/*  77 */       return false; 
/*  78 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/*  79 */       return false; 
/*  80 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/*  81 */       return false; 
/*  82 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/*  83 */       return false; 
/*  84 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  85 */       return false; 
/*  86 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6128_() {
/*  91 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 101 */     super.m_6075_();
/* 102 */     AIWombProfusionProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 107 */     return false;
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
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 120 */     return super.m_6972_(pose).m_20388_(2.25F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 127 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 128 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 129 */     builder = builder.m_22268_(Attributes.f_22276_, 200.0D);
/* 130 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 131 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 132 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 133 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 134 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityWombProfusionEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */