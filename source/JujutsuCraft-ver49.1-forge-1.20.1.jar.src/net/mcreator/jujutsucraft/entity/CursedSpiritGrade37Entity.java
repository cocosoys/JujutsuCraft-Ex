/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.CursedSpiritGrade37EntityDiesProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.CursedSpiritGrade37RightClickedOnEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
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
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResult;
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
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.world.entity.ai.goal.PanicGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.level.levelgen.Heightmap;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class CursedSpiritGrade37Entity extends Monster {
/*     */   public CursedSpiritGrade37Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  50 */     this((EntityType<CursedSpiritGrade37Entity>)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_37.get(), world);
/*     */   }
/*     */   
/*     */   public CursedSpiritGrade37Entity(EntityType<CursedSpiritGrade37Entity> type, Level world) {
/*  54 */     super(type, world);
/*  55 */     m_274367_(0.6F);
/*  56 */     this.f_21364_ = 0;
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
/*  68 */     this.f_21345_.m_25352_(1, (Goal)new PanicGoal((PathfinderMob)this, 1.0D));
/*  69 */     this.f_21345_.m_25352_(2, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.0D, true)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  72 */             return 0.0D;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  77 */             double x = CursedSpiritGrade37Entity.this.m_20185_();
/*  78 */             double y = CursedSpiritGrade37Entity.this.m_20186_();
/*  79 */             double z = CursedSpiritGrade37Entity.this.m_20189_();
/*  80 */             CursedSpiritGrade37Entity cursedSpiritGrade37Entity = CursedSpiritGrade37Entity.this;
/*  81 */             Level world = CursedSpiritGrade37Entity.this.m_9236_();
/*  82 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade37Entity));
/*     */           }
/*     */         });
/*     */     
/*  86 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false));
/*  87 */     this.f_21345_.m_25352_(4, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D));
/*  88 */     this.f_21345_.m_25352_(5, (Goal)new RandomLookAroundGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  93 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  98 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 103 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6667_(DamageSource source) {
/* 108 */     super.m_6667_(source);
/* 109 */     CursedSpiritGrade37EntityDiesProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_());
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 114 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 115 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/* 116 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 121 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 122 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 123 */     super.m_6071_(sourceentity, hand);
/* 124 */     double x = m_20185_();
/* 125 */     double y = m_20186_();
/* 126 */     double z = m_20189_();
/* 127 */     CursedSpiritGrade37Entity cursedSpiritGrade37Entity = this;
/* 128 */     Level world = m_9236_();
/*     */     
/* 130 */     CursedSpiritGrade37RightClickedOnEntityProcedure.execute((LevelAccessor)world, x, y, z, (Entity)cursedSpiritGrade37Entity, (Entity)sourceentity);
/* 131 */     return retval;
/*     */   }
/*     */   
/*     */   public static void init() {
/* 135 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_37.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> {
/*     */           int x = pos.m_123341_();
/*     */           int y = pos.m_123342_();
/*     */           int z = pos.m_123343_();
/*     */           return SpawnLevel1Procedure.execute();
/*     */         });
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 144 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 145 */     builder = builder.m_22268_(Attributes.f_22279_, 0.2D);
/* 146 */     builder = builder.m_22268_(Attributes.f_22276_, 15.0D);
/* 147 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 148 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 149 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 150 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade37Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */