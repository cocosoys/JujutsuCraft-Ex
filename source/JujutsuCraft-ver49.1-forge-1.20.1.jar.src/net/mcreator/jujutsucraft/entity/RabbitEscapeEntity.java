/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIRabbitProcedure;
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
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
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
/*     */ public class RabbitEscapeEntity
/*     */   extends Monster {
/*     */   public RabbitEscapeEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  51 */     this((EntityType<RabbitEscapeEntity>)JujutsucraftModEntities.RABBIT_ESCAPE.get(), world);
/*     */   }
/*     */   
/*     */   public RabbitEscapeEntity(EntityType<RabbitEscapeEntity> type, Level world) {
/*  55 */     super(type, world);
/*  56 */     m_274367_(0.6F);
/*  57 */     this.f_21364_ = 0;
/*  58 */     m_21557_(false);
/*  59 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  64 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  69 */     super.m_8099_();
/*  70 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.4D, true)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  73 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  78 */             double x = RabbitEscapeEntity.this.m_20185_();
/*  79 */             double y = RabbitEscapeEntity.this.m_20186_();
/*  80 */             double z = RabbitEscapeEntity.this.m_20189_();
/*  81 */             RabbitEscapeEntity rabbitEscapeEntity = RabbitEscapeEntity.this;
/*  82 */             Level world = RabbitEscapeEntity.this.m_9236_();
/*  83 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)rabbitEscapeEntity));
/*     */           }
/*     */         });
/*     */     
/*  87 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  88 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  91 */             double x = RabbitEscapeEntity.this.m_20185_();
/*  92 */             double y = RabbitEscapeEntity.this.m_20186_();
/*  93 */             double z = RabbitEscapeEntity.this.m_20189_();
/*  94 */             RabbitEscapeEntity rabbitEscapeEntity = RabbitEscapeEntity.this;
/*  95 */             Level world = RabbitEscapeEntity.this.m_9236_();
/*  96 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)rabbitEscapeEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 101 */             double x = RabbitEscapeEntity.this.m_20185_();
/* 102 */             double y = RabbitEscapeEntity.this.m_20186_();
/* 103 */             double z = RabbitEscapeEntity.this.m_20189_();
/* 104 */             RabbitEscapeEntity rabbitEscapeEntity = RabbitEscapeEntity.this;
/* 105 */             Level world = RabbitEscapeEntity.this.m_9236_();
/* 106 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)rabbitEscapeEntity));
/*     */           }
/*     */         });
/* 109 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 112 */             double x = RabbitEscapeEntity.this.m_20185_();
/* 113 */             double y = RabbitEscapeEntity.this.m_20186_();
/* 114 */             double z = RabbitEscapeEntity.this.m_20189_();
/* 115 */             RabbitEscapeEntity rabbitEscapeEntity = RabbitEscapeEntity.this;
/* 116 */             Level world = RabbitEscapeEntity.this.m_9236_();
/* 117 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)rabbitEscapeEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 122 */             double x = RabbitEscapeEntity.this.m_20185_();
/* 123 */             double y = RabbitEscapeEntity.this.m_20186_();
/* 124 */             double z = RabbitEscapeEntity.this.m_20189_();
/* 125 */             RabbitEscapeEntity rabbitEscapeEntity = RabbitEscapeEntity.this;
/* 126 */             Level world = RabbitEscapeEntity.this.m_9236_();
/* 127 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)rabbitEscapeEntity));
/*     */           }
/*     */         });
/* 130 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 0.8D));
/* 131 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 132 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 137 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/* 142 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 147 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 152 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/* 157 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/* 158 */       return false; 
/* 159 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6667_(DamageSource source) {
/* 164 */     super.m_6667_(source);
/* 165 */     DieTenShadowsTechniqueProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 170 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 171 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 172 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 177 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 178 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 179 */     super.m_6071_(sourceentity, hand);
/* 180 */     double x = m_20185_();
/* 181 */     double y = m_20186_();
/* 182 */     double z = m_20189_();
/* 183 */     RabbitEscapeEntity rabbitEscapeEntity = this;
/* 184 */     Level world = m_9236_();
/*     */     
/* 186 */     TenShadowsTechniqueProcedure.execute((LevelAccessor)world, x, y, z, (Entity)rabbitEscapeEntity, (Entity)sourceentity);
/* 187 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 192 */     super.m_6075_();
/* 193 */     AIRabbitProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 200 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 201 */     builder = builder.m_22268_(Attributes.f_22279_, 0.35D);
/* 202 */     builder = builder.m_22268_(Attributes.f_22276_, 8.0D);
/* 203 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 204 */     builder = builder.m_22268_(Attributes.f_22281_, 2.0D);
/* 205 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 206 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\RabbitEscapeEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */