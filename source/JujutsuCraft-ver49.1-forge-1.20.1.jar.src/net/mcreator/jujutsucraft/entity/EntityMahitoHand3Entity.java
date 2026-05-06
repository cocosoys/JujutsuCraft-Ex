/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import java.util.UUID;
/*     */ import java.util.function.BiFunction;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIMahitoHand3Procedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.server.level.ServerLevel;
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
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityMahitoHand3Entity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public EntityMahitoHand3Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  38 */     this((EntityType<EntityMahitoHand3Entity>)JujutsucraftModEntities.ENTITY_MAHITO_HAND_3.get(), world);
/*     */   }
/*     */   
/*     */   public EntityMahitoHand3Entity(EntityType<EntityMahitoHand3Entity> type, Level world) {
/*  42 */     super(type, world);
/*  43 */     m_274367_(0.6F);
/*  44 */     this.f_21364_ = 0;
/*  45 */     m_21557_(true);
/*  46 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  51 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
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
/*  66 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  67 */       return false; 
/*  68 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8119_() {
/*  73 */     super.m_8119_();
/*  74 */     Level world = m_9236_();
/*  75 */     Entity owner = null;
/*  76 */     if (!getPersistentData().m_128461_("OWNER_UUID").isEmpty())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  88 */       owner = (new BiFunction<LevelAccessor, String, Entity>() { public Entity apply(LevelAccessor levelAccessor, String uuid) { if (levelAccessor instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)levelAccessor; try { return serverLevel.m_8791_(UUID.fromString(uuid)); } catch (Exception exception) {} }  return null; } }).apply((LevelAccessor)world, getPersistentData().m_128461_("OWNER_UUID"));
/*     */     }
/*  90 */     if (owner != null) {
/*  91 */       Vec3 ownerPos = owner.m_20182_();
/*  92 */       Vec3 targetPos = new Vec3(ownerPos.f_82479_, ownerPos.f_82480_ + 0.25D, ownerPos.f_82481_);
/*  93 */       m_146884_(targetPos);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/*  99 */     super.m_6075_();
/* 100 */     AIMahitoHand3Procedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 101 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 106 */     double x = m_20185_();
/* 107 */     double y = m_20186_();
/* 108 */     double z = m_20189_();
/* 109 */     Level world = m_9236_();
/* 110 */     EntityMahitoHand3Entity entityMahitoHand3Entity = this;
/* 111 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 116 */     return false;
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
/* 129 */     EntityMahitoHand3Entity entityMahitoHand3Entity = this;
/* 130 */     Level world = m_9236_();
/* 131 */     double x = m_20185_();
/* 132 */     double y = m_20186_();
/* 133 */     double z = m_20189_();
/* 134 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)entityMahitoHand3Entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 141 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 142 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 143 */     builder = builder.m_22268_(Attributes.f_22276_, 80.0D);
/* 144 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 145 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 146 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 147 */     builder = builder.m_22268_(Attributes.f_22278_, 2.0D);
/* 148 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityMahitoHand3Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */