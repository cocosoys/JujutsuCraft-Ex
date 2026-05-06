/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.procedures.AIKechizuProcedure;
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
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.level.levelgen.Heightmap;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class KechizuEntity extends Monster {
/*     */   public KechizuEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  52 */     this((EntityType<KechizuEntity>)JujutsucraftModEntities.KECHIZU.get(), world);
/*     */   }
/*     */   
/*     */   public KechizuEntity(EntityType<KechizuEntity> type, Level world) {
/*  56 */     super(type, world);
/*  57 */     m_274367_(0.6F);
/*  58 */     this.f_21364_ = 30;
/*  59 */     m_21557_(false);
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
/*  70 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.0D, true)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  73 */             return 0.0D;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  78 */             double x = KechizuEntity.this.m_20185_();
/*  79 */             double y = KechizuEntity.this.m_20186_();
/*  80 */             double z = KechizuEntity.this.m_20189_();
/*  81 */             KechizuEntity kechizuEntity = KechizuEntity.this;
/*  82 */             Level world = KechizuEntity.this.m_9236_();
/*  83 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)kechizuEntity));
/*     */           }
/*     */         });
/*     */     
/*  87 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  88 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  91 */             double x = KechizuEntity.this.m_20185_();
/*  92 */             double y = KechizuEntity.this.m_20186_();
/*  93 */             double z = KechizuEntity.this.m_20189_();
/*  94 */             KechizuEntity kechizuEntity = KechizuEntity.this;
/*  95 */             Level world = KechizuEntity.this.m_9236_();
/*  96 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)kechizuEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 101 */             double x = KechizuEntity.this.m_20185_();
/* 102 */             double y = KechizuEntity.this.m_20186_();
/* 103 */             double z = KechizuEntity.this.m_20189_();
/* 104 */             KechizuEntity kechizuEntity = KechizuEntity.this;
/* 105 */             Level world = KechizuEntity.this.m_9236_();
/* 106 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)kechizuEntity));
/*     */           }
/*     */         });
/* 109 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 112 */             double x = KechizuEntity.this.m_20185_();
/* 113 */             double y = KechizuEntity.this.m_20186_();
/* 114 */             double z = KechizuEntity.this.m_20189_();
/* 115 */             KechizuEntity kechizuEntity = KechizuEntity.this;
/* 116 */             Level world = KechizuEntity.this.m_9236_();
/* 117 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)kechizuEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 122 */             double x = KechizuEntity.this.m_20185_();
/* 123 */             double y = KechizuEntity.this.m_20186_();
/* 124 */             double z = KechizuEntity.this.m_20189_();
/* 125 */             KechizuEntity kechizuEntity = KechizuEntity.this;
/* 126 */             Level world = KechizuEntity.this.m_9236_();
/* 127 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)kechizuEntity));
/*     */           }
/*     */         });
/* 130 */     this.f_21345_.m_25352_(5, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/* 131 */     this.f_21345_.m_25352_(6, (Goal)new RandomLookAroundGoal((Mob)this));
/* 132 */     this.f_21345_.m_25352_(7, (Goal)new FloatGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 137 */     return MobType.f_21640_;
/*     */   }
/*     */   
/*     */   protected void m_7472_(DamageSource source, int looting, boolean recentlyHitIn) {
/* 141 */     super.m_7472_(source, looting, recentlyHitIn);
/* 142 */     m_19983_(new ItemStack((ItemLike)JujutsucraftModItems.DEATH_PAINTING.get()));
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
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/* 157 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/* 158 */       return false; 
/* 159 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 164 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 165 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 166 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 171 */     super.m_6075_();
/* 172 */     AIKechizuProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 176 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.KECHIZU.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel4Procedure.execute((LevelAccessor)world);
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 185 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 186 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 187 */     builder = builder.m_22268_(Attributes.f_22276_, 100.0D);
/* 188 */     builder = builder.m_22268_(Attributes.f_22284_, 8.0D);
/* 189 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 190 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 191 */     builder = builder.m_22268_(Attributes.f_22278_, 0.5D);
/* 192 */     builder = builder.m_22268_(Attributes.f_22282_, 2.0D);
/* 193 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\KechizuEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */