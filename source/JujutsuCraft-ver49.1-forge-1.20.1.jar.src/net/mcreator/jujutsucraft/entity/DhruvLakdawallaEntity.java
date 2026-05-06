/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIDhruvrakdawalaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SpawnLevel4Procedure;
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
/*     */ import net.minecraft.world.entity.ai.goal.MoveBackToVillageGoal;
/*     */ import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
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
/*     */ public class DhruvLakdawallaEntity extends Monster {
/*     */   public DhruvLakdawallaEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  50 */     this((EntityType<DhruvLakdawallaEntity>)JujutsucraftModEntities.DHRUV_LAKDAWALLA.get(), world);
/*     */   }
/*     */   
/*     */   public DhruvLakdawallaEntity(EntityType<DhruvLakdawallaEntity> type, Level world) {
/*  54 */     super(type, world);
/*  55 */     m_274367_(0.6F);
/*  56 */     this.f_21364_ = 5;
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
/*  68 */     m_21573_().m_26575_().m_77355_(true);
/*  69 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 0.0D, true)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  72 */             return 0.0D;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  77 */             double x = DhruvLakdawallaEntity.this.m_20185_();
/*  78 */             double y = DhruvLakdawallaEntity.this.m_20186_();
/*  79 */             double z = DhruvLakdawallaEntity.this.m_20189_();
/*  80 */             DhruvLakdawallaEntity dhruvLakdawallaEntity = DhruvLakdawallaEntity.this;
/*  81 */             Level world = DhruvLakdawallaEntity.this.m_9236_();
/*  82 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)dhruvLakdawallaEntity));
/*     */           }
/*     */         });
/*     */     
/*  86 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  87 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  90 */             double x = DhruvLakdawallaEntity.this.m_20185_();
/*  91 */             double y = DhruvLakdawallaEntity.this.m_20186_();
/*  92 */             double z = DhruvLakdawallaEntity.this.m_20189_();
/*  93 */             DhruvLakdawallaEntity dhruvLakdawallaEntity = DhruvLakdawallaEntity.this;
/*  94 */             Level world = DhruvLakdawallaEntity.this.m_9236_();
/*  95 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)dhruvLakdawallaEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 100 */             double x = DhruvLakdawallaEntity.this.m_20185_();
/* 101 */             double y = DhruvLakdawallaEntity.this.m_20186_();
/* 102 */             double z = DhruvLakdawallaEntity.this.m_20189_();
/* 103 */             DhruvLakdawallaEntity dhruvLakdawallaEntity = DhruvLakdawallaEntity.this;
/* 104 */             Level world = DhruvLakdawallaEntity.this.m_9236_();
/* 105 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)dhruvLakdawallaEntity));
/*     */           }
/*     */         });
/* 108 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 111 */             double x = DhruvLakdawallaEntity.this.m_20185_();
/* 112 */             double y = DhruvLakdawallaEntity.this.m_20186_();
/* 113 */             double z = DhruvLakdawallaEntity.this.m_20189_();
/* 114 */             DhruvLakdawallaEntity dhruvLakdawallaEntity = DhruvLakdawallaEntity.this;
/* 115 */             Level world = DhruvLakdawallaEntity.this.m_9236_();
/* 116 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)dhruvLakdawallaEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 121 */             double x = DhruvLakdawallaEntity.this.m_20185_();
/* 122 */             double y = DhruvLakdawallaEntity.this.m_20186_();
/* 123 */             double z = DhruvLakdawallaEntity.this.m_20189_();
/* 124 */             DhruvLakdawallaEntity dhruvLakdawallaEntity = DhruvLakdawallaEntity.this;
/* 125 */             Level world = DhruvLakdawallaEntity.this.m_9236_();
/* 126 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)dhruvLakdawallaEntity));
/*     */           }
/*     */         });
/* 129 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/* 130 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 131 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/* 132 */     this.f_21345_.m_25352_(8, (Goal)new MoveBackToVillageGoal((PathfinderMob)this, 0.6D, false));
/* 133 */     this.f_21345_.m_25352_(9, (Goal)new OpenDoorGoal((Mob)this, true));
/* 134 */     this.f_21345_.m_25352_(10, (Goal)new OpenDoorGoal((Mob)this, false));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 139 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 144 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 149 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 154 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 155 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 156 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 161 */     super.m_6075_();
/* 162 */     AIDhruvrakdawalaProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 166 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.DHRUV_LAKDAWALLA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel4Procedure.execute((LevelAccessor)world);
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 175 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 176 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 177 */     builder = builder.m_22268_(Attributes.f_22276_, 50.0D);
/* 178 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 179 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 180 */     builder = builder.m_22268_(Attributes.f_22277_, 32.0D);
/* 181 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\DhruvLakdawallaEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */