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
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.Pose;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.SpawnPlacements;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.goal.FloatGoal;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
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
/*     */ public class CursedSpiritGrade318Entity extends Monster {
/*     */   public CursedSpiritGrade318Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  51 */     this((EntityType<CursedSpiritGrade318Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_318.get(), world);
/*     */   }
/*     */   
/*     */   public CursedSpiritGrade318Entity(EntityType<CursedSpiritGrade318Entity> type, Level world) {
/*  55 */     super(type, world);
/*  56 */     m_274367_(0.6F);
/*  57 */     this.f_21364_ = 15;
/*  58 */     m_21557_(false);
/*  59 */     m_6210_();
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
/*  70 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  73 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  78 */             double x = CursedSpiritGrade318Entity.this.m_20185_();
/*  79 */             double y = CursedSpiritGrade318Entity.this.m_20186_();
/*  80 */             double z = CursedSpiritGrade318Entity.this.m_20189_();
/*  81 */             CursedSpiritGrade318Entity cursedSpiritGrade318Entity = CursedSpiritGrade318Entity.this;
/*  82 */             Level world = CursedSpiritGrade318Entity.this.m_9236_();
/*  83 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade318Entity));
/*     */           }
/*     */         });
/*     */     
/*  87 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  88 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  91 */             double x = CursedSpiritGrade318Entity.this.m_20185_();
/*  92 */             double y = CursedSpiritGrade318Entity.this.m_20186_();
/*  93 */             double z = CursedSpiritGrade318Entity.this.m_20189_();
/*  94 */             CursedSpiritGrade318Entity cursedSpiritGrade318Entity = CursedSpiritGrade318Entity.this;
/*  95 */             Level world = CursedSpiritGrade318Entity.this.m_9236_();
/*  96 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade318Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 101 */             double x = CursedSpiritGrade318Entity.this.m_20185_();
/* 102 */             double y = CursedSpiritGrade318Entity.this.m_20186_();
/* 103 */             double z = CursedSpiritGrade318Entity.this.m_20189_();
/* 104 */             CursedSpiritGrade318Entity cursedSpiritGrade318Entity = CursedSpiritGrade318Entity.this;
/* 105 */             Level world = CursedSpiritGrade318Entity.this.m_9236_();
/* 106 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade318Entity));
/*     */           }
/*     */         });
/* 109 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 112 */             double x = CursedSpiritGrade318Entity.this.m_20185_();
/* 113 */             double y = CursedSpiritGrade318Entity.this.m_20186_();
/* 114 */             double z = CursedSpiritGrade318Entity.this.m_20189_();
/* 115 */             CursedSpiritGrade318Entity cursedSpiritGrade318Entity = CursedSpiritGrade318Entity.this;
/* 116 */             Level world = CursedSpiritGrade318Entity.this.m_9236_();
/* 117 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade318Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 122 */             double x = CursedSpiritGrade318Entity.this.m_20185_();
/* 123 */             double y = CursedSpiritGrade318Entity.this.m_20186_();
/* 124 */             double z = CursedSpiritGrade318Entity.this.m_20189_();
/* 125 */             CursedSpiritGrade318Entity cursedSpiritGrade318Entity = CursedSpiritGrade318Entity.this;
/* 126 */             Level world = CursedSpiritGrade318Entity.this.m_9236_();
/* 127 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade318Entity));
/*     */           }
/*     */         });
/* 130 */     this.f_21345_.m_25352_(5, (Goal)new LeapAtTargetGoal((Mob)this, 0.5F)
/*     */         {
/*     */           public boolean m_8036_() {
/* 133 */             double x = CursedSpiritGrade318Entity.this.m_20185_();
/* 134 */             double y = CursedSpiritGrade318Entity.this.m_20186_();
/* 135 */             double z = CursedSpiritGrade318Entity.this.m_20189_();
/* 136 */             CursedSpiritGrade318Entity cursedSpiritGrade318Entity = CursedSpiritGrade318Entity.this;
/* 137 */             Level world = CursedSpiritGrade318Entity.this.m_9236_();
/* 138 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade318Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 143 */             double x = CursedSpiritGrade318Entity.this.m_20185_();
/* 144 */             double y = CursedSpiritGrade318Entity.this.m_20186_();
/* 145 */             double z = CursedSpiritGrade318Entity.this.m_20189_();
/* 146 */             CursedSpiritGrade318Entity cursedSpiritGrade318Entity = CursedSpiritGrade318Entity.this;
/* 147 */             Level world = CursedSpiritGrade318Entity.this.m_9236_();
/* 148 */             return (super.m_8045_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade318Entity));
/*     */           }
/*     */         });
/* 151 */     this.f_21345_.m_25352_(6, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/* 152 */     this.f_21345_.m_25352_(7, (Goal)new RandomLookAroundGoal((Mob)this));
/* 153 */     this.f_21345_.m_25352_(8, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 158 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 163 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 168 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 173 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 174 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/* 175 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 180 */     super.m_6075_();
/* 181 */     AICursedSpirit3Procedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 186 */     return super.m_6972_(pose).m_20388_(0.4F);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 190 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_318.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 199 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 200 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 201 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 202 */     builder = builder.m_22268_(Attributes.f_22284_, 8.0D);
/* 203 */     builder = builder.m_22268_(Attributes.f_22281_, 4.0D);
/* 204 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 205 */     builder = builder.m_22268_(Attributes.f_22278_, 2.0D);
/* 206 */     builder = builder.m_22268_(Attributes.f_22282_, 0.2D);
/* 207 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade318Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */