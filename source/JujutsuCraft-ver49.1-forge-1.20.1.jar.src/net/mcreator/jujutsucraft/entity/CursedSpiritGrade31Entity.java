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
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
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
/*     */ public class CursedSpiritGrade31Entity extends Monster {
/*  50 */   public static final EntityDataAccessor<Boolean> DATA_cursed_spirit = SynchedEntityData.m_135353_(CursedSpiritGrade31Entity.class, EntityDataSerializers.f_135035_);
/*     */   
/*     */   public CursedSpiritGrade31Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  53 */     this((EntityType<CursedSpiritGrade31Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_31.get(), world);
/*     */   }
/*     */   
/*     */   public CursedSpiritGrade31Entity(EntityType<CursedSpiritGrade31Entity> type, Level world) {
/*  57 */     super(type, world);
/*  58 */     m_274367_(0.6F);
/*  59 */     this.f_21364_ = 10;
/*  60 */     m_21557_(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  65 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  70 */     super.m_8097_();
/*  71 */     this.f_19804_.m_135372_(DATA_cursed_spirit, Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  76 */     super.m_8099_();
/*  77 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  80 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  85 */             double x = CursedSpiritGrade31Entity.this.m_20185_();
/*  86 */             double y = CursedSpiritGrade31Entity.this.m_20186_();
/*  87 */             double z = CursedSpiritGrade31Entity.this.m_20189_();
/*  88 */             CursedSpiritGrade31Entity cursedSpiritGrade31Entity = CursedSpiritGrade31Entity.this;
/*  89 */             Level world = CursedSpiritGrade31Entity.this.m_9236_();
/*  90 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade31Entity));
/*     */           }
/*     */         });
/*     */     
/*  94 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  95 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  98 */             double x = CursedSpiritGrade31Entity.this.m_20185_();
/*  99 */             double y = CursedSpiritGrade31Entity.this.m_20186_();
/* 100 */             double z = CursedSpiritGrade31Entity.this.m_20189_();
/* 101 */             CursedSpiritGrade31Entity cursedSpiritGrade31Entity = CursedSpiritGrade31Entity.this;
/* 102 */             Level world = CursedSpiritGrade31Entity.this.m_9236_();
/* 103 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade31Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 108 */             double x = CursedSpiritGrade31Entity.this.m_20185_();
/* 109 */             double y = CursedSpiritGrade31Entity.this.m_20186_();
/* 110 */             double z = CursedSpiritGrade31Entity.this.m_20189_();
/* 111 */             CursedSpiritGrade31Entity cursedSpiritGrade31Entity = CursedSpiritGrade31Entity.this;
/* 112 */             Level world = CursedSpiritGrade31Entity.this.m_9236_();
/* 113 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade31Entity));
/*     */           }
/*     */         });
/* 116 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 119 */             double x = CursedSpiritGrade31Entity.this.m_20185_();
/* 120 */             double y = CursedSpiritGrade31Entity.this.m_20186_();
/* 121 */             double z = CursedSpiritGrade31Entity.this.m_20189_();
/* 122 */             CursedSpiritGrade31Entity cursedSpiritGrade31Entity = CursedSpiritGrade31Entity.this;
/* 123 */             Level world = CursedSpiritGrade31Entity.this.m_9236_();
/* 124 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade31Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 129 */             double x = CursedSpiritGrade31Entity.this.m_20185_();
/* 130 */             double y = CursedSpiritGrade31Entity.this.m_20186_();
/* 131 */             double z = CursedSpiritGrade31Entity.this.m_20189_();
/* 132 */             CursedSpiritGrade31Entity cursedSpiritGrade31Entity = CursedSpiritGrade31Entity.this;
/* 133 */             Level world = CursedSpiritGrade31Entity.this.m_9236_();
/* 134 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade31Entity));
/*     */           }
/*     */         });
/* 137 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/* 138 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 139 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 144 */     return MobType.f_21640_;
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
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 159 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 160 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/* 161 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 166 */     super.m_7380_(compound);
/* 167 */     compound.m_128379_("Datacursed_spirit", ((Boolean)this.f_19804_.m_135370_(DATA_cursed_spirit)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 172 */     super.m_7378_(compound);
/* 173 */     if (compound.m_128441_("Datacursed_spirit")) {
/* 174 */       this.f_19804_.m_135381_(DATA_cursed_spirit, Boolean.valueOf(compound.m_128471_("Datacursed_spirit")));
/*     */     }
/*     */   }
/*     */   
/*     */   public void m_6075_() {
/* 179 */     super.m_6075_();
/* 180 */     AICursedSpirit3Procedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 184 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_31.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 193 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 194 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 195 */     builder = builder.m_22268_(Attributes.f_22276_, 30.0D);
/* 196 */     builder = builder.m_22268_(Attributes.f_22284_, 2.0D);
/* 197 */     builder = builder.m_22268_(Attributes.f_22281_, 6.0D);
/* 198 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 199 */     builder = builder.m_22268_(Attributes.f_22282_, 0.2D);
/* 200 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade31Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */