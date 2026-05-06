/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GetSukunaLevelProcedure
/*    */ {
/*    */   public static double execute(Entity entity) {
/* 16 */     if (entity == null)
/* 17 */       return 0.0D; 
/* 18 */     double num1 = 0.0D;
/* 19 */     double cursed_technique2 = 0.0D;
/* 20 */     double cursed_technique = 0.0D;
/* 21 */     if (ReturnInsideItemProcedure.execute(entity).m_41720_() == JujutsucraftModItems.SUKUNA_FINGER.get()) {
/* 22 */       if (entity instanceof net.minecraft.world.entity.player.Player) {
/* 23 */         num1 = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).BodyItem.m_41613_();
/*    */       } else {
/* 25 */         if (entity instanceof net.mcreator.jujutsucraft.entity.SukunaEntity) {
/* 26 */           num1 = 16.0D;
/* 27 */         } else if (entity instanceof net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaPerfectEntity) {
/* 28 */           num1 = 20.0D;
/*    */         } 
/* 30 */         if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiEntity) {
/* 31 */           num1 = 3.0D;
/* 32 */         } else if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiShibuyaEntity) {
/* 33 */           num1 = 16.0D;
/*    */         } 
/*    */       } 
/*    */     }
/* 37 */     return num1;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetSukunaLevelProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */