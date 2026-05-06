/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.goal.FloatGoal;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.world.entity.ai.goal.MoveBackToVillageGoal;
/*     */ import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class SoccerPlayerEntity extends Monster {
/*     */   public SoccerPlayerEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  34 */     this((EntityType<SoccerPlayerEntity>)JujutsucraftModEntities.SOCCER_PLAYER.get(), world);
/*     */   }
/*     */   
/*     */   public SoccerPlayerEntity(EntityType<SoccerPlayerEntity> type, Level world) {
/*  38 */     super(type, world);
/*  39 */     m_274367_(0.6F);
/*  40 */     this.f_21364_ = 0;
/*  41 */     m_21557_(false);
/*  42 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  47 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  52 */     super.m_8099_();
/*  53 */     m_21573_().m_26575_().m_77355_(true);
/*  54 */     this.f_21345_.m_25352_(1, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.25D));
/*  55 */     this.f_21345_.m_25352_(2, (Goal)new RandomLookAroundGoal((Mob)this));
/*  56 */     this.f_21345_.m_25352_(3, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.5D, true)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  59 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */         });
/*  62 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, JogoHeadEntity.class, false, false));
/*  63 */     this.f_21345_.m_25352_(5, (Goal)new LeapAtTargetGoal((Mob)this, 0.5F));
/*  64 */     this.f_21345_.m_25352_(6, (Goal)new FloatGoal((Mob)this));
/*  65 */     this.f_21345_.m_25352_(7, (Goal)new MoveBackToVillageGoal((PathfinderMob)this, 0.6D, false));
/*  66 */     this.f_21345_.m_25352_(8, (Goal)new OpenDoorGoal((Mob)this, true));
/*  67 */     this.f_21345_.m_25352_(9, (Goal)new OpenDoorGoal((Mob)this, false));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  72 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  77 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public double m_6049_() {
/*  82 */     return -0.35D;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  87 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  92 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/*  99 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 100 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 101 */     builder = builder.m_22268_(Attributes.f_22276_, 20.0D);
/* 102 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 103 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 104 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 105 */     builder = builder.m_22268_(Attributes.f_22282_, 4.0D);
/* 106 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\SoccerPlayerEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */