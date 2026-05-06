/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class BulletNailWhileProjectileFlyingTickProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
/* 12 */     if (entity == null || immediatesourceentity == null)
/*    */       return; 
/* 14 */     immediatesourceentity.getPersistentData().m_128347_("cnt_life", immediatesourceentity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/* 15 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") == 1.0D) {
/* 16 */       immediatesourceentity.getPersistentData().m_128347_("Nail", 1.0D);
/* 17 */       immediatesourceentity.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 18 */       immediatesourceentity.getPersistentData().m_128347_("Damage", 6.0D * (1.0D + immediatesourceentity.getPersistentData().m_128459_("cnt6") * 0.1D));
/*    */     } 
/* 20 */     if (Math.random() < 0.25D && 
/* 21 */       world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 22 */       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE.get(), x, y, z, 0, 0.0D, 0.0D, 0.0D, 0.0D); }
/*    */     
/* 24 */     if (immediatesourceentity.getPersistentData().m_128459_("cnt_life") > 600.0D && 
/* 25 */       !immediatesourceentity.m_9236_().m_5776_())
/* 26 */       immediatesourceentity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletNailWhileProjectileFlyingTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */