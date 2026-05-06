/*    */ package net.mcreator.jujutsucraft.entity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.protocol.Packet;
/*    */ import net.minecraft.network.protocol.game.ClientGamePacketListener;
/*    */ import net.minecraft.tags.BlockTags;
/*    */ import net.minecraft.util.RandomSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.entity.MobType;
/*    */ import net.minecraft.world.entity.PathfinderMob;
/*    */ import net.minecraft.world.entity.SpawnPlacements;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
/*    */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.ServerLevelAccessor;
/*    */ import net.minecraft.world.level.levelgen.Heightmap;
/*    */ import net.minecraftforge.network.NetworkHooks;
/*    */ import net.minecraftforge.network.PlayMessages;
/*    */ 
/*    */ public class StevensonScreenEntity extends PathfinderMob {
/*    */   public StevensonScreenEntity(PlayMessages.SpawnEntity packet, Level world) {
/* 25 */     this((EntityType<StevensonScreenEntity>)JujutsucraftModEntities.STEVENSON_SCREEN.get(), world);
/*    */   }
/*    */   
/*    */   public StevensonScreenEntity(EntityType<StevensonScreenEntity> type, Level world) {
/* 29 */     super(type, world);
/* 30 */     m_274367_(0.6F);
/* 31 */     this.f_21364_ = 0;
/* 32 */     m_21557_(false);
/*    */   }
/*    */ 
/*    */   
/*    */   public Packet<ClientGamePacketListener> m_5654_() {
/* 37 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void m_8099_() {
/* 42 */     super.m_8099_();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public MobType m_6336_() {
/* 48 */     return MobType.f_21640_;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_7337_(Entity entity) {
/* 53 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_5829_() {
/* 58 */     return true;
/*    */   }
/*    */   
/*    */   public static void init() {
/* 62 */     SpawnPlacements.m_21754_((EntityType)JujutsucraftModEntities.STEVENSON_SCREEN.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> 
/* 63 */         (world.m_8055_(pos.m_7495_()).m_204336_(BlockTags.f_184228_) && world.m_45524_(pos, 0) > 8));
/*    */   }
/*    */   
/*    */   public static AttributeSupplier.Builder createAttributes() {
/* 67 */     AttributeSupplier.Builder builder = Mob.m_21552_();
/* 68 */     builder = builder.m_22268_(Attributes.f_22279_, 0.0D);
/* 69 */     builder = builder.m_22268_(Attributes.f_22276_, 10.0D);
/* 70 */     builder = builder.m_22268_(Attributes.f_22284_, 0.0D);
/* 71 */     builder = builder.m_22268_(Attributes.f_22281_, 0.0D);
/* 72 */     builder = builder.m_22268_(Attributes.f_22277_, 16.0D);
/* 73 */     builder = builder.m_22268_(Attributes.f_22278_, 1.0D);
/* 74 */     return builder;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\StevensonScreenEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */