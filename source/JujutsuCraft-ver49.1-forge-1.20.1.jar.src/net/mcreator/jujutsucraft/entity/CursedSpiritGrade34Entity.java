/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AICursedSpirit3Procedure;
/*     */ import net.mcreator.jujutsucraft.procedures.CursedSpiritGrade34PlayerCollidesWithThisEntityProcedure;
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
/*     */ import net.minecraft.world.damagesource.DamageTypes;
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
/*     */ public class CursedSpiritGrade34Entity extends Monster {
/*     */   public CursedSpiritGrade34Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  50 */     this((EntityType<CursedSpiritGrade34Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_34.get(), world);
/*     */   }
/*     */   
/*     */   public CursedSpiritGrade34Entity(EntityType<CursedSpiritGrade34Entity> type, Level world) {
/*  54 */     super(type, world);
/*  55 */     m_274367_(0.6F);
/*  56 */     this.f_21364_ = 10;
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
/*  68 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  71 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  76 */             double x = CursedSpiritGrade34Entity.this.m_20185_();
/*  77 */             double y = CursedSpiritGrade34Entity.this.m_20186_();
/*  78 */             double z = CursedSpiritGrade34Entity.this.m_20189_();
/*  79 */             CursedSpiritGrade34Entity cursedSpiritGrade34Entity = CursedSpiritGrade34Entity.this;
/*  80 */             Level world = CursedSpiritGrade34Entity.this.m_9236_();
/*  81 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade34Entity));
/*     */           }
/*     */         });
/*     */     
/*  85 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  86 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  89 */             double x = CursedSpiritGrade34Entity.this.m_20185_();
/*  90 */             double y = CursedSpiritGrade34Entity.this.m_20186_();
/*  91 */             double z = CursedSpiritGrade34Entity.this.m_20189_();
/*  92 */             CursedSpiritGrade34Entity cursedSpiritGrade34Entity = CursedSpiritGrade34Entity.this;
/*  93 */             Level world = CursedSpiritGrade34Entity.this.m_9236_();
/*  94 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade34Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/*  99 */             double x = CursedSpiritGrade34Entity.this.m_20185_();
/* 100 */             double y = CursedSpiritGrade34Entity.this.m_20186_();
/* 101 */             double z = CursedSpiritGrade34Entity.this.m_20189_();
/* 102 */             CursedSpiritGrade34Entity cursedSpiritGrade34Entity = CursedSpiritGrade34Entity.this;
/* 103 */             Level world = CursedSpiritGrade34Entity.this.m_9236_();
/* 104 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade34Entity));
/*     */           }
/*     */         });
/* 107 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 110 */             double x = CursedSpiritGrade34Entity.this.m_20185_();
/* 111 */             double y = CursedSpiritGrade34Entity.this.m_20186_();
/* 112 */             double z = CursedSpiritGrade34Entity.this.m_20189_();
/* 113 */             CursedSpiritGrade34Entity cursedSpiritGrade34Entity = CursedSpiritGrade34Entity.this;
/* 114 */             Level world = CursedSpiritGrade34Entity.this.m_9236_();
/* 115 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade34Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 120 */             double x = CursedSpiritGrade34Entity.this.m_20185_();
/* 121 */             double y = CursedSpiritGrade34Entity.this.m_20186_();
/* 122 */             double z = CursedSpiritGrade34Entity.this.m_20189_();
/* 123 */             CursedSpiritGrade34Entity cursedSpiritGrade34Entity = CursedSpiritGrade34Entity.this;
/* 124 */             Level world = CursedSpiritGrade34Entity.this.m_9236_();
/* 125 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade34Entity));
/*     */           }
/*     */         });
/* 128 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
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
/* 150 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/* 151 */       return false; 
/* 152 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 157 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 158 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/* 159 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 164 */     super.m_6075_();
/* 165 */     AICursedSpirit3Procedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6123_(Player sourceentity) {
/* 170 */     super.m_6123_(sourceentity);
/* 171 */     CursedSpiritGrade34PlayerCollidesWithThisEntityProcedure.execute((Entity)this);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 175 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_34.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 184 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 185 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 186 */     builder = builder.m_22268_(Attributes.f_22276_, 30.0D);
/* 187 */     builder = builder.m_22268_(Attributes.f_22284_, 3.0D);
/* 188 */     builder = builder.m_22268_(Attributes.f_22281_, 6.0D);
/* 189 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 190 */     builder = builder.m_22268_(Attributes.f_22278_, 0.2D);
/* 191 */     builder = builder.m_22268_(Attributes.f_22282_, 0.2D);
/* 192 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade34Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */