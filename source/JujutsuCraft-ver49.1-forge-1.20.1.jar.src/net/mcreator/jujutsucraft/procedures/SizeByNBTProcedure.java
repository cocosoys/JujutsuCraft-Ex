/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ 
/*    */ public class SizeByNBTProcedure {
/*    */   public static double execute(Entity entity) {
/* 10 */     if (entity == null)
/* 11 */       return 0.0D; 
/* 12 */     if (entity instanceof LivingEntity) { LivingEntity _livingEntity0 = (LivingEntity)entity; if (_livingEntity0.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 13 */         if (entity instanceof LivingEntity) { LivingEntity _livingEntity1 = (LivingEntity)entity; if (_livingEntity1.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get())); }   }
/* 14 */      return 1.0D;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SizeByNBTProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */