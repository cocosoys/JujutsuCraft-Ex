/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIHumanCarProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.ShikigamiRightClickedOnEntityProcedure;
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
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.entity.monster.Monster;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class HumanCarEntity
/*     */   extends Monster
/*     */ {
/*     */   public HumanCarEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  48 */     this((EntityType<HumanCarEntity>)JujutsucraftModEntities.HUMAN_CAR.get(), world);
/*     */   }
/*     */   
/*     */   public HumanCarEntity(EntityType<HumanCarEntity> type, Level world) {
/*  52 */     super(type, world);
/*  53 */     m_274367_(1.5F);
/*  54 */     this.f_21364_ = 0;
/*  55 */     m_21557_(false);
/*  56 */     m_21530_();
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
/*  67 */     this.f_21346_.m_25352_(1, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  68 */     this.f_21346_.m_25352_(2, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  71 */             double x = HumanCarEntity.this.m_20185_();
/*  72 */             double y = HumanCarEntity.this.m_20186_();
/*  73 */             double z = HumanCarEntity.this.m_20189_();
/*  74 */             HumanCarEntity humanCarEntity = HumanCarEntity.this;
/*  75 */             Level world = HumanCarEntity.this.m_9236_();
/*  76 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)humanCarEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/*  81 */             double x = HumanCarEntity.this.m_20185_();
/*  82 */             double y = HumanCarEntity.this.m_20186_();
/*  83 */             double z = HumanCarEntity.this.m_20189_();
/*  84 */             HumanCarEntity humanCarEntity = HumanCarEntity.this;
/*  85 */             Level world = HumanCarEntity.this.m_9236_();
/*  86 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)humanCarEntity));
/*     */           }
/*     */         });
/*  89 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  92 */             double x = HumanCarEntity.this.m_20185_();
/*  93 */             double y = HumanCarEntity.this.m_20186_();
/*  94 */             double z = HumanCarEntity.this.m_20189_();
/*  95 */             HumanCarEntity humanCarEntity = HumanCarEntity.this;
/*  96 */             Level world = HumanCarEntity.this.m_9236_();
/*  97 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)humanCarEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 102 */             double x = HumanCarEntity.this.m_20185_();
/* 103 */             double y = HumanCarEntity.this.m_20186_();
/* 104 */             double z = HumanCarEntity.this.m_20189_();
/* 105 */             HumanCarEntity humanCarEntity = HumanCarEntity.this;
/* 106 */             Level world = HumanCarEntity.this.m_9236_();
/* 107 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)humanCarEntity));
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 114 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/* 119 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public double m_6048_() {
/* 124 */     return super.m_6048_() + -0.7D;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 129 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 134 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/* 139 */     if (damagesource.m_7640_() instanceof net.minecraft.world.entity.projectile.ThrownPotion || damagesource.m_7640_() instanceof net.minecraft.world.entity.AreaEffectCloud)
/* 140 */       return false; 
/* 141 */     if (damagesource.m_276093_(DamageTypes.f_268722_))
/* 142 */       return false; 
/* 143 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 148 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 149 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 150 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 155 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 156 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 157 */     super.m_6071_(sourceentity, hand);
/* 158 */     sourceentity.m_20329_((Entity)this);
/* 159 */     double x = m_20185_();
/* 160 */     double y = m_20186_();
/* 161 */     double z = m_20189_();
/* 162 */     HumanCarEntity humanCarEntity = this;
/* 163 */     Level world = m_9236_();
/*     */     
/* 165 */     ShikigamiRightClickedOnEntityProcedure.execute((LevelAccessor)world, (Entity)humanCarEntity, (Entity)sourceentity);
/* 166 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 171 */     super.m_6075_();
/* 172 */     AIHumanCarProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7337_(Entity entity) {
/* 177 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5829_() {
/* 182 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7023_(Vec3 dir) {
/* 187 */     Entity entity = m_20197_().isEmpty() ? null : m_20197_().get(0);
/* 188 */     if (m_20160_()) {
/* 189 */       m_146922_(entity.m_146908_());
/* 190 */       this.f_19859_ = m_146908_();
/* 191 */       m_146926_(entity.m_146909_() * 0.5F);
/* 192 */       m_19915_(m_146908_(), m_146909_());
/* 193 */       this.f_20883_ = entity.m_146908_();
/* 194 */       this.f_20885_ = entity.m_146908_();
/* 195 */       if (entity instanceof LivingEntity) { LivingEntity passenger = (LivingEntity)entity;
/* 196 */         m_7910_((float)m_21133_(Attributes.f_22279_));
/* 197 */         float forward = passenger.f_20902_;
/* 198 */         float strafe = 0.0F;
/* 199 */         super.m_7023_(new Vec3(strafe, 0.0D, forward)); }
/*     */       
/* 201 */       double d1 = m_20185_() - this.f_19854_;
/* 202 */       double d0 = m_20189_() - this.f_19856_;
/* 203 */       float f1 = (float)Math.sqrt(d1 * d1 + d0 * d0) * 4.0F;
/* 204 */       if (f1 > 1.0F)
/* 205 */         f1 = 1.0F; 
/* 206 */       this.f_267362_.m_267771_(this.f_267362_.m_267731_() + (f1 - this.f_267362_.m_267731_()) * 0.4F);
/* 207 */       this.f_267362_.m_267590_(this.f_267362_.m_267756_() + this.f_267362_.m_267731_());
/* 208 */       m_267651_(true);
/*     */       return;
/*     */     } 
/* 211 */     super.m_7023_(dir);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 218 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 219 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 220 */     builder = builder.m_22268_(Attributes.f_22276_, 70.0D);
/* 221 */     builder = builder.m_22268_(Attributes.f_22284_, 4.0D);
/* 222 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 223 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 224 */     builder = builder.m_22268_(Attributes.f_22278_, 3.0D);
/* 225 */     builder = builder.m_22268_(Attributes.f_22282_, 1.0D);
/* 226 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\HumanCarEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */