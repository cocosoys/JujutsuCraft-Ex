/*    */ package net.mcreator.jujutsucraft.entity;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.mcreator.jujutsucraft.procedures.AIFootProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*    */ import net.minecraft.network.protocol.Packet;
/*    */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.world.damagesource.DamageSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityDimensions;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.entity.MobType;
/*    */ import net.minecraft.world.entity.PathfinderMob;
/*    */ import net.minecraft.world.entity.Pose;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*    */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.network.NetworkHooks;
/*    */ import net.minecraftforge.network.PlayMessages;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class FootEntity
/*    */   extends PathfinderMob
/*    */ {
/*    */   public FootEntity(PlayMessages.SpawnEntity packet, Level world) {
/* 30 */     this((EntityType<FootEntity>)JujutsucraftModEntities.FOOT.get(), world);
/*    */   }
/*    */   
/*    */   public FootEntity(EntityType<FootEntity> type, Level world) {
/* 34 */     super(type, world);
/* 35 */     m_274367_(0.6F);
/* 36 */     this.f_21364_ = 0;
/* 37 */     m_21557_(false);
/* 38 */     m_21530_();
/*    */   }
/*    */ 
/*    */   
/*    */   public Packet<ClientGamePacketListener> m_5654_() {
/* 43 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void m_8099_() {
/* 48 */     super.m_8099_();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public MobType m_6336_() {
/* 54 */     return MobType.f_21640_;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6785_(double distanceToClosestPlayer) {
/* 59 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundEvent m_7975_(DamageSource ds) {
/* 64 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.hurt"));
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundEvent m_5592_() {
/* 69 */     return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.death"));
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6075_() {
/* 74 */     super.m_6075_();
/* 75 */     AIFootProcedure.execute((LevelAccessor)m_9236_(), m_20185_(), m_20189_(), (Entity)this);
/* 76 */     m_6210_();
/*    */   }
/*    */ 
/*    */   
/*    */   public EntityDimensions m_6972_(Pose pose) {
/* 81 */     FootEntity footEntity = this;
/* 82 */     Level world = m_9236_();
/* 83 */     double x = m_20185_();
/* 84 */     double y = m_20186_();
/* 85 */     double z = m_20189_();
/* 86 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)footEntity));
/*    */   }
/*    */ 
/*    */   
/*    */   public static void init() {}
/*    */   
/*    */   public static AttributeSupplier.Builder createAttributes() {
/* 93 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 94 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 95 */     builder = builder.m_22268_(Attributes.f_22276_, 120.0D);
/* 96 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 97 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 98 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 99 */     return builder;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\FootEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */