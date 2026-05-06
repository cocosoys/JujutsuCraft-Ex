/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class EffectConfirm2Procedure {
/*    */   public static void execute(Entity entityiterator) {
/*  8 */     if (entityiterator == null)
/*    */       return; 
/* 10 */     double x_pos = 0.0D;
/* 11 */     double y_pos = 0.0D;
/* 12 */     double z_pos = 0.0D;
/* 13 */     Entity entity_a = null;
/* 14 */     entity_a = entityiterator;
/* 15 */     entity_a.getPersistentData().m_128347_("Damage", 0.0D);
/* 16 */     entity_a.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectConfirm2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */