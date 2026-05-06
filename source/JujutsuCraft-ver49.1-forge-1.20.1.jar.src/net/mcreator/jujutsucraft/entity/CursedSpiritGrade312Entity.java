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
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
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
/*     */ public class CursedSpiritGrade312Entity extends Monster {
/*     */   public CursedSpiritGrade312Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  46 */     this((EntityType<CursedSpiritGrade312Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_312.get(), world);
/*     */   }
/*     */   
/*     */   public CursedSpiritGrade312Entity(EntityType<CursedSpiritGrade312Entity> type, Level world) {
/*  50 */     super(type, world);
/*  51 */     m_274367_(0.6F);
/*  52 */     this.f_21364_ = 20;
/*  53 */     m_21557_(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  58 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  63 */     super.m_8099_();
/*  64 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.0D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  67 */             return 0.0D;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  72 */             double x = CursedSpiritGrade312Entity.this.m_20185_();
/*  73 */             double y = CursedSpiritGrade312Entity.this.m_20186_();
/*  74 */             double z = CursedSpiritGrade312Entity.this.m_20189_();
/*  75 */             CursedSpiritGrade312Entity cursedSpiritGrade312Entity = CursedSpiritGrade312Entity.this;
/*  76 */             Level world = CursedSpiritGrade312Entity.this.m_9236_();
/*  77 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade312Entity));
/*     */           }
/*     */         });
/*     */     
/*  81 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  82 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  85 */             double x = CursedSpiritGrade312Entity.this.m_20185_();
/*  86 */             double y = CursedSpiritGrade312Entity.this.m_20186_();
/*  87 */             double z = CursedSpiritGrade312Entity.this.m_20189_();
/*  88 */             CursedSpiritGrade312Entity cursedSpiritGrade312Entity = CursedSpiritGrade312Entity.this;
/*  89 */             Level world = CursedSpiritGrade312Entity.this.m_9236_();
/*  90 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade312Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/*  95 */             double x = CursedSpiritGrade312Entity.this.m_20185_();
/*  96 */             double y = CursedSpiritGrade312Entity.this.m_20186_();
/*  97 */             double z = CursedSpiritGrade312Entity.this.m_20189_();
/*  98 */             CursedSpiritGrade312Entity cursedSpiritGrade312Entity = CursedSpiritGrade312Entity.this;
/*  99 */             Level world = CursedSpiritGrade312Entity.this.m_9236_();
/* 100 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade312Entity));
/*     */           }
/*     */         });
/* 103 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 106 */             double x = CursedSpiritGrade312Entity.this.m_20185_();
/* 107 */             double y = CursedSpiritGrade312Entity.this.m_20186_();
/* 108 */             double z = CursedSpiritGrade312Entity.this.m_20189_();
/* 109 */             CursedSpiritGrade312Entity cursedSpiritGrade312Entity = CursedSpiritGrade312Entity.this;
/* 110 */             Level world = CursedSpiritGrade312Entity.this.m_9236_();
/* 111 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade312Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 116 */             double x = CursedSpiritGrade312Entity.this.m_20185_();
/* 117 */             double y = CursedSpiritGrade312Entity.this.m_20186_();
/* 118 */             double z = CursedSpiritGrade312Entity.this.m_20189_();
/* 119 */             CursedSpiritGrade312Entity cursedSpiritGrade312Entity = CursedSpiritGrade312Entity.this;
/* 120 */             Level world = CursedSpiritGrade312Entity.this.m_9236_();
/* 121 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade312Entity));
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 128 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 133 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 138 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/* 143 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/* 144 */       return false; 
/* 145 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/* 146 */       return false; 
/* 147 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/* 148 */       return false; 
/* 149 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 154 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 155 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/* 156 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 161 */     super.m_6075_();
/* 162 */     AICursedSpirit3Procedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 166 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_312.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 175 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 176 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 177 */     builder = builder.m_22268_(Attributes.f_22276_, 78.0D);
/* 178 */     builder = builder.m_22268_(Attributes.f_22284_, 10.0D);
/* 179 */     builder = builder.m_22268_(Attributes.f_22281_, 10.0D);
/* 180 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 181 */     builder = builder.m_22268_(Attributes.f_22278_, 2.4D);
/* 182 */     builder = builder.m_22268_(Attributes.f_22282_, 1.0D);
/* 183 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade312Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */