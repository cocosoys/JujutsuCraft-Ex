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
/*    */ public class HanamiHandItemInHandTickProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
/* 14 */     if (entity == null)
/*    */       return; 
/* 16 */     double x_pos = 0.0D;
/* 17 */     double pitch = 0.0D;
/* 18 */     double y_pos = 0.0D;
/* 19 */     double z_pos = 0.0D;
/* 20 */     double yaw = 0.0D;
/* 21 */     double energy = 0.0D;
/* 22 */     ItemStack target_item = ItemStack.f_41583_;
/* 23 */     LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == itemstack.m_41720_())
/* 24 */     { LivingEntity livingEntity = (LivingEntity)entity; target_item = ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41777_(); }
/* 25 */     else { LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41720_() == itemstack.m_41720_()) {
/* 26 */         LivingEntity livingEntity1 = (LivingEntity)entity; target_item = ((entity instanceof LivingEntity) ? livingEntity1.m_21206_() : ItemStack.f_41583_).m_41777_();
/*    */       }  }
/* 28 */      if (target_item.m_41720_() == JujutsucraftModItems.HANAMI_HAND.get() && 
/* 29 */       target_item.m_41784_().m_128459_("C_Power") > 0.0D) {
/* 30 */       energy = 1.0D + Math.sqrt(target_item.m_41784_().m_128459_("C_Power"));
/* 31 */       yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 32 */       pitch = Math.toRadians(entity.m_146909_());
/* 33 */       x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * (2.0F + entity.m_20205_());
/* 34 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * (2.0F + entity.m_20205_());
/* 35 */       z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * (2.0F + entity.m_20205_());
/* 36 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 37 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123797_, x_pos, y_pos, z_pos, (int)Math.round(Math.min(energy * 0.1D, 50.0D)), 0.1D, 0.1D, 0.1D, Math.min(Math.sqrt(energy) * 0.05D, 5.0D)); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HanamiHandItemInHandTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */