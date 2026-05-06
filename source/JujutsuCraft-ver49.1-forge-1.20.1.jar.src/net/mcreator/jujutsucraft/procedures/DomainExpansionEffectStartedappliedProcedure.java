/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class DomainExpansionEffectStartedappliedProcedure {
/*    */   public static void execute(Entity entity) {
/*  8 */     if (entity == null)
/*    */       return; 
/* 10 */     double tick = 0.0D;
/* 11 */     double level = 0.0D;
/* 12 */     entity.getPersistentData().m_128347_("totalDamage", 0.0D);
/* 13 */     LivingEntity _livEnt = (LivingEntity)entity; entity.getPersistentData().m_128347_("oldHealth", (entity instanceof LivingEntity) ? _livEnt.m_21223_() : -1.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainExpansionEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */