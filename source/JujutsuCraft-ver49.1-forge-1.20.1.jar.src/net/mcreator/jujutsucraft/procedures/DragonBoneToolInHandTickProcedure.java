/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class DragonBoneToolInHandTickProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
/* 14 */     if (entity == null)
/*    */       return; 
/* 16 */     ItemStack target_item = ItemStack.f_41583_;
/* 17 */     double x_pos = 0.0D;
/* 18 */     double pitch = 0.0D;
/* 19 */     double y_pos = 0.0D;
/* 20 */     double z_pos = 0.0D;
/* 21 */     double yaw = 0.0D;
/* 22 */     double energy = 0.0D;
/* 23 */     double distance = 0.0D;
/* 24 */     LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == itemstack.m_41720_())
/* 25 */     { LivingEntity livingEntity = (LivingEntity)entity; target_item = ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 26 */       yaw = Math.toRadians((entity.m_146908_() + 90.0F + 10.0F)); }
/* 27 */     else { LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41720_() == itemstack.m_41720_()) {
/* 28 */         LivingEntity livingEntity1 = (LivingEntity)entity; target_item = ((entity instanceof LivingEntity) ? livingEntity1.m_21206_() : ItemStack.f_41583_).m_41777_();
/* 29 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F - 10.0F));
/*    */       }  }
/* 31 */      if (target_item.m_41720_() == JujutsucraftModItems.DRAGON_BONE.get()) {
/* 32 */       energy = target_item.m_41784_().m_128459_("power_energy");
/* 33 */       if (energy >= 5.0D) {
/* 34 */         pitch = Math.toRadians(0.0D);
/* 35 */         distance = (1.0F + entity.m_20205_());
/* 36 */         x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/* 37 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D + Math.sin(pitch) * -1.0D * distance;
/* 38 */         z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/* 39 */         if (target_item.m_41784_().m_128459_("power_energy") >= 10.0D)
/* 40 */         { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 41 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123808_, x_pos, y_pos, z_pos, 1, 0.1D, 0.1D, 0.1D, Math.min(energy * 0.1D, 0.5D)); }
/*    */            }
/* 43 */         else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 44 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123797_, x_pos, y_pos, z_pos, 1, 0.1D, 0.1D, 0.1D, Math.min(energy * 0.1D, 0.5D)); }
/*    */       
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DragonBoneToolInHandTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */