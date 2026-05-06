/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AISeaSerpentProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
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
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class BathynomusGiganteusEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public BathynomusGiganteusEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  50 */     this((EntityType<BathynomusGiganteusEntity>)JujutsucraftModEntities.BATHYNOMUS_GIGANTEUS.get(), world);
/*     */   }
/*     */   
/*     */   public BathynomusGiganteusEntity(EntityType<BathynomusGiganteusEntity> type, Level world) {
/*  54 */     super(type, world);
/*  55 */     m_274367_(0.6F);
/*  56 */     this.f_21364_ = 0;
/*  57 */     m_21557_(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  62 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  67 */     super.m_8099_();
/*  68 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal(this, 1.2D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  71 */             return 0.0D;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  76 */             double x = BathynomusGiganteusEntity.this.m_20185_();
/*  77 */             double y = BathynomusGiganteusEntity.this.m_20186_();
/*  78 */             double z = BathynomusGiganteusEntity.this.m_20189_();
/*  79 */             BathynomusGiganteusEntity bathynomusGiganteusEntity = BathynomusGiganteusEntity.this;
/*  80 */             Level world = BathynomusGiganteusEntity.this.m_9236_();
/*  81 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)bathynomusGiganteusEntity));
/*     */           }
/*     */         });
/*     */     
/*  85 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal(this, new Class[0]));
/*  86 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  89 */             double x = BathynomusGiganteusEntity.this.m_20185_();
/*  90 */             double y = BathynomusGiganteusEntity.this.m_20186_();
/*  91 */             double z = BathynomusGiganteusEntity.this.m_20189_();
/*  92 */             BathynomusGiganteusEntity bathynomusGiganteusEntity = BathynomusGiganteusEntity.this;
/*  93 */             Level world = BathynomusGiganteusEntity.this.m_9236_();
/*  94 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)bathynomusGiganteusEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/*  99 */             double x = BathynomusGiganteusEntity.this.m_20185_();
/* 100 */             double y = BathynomusGiganteusEntity.this.m_20186_();
/* 101 */             double z = BathynomusGiganteusEntity.this.m_20189_();
/* 102 */             BathynomusGiganteusEntity bathynomusGiganteusEntity = BathynomusGiganteusEntity.this;
/* 103 */             Level world = BathynomusGiganteusEntity.this.m_9236_();
/* 104 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)bathynomusGiganteusEntity));
/*     */           }
/*     */         });
/* 107 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 110 */             double x = BathynomusGiganteusEntity.this.m_20185_();
/* 111 */             double y = BathynomusGiganteusEntity.this.m_20186_();
/* 112 */             double z = BathynomusGiganteusEntity.this.m_20189_();
/* 113 */             BathynomusGiganteusEntity bathynomusGiganteusEntity = BathynomusGiganteusEntity.this;
/* 114 */             Level world = BathynomusGiganteusEntity.this.m_9236_();
/* 115 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)bathynomusGiganteusEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 120 */             double x = BathynomusGiganteusEntity.this.m_20185_();
/* 121 */             double y = BathynomusGiganteusEntity.this.m_20186_();
/* 122 */             double z = BathynomusGiganteusEntity.this.m_20189_();
/* 123 */             BathynomusGiganteusEntity bathynomusGiganteusEntity = BathynomusGiganteusEntity.this;
/* 124 */             Level world = BathynomusGiganteusEntity.this.m_9236_();
/* 125 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)bathynomusGiganteusEntity));
/*     */           }
/*     */         });
/* 128 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal(this, 1.0D));
/* 129 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 130 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 135 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 140 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 145 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/* 150 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/* 151 */       return false; 
/* 152 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 157 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 158 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 159 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 164 */     super.m_6075_();
/* 165 */     AISeaSerpentProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 166 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6063_() {
/* 171 */     double x = m_20185_();
/* 172 */     double y = m_20186_();
/* 173 */     double z = m_20189_();
/* 174 */     Level world = m_9236_();
/* 175 */     BathynomusGiganteusEntity bathynomusGiganteusEntity = this;
/* 176 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 181 */     BathynomusGiganteusEntity bathynomusGiganteusEntity = this;
/* 182 */     Level world = m_9236_();
/* 183 */     double x = m_20185_();
/* 184 */     double y = m_20186_();
/* 185 */     double z = m_20189_();
/* 186 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)bathynomusGiganteusEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 193 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 194 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 195 */     builder = builder.m_22268_(Attributes.f_22276_, 100.0D);
/* 196 */     builder = builder.m_22268_(Attributes.f_22284_, 25.0D);
/* 197 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 198 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 199 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 200 */     builder = builder.m_22268_(Attributes.f_22282_, 1.0D);
/* 201 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\BathynomusGiganteusEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */