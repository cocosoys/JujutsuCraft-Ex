/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIDivinDogProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.DieTenShadowsTechniqueProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.TenShadowsTechniqueProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResult;
/*     */ import net.minecraft.world.damagesource.DamageSource;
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
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class DivineDogWhiteEntity
/*     */   extends Monster {
/*     */   public DivineDogWhiteEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  52 */     this((EntityType<DivineDogWhiteEntity>)JujutsucraftModEntities.DIVINE_DOG_WHITE.get(), world);
/*     */   }
/*     */   
/*     */   public DivineDogWhiteEntity(EntityType<DivineDogWhiteEntity> type, Level world) {
/*  56 */     super(type, world);
/*  57 */     m_274367_(0.6F);
/*  58 */     this.f_21364_ = 0;
/*  59 */     m_21557_(false);
/*  60 */     m_21530_();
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
/*  72 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.3D, true)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  75 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  80 */             double x = DivineDogWhiteEntity.this.m_20185_();
/*  81 */             double y = DivineDogWhiteEntity.this.m_20186_();
/*  82 */             double z = DivineDogWhiteEntity.this.m_20189_();
/*  83 */             DivineDogWhiteEntity divineDogWhiteEntity = DivineDogWhiteEntity.this;
/*  84 */             Level world = DivineDogWhiteEntity.this.m_9236_();
/*  85 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)divineDogWhiteEntity));
/*     */           }
/*     */         });
/*     */     
/*  89 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  90 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  93 */             double x = DivineDogWhiteEntity.this.m_20185_();
/*  94 */             double y = DivineDogWhiteEntity.this.m_20186_();
/*  95 */             double z = DivineDogWhiteEntity.this.m_20189_();
/*  96 */             DivineDogWhiteEntity divineDogWhiteEntity = DivineDogWhiteEntity.this;
/*  97 */             Level world = DivineDogWhiteEntity.this.m_9236_();
/*  98 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)divineDogWhiteEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 103 */             double x = DivineDogWhiteEntity.this.m_20185_();
/* 104 */             double y = DivineDogWhiteEntity.this.m_20186_();
/* 105 */             double z = DivineDogWhiteEntity.this.m_20189_();
/* 106 */             DivineDogWhiteEntity divineDogWhiteEntity = DivineDogWhiteEntity.this;
/* 107 */             Level world = DivineDogWhiteEntity.this.m_9236_();
/* 108 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)divineDogWhiteEntity));
/*     */           }
/*     */         });
/* 111 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 114 */             double x = DivineDogWhiteEntity.this.m_20185_();
/* 115 */             double y = DivineDogWhiteEntity.this.m_20186_();
/* 116 */             double z = DivineDogWhiteEntity.this.m_20189_();
/* 117 */             DivineDogWhiteEntity divineDogWhiteEntity = DivineDogWhiteEntity.this;
/* 118 */             Level world = DivineDogWhiteEntity.this.m_9236_();
/* 119 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)divineDogWhiteEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 124 */             double x = DivineDogWhiteEntity.this.m_20185_();
/* 125 */             double y = DivineDogWhiteEntity.this.m_20186_();
/* 126 */             double z = DivineDogWhiteEntity.this.m_20189_();
/* 127 */             DivineDogWhiteEntity divineDogWhiteEntity = DivineDogWhiteEntity.this;
/* 128 */             Level world = DivineDogWhiteEntity.this.m_9236_();
/* 129 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)divineDogWhiteEntity));
/*     */           }
/*     */         });
/* 132 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 0.8D));
/* 133 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 134 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 139 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/* 144 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 149 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 154 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6667_(DamageSource source) {
/* 159 */     super.m_6667_(source);
/* 160 */     DieTenShadowsTechniqueProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 165 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 166 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 167 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 172 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 173 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 174 */     super.m_6071_(sourceentity, hand);
/* 175 */     double x = m_20185_();
/* 176 */     double y = m_20186_();
/* 177 */     double z = m_20189_();
/* 178 */     DivineDogWhiteEntity divineDogWhiteEntity = this;
/* 179 */     Level world = m_9236_();
/*     */     
/* 181 */     TenShadowsTechniqueProcedure.execute((LevelAccessor)world, x, y, z, (Entity)divineDogWhiteEntity, (Entity)sourceentity);
/* 182 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 187 */     super.m_6075_();
/* 188 */     AIDivinDogProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 193 */     return super.m_6972_(pose).m_20388_(1.2F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 200 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 201 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 202 */     builder = builder.m_22268_(Attributes.f_22276_, 60.0D);
/* 203 */     builder = builder.m_22268_(Attributes.f_22284_, 4.0D);
/* 204 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 205 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 206 */     builder = builder.m_22268_(Attributes.f_22278_, 0.25D);
/* 207 */     builder = builder.m_22268_(Attributes.f_22282_, 0.5D);
/* 208 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\DivineDogWhiteEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */