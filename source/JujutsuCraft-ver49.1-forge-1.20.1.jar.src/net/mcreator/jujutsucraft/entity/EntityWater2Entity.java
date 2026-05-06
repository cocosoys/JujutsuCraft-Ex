/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIWater2Procedure;
/*     */ import net.minecraft.core.BlockPos;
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
/*     */ import net.minecraft.world.entity.ai.goal.FloatGoal;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityWater2Entity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public EntityWater2Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  37 */     this((EntityType<EntityWater2Entity>)JujutsucraftModEntities.ENTITY_WATER_2.get(), world);
/*     */   }
/*     */   
/*     */   public EntityWater2Entity(EntityType<EntityWater2Entity> type, Level world) {
/*  41 */     super(type, world);
/*  42 */     m_274367_(0.6F);
/*  43 */     this.f_21364_ = 0;
/*  44 */     m_21557_(false);
/*  45 */     m_21530_();
/*  46 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  51 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  56 */     super.m_8099_();
/*  57 */     this.f_21345_.m_25352_(1, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  62 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  67 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7355_(BlockPos pos, BlockState blockIn) {
/*  72 */     m_5496_((SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.swim")), 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  77 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  82 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.splash"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  87 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  88 */       return false; 
/*  89 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.AbstractArrow)
/*  90 */       return false; 
/*  91 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.player.Player)
/*  92 */       return false; 
/*  93 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  94 */       return false; 
/*  95 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  96 */       return false; 
/*  97 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  98 */       return false; 
/*  99 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/* 100 */       return false; 
/* 101 */     if (damagesource.m_276093_(DamageTypes.f_268714_))
/* 102 */       return false; 
/* 103 */     if (damagesource.m_276093_(DamageTypes.f_268526_))
/* 104 */       return false; 
/* 105 */     if (damagesource.m_276093_(DamageTypes.f_268482_))
/* 106 */       return false; 
/* 107 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/* 108 */       return false; 
/* 109 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/* 114 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 119 */     super.m_6075_();
/* 120 */     AIWater2Procedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6094_() {
/* 125 */     return false;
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
/* 138 */     return super.m_6972_(pose).m_20388_(5.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 145 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 146 */     builder = builder.m_22268_(Attributes.f_22279_, 0.35D);
/* 147 */     builder = builder.m_22268_(Attributes.f_22276_, 100.0D);
/* 148 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 149 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 150 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 151 */     builder = builder.m_22268_(Attributes.f_22278_, 1.0D);
/* 152 */     builder = builder.m_22268_(Attributes.f_22282_, 1.0D);
/* 153 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\EntityWater2Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */