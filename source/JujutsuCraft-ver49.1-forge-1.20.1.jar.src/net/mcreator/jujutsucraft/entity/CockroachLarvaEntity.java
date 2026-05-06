/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.Pose;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class CockroachLarvaEntity extends Monster {
/*     */   public CockroachLarvaEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  39 */     this((EntityType<CockroachLarvaEntity>)JujutsucraftModEntities.COCKROACH_LARVA.get(), world);
/*     */   }
/*     */   
/*     */   public CockroachLarvaEntity(EntityType<CockroachLarvaEntity> type, Level world) {
/*  43 */     super(type, world);
/*  44 */     m_274367_(0.6F);
/*  45 */     this.f_21364_ = 0;
/*  46 */     m_21557_(false);
/*  47 */     m_21530_();
/*  48 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  53 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  58 */     super.m_8099_();
/*  59 */     this.f_21345_.m_25352_(1, (Goal)new RandomStrollGoal((PathfinderMob)this, 2.0D));
/*  60 */     this.f_21345_.m_25352_(2, (Goal)new RandomLookAroundGoal((Mob)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  65 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  70 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7355_(BlockPos pos, BlockState blockIn) {
/*  75 */     m_5496_((SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.spider.step")), 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  80 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.slime.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  85 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:crush"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/*  90 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/*  91 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/*  92 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/*  97 */     return super.m_6972_(pose).m_20388_(0.7F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 104 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 105 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 106 */     builder = builder.m_22268_(Attributes.f_22276_, 5.0D);
/* 107 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 108 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 109 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 110 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CockroachLarvaEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */