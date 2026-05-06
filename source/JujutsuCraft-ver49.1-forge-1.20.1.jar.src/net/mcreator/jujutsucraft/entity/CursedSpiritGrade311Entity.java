/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AICursedSpirit3FishProcedure;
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
/*     */ import net.minecraft.world.entity.ai.control.FlyingMoveControl;
/*     */ import net.minecraft.world.entity.ai.control.MoveControl;
/*     */ import net.minecraft.world.entity.ai.goal.FollowMobGoal;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
/*     */ import net.minecraft.world.entity.ai.navigation.PathNavigation;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraft.world.level.levelgen.Heightmap;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class CursedSpiritGrade311Entity
/*     */   extends Monster
/*     */ {
/*     */   public CursedSpiritGrade311Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  57 */     this((EntityType<CursedSpiritGrade311Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_311.get(), world);
/*     */   }
/*     */   
/*     */   public CursedSpiritGrade311Entity(EntityType<CursedSpiritGrade311Entity> type, Level world) {
/*  61 */     super(type, world);
/*  62 */     m_274367_(0.6F);
/*  63 */     this.f_21364_ = 15;
/*  64 */     m_21557_(false);
/*  65 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  70 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  75 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  80 */     super.m_8099_();
/*  81 */     this.f_21345_.m_25352_(1, new Goal()
/*     */         {
/*     */ 
/*     */           
/*     */           public boolean m_8036_()
/*     */           {
/*  87 */             if (CursedSpiritGrade311Entity.this.m_5448_() != null && !CursedSpiritGrade311Entity.this.m_21566_().m_24995_()) {
/*  88 */               double x = CursedSpiritGrade311Entity.this.m_20185_();
/*  89 */               double y = CursedSpiritGrade311Entity.this.m_20186_();
/*  90 */               double z = CursedSpiritGrade311Entity.this.m_20189_();
/*  91 */               CursedSpiritGrade311Entity cursedSpiritGrade311Entity = CursedSpiritGrade311Entity.this;
/*  92 */               Level world = CursedSpiritGrade311Entity.this.m_9236_();
/*  93 */               return LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade311Entity);
/*     */             } 
/*  95 */             return false;
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 101 */             return (CursedSpiritGrade311Entity.this.m_21566_().m_24995_() && CursedSpiritGrade311Entity.this.m_5448_() != null && CursedSpiritGrade311Entity.this.m_5448_().m_6084_());
/*     */           }
/*     */ 
/*     */           
/*     */           public void m_8056_() {
/* 106 */             LivingEntity livingentity = CursedSpiritGrade311Entity.this.m_5448_();
/* 107 */             Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 108 */             CursedSpiritGrade311Entity.this.f_21342_.m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 2.0D);
/*     */           }
/*     */ 
/*     */           
/*     */           public void m_8037_() {
/* 113 */             LivingEntity livingentity = CursedSpiritGrade311Entity.this.m_5448_();
/* 114 */             if (CursedSpiritGrade311Entity.this.m_20191_().m_82381_(livingentity.m_20191_())) {
/* 115 */               CursedSpiritGrade311Entity.this.m_7327_((Entity)livingentity);
/*     */             } else {
/* 117 */               double d0 = CursedSpiritGrade311Entity.this.m_20280_((Entity)livingentity);
/* 118 */               if (d0 < 32.0D) {
/* 119 */                 Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 120 */                 CursedSpiritGrade311Entity.this.f_21342_.m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 2.0D);
/*     */               } 
/*     */             } 
/*     */           }
/*     */         });
/* 125 */     this.f_21345_.m_25352_(2, (Goal)new MeleeAttackGoal((PathfinderMob)this, 2.0D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/* 128 */             return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/* 133 */             double x = CursedSpiritGrade311Entity.this.m_20185_();
/* 134 */             double y = CursedSpiritGrade311Entity.this.m_20186_();
/* 135 */             double z = CursedSpiritGrade311Entity.this.m_20189_();
/* 136 */             CursedSpiritGrade311Entity cursedSpiritGrade311Entity = CursedSpiritGrade311Entity.this;
/* 137 */             Level world = CursedSpiritGrade311Entity.this.m_9236_();
/* 138 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade311Entity));
/*     */           }
/*     */         });
/*     */     
/* 142 */     this.f_21346_.m_25352_(3, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/* 143 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 146 */             double x = CursedSpiritGrade311Entity.this.m_20185_();
/* 147 */             double y = CursedSpiritGrade311Entity.this.m_20186_();
/* 148 */             double z = CursedSpiritGrade311Entity.this.m_20189_();
/* 149 */             CursedSpiritGrade311Entity cursedSpiritGrade311Entity = CursedSpiritGrade311Entity.this;
/* 150 */             Level world = CursedSpiritGrade311Entity.this.m_9236_();
/* 151 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade311Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 156 */             double x = CursedSpiritGrade311Entity.this.m_20185_();
/* 157 */             double y = CursedSpiritGrade311Entity.this.m_20186_();
/* 158 */             double z = CursedSpiritGrade311Entity.this.m_20189_();
/* 159 */             CursedSpiritGrade311Entity cursedSpiritGrade311Entity = CursedSpiritGrade311Entity.this;
/* 160 */             Level world = CursedSpiritGrade311Entity.this.m_9236_();
/* 161 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade311Entity));
/*     */           }
/*     */         });
/* 164 */     this.f_21346_.m_25352_(5, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 167 */             double x = CursedSpiritGrade311Entity.this.m_20185_();
/* 168 */             double y = CursedSpiritGrade311Entity.this.m_20186_();
/* 169 */             double z = CursedSpiritGrade311Entity.this.m_20189_();
/* 170 */             CursedSpiritGrade311Entity cursedSpiritGrade311Entity = CursedSpiritGrade311Entity.this;
/* 171 */             Level world = CursedSpiritGrade311Entity.this.m_9236_();
/* 172 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade311Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 177 */             double x = CursedSpiritGrade311Entity.this.m_20185_();
/* 178 */             double y = CursedSpiritGrade311Entity.this.m_20186_();
/* 179 */             double z = CursedSpiritGrade311Entity.this.m_20189_();
/* 180 */             CursedSpiritGrade311Entity cursedSpiritGrade311Entity = CursedSpiritGrade311Entity.this;
/* 181 */             Level world = CursedSpiritGrade311Entity.this.m_9236_();
/* 182 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade311Entity));
/*     */           }
/*     */         });
/* 185 */     this.f_21345_.m_25352_(6, (Goal)new FollowMobGoal((Mob)this, 1.5D, 16.0F, 8.0F));
/* 186 */     this.f_21345_.m_25352_(7, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D, 20)
/*     */         {
/*     */           protected Vec3 m_7037_() {
/* 189 */             RandomSource random = CursedSpiritGrade311Entity.this.m_217043_();
/* 190 */             double dir_x = CursedSpiritGrade311Entity.this.m_20185_() + ((random.m_188501_() * 2.0F - 1.0F) * 16.0F);
/* 191 */             double dir_y = CursedSpiritGrade311Entity.this.m_20186_() + ((random.m_188501_() * 2.0F - 1.0F) * 16.0F);
/* 192 */             double dir_z = CursedSpiritGrade311Entity.this.m_20189_() + ((random.m_188501_() * 2.0F - 1.0F) * 16.0F);
/* 193 */             return new Vec3(dir_x, dir_y, dir_z);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 200 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 205 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 210 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/* 215 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 220 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 221 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/* 222 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 227 */     super.m_6075_();
/* 228 */     AICursedSpirit3FishProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 237 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 241 */     super.m_8107_();
/* 242 */     m_20242_(true);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 246 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_311.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 255 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 256 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 257 */     builder = builder.m_22268_(Attributes.f_22276_, 40.0D);
/* 258 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 259 */     builder = builder.m_22268_(Attributes.f_22281_, 12.0D);
/* 260 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 261 */     builder = builder.m_22268_(Attributes.f_22278_, 0.5D);
/* 262 */     builder = builder.m_22268_(Attributes.f_22280_, 0.3D);
/* 263 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade311Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */