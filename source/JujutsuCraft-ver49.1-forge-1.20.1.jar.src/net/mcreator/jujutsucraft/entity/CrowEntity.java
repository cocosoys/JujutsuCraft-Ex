/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ import java.util.EnumSet;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AICrowProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.CrowRightClickedOnEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAIProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.protocol.Packet;
/*     */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*     */ import net.minecraft.network.syncher.EntityDataAccessor;
/*     */ import net.minecraft.network.syncher.EntityDataSerializers;
/*     */ import net.minecraft.network.syncher.SynchedEntityData;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.tags.BlockTags;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResult;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.damagesource.DamageTypes;
/*     */ import net.minecraft.world.entity.AgeableMob;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.SpawnPlacements;
/*     */ import net.minecraft.world.entity.TamableAnimal;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.ai.control.FlyingMoveControl;
/*     */ import net.minecraft.world.entity.ai.control.MoveControl;
/*     */ import net.minecraft.world.entity.ai.goal.FloatGoal;
/*     */ import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
/*     */ import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
/*     */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*     */ import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
/*     */ import net.minecraft.world.entity.ai.navigation.PathNavigation;
/*     */ import net.minecraft.world.entity.animal.Animal;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Items;
/*     */ import net.minecraft.world.item.crafting.Ingredient;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.level.levelgen.Heightmap;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.event.ForgeEventFactory;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class CrowEntity extends TamableAnimal {
/*  64 */   public static final EntityDataAccessor<Boolean> DATA_object = SynchedEntityData.m_135353_(CrowEntity.class, EntityDataSerializers.f_135035_);
/*     */   
/*     */   public CrowEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  67 */     this((EntityType<CrowEntity>)JujutsucraftModEntities.CROW.get(), world);
/*     */   }
/*     */   
/*     */   public CrowEntity(EntityType<CrowEntity> type, Level world) {
/*  71 */     super(type, world);
/*  72 */     m_274367_(0.6F);
/*  73 */     this.f_21364_ = 1;
/*  74 */     m_21557_(false);
/*  75 */     this.f_21342_ = (MoveControl)new FlyingMoveControl((Mob)this, 10, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  80 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8097_() {
/*  85 */     super.m_8097_();
/*  86 */     this.f_19804_.m_135372_(DATA_object, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNavigation m_6037_(Level world) {
/*  91 */     return (PathNavigation)new FlyingPathNavigation((Mob)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  96 */     super.m_8099_();
/*  97 */     this.f_21345_.m_25352_(1, (Goal)new FollowOwnerGoal(this, 1.0D, 32.0F, 16.0F, false)
/*     */         {
/*     */           public boolean m_8036_() {
/* 100 */             double x = CrowEntity.this.m_20185_();
/* 101 */             double y = CrowEntity.this.m_20186_();
/* 102 */             double z = CrowEntity.this.m_20189_();
/* 103 */             CrowEntity crowEntity = CrowEntity.this;
/* 104 */             Level world = CrowEntity.this.m_9236_();
/* 105 */             return (super.m_8036_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 110 */             double x = CrowEntity.this.m_20185_();
/* 111 */             double y = CrowEntity.this.m_20186_();
/* 112 */             double z = CrowEntity.this.m_20189_();
/* 113 */             CrowEntity crowEntity = CrowEntity.this;
/* 114 */             Level world = CrowEntity.this.m_9236_();
/* 115 */             return (super.m_8045_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */         });
/* 118 */     this.f_21345_.m_25352_(2, new Goal()
/*     */         {
/*     */ 
/*     */           
/*     */           public boolean m_8036_()
/*     */           {
/* 124 */             if (CrowEntity.this.m_5448_() != null && !CrowEntity.this.m_21566_().m_24995_()) {
/* 125 */               double x = CrowEntity.this.m_20185_();
/* 126 */               double y = CrowEntity.this.m_20186_();
/* 127 */               double z = CrowEntity.this.m_20189_();
/* 128 */               CrowEntity crowEntity = CrowEntity.this;
/* 129 */               Level world = CrowEntity.this.m_9236_();
/* 130 */               return LogicAIProcedure.execute((Entity)crowEntity);
/*     */             } 
/* 132 */             return false;
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 138 */             double x = CrowEntity.this.m_20185_();
/* 139 */             double y = CrowEntity.this.m_20186_();
/* 140 */             double z = CrowEntity.this.m_20189_();
/* 141 */             CrowEntity crowEntity = CrowEntity.this;
/* 142 */             Level world = CrowEntity.this.m_9236_();
/* 143 */             return (LogicAIProcedure.execute((Entity)crowEntity) && CrowEntity.this.m_21566_().m_24995_() && CrowEntity.this.m_5448_() != null && CrowEntity.this.m_5448_().m_6084_());
/*     */           }
/*     */ 
/*     */           
/*     */           public void m_8056_() {
/* 148 */             LivingEntity livingentity = CrowEntity.this.m_5448_();
/* 149 */             Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 150 */             CrowEntity.this.f_21342_.m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 1.0D);
/*     */           }
/*     */ 
/*     */           
/*     */           public void m_8037_() {
/* 155 */             LivingEntity livingentity = CrowEntity.this.m_5448_();
/* 156 */             if (CrowEntity.this.m_20191_().m_82381_(livingentity.m_20191_())) {
/* 157 */               CrowEntity.this.m_7327_((Entity)livingentity);
/*     */             } else {
/* 159 */               double d0 = CrowEntity.this.m_20280_((Entity)livingentity);
/* 160 */               if (d0 < 16.0D) {
/* 161 */                 Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 162 */                 CrowEntity.this.f_21342_.m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 1.0D);
/*     */               } 
/*     */             } 
/*     */           }
/*     */         });
/* 167 */     this.f_21346_.m_25352_(3, (Goal)(new HurtByTargetGoal((PathfinderMob)this, new Class[0])
/*     */         {
/*     */           public boolean m_8036_() {
/* 170 */             double x = CrowEntity.this.m_20185_();
/* 171 */             double y = CrowEntity.this.m_20186_();
/* 172 */             double z = CrowEntity.this.m_20189_();
/* 173 */             CrowEntity crowEntity = CrowEntity.this;
/* 174 */             Level world = CrowEntity.this.m_9236_();
/* 175 */             return (super.m_8036_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 180 */             double x = CrowEntity.this.m_20185_();
/* 181 */             double y = CrowEntity.this.m_20186_();
/* 182 */             double z = CrowEntity.this.m_20189_();
/* 183 */             CrowEntity crowEntity = CrowEntity.this;
/* 184 */             Level world = CrowEntity.this.m_9236_();
/* 185 */             return (super.m_8045_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/* 187 */         }).m_26044_(new Class[0]));
/* 188 */     this.f_21345_.m_25352_(4, (Goal)new RandomStrollGoal((PathfinderMob)this, 1.0D, 20)
/*     */         {
/*     */           protected Vec3 m_7037_() {
/* 191 */             RandomSource random = CrowEntity.this.m_217043_();
/* 192 */             double dir_x = CrowEntity.this.m_20185_() + ((random.m_188501_() * 2.0F - 1.0F) * 16.0F);
/* 193 */             double dir_y = CrowEntity.this.m_20186_() + ((random.m_188501_() * 2.0F - 1.0F) * 16.0F);
/* 194 */             double dir_z = CrowEntity.this.m_20189_() + ((random.m_188501_() * 2.0F - 1.0F) * 16.0F);
/* 195 */             return new Vec3(dir_x, dir_y, dir_z);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8036_() {
/* 200 */             double x = CrowEntity.this.m_20185_();
/* 201 */             double y = CrowEntity.this.m_20186_();
/* 202 */             double z = CrowEntity.this.m_20189_();
/* 203 */             CrowEntity crowEntity = CrowEntity.this;
/* 204 */             Level world = CrowEntity.this.m_9236_();
/* 205 */             return (super.m_8036_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 210 */             double x = CrowEntity.this.m_20185_();
/* 211 */             double y = CrowEntity.this.m_20186_();
/* 212 */             double z = CrowEntity.this.m_20189_();
/* 213 */             CrowEntity crowEntity = CrowEntity.this;
/* 214 */             Level world = CrowEntity.this.m_9236_();
/* 215 */             return (super.m_8045_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */         });
/*     */     
/* 219 */     this.f_21345_.m_25352_(5, (Goal)new RandomLookAroundGoal((Mob)this)
/*     */         {
/*     */           public boolean m_8036_() {
/* 222 */             double x = CrowEntity.this.m_20185_();
/* 223 */             double y = CrowEntity.this.m_20186_();
/* 224 */             double z = CrowEntity.this.m_20189_();
/* 225 */             CrowEntity crowEntity = CrowEntity.this;
/* 226 */             Level world = CrowEntity.this.m_9236_();
/* 227 */             return (super.m_8036_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 232 */             double x = CrowEntity.this.m_20185_();
/* 233 */             double y = CrowEntity.this.m_20186_();
/* 234 */             double z = CrowEntity.this.m_20189_();
/* 235 */             CrowEntity crowEntity = CrowEntity.this;
/* 236 */             Level world = CrowEntity.this.m_9236_();
/* 237 */             return (super.m_8045_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */         });
/* 240 */     this.f_21345_.m_25352_(6, (Goal)new FloatGoal((Mob)this)
/*     */         {
/*     */           public boolean m_8036_() {
/* 243 */             double x = CrowEntity.this.m_20185_();
/* 244 */             double y = CrowEntity.this.m_20186_();
/* 245 */             double z = CrowEntity.this.m_20189_();
/* 246 */             CrowEntity crowEntity = CrowEntity.this;
/* 247 */             Level world = CrowEntity.this.m_9236_();
/* 248 */             return (super.m_8036_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 253 */             double x = CrowEntity.this.m_20185_();
/* 254 */             double y = CrowEntity.this.m_20186_();
/* 255 */             double z = CrowEntity.this.m_20189_();
/* 256 */             CrowEntity crowEntity = CrowEntity.this;
/* 257 */             Level world = CrowEntity.this.m_9236_();
/* 258 */             return (super.m_8045_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */         });
/* 261 */     this.f_21345_.m_25352_(7, (Goal)new LeapAtTargetGoal((Mob)this, 0.5F)
/*     */         {
/*     */           public boolean m_8036_() {
/* 264 */             double x = CrowEntity.this.m_20185_();
/* 265 */             double y = CrowEntity.this.m_20186_();
/* 266 */             double z = CrowEntity.this.m_20189_();
/* 267 */             CrowEntity crowEntity = CrowEntity.this;
/* 268 */             Level world = CrowEntity.this.m_9236_();
/* 269 */             return (super.m_8036_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8045_() {
/* 274 */             double x = CrowEntity.this.m_20185_();
/* 275 */             double y = CrowEntity.this.m_20186_();
/* 276 */             double z = CrowEntity.this.m_20189_();
/* 277 */             CrowEntity crowEntity = CrowEntity.this;
/* 278 */             Level world = CrowEntity.this.m_9236_();
/* 279 */             return (super.m_8045_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/* 286 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/* 291 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/* 296 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_142535_(float l, float d, DamageSource source) {
/* 301 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/* 306 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/* 307 */       return false; 
/* 308 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7380_(CompoundTag compound) {
/* 313 */     super.m_7380_(compound);
/* 314 */     compound.m_128379_("Dataobject", ((Boolean)this.f_19804_.m_135370_(DATA_object)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7378_(CompoundTag compound) {
/* 319 */     super.m_7378_(compound);
/* 320 */     if (compound.m_128441_("Dataobject")) {
/* 321 */       this.f_19804_.m_135381_(DATA_object, Boolean.valueOf(compound.m_128471_("Dataobject")));
/*     */     }
/*     */   }
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 326 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 327 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 328 */     Item item = itemstack.m_41720_();
/* 329 */     if (itemstack.m_41720_() instanceof net.minecraft.world.item.SpawnEggItem) {
/* 330 */       retval = super.m_6071_(sourceentity, hand);
/* 331 */     } else if (m_9236_().m_5776_()) {
/* 332 */       retval = ((m_21824_() && m_21830_((LivingEntity)sourceentity)) || m_6898_(itemstack)) ? InteractionResult.m_19078_(m_9236_().m_5776_()) : InteractionResult.PASS;
/*     */     }
/* 334 */     else if (m_21824_()) {
/* 335 */       if (m_21830_((LivingEntity)sourceentity)) {
/* 336 */         if (item.m_41472_() && m_6898_(itemstack) && m_21223_() < m_21233_()) {
/* 337 */           m_142075_(sourceentity, hand, itemstack);
/* 338 */           m_5634_(item.m_41473_().m_38744_());
/* 339 */           retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 340 */         } else if (m_6898_(itemstack) && m_21223_() < m_21233_()) {
/* 341 */           m_142075_(sourceentity, hand, itemstack);
/* 342 */           m_5634_(4.0F);
/* 343 */           retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/*     */         } else {
/* 345 */           retval = super.m_6071_(sourceentity, hand);
/*     */         } 
/*     */       }
/* 348 */     } else if (m_6898_(itemstack)) {
/* 349 */       m_142075_(sourceentity, hand, itemstack);
/* 350 */       if (this.f_19796_.m_188503_(3) == 0 && !ForgeEventFactory.onAnimalTame((Animal)this, sourceentity)) {
/* 351 */         m_21828_(sourceentity);
/* 352 */         m_9236_().m_7605_((Entity)this, (byte)7);
/*     */       } else {
/* 354 */         m_9236_().m_7605_((Entity)this, (byte)6);
/*     */       } 
/* 356 */       m_21530_();
/* 357 */       retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/*     */     } else {
/* 359 */       retval = super.m_6071_(sourceentity, hand);
/* 360 */       if (retval == InteractionResult.SUCCESS || retval == InteractionResult.CONSUME) {
/* 361 */         m_21530_();
/*     */       }
/*     */     } 
/* 364 */     double x = m_20185_();
/* 365 */     double y = m_20186_();
/* 366 */     double z = m_20189_();
/* 367 */     CrowEntity crowEntity = this;
/* 368 */     Level world = m_9236_();
/*     */     
/* 370 */     CrowRightClickedOnEntityProcedure.execute((LevelAccessor)world, x, y, z, (Entity)crowEntity, (Entity)sourceentity);
/* 371 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 376 */     super.m_6075_();
/* 377 */     AICrowProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public AgeableMob m_142606_(ServerLevel serverWorld, AgeableMob ageable) {
/* 382 */     CrowEntity retval = (CrowEntity)((EntityType)JujutsucraftModEntities.CROW.get()).m_20615_((Level)serverWorld);
/* 383 */     retval.m_6518_((ServerLevelAccessor)serverWorld, serverWorld.m_6436_(retval.m_20183_()), MobSpawnType.BREEDING, null, null);
/* 384 */     return (AgeableMob)retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6898_(ItemStack stack) {
/* 389 */     return Ingredient.m_43927_(new ItemStack[] { new ItemStack((ItemLike)Items.f_42404_), new ItemStack((ItemLike)Items.f_42577_), new ItemStack((ItemLike)Items.f_42578_), new ItemStack((ItemLike)Items.f_42733_), new ItemStack((ItemLike)Items.f_42410_), new ItemStack((ItemLike)Items.f_42687_), new ItemStack((ItemLike)Items.f_42572_), new ItemStack((ItemLike)Items.f_42575_), new ItemStack((ItemLike)Items.f_42780_), new ItemStack((ItemLike)Items.f_42526_), new ItemStack((ItemLike)Items.f_42527_), new ItemStack((ItemLike)Items.f_42485_), new ItemStack((ItemLike)Items.f_42579_), new ItemStack((ItemLike)Items.f_42581_), new ItemStack((ItemLike)Items.f_42697_), new ItemStack((ItemLike)Items.f_42658_)
/*     */         
/* 391 */         }).test(stack);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_7840_(double y, boolean onGroundIn, BlockState state, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void m_20242_(boolean ignored) {
/* 400 */     super.m_20242_(true);
/*     */   }
/*     */   
/*     */   public void m_8107_() {
/* 404 */     super.m_8107_();
/* 405 */     m_20242_(true);
/*     */   }
/*     */   
/*     */   public static void init() {
/* 409 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.CROW.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> 
/* 410 */         (world.m_8055_(pos.m_7495_()).m_204336_(BlockTags.f_184228_) && world.m_45524_(pos, 0) > 8));
/*     */   }
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 414 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 415 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 416 */     builder = builder.m_22268_(Attributes.f_22276_, 6.0D);
/* 417 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 418 */     builder = builder.m_22268_(Attributes.f_22281_, 2.0D);
/* 419 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 420 */     builder = builder.m_22268_(Attributes.f_22280_, 0.3D);
/* 421 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CrowEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */