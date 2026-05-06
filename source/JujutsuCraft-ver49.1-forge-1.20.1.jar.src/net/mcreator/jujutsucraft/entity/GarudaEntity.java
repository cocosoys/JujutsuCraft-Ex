/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIGarudaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.DieRikaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.GarudaRightClickedOnEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAIProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResult;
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
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class GarudaEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public GarudaEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  50 */     this((EntityType<GarudaEntity>)JujutsucraftModEntities.GARUDA.get(), world);
/*     */   }
/*     */   
/*     */   public GarudaEntity(EntityType<GarudaEntity> type, Level world) {
/*  54 */     super(type, world);
/*  55 */     m_274367_(0.6F);
/*  56 */     this.f_21364_ = 0;
/*  57 */     m_21557_(false);
/*  58 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  63 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  68 */     super.m_8099_();
/*  69 */     this.f_21345_.m_25352_(1, (Goal)new MeleeAttackGoal(this, 0.5D, false)
/*     */         {
/*     */           protected double m_6639_(LivingEntity entity) {
/*  72 */             return 0.0D;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/*  77 */             double x = GarudaEntity.this.m_20185_();
/*  78 */             double y = GarudaEntity.this.m_20186_();
/*  79 */             double z = GarudaEntity.this.m_20189_();
/*  80 */             GarudaEntity garudaEntity = GarudaEntity.this;
/*  81 */             Level world = GarudaEntity.this.m_9236_();
/*  82 */             return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)garudaEntity));
/*     */           }
/*     */         });
/*     */     
/*  86 */     this.f_21346_.m_25352_(2, (Goal)new HurtByTargetGoal(this, new Class[0]));
/*  87 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  90 */             double x = GarudaEntity.this.m_20185_();
/*  91 */             double y = GarudaEntity.this.m_20186_();
/*  92 */             double z = GarudaEntity.this.m_20189_();
/*  93 */             GarudaEntity garudaEntity = GarudaEntity.this;
/*  94 */             Level world = GarudaEntity.this.m_9236_();
/*  95 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)garudaEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 100 */             double x = GarudaEntity.this.m_20185_();
/* 101 */             double y = GarudaEntity.this.m_20186_();
/* 102 */             double z = GarudaEntity.this.m_20189_();
/* 103 */             GarudaEntity garudaEntity = GarudaEntity.this;
/* 104 */             Level world = GarudaEntity.this.m_9236_();
/* 105 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)garudaEntity));
/*     */           }
/*     */         });
/* 108 */     this.f_21346_.m_25352_(4, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 111 */             double x = GarudaEntity.this.m_20185_();
/* 112 */             double y = GarudaEntity.this.m_20186_();
/* 113 */             double z = GarudaEntity.this.m_20189_();
/* 114 */             GarudaEntity garudaEntity = GarudaEntity.this;
/* 115 */             Level world = GarudaEntity.this.m_9236_();
/* 116 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)garudaEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 121 */             double x = GarudaEntity.this.m_20185_();
/* 122 */             double y = GarudaEntity.this.m_20186_();
/* 123 */             double z = GarudaEntity.this.m_20189_();
/* 124 */             GarudaEntity garudaEntity = GarudaEntity.this;
/* 125 */             Level world = GarudaEntity.this.m_9236_();
/* 126 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)garudaEntity));
/*     */           }
/*     */         });
/* 129 */     this.f_21346_.m_25352_(5, (Goal)new NearestAttackableTargetGoal((Mob)this, LivingEntity.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 132 */             double x = GarudaEntity.this.m_20185_();
/* 133 */             double y = GarudaEntity.this.m_20186_();
/* 134 */             double z = GarudaEntity.this.m_20189_();
/* 135 */             GarudaEntity garudaEntity = GarudaEntity.this;
/* 136 */             Level world = GarudaEntity.this.m_9236_();
/* 137 */             return (super.m_8036_() && LogicAIProcedure.execute((Entity)garudaEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 142 */             double x = GarudaEntity.this.m_20185_();
/* 143 */             double y = GarudaEntity.this.m_20186_();
/* 144 */             double z = GarudaEntity.this.m_20189_();
/* 145 */             GarudaEntity garudaEntity = GarudaEntity.this;
/* 146 */             Level world = GarudaEntity.this.m_9236_();
/* 147 */             return (super.m_8045_() && LogicAIProcedure.execute((Entity)garudaEntity));
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 154 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/* 159 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 164 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 169 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/* 174 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/* 175 */       return false; 
/* 176 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6667_(DamageSource source) {
/* 181 */     super.m_6667_(source);
/* 182 */     DieRikaProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 187 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 188 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 189 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 194 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 195 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 196 */     super.m_6071_(sourceentity, hand);
/* 197 */     double x = m_20185_();
/* 198 */     double y = m_20186_();
/* 199 */     double z = m_20189_();
/* 200 */     GarudaEntity garudaEntity = this;
/* 201 */     Level world = m_9236_();
/*     */     
/* 203 */     GarudaRightClickedOnEntityProcedure.execute((Entity)garudaEntity, (Entity)sourceentity);
/* 204 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 209 */     super.m_6075_();
/* 210 */     AIGarudaProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 217 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 218 */     builder = builder.m_22268_(Attributes.f_22279_, 0.2D);
/* 219 */     builder = builder.m_22268_(Attributes.f_22276_, 100.0D);
/* 220 */     builder = builder.m_22268_(Attributes.f_22284_, 20.0D);
/* 221 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 222 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 223 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 224 */     builder = builder.m_22268_(Attributes.f_22282_, 1.0D);
/* 225 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\GarudaEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */