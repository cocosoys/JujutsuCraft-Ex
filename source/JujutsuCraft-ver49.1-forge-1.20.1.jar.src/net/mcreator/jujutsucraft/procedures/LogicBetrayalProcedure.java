/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class LogicBetrayalProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity, Entity entityiterator) {
/* 11 */     if (entity == null || entityiterator == null)
/* 12 */       return false; 
/* 13 */     boolean betrayal = false;
/* 14 */     betrayal = false;
/* 15 */     if (entityiterator instanceof net.minecraft.world.entity.LivingEntity && 
/* 16 */       entity.getPersistentData().m_128471_("betrayal")) {
/* 17 */       if (entity == entityiterator) {
/* 18 */         betrayal = true;
/*    */       }
/* 20 */       if (entity.getPersistentData().m_128471_("DomainAttack")) {
/* 21 */         betrayal = false;
/*    */       }
/* 23 */       if (entity.getPersistentData().m_128471_("attack")) {
/* 24 */         betrayal = false;
/*    */       }
/* 26 */       if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo")))) {
/* 27 */         betrayal = false;
/*    */       }
/*    */     } 
/*    */     
/* 31 */     return betrayal;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicBetrayalProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */