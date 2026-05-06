/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIRockFragmentProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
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
/*     */ public class Gravestone3Entity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public Gravestone3Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  33 */     this((EntityType<Gravestone3Entity>)JujutsucraftModEntities.GRAVESTONE_3.get(), world);
/*     */   }
/*     */   
/*     */   public Gravestone3Entity(EntityType<Gravestone3Entity> type, Level world) {
/*  37 */     super(type, world);
/*  38 */     m_274367_(0.0F);
/*  39 */     this.f_21364_ = 0;
/*  40 */     m_21557_(false);
/*  41 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  46 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  51 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  57 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  62 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  67 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.stone.break"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  72 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:stone_crash"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  77 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  78 */       return false; 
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
/*     */   public boolean m_5825_() {
/*  98 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 103 */     super.m_6075_();
/* 104 */     AIRockFragmentProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 105 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 110 */     double x = m_20185_();
/* 111 */     double y = m_20186_();
/* 112 */     double z = m_20189_();
/* 113 */     Level world = m_9236_();
/* 114 */     Gravestone3Entity gravestone3Entity = this;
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
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 143 */     Gravestone3Entity gravestone3Entity = this;
/* 144 */     Level world = m_9236_();
/* 145 */     double x = m_20185_();
/* 146 */     double y = m_20186_();
/* 147 */     double z = m_20189_();
/* 148 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)gravestone3Entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 155 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 156 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 157 */     builder = builder.m_22268_(Attributes.f_22276_, 100.0D);
/* 158 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 159 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 160 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 161 */     builder = builder.m_22268_(Attributes.f_22278_, 25.0D);
/* 162 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\Gravestone3Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */