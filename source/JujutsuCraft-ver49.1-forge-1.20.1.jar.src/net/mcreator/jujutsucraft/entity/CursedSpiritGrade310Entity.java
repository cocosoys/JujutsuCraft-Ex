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
/*     */ public class CursedSpiritGrade310Entity extends Monster {
/*     */   public CursedSpiritGrade310Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  49 */     this((EntityType<CursedSpiritGrade310Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_310.get(), world);
/*     */   }
/*     */   
/*     */   public CursedSpiritGrade310Entity(EntityType<CursedSpiritGrade310Entity> type, Level world) {
/*  53 */     super(type, world);
/*  54 */     m_274367_(0.6F);
/*  55 */     this.f_21364_ = 15;
/*  56 */     m_21557_(false);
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
/*  67 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  70 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  75 */             double x = CursedSpiritGrade310Entity.this.m_20185_();
/*  76 */             double y = CursedSpiritGrade310Entity.this.m_20186_();
/*  77 */             double z = CursedSpiritGrade310Entity.this.m_20189_();
/*  78 */             CursedSpiritGrade310Entity cursedSpiritGrade310Entity = CursedSpiritGrade310Entity.this;
/*  79 */             Level world = CursedSpiritGrade310Entity.this.m_9236_();
/*  80 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade310Entity));
/*     */           }
/*     */         });
/*     */     
/*  84 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  85 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  88 */             double x = CursedSpiritGrade310Entity.this.m_20185_();
/*  89 */             double y = CursedSpiritGrade310Entity.this.m_20186_();
/*  90 */             double z = CursedSpiritGrade310Entity.this.m_20189_();
/*  91 */             CursedSpiritGrade310Entity cursedSpiritGrade310Entity = CursedSpiritGrade310Entity.this;
/*  92 */             Level world = CursedSpiritGrade310Entity.this.m_9236_();
/*  93 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade310Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/*  98 */             double x = CursedSpiritGrade310Entity.this.m_20185_();
/*  99 */             double y = CursedSpiritGrade310Entity.this.m_20186_();
/* 100 */             double z = CursedSpiritGrade310Entity.this.m_20189_();
/* 101 */             CursedSpiritGrade310Entity cursedSpiritGrade310Entity = CursedSpiritGrade310Entity.this;
/* 102 */             Level world = CursedSpiritGrade310Entity.this.m_9236_();
/* 103 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade310Entity));
/*     */           }
/*     */         });
/* 106 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 109 */             double x = CursedSpiritGrade310Entity.this.m_20185_();
/* 110 */             double y = CursedSpiritGrade310Entity.this.m_20186_();
/* 111 */             double z = CursedSpiritGrade310Entity.this.m_20189_();
/* 112 */             CursedSpiritGrade310Entity cursedSpiritGrade310Entity = CursedSpiritGrade310Entity.this;
/* 113 */             Level world = CursedSpiritGrade310Entity.this.m_9236_();
/* 114 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade310Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 119 */             double x = CursedSpiritGrade310Entity.this.m_20185_();
/* 120 */             double y = CursedSpiritGrade310Entity.this.m_20186_();
/* 121 */             double z = CursedSpiritGrade310Entity.this.m_20189_();
/* 122 */             CursedSpiritGrade310Entity cursedSpiritGrade310Entity = CursedSpiritGrade310Entity.this;
/* 123 */             Level world = CursedSpiritGrade310Entity.this.m_9236_();
/* 124 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade310Entity));
/*     */           }
/*     */         });
/* 127 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/* 128 */     this.f_21345_.m_25352_(6, (Goal)new LeapAtTargetGoal((Mob)this, 0.25F)
/*     */         {
/*     */           public boolean m_8036_() {
/* 131 */             double x = CursedSpiritGrade310Entity.this.m_20185_();
/* 132 */             double y = CursedSpiritGrade310Entity.this.m_20186_();
/* 133 */             double z = CursedSpiritGrade310Entity.this.m_20189_();
/* 134 */             CursedSpiritGrade310Entity cursedSpiritGrade310Entity = CursedSpiritGrade310Entity.this;
/* 135 */             Level world = CursedSpiritGrade310Entity.this.m_9236_();
/* 136 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade310Entity));
/*     */           }
/*     */         });
/* 139 */     this.f_21345_.m_25352_(7, (Goal)new RandomLookAroundGoal((Mob)this));
/* 140 */     this.f_21345_.m_25352_(8, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 145 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 150 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 155 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 160 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 161 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/* 162 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 167 */     super.m_6075_();
/* 168 */     AICursedSpirit3Procedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 172 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_310.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 181 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 182 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 183 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 184 */     builder = builder.m_22268_(Attributes.f_22284_, 8.0D);
/* 185 */     builder = builder.m_22268_(Attributes.f_22281_, 8.0D);
/* 186 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 187 */     builder = builder.m_22268_(Attributes.f_22278_, 1.2D);
/* 188 */     builder = builder.m_22268_(Attributes.f_22282_, 0.8D);
/* 189 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade310Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */