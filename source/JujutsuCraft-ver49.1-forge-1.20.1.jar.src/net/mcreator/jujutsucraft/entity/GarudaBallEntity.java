/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIGarudaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.DieRikaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.GarudaRightClickedOnEntityProcedure;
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
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ import net.minecraftforge.network.PlayMessages;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class GarudaBallEntity
/*     */   extends PathfinderMob
/*     */ {
/*     */   public GarudaBallEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  42 */     this((EntityType<GarudaBallEntity>)JujutsucraftModEntities.GARUDA_BALL.get(), world);
/*     */   }
/*     */   
/*     */   public GarudaBallEntity(EntityType<GarudaBallEntity> type, Level world) {
/*  46 */     super(type, world);
/*  47 */     m_274367_(0.6F);
/*  48 */     this.f_21364_ = 0;
/*  49 */     m_21557_(false);
/*  50 */     m_21530_();
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  55 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  60 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  66 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6785_(double distanceToClosestPlayer) {
/*  71 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  76 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  81 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  86 */     if (damagesource.m_276093_(DamageTypes.f_268671_))
/*  87 */       return false; 
/*  88 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6667_(DamageSource source) {
/*  93 */     super.m_6667_(source);
/*  94 */     DieRikaProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/*  99 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/* 100 */     SetTagProcedure.execute((LevelAccessor)world, (Entity)this);
/* 101 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 106 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 107 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 108 */     super.m_6071_(sourceentity, hand);
/* 109 */     double x = m_20185_();
/* 110 */     double y = m_20186_();
/* 111 */     double z = m_20189_();
/* 112 */     GarudaBallEntity garudaBallEntity = this;
/* 113 */     Level world = m_9236_();
/*     */     
/* 115 */     GarudaRightClickedOnEntityProcedure.execute((Entity)garudaBallEntity, (Entity)sourceentity);
/* 116 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 121 */     super.m_6075_();
/* 122 */     AIGarudaProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 129 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 130 */     builder = builder.m_22268_(Attributes.f_22279_, 0.2D);
/* 131 */     builder = builder.m_22268_(Attributes.f_22276_, 100.0D);
/* 132 */     builder = builder.m_22268_(Attributes.f_22284_, 20.0D);
/* 133 */     builder = builder.m_22268_(Attributes.f_22281_, 1.0D);
/* 134 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 135 */     builder = builder.m_22268_(Attributes.f_22278_, 5.0D);
/* 136 */     builder = builder.m_22268_(Attributes.f_22282_, 1.0D);
/* 137 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\GarudaBallEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */