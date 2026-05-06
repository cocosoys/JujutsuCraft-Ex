/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagCursedSpritCurseUsersProcedure;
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
/*     */ public class OgamiEntity extends Monster {
/*     */   public OgamiEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  49 */     this((EntityType<OgamiEntity>)JujutsucraftModEntities.OGAMI.get(), world);
/*     */   }
/*     */   
/*     */   public OgamiEntity(EntityType<OgamiEntity> type, Level world) {
/*  53 */     super(type, world);
/*  54 */     m_274367_(0.6F);
/*  55 */     this.f_21364_ = 5;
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
/*  67 */     m_21573_().m_26575_().m_77355_(true);
/*  68 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.0D, true)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  71 */             return 0.0D;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  76 */             double x = OgamiEntity.this.m_20185_();
/*  77 */             double y = OgamiEntity.this.m_20186_();
/*  78 */             double z = OgamiEntity.this.m_20189_();
/*  79 */             OgamiEntity ogamiEntity = OgamiEntity.this;
/*  80 */             Level world = OgamiEntity.this.m_9236_();
/*  81 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)ogamiEntity));
/*     */           }
/*     */         });
/*     */     
/*  85 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  86 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  89 */             double x = OgamiEntity.this.m_20185_();
/*  90 */             double y = OgamiEntity.this.m_20186_();
/*  91 */             double z = OgamiEntity.this.m_20189_();
/*  92 */             OgamiEntity ogamiEntity = OgamiEntity.this;
/*  93 */             Level world = OgamiEntity.this.m_9236_();
/*  94 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)ogamiEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/*  99 */             double x = OgamiEntity.this.m_20185_();
/* 100 */             double y = OgamiEntity.this.m_20186_();
/* 101 */             double z = OgamiEntity.this.m_20189_();
/* 102 */             OgamiEntity ogamiEntity = OgamiEntity.this;
/* 103 */             Level world = OgamiEntity.this.m_9236_();
/* 104 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)ogamiEntity));
/*     */           }
/*     */         });
/* 107 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 110 */             double x = OgamiEntity.this.m_20185_();
/* 111 */             double y = OgamiEntity.this.m_20186_();
/* 112 */             double z = OgamiEntity.this.m_20189_();
/* 113 */             OgamiEntity ogamiEntity = OgamiEntity.this;
/* 114 */             Level world = OgamiEntity.this.m_9236_();
/* 115 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)ogamiEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 120 */             double x = OgamiEntity.this.m_20185_();
/* 121 */             double y = OgamiEntity.this.m_20186_();
/* 122 */             double z = OgamiEntity.this.m_20189_();
/* 123 */             OgamiEntity ogamiEntity = OgamiEntity.this;
/* 124 */             Level world = OgamiEntity.this.m_9236_();
/* 125 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)ogamiEntity));
/*     */           }
/*     */         });
/* 128 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/* 129 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 130 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/* 131 */     this.f_21345_.m_25352_(8, (Goal)new MoveBackToVillageGoal((PathfinderMob)this, 0.6D, false));
/* 132 */     this.f_21345_.m_25352_(9, (Goal)new OpenDoorGoal((Mob)this, true));
/* 133 */     this.f_21345_.m_25352_(10, (Goal)new OpenDoorGoal((Mob)this, false));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 138 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 143 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 148 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 153 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 154 */     SetTagCursedSpritCurseUsersProcedure.execute((LevelAccessor)world, (Entity)this);
/* 155 */     return retval;
/*     */   }
/*     */   
/*     */   public static void init() {
/* 159 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.OGAMI.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 168 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 169 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 170 */     builder = builder.m_22268_(Attributes.f_22276_, 26.0D);
/* 171 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 172 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 173 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 174 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\OgamiEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */