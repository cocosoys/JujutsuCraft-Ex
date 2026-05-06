/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.WoodenSpear1Entity;
/*    */ import net.mcreator.jujutsucraft.entity.WoodenSpear2Entity;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class WoodenSpear2OnInitialEntitySpawnProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     boolean logic_stone = false;
/* 13 */     logic_stone = (entity.getPersistentData().m_128459_("skill") >= 3200.0D && entity.getPersistentData().m_128459_("skill") < 3300.0D);
/* 14 */     if (entity instanceof WoodenSpear1Entity) { WoodenSpear1Entity _datEntSetL = (WoodenSpear1Entity)entity;
/* 15 */       _datEntSetL.m_20088_().m_135381_(WoodenSpear1Entity.DATA_stone, Boolean.valueOf(logic_stone)); }
/* 16 */      if (entity instanceof WoodenSpear2Entity) { WoodenSpear2Entity _datEntSetL = (WoodenSpear2Entity)entity;
/* 17 */       _datEntSetL.m_20088_().m_135381_(WoodenSpear2Entity.DATA_stone, Boolean.valueOf(logic_stone)); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WoodenSpear2OnInitialEntitySpawnProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */