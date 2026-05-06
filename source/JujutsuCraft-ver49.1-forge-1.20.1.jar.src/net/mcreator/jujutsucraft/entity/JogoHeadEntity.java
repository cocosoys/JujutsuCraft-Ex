/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.procedures.AIJogoHeadProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.JogoHeadRightClickedOnEntityProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SetTagCursedSpritProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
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
/*     */ import net.minecraft.world.entity.EntityDimensions;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.MobType;
/*     */ import net.minecraft.world.entity.Pose;
/*     */ import net.minecraft.world.entity.SpawnGroupData;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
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
/*     */ 
/*     */ public class JogoHeadEntity
/*     */   extends Monster
/*     */ {
/*     */   public JogoHeadEntity(PlayMessages.SpawnEntity packet, Level world) {
/*  44 */     this((EntityType<JogoHeadEntity>)JujutsucraftModEntities.JOGO_HEAD.get(), world);
/*     */   }
/*     */   
/*     */   public JogoHeadEntity(EntityType<JogoHeadEntity> type, Level world) {
/*  48 */     super(type, world);
/*  49 */     m_274367_(0.6F);
/*  50 */     this.f_21364_ = 0;
/*  51 */     m_21557_(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientGamePacketListener> m_5654_() {
/*  56 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_8099_() {
/*  61 */     super.m_8099_();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MobType m_6336_() {
/*  67 */     return MobType.f_21640_;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_7975_(DamageSource ds) {
/*  72 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent m_5592_() {
/*  77 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6469_(DamageSource damagesource, float amount) {
/*  82 */     if (damagesource.m_276093_(DamageTypes.f_268631_))
/*  83 */       return false; 
/*  84 */     return super.m_6469_(damagesource, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5825_() {
/*  89 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnGroupData m_6518_(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag) {
/*  94 */     SpawnGroupData retval = super.m_6518_(world, difficulty, reason, livingdata, tag);
/*  95 */     SetTagCursedSpritProcedure.execute((LevelAccessor)world, (Entity)this);
/*  96 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6071_(Player sourceentity, InteractionHand hand) {
/* 101 */     ItemStack itemstack = sourceentity.m_21120_(hand);
/* 102 */     InteractionResult retval = InteractionResult.m_19078_(m_9236_().m_5776_());
/* 103 */     super.m_6071_(sourceentity, hand);
/* 104 */     double x = m_20185_();
/* 105 */     double y = m_20186_();
/* 106 */     double z = m_20189_();
/* 107 */     JogoHeadEntity jogoHeadEntity = this;
/* 108 */     Level world = m_9236_();
/*     */     
/* 110 */     JogoHeadRightClickedOnEntityProcedure.execute((LevelAccessor)world, x, y, z, (Entity)jogoHeadEntity, (Entity)sourceentity);
/* 111 */     return retval;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6075_() {
/* 116 */     super.m_6075_();
/* 117 */     AIJogoHeadProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20186_(), m_20189_(), (Entity)this);
/* 118 */     m_6210_();
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions m_6972_(Pose pose) {
/* 123 */     JogoHeadEntity jogoHeadEntity = this;
/* 124 */     Level world = m_9236_();
/* 125 */     double x = m_20185_();
/* 126 */     double y = m_20186_();
/* 127 */     double z = m_20189_();
/* 128 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)jogoHeadEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void init() {}
/*     */   
/*     */   public static AttributeSupplier.Builder createAttributes() {
/* 135 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 136 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 137 */     builder = builder.m_22268_(Attributes.f_22276_, 60.0D);
/* 138 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 139 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 140 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 141 */     return builder;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\JogoHeadEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */