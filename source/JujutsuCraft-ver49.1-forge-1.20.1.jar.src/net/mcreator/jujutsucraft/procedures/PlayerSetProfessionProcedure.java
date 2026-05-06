/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ 
/*    */ public class PlayerSetProfessionProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/* 12 */     if (entity == null)
/*    */       return; 
/* 14 */     double profession = 0.0D;
/* 15 */     JujutsucraftModVariables.PlayerVariables pVars = null;
/* 16 */     if (entity instanceof net.minecraft.world.entity.player.Player) {
/* 17 */       pVars = (JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(null);
/*    */     }
/* 19 */     profession = pVars.PlayerProfession;
/* 20 */     entity.getPersistentData().m_128379_("JujutsuSorcerer", false);
/* 21 */     entity.getPersistentData().m_128379_("CurseUser", false);
/* 22 */     entity.getPersistentData().m_128379_("CursedSpirit", false);
/* 23 */     if (profession == -2.0D) {
/* 24 */       entity.getPersistentData().m_128379_("CursedSpirit", true);
/* 25 */       entity.getPersistentData().m_128379_("CurseUser", true);
/* 26 */     } else if (profession == -1.0D) {
/* 27 */       entity.getPersistentData().m_128379_("CursedSpirit", true);
/* 28 */     } else if (profession == 1.0D) {
/* 29 */       entity.getPersistentData().m_128379_("CurseUser", true);
/*    */     } else {
/* 31 */       entity.getPersistentData().m_128379_("JujutsuSorcerer", true);
/*    */     } 
/* 33 */     if (profession == 0.0D) {
/* 34 */       entity.getPersistentData().m_128379_("NonSorcerer", true);
/*    */     } else {
/* 36 */       entity.getPersistentData().m_128379_("NonSorcerer", false);
/*    */     } 
/* 38 */     if (entity instanceof LivingEntity) { LivingEntity _livingEntity10 = (LivingEntity)entity; if (_livingEntity10.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.PROFESSION.get()))
/* 39 */         _livingEntity10.m_21051_((Attribute)JujutsucraftModAttributes.PROFESSION.get()).m_22100_(profession);  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayerSetProfessionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */