/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ 
/*    */ public class GetWeaponSizeProcedure {
/*    */   public static double execute(Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return 0.0D; 
/* 11 */     double attack_reach = 0.0D;
/* 12 */     ItemStack item_a = ItemStack.f_41583_;
/* 13 */     LivingEntity _livEnt = (LivingEntity)entity; item_a = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 14 */     attack_reach = 1.0D;
/* 15 */     if (item_a.m_41784_().m_128459_("Range") != 0.0D) {
/* 16 */       attack_reach = 1.0D + item_a.m_41784_().m_128459_("Range");
/*    */     }
/* 18 */     return attack_reach;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetWeaponSizeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */