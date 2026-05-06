/*    */ package net.mcreator.jujutsucraft.entity;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.mcreator.jujutsucraft.procedures.AIBodyRepelProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*    */ import net.minecraft.network.protocol.Packet;
/*    */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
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
/*    */ 
/*    */ public class BodyRepelEntity
/*    */   extends PathfinderMob
/*    */ {
/*    */   public BodyRepelEntity(PlayMessages.SpawnEntity packet, Level world) {
/* 26 */     this((EntityType<BodyRepelEntity>)JujutsucraftModEntities.BODY_REPEL.get(), world);
/*    */   }
/*    */   
/*    */   public BodyRepelEntity(EntityType<BodyRepelEntity> type, Level world) {
/* 30 */     super(type, world);
/* 31 */     m_274367_(0.6F);
/* 32 */     this.f_21364_ = 0;
/* 33 */     m_21557_(false);
/* 34 */     m_21530_();
/*    */   }
/*    */ 
/*    */   
/*    */   public Packet<ClientGamePacketListener> m_5654_() {
/* 39 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void m_8099_() {
/* 44 */     super.m_8099_();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public MobType m_6336_() {
/* 50 */     return MobType.f_21640_;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6785_(double distanceToClosestPlayer) {
/* 55 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6075_() {
/* 60 */     super.m_6075_();
/* 61 */     AIBodyRepelProcedure.execute((LevelAccessor)m_9236_(), (Entity)this);
/* 62 */     m_6210_();
/*    */   }
/*    */ 
/*    */   
/*    */   public EntityDimensions m_6972_(Pose pose) {
/* 67 */     BodyRepelEntity bodyRepelEntity = this;
/* 68 */     Level world = m_9236_();
/* 69 */     double x = m_20185_();
/* 70 */     double y = m_20186_();
/* 71 */     double z = m_20189_();
/* 72 */     return super.m_6972_(pose).m_20388_((float)SizeByNBTProcedure.execute((Entity)bodyRepelEntity));
/*    */   }
/*    */ 
/*    */   
/*    */   public static void init() {}
/*    */   
/*    */   public static AttributeSupplier.Builder createAttributes() {
/* 79 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 80 */     builder = builder.m_22268_(Attributes.f_22279_, 0.3D);
/* 81 */     builder = builder.m_22268_(Attributes.f_22276_, 80.0D);
/* 82 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 83 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 84 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 85 */     builder = builder.m_22268_(Attributes.f_22278_, 2.0D);
/* 86 */     return builder;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\BodyRepelEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */