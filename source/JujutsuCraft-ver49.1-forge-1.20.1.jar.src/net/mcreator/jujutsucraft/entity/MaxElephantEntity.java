/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIMaxElephantProcedure;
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
/*     */ public class MaxElephantEntity
/*     */   extends Monster {
/*     */   public MaxElephantEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  50 */     this((EntityType<MaxElephantEntity>)JujutsucraftModEntities.MAX_ELEPHANT.get(), world);
/*     */   }
/*     */   
/*     */   public MaxElephantEntity(EntityType<MaxElephantEntity> type, Level world) {
/*  54 */     super(type, world);
/*  55 */     m_274367_(0.6F);
/*  56 */     this.f_21364_ = 0;
/*  57 */     m_21557_(false);
/*  58 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  63 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  68 */     super.m_8099_();
/*  69 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.0D, true)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  72 */             return 0.0D;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  77 */             double x = MaxElephantEntity.this.m_20185_();
/*  78 */             double y = MaxElephantEntity.this.m_20186_();
/*  79 */             double z = MaxElephantEntity.this.m_20189_();
/*  80 */             MaxElephantEntity maxElephantEntity = MaxElephantEntity.this;
/*  81 */             Level world = MaxElephantEntity.this.m_9236_();
/*  82 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)maxElephantEntity));
/*     */           }
/*     */         });
/*     */     
/*  86 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  87 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  90 */             double x = MaxElephantEntity.this.m_20185_();
/*  91 */             double y = MaxElephantEntity.this.m_20186_();
/*  92 */             double z = MaxElephantEntity.this.m_20189_();
/*  93 */             MaxElephantEntity maxElephantEntity = MaxElephantEntity.this;
/*  94 */             Level world = MaxElephantEntity.this.m_9236_();
/*  95 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)maxElephantEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 100 */             double x = MaxElephantEntity.this.m_20185_();
/* 101 */             double y = MaxElephantEntity.this.m_20186_();
/* 102 */             double z = MaxElephantEntity.this.m_20189_();
/* 103 */             MaxElephantEntity maxElephantEntity = MaxElephantEntity.this;
/* 104 */             Level world = MaxElephantEntity.this.m_9236_();
/* 105 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)maxElephantEntity));
/*     */           }
/*     */         });
/* 108 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 111 */             double x = MaxElephantEntity.this.m_20185_();
/* 112 */             double y = MaxElephantEntity.this.m_20186_();
/* 113 */             double z = MaxElephantEntity.this.m_20189_();
/* 114 */             MaxElephantEntity maxElephantEntity = MaxElephantEntity.this;
/* 115 */             Level world = MaxElephantEntity.this.m_9236_();
/* 116 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)maxElephantEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 121 */             double x = MaxElephantEntity.this.m_20185_();
/* 122 */             double y = MaxElephantEntity.this.m_20186_();
/* 123 */             double z = MaxElephantEntity.this.m_20189_();
/* 124 */             MaxElephantEntity maxElephantEntity = MaxElephantEntity.this;
/* 125 */             Level world = MaxElephantEntity.this.m_9236_();
/* 126 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)maxElephantEntity));
/*     */           }
/*     */         });
/* 129 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 0.8D));
/* 130 */     this.f_21345_.m_25352_(6, (Goal)new FloatGoal((Mob)this));
/* 131 */     this.f_21345_.m_25352_(7, (Goal)new RandomLookAroundGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 136 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/* 141 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 146 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 151 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6667_(DamageSource source) {
/* 156 */     super.m_6667_(source);
/* 157 */     DieTenShadowsTechniqueProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 162 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 163 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 164 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 169 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 170 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 171 */     super.m_6071_(sourceentity, hand);
/* 172 */     double x = m_20185_();
/* 173 */     double y = m_20186_();
/* 174 */     double z = m_20189_();
/* 175 */     MaxElephantEntity maxElephantEntity = this;
/* 176 */     Level world = m_9236_();
/*     */     
/* 178 */     TenShadowsTechniqueProcedure.execute((LevelAccessor)world, x, y, z, (Entity)maxElephantEntity, (Entity)sourceentity);
/* 179 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 184 */     super.m_6075_();
/* 185 */     AIMaxElephantProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 192 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 193 */     builder = builder.m_22268_(Attributes.f_22279_, 0.16D);
/* 194 */     builder = builder.m_22268_(Attributes.f_22276_, 300.0D);
/* 195 */     builder = builder.m_22268_(Attributes.f_22284_, 12.0D);
/* 196 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 197 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 198 */     builder = builder.m_22268_(Attributes.f_22278_, 6.0D);
/* 199 */     builder = builder.m_22268_(Attributes.f_22282_, 0.5D);
/* 200 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\MaxElephantEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */