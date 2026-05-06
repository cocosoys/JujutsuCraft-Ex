/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIJogoAshProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.JogoAshEntityDiesProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagCursedSpritProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JogoAshEntity
/*     */   extends Monster
/*     */ {
/*     */   public JogoAshEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  35 */     this((EntityType<JogoAshEntity>)JujutsucraftModEntities.JOGO_ASH.get(), world);
/*     */   }
/*     */   
/*     */   public JogoAshEntity(EntityType<JogoAshEntity> type, Level world) {
/*  39 */     super(type, world);
/*  40 */     m_274367_(0.6F);
/*  41 */     this.f_21364_ = 0;
/*  42 */     m_21557_(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  47 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  52 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  58 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  63 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/*  64 */       return false; 
/*  65 */     if (damagesource.m_276093_(DamageTypes.f_268585_))
/*  66 */       return false; 
/*  67 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/*  68 */       return false; 
/*  69 */     if (damagesource.m_276093_(DamageTypes.f_268493_) || damagesource.m_276093_(DamageTypes.f_268641_))
/*  70 */       return false; 
/*  71 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6667_(DamageSource source) {
/*  76 */     super.m_6667_(source);
/*  77 */     JogoAshEntityDiesProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/*  82 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/*  83 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/*  84 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/*  89 */     super.m_6075_();
/*  90 */     AIJogoAshProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/*  97 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/*  98 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/*  99 */     builder = builder.m_22268_(Attributes.f_22276_, 20.0D);
/* 100 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 101 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 102 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 103 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\JogoAshEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */