/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AICursedSpirit3Procedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagCursedSpritProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SpawnLevel1Procedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.SpawnPlacements;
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
/*     */ import net.minecraft.world.level.levelgen.Heightmap;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class CursedSpiritGrade321Entity extends Monster {
/*     */   public CursedSpiritGrade321Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  48 */     this((EntityType<CursedSpiritGrade321Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_321.get(), world);
/*     */   }
/*     */   
/*     */   public CursedSpiritGrade321Entity(EntityType<CursedSpiritGrade321Entity> type, Level world) {
/*  52 */     super(type, world);
/*  53 */     m_274367_(0.6F);
/*  54 */     this.f_21364_ = 15;
/*  55 */     m_21557_(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  60 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  65 */     super.m_8099_();
/*  66 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  69 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  74 */             double x = CursedSpiritGrade321Entity.this.m_20185_();
/*  75 */             double y = CursedSpiritGrade321Entity.this.m_20186_();
/*  76 */             double z = CursedSpiritGrade321Entity.this.m_20189_();
/*  77 */             CursedSpiritGrade321Entity cursedSpiritGrade321Entity = CursedSpiritGrade321Entity.this;
/*  78 */             Level world = CursedSpiritGrade321Entity.this.m_9236_();
/*  79 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade321Entity));
/*     */           }
/*     */         });
/*     */     
/*  83 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  84 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  87 */             double x = CursedSpiritGrade321Entity.this.m_20185_();
/*  88 */             double y = CursedSpiritGrade321Entity.this.m_20186_();
/*  89 */             double z = CursedSpiritGrade321Entity.this.m_20189_();
/*  90 */             CursedSpiritGrade321Entity cursedSpiritGrade321Entity = CursedSpiritGrade321Entity.this;
/*  91 */             Level world = CursedSpiritGrade321Entity.this.m_9236_();
/*  92 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade321Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/*  97 */             double x = CursedSpiritGrade321Entity.this.m_20185_();
/*  98 */             double y = CursedSpiritGrade321Entity.this.m_20186_();
/*  99 */             double z = CursedSpiritGrade321Entity.this.m_20189_();
/* 100 */             CursedSpiritGrade321Entity cursedSpiritGrade321Entity = CursedSpiritGrade321Entity.this;
/* 101 */             Level world = CursedSpiritGrade321Entity.this.m_9236_();
/* 102 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade321Entity));
/*     */           }
/*     */         });
/* 105 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 108 */             double x = CursedSpiritGrade321Entity.this.m_20185_();
/* 109 */             double y = CursedSpiritGrade321Entity.this.m_20186_();
/* 110 */             double z = CursedSpiritGrade321Entity.this.m_20189_();
/* 111 */             CursedSpiritGrade321Entity cursedSpiritGrade321Entity = CursedSpiritGrade321Entity.this;
/* 112 */             Level world = CursedSpiritGrade321Entity.this.m_9236_();
/* 113 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade321Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 118 */             double x = CursedSpiritGrade321Entity.this.m_20185_();
/* 119 */             double y = CursedSpiritGrade321Entity.this.m_20186_();
/* 120 */             double z = CursedSpiritGrade321Entity.this.m_20189_();
/* 121 */             CursedSpiritGrade321Entity cursedSpiritGrade321Entity = CursedSpiritGrade321Entity.this;
/* 122 */             Level world = CursedSpiritGrade321Entity.this.m_9236_();
/* 123 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade321Entity));
/*     */           }
/*     */         });
/* 126 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/* 127 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 128 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 133 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 138 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 143 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 148 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 149 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/* 150 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 155 */     super.m_6075_();
/* 156 */     AICursedSpirit3Procedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 160 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_321.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 169 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 170 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 171 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 172 */     builder = builder.m_22268_(Attributes.f_22284_, 8.0D);
/* 173 */     builder = builder.m_22268_(Attributes.f_22281_, 4.0D);
/* 174 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 175 */     builder = builder.m_22268_(Attributes.f_22278_, 2.0D);
/* 176 */     builder = builder.m_22268_(Attributes.f_22282_, 0.2D);
/* 177 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade321Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */