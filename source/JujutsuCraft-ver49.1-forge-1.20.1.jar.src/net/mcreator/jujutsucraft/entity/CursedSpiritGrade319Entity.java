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
/*     */ public class CursedSpiritGrade319Entity extends Monster {
/*     */   public CursedSpiritGrade319Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  50 */     this((EntityType<CursedSpiritGrade319Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_319.get(), world);
/*     */   }
/*     */   
/*     */   public CursedSpiritGrade319Entity(EntityType<CursedSpiritGrade319Entity> type, Level world) {
/*  54 */     super(type, world);
/*  55 */     m_274367_(0.6F);
/*  56 */     this.f_21364_ = 15;
/*  57 */     m_21557_(false);
/*  58 */     m_6210_();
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
/*  69 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  72 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  77 */             double x = CursedSpiritGrade319Entity.this.m_20185_();
/*  78 */             double y = CursedSpiritGrade319Entity.this.m_20186_();
/*  79 */             double z = CursedSpiritGrade319Entity.this.m_20189_();
/*  80 */             CursedSpiritGrade319Entity cursedSpiritGrade319Entity = CursedSpiritGrade319Entity.this;
/*  81 */             Level world = CursedSpiritGrade319Entity.this.m_9236_();
/*  82 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade319Entity));
/*     */           }
/*     */         });
/*     */     
/*  86 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  87 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  90 */             double x = CursedSpiritGrade319Entity.this.m_20185_();
/*  91 */             double y = CursedSpiritGrade319Entity.this.m_20186_();
/*  92 */             double z = CursedSpiritGrade319Entity.this.m_20189_();
/*  93 */             CursedSpiritGrade319Entity cursedSpiritGrade319Entity = CursedSpiritGrade319Entity.this;
/*  94 */             Level world = CursedSpiritGrade319Entity.this.m_9236_();
/*  95 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade319Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 100 */             double x = CursedSpiritGrade319Entity.this.m_20185_();
/* 101 */             double y = CursedSpiritGrade319Entity.this.m_20186_();
/* 102 */             double z = CursedSpiritGrade319Entity.this.m_20189_();
/* 103 */             CursedSpiritGrade319Entity cursedSpiritGrade319Entity = CursedSpiritGrade319Entity.this;
/* 104 */             Level world = CursedSpiritGrade319Entity.this.m_9236_();
/* 105 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade319Entity));
/*     */           }
/*     */         });
/* 108 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 111 */             double x = CursedSpiritGrade319Entity.this.m_20185_();
/* 112 */             double y = CursedSpiritGrade319Entity.this.m_20186_();
/* 113 */             double z = CursedSpiritGrade319Entity.this.m_20189_();
/* 114 */             CursedSpiritGrade319Entity cursedSpiritGrade319Entity = CursedSpiritGrade319Entity.this;
/* 115 */             Level world = CursedSpiritGrade319Entity.this.m_9236_();
/* 116 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade319Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 121 */             double x = CursedSpiritGrade319Entity.this.m_20185_();
/* 122 */             double y = CursedSpiritGrade319Entity.this.m_20186_();
/* 123 */             double z = CursedSpiritGrade319Entity.this.m_20189_();
/* 124 */             CursedSpiritGrade319Entity cursedSpiritGrade319Entity = CursedSpiritGrade319Entity.this;
/* 125 */             Level world = CursedSpiritGrade319Entity.this.m_9236_();
/* 126 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade319Entity));
/*     */           }
/*     */         });
/* 129 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/* 130 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 131 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 136 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 141 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 146 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 151 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 152 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/* 153 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 158 */     super.m_6075_();
/* 159 */     AICursedSpirit3Procedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 164 */     return super.m_6972_(pose).m_20388_(2.0F);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 168 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_319.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 177 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 178 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 179 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 180 */     builder = builder.m_22268_(Attributes.f_22284_, 8.0D);
/* 181 */     builder = builder.m_22268_(Attributes.f_22281_, 4.0D);
/* 182 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 183 */     builder = builder.m_22268_(Attributes.f_22278_, 2.0D);
/* 184 */     builder = builder.m_22268_(Attributes.f_22282_, 0.2D);
/* 185 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade319Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */