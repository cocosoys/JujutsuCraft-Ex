/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ 
/*    */ 
/*    */ public class GetReachProcedure
/*    */ {
/*    */   public static double execute(Entity entity) {
/* 11 */     if (entity == null)
/* 12 */       return 0.0D; 
/* 13 */     double attack_reach = 0.0D;
/* 14 */     ItemStack item_a = ItemStack.f_41583_;
/* 15 */     LivingEntity _livEnt = (LivingEntity)entity; item_a = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 16 */     attack_reach = 1.0D;
/* 17 */     if (item_a.m_41784_().m_128459_("Reach") != 0.0D) {
/* 18 */       attack_reach = 1.0D + item_a.m_41784_().m_128459_("Reach");
/*    */     }
/* 20 */     if (entity instanceof net.mcreator.jujutsucraft.entity.ToadEntity) {
/* 21 */       attack_reach = 1.5D;
/*    */     }
/* 23 */     return attack_reach;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetReachProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */