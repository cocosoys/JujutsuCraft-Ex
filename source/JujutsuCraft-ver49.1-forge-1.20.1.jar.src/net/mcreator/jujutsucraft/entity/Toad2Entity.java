/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIToadProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.DieTenShadowsTechniqueProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagJujutsuSorcererProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.TenShadowsTechniqueProcedure;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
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
/*     */ public class Toad2Entity
/*     */   extends Monster {
/*     */   public Toad2Entity(PlayMessages.SpawnEntity packet, Level world) {
/*  46 */     this((EntityType<Toad2Entity>)JujutsucraftModEntities.TOAD_2.get(), world);
/*     */   }
/*     */   
/*     */   public Toad2Entity(EntityType<Toad2Entity> type, Level world) {
/*  50 */     super(type, world);
/*  51 */     m_274367_(0.6F);
/*  52 */     this.f_21364_ = 0;
/*  53 */     m_21557_(false);
/*  54 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  59 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  64 */     super.m_8099_();
/*  65 */     this.f_21346_.m_25352_(1, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]));
/*  66 */     this.f_21346_.m_25352_(2, (Goal)new NearestAttackableTargetGoal((Mob)this, Monster.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  69 */             double x = Toad2Entity.this.m_20185_();
/*  70 */             double y = Toad2Entity.this.m_20186_();
/*  71 */             double z = Toad2Entity.this.m_20189_();
/*  72 */             Toad2Entity toad2Entity = Toad2Entity.this;
/*  73 */             Level world = Toad2Entity.this.m_9236_();
/*  74 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)toad2Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/*  79 */             double x = Toad2Entity.this.m_20185_();
/*  80 */             double y = Toad2Entity.this.m_20186_();
/*  81 */             double z = Toad2Entity.this.m_20189_();
/*  82 */             Toad2Entity toad2Entity = Toad2Entity.this;
/*  83 */             Level world = Toad2Entity.this.m_9236_();
/*  84 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)toad2Entity));
/*     */           }
/*     */         });
/*  87 */     this.f_21346_.m_25352_(3, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false)
/*     */         {
/*     */           public boolean m_8036_() {
/*  90 */             double x = Toad2Entity.this.m_20185_();
/*  91 */             double y = Toad2Entity.this.m_20186_();
/*  92 */             double z = Toad2Entity.this.m_20189_();
/*  93 */             Toad2Entity toad2Entity = Toad2Entity.this;
/*  94 */             Level world = Toad2Entity.this.m_9236_();
/*  95 */             return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)toad2Entity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 100 */             double x = Toad2Entity.this.m_20185_();
/* 101 */             double y = Toad2Entity.this.m_20186_();
/* 102 */             double z = Toad2Entity.this.m_20189_();
/* 103 */             Toad2Entity toad2Entity = Toad2Entity.this;
/* 104 */             Level world = Toad2Entity.this.m_9236_();
/* 105 */             return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)toad2Entity));
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 112 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/* 117 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 122 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 127 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6667_(DamageSource source) {
/* 132 */     super.m_6667_(source);
/* 133 */     DieTenShadowsTechniqueProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/* 138 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 139 */     SetTagJujutsuSorcererProcedure.execute((LevelAccessor)world, m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 140 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 145 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 146 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 147 */     super.m_6071_(sourceentity, hand);
/* 148 */     sourceentity.m_20329_((Entity)this);
/* 149 */     double x = m_20185_();
/* 150 */     double y = m_20186_();
/* 151 */     double z = m_20189_();
/* 152 */     Toad2Entity toad2Entity = this;
/* 153 */     Level world = m_9236_();
/*     */     
/* 155 */     TenShadowsTechniqueProcedure.execute((LevelAccessor)world, x, y, z, (Entity)toad2Entity, (Entity)sourceentity);
/* 156 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 161 */     super.m_6075_();
/* 162 */     AIToadProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7023_(Vec3 dir) {
/* 167 */     Entity entity = m_20197_().isEmpty() ? null : m_20197_().get(0);
/* 168 */     if (m_20160_()) {
/* 169 */       m_146922_(entity.m_146908_());
/* 170 */       this.f_19859_ = m_146908_();
/* 171 */       m_146926_(entity.m_146909_() * 0.5F);
/* 172 */       m_19915_(m_146908_(), m_146909_());
/* 173 */       this.f_20883_ = entity.m_146908_();
/* 174 */       this.f_20885_ = entity.m_146908_();
/* 175 */       if (entity instanceof LivingEntity) { LivingEntity passenger = (LivingEntity)entity;
/* 176 */         m_7910_((float)m_21133_(Attributes.f_22279_));
/* 177 */         float forward = passenger.f_20902_;
/* 178 */         float strafe = 0.0F;
/* 179 */         super.m_7023_(new Vec3(strafe, 0.0D, forward)); }
/*     */       
/* 181 */       double d1 = m_20185_() - this.f_19854_;
/* 182 */       double d0 = m_20189_() - this.f_19856_;
/* 183 */       float f1 = (float)Math.sqrt(d1 * d1 + d0 * d0) * 4.0F;
/* 184 */       if (f1 > 1.0F)
/* 185 */         f1 = 1.0F; 
/* 186 */       this.f_267362_.m_267771_(this.f_267362_.m_267731_() + (f1 - this.f_267362_.m_267731_()) * 0.4F);
/* 187 */       this.f_267362_.m_267590_(this.f_267362_.m_267756_() + this.f_267362_.m_267731_());
/* 188 */       m_267651_(true);
/*     */       return;
/*     */     } 
/* 191 */     super.m_7023_(dir);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 198 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 199 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 200 */     builder = builder.m_22268_(Attributes.f_22276_, 80.0D);
/* 201 */     builder = builder.m_22268_(Attributes.f_22284_, 6.0D);
/* 202 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 203 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 204 */     builder = builder.m_22268_(Attributes.f_22278_, 2.0D);
/* 205 */     builder = builder.m_22268_(Attributes.f_22282_, 0.5D);
/* 206 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\Toad2Entity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */