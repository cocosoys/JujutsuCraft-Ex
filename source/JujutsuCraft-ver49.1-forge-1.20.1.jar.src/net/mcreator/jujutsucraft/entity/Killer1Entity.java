/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIKillerProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.Pose;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.goal.FloatGoal;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.world.entity.ai.goal.MoveBackToVillageGoal;
/*     */ import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Items;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class Killer1Entity extends Monster {
/*     */   public Killer1Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  52 */     this((EntityType<Killer1Entity>)JujutsucraftModEntities.KILLER_1.get(), world);
/*     */   }
/*     */   
/*     */   public Killer1Entity(EntityType<Killer1Entity> type, Level world) {
/*  56 */     super(type, world);
/*  57 */     m_274367_(1.0F);
/*  58 */     this.f_21364_ = 0;
/*  59 */     m_21557_(false);
/*  60 */     m_8061_(EquipmentSlot.MAINHAND, new ItemStack((ItemLike)Items.f_42428_));
/*  61 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  66 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  71 */     super.m_8099_();
/*  72 */     m_21573_().m_26575_().m_77355_(true);
/*  73 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  76 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  81 */             double x = Killer1Entity.this.m_20185_();
/*  82 */             double y = Killer1Entity.this.m_20186_();
/*  83 */             double z = Killer1Entity.this.m_20189_();
/*  84 */             Killer1Entity killer1Entity = Killer1Entity.this;
/*  85 */             Level world = Killer1Entity.this.m_9236_();
/*  86 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)killer1Entity));
/*     */           }
/*     */         });
/*     */     
/*  90 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  91 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  94 */             double x = Killer1Entity.this.m_20185_();
/*  95 */             double y = Killer1Entity.this.m_20186_();
/*  96 */             double z = Killer1Entity.this.m_20189_();
/*  97 */             Killer1Entity killer1Entity = Killer1Entity.this;
/*  98 */             Level world = Killer1Entity.this.m_9236_();
/*  99 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)killer1Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 104 */             double x = Killer1Entity.this.m_20185_();
/* 105 */             double y = Killer1Entity.this.m_20186_();
/* 106 */             double z = Killer1Entity.this.m_20189_();
/* 107 */             Killer1Entity killer1Entity = Killer1Entity.this;
/* 108 */             Level world = Killer1Entity.this.m_9236_();
/* 109 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)killer1Entity));
/*     */           }
/*     */         });
/* 112 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 115 */             double x = Killer1Entity.this.m_20185_();
/* 116 */             double y = Killer1Entity.this.m_20186_();
/* 117 */             double z = Killer1Entity.this.m_20189_();
/* 118 */             Killer1Entity killer1Entity = Killer1Entity.this;
/* 119 */             Level world = Killer1Entity.this.m_9236_();
/* 120 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)killer1Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 125 */             double x = Killer1Entity.this.m_20185_();
/* 126 */             double y = Killer1Entity.this.m_20186_();
/* 127 */             double z = Killer1Entity.this.m_20189_();
/* 128 */             Killer1Entity killer1Entity = Killer1Entity.this;
/* 129 */             Level world = Killer1Entity.this.m_9236_();
/* 130 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)killer1Entity));
/*     */           }
/*     */         });
/* 133 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/* 134 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 135 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/* 136 */     this.f_21345_.m_25352_(8, (Goal)new MoveBackToVillageGoal((PathfinderMob)this, 0.6D, false));
/* 137 */     this.f_21345_.m_25352_(9, (Goal)new OpenDoorGoal((Mob)this, true));
/* 138 */     this.f_21345_.m_25352_(10, (Goal)new OpenDoorGoal((Mob)this, false));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 143 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public double m_6049_() {
/* 148 */     return -0.35D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double m_6048_() {
/* 153 */     return super.m_6048_() + -1.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 158 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 163 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 168 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 169 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 170 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 175 */     super.m_6075_();
/* 176 */     AIKillerProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 181 */     return super.m_6972_(pose).m_20388_(1.5F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 188 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 189 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 190 */     builder = builder.m_22268_(Attributes.f_22276_, 40.0D);
/* 191 */     builder = builder.m_22268_(Attributes.f_22284_, 1.0D);
/* 192 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 193 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 194 */     builder = builder.m_22268_(Attributes.f_22278_, 1.0D);
/* 195 */     builder = builder.m_22268_(Attributes.f_22282_, 0.5D);
/* 196 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\Killer1Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */