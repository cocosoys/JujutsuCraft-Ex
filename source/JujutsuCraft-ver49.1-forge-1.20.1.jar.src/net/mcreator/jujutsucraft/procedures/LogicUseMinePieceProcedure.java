/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraftforge.fml.ModList;
/*    */ 
/*    */ public class LogicUseMinePieceProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return false; 
/* 11 */     boolean logic_a = false;
/* 12 */     logic_a = false;
/* 13 */     if (ModList.get().isLoaded("minepiece") && (
/* 14 */       entity.getPersistentData().m_128459_("Pirate") != 0.0D || entity.getPersistentData().m_128471_("Marine") || entity.getPersistentData().m_128471_("Revolutionary"))) {
/* 15 */       logic_a = true;
/*    */     }
/*    */     
/* 18 */     return logic_a;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicUseMinePieceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */