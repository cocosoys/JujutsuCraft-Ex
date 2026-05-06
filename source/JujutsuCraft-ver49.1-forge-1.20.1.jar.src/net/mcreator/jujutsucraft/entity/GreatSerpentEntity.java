/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIGreatSerpentProcedure;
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
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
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
/*     */ public class GreatSerpentEntity
/*     */   extends Monster {
/*     */   public GreatSerpentEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  48 */     this((EntityType<GreatSerpentEntity>)JujutsucraftModEntities.GREAT_SERPENT.get(), world);
/*     */   }
/*     */   
/*     */   public GreatSerpentEntity(EntityType<GreatSerpentEntity> type, Level world) {
/*  52 */     super(type, world);
/*  53 */     m_274367_(0.6F);
/*  54 */     this.f_21364_ = 0;
/*  55 */     m_21557_(false);
/*  56 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  61 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  66 */     super.m_8099_();
/*  67 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.0D, true)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  70 */             return 0.0D;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  75 */             double x = GreatSerpentEntity.this.m_20185_();
/*  76 */             double y = GreatSerpentEntity.this.m_20186_();
/*  77 */             double z = GreatSerpentEntity.this.m_20189_();
/*  78 */             GreatSerpentEntity greatSerpentEntity = GreatSerpentEntity.this;
/*  79 */             Level world = GreatSerpentEntity.this.m_9236_();
/*  80 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)greatSerpentEntity));
/*     */           }
/*     */         });
/*     */     
/*  84 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  85 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  88 */             double x = GreatSerpentEntity.this.m_20185_();
/*  89 */             double y = GreatSerpentEntity.this.m_20186_();
/*  90 */             double z = GreatSerpentEntity.this.m_20189_();
/*  91 */             GreatSerpentEntity greatSerpentEntity = GreatSerpentEntity.this;
/*  92 */             Level world = GreatSerpentEntity.this.m_9236_();
/*  93 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)greatSerpentEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/*  98 */             double x = GreatSerpentEntity.this.m_20185_();
/*  99 */             double y = GreatSerpentEntity.this.m_20186_();
/* 100 */             double z = GreatSerpentEntity.this.m_20189_();
/* 101 */             GreatSerpentEntity greatSerpentEntity = GreatSerpentEntity.this;
/* 102 */             Level world = GreatSerpentEntity.this.m_9236_();
/* 103 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)greatSerpentEntity));
/*     */           }
/*     */         });
/* 106 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 109 */             double x = GreatSerpentEntity.this.m_20185_();
/* 110 */             double y = GreatSerpentEntity.this.m_20186_();
/* 111 */             double z = GreatSerpentEntity.this.m_20189_();
/* 112 */             GreatSerpentEntity greatSerpentEntity = GreatSerpentEntity.this;
/* 113 */             Level world = GreatSerpentEntity.this.m_9236_();
/* 114 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)greatSerpentEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 119 */             double x = GreatSerpentEntity.this.m_20185_();
/* 120 */             double y = GreatSerpentEntity.this.m_20186_();
/* 121 */             double z = GreatSerpentEntity.this.m_20189_();
/* 122 */             GreatSerpentEntity greatSerpentEntity = GreatSerpentEntity.this;
/* 123 */             Level world = GreatSerpentEntity.this.m_9236_();
/* 124 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)greatSerpentEntity));
/*     */           }
/*     */         });
/* 127 */     this.f_21345_.m_25352_(5, (Goal)new RandomLookAroundGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 132 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/* 137 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public double m_6048_() {
/* 142 */     return super.m_6048_() + 1.0D;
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
/*     */   public void m_6667_(DamageSource source) {
/* 157 */     super.m_6667_(source);
/* 158 */     DieTenShadowsTechniqueProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 163 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 164 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 165 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 170 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 171 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 172 */     super.m_6071_(sourceentity, hand);
/* 173 */     double x = m_20185_();
/* 174 */     double y = m_20186_();
/* 175 */     double z = m_20189_();
/* 176 */     GreatSerpentEntity greatSerpentEntity = this;
/* 177 */     Level world = m_9236_();
/*     */     
/* 179 */     TenShadowsTechniqueProcedure.execute((LevelAccessor)world, x, y, z, (Entity)greatSerpentEntity, (Entity)sourceentity);
/* 180 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 185 */     super.m_6075_();
/* 186 */     AIGreatSerpentProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 193 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 194 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 195 */     builder = builder.m_22268_(Attributes.f_22276_, 200.0D);
/* 196 */     builder = builder.m_22268_(Attributes.f_22284_, 6.0D);
/* 197 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 198 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 199 */     builder = builder.m_22268_(Attributes.f_22278_, 4.0D);
/* 200 */     builder = builder.m_22268_(Attributes.f_22282_, 0.5D);
/* 201 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\GreatSerpentEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */